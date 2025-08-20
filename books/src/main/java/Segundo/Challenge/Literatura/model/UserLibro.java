package Segundo.Challenge.Literatura.model;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;



@Entity
@Table(name = "userlibros")
public class UserLibro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;


    private String titulo;
    private Double numeroDeDescargas;


    // llave foranea
    @ManyToOne(cascade = CascadeType.ALL)
    @JsonManagedReference
    private UserAutor autorPk;



    @Transient
    private List<String> idiomas;



    // Constructor vacio.
    public UserLibro() {
    }



    // constructor de clase.
    public UserLibro(DatosLibros datosLibros) {
        this.titulo = datosLibros.titulo();

        this.idiomas = datosLibros.idiomas();
        this.numeroDeDescargas = datosLibros.numeroDeDescargas();

        DatosAutor autorcito = datosLibros.autor().get(0);
        UserAutor autor = new UserAutor(autorcito);
        this.autorPk = autor;


    }


    // getters and setters




    public UserAutor getAutorPk() {
        return autorPk;
    }

    public void setAutorPk(UserAutor autorPk) {
        this.autorPk = autorPk;
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Double getNumeroDeDescargas() {
        return numeroDeDescargas;
    }

    public void setNumeroDeDescargas(Double numeroDeDescargas) {
        this.numeroDeDescargas = numeroDeDescargas;
    }



    // mostrar la informacion.

    @Override
    public String toString() {
        return "----- LIBRO -----" +
                "\nTítulo: " + titulo +
                //"\nAutor: " + null +
                "\nIdioma: " + idiomas +
                "\nNúmero de descarga: " + numeroDeDescargas +
                "\n ----------------" +
                "\n";
    }

}
