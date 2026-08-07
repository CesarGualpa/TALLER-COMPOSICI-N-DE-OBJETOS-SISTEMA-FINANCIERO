package com.krakedev.financiero.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class TestTransferirIA {

	@Test
	public void testTransferenciaValida() {
		
		Banco banco = new Banco();
		
		Cliente cliente1 = new Cliente("111", "Mario", "Perez");
		Cliente cliente2 = new Cliente("222", "Ana", "Lopez");
		
		Cuenta origen = banco.crearCuenta(cliente1);
		Cuenta destino = banco.crearCuenta(cliente2);
		
		banco.depositar(1000, origen);
		
		boolean resultado;
		resultado = banco.transferir(300, origen, destino);
		
		assertTrue(resultado);
		assertEquals(700, origen.getSaldoActual(), 0.0001);
		assertEquals(300, destino.getSaldoActual(), 0.0001);
	}
	
	@Test
	public void testTransferenciaConSaldoInsuficiente() {
		
		Banco banco = new Banco();
		
		Cliente cliente1 = new Cliente("333", "Luis", "Gomez");
		Cliente cliente2 = new Cliente("444", "Carlos", "Mora");
		
		Cuenta origen = banco.crearCuenta(cliente1);
		Cuenta destino = banco.crearCuenta(cliente2);
		
		banco.depositar(100, origen);
		
		boolean resultado;
		resultado = banco.transferir(300, origen, destino);
		
		assertFalse(resultado);
		assertEquals(100, origen.getSaldoActual(), 0.0001);
		assertEquals(0, destino.getSaldoActual(), 0.0001);
	}
	
	@Test
	public void testTransferenciaConMontoCero() {
		
		Banco banco = new Banco();
		
		Cliente cliente1 = new Cliente("555", "Pedro", "Diaz");
		Cliente cliente2 = new Cliente("666", "Maria", "Castro");
		
		Cuenta origen = banco.crearCuenta(cliente1);
		Cuenta destino = banco.crearCuenta(cliente2);
		
		banco.depositar(500, origen);
		
		boolean resultado;
		resultado = banco.transferir(0, origen, destino);
		
		assertFalse(resultado);
		assertEquals(500, origen.getSaldoActual(), 0.0001);
		assertEquals(0, destino.getSaldoActual(), 0.0001);
	}
	
	@Test
	public void testTransferenciaConMontoNegativo() {
		
		Banco banco = new Banco();
		
		Cliente cliente1 = new Cliente("777", "Jorge", "Vera");
		Cliente cliente2 = new Cliente("888", "Sofia", "Reyes");
		
		Cuenta origen = banco.crearCuenta(cliente1);
		Cuenta destino = banco.crearCuenta(cliente2);
		
		banco.depositar(500, origen);
		
		boolean resultado;
		resultado = banco.transferir(-100, origen, destino);
		
		assertFalse(resultado);
		assertEquals(500, origen.getSaldoActual(), 0.0001);
		assertEquals(0, destino.getSaldoActual(), 0.0001);
	}
	
	@Test
	public void testTransferenciaTotalDelSaldo() {
		
		Banco banco = new Banco();
		
		Cliente cliente1 = new Cliente("999", "Andres", "Paz");
		Cliente cliente2 = new Cliente("000", "Diana", "Leon");
		
		Cuenta origen = banco.crearCuenta(cliente1);
		Cuenta destino = banco.crearCuenta(cliente2);
		
		banco.depositar(400, origen);
		
		boolean resultado;
		resultado = banco.transferir(400, origen, destino);
		
		assertTrue(resultado);
		assertEquals(0, origen.getSaldoActual(), 0.0001);
		assertEquals(400, destino.getSaldoActual(), 0.0001);
	}
	
}