package br.com.apiteste.project.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.apiteste.project.DAO.Iuser;
import br.com.apiteste.project.model.User;

@RestController
@RequestMapping("/users") //com o requestmapping todas as requisições serão feitas no /users sem isso teria que colocar em todos os GetMapping
//seria mais útil se cada método tivesse um endpoint diferente
public class UserController {
	
	@Autowired
	private Iuser userDAO; 
	
	@GetMapping
	public List<User> findAll(){
		return (List<User>) userDAO.findAll();//a interface CrudRepository retorna um Iterable<User>, tipo mais genérico que o list
		//para ajustar o retunr tempos que fazer o casting explicito, ou seja, por ele entre parenteses
	}
	@GetMapping("/{id}")
	public Optional<User> findById(@PathVariable Integer id) {
		return userDAO.findById(id);
	}
	@PostMapping
	public User addUser(@RequestBody User obj) { //o requestbody converte o JSON do banco em um objeto User para trabalhar no backend
		User newObj = userDAO.save(obj);
		return newObj;
	}
	@PutMapping
	public User editUser(@RequestBody User obj) {
		User newObj = userDAO.save(obj);
		return newObj;
	}
	@DeleteMapping("/{id}")
	public Optional<User> deleteUser(@PathVariable Integer id){
		Optional<User> user = userDAO.findById(id);
		userDAO.deleteById(id);
		return user;
	}
}
