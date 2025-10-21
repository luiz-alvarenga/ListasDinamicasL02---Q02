package controller;

import java.util.ArrayList;
import java.util.Stack;

public class ListaController<T> {
	
	public ListaController () {
		super();
	}
	
	public ArrayList<Integer> inverterLista(ArrayList<Integer> lista) {
		Stack<Integer> p = new Stack<>();
		
		int tamanhoLista = lista.size();
		for(int i = 0; i < tamanhoLista ; i++) {
			p.push(lista.get(i));
		}
		
		lista.clear();
		
		while (!p.isEmpty()) {
			lista.add((Integer) p.pop());
		}
		
		return lista;
	}
}
