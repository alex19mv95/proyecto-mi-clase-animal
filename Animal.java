/**
 * Clase que define a un animal
 * @author Alejandro Martínez
 * @version 1.0
 **/
 
 public class Animal {
    
    // Dice cual es el nombre del animal
    private String nombre;
    // Dice las presas que ha comido el animal
    private int presas;
    // Dice si el animal tiene hambre
    private boolean hambre;
    
    /**
     *  Contructor de la clase animal.
     *  @param nombreDelAnimal define el nombre del animal
     *  @param numeroDePresas define el número de presas que ha comido el animal
     */
    public Animal (String nombreDelAnimal, int numeroDePresas) {
        nombre = nombreDelAnimal;
        presas = numeroDePresas;
        hambre = true;
    }
    
    /**
     *  Método getter para obtener el nombre del animal
     *  @return Devuelve el nombre del animal
     */
    public String getNombre() {
        return nombre;
    }
    
    /**
     *  Método getter para obtener las presas que ha comido el animal
     *  @return Devuelve el número de presas que ha comido el animal
     */
        public int getPresas() {
            return presas;
    }
    
    /**
     *  Método getter para saber si el animal tiene hambre
     *  @return Devuelve el valor que indica si el animal tiene o no hambre
     */
        public boolean getHambre() {
            return hambre;
    }
    
    /**
     * Método que cambia el valor del nombre del animal
     * @param nuevoNombre es el nuevo nombre que va a recibir el animal
     */
    public void setNombre(String nuevoNombre) {
        nombre = nuevoNombre;
    }
    
    /**
     *  Método para aumentar la cantidad de presas que se ha comido el animal
     *  @param nuevaPresa indica la cantidad de nuevas presas que se ha comido el animal
     */
    public void aumentarPresas(int nuevaPresa) {
        presas = presas + nuevaPresa;
    }
    
    /**
     *  Método para cambiar el estado de hambre del animal
     */
    public void alternarEstadoDelHambre() {
        if (hambre == true) {
            hambre = false;
        } else {
            hambre = true;
        }
    }
    
    public void imprimirDetalles() {
        String estadoHambre = "";
        if (hambre){
            estadoHambre = "Tiene hambre";
        } else {
            estadoHambre = "No tiene hambre";
        }
        System.out.println("Nombre: " + nombre + "| Presas: " + presas + "| Hambre: " + estadoHambre);
    }
    
    public String estadoDelAnimal() {
        String estadoHambre = "";
        if (hambre){
            estadoHambre = "Tiene hambre";
        } else {
            estadoHambre = "No tiene hambre";
        }
        return "Nombre: " + nombre + "| Presas: " + presas + "| Hambre: " + estadoHambre;
    }
    
    
}