package EjerciciosHechizoWhile;

public class WhileHechizo {

    int inicio;
    int fin;
    int paso;

    public WhileHechizo(int ini, int fi, int pa){
        inicio = ini;
        fin = fi;
        paso = pa;
    }

    public void WhileHechizo(){

        if(fin <= inicio){
            System.out.println("Ciclo Finalizado");
            return;
        }

        System.out.println(inicio);

        inicio = inicio + paso;

        WhileHechizo();
    }
}
