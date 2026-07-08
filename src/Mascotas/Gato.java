package Mascotas;
public class Gato extends Mascota implements Atendible {
    private boolean esCallejero;
    public Gato (int id, String nombre, int edad, double peso, boolean vacunada, boolean esCallejero){
        super ( id, nombre, edad, peso, vacunada);
        this.esCallejero = esCallejero;
    }
    
    @Override
    public void mostrarDatos(){
        super.mostrarDatos();
        System.out.println("Vive en casa: "+(esCallejero ? "No" : "SI"));
        System.out.println("Especie: Gato");
        System.out.println("-------------------------------------");
    }
    
    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " dice: Miau");
    }
    
    @Override
    public void revisar () {
        System.out.println(getNombre()+" fue revisado por el doctor");
    }
    
    @Override
    public void administrarMedicamento (String medicamento) {
        System.out.println(getNombre()+" recibio el medicamento: "+medicamento);
    }
    
    @Override
    public void darAlta () {
        System.out.println(getNombre()+" fue dado de alta");
    }
}
