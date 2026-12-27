import java.util.Random;
public class GenerateRandomNum {
    public static void main(String[] args) {
        Random r = new Random();
        System.out.println(r.nextInt(100) + 1);
    }
}