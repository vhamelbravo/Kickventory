package KICKVENTORYA;

import javax.swing.JOptionPane;

public class KickventoryA {

    public static void main(String[] args) {
        Inventario inventario = new Inventario();
        ArchivoInventario archivo = new ArchivoInventario("inventario_kickventory.txt");
        inventario.setListaZapatos(archivo.cargar());

        AgregarStock agregarStock = new AgregarStock(inventario);

        String[] opciones = {
            "1. Añadir zapatos",
            "2. Consultar inventario",
            "3. Vender producto",
            "4. Agregar stock",
            "5. Salir"
        };

        int seleccion;
        do {
            seleccion = JOptionPane.showOptionDialog(
                    null,
                    "=== MENÚ DE KICKVENTORY ===\nSelecciona una opción:",
                    "Kickventory",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            switch (seleccion) {
                case 0: // 1. Añadir zapatos
                    try {
                        String marca = JOptionPane.showInputDialog(null, "Marca del zapato:", "Añadir zapatos", JOptionPane.QUESTION_MESSAGE);
                        if (marca == null) break;

                        String modelo = JOptionPane.showInputDialog(null, "Modelo del zapato:", "Añadir zapatos", JOptionPane.QUESTION_MESSAGE);
                        if (modelo == null) break;

                        String txtTalla = JOptionPane.showInputDialog(null, "Talla (ej. 26.5):", "Añadir zapatos", JOptionPane.QUESTION_MESSAGE);
                        if (txtTalla == null) break;
                        double talla = Double.parseDouble(txtTalla.trim());

                        String txtPrecio = JOptionPane.showInputDialog(null, "Precio unitario ($):", "Añadir zapatos", JOptionPane.QUESTION_MESSAGE);
                        if (txtPrecio == null) break;
                        double precio = Double.parseDouble(txtPrecio.trim());

                        String txtStock = JOptionPane.showInputDialog(null, "Cantidad en stock:", "Añadir zapatos", JOptionPane.QUESTION_MESSAGE);
                        if (txtStock == null) break;
                        int stock = Integer.parseInt(txtStock.trim());

                        Zapato nuevoZapato = new Zapato(marca, modelo, talla, precio, stock);
                        inventario.agregarZapato(nuevoZapato);
                        archivo.guardar(inventario.getListaZapatos());

                        JOptionPane.showMessageDialog(
                                null,
                                "¡Zapato añadido con éxito!\n\n" + inventario.obtenerTextoInventario(),
                                "Kickventory - Registrado",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Dato numérico inválido. Intenta de nuevo.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                    break;

                case 1: // 2. Consultar inventario
                    JOptionPane.showMessageDialog(
                            null,
                            inventario.obtenerTextoInventario(),
                            "Inventario General",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                    break;

                case 2: // 3. Vender producto
                    if (inventario.estaVacio()) {
                        JOptionPane.showMessageDialog(null, "No hay zapatos en el inventario.", "Aviso", JOptionPane.WARNING_MESSAGE);
                        break;
                    }
                    try {
                        String txtNum = JOptionPane.showInputDialog(
                                null,
                                inventario.obtenerTextoInventario() + "\nEscribe el número del zapato a vender:",
                                "Vender producto",
                                JOptionPane.QUESTION_MESSAGE
                        );
                        if (txtNum == null) break;
                        int numero = Integer.parseInt(txtNum.trim()) - 1;

                        String txtCant = JOptionPane.showInputDialog(
                                null,
                                "Cantidad de pares a vender:",
                                "Vender producto",
                                JOptionPane.QUESTION_MESSAGE
                        );
                        if (txtCant == null) break;
                        int cantidad = Integer.parseInt(txtCant.trim());

                        String resultadoVenta = inventario.procesarVenta(numero, cantidad);
                        archivo.guardar(inventario.getListaZapatos());
                        JOptionPane.showMessageDialog(null, resultadoVenta, "Reporte de Venta", JOptionPane.INFORMATION_MESSAGE);
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Ingresa un número válido.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                    break;

                case 3: // 4. Agregar stock
                    agregarStock.iniciarAgregarStock();
                    archivo.guardar(inventario.getListaZapatos());
                    break;

                case 4: // 5. Salir
                case JOptionPane.CLOSED_OPTION:
                    archivo.guardar(inventario.getListaZapatos());
                    JOptionPane.showMessageDialog(null, "Saliendo de Kickventory...", "Hasta luego", JOptionPane.INFORMATION_MESSAGE);
                    break;
            }
        } while (seleccion != 4 && seleccion != JOptionPane.CLOSED_OPTION);
    }
}