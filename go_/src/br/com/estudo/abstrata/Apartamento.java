package br.com.estudo.abstrata;

public class Apartamento extends Construcao {
    private int numeroApto;
    private int andar;
    private double taxaCondominio;

    public Apartamento(String endereco, double areaTotal, int numeroApto, int andar, double taxaCondominio){
        super(endereco, areaTotal);
        this.numeroApto=numeroApto;
        this.andar=andar;
        this.taxaCondominio=taxaCondominio;
    }

    public int getNumeroApto() {
        return numeroApto;
    }

    public int getAndar() {
        return andar;
    }

    public double getTaxaCondominio() {
        return taxaCondominio;
    }

    @Override
    public void exibirInformacoes(){
        System.out.println("---Apartamento---");
        System.out.println("Endereco: "+ getEndereco());
        System.out.println("Área Total: "+ getAreaTotal() + "m²");
        System.out.println("Número do Apartamento: " + numeroApto);
        System.out.println("Andar: " + andar);
        System.out.println("Taxa de Condomínio: R$ " + taxaCondominio);
    }

    @Override
    public double calcularImposto(double aliquota) {
        return (getAreaTotal()*8+taxaCondominio*5)*aliquota;
    }

    @Override
    public String descreverTipo(){
        return "Apartamento Residencial";
    }
}

