# language: es
# author: Edwin Quenguan

@Autenticacion
Característica: Autenticación de Usuarios en el Club Premium
  Como un socio del club de billar
  Quiero ingresar mis credenciales en la plataforma web
  Para poder gestionar mis reservas de mesas y revisar mi monedero virtual

  @LoginExitoso
  Escenario: Inicio de sesión exitoso con credenciales válidas
    Dado que el usuario se encuentra en la plataforma web de Billares Colpatria
    Cuando el usuario intenta iniciar sesión con sus credenciales
      | usuario               | clave       |
      | edwin.dev@example.com | Clave123.*  |
    Entonces el usuario debería ver su panel de cuenta con el saldo disponible
