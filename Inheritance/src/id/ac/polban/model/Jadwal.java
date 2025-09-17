package id.ac.polban.model;

import id.ac.polban.service.Displayable;

public class Jadwal extends Displayable {
    private MataKuliah mataKuliah;
    private String hari;
    private String jam;

    public Jadwal(MataKuliah mataKuliah, String hari, String jam) {
        this.mataKuliah = mataKuliah;
        this.hari = hari;
        this.jam = jam;
    }

    public MataKuliah getMataKuliah() {
        return mataKuliah;
    }

    public String getHari() {
        return hari;
    }

    public String getJam() {
        return jam;
    }

    @Override
    public void tampilkan() {
        System.out.println(hari + " " + jam + " - " + mataKuliah.getNama());
    }
}
