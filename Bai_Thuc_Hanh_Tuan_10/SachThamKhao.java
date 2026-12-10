public class SachThamKhao extends Sach {
    private String tinhTrang;

    public SachThamKhao(String maSach, double donGia, int soLuong, String nhaXB, String tinhTrang){
        super(maSach, donGia, soLuong, nhaXB);
        this.tinhTrang = tinhTrang;
    }

    @Override
    public double tinhThanhTien(){
        if (this.tinhTrang.equalsIgnoreCase("Mới")){
             return this.soLuong * this.donGia;
        } else {
            return this.soLuong * this.donGia * 0.5;
        }
    }
}
