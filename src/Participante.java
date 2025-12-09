public class Participante {
    private String categoria;
    private int matricula;
    private int edad;

    public Participante(String n, int m, int e){
        this.categoria=n;
        this.matricula=m;
        this.edad=e;

    }
    public String getCategoria(){
        return categoria;
    }
    public void setCategoria(String categoria){
        this.categoria = categoria;
    }
    public int getMatricula(){
        return matricula;
    }
    public void setMatricula(int matricula){
        this.matricula = matricula;
    }

    public int getEdad(){
        return edad;
    }
    public void setEdad(int edad){
        this.edad = edad;
    }
}