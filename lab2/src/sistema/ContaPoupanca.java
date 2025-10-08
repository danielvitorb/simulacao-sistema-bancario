package sistema;

public class ContaPoupanca extends Conta{
	public ContaPoupanca(String nome) {
		super(nome);
	}
	
	public void sacar(double valor) {
		if (this.saldo < valor) {
			System.out.println("Saldo insuficiente, não é possível sacar esse valor.");
		} else {
			this.saldo -= valor;
			System.out.println("Saque de R$" + valor + " na conta " + this.numero + " realizado com sucesso!");
		}
	}
	
	public boolean transferir(double valor, boolean origem) {
		if (origem) {
			if (this.saldo < valor) {
				System.out.println("Saldo insuficiente, não é possível transferir esse valor.");
				return false;
			} else {
				this.saldo -= valor;
				return true;
			}
		} else {
			this.saldo += valor;
			return true;
		}
	}
}