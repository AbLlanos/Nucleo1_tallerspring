package tallernucleo1.tallernucleo1.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tallernucleo1.tallernucleo1.Entity.Categoria;

import java.util.List;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria,Long> {

    //buscar nombre
    List<Categoria> findBynombre (String nombre);

}
