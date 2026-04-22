public abstract class Instrumento {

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

    public abstract void tocar();

    public void mostrarInfo() {
        System.out.println("Instrumento: " + nombre);
        System.out.println("Marca: " + marca);
        System.out.println("Año de fabricacion: " + añoFabricacion);
        System.out.println("Precio: $" + precio);
    }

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
        this.precio = precio;
    }
}
