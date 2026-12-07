package KICKVENTORYA;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class AgregarStock {

    private Inventario inventario;

    public AgregarStock(Inventario inventario) {
        this.inventario = inventario;
    }

    public void iniciarAgregarStock() {
        if (inventario.estaVacio()) {
            JOptionPane.showMessageDialog(
                    null,
                    "No hay zapatos en el inventario. Añade uno primero.",
                    "Inventario vacío",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        ArrayList<Zapato> lista = inventario.getListaZapatos();

        StringBuilder mensaje = new StringBuilder("Escoge a qué zapatos añadirle stock:\n\n");
        for (int i = 0; i < lista.size(); i++) {
            Zapato z = lista.get(i);
            mensaje.append((i + 1))
                    .append(".- ")
                    .append(z.getMarca())
                    .append(" ")
                    .append(z.getModelo())
                    .append(" (Talla ")
                    .append(String.format("%.1f", z.getTalla()))
                    .append(" | Stock: ")
                    .append(z.getStock())
                    .append(")\n");
        }
        mensaje.append("\nEscribe el número:");

        String entradaNumero = JOptionPane.showInputDialog(
                null,
                mensaje.toString(),
                "Agregar Stock",
                JOptionPane.QUESTION_MESSAGE
        );

        if (entradaNumero == null) {
            return;
        }

        int indice;
        try {
            indice = Integer.parseInt(entradaNumero.trim()) - 1;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Debes escribir un número válido.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (indice < 0 || indice >= lista.size()) {
            JOptionPane.showMessageDialog(
                    null,
                    "Ese número no corresponde a ningún zapato.",
                    "Número no válido",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        Zapato zapatoSeleccionado = lista.get(indice);

        String entradaCantidad = JOptionPane.showInputDialog(
                null,
                "Zapato elegido:\n"
                + (indice + 1) + ".- " + zapatoSeleccionado.getMarca() + " " + zapatoSeleccionado.getModelo()
                + "\nStock actual: " + zapatoSeleccionado.getStock()
                + "\n\n¿Cuántos pares quieres añadir?",
                "Cantidad a agregar",
                JOptionPane.QUESTION_MESSAGE
        );

        if (entradaCantidad == null) {
            return;
        }

        try {
            int cantidad = Integer.parseInt(entradaCantidad.trim());
            if (cantidad > 0) {
                zapatoSeleccionado.agregarStock(cantidad);
                JOptionPane.showMessageDialog(
                        null,
                        "¡Stock actualizado!\n"
                        + (indice + 1) + ".- " + zapatoSeleccionado.getMarca() + " " + zapatoSeleccionado.getModelo()
                        + "\nNuevo stock: " + zapatoSeleccionado.getStock() + " par(es).",
                        "Éxito",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                        null,
                        "La cantidad debe ser mayor a 0.",
                        "Cantidad inválida",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Ingresa un número entero válido.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}