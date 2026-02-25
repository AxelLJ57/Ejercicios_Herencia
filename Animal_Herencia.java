public class Animal_Herencia extends Animal_Prin{
    protected String sonido;

    public Animal_Herencia(String nombre, int edad, String sonido){
        super(nombre, edad);

        this.sonido=sonido;
    }
    @Override
    public void hacerSonido(){
        System.out.println("Nombre: "+this.nombre);
        System.out.println("Edad: "+this.edad);
        System.out.println("Sonido: "+this.sonido);
        System.out.println("-----------------");
    }
}
