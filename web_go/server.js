const express = require("express");
const cors = require("cors");
const bcrypt = require("bcrypt");
const pool = require("./db");

const app = express();

app.use(cors());
app.use(express.json());
app.use(express.urlencoded({ extended: true }));

app.use(express.static("public"));

app.post("/login", async (req, res) => {

    const { username, password } = req.body;

    try {

        // Buscar solamente por usuario
        const resultado = await pool.query(
            `SELECT *
             FROM usuario
             WHERE username = $1`,
            [username]
        );

        // Usuario no existe
        if (resultado.rows.length === 0) {

            return res.json({
                success: false,
                mensaje: "Usuario no encontrado"
            });

        }

        const usuario = resultado.rows[0];

        // Comparar contraseña con BCrypt
        const passwordValida = await bcrypt.compare(
            password,
            usuario.password
        );

        if (!passwordValida) {

            return res.json({
                success: false,
                mensaje: "Contraseña incorrecta"
            });

        }

        // Login correcto
        res.json({
            success: true,
            usuario: {
                id: usuario.id,
                username: usuario.username
            }
        });

    } catch (error) {

        console.error("Error login:", error);

        res.status(500).json({
            success: false,
            error: error.message
        });

    }

});

app.listen(3000, () => {
    console.log("Servidor ejecutándose en http://localhost:3000/login.html");
});