package modelos;

import java.io.IOException;
import java.util.Scanner;

public class ConversorMoeda {
    private double valorConvertido;
    Scanner leitura = new Scanner(System.in);
    
    private void converte(String siglaMoedaEntrada, String siglaMoedaSaida, double valor) {
        ConsultaApi consultaApi = new ConsultaApi();

        try {
            siglaMoedaEntrada = formataString(siglaMoedaEntrada);
            siglaMoedaSaida = formataString(siglaMoedaSaida);
            valorConvertido = consultaApi.consultarMoeda(siglaMoedaEntrada, siglaMoedaSaida) * valor;

            System.out.println(String.format("\n%s -> %s => %.2f", siglaMoedaEntrada, siglaMoedaSaida, valorConvertido));
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void mostraOpcoesConversao() {
        while (true) {
            String textoOpcoes = """

                Escolha a opção de conversão:
                1) USD -> BRL
                2) BRL -> USD
                3) EUR -> BRL
                4) BRL -> EUR
                5) GBP -> BRL
                6) USD -> EUR
                7) USD -> JPY
                8) USD -> GBP
                9) USD -> CHF
                10) Outro (SIGLA 1 -> SIGLA 2)
                
                Digite \"sair\" para finalizar.
                """;

            System.out.println(textoOpcoes);
            String stringOpcaoConversao = leitura.next().strip();

            if (stringOpcaoConversao.equalsIgnoreCase("sair")) {
                break;
            }
            else {
                int opcaoConversao = Integer.parseInt(stringOpcaoConversao);
                System.out.println("\nDigite o valor:");
                double valorParaConverter = leitura.nextDouble();
                selecionaConversao(opcaoConversao, valorParaConverter);
            }
        }
        leitura.close();
    }

    private void selecionaConversao(int opcaoConversao, double valorParaConverter) {
        switch (opcaoConversao) {
            case 1:
                converte("USD", "BRL", valorParaConverter);
                break;
                
            case 2:
                converte("BRL", "USD", valorParaConverter);
                break;
            
            case 3:
                converte("EUR", "BRL", valorParaConverter);
                break;
                
            case 4:
                converte("BRL", "EUR", valorParaConverter);
                break;

            case 5:
                converte("GBP", "BRL", valorParaConverter);
                break;

            case 6:
                converte("USD", "EUR", valorParaConverter);
                break;
            
            case 7:
                converte("USD", "JPY", valorParaConverter);
                break;

            case 8:
                converte("USD", "GBP", valorParaConverter);
                break;

            case 9:
                converte("USD", "CHF", valorParaConverter);
                break;

            case 10:
                System.out.println("Digite a sigla da moeda de entrada:");
                String siglaMoedaEntrada = leitura.next().strip();
                System.out.println("Digite a sigla da moeda de saída:");
                String siglaMoedaSaida = leitura.next().strip();
                converte(siglaMoedaEntrada, siglaMoedaSaida, valorParaConverter);
                break;

            default:
                System.out.println("Opção inválida.");
                break;
        }
    }

    private String formataString(String texto) {
        return texto.strip().toUpperCase();
    }

}
