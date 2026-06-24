package decision_marking;

import java.util.Scanner;

public class IfDemo {
    public static void main(String[] args) {
        /*
         * Bài toán: Tính tiền vé xe bus
         *   1. Nhỏ hơn 6 tuổi hoặc lớn hơn 60 tuổi: miễn phí vé xe bus
         *   2. Từ 6 tuổi đến dưới 18 tuổi: Giảm giá 50% vé xe bus
         *   3. Từ 18 tuổi ến 60 tuổi: không được giảm giá
         * Biết vé xe bus là: 20.000 VNĐ
         * */
        //1. Nhập vào tuổi người sử dụng xe bus, kiểm tra xem có được miễn phí hay không
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập vào tuổi của bạn:");
        int age = Integer.parseInt(scanner.nextLine());
        //Kiểm tra xem có được miến phí vé hay không
        /*
         *   TH1: < 6 tuổi
         *   TH2: > 60 tuổi
         * */
        if (age < 6 || age > 60) {
            System.out.println("Bạn được miễn phí vé xe bus");
        }
        //2. In tiền vé xe bus cho các người dùng
        /*
         *   Nhánh 1: Miễn phí
         *   Nhánh 2: Giám giá 50%
         *   Nhánh 3: Giữ nguyên giá vé
         *   --> Sử dụng bao nhiêu mệnh đề: 3 mệnh đề --> 1 if, 2 else if
         * Lưu ý: Nếu từ 2 nhánh trở lên thì nên dùng: 1 if, 1 else, còn lại là else if
         * */
        final float BUS_TICKET = 20000;
        if (age < 6 || age > 60) {
            System.out.println("Giá vé: 0 VNĐ");
        } else if (age < 18) {
//            System.out.println("Giá vé: "+ 20000*0.5 + "VNĐ");
            System.out.printf("Giá vé %.0f VNĐ", BUS_TICKET * 0.5);
        } else {
//            System.out.println("Giá vé: " + 20000 + "VNĐ");
            System.out.printf("Giá vé %.0f VNĐ", BUS_TICKET);
        }
    }
}
