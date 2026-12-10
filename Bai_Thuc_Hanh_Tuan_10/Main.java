import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> DSSach = new ArrayList<>();
        // Tạo sách giáo khoa
        SachGiaoKhoa sgk1 = new SachGiaoKhoa("SGK01", 20000, 3, "Kim Dong", 5000);
        SachGiaoKhoa sgk2 = new SachGiaoKhoa("SGK02", 25000, 5, "Giao Duc", 3000);
        SachGiaoKhoa sgk3 = new SachGiaoKhoa("SGK03", 18000, 10, "Tre", 2000);
        // Tạo sách tham khảo
        SachThamKhao stk1 = new SachThamKhao("STK01", 50000, 2, "Tre", "Mới");
        SachThamKhao stk2 = new SachThamKhao("STK02", 40000, 4, "Kim Dong", "Cũ");
        SachThamKhao stk3 = new SachThamKhao("STK03", 65000, 1, "Giao Duc", "Mới");
        // Thêm vào danh sách
        DSSach.add(sgk1);
        DSSach.add(sgk2);
        DSSach.add(sgk3);
        DSSach.add(stk1);
        DSSach.add(stk2);
        DSSach.add(stk3);
        // Tính tổng tiền
        double tongTien = 0;
        for (Sach s : DSSach){
            System.out.println("Mã sách: " + s.maSach);
            double thanhTien = s.tinhThanhTien();
            System.out.println("Thành tiền: " + thanhTien);
            tongTien += thanhTien;
        }
        System.out.println("Tổng tiền: " + tongTien);

        int luaChon;
        do {
            System.out.println("Nhập lựa chọn: ");
            System.out.println("1. Thêm sách");
            System.out.println("2. Xóa sách");
            System.out.println("3. Sửa sách");
            luaChon = sc.nextInt();
            sc.nextLine();
        } while (luaChon != 1 && luaChon != 2 && luaChon != 3);

        switch (luaChon) {
            case 1: // Thêm sách
                int loai;
                do {
                    System.out.println("Chọn loại sách (1. Giáo khoa | 2. Tham khảo): ");
                    loai = sc.nextInt();
                    sc.nextLine();
                } while (loai != 1 && loai != 2);

                System.out.println("Nhập mã sách: ");
                String ma = sc.nextLine();
                System.out.println("Nhập đơn giá: ");
                double dg = sc.nextDouble();
                System.out.println("Nhập số lượng: ");
                int slg = sc.nextInt();
                sc.nextLine();
                System.out.println("Nhập nhà xuất bản: ");
                String nxb = sc.nextLine();

                if (loai == 1) {
                    System.out.println("Nhập thuế: ");
                    double thue = sc.nextDouble();
                    sc.nextLine();
                    DSSach.add(new SachGiaoKhoa(ma, dg, slg, nxb, thue));
                } else {
                    System.out.println("Nhập tình trạng (Mới / Cũ): ");
                    String tt = sc.nextLine();
                    DSSach.add(new SachThamKhao(ma, dg, slg, nxb, tt));
                }
                System.out.println("Thêm thành công!");
                break;

            case 2: // Xóa sách
                System.out.println("Nhập mã sách cần xóa: ");
                String maXoa = sc.nextLine();
                for (int i = 0; i < DSSach.size(); i++) {
                    if (DSSach.get(i).maSach.equalsIgnoreCase(maXoa)) {
                        DSSach.remove(i);
                        System.out.println("Xóa thành công!");
                        break;
                    }
                }
                break;

            case 3: // Sửa sách
                System.out.println("Nhập mã sách cần sửa: ");
                String maSua = sc.nextLine();
                for (int i = 0; i < DSSach.size(); i++) {
                    if (DSSach.get(i).maSach.equalsIgnoreCase(maSua)) {
                        int loaiMoi;
                        do {
                            System.out.println("Chọn loại sách mới (1. Sách Giáo khoa | 2. Sách Tham khảo): ");
                            loaiMoi = sc.nextInt();
                            sc.nextLine();
                        } while (loaiMoi != 1 && loaiMoi != 2);

                        System.out.println("Nhập đơn giá mới: ");
                        double dgMoi = sc.nextDouble();
                        System.out.println("Nhập số lượng mới: ");
                        int slgMoi = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Nhập nhà xuất bản mới: ");
                        String nxbMoi = sc.nextLine();

                        if (loaiMoi == 1) {
                            System.out.println("Nhập thuế mới: ");
                            double thueMoi = sc.nextDouble();
                            sc.nextLine();
                            DSSach.set(i, new SachGiaoKhoa(maSua, dgMoi, slgMoi, nxbMoi, thueMoi));
                        } else {
                            System.out.println("Nhập tình trạng mới (Mới / Cũ): ");
                            String ttMoi = sc.nextLine();
                            DSSach.set(i, new SachThamKhao(maSua, dgMoi, slgMoi, nxbMoi, ttMoi));
                        }
                        System.out.println("Sửa thành công!");
                        break;
                    }
                }
                break;
        }
    }
}