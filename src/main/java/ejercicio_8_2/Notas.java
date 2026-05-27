package ejercicio_8_2;

public class Notas {

    public double[] listaNotas = new double[5];

    public double calcularPromedio() {
        double suma = 0;
        for (double nota : listaNotas) {
            suma += nota;
        }
        return suma / listaNotas.length;
    }

    public double calcularDesviacion() {
        double promedio = calcularPromedio();
        double sumaCuadrados = 0;
        for (double nota : listaNotas) {
            sumaCuadrados += Math.pow(nota - promedio, 2);
        }
        return Math.sqrt(sumaCuadrados / listaNotas.length);
    }

    public double calcularMayor() {
        double mayor = listaNotas[0];
        for (double nota : listaNotas) {
            if (nota > mayor) {
                mayor = nota;
            }
        }
        return mayor;
    }

    public double calcularMenor() {
        double menor = listaNotas[0];
        for (double nota : listaNotas) {
            if (nota < menor) {
                menor = nota;
            }
        }
        return menor;
    }
}
