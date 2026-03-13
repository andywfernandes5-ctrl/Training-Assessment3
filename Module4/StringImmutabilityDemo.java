package Module4;

public class StringImmutabilityDemo {

    public static void main(String[] args) {

        String s = "Hello";
        s.concat(" World");

        System.out.println(s);
    }
}
