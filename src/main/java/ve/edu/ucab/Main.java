package ve.edu.ucab;

public class Main {
    public static void main(String[] args) {
       Conversor conversor= new Conversor();
        try {
            System.out.println("La temperatura es "+conversor.celsiusAFarenheit(25));
        } catch (TemperaturaNoValidaException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }
}
