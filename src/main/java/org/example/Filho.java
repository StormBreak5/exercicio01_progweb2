package org.example;


public class Filho extends Pessoa {
    private int anoEscolar;

    public Filho() {
        super();
    }

    public Filho(String nome, int anoEscolar) {
        super(nome);
        this.anoEscolar = anoEscolar;
    }

    public int getAnoEscolar() {
        return anoEscolar;
    }

    public void setAnoEscolar(int anoEscolar) {
        this.anoEscolar = anoEscolar;
    }

    @Override
    public String getTipoVoz() {
        return "Voz jovem e animada";
    }
}
