package org.example.model;

public class Jarmu {

    private String rendszam;
    private boolean muszaki;
    private Kategoria kategoria;

    public Jarmu() {
    }

    public String getRendszam() {
        return rendszam;
    }

    public void setRendszam(String rendszam) {
        this.rendszam = rendszam;
    }

    public boolean isMuszaki() {
        return muszaki;
    }

    public void setMuszaki(boolean muszaki) {
        this.muszaki = muszaki;
    }

    public Kategoria getKategoria() {
        return kategoria;
    }

    public void setKategoria(Kategoria kategoria) {
        this.kategoria = kategoria;
    }

    public enum Kategoria{
        AUTO, MOTOR, TEHERAUTO;
    }
}
