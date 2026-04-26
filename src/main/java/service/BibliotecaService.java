package service;

import java.util.*;
import model.*;
import exception.*;

public class BibliotecaService {
 List<Libro> libros=new ArrayList<>();
 Map<String,Estudiante> est=new HashMap<>();
 Set<Prestamo> pres=new HashSet<>();

 public void agregarLibro(Libro l){libros.add(l);}
 public void agregarEstudiante(Estudiante e){est.put(e.getLegajo(),e);}

 public void prestar(String isbn,String legajo)throws Exception{
  Libro l=libros.stream().filter(x->x.getIsbn().equals(isbn)).findFirst().orElse(null);
  if(l==null||!l.isDisponible())throw new LibroNoDisponibleException("No disponible");
  Estudiante e=est.get(legajo);
  if(e==null)throw new EstudianteNoEncontradoException("No existe");
  long c=pres.stream().filter(p->p.getEstudiante().equals(e)).count();
  if(c>=3)throw new LimitePrestamosExcedidoException("Limite excedido");
  pres.add(new Prestamo(l,e)); l.setDisponible(false);
 }

 public double calcularMulta(int d,double v){
  if(d<=0)return 0;
  return v*0.01+calcularMulta(d-1,v);
 }
}
