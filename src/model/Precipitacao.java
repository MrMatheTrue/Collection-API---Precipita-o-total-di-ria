package model;

import java.time.LocalDate;

public class Precipitacao {

    private int id;
    private double valor;
    private LocalDate data;
    private int posto;

    public Precipitacao(int id, double valor, LocalDate data, int posto) {
        this.id = id;
        this.valor = valor;
        this.data = data;
        this.posto = posto;
    }

    public int getId()         { return id; }
    public double getValor()   { return valor; }
    public LocalDate getData() { return data; }
    public int getPosto()      { return posto; }

    public int getMes()  { return data.getMonthValue(); }
    public int getAno()  { return data.getYear(); }
    public int getDia()  { return data.getDayOfMonth(); }

    @Override
    public String toString() {
        return String.format("[%s] %.1f mm", data, valor);
    }
}
