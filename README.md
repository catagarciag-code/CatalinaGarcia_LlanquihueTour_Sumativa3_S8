![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# Agencia Llanquihue Tour - Sumativa (Semana 8)

## 👤 Autor del proyecto
- **Nombre completo:** Catalina García Santana
- **Sección:** PRY2202
- **Carrera:** Analista Programador Computacional
- **Sede:** Duoc UC Online

---

## 📌 Descripción del Proyecto
Este proyecto consiste en una aplicación en Java desarrollada bajo el paradigma de Programación Orientada a Objetos (POO) para la gestión operativa y registro de servicios de la Agencia Llanquihue Tour.

El sistema aplica conceptos fundamentales como:

- **Interfaces:** Creación del contrato común `Registrable` para definir la firma del método `mostrarResumen()`.
- **Polimorfismo:** Implementación del contrato en múltiples clases del modelo (`Guia`, `Vehiculo` y `AsignacionGuia`).
- **Colecciones e `instanceof`:** Administración de objetos en una colección genérica `ArrayList<Registrable>` dentro de `GestorRegistro`, evaluando el tipo real de cada objeto en tiempo de ejecución.
- **Interfaz Gráfica (GUI):** Captura interactiva de datos y despliegue del resumen consolidado utilizando ventanas emergentes de `JOptionPane`.

---

## 🗂️ Estructura del Proyecto
```text
src/
├── data/
│   └── GestorRegistro.java     # Gestión del ArrayList<Registrable> e instanceof
├── model/
│   ├── AsignacionGuia.java     # Clase que implementa Registrable (Sector)
│   ├── Guia.java               # Clase que implementa Registrable (Nombre y Especialidad)
│   ├── Registrable.java        # Interfaz común con método mostrarResumen()
│   ├── ServicioTuristico.java  # Superclase base de herencia
│   └── Vehiculo.java           # Clase que implementa Registrable (Modelo y Capacidad)
└── ui/
    └── Main.java               # Clase principal e interfaz gráfica con JOptionPane
```

---

## 💻 Requisitos y Ejecución
- **Lenguaje:** Java (JDK 17 o superior)
- **IDE Recomendado:** NetBeans / IntelliJ IDEA

**Pasos para ejecutar:**
1. Clonar o descargar el repositorio.
2. Abrir el proyecto en el IDE.
3. Ejecutar la clase principal `Main.java` localizada en el paquete `ui`.

---

## 📹 Video Explicativo
- **Enlace al video:** [https://drive.google.com/file/d/11pn-zkQCe1-YsWHg2WpF5Nadrjoqjg0O/view]
