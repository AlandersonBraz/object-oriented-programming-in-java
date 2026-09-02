public class Exercise03 {
    
    public static void main(String[] args) {
        
        Funcionario carlos = new Funcionario("Carlos", 3000.0, 1);
        Gerente beatriz = new Gerente("Beatriz", 8000.0, 12, 14);

        carlos.apresentar();
        beatriz.apresentar();
        
        System.out.println("Salário total da gerente: R$ " + beatriz.salarioTotal());
    }
}

class Funcionario {

    protected String nome;
    protected double salarioBase;
    protected int anosDeEmpresa;

    public Funcionario(String nome, double salarioBase, int anosDeEmpresa) {

        this.nome = nome;
        this.salarioBase = salarioBase;
        this.anosDeEmpresa = anosDeEmpresa;
    }

    public String classificarTempo() {
        
        if (this.anosDeEmpresa < 2) {

            return "Novato";

        } else if (this.anosDeEmpresa <= 9) {

            return "Experiente";

        } else {

            return "Veterano";
        }
    }

    public void apresentar() {

        System.out.println(this.nome + ", R$ " + this.salarioBase + " - " + classificarTempo());
    }
}

class Gerente extends Funcionario {

    private int qtdLiderados;

    public Gerente(String nome, double salarioBase, int anosDeEmpresa, int qtdLiderados) {

        super(nome, salarioBase, anosDeEmpresa);
        this.qtdLiderados = qtdLiderados;
    }

    public double calcularBonus() {

        double bonus = this.qtdLiderados * 200.0;

        if (this.qtdLiderados > 10) {

            bonus += 500.0;
        }

        return bonus;
    }

    public double salarioTotal() {
        
        return this.salarioBase + calcularBonus();
    }
}
