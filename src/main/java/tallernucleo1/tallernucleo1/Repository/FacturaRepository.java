package tallernucleo1.tallernucleo1.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tallernucleo1.tallernucleo1.Entity.Factura;

import java.util.List;

@Repository
public interface FacturaRepository extends JpaRepository<Factura, Long> {

    //busacr nombre
    List<Factura> findBynombre (String nombre);

}