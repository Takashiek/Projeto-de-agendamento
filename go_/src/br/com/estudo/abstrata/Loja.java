package br.com.estudo.abstrata;

public class Loja extends Construcao {
    private String tipoComercio;
    private boolean temEstacionamento;

    public Loja(String endereco, double areaTotal, String tipoComercio, boolean temEstacionamento){
        super(endereco, areaTotal);
        this.tipoComercio=tipoComercio;
        this.temEstacionamento=temEstacionamento;
    }

    public String getTipoComercio() {
        return tipoComercio;
    }

    public boolean temEstacionamento() {
        return temEstacionamento;
    }

    @Override
    public void exibirInformacoes(){
        System.out.println("---Loja---");
        System.out.println("Endereco: "+ getEndereco());
        System.out.println("Área Total: "+ getAreaTotal() + "m²");
        System.out.println("Tipo de comércio: " + tipoComercio);
        System.out.println("Tem estacionamento" + (temEstacionamento()? "Sim":"Não"));
    }

    @Override
    public double calcularImposto(double aliquota){
        return getAreaTotal()*15*aliquota;
    }

    @Override
    public String descreverTipo(){
        return "Estabelecimento Comercial (Vestuário)";
    }
}

