public class Animal_Prin {
    protected String nombre;
    protected int edad;

    public Animal_Prin(String nombre, int edad){
        this.nombre=nombre;
        this.edad=edad;
    }
    public void hacerSonido(){
        System.out.println("Nombre: "+this.nombre);
        System.out.println("Edad: "+this.edad);
        System.out.println("-----------------");

    }
    
}