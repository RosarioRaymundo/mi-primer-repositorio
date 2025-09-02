import java.util.Scanner;

class principal{
	public static void main(String[] args){
	 Scanner entrada = new Scanner(System.in);

    String nombre;
    String [] peliculas = new String [11];
    int personas;
    int [] [] datos;
    int puntuacion = 0;


    do{

		System.out.println("Ingrese su Nombre");
		nombre = entrada.nextLine();

	}while(nombre == "");
    System.out.println("BIENVENID@ " +nombre);
    System.out.println("¿Cuantas personas del grupo desean votar?");
    personas = entrada.nextInt();

    
    peliculas[0]= "La Calabaza Magica";
    peliculas[1]= "El Hombre Arana";
    peliculas[2]= "Matilda";
    peliculas[3]= "Siempre a tu Lado";
    peliculas[4]= "Sing";
    peliculas[5]= "Zootopia";
    peliculas[6]= "El Sonido de la Libertad";
    peliculas[7]= "El nino de Pijama con Rayas";
    peliculas[8]= "El Conjuro";
    peliculas[9]= "Rapidos y Furiosos";
    System.out.println("----------PELICULAS DISPONIBLES PARA VOTAR----------");

        datos = new int [personas][10];

    for (int i = 0; i < personas; i++){
        System.out.println("Persona # " + (i+1));
        
        for (int j = 0; j < 10; j++){
            do{
            System.out.println("Ingrese la puntuacion de 1-5 de la pelicula " + peliculas[j]);
            puntuacion = entrada.nextInt();
            if(puntuacion<1 || puntuacion>5){
                 System.out.println("Ingrese una puntuacion valida");
            }
            }while (puntuacion<1 || puntuacion>5);
            datos[i][j] = puntuacion;
        }
    }

      

}
}
