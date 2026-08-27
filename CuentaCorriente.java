public class CuentaCorriente extends CuentaBancaria {

    private double cupoSobregiro;
    private double comisionSobregiro;

    public CuentaCorriente(String titular, double saldoInicial, double cupoSobregiro, double comisionSobregiro) {
        super(titular, saldoInicial);
        this.cupoSobregiro = cupoSobregiro;
        this.comisionSobregiro = comisionSobregiro;
    }

    @Override
    public void retirar(double monto) {
        if (monto > 0 && getSaldo() + cupoSobregiro >= monto) {
            double nuevoSaldo = getSaldo() - monto;
            setSaldo(nuevoSaldo);
            System.out.println("Retiro exitoso. Saldo actual: " + getSaldo() + " [COP]");
        } else {
            System.out.println("Error: Saldo insuficiente o monto inválido. Su saldo es: " + getSaldo() + " [COP]");
        }
    }
    
    @Override
    public void aplicarComisionMensual() {
        if (getSaldo() < 0) {
            setSaldo(getSaldo() - comisionSobregiro);
            System.out.println("Comisión de sobregiro aplicada. Saldo actual: " + getSaldo() + " [COP]");
        } else {
            System.out.println("Sin comisión este mes. Saldo actual: " + getSaldo() + " [COP]");
        }
    }

}