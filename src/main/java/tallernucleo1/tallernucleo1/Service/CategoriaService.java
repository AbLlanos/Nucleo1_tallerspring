package tallernucleo1.tallernucleo1.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tallernucleo1.tallernucleo1.Entity.Categoria;
import tallernucleo1.tallernucleo1.Repository.CategoriaRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {


    @Autowired
    private CategoriaRepository categoriaRepository;

    // Leer

    public List<Categoria> leer() {
        return categoriaRepository.findAll();
    }

    //Guardar

    public Categoria guardar(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    //Editar

    public Optional<Categoria> editarId(Long id) {
        return categoriaRepository.findById(id);
    }

    //Eliminar

    public void eliminar(Long id) {
        categoriaRepository.deleteById(id);
    }

    //Adicional
    //buscarnombre

    public List<Categoria> buscarnombre(String nombre){
        return categoriaRepository.findBynombre(nombre);
    }




}
