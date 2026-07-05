import java.util.Iterator;
import java.util.NoSuchElementException;

public class ArrayList<E> implements Lista<E> {

    private static final int MAX = 5;
    private int indice = 0;
    private Object[] datos = null;

    public ArrayList() {
        this(MAX);
    }

    public ArrayList(int tam) {
        if (tam < 0) throw new IllegalArgumentException("El tamaño no puede ser negativo");
        datos = new Object[tam];
    }

    private void asegurarGC() {
        for (int i = 0; i < datos.length; i++) {
            datos[i] = null;
        }
    }

    @Override
    public void agregarElemento(E e) {
        agregarFinal(e);
    }

    @Override
    public void agregarFinal(E e) {
        if (indice >= datos.length) {
            Object[] aux = new Object[datos.length + (datos.length / 2) + 1];
            System.arraycopy(datos, 0, aux, 0, datos.length);
            asegurarGC();
            datos = aux;
        }
        datos[indice] = e;
        indice++;
    }

    @Override
    public void agregarInicio(E e) {
        if (indice >= datos.length) {
            Object[] aux = new Object[datos.length + (datos.length / 2) + 1];
            System.arraycopy(datos, 0, aux, 1, indice);
            asegurarGC();
            datos = aux;
        } else {
            // Desplazamiento seguro a la derecha
            System.arraycopy(datos, 0, datos, 1, indice);
        }
        datos[0] = e;
        indice++;
    }

    @Override
    public void agregarPosicion(E e, int pos) {
        if (pos < 0 || pos > indice) throw new IndexOutOfBoundsException("Posición: " + pos);
        
        if (indice >= datos.length) {
            Object[] aux = new Object[datos.length + (datos.length / 2) + 1];
            System.arraycopy(datos, 0, aux, 0, pos);
            System.arraycopy(datos, pos, aux, pos + 1, indice - pos);
            asegurarGC();
            datos = aux;
        } else {
            System.arraycopy(datos, pos, datos, pos + 1, indice - pos);
        }
        datos[pos] = e;
        indice++;
    }

    @Override
    public E eliminarElemento() {
        return eliminarElementoFinal();
    }

@Override
    public E eliminarElementoInicio() {
        if (esVacia()) return null;
        @SuppressWarnings("unchecked")
        E eliminado = (E) datos[0];
        System.arraycopy(datos, 1, datos, 0, indice - 1);
        indice--;
        datos[indice] = null;
        return eliminado;
    }

    @Override
    public E eliminarElementoFinal() {
        if (esVacia()) return null;
        indice--;
        @SuppressWarnings("unchecked")
        E eliminado = (E) datos[indice];
        datos[indice] = null;
        return eliminado;
    }

    @Override
    public E eliminarElementoPosicion(int pos) {
        if (pos < 0 || pos >= indice) throw new IndexOutOfBoundsException();
        @SuppressWarnings("unchecked")
        E eliminado = (E) datos[pos];
        System.arraycopy(datos, pos + 1, datos, pos, indice - pos - 1);
        indice--;
        datos[indice] = null;
        return eliminado;
    }

    @Override
    public boolean esVacia() { return indice == 0; }

    @Override
    public int numElementos() { return indice; }

    @Override
    public void limpiarLista() {
        asegurarGC();
        indice = 0;
    }

    @Override
    @SuppressWarnings("unchecked")
    public E consultar(int pos) {
        if (pos < 0 || pos >= indice) throw new IndexOutOfBoundsException();
        
        return (E) datos[pos];
    }

    @Override
    
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            int i = 0;
            @Override
            public boolean hasNext() { return i < indice; }
            @Override
            @SuppressWarnings("unchecked")
            public E next() {
                if (!hasNext()) throw new NoSuchElementException();
                
                return (E) datos[i++];
            }
        };
    }
}
