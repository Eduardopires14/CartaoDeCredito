package br.com.eduardo.cartaoDeCredito.Principal;

public class Compra implements Comparable<Compra> {
    private String descricao;
    private double valor;

    public Compra(double valor, String descricao) {
        this.valor = valor;
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return "Compra: descrição = " + descricao +
                ", valor= " + valor;
    }


    @Override
    public int compareTo(Compra o) {
        return Double.valueOf(this.valor).compareTo(Double.valueOf(o.valor));
    }
}
