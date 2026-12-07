# TaxiCorte2 – Alquiler de Vehículos

Aplicación de escritorio en **Java Swing** con base de datos **SQLite** para gestionar la información de una empresa de alquiler de vehículos (taxis).

| | |
|---|---|
| **Curso** | TSI302 – Programación Orientada a Objetos |
| **Grupo / Tema / Corte** | E192 – Tema A – Corte 2 |
| **Docente** | Mag. Carlos Adolfo Beltrán Castro |
| **Estudiante** | Janecker Oscarelis León Romero – 1127957627 |
| **Nota de autoevaluación** | 5.0 |

## Contenido del repositorio

| Entregable | Ubicación |
|---|---|
| Fuentes del proyecto (NetBeans) | [`src/`](src), [`nbproject/`](nbproject), `build.xml` |
| Documento de características generales | [`Documento_TaxiCorte2.docx`](Documento_TaxiCorte2.docx) / [`Documento_TaxiCorte2.pdf`](Documento_TaxiCorte2.pdf) |
| Base de datos (script) | [`Data/TaxiCorte2.sql`](Data/TaxiCorte2.sql) |
| Base de datos (archivo SQLite) | [`Data/TaxiCorte2.db`](Data/TaxiCorte2.db) |
| Ejecutable | [`dist/TaxiCorte2.jar`](dist/TaxiCorte2.jar) |

## Características

- **Punto 1 – Clases (Herencia y Polimorfismo):** clase padre abstracta `Persona` (código, nombre, dirección, teléfono) y clases hijas `Propietario` (cédula, sexo, peso, estatura, estado) y `Cliente` (servicios, abreviatura, estrato, cantidad, tipoPlan, valorPlan). Cada hija implementa `getTipo()` y sobrescribe `mostrarDatos()`.
- **Punto 2 – Menú principal con íconos:**
  - *Inicio:* Propietario, Taxis, separador, Clientes.
  - *Configuración:* Usuarios, Cambio de Clave, Acerca De, Salir.
  - **Ctrl+Alt+S** muestra los datos del estudiante y la nota de autoevaluación; el botón **Finalizar** cierra el programa.
- **Punto 3 – CRUD de Propietario:** carga desde la BD a un arreglo `Propietario[]`, formulario con el registro actual, tabla con el listado, botones Inicio / Anterior / Siguiente / Final, Nuevo + Guardar / Cancelar y Eliminar (con confirmación; la BD impide borrar propietarios con vehículos).

## Estructura

```
src/
  modelo/      Persona, Propietario, Cliente
  datos/       Conexion, PropietarioDAO
  vista/       FrmPrincipal, FrmPropietario
  taxicorte2/  Main, DatosEstudiante
  iconos/      íconos PNG del menú
Data/          TaxiCorte2.db y TaxiCorte2.sql
lib/           sqlite-jdbc-3.53.0.0.jar
dist/          TaxiCorte2.jar (+ lib y Data)
```

## Cómo ejecutar

Requiere **JDK 24** o superior.

- **Jar:** entrar a `dist/` y ejecutar `java -jar TaxiCorte2.jar` (las carpetas `lib` y `Data` deben estar junto al jar).
- **NetBeans:** *File → Open Project* → carpeta `TaxiCorte2` → *Run* (F6).

## Recrear la base de datos desde el script

```
sqlite3 TaxiCorte2.db < TaxiCorte2.sql
```
