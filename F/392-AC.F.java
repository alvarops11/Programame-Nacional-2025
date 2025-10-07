package envios;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class F {

	public static int recu(int[] array) {
		if (array.length==1) {
			return array[0];
		}
		
		int[] arri = new int[array.length-1];
		
		for(int i=1;i<=arri.length;i++) {
			arri[i-1]=array[i]-array[i-1];
			
		}
		
		return arri[arri.length-1]+recu(arri);
				
	}
	public static void main(String[] args) throws IOException {
		BufferedReader teclado;

		teclado = new BufferedReader(new InputStreamReader(System.in));
		
		String entrada=teclado.readLine();
		while (!entrada.equals("0")) {
			int[] array;
			String[] enti = entrada.split(" ");
			array=new int[enti.length-1];
			for(int i=1;i<enti.length;i++) {
				array[i-1]=Integer.parseInt(enti[i]);
			}
			System.out.println(array[array.length-1]+recu(array));
			entrada=teclado.readLine();
		}
	}

}
