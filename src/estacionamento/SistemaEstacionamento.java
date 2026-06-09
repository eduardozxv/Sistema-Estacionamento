package estacionamento;
import java.util.Scanner;


public class SistemaEstacionamento {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		
        int opcao;

		
		do {

			System.out.println("===SISTEMA DE ESTACIONAMENTO===");
			System.out.println("1 - Registrar Entrada");
			System.out.println("2 - Registrar Saída");
			System.out.println("3 - Calcular Valor");
			System.out.println("4 - Sair");
			
			System.out.println();
			
			System.out.println("SEJA BEM VINDO, COMO POSSO AJUDAR ? ");
			opcao = sc.nextInt();
		switch(opcao) {
		case 1:
			registrarEntrada();
			break;
		case 2:
			registrarSaida();
			break;
		case 3: 
			consultarValor(sc);
			break;
		case 4:
            System.out.println("Sistema encerrado.");
            break;
		default:
            System.out.println("Opção inválida!");

		}
		 } while(opcao !=4);

		
	}
	
	public static int registrarEntrada() {
	    Scanner sc = new Scanner(System.in);

	    String placa, modelo, nome;

	    System.out.println("INFORME A PLACA:");
	    placa = sc.nextLine();

	    System.out.println("INFORME O MODELO:");
	    modelo = sc.nextLine();

	    System.out.println("INFORME O NOME DO PROPRIETÁRIO:");
	    nome = sc.nextLine();

	    System.out.println("INFORME A HORA DE ENTRADA:");
	    int hora = sc.nextInt();

	    return hora;
	}
	
	public static int registrarSaida() {
	    Scanner sc = new Scanner(System.in);

	    int valorHora = 5;

	    System.out.println("INFORME A QUANTIDADE DE HORAS:");
	    int totalHoras = sc.nextInt();

	    int saida = valorHora * totalHoras;

	    System.out.println("A TAXA TOTAL FICOU NO VALOR DE: R$ " + saida);
	    System.out.println("VOLTE SEMPRE!");

	    return saida;
	}
	
	public static int consultarValor(Scanner sc) {
	    int valorHora = 5;

	    System.out.println("QUANTAS HORAS PRETENDE FICAR?");
	    int totalHoras = sc.nextInt();

	    int valorTaxa = totalHoras * valorHora;

	    System.out.println("O TOTAL SERÁ: R$ " + valorTaxa);

	    return valorTaxa;
	}
}
