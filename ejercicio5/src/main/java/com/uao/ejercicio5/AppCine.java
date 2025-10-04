/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.uao.ejercicio5;
import javax.swing.JOptionPane;
/**
 *
 * @author USER
 */
public class AppCine {
    public static void main(String[] args) {
        int n = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad de facturas a procesar:"));
        Factura[] facturas = new Factura[n];

        double totalCineColombia = 0;
        double totalRoyalFilms = 0;
        int boletas35mm = 0;
        int boletas3D = 0;

        for (int i = 0; i < n; i++) {
            JOptionPane.showMessageDialog(null, "--- Factura " + (i + 1) + " ---");
            Factura f = new Factura();

            f.nombreCliente = JOptionPane.showInputDialog("Ingrese nombre del cliente:");

            f.promotora = JOptionPane.showInputDialog("Ingrese promotora (Cine Colombia / Royal Films):");

            f.tipoFuncion = JOptionPane.showInputDialog("Ingrese tipo de función (35mm / 3D):");

            f.cantidadBoletas = Integer.parseInt(JOptionPane.showInputDialog("Ingrese número de boletas:"));

            int tarjeta = JOptionPane.showConfirmDialog(null, "¿Tiene tarjeta de descuento?");
            f.tieneTarjeta = (tarjeta == JOptionPane.YES_OPTION);

            double precio = 0;
            if (f.promotora.equalsIgnoreCase("Cine Colombia")) {
                if (f.tipoFuncion.equalsIgnoreCase("35mm")) {
                    precio = 8000;
                } else {
                    precio = 9500;
                }
            } else if (f.promotora.equalsIgnoreCase("Royal Films")) {
                if (f.tipoFuncion.equalsIgnoreCase("35mm")) {
                    precio = 6500;
                } else {
                    precio = 8500;
                }
            }

            double subtotal = precio * f.cantidadBoletas;

            if (f.tieneTarjeta) {
                subtotal = subtotal * 0.90; 
            }

            f.totalPagar = subtotal;

            if (f.promotora.equalsIgnoreCase("Cine Colombia")) {
                totalCineColombia += f.totalPagar;
            } else {
                totalRoyalFilms += f.totalPagar;
            }

            if (f.tipoFuncion.equalsIgnoreCase("35mm")) {
                boletas35mm += f.cantidadBoletas;
            } else {
                boletas3D += f.cantidadBoletas;
            }

            String datos = "Factura " + (i + 1) + ":\n" +
                           "Cliente: " + f.nombreCliente + "\n" +
                           "Promotora: " + f.promotora + "\n" +
                           "Función: " + f.tipoFuncion + "\n" +
                           "Boletas: " + f.cantidadBoletas + "\n" +
                           "Tarjeta descuento: " + (f.tieneTarjeta ? "Sí" : "No") + "\n" +
                           "Total a pagar: $" + f.totalPagar;
            JOptionPane.showMessageDialog(null, datos);

            facturas[i] = f;
        }

        String reporteFinal = "=== REPORTE FINAL ===\n" +
                              "Total facturado Cine Colombia: $" + totalCineColombia + "\n" +
                              "Total facturado Royal Films: $" + totalRoyalFilms + "\n";

        if (boletas35mm > boletas3D) {
            reporteFinal += "El tipo de función más vendido fue: 35mm con " + boletas35mm + " boletas.";
        } else {
            reporteFinal += "El tipo de función más vendido fue: 3D con " + boletas3D + " boletas.";
        }

        JOptionPane.showMessageDialog(null, reporteFinal);
    }
}
