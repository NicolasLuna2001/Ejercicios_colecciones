import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class EjrciciosColecciones {
    public static void main(String[] args){

        Scanner entrada = new Scanner(System.in);

        //1

       /* List<String> productos = new ArrayList<>();

        while (true) {
            System.out.print("Ingrese un producto (o 'salir' para terminar): ");
            String producto = entrada.nextLine();//captura los productos

            if (producto.equalsIgnoreCase("salir")) {//si ecribe salir acaba while, IgnoreCase lo tma en minusculas y mayusculas
                break;
            }

            productos.add(producto);//añade por cada iteración
        }

        System.out.println("Productos registrados:");

        for (String producto : productos) {//recorre
            System.out.println(producto);
        }

        System.out.println("Cantidad de productos: " + productos.size());*/


        //2
        /*Set<String> usuarios = new HashSet<>();

        System.out.print("¿Cuántos usuarios desea agregar?: ");
        int cantidad = entrada.nextInt();
        entrada.nextLine();//capturo numero de usuarios

        while (usuarios.size() < cantidad) {//el largo del set limita la cantidad de usuarios

            System.out.print("Ingrese usuario: ");
            String usuario = entrada.nextLine();//capturo usuarios

            if (usuarios.contains(usuario)) {//pregunto sii esta repetido
                System.out.println(usuario + " es un usuario repetido");
            } else {
                usuarios.add(usuario);//agrego los usuarios
            }
        }

        System.out.println("Usuarios registrados:");

        for (String usuario : usuarios) {//recorro usuarios
            System.out.println(usuario);
        }*/

        //3
        /*Map<String, Integer> contactos = new HashMap<>();


        while (contactos.size() < 5) {

            System.out.print("Ingrese nombre: ");
            String nombre = entrada.nextLine();

            if (contactos.containsKey(nombre)) {
                System.out.println("Contacto repetido");
                continue;//si el contacto es repetido saltamos una iteration y volvemos a preguntar
            }

            System.out.print("Ingrese teléfono: ");
            int teléfono = entrada.nextInt();
            entrada.nextLine(); // limpiar Enter

            contactos.put(nombre, teléfono);
        }

        for (Map.Entry<String, Integer> contacto : contactos.entrySet()) {
            System.out.println(contacto.getKey() + " : " + contacto.getValue());
        }

        System.out.println("ingrese nombre a buscar");
        String buscar = entrada.nextLine();

        if (contactos.containsKey(buscar)) {
            System.out.println(contactos.get(buscar));
        } else {
            System.out.println("su contacto no existe");
        }*/


        //4
        List<Double> notas = new ArrayList<>();

        while (true) {
            System.out.print("Ingrese un nota (o '0' para terminar): ");
            double nota = entrada.nextDouble();

            if (nota == 0) {
                break;
            }

            notas.add(nota);
        }

        for (Double nota : notas) {//recorre
            System.out.println(nota);
        }

        List<Double> notasAprobadas = notas.stream()//crea otra list para guardar los datos filtrados
                .filter(nota -> nota >= 4.0) //doy la< condición
                .collect(Collectors.toList());
        System.out.println("Notas aprobadas" + notasAprobadas);








    }

}
