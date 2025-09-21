package Lap3;

/**
 * @description:  TestLap3.java - mô tả ngắn gọn chức năng của lớp này
 * @author:       Bui Khanh Huyen - 24653521
 * @version:      1.0
 * @created:      21 Sept 2025 15:33:35
 */


public class TestLab3 {
   public static void main(String[] args) {
        Ban b1 = new Ban(4, 2.0);
        System.out.println(b1);

        Ghe g1 = new Ghe("G001", ChatLieu.KIMLOAI, KichCo.NHO, 4, true);
        System.out.println(g1);

        Ghe g2 = new Ghe("G002", ChatLieu.NHUA, KichCo.VUA, 3, false);
        System.out.println(g2);

        try {
            Ban b2 = new Ban(4, -2);
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi khi tạo bàn: " + e.getMessage());
        }
    }
}
