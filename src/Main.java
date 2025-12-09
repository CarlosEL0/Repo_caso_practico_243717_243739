import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArbolBinario arbol=new ArbolBinario();
        Scanner entrada = new Scanner (System.in);

        int opc, matricula,respuesta, edad;
        String categoria;
        do{
            System.out.println("1. Crear raíz\n2. Agregar nodos\n3. Imprimir recorridos\n4. Buscar\n5. Buscar por categoria\n6. Salir");
            opc=entrada.nextInt();
            switch (opc){
                case 1:System.out.println("Ingresa la raiz");
                    System.out.println("Categoria");
                    categoria = validarCategorias();
                    System.out.println("Matricula");
                    matricula=entrada.nextInt();
                    System.out.println("Edad");
                    edad=entrada.nextInt();
                    arbol.setRaiz(new Participante(categoria, matricula, edad));
                    break;
                case 2: do{
                    System.out.println("Ingresa el nuevo nodo");
                    System.out.println("Categoria");
                    categoria = validarCategorias();
                    System.out.println("Matricula");
                    matricula=entrada.nextInt();
                    System.out.println("Edad");
                    edad=entrada.nextInt();
                    arbol.insertarNodo(arbol.getRaiz(), new Participante(categoria, matricula, edad));
                    System.out.println("existe otro registro? presiona 1 si no, presiona otro numero");
                    respuesta=entrada.nextInt();
                }while(respuesta==1);
                    break;
                case 3:arbol.visualizarRecorridos();
                    break;
                case 4:System.out.println("Matricula buscada");
                    matricula=entrada.nextInt();
                    arbol.busqueda(arbol.getRaiz(), matricula);
                    break;
                case 5:System.out.println("Ingresa la categoria a buscar");
                    categoria = validarCategorias();
                    arbol.visualizarPorCategoria(arbol.getRaiz(), categoria);
            }
        }while(opc!=6);
    }

    public static String validarCategorias(){
        Scanner entrada = new Scanner (System.in);
        int opcion;
        String categoria = "";

        System.out.println("1.Principiante\n2.Intermedio\n3.Avanzado");
        do{
            opcion = entrada.nextInt();
            switch (opcion){
                case 1 -> {
                    categoria = "Principiante";
                }
                case 2 -> {
                    categoria = "Intermedio";
                }
                case 3 -> {
                    categoria = "Avanzado";
                }
                default -> System.out.println("Opcion no valida");

            }
        }while(opcion < 1 || opcion >3);
        return categoria;
    }

}