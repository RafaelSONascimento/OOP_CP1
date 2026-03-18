package br.com.fiapride.main;

import br.com.fiapride.model.Veiculo;

public class principal {
    public static void main(String[] args) {
        Veiculo v1 = new Veiculo("Carlos", "ABC-1234", 100);

        v1.adicionarGasolina(50);
        v1.gastarGasolina(100); 

        System.out.println(v1);
    }
}
