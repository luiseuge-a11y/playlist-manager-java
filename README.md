# Gestor de Playlist Musical (Lista Enlazada Simple en Java)

Aplicación de consola desarrollada en **Java (JDK 25)** para la asignatura **Estructura de Datos**, que implementa una lista enlazada simple con punteros explícitos a `cabeza` y `cola` para gestionar una lista de reproducción musical mediante operaciones CRUD y simulación de reproducción.

## Datos Académicos
* **Alumno:** Luis Eugenio Jiménez Rodríguez (Matrícula: BM26520628)
* **Programa:** Licenciatura en Ingeniería en Inteligencia Artificial y Big Data
* **Catedrático:** Mtro. Arturo Caballero Altamirano

## Estructura del Proyecto
```text
playlist-manager-java/
├── src/
│   ├── Cancion.java            # Modelo de datos (id, titulo, artista, duracionSegundos)
│   ├── Nodo.java               # Nodo de lista enlazada simple con referencia al siguiente nodo
│   ├── ListaReproduccion.java  # Lógica de lista enlazada (cabeza, cola, actual y operaciones CRUD)
│   └── Main.java               # Menú interactivo de consola y batería de casos de prueba
└── README.md