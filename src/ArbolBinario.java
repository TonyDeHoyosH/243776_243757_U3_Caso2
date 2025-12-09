public class ArbolBinario {
    private Nodo raiz = new Nodo();

    public void setRaiz(Participante valor) {
        if(raiz.getDato() == null)
            raiz.setDato(valor);
        else
            System.out.println("Solo puede existir una raiz");
    }

    public Nodo getRaiz() {
        return raiz;
    }

    public boolean validarRaiz() {
        if(raiz.getDato() != null)
            return true;
        return false;
    }

    // INORDEN (matrículas ascendentemente)
    public void inorden(Nodo raiz) {
        if(raiz != null) {
            inorden(raiz.getIzq());
            System.out.println(raiz.getDato());
            inorden(raiz.getDer());
        }
    }

    // INORDEN (por categoría)
    public void inordenPorCategoria(Nodo raiz, String categoria) {
        if(raiz != null && raiz.getDato() != null) {
            inordenPorCategoria(raiz.getIzq(), categoria);
            if(raiz.getDato().getCategoria().equalsIgnoreCase(categoria)) {
                System.out.println(raiz.getDato());
            }
            inordenPorCategoria(raiz.getDer(), categoria);
        }
    }

    // Insertar participante ordenado por matrícula
    public void insertarNodo(Nodo raiz, Participante objNuevo) {
        if(validarRaiz()) {
            if(objNuevo.getMatricula() < raiz.getDato().getMatricula()) {
                if(raiz.getIzq() == null) {
                    Nodo nodoNuevo = new Nodo(objNuevo);
                    raiz.setIzq(nodoNuevo);
                } else {
                    insertarNodo(raiz.getIzq(), objNuevo);
                }
            } else if(objNuevo.getMatricula() > raiz.getDato().getMatricula()) {
                if(raiz.getDer() == null) {
                    Nodo nodoNuevo = new Nodo(objNuevo);
                    raiz.setDer(nodoNuevo);
                } else {
                    insertarNodo(raiz.getDer(), objNuevo);
                }
            } else {
                System.out.println("Matrícula ya existe");
            }
        } else {
            System.out.println("Falta definir la raiz");
        }
    }

    // Buscar participante por matrícula
    public void busqueda(Nodo raiz, int valorBuscado) {
        if(valorBuscado < raiz.getDato().getMatricula()) {
            if(raiz.getIzq() == null) {
                System.out.println("Participante no encontrado");
            } else {
                busqueda(raiz.getIzq(), valorBuscado);
            }
        } else if(valorBuscado > raiz.getDato().getMatricula()) {
            if(raiz.getDer() == null) {
                System.out.println("Participante no encontrado");
            } else {
                busqueda(raiz.getDer(), valorBuscado);
            }
        } else {
            System.out.println("Participante encontrado: " + raiz.getDato());
        }
    }
}