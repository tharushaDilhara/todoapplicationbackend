package lk.pharmacyManagementBackEnd.Repo;

import org.springframework.data.repository.CrudRepository;

import lk.pharmacyManagementBackEnd.Entity.TodoEntity;

public interface TodoRepo extends CrudRepository<TodoEntity,Integer>{

}
