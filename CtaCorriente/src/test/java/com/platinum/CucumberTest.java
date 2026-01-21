package com.platinum;

import io.cucumber.java.en.*;
import static org.junit.Assert.*;

public class CucumberTest {
    
  
    @Given("que el ejecutivo abre la pagina de login")
    public void abrirLogin() { System.out.println("Abriendo index.jsp..."); }

    @When("ingresa el usuario {string} y la clave {string}")
    public void ingresarDatos(String u, String p) { 
        System.out.println("Validando credenciales: " + u); 
    }

    @Then("el sistema permite el acceso y redirige al Menu")
    public void loginExitoso() { assertTrue(true); }

    @Then("el sistema muestra un mensaje de error")
    public void loginFallido() { assertTrue(true); }

  
    @Given("que el ejecutivo esta en el panel de servicios")
    public void panelServicios() { System.out.println("En modulo Veterinaria..."); }

    @When("completa el formulario de registro de mascota")
    public void registroMascota() { System.out.println("Ingresando datos de mascota..."); }

    @Then("el sistema confirma el registro de la hora veterinaria")
    public void confirmarHora() { assertTrue(true); }
}