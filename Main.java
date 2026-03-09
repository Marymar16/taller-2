import java.util.Scanner;
import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;

        do {

            System.out.println("------ MENU ------");
            System.out.println("1. Ordenar productos por precio");
            System.out.println("2. Agregar nuevo cliente");
            System.out.println("3. Calcular total de ventas por producto");
            System.out.println("4. Ver clientes que han hecho compras");
            System.out.println("5. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch(opcion){

                case 1:
                    ordenarProductos();
                    break;

                case 2:
                    agregarCliente();
                    break;

                case 3:
                    totalVentas();
                    break;

                case 4:
                    clientesConCompras();
                    break;

                case 5:
                    System.out.println("Programa finalizado");
                    break;

                default:
                    System.out.println("Opcion invalida");
            }

        }while(opcion != 5);

    }

    public static void ordenarProductos(){

        ArrayList<Productos> lista = new ArrayList<>();

        try{

            BufferedReader br = new BufferedReader(new FileReader("productos.txt"));
            String linea;

            while((linea = br.readLine()) != null){

                String datos[] = linea.split(",");

                int id = Integer.parseInt(datos[0]);
                String nombre = datos[1];
                String categoria = datos[2];
                int precio = Integer.parseInt(datos[3]);
                int stock = Integer.parseInt(datos[4]);

                lista.add(new Productos(id,nombre,categoria,precio,stock));
            }

            br.close();

            Collections.sort(lista, new Comparator<Productos>(){

                public int compare(Productos p1, Productos p2){
                    return p1.getPrecio() - p2.getPrecio();
                }

            });

            System.out.println("PRODUCTOS ORDENADOS:");

            for(Productos p : lista){
                System.out.println(p);
            }

        }catch(Exception e){
            System.out.println("Error leyendo productos");
        }

    }

    // 2️⃣ AGREGAR CLIENTE
    public static void agregarCliente(){

        try{

            System.out.println("ID cliente:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Nombre:");
            String nombre = sc.nextLine();

            System.out.println("Email:");
            String email = sc.nextLine();

            Clientes c = new Clientes(id,nombre,email);

            FileWriter fw = new FileWriter("clientes.txt", true);
            fw.write(c.toString() + "\n");
            fw.close();

            System.out.println("Cliente agregado");

        }catch(Exception e){
            System.out.println("Error agregando cliente");
        }

    }

    // 3️⃣ TOTAL DE VENTAS POR PRODUCTO
    public static void totalVentas(){

        try{

            BufferedReader brPedidos = new BufferedReader(new FileReader("pedidos.txt"));
            BufferedReader brProductos = new BufferedReader(new FileReader("productos.txt"));

            ArrayList<Productos> productos = new ArrayList<>();
            ArrayList<Pedidos> pedidos = new ArrayList<>();

            String linea;

            while((linea = brProductos.readLine()) != null){

                String d[] = linea.split(",");

                productos.add(new Productos(
                        Integer.parseInt(d[0]),
                        d[1],
                        d[2],
                        Integer.parseInt(d[3]),
                        Integer.parseInt(d[4])
                ));
            }

            while((linea = brPedidos.readLine()) != null){

                String d[] = linea.split(",");

                pedidos.add(new Pedidos(
                        Integer.parseInt(d[2]),
                        Integer.parseInt(d[1]),
                        Integer.parseInt(d[0]),
                        Integer.parseInt(d[3]),
                        d[4]
                ));
            }

            for(Productos p : productos){

                int total = 0;

                for(Pedidos ped : pedidos){

                    if(p.getIdpro() == ped.getIdpro()){

                        total += ped.getcant();
                    }

                }

                Total_ventas tv = new Total_ventas(
                        p.getIdpro(),
                        p.getNombreproducto(),
                        total
                );

                System.out.println(tv);

            }

        }catch(Exception e){
            System.out.println("Error calculando ventas");
        }

    }

    // 4️⃣ CLIENTES QUE HAN COMPRADO
    public static void clientesConCompras(){

        try{

            BufferedReader brClientes = new BufferedReader(new FileReader("clientes.txt"));
            BufferedReader brPedidos = new BufferedReader(new FileReader("pedidos.txt"));

            ArrayList<Clientes> clientes = new ArrayList<>();
            ArrayList<Pedidos> pedidos = new ArrayList<>();

            String linea;

            while((linea = brClientes.readLine()) != null){

                String d[] = linea.split(",");

                clientes.add(new Clientes(
                        Integer.parseInt(d[0]),
                        d[1],
                        d[2]
                ));
            }

            while((linea = brPedidos.readLine()) != null){

                String d[] = linea.split(",");

                pedidos.add(new Pedidos(
                        Integer.parseInt(d[2]),
                        Integer.parseInt(d[1]),
                        Integer.parseInt(d[0]),
                        Integer.parseInt(d[3]),
                        d[4]
                ));
            }

            System.out.println("CLIENTES QUE HAN COMPRADO:");

            for(Clientes c : clientes){

                for(Pedidos p : pedidos){

                    if(c.getId() == p.getIdclte()){

                        System.out.println(c.getNombre());
                        break;

                    }

                }

            }

        }catch(Exception e){
            System.out.println("Error leyendo clientes");
        }

    }

}