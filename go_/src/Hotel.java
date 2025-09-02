public class Hotel {
    private String endereco;
    private double areaTotal;
    private int numeroQuartos;
    private int numeroDeEstrelas;

    public Hotel(String endereco, double areaTotal, int numeroQuartos, int numeroDeEstrelas){
        this.endereco=endereco;
        this.areaTotal=areaTotal;
        this.numeroQuartos=numeroQuartos;
        this.numeroDeEstrelas=numeroDeEstrelas;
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

    public int getNumeroDeEstrelas() {
        return numeroDeEstrelas;
    }
    public double calcularImposto(double aliquota){
        return(areaTotal*12+numeroQuartos*5*aliquota);
    }
    public String descreverTipo(){
        return "Hotel com "+ numeroDeEstrelas + " estrelas";
    }
}
