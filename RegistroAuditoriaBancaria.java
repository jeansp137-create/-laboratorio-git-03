public class RegistroAuditoriaBancaria implements AutoCloseable {

    public RegistroAuditoriaBancaria() {
        System.out.println("Abriendo archivo de auditoría físico de 0 [bytes] en el sistema...");
    }

    public void registrarTransaccion(String mensaje) {
        System.out.println("Escribiendo 1 [registro] en el log: " + mensaje);
    }

    @Override
    public void close() {
        System.out.println("Cerrando archivo de auditoría. Liberando memoria y recursos del sistema operativo al 100 [%].");
    }
}