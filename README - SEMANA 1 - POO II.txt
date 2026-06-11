Aplicación: Sistema de Registro de Estudiantes  
Lenguaje: Java (NetBeans)  

------------------------------------------------------------  
1. DESCRIPCIÓN GENERAL  
------------------------------------------------------------  

Esta aplicación es un sistema de escritorio desarrollado en Java que permite 
gestionar información de estudiantes utilizando archivos de acceso secuencial.

El sistema permite:  
- Registrar estudiantes  
- Listar estudiantes almacenados  
- Eliminar estudiantes por código  

La información se guarda en el archivo: estudiantes.txt. Para ello, utiliza 
flujos de datos (DataOutputStream y DataInputStream).

------------------------------------------------------------  
2. ESTRUCTURA DEL PROYECTO  
------------------------------------------------------------

El proyecto está organizado en paquetes:

- entidades: clase Estudiante (representa la entidad principal del sistema con 
	los atributos:código, nombres, apellidos, carrera, ciclo y teléfono).
 
- datos: clase ArchivoDatos (se encarga del manejo del archivo: guardar, leer 
	y sobrescribir datos).

	Funciones:
	 + escribirArchivo(): guarda un estudiante en el archivo
	 + leerArchivo(): recupera todos los estudiantes
	 + sobrescribirArchivo(): actualiza el archivo (usado al eliminar)

- logica: clase LogicaEstudiante (actúa como intermediario entre la interfaz y 
	los datos).

	Funciones:
	 + registrarEstudiante()
	 + obtenerListaEstudiantes()
	 + eliminarEstudiante()

- presentacion: interfaces gráficas (formularios del sistema)  

	Incluye 4 formularios principales:

	1. Ventana Principal
		• Muestra el menú del sistema
		• Contiene 3 botones:
			+ Registrar
			+ Listar
			+ Eliminar

	2. Registro de Estudiante
		• Permite ingresar los datos del estudiante
		• Campos: código, nombres, apellidos, facultad, ciclo, teléfono
		• Botón "Registrar": guarda el estudiante en el archivo
		• Botón "Salir": cierra la ventana

	3. Listado de Estudiantes
		• Muestra todos los registros en una tabla (JTable)
		• Los datos se cargan leyendo el archivo
		• Botón "Salir"

	4. Eliminar Estudiante
		• Permite ingresar el código de un estudiante
		• Botón "Confirmar": elimina el registro si existe
		• Botón "Salir"

------------------------------------------------------------  
3. FUNCIONAMIENTO  
------------------------------------------------------------  

- Registro: guarda datos en el archivo  
- Listado: lee y muestra datos  
- Eliminación: borra un registro y actualiza el archivo  

------------------------------------------------------------  
