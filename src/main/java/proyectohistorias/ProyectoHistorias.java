package proyectohistorias;
 
import java.util.Scanner;
 
public class ProyectoHistorias {
 
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        int opcion;
        
        int maximo = 10;
        
        String[] ids = new String[maximo];
        String[] nombres = new String[maximo];
        String[] roles = new String[maximo];
        String[] deseos = new String[maximo];
        String[] beneficios = new String[maximo];
        
        int contador = 0;
 
        do {
            System.out.println("\n=======================================");
            System.out.println("  GESTOR DE HISTORIAS DE USUARIO (HU)  ");
            System.out.println("=======================================");
            System.out.println("1. Crear y registrar nueva HU");
            System.out.println("2. Ver todas las HU registradas");
            System.out.println("3. Buscar una HU por su ID");
            System.out.println("4. Salir del programa");
            System.out.print("Selecciona una opción: ");
            
            opcion = teclado.nextInt();
            teclado.nextLine(); 
 
            switch (opcion) {
                case 1:
                    System.out.println("\n--- NUEVA HISTORIA DE USUARIO ---");
                    
                    if (contador < maximo) {
                        System.out.print("Ingresa el ID (Ej: HU-01): ");
                        ids[contador] = teclado.nextLine();
                        
                        System.out.print("Ingresa el Nombre de la Historia: ");
                        nombres[contador] = teclado.nextLine();
                        
                        System.out.print("¿Quién es el Rol? (COMO...): ");
                        roles[contador] = teclado.nextLine();
                        
                        System.out.print("¿Qué es lo que quiere? (QUIERO...): ");
                        deseos[contador] = teclado.nextLine();
                        
                        System.out.print("¿Para qué le sirve? (PARA...): ");
                        beneficios[contador] = teclado.nextLine();
                        
                        System.out.println("\n¡Historia de Usuario guardada correctamente!");
                        contador++; 
                    } else {
                        System.out.println("Error: El espacio de almacenamiento está lleno.");
                    }
                    break;
 
                case 2:
                    System.out.println("\n--- LISTA GENERAL DE HISTORIAS DE USUARIO ---");
                    
                    if (contador == 0) {
                        System.out.println("No hay ninguna Historia de Usuario registrada todavía.");
                    } else {
                        for (int i = 0; i < contador; i++) {
                            System.out.println("\n-------------------------------------------");
                            System.out.println("ID: " + ids[i] + " | Título: " + nombres[i]);
                            System.out.println("  COMO: " + roles[i]);
                            System.out.println("  QUIERO: " + deseos[i]);
                            System.out.println("  PARA: " + beneficios[i]);
                        }
                        System.out.println("-------------------------------------------");
                    }
                    break;
 
                case 3:
                    System.out.println("\n--- BUSCAR HISTORIA POR ID ---");
                    
                    if (contador == 0) {
                        System.out.println("No hay datos guardados para realizar la búsqueda.");
                    } else {
                        System.out.print("Escribe el ID exacto que buscas (Ej: HU-01): ");
                        String idBuscar = teclado.nextLine();
                        boolean banderaEncontrado = false;
                        
                        for (int i = 0; i < contador; i++) {
                            if (ids[i].equalsIgnoreCase(idBuscar)) {
                                System.out.println("\n¡Historia Encontrada!");
                                System.out.println("ID: " + ids[i]);
                                System.out.println("Título: " + nombres[i]);
                                System.out.println("Estructura: COMO " + roles[i] + " QUIERO " + deseos[i] + " PARA " + beneficios[i]);
                                banderaEncontrado = true;
                                break; 
                            }
                        }
                        
                        if (banderaEncontrado == false) {
                            System.out.println("No se encontró ninguna historia con el ID especificado.");
                        }
                    }
                    break;
 
                case 4:
                    System.out.println("\nSaliendo del programa... ¡Que tengas un excelente día!");
                    break;
 
                default:
                    System.out.println("\nOpción incorrecta. Por favor, ingresa un número del 1 al 4.");
                    break;
            }
 
        } while (opcion != 4); 
    }
}