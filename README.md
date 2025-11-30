markdown
# Gestión de Clientes - Proyecto Java Swing + MySQL

Este proyecto implementa una aplicación de escritorio en **Java Swing** conectada a una base de datos **MySQL**.  
Está organizado en arquitectura **MVC** y permite gestionar clientes (crear, leer, actualizar, eliminar y buscar).

---

## 📂 Estructura del proyecto

Domingo/ ├─ src/ │ ├─ modelo/ │ │ ├─ Cliente.java │ │ ├─ ClienteDAO.java │ │ └─ ConexionBD.java │ ├─ vista/ │ │ └─ VentanaPrincipal.java │ ├─ controlador/ │ │ └─ Controlador.java │ └─ Main.java ├─ lib/ │ └─ mysql-connector-j-9.4.0.jar ├─ .vscode/ │ ├─ launch.json │ ├─ tasks.json │ └─ settings.json └─ ejecutar.bat

Código

---

## ⚙️ Requisitos previos

- **Java JDK** instalado y configurado en el PATH.
- **MySQL Server** y **phpMyAdmin** instalados.
- Archivo `mysql-connector-j-9.4.0.jar` colocado en la carpeta `lib`.

---

## 🗄️ Base de datos

La aplicación crea automáticamente la base de datos y la tabla si no existen:

```sql
CREATE DATABASE gestion_clientes;

USE gestion_clientes;

CREATE TABLE clientes (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(50),
  apellidos VARCHAR(80),
  email VARCHAR(100)
);
Conexión:

Host: localhost

Puerto: 3306

Usuario: root

Contraseña: (vacía)

🚀 Compilación y ejecución
Opción 1: Usando ejecutar.bat
En Windows, simplemente ejecutar:

cmd
ejecutar.bat
Opción 2: Manualmente
Compilar:

cmd
javac -cp ".;lib/mysql-connector-j-9.4.0.jar" src/Main.java src/modelo/*.java src/vista/*.java src/controlador/*.java
Ejecutar:

cmd
java -cp ".;lib/mysql-connector-j-9.4.0.jar;src" Main

🖥️ Funcionalidades
Cargar datos: muestra todos los clientes en un JTable.

Añadir cliente: inserta un nuevo cliente en la BD.

Eliminar cliente: borra el cliente seleccionado por ID.

Modificar cliente: actualiza los datos del cliente seleccionado.

Buscar por nombre: filtra clientes usando LIKE en SQL.

Manejo de errores: mensajes con JOptionPane y cierre correcto de conexiones.

🎨 Interfaz gráfica
La ventana principal se llama Gestión de Clientes e incluye:

Un JTable con JScrollPane.

Campos de texto: nombre, apellidos, email.

Campo de búsqueda por nombre.

Botones: Cargar datos, Añadir cliente, Modificar cliente, Eliminar cliente, Buscar.

📌 Notas
El proyecto está pensado para Visual Studio Code sin Maven ni Gradle.

La configuración de compilación y ejecución está en .vscode/tasks.json y .vscode/launch.json.

Se recomienda usar cmd.exe como shell en VS Code para evitar problemas con PowerShell.