public class Main {
    public static void main(String[] args) {
        
        System.out.println("--- INICIANDO SISTEMA BANCARIO ---");
        
        CuentaAhorros miAhorro = new CuentaAhorros("Julián", 50000.0, 1.5); 
        CuentaCorriente miCorriente = new CuentaCorriente("Empresa XYZ", 100000.0, 50000.0, 15000.0); 

        try (RegistroAuditoriaBancaria log = new RegistroAuditoriaBancaria()) {
            
            log.registrarTransaccion("Operaciones para Cuenta de Ahorros");
            miAhorro.retirar(60000.0); 
            miAhorro.retirar(20000.0); 
            miAhorro.aplicarComisionMensual(); 

            System.out.println("----------------------------------");

            log.registrarTransaccion("Operaciones para Cuenta Corriente");
            miCorriente.retirar(120000.0); 
            miCorriente.aplicarComisionMensual(); 
            
        } 
        System.out.println("--- SISTEMA FINALIZADO CORRECTAMENTE ---");
    }
}