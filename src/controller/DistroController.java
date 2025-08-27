package controller;

import java.io.InputStreamReader;
import java.io.BufferedReader;

public class DistroController {
	public DistroController() {
		super();
	}
	
	private String os() {
		return System.getProperty("os.name");
	}
	
	public void exibeDistro() {
		if (os().contains("Linux")) {
			String[] comando = "cat /etc/os-release".split(" ");
			
			try {
				Process p = Runtime.getRuntime().exec(comando);
				InputStreamReader leitor = new InputStreamReader(p.getInputStream());
				BufferedReader ler = new BufferedReader(leitor);
				String linha = ler.readLine();
				
				String[] verDistro = new String[2];
				String[] nomeDistro = linha.split("\"");
				
				while(linha != null) {
					if (linha.contains("VERSION=")) {
						verDistro = linha.split("\"");
					}
					linha = ler.readLine();
				}
				System.out.println("Nome: " + nomeDistro[1].trim() + "\nVersao: " + verDistro[1]);
				
			}catch(Exception e) {
				System.err.println(e.getMessage());
			}
		}
		else {
			System.out.println("O sistema operacional da máquina não é Linux.");
		}
	}
}