const express = require("express");

const app = express();
const PORT = process.env.PORT || 3000;

const descuentos = {
    ropa: 10,
    belleza: 15,
    accesorios: 20,
    calzado: 5
};

app.get("/api/descuento", (req, res) => {

    const precio = Number(req.query.precio);
    const categoria = String(req.query.categoria || "")
        .trim().toLowerCase();

    if (!Number.isFinite(precio) || precio <= 0 || !categoria) {
        return res.status(400).json({
            mensaje: "Precio o categoria incorrectos"
        });
    }

    const porcentaje = descuentos[categoria] ?? 0;

    const precioFinal = Number(
        (precio - precio * porcentaje / 100).toFixed(2)
    );

    res.json({
        porcentaje: porcentaje,
        precioFinal: precioFinal
    });
});

app.listen(PORT, "0.0.0.0", () => {
    console.log("Servicio de descuentos iniciado en puerto " + PORT);
});
