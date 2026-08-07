package com.krakedev.financiero.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class TestRetirarIA {

	@Test
	public void testRetiroValido() {
		
		Banco banco = new Banco();
		Cliente cliente = new Cliente("111", "Mario", "Perez");
		Cuenta cuenta = banco.crearCuenta(cliente);
		
		banco.depositar(500, cuenta);
		
		boolean resultado;
		resultado = banco.retirar(200, cuenta);
		
		assertTrue(resultado);
		assertEquals(300, cuenta.getSaldoActual(), 0.0001);
	}
	
	@Test
	public void testRetiroConMontoCero() {
		
		Banco banco = new Banco();
		Cliente cliente = new Cliente("222", "Ana", "Lopez");
		Cuenta cuenta = banco.crearCuenta(cliente);
		
		banco.depositar(500, cuenta);
		
		boolean resultado;
		resultado = banco.retirar(0, cuenta);
		
		assertFalse(resultado);
		assertEquals(500, cuenta.getSaldoActual(), 0.0001);
	}
	
	@Test
	public void testRetiroConMontoNegativo() {
		
		Banco banco = new Banco();
		Cliente cliente = new Cliente("333", "Luis", "Gomez");
		Cuenta cuenta = banco.crearCuenta(cliente);
		
		banco.depositar(500, cuenta);
		
		boolean resultado;
		resultado = banco.retirar(-100, cuenta);
		
		assertFalse(resultado);
		assertEquals(500, cuenta.getSaldoActual(), 0.0001);
	}
	
	@Test
	public void testRetiroMayorAlSaldo() {
		
		Banco banco = new Banco();
		Cliente cliente = new Cliente("444", "Carlos", "Mora");
		Cuenta cuenta = banco.crearCuenta(cliente);
		
		banco.depositar(300, cuenta);
		
		boolean resultado;
		resultado = banco.retirar(500, cuenta);
		
		assertFalse(resultado);
		assertEquals(300, cuenta.getSaldoActual(), 0.0001);
	}
	
	@Test
	public void testRetiroTotalDelSaldo() {
		
		Banco banco = new Banco();
		Cliente cliente = new Cliente("555", "Pedro", "Diaz");
		Cuenta cuenta = banco.crearCuenta(cliente);
		
		banco.depositar(300, cuenta);
		
		boolean resultado;
		resultado = banco.retirar(300, cuenta);
		
		assertTrue(resultado);
		assertEquals(0, cuenta.getSaldoActual(), 0.0001);
	}
	
}