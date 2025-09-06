package lk.pharmacyManagementBackEnd.Service;

import java.util.List;

import lk.pharmacyManagementBackEnd.DTO.TodoDTO;
import lk.pharmacyManagementBackEnd.Entity.TodoEntity;

public interface TodoService {
   Iterable<TodoEntity>  getTodos();
   TodoDTO saveTodo(TodoDTO todoDTO);
   TodoDTO deleteTodo(int id);

   TodoDTO updateTodoDTO(TodoDTO todoDTO);
}
