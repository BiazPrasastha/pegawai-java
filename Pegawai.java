public abstract class Pegawai {
    private String nama;
    private String idPegawai;
    private String posisi;

    public Pegawai(String nama, String idPegawai, String posisi){
        this.nama = nama;
        this.idPegawai = idPegawai;
        this.posisi = posisi;
    }

    public String getNama() {return nama;}
    public String setNama(String nama) { return this.nama = nama;}


    public String getIdPegawai() {return idPegawai;}
    public String setIdPegawai(String idPegawai) {return this.idPegawai = idPegawai;}


    public String getPosisi() {return posisi;}
    public String setPosisi(String posisi) {return this.posisi = posisi;}

    public abstract double hitungGaji();
}