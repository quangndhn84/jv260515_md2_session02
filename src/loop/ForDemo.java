package loop;

public class ForDemo {
    public static void main(String[] args) {
        /*
         * Tính tổng các số nguyên từ 1 đến 10
         * --> Giải pháp:
         *   - Kỹ thuật tính tổng: đặt 1 biến tổng với giá trị khởi tạo = 0
         *   - Sử dụng vòng lặp lặp từ 1--> 10: mỗi vòng lặp cộng dồn giá trị vào tổng
         * */
        int sumNumbers = 0;
        for (int i = 1; i <= 10; i++) {
            sumNumbers += i;
        }
        System.out.println("Tổng các số từ 1-10 là: " + sumNumbers);
        /*
         *  Tìm điểm trung bình trong khoảng 0-10, sử dụng vòng lặp for
         * */
        int i, j;
        for (i = 0, j = 10; i < j; i++, j--) {
        }
        System.out.println("Điểm trung bình giữa 0-10 là: " + i);

    }
}
