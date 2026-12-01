import javax.swing.*;

void main() {
    int i = Integer.parseInt(JOptionPane.showInputDialog(null, "Cuantos estudiantes vamos a calificar?"));
    String[] asignaturasValidas = {"Prog","LM","ED","BD","I","IPEI1","DIGI","SOS"};
    ArrayList<String> nombres = new ArrayList<>();
    ArrayList<Double> notas = new ArrayList<>();
    for (int o = 0; o<i; o++) {
        nombres = preguntarNombre(nombres, o);
        notas = preguntarNota(notas, o);
    }
}

public ArrayList<String> preguntarNombre(ArrayList<String> nombres, int o) {
    String nombre = JOptionPane.showInputDialog(null, "Dine el nombre del alumno " + o);
    nombres.add(nombre);
    return nombres;
}

public ArrayList<Double> preguntarNota(ArrayList<Double> notas, int o) {
    double nota = Double.parseDouble(JOptionPane.showInputDialog(null, "Dime la nota de alumno " + o));
    notas.add(nota);
    return notas;
}