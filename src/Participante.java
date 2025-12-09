public class Participante {
    private int matricula;
    private String categoria; // Principiante, Intermedio, Avanzado
    private int edad;

    public Participante(int matricula, String categoria, int edad) {
        this.matricula = matricula;
        this.categoria = categoria;
        this.edad = edad;
    }

    // Método para convertir número a categoría
    public static String convertirCategoria(int numero) {
        switch(numero) {
            case 1: return "Principiante";
            case 2: return "Intermedio";
            case 3: return "Avanzado";
            default: return "Inválida";
        }
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Matrícula: " + matricula +
                " | Categoría: " + categoria +
                " | Edad: " + edad;
    }
}