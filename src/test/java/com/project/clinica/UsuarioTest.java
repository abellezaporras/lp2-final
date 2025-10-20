package com.project.clinica;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;



@SpringBootTest
class UsuarioTest {
	@Autowired
	private BCryptPasswordEncoder encoder;
	

	
	@Test
	void contextLoads() {
		/*medicamentoServices.consultarMedicamentos("").forEach(c -> {
			System.out.println(c.getNombre());
		});;*/
		String clave;
		clave=encoder.encode("123");
		System.out.println("Valor : "+clave);
	}

}










