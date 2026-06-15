package br.edu.infnet.academia.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "instrutores")
public class Instrutor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true)
    private String cref;

    @JsonIgnore
    @OneToMany(mappedBy = "instrutor")
    private List<Treino> treinos = new ArrayList<>();

    public Instrutor() {
    }

    public Instrutor(String nome, String cref) {
        this.nome = nome;
        this.cref = cref;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCref() { return cref; }
    public void setCref(String cref) { this.cref = cref; }
    public List<Treino> getTreinos() { return treinos; }
}
