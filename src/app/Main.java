package app;
import model.Direccion;
import model.Cliente;

public class Main {
    public static void main(String[] args) {
        //Se instancia la dirección
        Direccion direccion = new Direccion("Av. Siempre Viva","742","Springfield","Valparaíso");
        //Se instancia un cliente con la dirección anterior
        Cliente cliente = new Cliente("Homero Simpson", "hs742@hotmail.com","81234567", direccion);

        //Se imprime la dirección para verificar.
        System.out.println(direccion);

        //Se imprime al cliente para verificar que se agrega correctamente la dirección.
        System.out.println(cliente);
        }
}