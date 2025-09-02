public class Apartamento {
    private String endereco;
    private double areaTotal;
    private int numeroApto;
    private int andar;
    private double taxaCondominio;

    public Apartamento(String endereco, double areaTotal, int numeroApto, int andar, double taxaCondominio){
        this.endereco=endereco;
        this.areaTotal=areaTotal;
        this.numeroApto=numeroApto;
        this.andar=andar;
        this.taxaCondominio=taxaCondominio;
    }

    public String getEndereco() {
        return endereco;
    }

    public double getAreaTotal() {
        return areaTotal;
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

    public void exibirInformacoes(){
        System.out.println("---Apartamento---");
        System.out.println("Endereco: "+endereco);
        System.out.println("Área Total: "+ areaTotal + "m²");
        System.out.println("Número do Apartamento: " + numeroApto);
        System.out.println("Andar: " + andar);
        System.out.println("Taxa de Condomínio: R$ " + taxaCondominio);
    }

    public String descreverTipo(){
        return "Apartamento Residencial";
    }
}
