package tallernucleo1.tallernucleo1.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import tallernucleo1.tallernucleo1.Entity.Usuario;
import tallernucleo1.tallernucleo1.Repository.UsuarioRepository;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Leer

    public List<Usuario> leer() {
        return usuarioRepository.findAll();
    }

    //Guardar

    public Usuario guardar(Usuario usuario) {

        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));

        return usuarioRepository.save(usuario);
    }

    //Editar

    public Optional<Usuario> editarId(Long id) {
        return usuarioRepository.findById(id);
    }

    //Eliminar

    public void eliminar(Long id) {
        usuarioRepository.deleteById(id);
    }

    //Adicional
    //buscarnombre

    public List<Usuario> buscarnombre(String nombre){
        return usuarioRepository.findBynombre(nombre);
    }



}
