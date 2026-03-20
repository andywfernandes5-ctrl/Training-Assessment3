package Module10;

public class ReplaceSpaces {
    public static void main(String[] args) {
        String str = "Hello World Java";
        str = str.replace(" ", "%20");

        System.out.println(str);
    }
}