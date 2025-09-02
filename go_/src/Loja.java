public class Loja {
    private String endereco;
    private double areaTotal;
    private String tipoComercio;
    private boolean temEstacionamento;

    public Loja(String endereco, double areaTotal, String tipoComercio, boolean temEstacionamento){
        this.endereco=endereco;
        this.areaTotal=areaTotal;
        this.tipoComercio=tipoComercio;
        this.temEstacionamento=temEstacionamento;
    }

    public String getEndereco() {
        return endereco;
    }

    public double getAreaTotal() {
        return areaTotal;
    }

    public String getTipoComercio() {
        return tipoComercio;
    }

    public boolean temEstacionamento() {
        return temEstacionamento;
    }
}
