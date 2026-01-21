Feature: Pruebas Automatizadas Banco Platinum y Veterinaria

  @CP4.1
  Scenario: Ingreso de usuario con datos almacenados en BD
    Given que el ejecutivo abre la pagina de login
    When ingresa el usuario "admin" y la clave "1234"
    And presiona el boton Entrar
    Then el sistema permite el acceso y redirige al Menu

  @CP4.2
  Scenario: Ingreso de usuario con datos erroneos
    Given que el ejecutivo abre la pagina de login
    When ingresa el usuario "usuario_falso" y la clave "error99"
    And presiona el boton Entrar
    Then el sistema muestra un mensaje de error

  @CP4.3
  Scenario: Registro de hora medica veterinaria
    Given que el ejecutivo esta en el panel de servicios
    When completa el formulario de registro de mascota
    And selecciona la fecha y hora medica
    Then el sistema confirma el registro de la hora veterinaria