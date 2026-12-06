package mx.ipn.escom.correo.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/** Esquema OpenAPI del formulario multipart; el controlador enlaza sus partes individualmente. */
@Schema(name = "EmailSendForm", description = "Campos del formulario para enviar un correo con adjunto")
public class EmailSendForm {
    @Schema(description = "Dirección de correo destino", format = "email", example = "destino@ejemplo.com", requiredMode = Schema.RequiredMode.REQUIRED)
    public String destinatario;

    @Schema(description = "Asunto del correo", example = "Documento solicitado", requiredMode = Schema.RequiredMode.REQUIRED)
    public String asunto;

    @Schema(description = "Cuerpo en texto plano o HTML", example = "Hola, se adjunta el documento.", requiredMode = Schema.RequiredMode.REQUIRED)
    public String cuerpo;

    @Schema(description = "Indica si el cuerpo debe interpretarse como HTML", example = "false", defaultValue = "false")
    public Boolean html;

    @Schema(description = "Archivo adjunto (máximo 10 MB)", type = "string", format = "binary", requiredMode = Schema.RequiredMode.REQUIRED)
    public String archivo;
}
