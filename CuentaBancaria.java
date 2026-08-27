public abstract class CuentaBancaria {
    
    private String titular;
    private double saldo; 

    // Constructor
    public CuentaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial; 
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo; 
    }

    protected void setSaldo(double nuevoSaldo) {
        this.saldo = nuevoSaldo;
    }

    public abstract void aplicarComisionMensual();
    public abstract void retirar(double monto); 
}