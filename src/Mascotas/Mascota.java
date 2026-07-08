package Mascotas;

public abstract class Mascota implements Atendible {
    //obliga a que las clases hijas definan su propio comportamiento
    //Base, Clase padre
    private int id;
    private String nombre;
    private int edad;
    private double peso;
    private boolean vacunada;

    // Constructor
    public Mascota(int id, String nombre,int edad, double peso, boolean vacunada) {
        this.id = id;
        this.nombre = nombre;
        //this.especie = especie;
        //this.raza = raza;
        this.edad = edad;
        this.peso = peso;
        this.vacunada = vacunada;
    }
    
    //Sobrecarga, mismo nombre, diferentes parametros
    public Mascota (String nombre, String especie){
        id = 0;
        this.nombre = nombre;
        //this.especie = especie;
        //raza = "Sin especificar";
        edad = 0;
        peso = 0;
        vacunada = false;
    }
    /*
    public Mascota (){
        id = 0;
        nombre = "";
        //especie = "";
        //raza = "";
        edad = 0;
        peso = 0;
        vacunada = false;
    }
*/
    // Métodos Getters (getId y los demás para poder acceder a los datos)
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

//    public String getEspecie() {
//        return especie;
//    }
    
    public int getEdad(){
        return edad;
    }

    public boolean isVacunada() { // El "get" de un boolean se suele escribir como "is"
        return vacunada;
    }

//    public String getRaza() {
//        return raza;
//    }

//    public void setRaza(String raza) {
//        this.raza = raza;
//    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

//    public void setEspecie(String especie) {
//        this.especie = especie;
//    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setVacunada(boolean vacunada) {
        this.vacunada = vacunada;
    }
    
    //Métodos propios de la clase
    public void vacunar (){
        vacunada = true;
    }
    
    //Sobrecarga de metodos
    public void mostrarDatos() {
        System.out.println("ID: "+id);
        System.out.println("Nombre: "+nombre);
       // System.out.println("Especie: "+especie);
        //System.out.println("Raza: "+raza);
        System.out.println("Edad: "+edad);
        System.out.println("Peso: "+peso);
        System.out.println("Vacunada: "+(vacunada ? "Si" : "No"));
    }
    
    //Sobrecarga
    public void mostrarDatos(boolean mostrarPeso) {
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        //System.out.println("Especie: " + especie);
        //System.out.println("Raza: " + raza);
        System.out.println("Edad: " + edad);
        if(mostrarPeso){
            System.out.println("Peso: "+peso+" kg");
        }
        System.out.println("Vacunada: "+(vacunada ? "Si" : "No"));
        System.out.println("--------------------------------------------------");
    }
    
    public int calcularEdadHumana(){
        return edad * 7;
    }
    
    public abstract void hacerSonido ();
    //obligo a que todas las mascotas hagan un sonido
}
