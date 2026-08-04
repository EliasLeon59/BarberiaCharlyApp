# BarberiaCharlyApp

Sistema web para la gestión de clientes y citas de la **Peluquería y Barbería Charly**.

## Descripción

BarberiaCharlyApp es una aplicación web desarrollada para facilitar la administración de clientes y citas de la Barbería Charly. El sistema permite registrar clientes, agendar citas y consultar las citas programadas mediante una interfaz web conectada a una base de datos MySQL.

## Problema identificado

Actualmente la gestión de clientes y citas se realiza de manera manual, lo que puede ocasionar pérdida de información, dificultad para consultar horarios disponibles y falta de organización en la atención de los clientes.

## Solución propuesta

Se desarrolló un sistema web que permite digitalizar el proceso de registro y control de citas, proporcionando una herramienta que facilita la administración de clientes y mejora la organización de los servicios ofrecidos por la barbería.

## Arquitectura del sistema

La aplicación utiliza una arquitectura basada en capas:

- **Cliente:** Usuario que interactúa con la aplicación mediante el navegador web.
- **Aplicación web:** Desarrollada con JSP y Servlets utilizando Java.
- **Servidor de aplicaciones:** GlassFish Server.
- **Base de datos:** MySQL para almacenar información de clientes y citas.

Flujo general:

```text
Usuario
   |
   v
Aplicación Web (JSP/Servlets)
   |
   v
GlassFish Server
   |
   v
Base de Datos MySQL
```

## Tabla de contenidos

- [Requerimientos](#requerimientos)
- [Instalación](#instalación)
- [Configuración](#configuración)
- [Uso](#uso)
- [Contribución](#contribución)
- [Roadmap](#roadmap)

## Requerimientos

### Software requerido

- Java JDK 17 o superior.
- Apache Maven.
- NetBeans IDE.
- GlassFish Server.
- MySQL Server.
- Navegador web.

### Paquetes y dependencias adicionales

El proyecto utiliza las siguientes dependencias:

- Jakarta Servlet API 6.0.0.
- Jakarta Servlet JSP JSTL API 3.0.0.
- MySQL Connector/J 8.4.0.
- JUnit Jupiter 5.10.0.

## Instalación

### 1. Clonar el repositorio

```bash
git clone https://github.com/EliasLeon59/BarberiaCharlyApp.git
```


Entrar al directorio:

```bash
cd BarberiaCharlyApp
```

### Configuración del ambiente de desarrollo

1. Instalar Java JDK.
2. Instalar Apache Maven.
3. Configurar GlassFish Server en NetBeans.
4. Configurar MySQL Server.
5. Abrir el proyecto mediante NetBeans.

### Ejecución del proyecto

1. Ejecutar un Clean and Build del proyecto.
2. Iniciar GlassFish Server.
3. Ejecutar la aplicación desde NetBeans.
4. Acceder mediante el navegador:

```text
http://localhost:8080/BarberiaCharlyApp/
```


### Ejecución de pruebas

Las pruebas pueden ejecutarse mediante Maven:

```bash
mvn test
```

## Configuración

### Base de datos

El sistema utiliza una base de datos MySQL llamada:

```text
barberia_charly
```


La conexión se configura en:

```text
Conexion.java
```

Donde se especifican:

- URL de conexión.
- Usuario.
- Contraseña.
- Controlador JDBC.

### Archivos de configuración

Archivos principales:

- `pom.xml` → Configuración Maven y dependencias.
- `glassfish-web.xml` → Configuración del servidor GlassFish.
- `nb-configuration.xml` → Configuración del proyecto en NetBeans.

## Uso

### Usuario final

El usuario puede:

- Registrar clientes.
- Agendar citas.
- Consultar citas programadas.

### Usuario administrador

El administrador puede:

- Consultar información registrada.
- Administrar la información almacenada en la base de datos.
- Mantener actualizado el sistema.

## Contribución

Para contribuir al proyecto:

### 1. Clonar el repositorio

```bash
git clone https://github.com/EliasLeon59/BarberiaCharlyApp.git
```


### 2. Crear una nueva rama

Ejemplo:

```bash
git checkout -b feature-nueva-funcionalidad
```


### 3. Realizar cambios

Modificar el código y realizar pruebas.

### 4. Crear commit

```bash
git commit -m "Descripción del cambio"
```


### 5. Enviar cambios

```bash
git push origin feature-nueva-funcionalidad
```


### 6. Crear Pull Request

Crear un Pull Request hacia la rama `develop` y esperar la revisión antes del merge.

## Roadmap

Funcionalidades consideradas para futuras versiones:

- Sistema de notificaciones para clientes.
- Recordatorios de citas mediante mensajes.
- Gestión de servicios disponibles.
- Control de historial de clientes.
- Mejoras en la interfaz gráfica.

## Video de demostración

El video de demostración muestra:

- Registro de clientes.
- Creación de citas.
- Consulta de citas.
- Funcionamiento general del sistema.

## Autor

Bernardo Elías León León

Proyecto desarrollado para la materia **Taller de productividad basada en herramientas tecnológicas**.
