package mx.ipn.escom.correo.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Resultado de la operación de envío")
public record EmailResponse(
        @Schema(example = "Correo enviado correctamente") String mensaje,
        @Schema(example = "destinatario@ejemplo.com") String destinatario,
        @Schema(example = "2026-12-06T12:00:00Z") String fechaHora) {}

