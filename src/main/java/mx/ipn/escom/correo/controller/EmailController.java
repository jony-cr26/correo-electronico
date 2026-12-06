package mx.ipn.escom.correo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Encoding;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import mx.ipn.escom.correo.dto.EmailResponse;
import mx.ipn.escom.correo.dto.EmailSendForm;
import mx.ipn.escom.correo.service.EmailService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.Instant;

@RestController
@RequestMapping("/api/email")
@Validated
@Tag(name = "Correo electrónico", description = "Operaciones de envío de correo con adjunto")
public class EmailController {
    private final EmailService emailService;

    public EmailController(EmailService emailService) { this.emailService = emailService; }

    @PostMapping(value = "/send", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "Enviar correo con archivo adjunto", description = "El cuerpo puede ser texto plano o HTML. El archivo es obligatorio y admite hasta 10 MB.",
            requestBody = @RequestBody(required = true, content = @Content(
                    mediaType = MediaType.MULTIPART_FORM_DATA_VALUE,
                    schema = @Schema(implementation = EmailSendForm.class))))
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Correo enviado", content = @Content(schema = @Schema(implementation = EmailResponse.class))),
        @ApiResponse(responseCode = "400", description = "Solicitud inválida, archivo ausente, vacío o demasiado grande",
                content = @Content(schema = @Schema(implementation = mx.ipn.escom.correo.dto.ApiError.class))),
        @ApiResponse(responseCode = "500", description = "Error al contactar el servidor SMTP",
                content = @Content(schema = @Schema(implementation = mx.ipn.escom.correo.dto.ApiError.class)))
    })
    public ResponseEntity<EmailResponse> send(
            @Parameter(hidden = true)
            @RequestParam("destinatario") @NotBlank @Email String destinatario,
            @Parameter(hidden = true)
            @RequestParam("asunto") @NotBlank String asunto,
            @Parameter(hidden = true)
            @RequestParam("cuerpo") @NotBlank String cuerpo,
            @Parameter(hidden = true)
            @RequestParam(value = "html", required = false) Boolean html,
            @Parameter(hidden = true)
            @RequestParam("archivo") MultipartFile archivo) {
        emailService.send(destinatario, asunto, cuerpo, Boolean.TRUE.equals(html), archivo);
        return ResponseEntity.ok(new EmailResponse("Correo enviado correctamente", destinatario, Instant.now().toString()));
    }
}

