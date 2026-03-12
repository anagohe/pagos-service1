package mx.anapaola.microservices.pagos.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "pagos")
@Data
public class Pago {
    @Id
    private String id;
    private String ordenId;
    private double monto;
    private LocalDateTime fecha = LocalDateTime.now();
    private String estado = "COMPLETADO"; // o "PENDIENTE", "FALLIDO"
}
