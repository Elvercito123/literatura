package Segundo.Challenge.Literatura.principal;


import Segundo.Challenge.Literatura.model.*;
import Segundo.Challenge.Literatura.repository.UserLibroRepository;
import Segundo.Challenge.Literatura.service.ConsumoAPI;
import Segundo.Challenge.Literatura.service.ConvierteDatos;


import java.util.*;


public class Principal {

    private Scanner teclado = new Scanner(System.in);
    private Scanner teclado2 = new Scanner(System.in);

    private final String URL_BASE = "https://gutendex.com/books/";
    private ConsumoAPI consumoAPI = new ConsumoAPI();
    private ConvierteDatos conversor = new ConvierteDatos();
    //=============Dtos del APi=======================


    private UserLibroRepository repository;
    List<UserLibro> userLibros;

    List<UserLibro> userAutors;
    UserLibro userLibro;
    private String tituloLibro;



    // prueba

    private  List<DatosLibros> filtroLibro;
    List<UserLibro> listaAMostrar = new ArrayList<>();

    List<DatosLibros> lista1 = new ArrayList<>();
    List<String> lista2 = new ArrayList<>();


    Libros datos;
    DatosLibros obejto1;
    String obejto2;








    // Constructor repository
    public Principal(UserLibroRepository repository) {
        this.repository = repository;
    }




    // Menú Princiál
    public void muestreElMenu(){

        var opcion = -1;

        while(opcion != 0){
            System.out.println("---------------------------------------");
            System.out.println("Elija la opcióon a través de su número:");
            var menu = """
                    1 - Buscar Libro por título.
                    2 - Listar libros registrados.
                    3 - Listar autores registrados.
                    4 - Listar autores vivos en un determinado año.
                    5 - Listar libros por idioma.

   
                    
                    0 - Salir
                    """;
            System.out.println(menu);

            opcion = teclado.nextInt();

            // Método para los requerimientos
            switch (opcion){
                case 1:
                    buscarLibroWeb();
                    break;
                case 2:
                    motrarLibrosBuscadas();
                    break;
                case 3:
                    datosAutor();
                    break;
                case 4:
                    prueba();
                    break;
                case 5:

                    break;
                case 6:

                    break;



                case 0:
                    System.out.println("Cerrando la Aplicación...");
                    break;
                default:
                    System.out.println("Opcion inválida");
            }

        }



    }

    // Traemos la información del servidor (APi)
    private Libros  getAllLibros(){
        System.out.println("Digite  el nombre del libro que desea buscar");
        tituloLibro = teclado2.nextLine();

        var json = consumoAPI.obtenerDatos(URL_BASE + "?search=" + tituloLibro.replace(" ", "+" ));

        Libros datos = conversor.obtenerDatos(json, Libros.class);

        
        return datos;

    }

    // Filtramos Busqueda.
    private Optional<DatosLibros> getLibro(){

        Libros dato2 = getAllLibros();

        Optional<DatosLibros> librosBuscado = dato2.resultados().stream()
                .filter(l -> l.titulo().toUpperCase().contains(tituloLibro.toUpperCase()))
                .findFirst();
        return librosBuscado;

    }

    // Si no encontramos el libro buscado imprime mensaje y retorna null
    public Optional <DatosLibros> getLibrito(){


        Optional<DatosLibros> noloserick = getLibro();  

        if(noloserick.isPresent()){
            System.out.println("Libro encontrado");

            return noloserick;

        }
        else{
            System.out.println("Libro no encontrado");
            return null;
        }


    }

    // Agregamos a la nuestra base de datos la informacion encontrada.
    public void buscarLibroWeb(){


        Optional<DatosLibros> getDatosLibros = getLibrito();

        if(getDatosLibros == null){

            System.out.println("Digite nuevamente su Librito!");
        }

        else{

            DatosLibros dato = getDatosLibros.get();




            //userLibro = new UserLibro(dato);


            //repository.save(userLibro);

            //System.out.println("====================");
            //System.out.println(dato);


            obejto1 = dato;

            lista1.add(obejto1);

            obejto2 = dato.autor().get(0).nombre();
            lista2.add(obejto2);



        }


    }



    public void motrarLibrosBuscadas(){
        // lista
        userLibros = repository.findAll();
        userLibros.forEach(System.out::println);


    }

    public void datosAutor(){

        //userAutors = repository.findAll(). ;
        //userAutors.forEach(System.out::println);
        System.out.println(userLibro.getAutorPk());
    }
    public void prueba(){
        lista2.forEach(System.out::println);
        lista1.forEach(System.out::println);


        for(int i=0;i<1;i++){
            List<String> lista3 = new ArrayList<>();
            int k=0;
            for (int j = 0; j < lista1.size(); j++) {
                if(lista2.get(i) == lista1.get(j).autor().get(0).nombre()){

                    lista3.add(k,lista1.get(j).titulo());
                    k++;
                }
            }
            lista3.forEach(System.out::println);
        }


    }



















    /*
    prueba = new UserLibro(librosBuscado.get());
            System.out.println(prueba);

            listaLibros.add(prueba);
            listaAutor.add(prueba.mostrar());


    */


            /*
        Optional <DatosLibros> librito2 = datos.resultados().stream().findFirst();
        System.out.println(librito2.get());

        System.out.println("=================");
        List<DatosLibros>  librito = datos.resultados();
        DatosLibros libro = librito.get(0);
        System.out.println(libro);


        UserLibro a = new UserLibro(librito2.get());
        System.out.println(a);
        System.out.println(a.mostrar());


        System.out.println("==================");
        List<DatosAutor> autor = librito.get(0).autor();
        DatosAutor autorcito = autor.get(0);
        System.out.println(autorcito);

        String nombreAutor = autor.get(0).nombre();


        UserLibro a = new UserLibro(libro);
        System.out.println(a);
        System.out.println(a.mostrar());

        listaAMostrar = new ArrayList<>();
        listaAMostrar.add(a);

        */
















          /*



        l = listaRegistrados.stream()
                .map( t -> new UserLibroRepository(t))
                .collect(Collectors.toList());

        l.forEach(System.out::println);

        DatosAutor libroParaBuacar = librosBuscado.stream()
                        .filter(l -> l.autor().);


        System.out.println(libroParaBuacar);

         */

      /*
        List<DatosLibros> libros = new ArrayList<>();
        datos.resultados().stream()
                .flatMap(e -> e.autor().stream())
                .map(d -> d.nombre())
                .forEach(System.out::println);

        */





        /*
        System.out.println("TOP 10 libros");
        datos.resultados().stream()
                .sorted(Comparator.comparing(DatosLibros::numeroDeDescargas).reversed())
                .limit(10)
                .map(l -> l.titulo().toUpperCase())
                .forEach(System.out::println);

        */



}
