import java.util.Random;
import java.util.Scanner;

public class Session_5_b4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String ListRandom = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();

        int n;
        do {
            System.out.print("Nhập 1 số nguyên (1-1000): ");
            n = Integer.parseInt(scanner.nextLine());
            if (n < 1 || n > 1000)
                System.out.println("Giới hạn 1 -> 1000 thôi");
            else {
                for (int i = 0; i < n; i++) {
                    int index = random.nextInt(ListRandom.length());
                    sb.append(ListRandom.charAt(index));
                }
                System.out.println(sb);
            }
        } while (n < 1 || n > 1000);
    }
}
