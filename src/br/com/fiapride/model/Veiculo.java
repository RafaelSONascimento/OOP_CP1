package br.com.fiapride.model;

public class Veiculo {


    private String nome;
    private String placa;
    private double gasolina;

  
    public Veiculo(String individuo, String placa, double gasolinaInicial) {
        this.nome = individuo;
        this.placa = placa;
        setGasolina(gasolinaInicial);
    }

    
    public void adicionarGasolina(double litros) {
        if (litros > 0) {
            this.gasolina += litros;
        }
    }

    public void gastarGasolina(double litros) {
        if (litros > 0 && litros <= this.gasolina) {
            this.gasolina -= litros;
        } else {
            System.out.println("Quantidade inválida de gasolina para gastar.");
        }
    }
    
    public String getIndividuo() {
        return nome;
    }

    public void setIndividuo(String individuo) {
        this.nome = individuo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getGasolina() {
        return gasolina;
    }

   
    public void setGasolina(double gasolina) {
        if (gasolina < 0) {
            this.gasolina = 0; 
        } else {
            this.gasolina = gasolina;
        }
    }
   
    @Override
    public String toString() {
        return "Dono: " + nome + " | Placa: " + placa + " | Gasolina: " + gasolina + "L";
    }


}
