package Module5;

public class TryCatchFinallyDemo {

    public static void main(String[] args) {

        try {
            int num = 10 / 0;
        }

        catch (Exception e) {
            System.out.println("Exception occurred");
        }

        finally {
            System.out.println("Finally block executed");
        }
    }
}