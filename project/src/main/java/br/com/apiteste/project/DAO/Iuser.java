package br.com.apiteste.project.DAO;

import org.springframework.data.repository.CrudRepository;

import br.com.apiteste.project.model.User;

public interface Iuser extends CrudRepository<User, Integer>{

}
