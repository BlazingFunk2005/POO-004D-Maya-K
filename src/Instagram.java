import java.util.Scanner;

public class Instagram {
    public static void main(String[] args) {
        crearPublicacion();
    }
    Scanner sc = new Scanner(System.in);

    static void crearPublicacion(){
        Publicacion publicacion_maya = new Publicacion("1", "Maya");
        publicacion_maya.darLike();
        publicacion_maya.darLike();
        publicacion_maya.darLike();


        Publicacion publicacion_profe = new Publicacion("2", "Profe");
        publicacion_profe.darLike();
        publicacion_profe.darLike();
        publicacion_profe.darLike();
        publicacion_profe.darLike();
        publicacion_profe.darLike();
        publicacion_profe.darLike();
        publicacion_profe.darLike();
        publicacion_profe.darLike();
        publicacion_profe.darLike();
        publicacion_profe.darLike();

        Publicacion publicacion_alan = new Publicacion("3", "Alan");
        publicacion_alan.darLike();
        publicacion_alan.darLike();

        System.out.println("Los autores son: ");
        System.out.println(publicacion_maya.getAutor());
        System.out.println(publicacion_profe.getAutor());
        System.out.println(publicacion_alan.getAutor());

        System.out.println("Los likes son: ");
        System.out.println(publicacion_maya.getAutor() + ": " + publicacion_maya.getLikes());
        System.out.println(publicacion_maya.getAutor() + ": " + publicacion_profe.getLikes());
        System.out.println(publicacion_maya.getAutor() + ": " + publicacion_alan.getLikes());
    }
}

// TODOCODE para repasar