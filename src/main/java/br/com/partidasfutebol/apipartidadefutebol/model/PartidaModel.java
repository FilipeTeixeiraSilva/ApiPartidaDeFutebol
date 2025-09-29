package br.com.partidasfutebol.apipartidadefutebol.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "partida")
@Data
public class PartidaModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_da_partida", nullable = false)
    private LocalDate data_da_partida;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "mandante_id", nullable = false)
    private ClubeModel mandante;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "visitante_id", nullable = false)
    private ClubeModel visitante;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "estadio_id", nullable = false)
    private EstadioModel estadio;

    @Column(name = "placar_mandante")
    private Integer placar_mandante;

    @Column(name = "placar_visitante")
    private Integer placar_visitante;

    @Column(name = "ativo", nullable = false)
    private boolean ativo;
}
