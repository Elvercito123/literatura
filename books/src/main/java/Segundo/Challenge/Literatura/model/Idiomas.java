package Segundo.Challenge.Literatura.model;



public enum Idiomas {

    ESPAÑOL("es"),
    INGLES("en"),
    PORTUGUES("pt"),
    FRANCES("fr"),
    ITALIANO("it");



    private String idiomasLibros;

    Idiomas(String idiomasLibros) {
        this.idiomasLibros = idiomasLibros;
    }
}
