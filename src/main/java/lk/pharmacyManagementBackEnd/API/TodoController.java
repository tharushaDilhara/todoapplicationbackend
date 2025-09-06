package lk.pharmacyManagementBackEnd.API;

import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.websocket.server.PathParam;
import lk.pharmacyManagementBackEnd.DTO.TodoDTO;
import lk.pharmacyManagementBackEnd.Entity.TodoEntity;
import lk.pharmacyManagementBackEnd.Service.TodoService;

@RestController
@RequestMapping(value = "/todoapp")
@CrossOrigin(origins =  "http://localhost:5173/")
public class TodoController {

    private TodoService todoService;

    public TodoController(TodoService todoService){
        this.todoService = todoService;
    }

    @GetMapping
    public ResponseEntity getAllTodos(){
        Iterable<TodoEntity> todos = todoService.getTodos();
        return ResponseEntity.ok(todos);
    }

    @PostMapping
    public ResponseEntity save(@RequestBody TodoDTO todoDTO){
        TodoDTO savedTodo = todoService.saveTodo(todoDTO);

        return ResponseEntity.ok(savedTodo);
    }

    @DeleteMapping(value = "/deleted/{id}")
    public ResponseEntity delete(@PathVariable int id){
      TodoDTO deletedTodo = todoService.deleteTodo(id);

        return ResponseEntity.ok(deletedTodo);
    }

    @PatchMapping(value = "/{id}")
    public ResponseEntity update(@RequestBody TodoDTO todoDTO,@PathVariable int id){
        todoService.updateTodoDTO(todoDTO);

        return ResponseEntity.ok("updated");
    }
}
