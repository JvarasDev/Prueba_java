/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication2;

import java.util.ArrayList; // Importa la clase ArrayList (lista dinámica)
import java.util.Scanner; // Importa la clase Scanner (leer entrada del usuario)

public class JavaApplication2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Scanner: objeto para leer entrada del teclado
        Scanner scanner = new Scanner(System.in);
        ArrayList<Armas_legendarias> database_armas_legendarias = new ArrayList<>();
        ArrayList<JoyasLegendarias> database_joyas = new ArrayList<>();

        // Variable para almacenar la opción del menú elegida por el usuario
        String option = ""; // Inicializada vacía (no usar null para evitar problemas)

        do {
            System.out.println("         tienda  magica       ");
            System.out.println("1. Crear un arma legedaria");
            System.out.println("2. Crear una joya legendaria");
            System.out.println("3. Bono de joya ");
            System.out.println("4. Aumento de poder por  material");
            
            // Lee la opción del usuario (como String)
            System.out.println("Ingresa   una   opcion \n : ");
            option = scanner.nextLine();

            switch (option) {
                case "1":
                    System.out.println("----- Creando un arma legendaria -----");
                    System.out.println("Ingresa el maretial: ");
                    String material_arma = scanner.nextLine();
                    System.out.println("Ingresa el encantamiento especial: ");
                    String encantamiento_arma = scanner.nextLine();

                    System.out.println("Ingresa el codigo del arma: ");
                    int codigo_arma = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Ingresa el nombre del arma: ");
                    String arma_nombre = scanner.nextLine();
                    System.out.println("Ingresa el poder magico que tiene el arma: ");
                    int valor_magico = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Ingresa el peso del arma: ");
                    int peso_arma = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("que tipo de arma legendaria es ((arma, armadura)");
                    String tipo_arma = scanner.nextLine();

                    Armas_legendarias armamagica = new Armas_legendarias(material_arma, encantamiento_arma, codigo_arma, arma_nombre, valor_magico, peso_arma, tipo_arma);
                    if (tipo_arma.equalsIgnoreCase("arma") || tipo_arma.equalsIgnoreCase("armadura")) {
                        database_armas_legendarias.add(armamagica);
                        System.out.println("Se ha registrado con exito!");

                    }

                    break;
                case "2":
                    System.out.println("----- Creando un joya legendaria -----");
                    System.out.println("Ingresa el tipo de metal precioso (oro, plata, platino) : ");
                    String metal_preciso = scanner.nextLine();

                    System.out.println("Ingresa el codigo del joya: ");
                    int codigo_joya = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Ingresa el nombre del joya: ");
                    String nombre_joya = scanner.nextLine();
                    System.out.println("Ingresa el poder magico que tiene el joya: ");
                    int valor_magico_joya = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Ingresa el peso del joya: ");
                    int peso_joya = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("que tipo de joya legendaria es: ");
                    String tipo_joya = scanner.nextLine();
                    System.out.println("Ingresa el tipo de gema que quieres inscrustar (diamante, rubí, esmeralda): ");
                    String joya_inscrustada = scanner.nextLine();

                    JoyasLegendarias joyamagica = new JoyasLegendarias(codigo_joya, nombre_joya, valor_magico_joya, peso_joya, tipo_joya, metal_preciso, joya_inscrustada);
                    if (metal_preciso.equalsIgnoreCase("oro") || metal_preciso.equalsIgnoreCase("platino") || metal_preciso.equalsIgnoreCase("plata")) {

                        System.out.println("primera verificacion pasada");
                    }
                    if (joya_inscrustada.equalsIgnoreCase("diamante") || joya_inscrustada.equalsIgnoreCase("rubi") || joya_inscrustada.equalsIgnoreCase("esmeralda")) {
                        database_joyas.add(joyamagica);
                        System.out.println("Se ha registrado con exito");
                    }

                    break;
                case "3":
                    ArrayList<JoyasLegendarias> todos = new ArrayList<>();
                    todos.addAll(database_joyas);
                    // Verificar si hay disponibles en el inventario
                    if (database_joyas.isEmpty()) {
                        System.out.println("No hay joyas registrados en el inventario\n");
                        break;
                    }

                    // Mostrar disponibles con su índice
                    System.out.println("joyas disponibles:");
                    for (int i = 0; i < database_joyas.size(); i++) {
                        JoyasLegendarias n = database_joyas.get(i);
                        System.out.println(i + ". " + n.getNombre() +  " tipo:  "    +    n.getTipo() +  "Gema inscrutada:  "  + n.getGema_inscrutada() +   "tipo de metal precioso: "  +     n.getMetal_precioso());
                    }

                    System.out.println("\nIngresa el numero del notebook que quieres comprar: ");

                    // Manejo de excepciones para evitar errores de entrada inválida
                    try {
                        // Leer el índice seleccionado
                        int indice_seleccionado = scanner.nextInt();
                        scanner.nextLine(); // Limpiar buffer

                        // Validar que el índice esté dentro del rango válido
                        if (indice_seleccionado >= 0 && indice_seleccionado < database_joyas.size()) {
                            // Obtener seleccionado
                            JoyasLegendarias joyaaumentada = database_joyas.get(indice_seleccionado);
                            joyaaumentada.aplicar_vendicion();
                            
                        }
                    } catch (Exception e) {
                        // Capturar cualquier error de entrada (ej: ingresar texto en lugar de número)
                        System.out.println("Error: debes ingresar un número válido!\n");
                        scanner.nextLine(); // Limpiar buffer en caso de error
                    }

                case "4":
                     ArrayList<Armas_legendarias > todos_arma  = new ArrayList<>();
                    todos_arma.addAll(database_armas_legendarias);
                    // Verificar si hay notebooks disponibles en el inventario
                    if (database_armas_legendarias.isEmpty()) {
                        System.out.println("No hay Armas  registrados en el inventario\n");
                        break;
                    }

                    // Mostrar todos los notebooks disponibles con su índice
                    System.out.println("armas   disponibles:");
                    for (int i = 0; i < database_armas_legendarias.size(); i++) {
                      Armas_legendarias   n = database_armas_legendarias.get(i);
                        System.out.println(i + ". " + n.getNombre()  +   " tipo :   "  +   n.getTipo() + "Material: "  +  n.getMaterial() + "Encantamiento: " + n.getEncantamiento_esp() + "valor   poder magico     "    +  n.getValor_poder_magico()                             );
                    }

                    System.out.println("\nIngresa el numero del arma que quieres    abonar  : ");

                    // Manejo de excepciones para evitar errores de entrada inválida
                    try {
                        // Leer el índice del notebook seleccionado
                        int indice_seleccionado = scanner.nextInt();
                        scanner.nextLine(); // Limpiar buffer

                        // Validar que el índice esté dentro del rango válido
                        if (indice_seleccionado >= 0 && indice_seleccionado < database_armas_legendarias.size()) {
                            // Obtener el notebook seleccionado del inventario
                            Armas_legendarias  armas = database_armas_legendarias.get(indice_seleccionado);
                            armas.aumento_poder_mate();
                            System.out.println(armas.toString() );
                            
                        }
                    } catch (Exception e) {
                        // Capturar cualquier error de entrada (ej: ingresar texto en lugar de número)
                        System.out.println("Error: debes ingresar un número válido!\n");
                        scanner.nextLine(); // Limpiar buffer en caso de error
                    }
                    

                    break;
                case "5":
                    System.out.println("Saliendo.....   ");

                    break;
                case "6":
                    // faltaron funciones 

                    break;
                case "7":
                    // faltaron funciones

                    break;
                case "8":
                    
                    //faltaron funciones

                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }

        } while (!option.equals("5"));
        
        scanner.close();

    }

}
