public class Casa {
    private String endereco;
    private double areaTotal;
    private int numeroQuartos;
    private boolean temPiscina;

    public Casa(String endereco, double areaTotal, int numeroQuartos, boolean temPiscina) {
        this.endereco = endereco;
        this.areaTotal = areaTotal;
        this.numeroQuartos = numeroQuartos;
        this.temPiscina = temPiscina;
    }

    public String getEndereco() {
        return endereco;
    }

    public double getAreaTotal() {
        return areaTotal;
    }

    public int getNumeroQuartos() {
        return numeroQuartos;
    }

    public boolean temPiscina() {
        return temPiscina;
    }

    public void exibirInformacoes() {
        System.out.println("---Casa---");
        System.out.println("Endereco: " + endereco);
        System.out.println("Área Total: " + areaTotal + "m²");
        if (temPiscina()) {
            System.out.println("A casa tem piscina.");
        } else {
            System.out.println("A casa não tem piscina.");
        }
    }

    public String descreverTipo() {
        return "Casa residencial";
    }
}
