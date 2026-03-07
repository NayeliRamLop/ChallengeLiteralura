package com.challengeliteralura.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class DatosRespuestaGutendex {

    @JsonAlias("count")
    private Integer total;

    @JsonAlias("next")
    private String siguientePagina;

    @JsonAlias("previous")
    private String paginaAnterior;

    @JsonAlias("results")
    private List<DatosLibro> libros;

    public DatosRespuestaGutendex() {
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public String getSiguientePagina() {
        return siguientePagina;
    }

    public void setSiguientePagina(String siguientePagina) {
        this.siguientePagina = siguientePagina;
    }

    public String getPaginaAnterior() {
        return paginaAnterior;
    }

    public void setPaginaAnterior(String paginaAnterior) {
        this.paginaAnterior = paginaAnterior;
    }

    public List<DatosLibro> getLibros() {
        return libros;
    }

    public void setLibros(List<DatosLibro> libros) {
        this.libros = libros;
    }

    @Override
    public String toString() {
        return "DatosRespuestaGutendex{" +
                "total=" + total +
                ", siguientePagina='" + siguientePagina + '\'' +
                ", paginaAnterior='" + paginaAnterior + '\'' +
                ", libros=" + (libros == null ? 0 : libros.size()) +
                '}';
    }
}
