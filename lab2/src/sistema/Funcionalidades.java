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
			try {
				func.mostrarMenu();
				opcao = leitor.nextInt();
				leitor.nextLine();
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
						func.realizarTransferencia(listaDeContas);
						break;
						
					case 5:
						func.listarContas(listaDeContas);
						break;
						
					case 6:
						func.calcularTotalDeTributos(listaDeContas);
						break;
						
					case 7:
						System.out.println("Obrigado e volte sempre ao ByteBank!");
						break;
						
					default:
						System.out.println("Entrada inválida! Por favor, escolha uma opção de 1 a 7.");
						break;
				}
			} catch(InputMismatchException e) {
				System.out.println("Entrada inválida! Por favor, escolha uma opção de 1 a 7.");
				leitor.next();
		        opcao = 0;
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
		
		while (!valido) {
			System.out.println("Qual tipo de conta você deseja criar? (Digite 'c' para Conta Corrente ou 'p' para Conta Poupança)");
			tipo = leitor.nextLine();
			
			if (tipo.equalsIgnoreCase("c")) {
				ContaCorrente novaConta = new ContaCorrente(nome);
				contas.add(novaConta);
				System.out.println("Parabéns, " + nome + "! Sua Conta Corrente de número " + novaConta.getNumero() + " foi criada com sucesso!");
				valido = true;
				System.out.println();
			} else if (tipo.equalsIgnoreCase("p")) {
				ContaPoupanca novaConta = new ContaPoupanca(nome);
				contas.add(novaConta);
				System.out.println("Parabéns, " + nome + "! Sua Conta Poupança de número " + novaConta.getNumero() + " foi criada com sucesso!");
				System.out.println();
				valido = true;
			} else {
				System.out.println("Por favor, digite 'c' para Conta Corrente ou 'p' para Conta Poupança");
				System.out.println();
			}
		}
	}
	
	public void realizarDeposito(ArrayList<Conta> contas) {
		Scanner leitor = new Scanner(System.in);
		int numeroDaConta = 0;
		double valor = 0;
		boolean depositou = false, nConta = false, valorValido = false;
		
		while (!nConta) {
			try {
				System.out.println("Qual o número da conta que você deseja depositar?");
				numeroDaConta = leitor.nextInt();
				nConta = true;
			} catch(InputMismatchException e) {
				System.out.println("Digite um número de conta válido. (número inteiro)");
				System.out.println();
				leitor.next();
			}
		}
		
		while(!valorValido) {
			try {
				System.out.println("Qual o valor a ser depositado?");
				valor = leitor.nextDouble();
				valorValido = true;
			} catch(InputMismatchException e) {
				System.out.println("Por favor, digite um valor numerico para depositar.");
				System.out.println();
				leitor.next();
			}
		}
		
		
		if (valor <= 0) {
			System.out.println("Só é possível depositar valores positivos.");
		} else {
			for (int i = 0; i < contas.size(); i++) {
				if (numeroDaConta == contas.get(i).getNumero()) {
					contas.get(i).depositar(valor);
					depositou = true;
					System.out.println("Depósito de R$" + valor + " na conta " + numeroDaConta + " realizado com sucesso.");
					System.out.println();
					return;
				}
			}
			if (!depositou) {
				System.out.println("Não existe conta de número " + numeroDaConta + ". Depósito falhou.");
				System.out.println();
			}
		}
	}
	
	public void realizarSaque(ArrayList<Conta> contas) {
		int numeroDaConta = 0;
		double valor = 0;
		Scanner leitor = new Scanner(System.in);
		boolean sacou = false, nValido = false, valorValido = false;
		
		while(!nValido) {
			try {
				System.out.println("Qual o número da conta que você deseja sacar?");
				numeroDaConta = leitor.nextInt();
				nValido = true;
			} catch (InputMismatchException e){
				System.out.println("Digite um número de conta válido. (número inteiro)");
				System.out.println();
				leitor.next();
			}
		}
		
		while(!valorValido) {
			try {
				System.out.println("Qual o valor a ser sacado?");
				valor = leitor.nextDouble();
				valorValido = true;
			} catch(InputMismatchException e) {
				System.out.println("Por favor, digite um valor numerico para sacar.");
				System.out.println();
				leitor.next();
			}
		}
		
		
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
				System.out.println();
			}
		}
	}
	
	public void realizarTransferencia(ArrayList<Conta> contas) {
		int nOrigem = 0, nDestino = 0, origem = -1, destino = -1;
		double valor = 0;
		Scanner leitor = new Scanner(System.in);
		boolean origemV = false, destinoV = false, valorV = false;
		
		while (!origemV) {
			try {
				System.out.println("Qual o número da conta de origem?");
				nOrigem = leitor.nextInt();
				origemV = true;
			} catch(InputMismatchException e) {
				System.out.println("Digite um número de conta válido. (número inteiro)");
				System.out.println();
				leitor.next();
			}
		}
		
		while (!destinoV) {
			try {
				System.out.println("Qual o número da conta de destino?");
				nDestino = leitor.nextInt();
				destinoV = true;
			}catch(InputMismatchException e) {
				System.out.println("Digite um número de conta válido. (número inteiro)");
				System.out.println();
				leitor.next();
			}
		}
		
		while(!valorV) {
			try {
				System.out.println("Qual o valor a ser transferido?");
				valor = leitor.nextDouble();
				valorV = true;
			}catch(InputMismatchException e) {
				System.out.println("Digite um valor numérico para transferir.");
				System.out.println();
				leitor.next();
			}
		}
		
		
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
			
			if (origem == -1 && destino == -1) {
				System.out.println("Não existem as contas de número " + nOrigem + " e " + nDestino);
			} else if (origem == -1) {
				System.out.println("A conta de origem (" + nOrigem + ") não existe.");
			} else if (destino == -1) {
				System.out.println("A conta de destino (" + nDestino + ") não existe.");
			} else {
				if (contas.get(origem).transferir(valor, true)) {
					contas.get(destino).transferir(valor, false);
					System.out.println("Transferência da conta " + nOrigem + " para a conta " + nDestino + " no valor de R$" + valor + " realizada com sucesso!");
					System.out.println();
				}
			}
		}
	}
	
	public void listarContas(ArrayList<Conta> contas) {
		for (Conta conta : contas) {
			System.out.println("Número da conta: " + conta.getNumero());
			System.out.println("Nome do cliente: " + conta.getCliente());
			System.out.println("Saldo: R$" + conta.getSaldo());
			System.out.print("Tipo de conta: ");
			if (conta instanceof ITributavel) {
				System.out.println("Conta Corrente");
			} else {
				System.out.println("Conta Poupança");
			}
			System.out.println();
		}
	}
	
	public void calcularTotalDeTributos(ArrayList<Conta> contas) {
		double totalTributos = 0.0;
		for (Conta conta : contas) {
			if (conta instanceof ITributavel) {
				ITributavel contaTributavel = (ITributavel) conta;
				totalTributos += contaTributavel.calculaTributos();
			}
		}
		System.out.println("\n========================================");
		System.out.println("Total de tributos a recolher: R$ " + totalTributos);
		System.out.println("========================================");
	}
}