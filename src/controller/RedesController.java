package controller;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

public class RedesController {

	public RedesController() {
		super();
	}
	
	private String os () {		
		return System.getProperty("os.name");
	}
	
	public void ip() {
		String os = os();
		String comando = "";
		
		if(os.contains("Windows")) {
			comando = "IPCONFIG";
		}else {
			comando = "ifconfig";
		}
		String[] cmd = comando.split(" ");
		try {
			Process p = Runtime.getRuntime().exec(cmd);
			InputStream fluxo = p.getInputStream();
			InputStreamReader leitor = new InputStreamReader(fluxo);
			BufferedReader buffer  = new BufferedReader(leitor);
			String linha;
			String nomeAdaptador = "";
			String ipv4 = "";
			while ((linha = buffer.readLine()) != null) {
				if (os.contains("Windows")) {
			        if (linha.contains("Ethernet")) {
			            nomeAdaptador = linha;
			        }
			        if (linha.contains("IPv4")) {
			            String[] partes = linha.split(":");
			            ipv4 = partes[1].trim();
			            System.out.println(nomeAdaptador + " " + ipv4);
			        }
			    }else {
			        if (linha.contains("flags")) {
			             nomeAdaptador = linha.split(":")[0];
			        }
			        if (linha.contains("inet ")) {
			            String[] partes = linha.split(" ");
			                    System.out.println(nomeAdaptador + ": " + ipv4);
			                    break;
			        }
			    }
			}
			buffer.close();
			leitor.close();
			fluxo.close();
			
		}catch(Exception e){}
	}
	
	public void ping() {
		String os = os();
		String comando = "";
		
		if(os.contains("Windows")) {
			comando = "ping -4 -n 10 www.google.com.br";
		}else {
			comando = "ping -4 -c 10 www.google.com.br";
		}
		String[] cmd = comando.split(" ");
		try {
			Process p = Runtime.getRuntime().exec(cmd);
			InputStream fluxo = p.getInputStream();
			InputStreamReader leitor = new InputStreamReader(fluxo);
			BufferedReader buffer  = new BufferedReader(leitor);
			String linha;
			while ((linha = buffer.readLine()) != null) {
	            if (os.contains("Windows")) {
	                if (linha.contains("Média") || linha.contains("Average")) {
	                    String[] partes = linha.split("=");
	                    String tempoMedio = partes[partes.length - 1];
	                    System.out.println("Tempo médio do ping: " + tempoMedio.trim());
	                    break;
	                }
	            }
	            else {
	                if (linha.contains("avg")) {
	                    String[] partes = linha.split("=");
	                    String[] tempos = partes[1].split("/");
	                    String tempoMedio = tempos[1];
	                    System.out.println("Tempo médio do ping: " + tempoMedio + " ms");
	                    break;
	                }
			    }
			}
			buffer.close();
			leitor.close();
			fluxo.close();
			
		}catch(Exception e) {
		    e.printStackTrace();
		}
	}
}
