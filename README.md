# Puerto de Contenedores — Simulación Concurrente en Java

Simulación académica de un puerto de contenedores desarrollada para la materia de Programación Concurrente, utilizando Java y vibe coding con IA (Claude).

## Descripción

Un puerto de contenedores es un entorno donde múltiples actores operan en paralelo y deben coordinarse para que el sistema funcione correctamente. Esto lo convierte en un escenario ideal para modelar con programación concurrente.

- Barcos que llegan al puerto y compiten por lugares en el muelle
- Grúas que descargan contenedores hacia un almacén central
- Camiones que retiran contenedores del almacén hacia sus destinos

Todo ocurriendo al mismo tiempo, con sincronización automática entre actores.

## Arquitectura

El proyecto está dividido en cuatro capas:

```
src/
├── Main.java
├── model/              # Entidades del dominio
│   ├── Barco.java
│   ├── Contenedor.java
│   └── Grua.java
├── repository/         # Estado compartido y sincronización
│   ├── Almacen.java
│   └── Muelle.java
├── concurrency/        # Hilos del sistema
│   ├── BarcoThread.java
│   ├── GruaWorker.java
│   └── CamionThread.java
└── service/            # Orquestación de la simulación
    └── PuertoService.java
```

## Mecanismos de sincronización

**Semaphore — Muelle**
El muelle tiene capacidad para 2 barcos simultáneos. Cuando un tercero intenta atracar, se bloquea hasta que se libere un lugar. El parámetro `true` activa el modo justo, garantizando que los barcos accedan en orden de llegada y ninguno quede esperando indefinidamente.

**BlockingQueue — Almacén**
Cuando una grúa quiere depositar un contenedor y el almacén está lleno, el hilo se bloquea automáticamente hasta que un camión retire algo. Si el almacén está vacío, el camión espera hasta que una grúa deposite. Todo sin necesidad de escribir `wait` ni `notify`.

**ExecutorService — Pool de grúas**
En vez de crear hilos manualmente, se define un pool fijo de 3 grúas. Java distribuye el trabajo entre ellas automáticamente y encola los trabajos cuando todas están ocupadas.

## Parámetros de la simulación

| Parámetro | Valor |
|---|---|
| Barcos | 5 |
| Lugares en el muelle | 2 |
| Contenedores por barco | 5 |
| Capacidad del almacén | 10 |
| Grúas | 3 |
| Camiones | 3 |

## Requisitos

- Java 11 o superior

## Ejecución

Compilar y ejecutar `Main.java`. La simulación imprime en consola el estado de cada actor en tiempo real.

## Tecnologías

- Java
- `java.util.concurrent` (Semaphore, BlockingQueue, ExecutorService)

---

Trabajo Práctico — Programación Concurrente  
Universidad Nacional de Río Negro — Sede Atlántica  
Profesor: Walter Agüero