package view;

import model.Pilha;

public class Main {
	public static void main(String[] args) throws Exception {
		Pilha p = new Pilha();
		
		p.push(5);
		p.push(7);
		p.push(8);
		p.push(9);
		p.push(1);
		System.out.println(p.max());
	}
}
