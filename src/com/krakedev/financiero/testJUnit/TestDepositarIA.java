package com.krakedev.financiero.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class TestDepositarIA {

	@Test
	public void testDepositoValido() {
		
		Banco banco = new Banco();
		Cliente cliente = new Cliente("111", "Mario", "Perez");
		Cuenta cuenta = banco.crearCuenta(cliente);
		
		boolean resultado;
		resultado = banco.depositar(500, cuenta);
		
		assertTrue(resultado);
		assertEquals(500, cuenta.getSaldoActual(), 0.0001);
	}
	
	@Test
	public void testDepositoConMontoCero() {
		
		Banco banco = new Banco();
		Cliente cliente = new Cliente("222", "Ana", "Lopez");
		Cuenta cuenta = banco.crearCuenta(cliente);
		
		boolean resultado;
		resultado = banco.depositar(0, cuenta);
		
		assertFalse(resultado);
		assertEquals(0, cuenta.getSaldoActual(), 0.0001);
	}
	
	@Test
	public void testDepositoConMontoNegativo() {
		
		Banco banco = new Banco();
		Cliente cliente = new Cliente("333", "Luis", "Gomez");
		Cuenta cuenta = banco.crearCuenta(cliente);
		
		boolean resultado;
		resultado = banco.depositar(-100, cuenta);
		
		assertFalse(resultado);
		assertEquals(0, cuenta.getSaldoActual(), 0.0001);
	}
	
	@Test
	public void testDepositosAcumulados() {
		
		Banco banco = new Banco();
		Cliente cliente = new Cliente("444", "Carlos", "Mora");
		Cuenta cuenta = banco.crearCuenta(cliente);
		
		banco.depositar(100, cuenta);
		banco.depositar(200, cuenta);
		banco.depositar(300, cuenta);
		
		assertEquals(600, cuenta.getSaldoActual(), 0.0001);
	}
	
}