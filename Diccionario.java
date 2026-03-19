import java.util.HashMap;



public class Diccionario {

		private HashMap<String, String> palabras;

	    public Diccionario() {
	        palabras = new HashMap<>();
	        cargarPalabras();
	    }

	    private void cargarPalabras() {
	        palabras.put("casa", "house");
	        palabras.put("perro", "dog");
	        palabras.put("gato", "cat");
	        palabras.put("libro", "book");
	        palabras.put("agua", "water");
	        palabras.put("comida", "food");
	        palabras.put("escuela", "school");
	        palabras.put("maestro", "teacher");
	        palabras.put("coche", "car");
	        palabras.put("ciudad", "city");
	        palabras.put("amigo", "friend");
	        palabras.put("familia", "family");
	        palabras.put("mesa", "table");
	        palabras.put("silla", "chair");
	        palabras.put("puerta", "door");
	        palabras.put("ventana", "window");
	        palabras.put("sol", "sun");
	        palabras.put("luna", "moon");
	        palabras.put("mar", "sea");
	        palabras.put("cielo", "sky");
	    }

	    public HashMap<String, String> getPalabras() {
	        return palabras;
	    }
	
}
