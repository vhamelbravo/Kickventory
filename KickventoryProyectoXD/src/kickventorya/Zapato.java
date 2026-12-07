package KICKVENTORYA;

public class Zapato {
    private String marca;
    private String modelo;
    private double talla;
    private double precio;
    private int stock;

    public Zapato(String marca, String modelo, double talla, double precio, int stock) {
        this.marca = marca;
        this.modelo = modelo;
        this.talla = talla;
        this.precio = precio;
        this.stock = stock;
    }

    public boolean vender(int cantidad) {
        if (cantidad > 0 && cantidad <= this.stock) {
            this.stock -= cantidad;
            return true;
        }
        return false;
    }

    public void agregarStock(int cantidad) {
        if (cantidad > 0) {
            this.stock += cantidad;
        }
    }

    public double calcularTotalVenta(int cantidad) {
        return cantidad * this.precio;
    }

    public double getValorTotalInventario() {
        return this.precio * this.stock;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public double getTalla() {
        return talla;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    @Override
    public String toString() {
        return String.format("%s %s | Talla: %.1f | Precio: $%.2f | Stock: %d",
                marca, modelo, talla, precio, stock);
    }
}