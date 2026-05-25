/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Inventario;

/**
 *
 * @author personal
 */
class ProductoPremium extends Producto {

    private double impuesto;

    public ProductoPremium(
            String nombre,
            double precio,
            double impuesto
    ) {

        super(nombre, precio);
        this.impuesto = impuesto;
    }

    @Override
    public double total() {

        return (precio + (precio * impuesto)) * vendidos;
    }

    @Override
    public String getTipo() {
        return "Premium";
    }

    @Override
    public double getExtra() {
        return impuesto;
    }

    @Override
    public String toString() {

        return super.toString() +
                " | Impuesto: " + (impuesto * 100) + "%";
    }
}