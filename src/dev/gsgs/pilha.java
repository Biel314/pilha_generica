package dev.gsgs;

public class pilha <T> {

	node<T> top;
	
	public pilha() {
		top = null;
	}

	public boolean isEmpty() {
		if (top == null) {
			return true;
		} else {
			return false;
		}
	}
	
	public void push(T e) {
		node<T> element = new node<>();
		element.data = e;
	
		if(isEmpty()) {
			top = element;
		} else {
			element.next = top;
			top = element;
		}
	}
	
	public T pop() throws Exception {
		if(isEmpty()) {
			throw new Exception("Não existem elementos para desempilhar!");
		}
		T value = top.data;
		top = top.next;
		return value;
	}
	
	public T top() throws Exception {
		if(isEmpty()) {
			throw new Exception("Não existem elementos para desempilhar!");
		}
		T value = top.data;
		return value;
	}
	
	public int size() {
		int i = 0;
		
		if(!isEmpty()) {
			node<T> aux = top;
			i = 1;
			while(aux.next != null) {
				aux = aux.next;
				i++;
			}
		}
		
		return i;
	}
	
}
