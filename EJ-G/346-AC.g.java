package envios;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class g {

	public static void main(String[] args) throws IOException {

		BufferedReader teclado;

		teclado = new BufferedReader(new InputStreamReader(System.in));
		boolean valido;
		String entrada;
		String salida;
		entrada = teclado.readLine();
		while (!entrada.equals("0")) {
			valido = false;
			String[] entradas = entrada.split(" ");
			int nivel = Integer.parseInt(entradas[0]);
			if (nivel > 7 && nivel <= 11) {
				salida = "Nivel 7";
			} else {
				salida = "Nivel " + (nivel - 1);
			}
			if (nivel >= 2) {
				valido = entrada.contains("negro") && entrada.contains("blanco");
				if (nivel >= 3 && valido) {
					valido = entrada.contains("rojo");
					if (nivel >= 4 && valido) {
						valido = entrada.contains("verde") || entrada.contains("amarillo");
						if (nivel >= 5 && valido) {
							valido = entrada.contains("verde") && entrada.contains("amarillo");
							if (nivel >= 6 && valido) {
								valido = entrada.contains("azul");
								if (nivel >= 7 && valido) {
									valido = entrada.contains("marron");
									if (nivel >= 8 && valido) {
										valido = entrada.contains("morado") || entrada.contains("rosa")
												|| entrada.contains("naranja") || entrada.contains("gris");
									}
								}
							}

						}
					}

				}
			}
			if(valido) {
				System.out.println(salida);
				
			}else {
				System.out.println("Incorrecta");
			}
			entrada = teclado.readLine();
		}
	}
}
