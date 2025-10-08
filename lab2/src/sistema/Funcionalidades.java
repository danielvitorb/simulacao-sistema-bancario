package sistema;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Funcionalidades {
	public void executarMenu(Funcionalidades func) {
		ArrayList<Conta> listaDeContas = new ArrayList<Conta>();
		int opcao = 0;
		Scanner leitor = new Scanner(System.in);
		
		System.out.println("Bem vindo ao ByteBank!");
		while (opcao != 7) {
			func.mostrarMenu();
			opcao = leitor.nextInt();
			switch (opcao) {
				case 1:
					func.criarConta(listaDeContas);
					break;
				
				case 2:
					func.realizarDeposito(listaDeContas);
					break;
					
				case 3:
					func.realizarSaque(listaDeContas);
					break;
					
				case 4:
					break;
					
				case 5:
					break;
					
				case 6:
					break;
					
				case 7:
					break;
					
				default:
					break;
			}
		}
		leitor.close();
	}
	
	public void mostrarMenu() {
		System.out.println("Escolha uma opção:");
		System.out.println("[1] Criar conta");
		System.out.println("[2] Realizar depósito");
		System.out.println("[3] Realizar saque");
		System.out.println("[4] Realizar transferência");
		System.out.println("[5] Listar contas");
		System.out.println("[6] Calcular total de tributos");
		System.out.println("[7] Sair");
	} 
	
	public void criarConta(ArrayList<Conta> contas) {
		Scanner leitor = new Scanner(System.in);
		String nome, tipo;
		boolean valido = false;
		
		System.out.println("Qual o seu nome?");
		nome = leitor.nextLine();
		
		System.out.println("Qual tipo de conta você deseja criar? (Digite 'c' para Conta Corrente ou 'p' para conta poupança)");
		tipo = leitor.nextLine();
		
		if (tipo.equalsIgnoreCase("c")) {
			ContaCorrente novaConta = new ContaCorrente(nome);
			contas.add(novaConta);
			
		} else if (tipo.equalsIgnoreCase("p")) {
			ContaPoupanca novaConta = new ContaPoupanca(nome);
			contas.add(novaConta);
			
		}
		leitor.close();
	}
	
	public void realizarDeposito(ArrayList<Conta> contas) {
		Scanner leitor = new Scanner(System.in);
		int numeroDaConta;
		double valor;
		boolean depositou = false;
		
		System.out.println("Qual o número da conta que você deseja depositar?");
		numeroDaConta = leitor.nextInt();
		
		System.out.println("Qual o valor a ser depositado?");
		valor = leitor.nextDouble();
		
		if (valor <= 0) {
			System.out.println("Só é possível depositar valores positivos.");
		} else {
			for (int i = 0; i < contas.size(); i++) {
				if (numeroDaConta == contas.get(i).getNumero()) {
					contas.get(i).depositar(valor);
					depositou = true;
					System.out.println("Depósito de R$" + valor + " na conta " + numeroDaConta + " realizado com sucesso.");
					return;
				}
			}
			if (!depositou) {
				System.out.println("Não existe conta de número " + numeroDaConta + ". Depósito falhou.");
			}
		}
		leitor.close();
	}
	
	public void realizarSaque(ArrayList<Conta> contas) {
		int numeroDaConta;
		double valor;
		Scanner leitor = new Scanner(System.in);
		boolean sacou = false;
		
		System.out.println("Qual o número da conta que você deseja sacar?");
		numeroDaConta = leitor.nextInt();
		
		System.out.println("Qual o valor a ser sacado?");
		valor = leitor.nextDouble();
		
		if (valor <= 0) {
			System.out.println("Só é possível sacar valores positivos.");
		} else {
			for (int j = 0; j < contas.size(); j++) {
				if (numeroDaConta == contas.get(j).getNumero()) {
					contas.get(j).sacar(valor);
					sacou = true;
				}
			}
			if (!sacou) {
				System.out.println("Não existe conta de número " + numeroDaConta + ". Saque falhou.");
			}
		}
		leitor.close();
	}
	
	public void realizarTransferencia(ArrayList<Conta> contas) {
		int nOrigem, nDestino, origem = 0, destino = 0;
		double valor;
		Scanner leitor = new Scanner(System.in);
		
		System.out.println("Qual a conta de origem?");
		nOrigem = leitor.nextInt();
		
		System.out.println("Qual a conta de destino?");
		nDestino = leitor.nextInt();
		
		System.out.println("Qual o valor a ser transferido?");
		valor = leitor.nextDouble();
		
		if (valor <= 0) {
			System.out.println("Só é possível transferir valores positivos.");
		} else {
			for (int i = 0; i < contas.size(); i++) {
				if (contas.get(i).getNumero() == nOrigem) {
					origem = i;
				}
				if (contas.get(i).getNumero() == nDestino) {
					destino = i;
				}
			}
			
			if (origem == 0 && destino == 0) {
				System.out.println("Não existem as contas de número " + nOrigem + " e " + nDestino);
			} else if (origem == 0) {
				System.out.println("A conta de origem (" + nOrigem + ") não existe.");
			} else if (destino == 0) {
				System.out.println("A conta de destino (" + nDestino + ") não existe.");
			} else {
				if (contas.get(origem).transferir(valor, true)) {
					contas.get(destino).transferir(valor, false);
					System.out.println("Transferência da conta " + nOrigem + " para a conta " + nDestino + " no valor de R$" + valor + " realizada com sucesso!");
				}
			}
		}
	}
}