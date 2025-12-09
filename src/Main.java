import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArbolBinario arbol = new ArbolBinario();
        Scanner entrada = new Scanner(System.in);

        int opc, matricula, edad, numCategoria;
        String categoria;

        do {
            System.out.println("\n=== SISTEMA DE CONCURSO DE PROGRAMACION ===");
            System.out.println("1. Agregar participante (raiz)");
            System.out.println("2. Agregar mas participantes");
            System.out.println("3. Visualizar participantes por categoria");
            System.out.println("4. Buscar participante por matricula");
            System.out.println("5. Visualizar todos los participantes");
            System.out.println("6. Salir");
            System.out.print("Opcion: ");
            opc = entrada.nextInt();

            switch(opc) {
                case 1:
                    System.out.println("\n--- CREAR RAIZ (Primer participante) ---");
                    System.out.print("Matricula: ");
                    matricula = entrada.nextInt();
                    System.out.println("Categoria:");
                    System.out.println("1. Principiante");
                    System.out.println("2. Intermedio");
                    System.out.println("3. Avanzado");
                    System.out.print("Seleccione (1-3): ");
                    numCategoria = entrada.nextInt();
                    categoria = Participante.convertirCategoria(numCategoria);
                    System.out.print("Edad: ");
                    edad = entrada.nextInt();
                    arbol.setRaiz(new Participante(matricula, categoria, edad));
                    System.out.println("Raiz creada exitosamente");
                    break;

                case 2:
                    if(!arbol.validarRaiz()) {
                        System.out.println("Primero debes crear la raiz (Opcion 1)");
                        break;
                    }
                    System.out.println("\n--- AGREGAR PARTICIPANTES ---");
                    char continuar;
                    do {
                        System.out.print("Matricula: ");
                        matricula = entrada.nextInt();
                        System.out.println("Categoria:");
                        System.out.println("1. Principiante");
                        System.out.println("2. Intermedio");
                        System.out.println("3. Avanzado");
                        System.out.print("Seleccione (1-3): ");
                        numCategoria = entrada.nextInt();
                        categoria = Participante.convertirCategoria(numCategoria);
                        System.out.print("Edad: ");
                        edad = entrada.nextInt();

                        arbol.insertarNodo(arbol.getRaiz(),
                                new Participante(matricula, categoria, edad));
                        System.out.println("Participante agregado");

                        System.out.print("Agregar otro? (s/n): ");
                        continuar = entrada.next().charAt(0);
                    } while(continuar == 's' || continuar == 'S');
                    break;

                case 3:
                    if(!arbol.validarRaiz()) {
                        System.out.println("No hay participantes registrados");
                        break;
                    }
                    System.out.println("\n--- VISUALIZAR POR CATEGORIA ---");
                    System.out.println("Categoria:");
                    System.out.println("1. Principiante");
                    System.out.println("2. Intermedio");
                    System.out.println("3. Avanzado");
                    System.out.print("Seleccione (1-3): ");
                    numCategoria = entrada.nextInt();
                    categoria = Participante.convertirCategoria(numCategoria);
                    System.out.println("\nParticipantes en categoria '" + categoria + "':");
                    arbol.inordenPorCategoria(arbol.getRaiz(), categoria);
                    break;

                case 4:
                    if(!arbol.validarRaiz()) {
                        System.out.println("No hay participantes registrados");
                        break;
                    }
                    System.out.println("\n--- BUSCAR PARTICIPANTE ---");
                    System.out.print("Matricula a buscar: ");
                    matricula = entrada.nextInt();
                    arbol.busqueda(arbol.getRaiz(), matricula);
                    break;

                case 5:
                    if(!arbol.validarRaiz()) {
                        System.out.println("No hay participantes registrados");
                        break;
                    }
                    System.out.println("\n--- TODOS LOS PARTICIPANTES (ordenados por matricula) ---");
                    arbol.inorden(arbol.getRaiz());
                    break;

                case 6:
                    System.out.println("Hasta pronto!");
                    break;

                default:
                    System.out.println("Opcion invalida");
            }
        } while(opc != 6);

        entrada.close();
    }
}