package tallernucleo1.tallernucleo1.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tallernucleo1.tallernucleo1.Entity.Libro;

import java.util.List;

@Repository
public interface LibroRepository extends JpaRepository<Libro,Long> {

    // buscar nombre
    List<Libro> findBytitulo (String titulo);


}
