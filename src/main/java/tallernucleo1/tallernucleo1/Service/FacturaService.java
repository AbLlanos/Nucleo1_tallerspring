package tallernucleo1.tallernucleo1.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import tallernucleo1.tallernucleo1.Entity.Factura;
import tallernucleo1.tallernucleo1.Repository.FacturaRepository;

import java.util.List;
import java.util.Optional;

@Repository
public class FacturaService {


    @Autowired
    private FacturaRepository facturaRepository;

    // Leer

    public List<Factura> leer() {
        return facturaRepository.findAll();
    }

    //Guardar

    public Factura guardar(Factura Factura) {
        return facturaRepository.save(Factura);
    }

    //Editar

    public Optional<Factura> editarId(Long id) {
        return facturaRepository.findById(id);
    }

    //Eliminar

    public void eliminar(Long id) {
        facturaRepository.deleteById(id);
    }

    //Adicional
    //buscarnombre

    public List<Factura> buscarnombre(String nombre){
        return facturaRepository.findBynombre(nombre);
    }



}
