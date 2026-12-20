public class PegawaiHarian extends Pegawai{
    private int jamKerja;
    private double upahPerJam;

    public PegawaiHarian(String nama, String idPegawai, String posisi,int jamKerja, double upahPerJam) {
        super(nama, idPegawai, posisi);
        this.jamKerja = jamKerja;
        this.upahPerJam = upahPerJam;
    }

    @Override
    public double hitungGaji(){
        return jamKerja * upahPerJam;
    }
}