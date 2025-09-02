package br.com.estudo.abstrata;

public class Hotel extends Construcao{
    private int numeroQuartos;
    private int numeroDeEstrelas;

    public Hotel(String endereco, double areaTotal, int numeroQuartos, int numeroDeEstrelas){
        super(endereco, areaTotal);
        this.numeroQuartos=numeroQuartos;
        this.numeroDeEstrelas=numeroDeEstrelas;
    }

    public int getNumeroQuartos() {
        return numeroQuartos;
    }

    public int getNumeroDeEstrelas() {
        return numeroDeEstrelas;
    }

    @Override
    public void exibirInformacoes(){
        System.out.println("---Loja---");
        System.out.println("Endereco: "+ getEndereco());
        System.out.println("Área Total: "+ getAreaTotal() + "m²");
        System.out.println("Número de Quartos: " + numeroQuartos);
        System.out.println("Número de Estrelas: " + numeroDeEstrelas);
    }



    @Override
    public double calcularImposto(double aliquota){
        return (getAreaTotal()*12+numeroQuartos*5*aliquota);
    }

    @Override
    public String descreverTipo(){
        return "Hotel com "+ numeroDeEstrelas + " estrelas";
    }
}
