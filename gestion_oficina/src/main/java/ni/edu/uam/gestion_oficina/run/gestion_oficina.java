package ni.edu.uam.gestion_oficina.run;

import org.openxava.util.*;

/**
 * Ejecuta esta clase para arrancar la aplicación.
 */

public class gestion_oficina {

	public static void main(String[] args) throws Exception {
		//DBServer.start("gestion_oficina-db"); // Para usar tu propia base de datos comenta esta línea y configura src/main/webapp/META-INF/context.xml
		AppServer.run("gestion_oficina"); // Usa AppServer.run("") para funcionar en el contexto raíz
	}

}
