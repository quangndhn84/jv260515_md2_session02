package loop;

public class ForeachDemo {
    public static void main(String[] args) {
        int[] numbers = {1, 7, 4, 9, 5};
        //In ra phần tử có giá trị lớn nhất và nhỏ nhất trong mảng
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        for (int element : numbers) {
            if (element < min) {
                min = element;
            }
            if (element > max) {
                max = element;
            }
        }
        System.out.printf("Giá trị lớn nhất: %d - Nhỏ nhất: %d\n", max, min);
    }
}
