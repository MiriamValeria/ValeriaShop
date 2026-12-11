package bot;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.math.BigDecimal;
import java.util.Locale;

public class LogicaBot {

    private final ClienteApi api = new ClienteApi();
    private final Gson gson = new Gson();

    public String responder(String mensaje) {

        mensaje = mensaje.trim();

        if (mensaje.startsWith("/")) {
            mensaje = mensaje.substring(1);
        }

        String[] partes = mensaje.split("\\s+", 2);
        String comando = partes[0].toLowerCase(Locale.ROOT);

        String argumento = partes.length > 1
                ? partes[1] : "";

        try {

            switch (comando) {

                case "start":
                case "ayuda":
                    return menu();

                case "listar":
                    return listar();

                case "buscar":
                    return buscar(argumento);

                case "categorias":
                    return categorias();

                case "agregar":
                    return agregar(argumento);

                default:
                    return "Comando desconocido.\n\n" + menu();
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "La consulta fue interrumpida.";

        } catch (Exception e) {
            return "No se pudo consultar la API. "
                    + "Intenta nuevamente.";
        }
    }

    private String menu() {

        return "Bienvenido a ValeriaShop\n\n"
                + "Comandos disponibles:\n\n"
                + "listar - Ver productos\n"
                + "buscar 1 - Buscar por ID\n"
                + "categorias - Ver categorias\n"
                + "agregar - Registrar producto\n"
                + "ayuda - Mostrar este menu";
    }

    private String listar() throws Exception {

        String json = api.get("/api/productos");

        JsonArray productos = JsonParser.parseString(json)
                .getAsJsonArray();

        if (productos.size() == 0) {
            return "No hay productos registrados.";
        }

        StringBuilder respuesta = new StringBuilder(
                "CATALOGO VALERIASHOP\n\n");

        for (int i = 0; i < productos.size(); i++) {

            JsonObject producto = productos.get(i)
                    .getAsJsonObject();

            respuesta.append(formatoProducto(producto))
                    .append("\n--------------------\n");
        }

        return respuesta.toString();
    }

    private String buscar(String argumento) throws Exception {

        long id;

        try {
            id = Long.parseLong(argumento.trim());

            if (id <= 0) {
                return "El ID debe ser mayor que cero.";
            }

        } catch (NumberFormatException e) {
            return "Escribe un ID valido. Ejemplo: buscar 1";
        }

        String json = api.get("/api/productos/" + id);

        if (json == null) {
            return "No existe un producto con ID " + id;
        }

        JsonObject producto = JsonParser.parseString(json)
                .getAsJsonObject();

        return "PRODUCTO ENCONTRADO\n\n"
                + formatoProducto(producto);
    }

    private String categorias() throws Exception {

        String json = api.get("/api/categorias");

        JsonArray categorias = JsonParser.parseString(json)
                .getAsJsonArray();

        StringBuilder respuesta = new StringBuilder(
                "CATEGORIAS VALERIASHOP\n\n");

        for (int i = 0; i < categorias.size(); i++) {

            JsonObject categoria = categorias.get(i)
                    .getAsJsonObject();

            respuesta.append("ID: ")
                    .append(categoria.get("id").getAsLong())
                    .append("\nCategoria: ")
                    .append(categoria.get("nombre").getAsString())
                    .append("\n");

            JsonArray productos = categoria
                    .getAsJsonArray("productos");

            for (int j = 0; j < productos.size(); j++) {

                JsonObject producto = productos.get(j)
                        .getAsJsonObject();

                respuesta.append("- ")
                        .append(producto.get("nombre").getAsString())
                        .append(" | $")
                        .append(producto.get("precio").getAsString())
                        .append("\n");
            }

            respuesta.append("\n--------------------\n");
        }

        return respuesta.toString();
    }

    private String agregar(String argumento) throws Exception {

        if (argumento.isBlank()) {

            return "Para agregar un producto escribe:\n\n"
                    + "agregar nombre|descripcion|precio|categoriaId\n\n"
                    + "Ejemplo:\n"
                    + "agregar Falda|Falda negra|280|1\n\n"
                    + "Categorias:\n"
                    + "1 - Ropa\n"
                    + "2 - Belleza\n"
                    + "3 - Accesorios\n"
                    + "4 - Calzado";
        }

        String[] datos = argumento.split("\\|", -1);

        if (datos.length != 4) {
            return "Formato incorrecto. Escribe agregar "
                    + "para consultar las instrucciones.";
        }

        BigDecimal precio;
        long categoriaId;

        try {
            precio = new BigDecimal(datos[2].trim());
            categoriaId = Long.parseLong(datos[3].trim());

        } catch (NumberFormatException e) {
            return "El precio o la categoria no son validos.";
        }

        if (datos[0].isBlank() || datos[1].isBlank()
                || precio.signum() <= 0 || categoriaId <= 0) {

            return "Completa todos los datos correctamente.";
        }

        JsonObject producto = new JsonObject();

        producto.addProperty("nombre", datos[0].trim());
        producto.addProperty("descripcion", datos[1].trim());
        producto.addProperty("precio", precio);
        producto.addProperty("categoriaId", categoriaId);

        int estado = api.post(
                "/api/productos", gson.toJson(producto));

        switch (estado) {

            case 201:
                return "Producto registrado correctamente:\n"
                        + datos[0];

            case 400:
                return "Datos incorrectos o categoria inexistente.";

            case 401:
                return "Error de autenticacion. Revisa las credenciales.";

            default:
                return "No se pudo registrar el producto. HTTP "
                        + estado;
        }
    }

    private String formatoProducto(JsonObject producto) {

        StringBuilder texto = new StringBuilder();

        texto.append("ID: ")
                .append(producto.get("id").getAsLong())
                .append("\nProducto: ")
                .append(producto.get("nombre").getAsString())
                .append("\nDescripcion: ")
                .append(producto.get("descripcion").getAsString())
                .append("\nCategoria: ")
                .append(producto.get("categoria").getAsString())
                .append("\nPrecio: $")
                .append(producto.get("precio").getAsString());

        if (producto.has("descuento")
                && !producto.get("descuento").isJsonNull()
                && producto.has("precioFinal")
                && !producto.get("precioFinal").isJsonNull()) {

            texto.append("\nDescuento: ")
                    .append(producto.get("descuento").getAsString())
                    .append("%")
                    .append("\nPrecio final: $")
                    .append(producto.get("precioFinal").getAsString());

        } else {
            texto.append("\nDescuento no disponible");
        }

        return texto.toString();
    }
}