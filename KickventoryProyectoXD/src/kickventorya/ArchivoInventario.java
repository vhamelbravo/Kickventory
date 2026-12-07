package KICKVENTORYA;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ArchivoInventario {

    private final String nombreArchivo;

    public ArchivoInventario(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public void guardar(ArrayList<Zapato> lista) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo))) {
            for (Zapato z : lista) {
                String linea = z.getMarca() + "|"
                        + z.getModelo() + "|"
                        + z.getTalla() + "|"
                        + z.getPrecio() + "|"
                        + z.getStock();
                bw.write(linea);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo: " + e.getMessage());
        }
    }

    public ArrayList<Zapato> cargar() {
        ArrayList<Zapato> cargados = new ArrayList<>();
        File archivo = new File(nombreArchivo);

        if (!archivo.exists()) {
            return cargados;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split("\\|");
                if (partes.length == 5) {
                    String marca = partes[0];
                    String modelo = partes[1];
                    double talla = Double.parseDouble(partes[2]);
                    double precio = Double.parseDouble(partes[3]);
                    int stock = Integer.parseInt(partes[4]);
                    cargados.add(new Zapato(marca, modelo, talla, precio, stock));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error al cargar el archivo: " + e.getMessage());
        }

        return cargados;
    }
}