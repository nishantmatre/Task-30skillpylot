package com.example.todo.controller;
import com.example.todo.model.Todo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/todos")
public class TodoController {
  private static final List<Todo> todos = new ArrayList<>();
  private static final AtomicLong nextId = new AtomicLong(1);

  @GetMapping
  public List<Todo> getAll(){ return new ArrayList<>(todos); }

  @GetMapping("/{id}")
  public ResponseEntity<Todo> getById(@PathVariable Long id){
    return todos.stream().filter(t -> t.getId().equals(id)).findFirst()
      .map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
  }

  @PostMapping
  public ResponseEntity<Todo> create(@RequestBody Todo input){
    if(input.getTitle()==null || input.getTitle().isBlank()) return ResponseEntity.badRequest().build();
    Todo todo=new Todo(nextId.getAndIncrement(), input.getTitle().trim(), input.isCompleted());
    todos.add(todo);
    return ResponseEntity.status(HttpStatus.CREATED).body(todo);
  }

  @PutMapping("/{id}")
  public ResponseEntity<Todo> update(@PathVariable Long id, @RequestBody Todo input){
    for(Todo todo: todos){
      if(todo.getId().equals(id)){
        if(input.getTitle()!=null && !input.getTitle().isBlank()) todo.setTitle(input.getTitle().trim());
        todo.setCompleted(input.isCompleted());
        return ResponseEntity.ok(todo);
      }
    }
    return ResponseEntity.notFound().build();
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id){
    boolean removed=todos.removeIf(t -> t.getId().equals(id));
    return removed ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
}
