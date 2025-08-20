package br.com.alura.forumHub.domain.topico;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Table(name = "topicos")
@Entity(name = "Topico")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Topico {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String mensagem;
    private String autor;
    private String curso;
    @CreationTimestamp
    private LocalDateTime data_criacao;

    @Enumerated(EnumType.STRING)
    private Status status;

    public Topico(DadosCadastroTopico dados) {
        this.titulo = dados.titulo();
        this.autor = dados.autor();
        this.mensagem = dados.mensagem();
        this.curso = dados.curso();
        this.status = dados.status();
        this.data_criacao = dados.data_criacao();
    }

    public void atualizarInformacoes(@Valid DadosAtualizacaoTopico dados) {
        if (dados.titulo() != null) {
            this.titulo = dados.titulo();
        }
        if (dados.mensagem() != null) {
            this.mensagem = dados.mensagem();
        }
        if (dados.curso() != null) {
            this.curso = dados.curso();
        }
        if (dados.status() != null) {
            this.status = dados.status();
        }
    }
}
