package sistema;

public abstract class Conta {
	private static int proxnumero = 100;
	protected int numero;
	protected String cliente;
	protected double saldo;
	
	public Conta(String nome) {
		this.numero = ++proxnumero;
		this.cliente = nome;
		this.saldo = 0;
	}
	
	public void depositar(double valor) {
		this.saldo += valor;
	}
	
	public abstract void sacar(double valor);
	
	public abstract boolean transferir(double valor, boolean origem);
	
	public int getNumero() {
		return this.numero;
	}
	
	public double getSaldo() {
		return this.saldo;
	}
	
	public String getCliente() {
		return this.cliente;
	}
}