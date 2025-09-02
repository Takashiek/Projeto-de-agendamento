package br.com.estudo.abstrata;

public class Casa extends Construcao {
    private int numeroQuartos;
    private boolean temPiscina;

    public Casa(String endereco, double areaTotal, int numeroQuartos, boolean temPiscina) {
        super(endereco, areaTotal);
        this.numeroQuartos = numeroQuartos;
        this.temPiscina = temPiscina;
    }

    public int getNumeroQuartos() {
        return numeroQuartos;
    }

    public boolean temPiscina() {
        return temPiscina;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("---Casa---");
        System.out.println("Endereco: " + getEndereco());
        System.out.println("Área Total: " + getAreaTotal() + "m²");
        System.out.println("Número de quartos: " + numeroQuartos);
        System.out.println("Tem piscina: " + (temPiscina()? "Sim":"Não"));
    }

    @Override
    public double calcularImposto(double aliquota){
        return (getAreaTotal()*10*aliquota);
    }

    @Override
    public String descreverTipo() {
        return "Casa residencial";
    }
}

