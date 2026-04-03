package tallernucleo1.tallernucleo1.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tallernucleo1.tallernucleo1.Entity.Usuario;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // buscar correo
    Optional<Usuario> findByemail (String correo);

    // buscar rol
    Optional<Usuario> findByrol (String rol);

    //buscar nombre
    List<Usuario> findBynombre (String nombre);


}
