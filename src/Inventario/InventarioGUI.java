/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Inventario;
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
/**
 *
 * @author personal
 */
public class InventarioGUI extends JFrame {

    private ArrayList<Producto> productos =
            new ArrayList<>();

    private DefaultListModel<String> modeloLista =
            new DefaultListModel<>();

    private JList<String> listaProductos =
            new JList<>(modeloLista);

    private JTextField txtNombre =
            new JTextField();

    private JTextField txtPrecio =
            new JTextField();

    private JTextField txtExtra =
            new JTextField();

    private JComboBox<String> comboTipo =
            new JComboBox<>(new String[]{
                    "Normal",
                    "Descuento",
                    "Premium"
            });

    private JLabel lblExtra =
            new JLabel("Descuento:");

    private JLabel lblTotal =
            new JLabel("Total generado: $0");

    // =========================
    // ARCHIVO
    // =========================
    private final String ARCHIVO =
            "inventario.txt";

    // =========================
    // CONSTRUCTOR
    // =========================
    public InventarioGUI() {

        setTitle("Sistema de Inventario 🦍🔥");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // =========================
        // PANEL IZQUIERDO
        // =========================
        JPanel panelFormulario =
                new JPanel();

        panelFormulario.setLayout(
                new GridLayout(10, 1, 5, 5)
        );

        panelFormulario.setBorder(
                BorderFactory.createTitledBorder(
                        "Registrar Producto"
                )
        );

        panelFormulario.add(new JLabel("Nombre:"));
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Precio:"));
        panelFormulario.add(txtPrecio);

        panelFormulario.add(new JLabel("Tipo:"));
        panelFormulario.add(comboTipo);

        panelFormulario.add(lblExtra);
        panelFormulario.add(txtExtra);

        JButton btnAgregar =
                new JButton("Agregar Producto");

        panelFormulario.add(btnAgregar);

        JButton btnVender =
                new JButton("Vender Producto");

        panelFormulario.add(btnVender);

        add(panelFormulario, BorderLayout.WEST);

        // =========================
        // PANEL CENTRAL
        // =========================
        JPanel panelLista =
                new JPanel(new BorderLayout());

        panelLista.setBorder(
                BorderFactory.createTitledBorder(
                        "Inventario"
                )
        );

        JScrollPane scroll =
                new JScrollPane(listaProductos);

        panelLista.add(scroll, BorderLayout.CENTER);

        add(panelLista, BorderLayout.CENTER);

        // =========================
        // PANEL INFERIOR
        // =========================
        JPanel panelInferior =
                new JPanel();

        JButton btnReporte =
                new JButton("Generar Reporte");

        panelInferior.add(btnReporte);
        panelInferior.add(lblTotal);

        add(panelInferior, BorderLayout.SOUTH);

        // =========================
        // CARGAR ARCHIVO AL INICIAR
        // =========================
        cargarArchivo();

        actualizarLista();

        // =========================
        // EVENTO COMBOBOX
        // =========================
        comboTipo.addActionListener(e -> {

            String tipo =
                    comboTipo.getSelectedItem()
                            .toString();

            if (tipo.equals("Descuento")) {

                lblExtra.setText(
                        "Descuento (0.10):"
                );

            } else if (tipo.equals("Premium")) {

                lblExtra.setText(
                        "Impuesto (0.16):"
                );

            } else {

                lblExtra.setText("Extra:");
            }
        });

        // =========================
        // AGREGAR PRODUCTO
        // =========================
        btnAgregar.addActionListener(e -> {

            try {

                String nombre =
                        txtNombre.getText();

                double precio =
                        Double.parseDouble(
                                txtPrecio.getText()
                        );

                String tipo =
                        comboTipo.getSelectedItem()
                                .toString();

                Producto p;

                if (tipo.equals("Normal")) {

                    p = new Producto(
                            nombre,
                            precio
                    );

                } else if (tipo.equals("Descuento")) {

                    double descuento =
                            Double.parseDouble(
                                    txtExtra.getText()
                            );

                    p = new ProductoDescuento(
                            nombre,
                            precio,
                            descuento
                    );

                } else {

                    double impuesto =
                            Double.parseDouble(
                                    txtExtra.getText()
                            );

                    p = new ProductoPremium(
                            nombre,
                            precio,
                            impuesto
                    );
                }

                productos.add(p);

                actualizarLista();

                guardarArchivo();

                limpiarCampos();

                JOptionPane.showMessageDialog(
                        null,
                        "Producto agregado 🔥"
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Error: " + ex.getMessage()
                );
            }
        });

        // =========================
        // VENDER PRODUCTO
        // =========================
        btnVender.addActionListener(e -> {

            int indice =
                    listaProductos.getSelectedIndex();

            if (indice == -1) {

                JOptionPane.showMessageDialog(
                        null,
                        "Selecciona un producto"
                );

                return;
            }

            String cantidadTexto =
                    JOptionPane.showInputDialog(
                            "Cantidad a vender:"
                    );

            try {

                int cantidad =
                        Integer.parseInt(
                                cantidadTexto
                        );

                productos.get(indice)
                        .vender(cantidad);

                actualizarLista();

                guardarArchivo();

                JOptionPane.showMessageDialog(
                        null,
                        "Venta realizada 🦍🔥"
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Error: " + ex.getMessage()
                );
            }
        });

        // =========================
        // REPORTE
        // =========================
        btnReporte.addActionListener(e -> {

            double total = 0;

            for (Producto p : productos) {
                total += p.total();
            }

            lblTotal.setText(
                    "Total generado: $" + total
            );

            JOptionPane.showMessageDialog(
                    null,
                    "Reporte generado 📊"
            );
        });
    }

    // =========================
    // GUARDAR ARCHIVO
    // =========================
    private void guardarArchivo() {

        try {

            BufferedWriter bw =
                    new BufferedWriter(
                            new FileWriter(ARCHIVO)
                    );

            for (Producto p : productos) {

                bw.write(
                        p.getTipo() + ";" +
                        p.nombre + ";" +
                        p.precio + ";" +
                        p.vendidos + ";" +
                        p.getExtra()
                );

                bw.newLine();
            }

            bw.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error guardando archivo"
            );
        }
    }

    // =========================
    // CARGAR ARCHIVO
    // =========================
    private void cargarArchivo() {

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(ARCHIVO)
                    );

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos =
                        linea.split(";");

                String tipo = datos[0];
                String nombre = datos[1];
                double precio =
                        Double.parseDouble(datos[2]);

                int vendidos =
                        Integer.parseInt(datos[3]);

                double extra =
                        Double.parseDouble(datos[4]);

                Producto p;

                if (tipo.equals("Normal")) {

                    p = new Producto(
                            nombre,
                            precio
                    );

                } else if (tipo.equals("Descuento")) {

                    p = new ProductoDescuento(
                            nombre,
                            precio,
                            extra
                    );

                } else {

                    p = new ProductoPremium(
                            nombre,
                            precio,
                            extra
                    );
                }

                p.vendidos = vendidos;

                productos.add(p);
            }

            br.close();

        } catch (Exception e) {

            System.out.println(
                    "No existe archivo aún."
            );
        }
    }

    // =========================
    // ACTUALIZAR LISTA
    // =========================
    private void actualizarLista() {

        modeloLista.clear();

        for (Producto p : productos) {

            modeloLista.addElement(
                    p.toString()
            );
        }
    }

    // =========================
    // LIMPIAR CAMPOS
    // =========================
    private void limpiarCampos() {

        txtNombre.setText("");
        txtPrecio.setText("");
        txtExtra.setText("");
    }

    // =========================
    // MAIN
    // =========================
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new InventarioGUI()
                    .setVisible(true);

        });
    }
}
