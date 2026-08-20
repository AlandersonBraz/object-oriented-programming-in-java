public class Exercise02 {

    public static void main(String[] args) {

        Celular meuCelular = new Celular("CelularDoFuturo", "Future1000", 100);


        meuCelular.exibirDados();
        meuCelular.usar(30);
        meuCelular.carregar(15);
        meuCelular.alterarModelo("Future1001");
        meuCelular.exibirDados();
            
        int bateriaAtual = meuCelular.consultarBateria();
        System.out.println("\nNa aquisição de um novo modelo o status da bateria será sempre: " + bateriaAtual + "%");
  
    }
}

class Celular {
    
    String marca;
    String modelo;
    int bateria;

    public Celular(String marca, String modelo, int bateria) {
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria;
    }

    void exibirDados() {

        System.out.println("Marca: " + marca + "." + "\nModelo: " + modelo + "." + "\nBateria: " + bateria + "%");
    }

    void alterarModelo(String novoModelo) {

        this.modelo = novoModelo;
        this.bateria = 100;
        System.out.println("\nModelo alterado para: " + novoModelo + ".\n");
    }

    void usar(int minutos) {

        bateria = bateria - minutos;
        
        if (bateria <= 0) {
            bateria = 0;

            System.out.println("Você usou o modelo por " + minutos + " min. O celular descarregou!");
        }

        else{

            System.out.println("\nVocê usou o modelo por " + minutos + " min. A bateria caiu para: " + bateria + "%");
        }
        
    }

    void carregar(int porcentagem) {

        bateria = bateria + porcentagem;

        if (bateria >= 100) {
            bateria = 100;

            System.out.println("Carregou " + porcentagem + "%! Aparelho totalmente carregado!");
        }

        else {

            System.out.println("\nCarregando...\n" + "\nA bateria atualmente está em: " + bateria + "%");
        }
    }

    int consultarBateria() {

        return bateria;
    }
}
