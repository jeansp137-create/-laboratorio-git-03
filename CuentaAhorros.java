public class CuentaAhorros extends CuentaBancaria {
    
    private double tasaInteres;

    public CuentaAhorros(String titular, double saldoInicial, double tasaInteres) {
        super(titular, saldoInicial); 
        this.tasaInteres = tasaInteres; 
    }
    @Override
    public void retirar(double monto) {
 
        if (monto > 0 && getSaldo() >= monto) { 
            double nuevoSaldo = getSaldo() - monto; 
            setSaldo(nuevoSaldo); 
            System.out.println("Retiro exitoso. Saldo actual: " + getSaldo() + " [COP]");
        } else {
            System.out.println("Error: Saldo insuficiente o monto inválido. Su saldo es: " + getSaldo() + " [COP]");
        }
    }

    @Override
    public void aplicarComisionMensual() {
  
        double comisionFija = 5000.0; 
        if (getSaldo() >= comisionFija) {
            setSaldo(getSaldo() - comisionFija);
            System.out.println("Comisión aplicada. Saldo actual: " + getSaldo() + " [COP]");
        }
    }
}
