/**
 * Clase Calculadora donde se realiza una suma y una multiplicación, y se muestra el resultado
 * @author Gonzalo Garcia
 * @version 1.1
 */
public class Calculadora {

    private int numero1;
    private int numero2;

    public Calculadora(int numero1, int numero2) {
        this.numero1 = numero1;
        this.numero2 = numero2;
    }

    public static void main(String[] args) {

        Calculadora calc = new Calculadora(10,20);

        calc.setNumero1(10);
        calc.setNumero2(20);

        int resultado = sumar(calc.getNumero1(), calc.getNumero2());

        System.out.println("Resultado de la suma: " + resultado);

        int multiplicacion = calc.getNumero1() * calc.getNumero2();
        System.out.println("Multiplicación: " + multiplicacion);
    }

    /**
     * Metodo que suma la variable a + la variable b
     * @param a (int) número a para sumar
     * @param b (int) número b para sumar
     * @return  (int) resultado de la suma de a + b
     */
    public static int sumar(int a, int b) {
        return a + b;
    }

    public int getNumero1() {
        return numero1;
    }

    public void setNumero1(int numero1) {
        this.numero1 = numero1;
    }

    public int getNumero2() {
        return numero2;
    }

    public void setNumero2(int numero2) {
        this.numero2 = numero2;
    }
}