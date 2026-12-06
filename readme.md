# API de envío de correos con archivos adjuntos

API REST desarrollada con Java 21, Spring Boot 4 y Maven. Envía mensajes por Gmail SMTP con un archivo adjunto mediante `multipart/form-data`.

## Requisitos

- JDK 21 o superior.
- Maven 3.9 o superior.
- Cuenta Gmail con verificación en dos pasos y una Contraseña de Aplicación disponible.
- Acceso a Internet para conectarse a `smtp.gmail.com`.

Comprueba las herramientas instaladas:

```powershell
java -version
mvn -version 
```

## Configuración de Gmail

1. Inicia sesión en la cuenta Gmail que será el remitente.
2. Activa la verificación en dos pasos en la configuración de seguridad de Google.
3. Entra a Contraseñas de aplicaciones, crea una para este proyecto y copia la contraseña que Google muestra.
4. No uses la contraseña normal de Gmail. No guardes la contraseña de aplicación en el repositorio, en application.yml ni en capturas de pantalla.

Google puede no ofrecer Contraseñas de aplicaciones en algunas cuentas, como cuentas administradas por una organización o cuentas con Protección Avanzada. Consulta la ayuda oficial de Google si no aparece la opción.

### Windows PowerShell

Define las variables en la misma ventana donde iniciarás Maven. Sustituye los valores de ejemplo:

```
$env:GMAIL_USERNAME="tu-cuenta@gmail.com"
$env:GMAIL_APP_PASSWORD="contraseña-de-aplicación"
```

Para comprobar que ambas están definidas sin imprimir la contraseña:

```
$env:GMAIL_USERNAME
if ($env:GMAIL_APP_PASSWORD) { "Contraseña de aplicación configurada" } else { "Falta la contraseña de aplicación" }
```

Estas variables duran mientras esa ventana de PowerShell siga abierta. Si abres otra, debes definirlas de nuevo.

### Linux o macOS

```
export GMAIL_USERNAME="tu-cuenta@gmail.com"
export GMAIL_APP_PASSWORD="contraseña-de-aplicación"
```

## Ejecutar la aplicación

Desde la raíz del repositorio, con las variables de entorno configuradas:

mvn spring-boot:run

Espera el mensaje de Spring que indica que Tomcat inició en el puerto 8080. Mantén esta terminal abierta mientras uses la API.

- Swagger UI: http://localhost:8080/swagger-ui.html
- Especificación OpenAPI JSON: http://localhost:8080/v3/api-docs

La configuración SMTP utiliza smtp.gmail.com:587, autenticación y STARTTLS requerido. Los adjuntos vacíos se rechazan; el límite es 10 MB por archivo y 11 MB por solicitud completa.

## Probar desde Swagger UI

1. Abre http://localhost:8080/swagger-ui.html.
2. Despliega Correo electrónico y la operación POST /api/email/send.
3. Pulsa Try it out.
4. Escribe el destinatario, asunto y cuerpo; elige si el cuerpo es HTML.
5. En archivo, pulsa Choose File y selecciona un archivo de hasta 10 MB.
6. Pulsa Execute.

Una respuesta 200 indica que Gmail aceptó el mensaje para procesarlo. Revisa el buzón destino y, si no aparece, su carpeta de spam. La respuesta no garantiza la entrega final en la bandeja de entrada.

## Probar con cURL

Ejemplo desde PowerShell, Linux o macOS:

```
curl -X POST "http://localhost:8080/api/email/send" \
  -F "destinatario=destino@ejemplo.com" \
  -F "asunto=Prueba de API" \
  -F "cuerpo=<h1>Hola</h1><p>Mensaje con archivo adjunto</p>" \
  -F "html=true" \
  -F "archivo=@./documento.pdf;type=application/pdf"
```

Campos obligatorios: destinatario (correo válido), asunto, cuerpo y archivo. El campo html es opcional y, si se omite, vale false. La respuesta satisfactoria es HTTP 200 con un JSON que confirma el envío.

## Solución de problemas

### Error HTTP 400

Revisa que todos los campos obligatorios estén presentes, que el correo destino tenga formato válido y que el archivo no esté vacío ni supere 10 MB.

### Error HTTP 500 o fallo SMTP

Revisa la terminal donde ejecutaste Maven. Confirma que GMAIL_USERNAME y GMAIL_APP_PASSWORD estén definidas en esa misma sesión, que el usuario corresponda a la cuenta de la contraseña de aplicación y que haya conectividad con Gmail. No compartas la contraseña al solicitar ayuda.

## Estructura del código

- controller: endpoint REST y anotaciones OpenAPI.
- service: creación y envío del mensaje MIME con JavaMailSender.
- dto: esquemas y respuestas JSON.
- exception: manejo global de errores.
- config: metadatos de OpenAPI.