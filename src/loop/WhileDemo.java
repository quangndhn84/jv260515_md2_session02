package loop;

import java.util.Scanner;

public class WhileDemo {
    public static void main(String[] args) {
        /*
         * Bài toán: Nhập vào các số từ bàn phím, kết thúc khi nhập 0.
         * Tính tích các số vừa nhập
         * */
        Scanner scanner = new Scanner(System.in);
        int multiNumbers = 1;
        int number = 1;
        while (number != 0) {
            multiNumbers *= number;
            System.out.println("Nhập vào 1 số nguyên:");
            number = Integer.parseInt(scanner.nextLine());
        }
        System.out.println("Tích các số vừa nhập là: " + multiNumbers);
    }
}
