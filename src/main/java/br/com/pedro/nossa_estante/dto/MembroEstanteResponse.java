package br.com.pedro.nossa_estante.dto;

import br.com.pedro.nossa_estante.model.MembroEstante;

public class MembroEstanteResponse {
    private String usuario;
    private String estante;
    public MembroEstanteResponse(String usuario, String estante){
        this.usuario = usuario;
        this.estante = estante;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getEstante() {
        return estante;
    }
}
