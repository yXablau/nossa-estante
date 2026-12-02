package br.com.pedro.nossa_estante.exception;

public class RecursoJaExisteException extends RuntimeException{

    public RecursoJaExisteException(String mensagem){
            super(mensagem);
    }

}
