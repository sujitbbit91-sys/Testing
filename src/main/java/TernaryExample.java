public class TernaryExample {

    public static void main(String[] args) {
        int digit = 11;
        String result = (digit % 2 == 0) ? "1" : "2";

        System.out.println(digit + " is " + result);
    }
}

