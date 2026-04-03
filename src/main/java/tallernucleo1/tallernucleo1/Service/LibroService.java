package tallernucleo1.tallernucleo1.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tallernucleo1.tallernucleo1.Entity.Libro;
import tallernucleo1.tallernucleo1.Repository.LibroRepository;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {


    @Autowired
    private LibroRepository libroRepository;

    // Leer

    public List<Libro> leer() {
        return libroRepository.findAll();
    }

    //Guardar

    public Libro guardar(Libro Libro) {
        return libroRepository.save(Libro);
    }

    //Editar

    public Optional<Libro> editarId(Long id) {
        return libroRepository.findById(id);
    }

    //Eliminar

    public void eliminar(Long id) {
        libroRepository.deleteById(id);
    }

    //Adicional
    //buscarnombre

    public List<Libro> buscarnombre(String nombre){
        return libroRepository.findBytitulo(nombre);
    }





}
