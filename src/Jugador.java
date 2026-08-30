public class Jugador {
    String nombre;
    String apellido;
    private int edad;
    String club;
    private int pase;
    private int resistencia;
    private int velocidad;
    

   public boolean validarNombre(String nombre){
    if (nombre.length() < 1){
        System.out.println("Ingresa un nombre con una longitud mayor a 0.");
        this.nombre = nombre;
        return false;
    }
    else{
        return true;
    }


}
}


