package lk.pharmacyManagementBackEnd.Service.IMPL;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import lk.pharmacyManagementBackEnd.DTO.TodoDTO;
import lk.pharmacyManagementBackEnd.Entity.TodoEntity;
import lk.pharmacyManagementBackEnd.Repo.TodoRepo;
import lk.pharmacyManagementBackEnd.Service.TodoService;

@Service
public class TodoServiceIMPL implements TodoService{

   private TodoRepo todoRepo;

   public TodoServiceIMPL(TodoRepo todoRepo){
    this.todoRepo = todoRepo;
   }

    @Override
    public TodoDTO saveTodo(TodoDTO todoDTO) {
        try {
            
            TodoEntity savetodoEntity = new TodoEntity();
            savetodoEntity.setTodoname(todoDTO.getTodoname());

            TodoEntity savedTodo = todoRepo.save(savetodoEntity);
            todoDTO.setId(savedTodo.getId());

            return todoDTO;
        } catch (Exception e) {
            e.printStackTrace();

            throw e;
        }
      
    }

    @Override
    public Iterable<TodoEntity> getTodos() {
        Iterable allTodoItems = todoRepo.findAll();
        return allTodoItems;
    }

    @Override
    public TodoDTO deleteTodo(int id) {
        
        Optional<TodoEntity> deleted= todoRepo.findById(id);
        TodoDTO todoDTO = new TodoDTO();

        todoDTO.setId(deleted.get().getId());
        todoDTO.setTodoname(deleted.get().getTodoname());

        todoRepo.deleteById(id);
        
        return todoDTO;
    }

    @Override
    public TodoDTO updateTodoDTO(TodoDTO todoDTO) {

      Optional<TodoEntity> todoTobeUpdated = todoRepo.findById(todoDTO.getId());

      TodoDTO todo = new TodoDTO();
      TodoEntity entity = new TodoEntity();

      todoTobeUpdated.get().setTodoname(todoDTO.getTodoname());

      todo.setId(todoTobeUpdated.get().getId());
      todo.setTodoname(todoTobeUpdated.get().getTodoname());

      entity.setId(todo.getId());
      entity.setTodoname((todo.getTodoname()));

      todoRepo.save(entity);
      
      return todo;

    }

}
