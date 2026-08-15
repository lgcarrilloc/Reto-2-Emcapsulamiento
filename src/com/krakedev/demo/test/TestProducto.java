package com.krakedev.demo.test;

import com.krakedev.demo.Producto;

public class TestProducto {

	public static void main(String[] args) {
		
		Producto p1 = new Producto(101, "Laptop");
		
		System.out.println("====== PRODUCTO 1: CREADO ======");
		System.out.println("Codigo: " + p1.getCodigo());
		System.out.println("Nombre:" + p1.getNombre());
		
		// asignacio de descripcion y peso
		
		p1.setDescripcion("Laptop de 15 pulgadas, 16 GB RAM");
		p1.setPeso(2.3);
		
		System.out.println("descripcion: " + p1.getDescripcion());
		System.out.println("Peso: " + p1.getPeso() + " kg");
	}

}
