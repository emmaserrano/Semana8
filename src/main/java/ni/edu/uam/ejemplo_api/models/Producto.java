package ni.edu.uam.ejemplo_api.models;

public class Producto {

    private Long id;
    private String nombre;
    private double precio;
    private int stock;

    public Producto() {
    }

    public Producto(Long id, String nombre, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // 🔽 MÉTODO PARA CALCULAR DESCUENTO
    public double getDescuento() {
        if (precio > 100) {
            return precio * 0.10; // 10% de descuento
        }
        return 0;
    }

    // 🔽 PRECIO FINAL CON DESCUENTO
    public double getPrecioFinal() {
        return precio - getDescuento();
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}