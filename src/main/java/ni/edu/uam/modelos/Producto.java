package ni.edu.uam.modelos;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Producto {

    private Long id;
    private String nombre;
    private String descripcio;
    private double precioComopra;
    private double precioVenta;
    private int cantidad;


}
