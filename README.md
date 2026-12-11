# ValeriaShop

Proyecto integrador individual de Desarrollo Web.

## Datos de la alumna

- Nombre: Miriam Valeria Arellano Dieguez
- Matrícula: 20253DS032
- Grupo: DSM 4B
- Profesor: Eliel Rodríguez
- Universidad: UTEZ

## Descripción del proyecto

ValeriaShop es un sistema de tienda en línea que permite consultar productos, buscar por ID, visualizar categorías, consultar descuentos y registrar nuevos productos mediante un bot de Telegram.

El sistema utiliza dos microservicios desplegados en Railway que se comunican mediante peticiones HTTP.

## Tecnologías utilizadas

- Java 17
- Spring Boot
- Spring Data JPA
- Spring Security
- MySQL
- Node.js
- Express
- Maven
- Gson
- Telegram Bot API
- Railway
- Postman
- Git y GitHub

## Arquitectura del sistema

```mermaid
flowchart TD
    A[Usuario en Telegram] <--> B[Bot Java local]
    B <--> C[Spring Boot - Railway]
    C <--> D[(MySQL)]
    C <--> E[Node.js - Railway]
```

El bot de Telegram se ejecuta localmente y únicamente se comunica con el servicio principal. Spring Boot consulta los productos almacenados en MySQL y solicita los descuentos al servicio auxiliar.

## Estructura del repositorio

- servicio-principal: API REST desarrollada con Spring Boot.
- servicio-auxiliar: API de descuentos desarrollada con Node.js.
- bot-telegram: cliente desarrollado en Java.

## URL de los servicios

### Servicio principal

https://valeriashop-production.up.railway.app

### Servicio auxiliar

https://capable-gentleness-production-c444e5d5.up.railway.app

### Bot de Telegram

https://t.me/ValeriaShop2026_bot

Username: @ValeriaShop2026_bot

## Endpoints del servicio principal

| Método | Ruta | Autenticación |
|---|---|---|
| GET | /api/productos | Pública |
| GET | /api/productos/{id} | Pública |
| GET | /api/categorias | Pública |
| GET | /api/categorias/{id}/productos | Pública |
| POST | /api/productos | Basic Auth |

## Servicio auxiliar de descuentos

El servicio auxiliar recibe el precio y la categoría de un producto para calcular el porcentaje de descuento y el precio final.

Ejemplo de petición:

GET /api/descuento?precio=350&categoria=Ropa

Ejemplo de respuesta:

```json
{
    "porcentaje": 10,
    "precioFinal": 315
}
```

### Descuentos por categoría

| Categoría | Descuento |
|---|---|
| Ropa | 10% |
| Belleza | 15% |
| Accesorios | 20% |
| Calzado | 5% |

El servicio auxiliar no utiliza una base de datos.

## Comandos del bot

| Comando | Función |
|---|---|
| /start | Mostrar menú de bienvenida |
| listar | Consultar todos los productos |
| buscar 1 | Buscar un producto por ID |
| categorias | Mostrar categorías y productos |
| agregar | Mostrar instrucciones de registro |
| ayuda | Mostrar comandos disponibles |

### Ejemplo para registrar un producto

```
agregar Falda|Falda negra|280|1
```

### Ejemplo para buscar un producto

```
buscar 1
```

Si el producto no existe, el bot muestra un mensaje indicando que no se encontró el ID solicitado.

## Base de datos

El sistema utiliza MySQL con dos entidades principales:

- Categoria
- Producto

Se implementó una relación de uno a muchos mediante las anotaciones @OneToMany y @ManyToOne.

Una categoría puede tener varios productos y cada producto pertenece a una categoría.

La llave foránea categoria_id se encuentra en la tabla productos.

## Seguridad

Se implementó Spring Security con autenticación Basic Auth.

Las consultas GET son públicas, mientras que las peticiones POST requieren credenciales válidas.

El token de Telegram y las credenciales se almacenan en archivos locales que están excluidos del repositorio mediante .gitignore.

Las credenciales de la base de datos se configuran mediante variables de entorno en Railway.

## Ejecución del bot

1. Clonar el repositorio.
2. Abrir la carpeta bot-telegram en IntelliJ IDEA.
3. Cargar las dependencias de Maven.
4. Crear el archivo token.txt.
5. Colocar el token proporcionado por BotFather.
6. Crear el archivo credenciales.txt.
7. Colocar las credenciales con el formato usuario:contrasena.
8. Ejecutar la clase Main.java.
9. Abrir Telegram y buscar @ValeriaShop2026_bot.
10. Enviar los comandos correspondientes.

Los archivos token.txt y credenciales.txt deben estar junto al archivo pom.xml.

El bot debe permanecer ejecutándose localmente para responder los mensajes.

## Pruebas realizadas en Postman

| Prueba | Resultado |
|---|---|
| Consultar todos los productos | 200 OK |
| Consultar producto por ID | 200 OK |
| Consultar producto inexistente | 404 Not Found |
| Consultar productos por categoría | 200 OK |
| Registrar sin autenticación | 401 Unauthorized |
| Registrar con credenciales incorrectas | 401 Unauthorized |
| Registrar con credenciales correctas | 201 Created |
| Registrar datos incorrectos | 400 Bad Request |
| Comunicación entre microservicios | Correcta |

## Pruebas realizadas en Telegram

- Menú de bienvenida.
- Listado de productos.
- Búsqueda de productos existentes.
- Búsqueda de productos inexistentes.
- Consulta de categorías.
- Registro de nuevos productos.
- Visualización de descuentos y precios finales.

## Conclusión

Durante el desarrollo de ValeriaShop se aplicaron los conocimientos adquiridos en la materia de Desarrollo Web, utilizando APIs REST, bases de datos relacionales, autenticación y comunicación entre microservicios.

El proyecto integra Spring Boot, MySQL, Node.js y Telegram para ofrecer un sistema funcional que permite consultar y registrar productos desde un bot conectado a servicios desplegados en la nube.
