package br.com.apiteste.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.apiteste.project.DAO.Iuser;
import br.com.apiteste.project.model.User;

@RestController
public class UserController {
	
	@Autowired
	private Iuser userDAO; 
	
	
	
	@GetMapping("/users")
	public List<User> listaUsuarios(){
		return (List<User>) userDAO.findAll();//a interface CrudRepository retorna um Iterable<User>, tipo mais genérico que o list
		//para ajustar o retunr tempos que fazer o casting explicito, ou seja, por ele entre parenteses
	}
}
