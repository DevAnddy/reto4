#language: es

Característica: Consultar informe del sector petrolero desde la pagina persona
  Como usuario del Banco Banistmo
  Quiero acceder a la información del informe del sector petrolero desde la pagina persona
  Para ver la oferta de petroleo

  @userhistory1 @Test
  Escenario: Visualizar el PDF del informe del sector petrolero

    Dado que el usuario ingresa a la pagina de Banistmo
    Cuando el usuario accede a la sección de corporativos
    Y hace clic en capital inteligente
    Y hace clic en actualidad economica
    Y hago clics en el boton ver mas publicaciones
    Y hace clic en el informe del sector petrolero
    Entonces selecciona la opción descargar debe abrir el PDF del informe del sector petrolero