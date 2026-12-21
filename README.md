🧠 Evaluación Final Transversal – Llanquihue Tour v2.0


👤 Autor del proyecto
Nombre completo: José Guillermo Carrillo Marín 

Carrera: Analista Programador Computacional (Campus Virtual)

Sede: Campus Virtual / Santiago (Macul)


📘 Descripción general del sistema

Este proyecto corresponde a la Evaluación Final Transversal (EFT) de la asignatura Desarrollo Orientado a Objetos I para el caso Llanquihue Tour (agencia de turismo en la comuna de Llanquihue, Región de Los Lagos). La versión 3.0 modela y gestiona personas categorizadas (Persona → Cliente, GuiaTuristico, Proveedor), unidades de transporte (Vehiculo), itinerarios (PaqueteTuristico) y reservas (Reserva), aplicando encapsulamiento, composición (Direccion, Rut), excepción personalizada (RutInvalidoException), herencia, polimorfismo (Registrable, @Override, sobrecarga e instanceof), colecciones (ArrayList, HashMap, Stack) y persistencia en archivo plano llanquihue_v2.txt junto con una interfaz gráfica en Swing (VentanaPrincipal).


🧱 Estructura general del proyecto

    src/main/java/
├── data/
│   └── GestorEntidades.java          # List<Registrable>, HashMap, Stack, sobrecarga, instanceof y E/S .txt
├── model/
│   ├── Registrable.java              # Contrato: registrar() y mostrarDatos()
│   ├── RutInvalidoException.java     # Excepcion personalizada con toString()
│   ├── Rut.java                      # Objeto de valor validado
│   ├── Direccion.java                # Composicion (calle, comuna)
│   ├── Persona.java                  # Clase abstracta base
│   ├── Cliente.java                  # Subclase de Persona
│   ├── GuiaTuristico.java            # Subclase de Persona
│   ├── Proveedor.java                # Subclase de Persona
│   ├── Vehiculo.java                 # Unidad operativa (Registrable)
│   ├── PaqueteTuristico.java         # Itinerario, horario, precio y guia (Registrable)
│   └── Reserva.java                  # Vinculo cliente, paquete, cupos y total (Registrable)
├── ui/
│   └── VentanaPrincipal.java         # Ventana JFrame, formulario dinamico, busqueda emergente y main()
└── utils/
    └── ValidadorUtils.java           # Normalizacion de RUT y lectura/escritura de archivos .txt

 
⚙️ Instrucciones para clonar y ejecutar el proyecto
    

1.Clona el repositorio desde GitHub:
git clone https://github.com/jgcarrillo-sudo/llanquihue-tour-eft.git

2.Abre el proyecto en IntelliJ IDEA.

3.Verifica que el archivo de persistencia llanquihue_v2.txt esté en el directorio de trabajo del proyecto (se crea automáticamente al guardar o cerrar la ventana si no existe).

4.Ejecuta el método main de ui.VentanaPrincipal (en la v2.0 no existe app/Main.java; el punto de entrada gráfico está en ui/VentanaPrincipal.java).

* Utiliza el formulario para crear registros, el botón Buscar para consultas emergentes por RUT, patente, código de paquete o folio, Ver Todo para el reporte polimórfico, Historial para revisar el Stack y Guardar para respaldar en llanquihue_v2.txt. *

Repositorio GitHub: https://github.com/jgcarrillo-sudo/llanquihue-tour-eft
Fecha de entrega: 20/12/2026
