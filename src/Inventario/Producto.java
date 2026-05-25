/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Inventario;

/**
 *
 * @author personal
 */
class Producto {

    protected String nombre;
    protected double precio;
    protected int vendidos;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
        this.vendidos = 0;
    }

    public void vender(int cantidad) {

        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad inválida");
        }

        vendidos += cantidad;
    }

    public double total() {
        return precio * vendidos;
    }

    public String getTipo() {
        return "Normal";
    }

    public double getExtra() {
        return 0;
    }

    @Override
    public String toString() {

        return nombre +
                " | Precio: $" + precio +
                " | Vendidos: " + vendidos;
    }
}
