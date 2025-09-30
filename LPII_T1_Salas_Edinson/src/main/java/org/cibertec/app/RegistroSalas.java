package org.cibertec.app;

import java.util.Date;
import java.util.List;
import java.util.Scanner;

import org.cibertec.model.Inventario;
import org.cibertec.controlador.InventarioJpaController;

public class RegistroSalas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        InventarioJpaController inventarioDAO = new InventarioJpaController();
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n SISTEMA DE INVENTARIO - DISTRIBUIDORA SALAS ===");
            System.out.println("1. Registrar Inventario");
            System.out.println("2. Mostrar Inventarios");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            if (!sc.hasNextInt()) {
                System.out.println("Ingrese un número válido.");
                sc.nextLine();
                continue;
            }

            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    registrarInventario(sc, inventarioDAO);
                    break;

                case 2:
                    listarInventarios(inventarioDAO);
                    break;

                case 3:
                    continuar = false;
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }

        sc.close();
    }

    private static void registrarInventario(Scanner sc, InventarioJpaController dao) {
        try {
            System.out.println("\n--- REGISTRO DE INVENTARIO ---");

            System.out.print("Ingrese ID del producto: ");
            int idProd = sc.nextInt();
            sc.nextLine();

            System.out.print("Ingrese costo de ingreso: ");
            double costo = sc.nextDouble();
            sc.nextLine();

            System.out.print("Ingrese motivo del ingreso: ");
            String motivo = sc.nextLine();

            Inventario inv = new Inventario();
            inv.setIdProd(idProd);
            inv.setCostoIngreso(costo);
            inv.setMotivoIngreso(motivo);
            inv.setFecha(new Date());
            inv.setEstado(1);

            dao.registrarInventario(inv);

        } catch (Exception e) {
            System.out.println("Error al registrar inventario:");
            e.printStackTrace();
        }
    }

    private static void listarInventarios(InventarioJpaController dao) {
        System.out.println("\n--- LISTA DE INVENTARIOS ---");

        List<Inventario> lista = dao.findAllInventario();

        if (lista == null || lista.isEmpty()) {
            System.out.println("No hay inventarios registrados.");
        } else {
            for (Inventario i : lista) {
                System.out.println("--------------------------------------------");
                System.out.println("N° Inventario : " + i.getNroInventario());
                System.out.println("Producto ID   : " + i.getIdProd());
                System.out.println("Costo Ingreso : " + i.getCostoIngreso());
                System.out.println("Motivo        : " + i.getMotivoIngreso());
                System.out.println("Fecha         : " + i.getFecha());
            }
            System.out.println("--------------------------------------------");
        }
    }
}
