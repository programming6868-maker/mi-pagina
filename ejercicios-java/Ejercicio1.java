import java.util.Scanner;
public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        //TITULO DEL PROGRAMA
        System.out.println("==============================");
        System.out.println("BOLETA SIMPLE - BIBLIOTECA USIL");
        System.out.println("==============================");
        //VARIABLES
        int unidad;
        double precio;
        double sub_total;
        double igv;
        double total;
        double dsc;
        double total_dsc;
        //ENTRADA
            //PIDE EL PRECIO C/LIBRO
        System.out.println("Ingresa el precio c/ libro: ");
        precio = entrada.nextDouble();
            //PIDE LA CANTIDAD DE LIBROS QUE SE COMPRÓ
        System.out.println("Ingresa la cantidad (unidades) de libros: ");
        unidad = entrada.nextInt();
        //PROCESO
        sub_total = precio * unidad;
        igv = sub_total * 0.18;
        total = sub_total + igv;
        //SALIDA
        System.out.println("======================BOLETA SIMPLE =============================");
        System.out.println("SUBTOTAL: " + sub_total);
        System.out.println("IGV: " + igv);
        System.out.println("TOTAL: " + total);
        
        if (total > 200){
            dsc = total * 0.05;
            total_dsc = total - dsc;
            System.out.println("Felicidades! Tu descuento es de: " + dsc);
            System.out.println("TOTAL CON DESCUENTO: " + total_dsc);
        }
    }
}
