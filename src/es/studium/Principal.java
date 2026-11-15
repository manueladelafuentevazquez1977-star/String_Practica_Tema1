package es.studium;

import java.io.IOException;
import java.util.List;

public class Principal
{
	public static void main(String[] args)
	{
		try
		{
			ListaDeLaCompra mercadona = new ListaDeLaCompra("Mercadona");
			ListaDeLaCompra carrefour = new ListaDeLaCompra();
			carrefour.setNombreLista("Carrefour");

			mercadona.agregarProductoAComprar(new ArticuloAComprar("Paquete de arroz de 1 Kg", 3, "Kg"));
			mercadona.agregarProductoAComprar(new ArticuloAComprar("Leche entera", 6, "L"));
			mercadona.agregarProductoAComprar(new ArticuloAComprar("Barra de pan", 2, "U"));
			carrefour.agregarProductoAComprar(new ArticuloAComprar("Manzanas", 2, "Kg"));
			carrefour.agregarProductoAComprar(new ArticuloAComprar("Aceite de oliva", 2, "L"));
			carrefour.agregarProductoAComprar(new ArticuloAComprar("Huevos", 12, "U"));

			System.out.println("===== ANTES DE ELIMINAR =====");
			mostrarLista(mercadona);
			mostrarLista(carrefour);

			mercadona.eliminarArticulo("Leche entera");
			carrefour.eliminarArticulo("Huevos");
			carrefour.eliminarArticulo("Producto inexistente");

			System.out.println("\n===== DESPUÉS DE ELIMINAR =====");
			mostrarLista(mercadona);
			mostrarLista(carrefour);

			mercadona.guardar();
			carrefour.guardar();
			System.out.println("\n===== LISTAS GUARDADAS EN " + mercadona.getNombreLista() + ".txt Y "
					+ carrefour.getNombreLista() + ".txt =====");

			ListaDeLaCompra recuperada1 = ListaDeLaCompra.cargar("Mercadona");
			ListaDeLaCompra recuperada2 = ListaDeLaCompra.cargar("Carrefour");
			System.out.println("\n===== LISTAS RECUPERADAS DESDE FICHERO =====");
			mostrarLista(recuperada1);
			mostrarLista(recuperada2);
		}
		catch (IOException e)
		{
			System.err.println("Se ha producido un ERROR: " + e.getMessage());
		}
	}

	private static void mostrarLista(ListaDeLaCompra lista)
	{
		System.out.println("Lista de la compra: " + lista.getNombreLista());
		List<ArticuloAComprar> articulos = lista.getArticulos();
		if (articulos.isEmpty())
		{
			System.out.println("  (vacía)");
		}
		for (ArticuloAComprar a : articulos)
		{
			System.out.println("  - " + a);
		}
		System.out.println("  Total de artículos: " + articulos.size());
	}
}