public class App {

	private ArrayList<String> listaArray;

	public App(){
		this.listaArray = new ArrayList<>();
	}

	public void Pruebas(){
		System.out.println("---Pruebas paso a paso---\n");

		System.out.println("---Creando lista---");
		System.out.println("La lista esta vacia? " + this.listaArray.esVacia());
		imprimirLista();

		System.out.println("\n ---agregarInicio(Inicio)---");
		this.listaArray.agregarInicio("Inicio");
		imprimirLista();

		System.out.println("\n ---agregarFinal(Final)---");
		this.listaArray.agregarFinal("Final");
		imprimirLista();

		System.out.println("\n ---agregarElemento(Elemento)---");
		this.listaArray.agregarElemento("Eelemento");
		imprimirLista();

		System.out.println("\n ---agregarPosicion(Posicion)---");
		this.listaArray.agregarPosicion("Posicion", 2);
		imprimirLista();

		System.out.println("\n ---consultar(1)---");
		String consultado = this.listaArray.consultar(1);
		System.out.println("El elemento obtenido del indice 1 es: " + consultado);

		System.out.println("\n ---eliminarElementoInicio()---");
		String eliminadoInicio = this.listaArray.eliminarElementoInicio();
		System.out.println("Se elimino: " + eliminadoInicio);
		imprimirLista();

		System.out.println("\n ---listaArray.EliminarElementoFinal()---");
		String eliminadoFinal = this.listaArray.eliminarElementoFinal();
		System.out.println("Se elimino: " + eliminadoFinal);
		imprimirLista();

		System.out.println("\n ---eliminarElementoPosicion(1)---");
		String eliminadoPosicion = this.listaArray.eliminarElementoPosicion(1);
		System.out.println("Se elimino el indice 1 que era" + eliminadoPosicion);
		imprimirLista();

		System.out.println("\n---limpiarLista() ---");
		this.listaArray.limpiarLista();
		System.out.println("La lista esta vacia ahora?" + this.listaArray.esVacia());
		System.out.println("Numero de elementos: " + this.listaArray.numElementos());
		imprimirLista();
	}

	private void imprimirLista(){
		System.out.print("Estado de la lista: [ ");
		for (int i = 0; i < this.listaArray.numElementos(); i++){
			System.out.print(this.listaArray.consultar(i));
			if (i < this.listaArray.numElementos() - 1){
				System.out.print(" | ");
			}
		}
		System.out.println(" ]");
	}

	public static void main(String[] args) throws Exception {
		App aplicacion=new App();
		aplicacion.Pruebas();
	}
}
