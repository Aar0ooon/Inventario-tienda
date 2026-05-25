/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Inventario;

/**
 *
 * @author personal
 */
class ProductoDescuento extends Producto {

    private double descuento;

    public ProductoDescuento(
            String nombre,
            double precio,
            double descuento
    ) {

        super(nombre, precio);
        this.descuento = descuento;
    }

    @Override
    public double total() {

        return (precio - (precio * descuento)) * vendidos;
    }

    @Override
    public String getTipo() {
        return "Descuento";
    }

    @Override
    public double getExtra() {
        return descuento;
    }

    @Override
    public String toString() {

        return super.toString() +
                " | Desc: " + (descuento * 100) + "%";
    }
}