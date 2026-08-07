package com.krakedev.financiero.test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;

public class TestCuenta {

	public static void main(String[] args) {
		
		Cuenta cuenta1 = new Cuenta("1000");
		
		System.out.println("===== CUENTA SIN CLIENTE ASIGNADO =====");
		cuenta1.imprimir();
		
		System.out.println();
		
		Cliente cliente1 = new Cliente("1754921995", "Andres", "Perez");
		cuenta1.setPropietario(cliente1);
		
		System.out.println("===== CUENTA CON CLIENTE ASIGNADO =====");
		cuenta1.imprimir();
		
	}

}