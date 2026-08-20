public class Personaje {
    String nombre;
    String faccion;
    private int vida;
    boolean esta_vivo = true;
    private int edad;

    public void ingresarEdad(int edad){
        this.edad = edad;
    }

    public void setearVida(int vida) {
        if (vida < 0) {
            this.vida = 0;
        }
        else {
            this.vida = vida;
        }
    }

    public int verVida(){
        return this.vida;
    }
}
