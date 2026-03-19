import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Juego {
	
	private Diccionario diccionario;
    private int correctas;
    private int incorrectas;

    public Juego(Diccionario diccionario) {
        this.diccionario = diccionario;
        this.correctas = 0;
        this.incorrectas = 0;
    }

    public void iniciar() {
        List<String> palabras = new ArrayList<>(diccionario.getPalabras().keySet());
        Collections.shuffle(palabras);

        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            String palabra = palabras.get(i);
            String traduccion = diccionario.getPalabras().get(palabra);

            System.out.print("Traduce '" + palabra + "': ");
            String respuesta = scanner.nextLine().toLowerCase();

            if (respuesta.equals(traduccion)) {
                System.out.println("correcto");
                correctas++;
            } else {
                System.out.println("incorrecto es: " + traduccion);
                incorrectas++;
            }
        }
        scanner.close();
        mostrarResultados();
    }

    private void mostrarResultados() {
        System.out.println("\nResultados:");
        System.out.println("Correctas: " + correctas);
        System.out.println("Incorrectas: " + incorrectas);
    }

}
