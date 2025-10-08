package sistema;

public class ContaCorrente extends Conta implements ITributavel{
	public ContaCorrente(String nome) {
		super(nome);
	}
	
	public void sacar(double valor) {
		if (this.saldo < valor) {
			System.out.println("Saldo insuficiente, não é possível sacar esse valor.");
		} else if (this.saldo < valor * 1.05) {
			System.out.println("Saldo insuficiente, pois o saque em contas correntes possui uma taxa de 5% sobre o valor sacado e o saldo final não pode ficar negativo.");
		} else {
			this.saldo -= valor * 1.05;
			System.out.println("Saque de R$" + valor + " na conta " + this.numero + " realizado com sucesso!");
		}
	}
	
	public boolean transferir(double valor, boolean origem) {
		if (origem) {
			if (this.saldo < valor) {
				System.out.println("Saldo insuficiente, não é possível transferir esse valor.");
				return false;
			} else if (this.saldo < valor * 1.05) {
				System.out.println("Saldo insuficiente, pois a transferência em contas correntes possui uma taxa de 5% sobre o valor transferido e o saldo final não pode ficar negativo.");
				return false;
			} else {
				this.saldo -= valor * 1.05;
				return true;
			}
		} else {
			this.saldo += valor;
			return true;
		}
	}
	
	public double calculaTributos() {
		return this.saldo * 0.01;
	}
}