public class Personaje {

    String nombre;
    String faccion;
    private int vida;
    boolean esta_vivo = true;

    String[] palabrasProhibidas = {"Peepee", "Poopoo"};

    public void chequearNombre(String nombre) {
        for (int i = 0; i < 2; i++){
            boolean verificador = nombre.equals(palabrasProhibidas[i]);
            System.out.println(verificador);
            if (verificador == true){
                System.out.println("Why?");
                this.nombre = "[FILTRADO]";
                break;
            }
            else if (verificador == false){
                System.out.println("Capitan Clark");
                this.nombre = nombre;
            }

        }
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
