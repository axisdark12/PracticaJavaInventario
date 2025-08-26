/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.inventario;


import java.util.ArrayList;
import java.util.Scanner;

public class Inventario {

    public static void main(String[] args) {
        int option = 0;
        ArrayList<Producto> almacen = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        
        while(option != 5){
            System.out.println("\n--- MENÚ DE INVENTARIO ---");
            System.out.println("1. Agregar Producto");
            System.out.println("2. Eliminar Producto");
            System.out.println("3. Buscar Producto");
            System.out.println("4. Actualizar precio o cantidad");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            
            try {
                option = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Error: Debe ingresar un número válido.");
                sc.nextLine(); // Limpiar el buffer
                continue;
            }
            
            switch(option){
                case 1: // Agregar Producto
                    System.out.print("Ingresa el nombre: ");
                    String nombre = sc.next();
                    
                    double precio;
                    while (true) {
                        try {
                            System.out.print("Ingresa el precio: ");
                            precio = sc.nextDouble();
                            if (precio <= 0) {
                                System.out.println("El precio debe ser mayor a 0.");
                                continue;
                            }
                            break;
                        } catch (Exception e) {
                            System.out.println("Error: Debe ingresar un número válido para el precio.");
                            sc.nextLine(); // Limpiar el buffer
                        }
                    }
                    
                    int cantidad;
                    while (true) {
                        try {
                            System.out.print("Ingresa la cantidad: ");
                            cantidad = sc.nextInt();
                            if (cantidad < 0) {
                                System.out.println("La cantidad no puede ser negativa.");
                                continue;
                            }
                            break;
                        } catch (Exception e) {
                            System.out.println("Error: Debe ingresar un número entero válido para la cantidad.");
                            sc.nextLine(); // Limpiar el buffer
                        }
                    }
                    
                    Producto producto = new Producto(nombre, precio, cantidad);
                    almacen.add(producto);
                    System.out.println("Producto agregado exitosamente.");
                    break;
                    
                case 2: // Eliminar Producto
                    if (almacen.isEmpty()) {
                        System.out.println("El inventario está vacío.");
                        break;
                    }
                    
                    System.out.print("Ingresa el nombre del producto a eliminar: ");
                    String nombreEliminar = sc.next();
                    
                    boolean encontradoEliminar = false;
                    for (int i = 0; i < almacen.size(); i++) {
                        if (almacen.get(i).getNombre().equalsIgnoreCase(nombreEliminar)) {
                            almacen.remove(i);
                            System.out.println("Producto eliminado exitosamente.");
                            encontradoEliminar = true;
                            break;
                        }
                    }
                    
                    if (!encontradoEliminar) {
                        System.out.println("Producto no encontrado en el inventario.");
                    }
                    break;
                    
                case 3: // Buscar Producto
                    if (almacen.isEmpty()) {
                        System.out.println("El inventario está vacío.");
                        break;
                    }
                    
                    System.out.print("Ingresa el nombre del producto a buscar: ");
                    String nombreBuscar = sc.next();
                    
                    boolean encontradoBuscar = false;
                    for (Producto p : almacen) {
                        if (p.getNombre().equalsIgnoreCase(nombreBuscar)) {
                            System.out.println("Producto encontrado:");
                            System.out.println("Nombre: " + p.getNombre());
                            System.out.println("Precio: " + p.getPrecio());
                            System.out.println("Cantidad: " + p.getCantidad());
                            encontradoBuscar = true;
                            break;
                        }
                    }
                    
                    if (!encontradoBuscar) {
                        System.out.println("Producto no encontrado en el inventario.");
                    }
                    break;
                    
                case 4: // Actualizar Producto
                    if (almacen.isEmpty()) {
                        System.out.println("El inventario está vacío.");
                        break;
                    }
                    
                    System.out.print("Ingresa el nombre del producto a actualizar: ");
                    String nombreActualizar = sc.next();
                    
                    boolean encontradoActualizar = false;
                    for (Producto p : almacen) {
                        if (p.getNombre().equalsIgnoreCase(nombreActualizar)) {
                            encontradoActualizar = true;
                            
                            System.out.println("¿Qué desea actualizar?");
                            System.out.println("1. Precio");
                            System.out.println("2. Cantidad");
                            System.out.println("3. Ambos");
                            System.out.print("Seleccione una opción: ");
                            
                            int opcionActualizar = sc.nextInt();
                            
                            switch (opcionActualizar) {
                                case 1:
                                    double nuevoPrecio;
                                    while (true) {
                                        try {
                                            System.out.print("Ingrese el nuevo precio: ");
                                            nuevoPrecio = sc.nextDouble();
                                            if (nuevoPrecio <= 0) {
                                                System.out.println("El precio debe ser mayor a 0.");
                                                continue;
                                            }
                                            p.setPrecio(nuevoPrecio);
                                            System.out.println("Precio actualizado exitosamente.");
                                            break;
                                        } catch (Exception e) {
                                            System.out.println("Error: Debe ingresar un número válido para el precio.");
                                            sc.nextLine(); // Limpiar el buffer
                                        }
                                    }
                                    break;
                                    
                                case 2:
                                    int nuevaCantidad;
                                    while (true) {
                                        try {
                                            System.out.print("Ingrese la nueva cantidad: ");
                                            nuevaCantidad = sc.nextInt();
                                            if (nuevaCantidad < 0) {
                                                System.out.println("La cantidad no puede ser negativa.");
                                                continue;
                                            }
                                            p.setCantidad(nuevaCantidad);
                                            System.out.println("Cantidad actualizada exitosamente.");
                                            break;
                                        } catch (Exception e) {
                                            System.out.println("Error: Debe ingresar un número entero válido para la cantidad.");
                                            sc.nextLine(); // Limpiar el buffer
                                        }
                                    }
                                    break;
                                    
                                case 3:
                                    // Actualizar precio
                                    double precioActualizar;
                                    while (true) {
                                        try {
                                            System.out.print("Ingrese el nuevo precio: ");
                                            precioActualizar = sc.nextDouble();
                                            if (precioActualizar <= 0) {
                                                System.out.println("El precio debe ser mayor a 0.");
                                                continue;
                                            }
                                            p.setPrecio(precioActualizar);
                                            break;
                                        } catch (Exception e) {
                                            System.out.println("Error: Debe ingresar un número válido para el precio.");
                                            sc.nextLine(); // Limpiar el buffer
                                        }
                                    }
                                    
                                    // Actualizar cantidad
                                    int cantidadActualizar;
                                    while (true) {
                                        try {
                                            System.out.print("Ingrese la nueva cantidad: ");
                                            cantidadActualizar = sc.nextInt();
                                            if (cantidadActualizar < 0) {
                                                System.out.println("La cantidad no puede ser negativa.");
                                                continue;
                                            }
                                            p.setCantidad(cantidadActualizar);
                                            break;
                                        } catch (Exception e) {
                                            System.out.println("Error: Debe ingresar un número entero válido para la cantidad.");
                                            sc.nextLine(); // Limpiar el buffer
                                        }
                                    }
                                    
                                    System.out.println("Producto actualizado exitosamente.");
                                    break;
                                    
                                default:
                                    System.out.println("Opción no válida.");
                            }
                            
                            break;
                        }
                    }
                    
                    if (!encontradoActualizar) {
                        System.out.println("Producto no encontrado en el inventario.");
                    }
                    break;
                    
                case 5: // Salir
                    System.out.println("Saliendo del sistema...");
                    break;
                    
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        }
        
        sc.close();
    }
}