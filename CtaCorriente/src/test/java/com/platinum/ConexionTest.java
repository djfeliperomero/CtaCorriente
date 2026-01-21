package com.platinum;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import java.sql.Connection;
import java.sql.DriverManager;
import org.junit.jupiter.api.Test;

public class ConexionTest {
	@Test
    public void testConexion() {
       
        String url = "jdbc:mysql://localhost:3306/Cuentas_clientes";
        String user = "root";
        String pass = "1234"; 

        try {
            Connection cn = DriverManager.getConnection(url, user, pass);
            assertNotNull(cn, "La conexión falló");
            System.out.println("Conexión exitosa al Banco Platinum");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}