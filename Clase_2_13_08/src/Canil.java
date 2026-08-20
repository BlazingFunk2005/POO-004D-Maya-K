public class Canil {

    public static void main(String[] args) {
        System.out.println("*** Bienvenido al Canil ***");

        Perro perro_del_profe = new Perro();
        perro_del_profe.nombreDePerro = "Gimli";
        perro_del_profe.edadDePerro = 6;
        perro_del_profe.pesoDePerro = 40;
        perro_del_profe.tiene_vacuna = false;

        Perro Brooklyn = new Perro();
        Brooklyn.nombreDePerro = "Brooklyn";
        Brooklyn.edadDePerro = 12;
        Brooklyn.pesoDePerro = 4.2;
        Brooklyn.tiene_vacuna = true;

        if (Brooklyn.edadDePerro > 2) {
            System.out.println("El perro " + Brooklyn.nombreDePerro + " tiene mas de dos años!");
        }
        else {
            System.out.println("El perro tiene menos de 2 años");
        }

        if (Brooklyn.pesoDePerro > 20) {
            System.out.println("El perro " + Brooklyn.nombreDePerro + " es pesado!");
        }
        else {
            System.out.println("El perro es ligerito");
        }


        System.out.println("*** Gracias por su visita ***");
    }
    
}
