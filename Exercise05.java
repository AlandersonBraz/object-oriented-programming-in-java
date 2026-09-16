public class Exercise05 {

    public static void main(String[] args) {
        
        Mensagem[] envios = new Mensagem[] {

            new Email("Boas-vindas", 2500),
            new Email("Promoção-agosto", 800),
            new SMS("Código-verificação", 300)
        };

        double totalFatura = 0.0;

        for (Mensagem m : envios) {

            m.exibirResumo();
            totalFatura += m.calcularCusto();
        }

        System.out.println("----------------------------------------------------------");

        System.out.printf("\nTOTAL DA FATURA: R$ %.2f%n", totalFatura);

        if (totalFatura > 100.00) {

            System.out.println("\nAtenção: Fatura acima do limite contratado.");

        } else {

            System.out.println("\nFatura dentro do limite.");

        }
    }
}


class Mensagem {

    protected String campanha;
    protected int quantidade;

    public Mensagem(String campanha, int quantidade) {

        this.campanha = campanha;
        this.quantidade = quantidade;
    }

    public double calcularCusto() {

        return 0.0;
    }

    public String getCanal() {

        return "Mensagem";
    }

    public void exibirResumo() {

        System.out.printf("%-8s | %-20s | %5d envios | R$ %.2f%n", getCanal(), campanha, quantidade, calcularCusto());
    }
}

class Email extends Mensagem {

    public Email(String campanha, int quantidade) {

        super(campanha, quantidade);
    }

    @Override 
    public double calcularCusto() {

        double custoBase = quantidade * 0.02;

        if (quantidade > 1000) {

            return custoBase * 0.90;
        }

        return custoBase;
    }

    @Override 

    public String getCanal() {
        
        return "E-mail";
    }
}

class SMS extends Mensagem {

    public SMS(String campanha, int quantidade) {

        super(campanha, quantidade);
    }

    @Override 

    public double calcularCusto() {

        return quantidade * 0.15;
    }

    @Override 

    public String getCanal() {

        return "SMS";
    }
}
