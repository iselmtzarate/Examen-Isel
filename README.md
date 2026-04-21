# transportes-isel
Prueba del examen

API REST para la gestión de órdenes de transporte y conductores, desarrollada con **Spring Boot** y **PostgreSQL**.

## Requisitos previos
- Java 17 (o superior)
- Maven 3.8+
- PostgreSQL
- Docker y Docker Compose (opcional, para ejecución en contenedor)
- IDE Eclipse/STS (Spring Tool Suite)

## Instalación y ejecución
1. Datos del repositorio
    1.1 Descargar git en el siguiente link: https://github.com/iselmtzarate/Examen-Isel
    1.2 Elegir la ubicación a guardar el archivo

2. Carpeta logs
	2.1 La carpeta que dice logs guardarla en raíz “C:\logs”

3. Importar en Eclipse/STS
	3.1 Abrir Eclipse/STS. 
	3.2 Seleccionar File → Import → Existing Maven Project.
	3.3 Elegir la carpeta del proyecto descargado.

4. Configurar base de datos
	4.1 Crear la base de datos en PostgreSQL, ejemplo: “transportes_isel”.
	4.2 Una vez creada la carpeta configurar usuario y contraseña en application.properties

5. Ejecutar el proyecto
	5.1 Botón derecho sobre la clase principal → Run As → Spring Boot App (STS) o Java Application (Eclipse).

6. Datos sobre la API
	6.1 La API estará disponible en: http://localhost:8080 con puerto: 8080

## Favor de leer el archivo .docx que se encuentra en la carpeta de Documentacion para tener más información de todo lo que se elaboró