package br.com.estudo.abstrata;

public abstract class Construcao {
    private String endereco;
    private double areaTotal;

    public Construcao (String endereco, double areaTotal){
        this.endereco = endereco;
        this.areaTotal = areaTotal;
    }

    public String getEndereco() {
        return endereco;
    }

    public double getAreaTotal() {
        return areaTotal;
    }

    public abstract void exibirInformacoes();
    public abstract double calcularImposto(double aliquota);
    public abstract String descreverTipo();

}
