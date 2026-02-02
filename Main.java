import modelos.ConversorMoeda;

public class Main {
    public static void main(String[] args) {
        try {
            ConversorMoeda conversorMoeda = new ConversorMoeda();
            conversorMoeda.mostraOpcoesConversao();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
