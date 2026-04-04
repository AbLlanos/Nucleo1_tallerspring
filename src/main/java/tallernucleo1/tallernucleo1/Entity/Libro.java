package tallernucleo1.tallernucleo1.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El título es obligatorio")
    @Size(min = 3, max = 100, message = "El título debe tener entre 3 y 100 caracterés")
    private String titulo;

    @NotBlank(message = "El autor es obligatorio")
    @Size(min = 3, max = 100, message = "El autor debe tener entre 3 y 100 caracterés")
    private String autor;

    @NotBlank(message = "La descripción es obligatorio")
    @Size(min = 3, max = 100, message = "La descripción debe tener entre 3 y 100 caracterés")
    private String descripcion;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "1", message = "El valor minimo es  1 dólar")
    @DecimalMax(value = "1000", message = "El valor máximo es 1000 dólares")
    private float precio;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    @OneToMany(mappedBy = "libros", cascade = CascadeType.ALL)
    private List<Factura> facturas;



}
