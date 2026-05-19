package Model.Beasiswa;

public class ModelBeasiswa{
    private int id;
    private String nama;
    private String jalur;
    private double nilai_ipk;
    private double nilai_portofolio;
    private double nilai_wawancara;
    private double nilai_akhir;
    private String status;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJalur() {
        return jalur;
    }

    public void setJalur(String jalur) {
        this.jalur = jalur;
    }

    public double getNilai_ipk() {
        return nilai_ipk;
    }

    public void setNilai_ipk(double nilai_ipk) {
        this.nilai_ipk = nilai_ipk;
    }

    public double getNilai_portofolio() {
        return nilai_portofolio;
    }

    public void setNilai_portofolio(double nilai_portofolio) {
        this.nilai_portofolio = nilai_portofolio;
    }

    public double getNilai_wawancara() {
        return nilai_wawancara;
    }

    public void setNilai_wawancara(double nilai_wawancara) {
        this.nilai_wawancara = nilai_wawancara;
    }

    public double getNilai_akhir() {
        return nilai_akhir;
    }

    public void setNilai_akhir(double nilai_akhir) {
        this.nilai_akhir = nilai_akhir;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    private void hitungNilaiAkhir(){
        if(jalur == null) return;
        if(jalur.equalsIgnoreCase("Jalur Akademik")) {
            this.nilai_akhir = (nilai_ipk * 0.5) + (nilai_portofolio * 0.2) + (nilai_wawancara * 0.3);
        } else {
            this.nilai_akhir = (nilai_ipk * 0.2) + (nilai_portofolio * 0.5) + (nilai_wawancara * 0.3);
        }
        
        if(this.nilai_akhir >= 82.5) {
            this.status = "LULUS";
        }else {
            this.status = "TIDAK LULUS";
        }
    }
    
}