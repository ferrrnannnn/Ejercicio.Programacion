import javax.swing.*;

void main() {
    ArrayList<Double> lista = new ArrayList<>();
    lista = rellenarDatos();
    boolean continuar = false;
    String[] opciones = {"Ver max y min","Solicitar y buscar","ArrayList->Array","Mostrar contenido","añadir elemento","Insertar elemento","Borrar elemento","Suma y media","Salir"};
    int i = JOptionPane.showOptionDialog(null,"Selecciona una de las opciones.", "Selector de opciones", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,null, opciones, "Opcion 1");
    do {
        try {
            switch (i) {
                case 0:
                    verMaxMin(lista);
                case 1:
                    buscarNumero(lista);
                case 2:
                    Double[] ArrayNormal = convertir(lista);
                case 3:
                    mostrarContenido(lista);
                case 4:
                    lista = anadirElemento(lista);
                case 5:
                    lista = insertarElemento(lista);
                case 6:
                    lista = borrarElemento(lista);
                case 7:
                    sumaMedia(lista);
                case 8:
                    continuar = true;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Eligue una opción valida.");
        }
    } while (!continuar);

}

public ArrayList<Double> rellenarDatos() {
    JOptionPane.showMessageDialog(null, "Para comenzar rellena la lista con todos los datos que quieras.");
    ArrayList<Double> miniLista = new ArrayList<>();
    boolean continuar = false;
    do {
        try {
            miniLista.add( Double.parseDouble(JOptionPane.showInputDialog(null, "Dime el dato para este elemento de la lista.")));
            int i = JOptionPane.showConfirmDialog(null, "Quieres continuar?");
            if (i == 1) {
                continuar = true;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Rellena los datos correctamente");
        }
    } while (!continuar);
    return miniLista;
}

public void verMaxMin(ArrayList<Double> lista) {
    double minimo = lista.getFirst();
    double maximo = lista.getFirst();
    for (Double numero: lista) {
        if (numero < minimo) {
            minimo = numero;
        } else if (numero > maximo) {
            maximo = numero;
        }
    }
    JOptionPane.showMessageDialog(null, "El numero mas alto de la lista es " + maximo + " mientras que el menor es " + minimo);
}

public void buscarNumero(ArrayList<Double> lista) {
    try {
        int buscador = Integer.parseInt(JOptionPane.showInputDialog(null, "Dime el numero que quieres buscar."));
        boolean i = lista.stream().anyMatch(n -> n == buscador);
        if (i) {
            JOptionPane.showMessageDialog(null, "El numero se encuentra dentro del array.");
        } else {
            JOptionPane.showMessageDialog(null, "El numero no esta dentro del array.");
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Los datos introducidos o son validos.");
    }

}

public Double[] convertir(ArrayList<Double> lista) {
    Double[] array = new Double[lista.size()];
    int i = 0;
    for (Double numero: lista) {
        array[i] = numero;
        i++;
    }
    return array;
}

public void mostrarContenido(ArrayList<Double> lista) {
    int i = 0;
    for (Double numero: lista) {
        JOptionPane.showMessageDialog(null, "El numero de la posicion " + i + " es " + numero);
        i++;
    }
    JOptionPane.showMessageDialog(null, "El total de datos en el ArrayList es " + lista.size());
}

public ArrayList<Double> anadirElemento(ArrayList<Double> lista) {
    try {
        double anadir = Double.parseDouble(JOptionPane.showInputDialog(null, "Que dato quieres añadir?"));
        lista.add(anadir);
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Elemento no valido, no se a añadido nada.");
    }

    return lista;
}

public ArrayList<Double> insertarElemento(ArrayList<Double> lista) {
    try {
        double anadir = Double.parseDouble(JOptionPane.showInputDialog(null, "Que dato quieres añadir?"));
        int posicion = Integer.parseInt(JOptionPane.showInputDialog(null, "Donde lo quieres insertar?"));
        lista.add(posicion, anadir);
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Dato no valido, no se a añadido nada.");
    }
    return lista;
}

public ArrayList<Double> borrarElemento (ArrayList<Double> lista) {
    try {
        int borrador = Integer.parseInt(JOptionPane.showInputDialog(null, "Que elemento de la lista quieres borrar?"));
        lista.remove(borrador);
        JOptionPane.showMessageDialog(null, "Se a eliminado el elemento " + borrador + " que contenia " + lista.get(borrador));
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Elemento no valido, no se a borrado nada.");
    }
        return lista;
}

public void sumaMedia (ArrayList<Double> lista) {
    int suma = 0, media;
    for (int i = 0;i<lista.size();i++) {
        suma = suma + Integer.parseInt(String.valueOf(lista.get(i)));
    }
    media = suma / lista.size();
    JOptionPane.showMessageDialog(null, "La suma total de los elementos es " + suma + " y la media total es " + media);
}