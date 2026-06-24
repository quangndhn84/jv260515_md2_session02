package jumps;

public class Demo {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            if (i == 2) {
                continue;
            }
            System.out.println("Giá trị i hiện tại là: " + i);
        }
        int sumNumbers = addTwoNumbers(5,7);
        System.out.println("Tổng 2 số là: "+sumNumbers);
    }

    public static int addTwoNumbers(int firstNumber, int secondNumber) {
        return firstNumber + secondNumber;
    }
}
