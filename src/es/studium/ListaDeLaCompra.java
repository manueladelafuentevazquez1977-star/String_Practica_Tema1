package es.studium;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListaDeLaCompra
{
	private String nombreLista;
	private List<ArticuloAComprar> articulos;

	public ListaDeLaCompra()
	{
		this.nombreLista = "";
		this.articulos = new ArrayList<ArticuloAComprar>();
	}

	public ListaDeLaCompra(String nombreLista)
	{
		this.nombreLista = nombreLista;
		this.articulos = new ArrayList<ArticuloAComprar>();
	}

	public String getNombreLista()
	{
		return nombreLista;
	}

	public void setNombreLista(String nombreLista)
	{
		this.nombreLista = nombreLista;
	}

	public void agregarProductoAComprar(ArticuloAComprar articulo)
	{
		articulos.add(articulo);
	}

	public void eliminarArticulo(String descripcionArticulo)
	{
		Iterator<ArticuloAComprar> it = articulos.iterator();
		while (it.hasNext())
		{
			if (it.next().getDescripcion().equals(descripcionArticulo))
			{
				it.remove();
				return;
			}
		}
	}

	public List<ArticuloAComprar> getArticulos()
	{
		return articulos;
	}

	public void guardar() throws IOException
	{
		FileWriter fw = new FileWriter(nombreLista + ".txt");
		for (ArticuloAComprar a : articulos)
		{
			fw.write(a.getDescripcion() + ";" + a.getCantidad() + ";" + a.getUnidad() + "\n");
		}
		fw.close();
	}

	public static ListaDeLaCompra cargar(String nombreLista) throws IOException
	{
		ListaDeLaCompra lista = new ListaDeLaCompra(nombreLista);
		File f = new File(nombreLista + ".txt");
		FileReader fr = new FileReader(f);
		BufferedReader br = new BufferedReader(fr);
		String linea;
		while ((linea = br.readLine()) != null)
		{
			String[] campos = linea.split(";");
			lista.agregarProductoAComprar(new ArticuloAComprar(campos[0], Integer.parseInt(campos[1]), campos[2]));
		}
		br.close();
		fr.close();
		return lista;
	}

	public void mostrar()
	{
		System.out.println("Lista de la compra: " + nombreLista);
		if (articulos.isEmpty())
		{
			System.out.println("  (vacía)");
		}
		for (ArticuloAComprar a : articulos)
		{
			System.out.println("  - " + a);
		}
	}
}