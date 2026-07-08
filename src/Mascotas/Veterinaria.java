package Mascotas;
import java.util.ArrayList;
public class Veterinaria {

    public static void main(String[] args) {
        //Ahora el medico quiere saber en que habitacion esta cada paciente
        /*Habitacion 1:
        Max
        Nemo
        
        Habitacion 2
        Luna
        Copito*/
        
        //Paso 1: de acuerdo con lo que ya conocen
        ArrayList <Mascota> habitacion1 = new ArrayList<>();
        ArrayList <Mascota> habitacion2 = new ArrayList<>();
        ArrayList <Mascota> habitacion3 = new ArrayList<>();
        
        //A cada habitacion le vamos a agregar diferentes mascotas
        habitacion1.add(new Perro (1, "Max",5,12,true,"Labrador"));
        
        //habitacion1.add(new Mascota());
        
//        habitacion1.get(1).setId(2);
//        habitacion1.get(1).setNombre("Nemo");
//        habitacion1.get(1).setEdad(1);
//        habitacion1.get(1).setPeso(0.05);
//        habitacion1.get(1).setVacunada(false);
        
        habitacion2.add(new Gato (3, "Luna",2,3,false,true));
//        Mascota copito = new Mascota ("Copito", "Gato");
//        copito.setId(4);
//        copito.setEdad(1);
//        copito.setPeso(1.3);
//        copito.setVacunada(false);
//        //add para copito en habitacion2
//        habitacion2.add(copito);
        
        habitacion3.add(new Perro (4, "Rocky",4,3.5,true,"Doberman"));
        
        //Creando el hospital
        //Ajustar, crear algo como: 
        ArrayList<ArrayList<Mascota>> hospital = new ArrayList <> ();
        hospital.add(habitacion1);
        hospital.add(habitacion2);
        hospital.add(habitacion3);
        
        //Apartado de invocaciond de metodos
        System.out.println("------HOSPITAL-------");
        imprimirHospital(hospital);
        hacerSonidosHospital(hospital);
        //esto es polimorfismo, una misma instruccion, diferente comportamiento
        
        //aqui empieza el uso de la interfaz
        System.out.println("--------TRATAMIENTOS Y REVISION-----------");
        habitacion1.get(0).revisar();
        habitacion1.get(0).administrarMedicamento("Amoxicilina");
        habitacion1.get(0).revisar();
        habitacion1.get(0).darAlta();
    }
    
    //Creacion de metodos de clase
    //1. Imprimir el hospital
    public static void imprimirHospital(ArrayList<ArrayList<Mascota>> hospital){
        for (int i = 0; i < hospital.size(); i++) {
            System.out.println("-----------------------------------------------");
            System.out.println("Habitacion "+(i+1));
            System.out.println("No. de Mascotas: "+hospital.get(i).size());
            System.out.println("-----------------------------------------------");
            for (int j = 0; j < hospital.get(i).size(); j++) {
                System.out.println("Paciente no. "+(j+1));
                hospital.get(i).get(j).mostrarDatos();
            }
        }
    }
    
    //2. Buscar mascota por ID en tooooodo el hospital
    public static void buscarMascotaPorId(ArrayList<ArrayList<Mascota>> hospital, int idBuscar){
        for (int i = 0; i < hospital.size(); i++){
            for (int j = 0; j < hospital.get(i).size(); j++){
                if (hospital.get(i).get(j).getId() == idBuscar) {
                    System.out.println("Mascota encontrada en habitacion "+(i+1));
                    hospital.get(i).get(j).mostrarDatos();
                    return;
                }
            }
        }
        System.out.println("Mascota no encontrada con el ID: "+idBuscar);
    }
    
    //Sobrecarga, pero buscando por nombre
    public static void buscarMascotaPorId (ArrayList<ArrayList<Mascota>> hospital, String nombreBuscar){
        for (int i = 0; i < hospital.size(); i++){
            for (int j = 0; j < hospital.get(i).size(); j++){
                if (hospital.get(i).get(j).getNombre().equalsIgnoreCase(nombreBuscar)) {
                    System.out.println("Mascota encontrada en la habitacion "+(i+1));
                    hospital.get(i).get(j).mostrarDatos();
                    return;
                }
            }
        }
        System.out.println("No existe mascota registrada con el nombre: "+nombreBuscar);
    }
    
    public static void eliminarMascotaPorId (ArrayList<ArrayList<Mascota>> hospital, int idEliminar){
        for (int i = 0; i < hospital.size(); i++) {
            for (int j = 0; j < hospital.get(i).size(); j++){
                if (hospital.get(i).get(j).getId() == idEliminar) {
                    hospital.get(i).remove(j);
                    System.out.println("Mascota eliminada correctamente");
                    return;
                }
            }
        }
        System.out.println("Mascota no encontrada con el ID "+idEliminar);
    }
    
    public static void actualizarIds (ArrayList<ArrayList<Mascota>> hospital){
        int idActualizado = 1;
        for (int i = 0; i < hospital.size(); i++) {
            for (int j = 0; j < hospital.get(i).size(); j++) {
                hospital.get(i).get(j).setId(idActualizado);
                idActualizado++;
            }
        }
    }
    
    public static void hacerSonidosHospital (ArrayList<ArrayList<Mascota>> hospital) {
        System.out.println("----------SONIDOS DEL HOSPITAL-----------");
        for (int i = 0; i < hospital.size(); i++) {
            for (int j = 0; j < hospital.get(i).size(); j++) {
                hospital.get(i).get(j).hacerSonido();
            }
        }
    }
    
}
