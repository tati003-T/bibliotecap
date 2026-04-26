package model;

import java.time.LocalDate;

public class Prestamo {
    private Libro libro;
    private Estudiante estudiante;
    private LocalDate fecha=LocalDate.now();

    public Prestamo(Libro l,Estudiante e){libro=l;estudiante=e;}

    public Estudiante getEstudiante(){return estudiante;}

    public int hashCode(){return libro.getIsbn().hashCode();}
    public boolean equals(Object o){
        if(!(o instanceof Prestamo))return false;
        return ((Prestamo)o).libro.getIsbn().equals(libro.getIsbn());
    }
}
