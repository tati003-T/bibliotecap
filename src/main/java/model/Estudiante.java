package model;

public class Estudiante {
    private String legajo,nombre,carrera,email;

    public Estudiante(String l,String n,String c,String e){
        legajo=l;nombre=n;carrera=c;email=e;
    }

    public String getLegajo(){return legajo;}
    public String toString(){return nombre;}
}
