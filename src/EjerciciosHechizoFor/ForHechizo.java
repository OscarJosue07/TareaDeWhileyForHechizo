package EjerciciosHechizoFor;

public class ForHechizo {

    int inicio;
    int fin;
    int paso;

    public ForHechizo(int ini, int fi, int pa){
        inicio = ini;
        fin = fi;
        paso = pa;
    }

    public void ForHechizo(){

        if(fin <= inicio){
            System.out.println("Ciclo Finalizado");
            return;
        }

        System.out.println(inicio);

        inicio = inicio + paso;

        ForHechizo();
    }
}
