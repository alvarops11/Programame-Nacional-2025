package envios;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class C {
	public static void main(String[] args) throws IOException {

		BufferedReader teclado;

		teclado = new BufferedReader(new InputStreamReader(System.in));
		int patos;
		patos = Integer.parseInt(teclado.readLine());
		
		while(patos != 0) {
				String[] entradas= teclado.readLine().split(" ");
				int pos = 0;
				int x=0;
				int y=0;
				int cuenta1 = Integer.parseInt(entradas[0]);
				int cuenta2 = Integer.parseInt(entradas[1]);
				
				while (pos < patos) {
					try {
						x = Integer.parseInt(entradas[pos+2]);

					}catch(ArrayIndexOutOfBoundsException ioob) {	
						x = 0;
					}
					try {
						y = Integer.parseInt(entradas[pos+3]);

					}catch(ArrayIndexOutOfBoundsException ioob) {	
						y = 0;
					}finally {
						if(x >= y) {
							cuenta1 += x;
							pos += 2;
						}else {
							cuenta1 += y;
							pos += 3;
						}
					}
					
					
				}
				pos = 1;
				while (pos < patos) {
					try {
						x = Integer.parseInt(entradas[pos+2]);
						
					}catch(ArrayIndexOutOfBoundsException ioob) {	
						x = 0;
					}
					try {
						y = Integer.parseInt(entradas[pos+3]);
						
					}catch(ArrayIndexOutOfBoundsException ioob) {	
						y = 0;
					}finally {
						if(x >= y) {
							cuenta2 += x;
							pos += 2;
						}else {
							cuenta2 += y;
							pos += 3;
						}
					}
					
					
				}
				if (cuenta1 > cuenta2) {
					System.out.println(cuenta1);
				}else {
					System.out.println(cuenta2);
				}	
				
			patos = Integer.parseInt(teclado.readLine());
		}
	
	}
	
	
	
}
