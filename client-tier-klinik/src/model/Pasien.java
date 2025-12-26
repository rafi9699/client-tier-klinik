package model;

public class Pasien {
    private int id;
    private String nama;
    private int umur;
    private String keluhan;

    public Pasien(String nama, int umur, String keluhan) {
        this.nama = nama;
        this.umur = umur;
        this.keluhan = keluhan;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String toJSON() {
        return String.format(
            "{\"nama\":\"%s\",\"umur\":%d,\"keluhan\":\"%s\"}",
            nama, umur, keluhan
        );
    }
}
