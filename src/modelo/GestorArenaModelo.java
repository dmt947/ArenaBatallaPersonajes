package modelo;

import java.util.ArrayList;
import java.util.List;

public class GestorArenaModelo {

    private final List<PersonajeBase> roster = new ArrayList<>();

    public void agregar(PersonajeBase nuevo) throws IllegalArgumentException {
        // TODO: 
        // En Unidad V: Invocar aquí a personajeDAO.insertar(nuevo) y sincronizar 'roster'.
        if(nuevo == null) {
            throw new IllegalArgumentException("ID nulo.");
        }
        
        if (!roster.contains(nuevo)) {
            roster.add(nuevo);
        } else {
            throw new IllegalArgumentException("ID ya existente.");
        }
    }

    public List<PersonajeBase> obtenerTodos() {
        return new ArrayList<>(roster);
    }

    public boolean actualizar(PersonajeBase actualizado) {
        for (int i = 0; i < roster.size(); i++) {
            if (roster.get(i).getId().equalsIgnoreCase(actualizado.getId())) {
                roster.set(i, actualizado);
                return true;
            }
        }
        return false;
    }

    public boolean eliminar(String id) {
        return roster.removeIf(p -> p.getId() == id);
    }
}
