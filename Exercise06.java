public class Exercise06 {
    public static void main(String[] args) {
        Desenvolvedor dev = new Desenvolvedor(22000.0)
                .comHorasExtras(50)
                .comValorHoraExtra(60.0);

        dev.exibirHolerite();
    }
}

abstract class Funcionario {
    protected double salarioBase;

    public Funcionario(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public abstract double calcularSalarioFinal();

    public void exibirHolerite() {
        System.out.println("--- HOLERITE DO FUNCIONÁRIO ---");
        System.out.printf("Salário Final: R$ %.2f\n", calcularSalarioFinal());
    }
}

class Desenvolvedor extends Funcionario {
    private int horasExtras;
    private double valorHoraExtra;

    public Desenvolvedor(double salarioBase, int horasExtras, double valorHoraExtra) {
        super(salarioBase);
        this.horasExtras = horasExtras;
        this.valorHoraExtra = valorHoraExtra;
    }

    public Desenvolvedor(double salarioBase) {
        super(salarioBase);
        this.horasExtras = 0;
        this.valorHoraExtra = 0.0;
    }

    public Desenvolvedor comHorasExtras(int horas) {
        this.horasExtras = horas;
        return this;
    }

    public Desenvolvedor comValorHoraExtra(double valor) {
        this.valorHoraExtra = valor;
        return this;
    }

    @Override
    public double calcularSalarioFinal() {
        return this.salarioBase + (this.horasExtras * this.valorHoraExtra);
    }
}
