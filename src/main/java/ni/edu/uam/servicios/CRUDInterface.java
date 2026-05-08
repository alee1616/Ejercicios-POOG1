package ni.edu.uam.servicios;

import ni.edu.uam.modelos.Producto;

import java.util.List;

public interface CRUDInterface<T> {
    public void guardar ( T objeto);

    public List <T> ObtenerTodos();

    public void actualizar(long id, T objeto);

    void actualizar(long id, Producto objeto);

    public void eliminar (long id);


    void guardar(Producto objeto);

    List obtenerTodos();

    void actualizar(Long id, Producto objeto);

    void eliminar();

    Producto bucarId(Long id);

    Producto buscarId(long id);
}
