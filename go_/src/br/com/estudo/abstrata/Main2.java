package br.com.estudo.abstrata;

public class Main2 {
    public static void main(String[] args) {
        Casa casa = new Casa("Rua das Flores, 123", 200.5, 3, true);
        Apartamento apartamento = new Apartamento("Avenida Central, 456", 85.2, 101, 5, 550.0);
        Loja loja = new Loja("Rua Comercial, 789", 150.0, "Vestuário", true);
        Hotel hotel = new Hotel("Estrada Turística, Km 10", 1200.0, 50, 4);

        Construcao[] construcoes = {casa, apartamento, loja, hotel};

        double aliquotaImposto = 0.02;

        for (Construcao construcao : construcoes) {
            construcao.exibirInformacoes();
            System.out.println("Tipo: " + construcao.descreverTipo());
            System.out.println("Imposto a pagar: R$ " + String.format("%.2f", construcao.calcularImposto(aliquotaImposto)));
            System.out.println("------------------------------------------------------------");
        }
    }
}