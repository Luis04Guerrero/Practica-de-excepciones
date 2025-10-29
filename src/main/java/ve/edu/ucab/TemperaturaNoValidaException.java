package ve.edu.ucab;

public class TemperaturaNoValidaException extends Exception {
    public TemperaturaNoValidaException() {
        super("La temperatura no puede ser inferior a -273 Celsius");
    }
}
