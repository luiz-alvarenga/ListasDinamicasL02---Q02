package view;

import java.util.ArrayList;
import java.util.Arrays;
import controller.ListaController;

public class Principal {
	
	public static void main(String[] args) {
		ArrayList<Integer> lista = new ArrayList<>(Arrays.asList(10, 5, 8, 1 , 9, 2, 4, 7, 3, 6));
		ListaController<Integer> l = new ListaController<>();
		
		lista = l.inverterLista(lista);
		
		System.out.println(lista.toString());
	}
	
}
