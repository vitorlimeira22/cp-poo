package br.com.fiapride.main;
// Importamos a classe Passageiro para que o sistema a reconheça
import br.com.fiapride.model.Veiculo;

 public class SistemaPrincipal {
     public static void main(String[] args) {
         System.out.println("--- Iniciando o Sistema FiapRide --- \n");

         Veiculo veiculo1 = new Veiculo("Vitor", "PL1234");
         System.out.println(">>> REABASTECENDO VEICULO1 ");
         veiculo1.adicionarGasolina(50.0);

         Veiculo veiculo2 = new Veiculo("Taysir", "LB1234");
         System.out.println(">>> REABASTECENDO VEICULO2 ");
         veiculo2.adicionarGasolina(10.5);


         System.out.println("Proprietario: " + veiculo1.getProprietario() + " | Gasolina em litros " + veiculo1.getGasolina() + " | PLACA: " + veiculo1.getPlaca());
         System.out.println("Proprietario: " + veiculo2.getProprietario() + " | Gasolina em litros " + veiculo2.getGasolina() + " | PLACA: " + veiculo2.getPlaca());

         System.out.println("\n--- Abastecimentos ---");
         System.out.println("Abastecendo carro 1");
         veiculo1.adicionarGasolina(20.0);

         System.out.println("Abastecendo carro 2");
         veiculo2.adicionarGasolina(-20.0); //  O sistema DEVE bloquear!

         System.out.println("Gastando gasolina carro 1");
         veiculo1.gastarGasolina(30);

         System.out.println("Gastando gasolina carro 2");
         veiculo2.gastarGasolina(7 );
     }


 }



