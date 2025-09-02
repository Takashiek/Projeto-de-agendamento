public class Main {
    public static void main(String[] args) {
        Casa casa = new Casa("Rua das Flores, 123", 205, 3, true);
        Apartamento apartamento= new Apartamento("Avenida Central, 456", 85.2,101,5,550.0);
        Loja loja = new Loja("Rua Comercial, 789", 150.0, "Vestuário",true);
        Hotel hotel = new Hotel("Estrada Turística, km10", 1200.0, 50, 4);
        double aliquota = 0.02;
        double valorImposto = 0;

        System.out.println("---Casa---");
        System.out.println("Endereço: " + casa.getEndereco());
        System.out.println("Área Total: " + casa.getAreaTotal() + "m²");
        System.out.println("Número de Quartos: " +  casa.getNumeroQuartos());
        System.out.println("Tem Piscina: " + (casa.temPiscina() ? "Sim":"Não"));
        valorImposto=casa.getAreaTotal()*10*aliquota;
        System.out.println("Tipo: " + casa.descreverTipo());
        System.out.println("Imposto a pagar: R$ " + String.format("%.2f",valorImposto));
        System.out.println("-------------------------------------------------");

        apartamento.exibirInformacoes();
        valorImposto=(apartamento.getAreaTotal()*8+ apartamento.getTaxaCondominio()*5)*aliquota;
        System.out.println("Tipo: " + apartamento.descreverTipo());
        System.out.println("Imposto a pagar: R$ " + String.format("%.2f", valorImposto));
        System.out.println("-------------------------------------------------");

        System.out.println("---Loja---");
        System.out.println("Endereço: " + loja.getEndereco());
        System.out.println("Área Total: " + loja.getAreaTotal() + "m²");
        System.out.println("Tipo de Comércio: " + loja.getTipoComercio());
        System.out.println("Tem Estacionamento: " + (loja.temEstacionamento()? "Sim":"Não"));
        valorImposto=loja.getAreaTotal()*15*aliquota;
        System.out.println("Tipo: " + " Estabelecimento Comercial (" + loja.getTipoComercio() + ")");
        System.out.println("Imposto a pagar: R$ " + String.format("%.2f", valorImposto));

        System.out.println("---Hotel---");
        System.out.println("Endereço: " + hotel.getEndereco());
        System.out.println("Área Total: " + hotel.getAreaTotal() + "m²");
        System.out.println("Número de Quartos: " + hotel.getNumeroQuartos());
        System.out.println("Número de Estrelas: " + hotel.getNumeroDeEstrelas());
        valorImposto=hotel.calcularImposto(aliquota);
        System.out.println("Tipo: " + hotel.descreverTipo());
        System.out.println("Imposto a pagar: R$" + String.format("%.2f", valorImposto));
        System.out.println("-------------------------------------------------");
    }
}