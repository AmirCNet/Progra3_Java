public class Trompeta extends Instrumento {

    private String material;

    public Trompeta(String nombre, String marca, int añoFabricacion, double precio, String material) {
        super(nombre, marca, añoFabricacion, precio);
        this.material = material;
    }

    @Override
    public void tocar() {
        System.out.println("Soplando");
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Material: " + material);
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }
}
