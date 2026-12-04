import javax.swing.*;

void main(String[] args) {
    ArrayList<String> fechas = new ArrayList<>();
    ArrayList<String> productos = new ArrayList<>();
    boolean continuar;
    do {
        continuar = false;
        productos = anadirproducto(productos);
        fechas = anadirfecha(fechas);
        int sino = JOptionPane.showConfirmDialog(null, "Has terminado de añadir productos?");
        if (sino == 0) {
            continuar = true;
        }
    } while (!continuar);
    LocalDate fechaComparativa = preguntarFecha();
    eliminarFecha(productos,fechas,fechaComparativa);
}

public ArrayList<String> anadirproducto(ArrayList<String> productos) {
    String nuevoProducto = JOptionPane.showInputDialog(null, "Cual es el nuevo producto?");
    productos.add(nuevoProducto);
    return productos;
}

public ArrayList<String> anadirfecha(ArrayList<String> fechas) {
    boolean continuar;
    do {

        continuar = false;
        try {
            String nuevaFecha = JOptionPane.showInputDialog(null, "Dime la fecha de cadicidad del producto en el siguiente formato: \n yyyy-MM-dd.");
            fechas.add(nuevaFecha);
            LocalDate prueba = LocalDate.parse(nuevaFecha);
            continuar = true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "La fecha no es valida.");
        }

    } while (!continuar);

    return fechas;
}

public void eliminarFecha(ArrayList<String> fechas, ArrayList<String> productos, LocalDate fechaComparativa) {
    for (int i = 0; i < fechas.size(); i++) {
        LocalDate fechaActual = LocalDate.parse(fechas.get(i));
        if (fechaActual.isBefore(fechaComparativa)) {
            fechas.remove(i);
            productos.remove(i);
        }
    }
    mostrarResultado(fechas,productos);
}

public void mostrarResultado(ArrayList<String> fechas, ArrayList<String> productos) {
    JOptionPane.showMessageDialog(null, "De todos los productos introducidos han quedado");
    for (int i = 0 ; i < fechas.size() ; i++) {
        JOptionPane.showMessageDialog(null, "El producto de " + productos.get(i) + " con fecha de caducidad en " + fechas.get(i));
    }
}

public LocalDate preguntarFecha() {
    boolean continuar;
    LocalDate fechaComparativa = LocalDate.now();
    do {
        continuar = true;
        try {
            fechaComparativa = LocalDate.parse(JOptionPane.showInputDialog(null, "Dime la fecha con la que se compararan las fechas de los productos \n yyyy-MM-dd"));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "La fecha no es valida.");
            continuar = false;
        }
    } while (!continuar);
    return fechaComparativa;
}