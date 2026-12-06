package mx.ipn.escom.correo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.Instant;
import java.util.Map;

@Schema(description = "Respuesta de error estandarizada")
public record ApiError(Instant timestamp, int status, String error, String mensaje, String path,
                       Map<String, String> detalles) {}

