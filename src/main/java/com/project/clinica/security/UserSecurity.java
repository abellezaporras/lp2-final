package com.project.clinica.security;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.project.clinica.entity.Usuario;
import com.project.clinica.services.UsuarioServices;



@Service
public class UserSecurity implements UserDetailsService{
	private final UsuarioServices servicio;

    public UserSecurity(UsuarioServices servicio) {
        this.servicio = servicio;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario bean = servicio.validarSesion(username);
        if (bean == null) {
            throw new UsernameNotFoundException("Usuario no encontrado");
        }
        return new User(
                bean.getLogin(),
                bean.getClave(),
                Collections.singleton(new SimpleGrantedAuthority("ROLE_" + bean.getRol().getDescripcion()))
        );
    }

}
