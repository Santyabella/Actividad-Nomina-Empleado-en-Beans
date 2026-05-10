# Sistema de Nómina de Empleados

Proyecto desarrollado en Java utilizando Jakarta Faces (JSF), Maven y arquitectura MVC para la gestión básica de una nómina de empleados.

## Características

- Registro de empleados
- Cálculo automático de nómina
- Búsqueda por ID
- Actualización de empleados
- Eliminación de empleados
- Visualización de la nómina
- Validaciones con Bean Validation
- Interfaz gráfica con XHTML + CSS personalizado

## Tecnologías Utilizadas

- Java
- Maven
- Jakarta EE
- Jakarta Faces (JSF)
- CDI
- Hibernate Validator
- Tomcat
- XHTML
- CSS

## Arquitectura

El proyecto utiliza arquitectura MVC:

- Modelo
- DAO
- Servicio
- Bean
- Vista XHTML

## Estructura del Proyecto

```text
src/main/java
│
├── modelo
├── dao
├── servicio
└── controlador

src/main/webapp
│
├── resources
│   ├── css
│   └── img
│
├── index.xhtml
└── nominaEmpleados.xhtml
```

## Funcionalidades de Nómina

El sistema calcula automáticamente:

- Salario pagado
- Descuento de salud
- Descuento de pensión
- Auxilio de transporte
- Salario neto

## Ejecución del Proyecto

1. Clonar el repositorio
2. Importar como proyecto Maven
3. Configurar Tomcat
4. Ejecutar el proyecto

## Autor

Santiago Abella