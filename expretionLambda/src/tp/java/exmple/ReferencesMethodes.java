package tp.java.exmple;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class ReferencesMethodes {
    public static void main(String[] args) {
        List<String> noms = Arrays.asList("Alice", "Bob", "Charlie");
        
        // Référence à une méthode statique
        Function<String, Integer> longueur = String::length;
        System.out.println("Longueur de 'Alice' : " + longueur.apply("Alice"));
        
        // Référence à une méthode d'instance
        String exemple = "Bonjour";
        Function<String, String> upper = String::toUpperCase;
        System.out.println("Uppercase : " + upper.apply("exemple"));
        
        // Référence à un constructeur
        Function<String, String> stringBuilder = String::new;
        System.out.println("SB : " + stringBuilder.apply("Test"));
    }
}