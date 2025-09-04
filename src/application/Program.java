package application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

import entities.Produto;
import entities.ProdutoImportado;
import entities.ProdutoUsado;

public class Program {

	public static void main(String[] args) throws ParseException {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		ProdutoUsado produtousado;
		ProdutoImportado produtoimportado;
		
		System.out.print("Entre com o número de produtos: ");
		int quantProdutos = sc.nextInt();
		
		Produto[] produto = new Produto[quantProdutos];
		
		for (int i = 0; i < quantProdutos; i++) {
			System.out.println("Produto #" + (i+1) + ":");
			System.out.print("Comum, usado ou importado (c/u/i) ?: ");
			char tipo = sc.next().charAt(0);
			System.out.print("Nome: ");
			String nome = sc.next();
			System.out.print("Preço: ");
			Double preco = sc.nextDouble();
			
			if (tipo == 'i') {
				System.out.print("Taxa Aduaneira: ");
				Double taxaAduaneira = sc.nextDouble();
				
				produtoimportado = new ProdutoImportado(nome,preco,taxaAduaneira);				
				
				produto[i] = produtoimportado;
			} else if (tipo == 'u') {
				System.out.print("Data de fabricação (DD/MM/YYYY): ");
				String data = sc.next();
				Date date = sdf.parse(data);
				
				produtousado = new ProdutoUsado(nome,preco,date);
				
				produto[i] = produtousado;
			} else {
			
			produto[i] = new Produto(nome,preco);
			
			}
			
			System.out.println("");
			
		}
		
		System.out.println("ETIQUETAS DE PREÇO: ");
		
		for (Produto prod: produto) {
			System.out.println(prod.etiquetaPreco());
		}
		
		sc.close();

	}

}
