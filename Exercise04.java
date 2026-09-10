class Funcionario {

    protected String nome;
    protected double salarioBase;

    public Funcionario(String nome, double salarioBase) {

        this.nome = nome;
        this.salarioBase = salarioBase;
    }

    public double calcularSalario() {

        return salarioBase;
    }

    public void exibirContracheque() {

        System.out.printf("%s: R$ %.2f%n", nome, calcularSalario());
    }
}

class Vendedor extends Funcionario {

    private double totalVendas;

    public Vendedor(String nome, double salarioBase, double totalVendas) {

        super(nome, salarioBase);
        this.totalVendas = totalVendas;
    }

    @Override
    public double calcularSalario() {

        double comissao;

        if (totalVendas > 10000) {

            comissao = totalVendas * 0.08;

        } else {

            comissao = totalVendas * 0.05;
        }

        return salarioBase + comissao;

    }
}

class Gerente extends Funcionario {

    private int tamanhoEquipe;

    public Gerente(String nome, double salarioBase, int tamanhoEquipe) {

        super(nome, salarioBase);
        this.tamanhoEquipe = tamanhoEquipe;
    }

    @Override
    public double calcularSalario() {

        double bonus = salarioBase * 0.20;
        double adicional = 0.0;

        if (tamanhoEquipe > 5) {

            adicional = 500;
        
        }

        return salarioBase + bonus + adicional;
    }
}


public class Exercise04 {

    public static void main(String[] args) {
        
        Funcionario[] funcionarios = {

            new Funcionario("João Silva", 3000),
            new Vendedor("Carlos Souza", 2000, 8000),
            new Vendedor("Marina Lima", 2000, 15000),
            new Gerente ("Ana Paula", 5000, 8),
            new Gerente ("Roberto Dias", 5000, 3)

        };

        double totalFolha = 0;
        double maiorSalario = 0;
        String funcionarioMaiorSalario = "";

        for (Funcionario funcao : funcionarios) {

            funcao.exibirContracheque();

            double salarioAtual = funcao.calcularSalario();

            totalFolha += salarioAtual;

            if (salarioAtual > maiorSalario) {

                maiorSalario = salarioAtual;
                funcionarioMaiorSalario = funcao.nome;
            }
        }

        System.out.println("-----------------------------------");
        System.out.printf("Total da folha de pagamento: R$ %.2f%n", totalFolha);
        System.out.printf("Maior salário: %s (R$ %.2f)%n", funcionarioMaiorSalario, maiorSalario);
    }
}
