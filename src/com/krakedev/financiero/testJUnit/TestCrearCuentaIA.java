package com.krakedev.financiero.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class TestCrearCuentaIA {

	@Test
	public void testCrearCuentasConCodigosConsecutivos() {
		
		Banco banco = new Banco();
		
		Cliente cliente1 = new Cliente("111", "Mario", "Perez");
		Cliente cliente2 = new Cliente("222", "Ana", "Lopez");
		
		Cuenta cuenta1 = banco.crearCuenta(cliente1);
		Cuenta cuenta2 = banco.crearCuenta(cliente2);
		
		assertEquals("1000", cuenta1.getId());
		assertEquals("1001", cuenta2.getId());
	}
	
	@Test
	public void testCrearCuentaTipoAhorrosYSaldoCero() {
		
		Banco banco = new Banco();
		Cliente cliente = new Cliente("333", "Luis", "Gomez");
		
		Cuenta cuenta = banco.crearCuenta(cliente);
		
		assertEquals("A", cuenta.getTipo());
		assertEquals(0, cuenta.getSaldoActual(), 0.0001);
	}
	
	@Test
	public void testCrearCuentaAsignaPropietario() {
		
		Banco banco = new Banco();
		Cliente cliente = new Cliente("444", "Carlos", "Mora");
		
		Cuenta cuenta = banco.crearCuenta(cliente);
		
		assertEquals("444", cuenta.getPropietario().getCedula());
		assertEquals("Carlos", cuenta.getPropietario().getNombre());
		assertEquals("Mora", cuenta.getPropietario().getApellido());
	}
	
}