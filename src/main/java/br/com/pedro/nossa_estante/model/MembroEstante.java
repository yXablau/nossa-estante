
package br.com.pedro.nossa_estante.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "membro_estante",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"usuario_id", "estante_id"}
                )
        }
)
public class MembroEstante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne(optional = false)
    @JoinColumn(name = "estante_id", nullable = false)
    private Estante estante;

    private int xp = 0;

    private int nivel = 1;

    private LocalDateTime dataEntrada = LocalDateTime.now();

    protected MembroEstante() {
    }

    public MembroEstante(Usuario usuario, Estante estante) {
        this.usuario = usuario;
        this.estante = estante;
    }

    public Long getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Estante getEstante() {
        return estante;
    }

    public int getXp() {
        return xp;
    }

    public int getNivel() {
        return nivel;
    }

    public LocalDateTime getDataEntrada() {
        return dataEntrada;
    }
}
