package br.com.fiapride.model;

public class Veiculo {
    private String proprietario;
    private String placa;
    private double gasolina;

    public Veiculo(String proprietario, String placa){
        this.setProprietario(proprietario);
        this.setPlaca(placa);
        this.setGasolina(0);
    }

    public double getGasolina(){return this.gasolina;}

    private void setGasolina(double valor) {
        if (valor >= 0) {
            this.gasolina = valor;
        } else {
            System.out.println("Erro de Segurança: Tentativa de definir gasolina negativo bloqueada!");
        }
    }

    public String getProprietario() {return this.proprietario;}
    private void setProprietario(String proprietario){this.proprietario = proprietario;}

    public String getPlaca() {return this.placa;}
    private void setPlaca(String placa){this.placa = placa;}

    public void adicionarGasolina(double valor) {
        // Regra de negócio: O valor da recarga deve ser positivo
        if (valor <= 0) {
            System.out.println("Erro: O valor de recarga deve ser maior que zero.");
            return; // Interrompe a execução do metodo
        }
        this.gasolina += valor;
        System.out.println("Recarga realizada. Novo saldo: " + this.gasolina);
    }

    public void gastarGasolina(double valor){
        if (valor <= 0) {
            System.out.println("Erro: O valor de gasto deve ser maior que zero.");
            return; // Interrompe a execução do metodo
        }
        this.gasolina -= valor;
        System.out.println("Gasto realizado. Novo saldo: " + this.gasolina);
    }

}


