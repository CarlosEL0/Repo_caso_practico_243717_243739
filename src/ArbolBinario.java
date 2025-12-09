
public class ArbolBinario {
    Nodo raiz=new Nodo ();

    public void setRaiz(Participante valor) {
        if(raiz.getDato()== null)
            raiz.setDato(valor);
        else
            System.out.println("Solo puede existir una raiz");
    }
    public Nodo getRaiz(){
        return raiz;
    }
    public boolean validarRaiz(){
        if(raiz.getDato()!=null)
            return true;
        return false;
    }
    public  void preorden (Nodo raiz){
        if(raiz !=null){
            Participante p=(Participante)raiz.getDato();
            System.out.println("matricula:"+p.getMatricula()+" | categoria:"+p.getCategoria()+" | edad:"+p.getEdad());
            preorden(raiz.getIzq());
            preorden(raiz.getDer());
        }
    }
    public void inorden (Nodo raiz){
        if(raiz !=null){
            Participante p=(Participante)raiz.getDato();
            inorden(raiz.getIzq());
            System.out.println("matricula:"+p.getMatricula()+" | categoria:"+p.getCategoria()+" | edad:"+p.getEdad());
            inorden(raiz.getDer());
        }
    }
    public  void postorden (Nodo raiz){
        if(raiz !=null){
            Participante p=(Participante)raiz.getDato();
            postorden(raiz.getIzq());
            postorden(raiz.getDer());
            System.out.println("matricula:"+p.getMatricula()+" | categoria:"+p.getCategoria()+" | edad:"+p.getEdad());
        }
    }
    public void visualizarRecorridos(){
        if(validarRaiz()) {
            System.out.println("Preorden");
            preorden(raiz);
            System.out.println("Inorden");
            inorden(raiz);
            System.out.println("Postorden");
            postorden(raiz);
        }else System.out.println("No hay datos");
    }
    public void insertarNodo(Nodo raiz, Participante objNuevo){
        if(validarRaiz()){
            if (objNuevo.getMatricula() < raiz.getDato().getMatricula()){
                if (raiz.getIzq()==null){
                    Nodo nodoNuevo=new Nodo (objNuevo);
                    raiz.setIzq(nodoNuevo);
                }
                else
                    insertarNodo(raiz.getIzq(), objNuevo);
            }
            else
            if (objNuevo.getMatricula() > raiz.getDato().getMatricula())
                if (raiz.getDer()==null){
                    Nodo nodoNuevo=new Nodo (objNuevo);
                    raiz.setDer(nodoNuevo);
                }
                else
                    insertarNodo(raiz.getDer(), objNuevo);
            else
                System.out.println("Ya existe ");
        }
        else{
            System.out.println("Falta definir la raiz");
        }
    }
    public void busqueda(Nodo raiz, int valorBuscado){
        if (valorBuscado < raiz.getDato().getMatricula()){
            if (raiz.getIzq()==null){
                System.out.println("no encontrado");
            }
            else{
                busqueda(raiz.getIzq(), valorBuscado);
            }
        }
        else
        if (valorBuscado > raiz.getDato().getMatricula()){
            if (raiz.getDer()==null){
                System.out.println("no encontrado");}
            else{
                busqueda(raiz.getDer(), valorBuscado);}
        }else
            System.out.println("Valor encontrado, matricula: "+raiz.getDato().getMatricula()+" | Edad: "+raiz.getDato().getEdad()+" | Categoria: "+raiz.getDato().getCategoria());
    }

    public void visualizarPorCategoria(Nodo raiz, String categoriaBuscada) {
        if (raiz != null) {
            visualizarPorCategoria(raiz.getIzq(), categoriaBuscada);

            if (raiz.getDato().getCategoria().equalsIgnoreCase(categoriaBuscada)) {
                Participante p = raiz.getDato();
                System.out.println("Matricula: " + p.getMatricula() + " | Edad: " + p.getEdad());
            }

            visualizarPorCategoria(raiz.getDer(), categoriaBuscada);
        }
    }
}