public class PegawaiTetap extends Pegawai{
    private double gajiBulanan;

    public PegawaiTetap(String nama, String idPegawai, String posisi, double gajiBulanan) {
        super(nama, idPegawai, posisi);
        this.gajiBulanan = gajiBulanan;
    }

    @Override
    public double hitungGaji(){
        return gajiBulanan;
    }
}