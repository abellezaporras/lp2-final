package com.project.clinica.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.clinica.entity.Enlace;
import com.project.clinica.entity.Usuario;
import com.project.clinica.repository.UsuarioRepository;


@Service
public class UsuarioServices {
	@Autowired
	private UsuarioRepository repo;
	
	public Usuario validarSesion(String vLogin) {
		return repo.iniciarSesion(vLogin);
	}	
	public List<Enlace> enlacesDelUsuario(int codRol){
		return repo.traerEnlacesDelUsuario(codRol);
	}
}






