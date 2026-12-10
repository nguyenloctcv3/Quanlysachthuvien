public class SachGiaoKhoa extends Sach {
    private double thue;

    public SachGiaoKhoa(String maSach, double donGia, int soLuong, String nhaXB, double thue){
        super(maSach, donGia, soLuong, nhaXB);
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien(){
        return this.soLuong * this.donGia + this.thue;
    }
}
