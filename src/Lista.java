public interface Lista<E> extends Iterable<E> {
    public void agregarElemento(E e);
    public void agregarInicio(E e);
    public void agregarFinal(E e);
    public void agregarPosicion(E e, int posicion);
    public E eliminarElemento();
    public E eliminarElementoInicio();
    public E eliminarElementoFinal();
    public E eliminarElementoPosicion(int posicion);
    public boolean esVacia();
    public int numElementos();
    public void limpiarLista();
    public E consultar(int posicion);
}
