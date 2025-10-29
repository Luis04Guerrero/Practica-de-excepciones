package ve.edu.ucab;

public class Conversor {
    public double celsiusAFarenheit(float celsius) throws TemperaturaNoValidaException{
        if (celsius<-273) {
            throw new TemperaturaNoValidaException();
        }
        return 9.0/5.0*celsius+32;
    }

}
