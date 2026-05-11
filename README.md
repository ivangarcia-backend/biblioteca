# 📚 API REST - Gestión de Biblioteca

API REST desarrollada con Spring Boot para la gestión de libros en una biblioteca.  
Proyecto enfocado en la práctica de arquitectura backend, validaciones, manejo de errores y uso de Streams en Java.

---

## 🚀 Descripción

Este proyecto permite gestionar una colección de libros mediante una API REST, aplicando arquitectura en capas y buenas prácticas de desarrollo backend.

---

## 🧱 Arquitectura

- Arquitectura en capas:
  - Controller
  - Service
  - Repository

- Uso de DTOs para entrada y salida de datos
- Separación clara de responsabilidades

---

## 📌 Funcionalidades

### 📖 Gestión de libros

- Crear un libro
- Obtener todos los libros
- Obtener un libro por ID
- Eliminar un libro

### 🔎 Consultas y filtros

- Obtener libros disponibles
- Obtener libros por autor
- Obtener solo títulos de libros
- Calcular número total de libros
- Calcular número de libros disponibles

---

## 📡 Endpoints

### 📖 Gestión básica

- **GET** `/books` → Obtener todos los libros  
- **GET** `/books/{id}` → Obtener libro por ID  
- **POST** `/books` → Crear un nuevo libro  
- **DELETE** `/books/{id}` → Eliminar un libro  

### 🔎 Consultas avanzadas

- **GET** `/books/available` → Libros disponibles  
- **GET** `/books/by-author?author=xxx` → Libros por autor  
- **GET** `/books/titles` → Solo títulos de los libros  
- **GET** `/books/count` → Número total de libros  
- **GET** `/books/count-available` → Número de libros disponibles  

---

## ✅ Validaciones

- El título no puede estar vacío
- El autor no puede estar vacío
- El ID no puede ser nulo

---

## ⚠️ Manejo de errores

- Libro no encontrado → excepción personalizada
- Errores de validación → mensajes claros de respuesta
- Manejo global con `@ControllerAdvice`

---

## 📊 Conceptos aplicados

- Streams en Java (filtros, transformaciones y cálculos)
- Validación con `@Valid`
- Excepciones personalizadas
- Logging de peticiones y errores
- Separación de responsabilidades

---

## 🛠️ Tecnologías

- Java 17
- Spring Boot
- JPA / Hibernate
- Maven
- Jakarta Validation

---

## 🎯 Objetivo del proyecto

Consolidar fundamentos de desarrollo backend mediante la creación de una API REST estructurada, aplicando buenas prácticas como arquitectura en capas, validaciones, manejo de errores y uso de Streams en Java.

---

## 📫 Autor

- 🔗 GitHub: [ivangarcia-backend](https://github.com/IvanDataProjects)  
- 🔗 LinkedIn: [Iván García Raso](https://www.linkedin.com/in/ivan-garcia-raso)

---

⚡ Proyecto de práctica backend con Spring Boot orientado a buenas prácticas y estructura limpia.
