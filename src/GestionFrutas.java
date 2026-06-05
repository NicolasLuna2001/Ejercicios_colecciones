import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GestionFrutas {
//agregar
    public static void agregar(List<String> frutas, Scanner entrada) {//void permite no retornan ningún valor
        for (int i = 0; i < 3; i++) {//con las veces que aumenta i controlo el tamaño de list
            System.out.print("Ingrese una fruta: ");
            String fruta = entrada.nextLine();


            frutas.add(fruta);
        }
    }
//mostrar frutas
    public static void mostrar(List<String> frutas){//le paso la lista como parametro
        for(int i=0; i<frutas.size(); i++){
            System.out.println("fruta: " + frutas.get(i));
        }
    }

//mostrar cantidad
    public static void cantidad (List<String> frutas){
        System.out.println("hay " + frutas.size() + " frutas");
    }

//reemplazar
    public static void reemplazar(List<String> frutas, Scanner entrada) {

        System.out.print("¿Qué fruta desea reemplazar?: ");
        String fruta = entrada.nextLine();//capturo la fruta a reemplazar

        int indice = frutas.indexOf(fruta);//capturo índice de la futa a reemplazar

        if (indice != -1) {//si el indice es mayor a -1(que siempre es)
            System.out.print("¿Cuál es la nueva fruta?: ");
            String nuevaFruta = entrada.nextLine();//capturo nueva fruta

            frutas.set(indice, nuevaFruta);//hago el cambio

            System.out.println("Fruta reemplazada correctamente.");
            for(int i=0; i<frutas.size(); i++){
                System.out.println("fruta: " + frutas.get(i));
            }
        } else {
            System.out.println("La fruta no existe.");
        }
    }

//eliminar
    public static void eliminar(List<String> frutas, Scanner entrada){

        System.out.print("¿Qué fruta desea eliminar?: ");
        String fruta = entrada.nextLine();//capturo la fruta a eliminar

        int indice = frutas.indexOf(fruta);//capturo índice de la futa a eliminar

        if (indice != -1) {//si el indice es mayor a -1(que siempre es)
            frutas.remove(indice);//eliminamos

            System.out.println("Fruta eliminada correctamente.");
            for(int i=0; i<frutas.size(); i++){
                System.out.println("fruta: " + frutas.get(i));
            }
        } else {
            System.out.println("La fruta no existe.");
        }
    }







    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        List<String> frutas = new ArrayList<>();

        agregar(frutas, entrada);
        mostrar(frutas);
        cantidad(frutas);
        reemplazar(frutas, entrada);
        eliminar(frutas, entrada);






    }
}
