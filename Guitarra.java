public class Guitarra extends Instrumento {

    private String tipo;

    public Guitarra(String nombre, String marca, int añoFabricacion, double precio, String tipo) {
        super(nombre, marca, añoFabricacion, precio);
        this.tipo = tipo;
    }

    @Override
    public void tocar() {
        System.out.println("Rasgueo y punteo");
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Tipo: " + tipo);
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
