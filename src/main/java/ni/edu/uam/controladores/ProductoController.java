package ni.edu.uam.controladores;

import ni.edu.uam.modelos.Producto;
import ni.edu.uam.servicios.CRUDInterface;

import java.util.ArrayList;
import java.util.List;

public class ProductoController implements CRUDInterface {
    private List<Producto> productos = new ArrayList<>();


    @Override
    public void guardar(Object objeto) {
        productos.add((Producto)objeto);

    }

    @Override
    public List ObtenerTodos() {
        return List.of();
    }

    @Override
    public void actualizar(long id, Object objeto) {
        Producto producto = buscarId(id);

        if(producto != null){
            producto.setNombre();
            
        }

    }

    @Override
    public void eliminar(long id) {

    }
}
