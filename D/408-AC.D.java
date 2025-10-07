package envios;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class D {
	public static void main(String[] args) throws IOException {

		BufferedReader teclado;

		teclado = new BufferedReader(new InputStreamReader(System.in));
		int dispositivos;
		String[] consumo;
		boolean[] onOff;
		String[] IO;
		
		dispositivos = Integer.parseInt(teclado.readLine());
		
		while(dispositivos != 0) {
			consumo = teclado.readLine().split(" ");
			onOff = new boolean[consumo.length];
			IO = teclado.readLine().split(" ");
			int max = 0;
			int count = 0;
			
			for(int i = 0; i < IO.length -1; i++) {
				int pos = Integer.parseInt(IO[i]);
				onOff[pos-1] = !onOff[pos-1];
				count = 0;
				for(int j = 0; j < onOff.length; j++) {
					if(onOff[j]) {
						count += Integer.parseInt(consumo[j]);
					}
				}
				if (count > max) {
					max = count;
				}
			}
			
			System.out.println(max);
			dispositivos = Integer.parseInt(teclado.readLine());
		}
		
		
		
		
		
	}
}
