package envios;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class b {

	public static void main(String[] args) throws IOException{
		
		BufferedReader teclado;
		
		teclado = new BufferedReader(new InputStreamReader(System.in));
		int casos;
		
		casos= Integer.parseInt(teclado.readLine());
		for(int i=0; i<casos;i++) {
			String[] entradas= teclado.readLine().split(" ");
			int num1 = Integer.parseInt((entradas[0]));
			if(num1==2) {
				if(Integer.parseInt(entradas[1])==2) {
					System.out.println("Fumata blanca");
				}else {
					System.out.println("Fumata negra");
				}
			}else {
				if(num1 % 3 == 0) {
					if(Integer.parseInt(entradas[1]) >= (Integer.parseInt((entradas[0]))/3*2)){
						System.out.println("Fumata blanca");
						
					}else {
						System.out.println("Fumata negra");
					}
				}else {
					if(Integer.parseInt(entradas[1]) >= (Integer.parseInt((entradas[0]))/3*2+1)){
						System.out.println("Fumata blanca");
						
					}else {
						System.out.println("Fumata negra");
					}
			}
			
			}
			
			
			
		}
		
		
	}

}
