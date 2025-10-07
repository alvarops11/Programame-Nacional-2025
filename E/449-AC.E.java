package envios;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class E {
	public static void main(String[] args) throws IOException {

		BufferedReader teclado;

		teclado = new BufferedReader(new InputStreamReader(System.in));
		String[] entrada;
		int[] churros;
		int totalChurros;
		int clientes;
		int diferencia = Integer.MAX_VALUE;
		int max, min;
		max = 0;
		min = 0;
		
		entrada = teclado.readLine().split(" ");

		totalChurros = Integer.parseInt(entrada[0]);
		clientes = Integer.parseInt(entrada[1]);
		
		while(totalChurros != 0 && clientes != 0) {
			entrada = teclado.readLine().split(" ");
			churros = new int[entrada.length];
			min = 0;
			max = 0;
			diferencia = Integer.MAX_VALUE;
			
			for(int i = 0; i< churros.length; i++) {
				churros[i] = Integer.parseInt(entrada[i]);
			}
			Arrays.sort(churros);
			
			for(int i = 0; i<=churros.length-clientes;i++) {
				if(churros[i+clientes-1] - churros[i] < diferencia) {
					diferencia = churros[i+clientes-1] - churros[i];
					max = i+clientes-1;
					min = i;
				}
			}
			System.out.println(""+churros[min]+" "+churros[max]);
			entrada = teclado.readLine().split(" ");

			totalChurros = Integer.parseInt(entrada[0]);
			clientes = Integer.parseInt(entrada[1]);
			
		}
		
		
	}
}
