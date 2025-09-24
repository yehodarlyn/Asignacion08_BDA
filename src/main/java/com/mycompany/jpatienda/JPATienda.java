/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.jpatienda;

import com.mycompany.jpatienda.models.Producto;
import com.mycompany.jpatienda.models.ProductoDAO;

/**
 *
 * @author jonyco
 */
public class JPATienda {

    public static void main(String[] args) {
        ProductoDAO dao = new ProductoDAO();

        //insertar
        Producto p1 = new Producto();
        p1.setNombre("Laptop");
        p1.setPrecio(15000.50);
        dao.insertar(p1);
        Producto p2 = new Producto();
        p2.setNombre("Mouse inalambrico");
        p2.setPrecio(800.00);
        dao.insertar(p2);
        Producto p3 = new Producto();
        p3.setNombre("Teclado mecanico");
        p3.setPrecio(1500.00);
        dao.insertar(p3);

        // buscar
        System.out.println("\n---Encontrado---");
        Producto buscado = dao.buscar(1L);
        System.out.println("Producto encontrado: " + buscado.getNombre());

        // actualizar 
        buscado.setPrecio(14000.00);
        dao.actualizar(buscado);

        //eliminar 
        dao.eliminar(1L);

       //listar
        System.out.println("\n--- Lista final ---");
        dao.listar().forEach(p -> System.out.println("ID: " + p.getId() + ", Nombre: " + p.getNombre() + ", Precio: " + p.getPrecio()));
    }
}
