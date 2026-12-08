package cl.duoc.ms_barriodigital_report.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "evento_solicitud")
@Getter
@Setter
@NoArgsConstructor
public class EventoSolicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Único: el mismo evento no se guarda dos veces (idempotencia)
    @Column(unique = true)
    private String eventId;

    private String correlationId;
    private Long solicitudId;
    private String tipoEvento;
    private String tipoTramite;
    private String estado;
    private LocalDateTime fechaEvento;
}
