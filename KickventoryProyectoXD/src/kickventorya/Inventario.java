package KICKVENTORYA;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Inventario {
    private ArrayList<Zapato> listaZapatos;

    public Inventario() {
        this.listaZapatos = new ArrayList<>();
    }

    public void agregarZapato(Zapato zapato) {
        listaZapatos.add(zapato);
    }

    public ArrayList<Zapato> getListaZapatos() {
        return listaZapatos;
    }

    public void setListaZapatos(ArrayList<Zapato> listaZapatos) {
        if (listaZapatos != null) {
            this.listaZapatos = listaZapatos;
        }
    }

    public boolean estaVacio() {
        return listaZapatos.isEmpty();
    }

    public String obtenerTextoInventario() {
        StringBuilder sb = new StringBuilder("=== INVENTARIO GENERAL ===\n");
        if (listaZapatos.isEmpty()) {
            sb.append("El inventario está vacío.");
            return sb.toString();
        }

        double valorTotalGlobal = 0;
        int totalParesGlobal = 0;

        for (int i = 0; i < listaZapatos.size(); i++) {
            Zapato z = listaZapatos.get(i);
            sb.append(i + 1).append(". ").append(z).append("\n");
            valorTotalGlobal += z.getValorTotalInventario();
            totalParesGlobal += z.getStock();
        }

        sb.append("----------------------------------------\n");
        sb.append("Modelos distintos: ").append(listaZapatos.size()).append("\n");
        sb.append("Total de pares: ").append(totalParesGlobal).append("\n");
        sb.append(String.format("VALOR TOTAL: $%.2f", valorTotalGlobal));
        return sb.toString();
    }

    public String procesarVenta(int indice, int cantidad) {
        if (indice < 0 || indice >= listaZapatos.size()) {
            return "Número de zapato no válido.";
        }

        Zapato elegido = listaZapatos.get(indice);
        if (elegido.vender(cantidad)) {
            double total = elegido.calcularTotalVenta(cantidad);
            DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            String fechaActual = LocalDateTime.now().format(formatoFecha);

            return "REPORTE DE VENTA\n"
                    + "Fecha/Hora: " + fechaActual + "\n"
                    + "Producto: " + elegido.getMarca() + " " + elegido.getModelo() + "\n"
                    + String.format("Talla: %.1f\n", elegido.getTalla())
                    + String.format("Precio unitario: $%.2f\n", elegido.getPrecio())
                    + "Cantidad: " + cantidad + " par(es)\n"
                    + "----------------------------------------\n"
                    + String.format("TOTAL COBRADO: $%.2f\n", total)
                    + "Stock restante: " + elegido.getStock() + " par(es)";
        } else {
            return "Stock insuficiente o cantidad inválida. Solo quedan: " + elegido.getStock();
        }
    }
}