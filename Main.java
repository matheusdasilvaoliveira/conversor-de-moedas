import modelos.ConversorMoeda;

public class Main {
    public static void main(String[] args) {
        try {
            ConversorMoeda conversorMoeda = new ConversorMoeda();
            conversorMoeda.converte("usd", "brl", 10);
            conversorMoeda.converte("eur", "brl", 10);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
