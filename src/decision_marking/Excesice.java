package decision_marking;

import java.util.Scanner;

public class Excesice {
    /*
     * Bài toán: Nhập vào điểm sinh viên gồm cơ sở dữ liệu, java, web service.
     * Tính điểm trung bình cuả sinh viên và in ra xếp loại sinh viên biết:
     * - Điểm TB < 5: Yếu
     * - ĐIểm TB: 5 --> 7: Trung bình
     * - Điểm TB: 7 --> 8: Khá
     * - Điểm TB: 8 --> 9: Giỏi
     * - Điểm TB: 9-->10: Xuất sắc
     * --> 5 nhánh: 1 if, 1 else, 3 else if
     * */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập vào điểm cơ sở dữ liệu:");
        float markDatabae = Float.parseFloat(scanner.nextLine());
        System.out.println("Nhập vào điểm java:");
        float markJava = Float.parseFloat(scanner.nextLine());
        System.out.println("Nhập vào điểm web service:");
        float markWeb = Float.parseFloat(scanner.nextLine());
        float avgMark = (markDatabae + markJava + markWeb) / 3;
        String output = "Xếp loại của bạn là: ";
        if (avgMark < 0 || avgMark > 10) {
            System.err.println("Dữ liệu đầu vào không hợp lệ");
        } else if (avgMark < 5) {
            output += "Yếu";
        } else if (avgMark < 7) {
            output += "Trung bình";
        } else if (avgMark < 8) {
            output += "Khá";
        } else if (avgMark < 9) {
            output += "Giỏi";
        } else {
            output += "Xuất sắc";
        }
        System.out.println(output);
    }
}
