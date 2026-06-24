package loop;

import java.util.Scanner;

public class DoWhileDemo {
    public static void main(String[] args) {
        /*
         * Xây dựng menu và thực hiện các chức năng theo menu:
         * *************ĐỒ ĂN SÁNG******************
         * 1. Phở bò Kobe
         * 2. Phở gà Việt Nam
         * 3. Xôi trứng thịt
         * 4. Bánh mỳ pate
         * 5. Mỳ tôm không người lái
         * 6. Thoát
         * --> Phân tích:
         *   - Menu lặp đi lặp lại nhiều lần đến khi thoát, tổi thiểu hiển thị 1 lần
         *       --> do...while
         *   - Khi chọn 1-->6 --> switch...case
         * */
        Scanner scanner = new Scanner(System.in);
        //In menu và thực hiện các chức năng theo menu
        int cntFoot = 0;
        do {
            System.out.println("**********ĐỒ ĂN SÁNG*************");
            System.out.println("1. Phở bò kobe");
            System.out.println("2. Phở gà Việt Nam");
            System.out.println("3. Xôi trứng thịt");
            System.out.println("4. Bánh mỳ pate");
            System.out.println("5. Mỳ tôm không người lái");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn:");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Bạn vừa chọn phở bò kobe");
                    cntFoot++;
                    System.out.println("Số món bạn đã chọn: "+cntFoot);
                    break;
                case 2:
                    System.out.println("Bạn vừa chọn phở gà VN");
                    cntFoot++;
                    System.out.println("Số món bạn đã chọn: "+cntFoot);
                    break;
                case 3:
                    System.out.println("Bạn vừa chọn xôi trứng thịt");
                    cntFoot++;
                    System.out.println("Số món bạn đã chọn: "+cntFoot);
                    break;
                case 4:
                    System.out.println("Bạn vừa chọn bánh mỳ pate");
                    cntFoot++;
                    System.out.println("Số món bạn đã chọn: "+cntFoot);
                    break;
                case 5:
                    System.out.println("Bạn vừa chọn mỳ tôm không người lái");
                    cntFoot++;
                    System.out.println("Số món bạn đã chọn: "+cntFoot);
                    break;
                case 6:
                    System.exit(0);
                default:
                    System.err.println("Vui lòng chọn từ 1-6");
            }
        } while (true);
    }
}
