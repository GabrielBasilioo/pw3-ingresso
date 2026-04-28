package br.com.etechoracio.ingresso.entity;

import br.com.etechoracio.ingresso.enums.CategoriaFilmeEnum;
import br.com.etechoracio.ingresso.enums.ClassificacaoindicativaEnum;
import br.com.etechoracio.ingresso.enums.SimNaoEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Duration;

@Getter
@Setter
@Entity
@Table(name = "TBL_FILME")

public class Filme {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_FILME")
    private Long id;

    @Column(name="TX_NOME")
    private String nome;

    private Duration duracao;
    private Integer ano;
    private String capa;
    @Enumerated(EnumType.STRING)
    @Column(name = "TP_GENERO")
    private CategoriaFilmeEnum categoria;
    private ClassificacaoindicativaEnum classificacao;
    private SimNaoEnum emCartaz;
    private String diretor;
    private String elenco;
    private String descricao;
    private Double avaliacao;
}
