// Estudar a classe String e usar alguns métodos

public class Atv01 {
    public static void main(String[] args) {
        String s1 = new String("Activity");
        String s2 = new String("Object-Oriented Programming");

        // Metodo 1: length
        // Diz o comprimento da String
        System.out.println("Length of the string: "+s1.length());
        System.out.println("Length of the string: "+s2.length());

        // Metodo 2: toUpperCase
        // Tudo em maiúsculo
        System.out.println(s1.toUpperCase());
        System.out.println(s2.toUpperCase());

        // Metodo 3: concat
        // Junta as strings
        System.out.println(s1.concat(" "+s2));

        // Metodo 4: equals
        // Compara se é igual a outra string
        System.out.println("Is it the same? "+s1.equals(s2));

        // Metodo 5: replace
        // Substitui os caracteres
        System.out.println(s1.replace('i', 'o'));

        // Metodo 6: contains
        // Verofica se contém

        System.out.println("Contains? "+s1.contains("Act"));

    }
}
