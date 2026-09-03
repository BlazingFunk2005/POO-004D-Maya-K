public class Publicacion {
    private String id;
    private String autor;
    private String fechaCreacion;
    int likes;
    protected boolean estaActiva;

    Publicacion(String id, String autor){
        this.id = id;
        this.autor = autor;
        this.likes = 0;
    }

    void setAutor(String nombreRecibido){
        if(nombreRecibido.length() > 20) {
            System.out.println("El nombre no puede exceder 20 characteres");
        }
        else{
            this.autor = nombreRecibido;
        }
    }
    String getAutor(){
        return this.autor;
    }

    public void darLike(){
        this.likes += 1;
    }

    public int getLikes(){
        return this.likes;
    }
}
