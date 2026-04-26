package ui;

import service.BibliotecaService;
import model.*;

public class Main{
 public static void main(String[] args){
  BibliotecaService b=new BibliotecaService();

  b.agregarLibro(new Libro("1","Java","A",2020,true));
  b.agregarLibro(new Libro("2","Python","B",2021,true));
  b.agregarLibro(new Libro("3","C++","C",2019,true));
  b.agregarLibro(new Libro("4","SQL","D",2022,true));
  b.agregarLibro(new Libro("5","POO","E",2023,true));

  b.agregarEstudiante(new Estudiante("100","Ana","Sis","a@mail"));
  b.agregarEstudiante(new Estudiante("101","Luis","Inf","l@mail"));
  b.agregarEstudiante(new Estudiante("102","Maria","Soft","m@mail"));

  try{b.prestar("1","100");System.out.println("OK");}catch(Exception e){System.out.println(e.getMessage());}

  try{b.prestar("1","999");}catch(Exception e){System.out.println(e.getMessage());}
  try{b.prestar("99","100");}catch(Exception e){System.out.println(e.getMessage());}

  try{b.prestar("2","100");b.prestar("3","100");b.prestar("4","100");}
  catch(Exception e){System.out.println(e.getMessage());}

  System.out.println("Multa:"+b.calcularMulta(15,1000));
 }
}
