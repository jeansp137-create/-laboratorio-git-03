#include <iostream>
#include <fstream>
#include <string>
#include <cstring> // Necesario para strcpy

// AUDITORÍA: Violación de encapsulamiento. 
// Al ser un struct, sus atributos son públicos y cualquiera puede modificar el saldo en [COP] sin validaciones.
struct CuentaLegacy {
    char* titular;
    double saldo;
    int tipoCuenta; // 1: Ahorros, 2: Corriente
    double limiteSobregiro;
};

CuentaLegacy* crearCuenta(const char* nombre, double saldoInicial, int tipo) {
    // AUDITORÍA: Fuga de memoria (Memory Leak). Se reservan ~32 [bytes] para la estructura con 'new', 
    // pero nunca se usa 'delete' en todo el programa para liberar este bloque.
    CuentaLegacy* c = new CuentaLegacy();
    
    // AUDITORÍA: Fuga de memoria (Memory Leak). Se reservan 50 [bytes] para el arreglo de caracteres,
    // que quedarán huérfanos y colapsarán la RAM si el sistema opera continuamente.
    c->titular = new char[50];
    strcpy(c->titular, nombre);
    
    c->saldo = saldoInicial;
    c->tipoCuenta = tipo;
    c->limiteSobregiro = (tipo == 2) ? 500.0 : 0.0;
    return c;
}

void procesarRetiro(CuentaLegacy* c, double monto) {
    // AUDITORÍA: Problema de escalabilidad y diseño. 
    // Se usan condicionales 'if/else' evaluando 1 [número entero] (tipoCuenta) para decidir el comportamiento.
    // Esto viola principios de diseño; debería solucionarse utilizando Polimorfismo.
    if (c->tipoCuenta == 1 && c->saldo >= monto) {
        c->saldo -= monto;
    } else if (c->tipoCuenta == 2 && (c->saldo + c->limiteSobregiro) >= monto) {
        // AUDITORÍA: Fuga potencial de lógica y sin registro de auditoría de los [COP] retirados.
        c->saldo -= monto; 
    }
}