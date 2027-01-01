package com.sys.lps.entity;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.List;

@Entity
public class Prodotto implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String nome;
    private Double prezzo;
    private Integer quantiDisponibile;

    @ManyToMany(mappedBy = "prodotti")
    private List<Ordine> ordini;

    protected Prodotto() {
    }

    public Prodotto(String nome, Double prezzo, Integer quantiDisponibile) {
        this.nome = nome;
        this.prezzo = prezzo;
        this.quantiDisponibile = quantiDisponibile;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(Double prezzo) {
        this.prezzo = prezzo;
    }

    public Integer getQuantiDisponibile() {
        return quantiDisponibile;
    }

    public void setQuantiDisponibile(Integer quantiDisponibile) {
        this.quantiDisponibile = quantiDisponibile;
    }

    public List<Ordine> getOrdini() {
        return ordini;
    }

    public void setOrdini(List<Ordine> ordini) {
        this.ordini = ordini;
    }

    @Override
    public String toString() {
        return "Prodotto{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", prezzo=" + prezzo +
                ", quantiDisponibile=" + quantiDisponibile +
                '}';
    }
}
