package modelos;

import java.io.IOException;

public class ConversorMoeda {
    private double valorConversao;

    public ConversorMoeda() {
    }
    
    public void converte(String siglaMoedaEntrada, String siglaMoedaSaida, double valor) {
        ConsultaApi consultaApi = new ConsultaApi();
        try {
            siglaMoedaEntrada = formataString(siglaMoedaEntrada);
            siglaMoedaSaida = formataString(siglaMoedaSaida);

            valorConversao = consultaApi.consultarMoeda(siglaMoedaEntrada, siglaMoedaSaida) * valor;
            System.out.println(String.format("%s -> %s => %.2f", siglaMoedaEntrada, siglaMoedaSaida, valorConversao));
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    private String formataString(String texto) {
        return texto.strip().toUpperCase();
    }

}
