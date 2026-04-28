public class Instrumento implements Tocable {

    private String nombre;
    private String marca;
    private int añoFabricacion;
    private double precio;

    public Instrumento(String nombre, String marca, int añoFabricacion, double precio) {
        this.nombre = nombre;
        this.marca = marca;
        this.añoFabricacion = añoFabricacion;
        this.precio = precio;
    }

    public void tocar() {
        System.out.println("Tocando el instrumento: " + nombre);
    }

    public void mostrarInfo() {
        System.out.println("Instrumento: " + this.nombre);
        System.out.println("Marca: " + this.marca);
        System.out.println("Año de fabricacion: " + this.añoFabricacion);
        System.out.println("Precio: $" + this.precio);
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getMarca() {
        return marca;
    }

    public int getAñoFabricacion() {
        return añoFabricacion;
    }

    public double getPrecio() {
        return precio;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setAñoFabricacion(int añoFabricacion) {
        this.añoFabricacion = añoFabricacion;
    }

    public void setPrecio(double precio) {
        if (precio >= 0) {
            this.precio = precio;
        } else {
            System.out.println("Error: el precio no puede ser negativo.");
        }
    }
}
