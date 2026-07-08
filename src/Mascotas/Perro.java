package Mascotas;
public class Perro extends Mascota implements Atendible {
    private String raza;
    public Perro(int id, String nombre, int edad, double peso, boolean vacunada, String raza){
        super(id, nombre,edad, peso, vacunada);
        this.raza = raza;
    }

    public String getRaza() {
        return raza;
    }
    
    @Override
    public void mostrarDatos(){
        super.mostrarDatos();
        System.out.println("Raza: "+raza);
        System.out.println("Especie: Perro");
    }
    
    @Override
    public void hacerSonido () {
        System.out.println(getNombre() + " dice: Guau guau");
    }
    
    //Metodos de la interfaz que se llama Atendible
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
