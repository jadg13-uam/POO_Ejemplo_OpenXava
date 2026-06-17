document
.getElementById("formLogin")
.addEventListener("submit", async (e) => {

    e.preventDefault();

    const username =
        document.getElementById("username").value;

    const password =
        document.getElementById("password").value;

    const respuesta = await fetch("/login", {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify({
            username,
            password
        })

    });

    const datos = await respuesta.json();

    if (datos.success) {

        localStorage.setItem(
            "usuario",
            JSON.stringify(datos.usuario)
        );

        window.location =
            "dashboard.html";

    } else {

        alert(datos.mensaje);

    }

});