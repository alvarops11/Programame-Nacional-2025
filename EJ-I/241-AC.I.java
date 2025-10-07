package envios;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class I {
	public static int fibo(int n) {
		if(n==1) {
			return 1;
		}else {
			return 6*(n-1)+fibo(n-1);
		}
	}
	public static void main(String[] args) throws IOException {

		BufferedReader teclado;

		teclado = new BufferedReader(new InputStreamReader(System.in));
		int casos;

		casos = Integer.parseInt(teclado.readLine());
		for (int i = 0; i < casos; i++) {
			int n=Integer.parseInt(teclado.readLine());
			
			System.out.println(fibo(n));
		}
	}
}