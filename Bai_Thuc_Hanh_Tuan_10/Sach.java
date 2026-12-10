public abstract class Sach implements IThanhTien{
    protected String maSach;
    protected double donGia;
    protected int soLuong;
    protected String nhaXB;
    
    public Sach(String maSach, double donGia, int soLuong, String nhaXB){
        this.maSach = maSach;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXB = nhaXB;
    }

    @Override
    public abstract double tinhThanhTien();
}
