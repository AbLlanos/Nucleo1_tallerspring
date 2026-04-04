package tallernucleo1.tallernucleo1.Controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import tallernucleo1.tallernucleo1.Entity.Usuario;
import tallernucleo1.tallernucleo1.Service.UsuarioService;

import java.util.List;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    //Listar

    @GetMapping("/listar")
    public String listar(@RequestParam(value = "buscarnombre" ,required = false, defaultValue = "") String buscarnombre, Model model){

        List<Usuario> usuarios ;

        if (buscarnombre.isEmpty()){

            usuarios = usuarioService.leer();

        }  else {

            usuarios = usuarioService.buscarnombre(buscarnombre);

        }

        return "admin/listaUsuario";


    }

    //Formulario guardar

    @GetMapping("/formulario")
    public String formulario(Model model){

        Usuario usuario = new Usuario();
        model.addAttribute("usuario", usuario);
        return "acceso/registro";

    }

    //Guardar
    @PostMapping("/guardar")
    private String guardar(@Valid @ModelAttribute("usuario") Usuario usuario, BindingResult bindingResult,
                           Model model){

        if (bindingResult.hasErrors()){
            return "acceso/registro";
        }
        try{
            usuarioService.guardar(usuario);
            return "redirect:/login";

        } catch (Exception e) {

            return "redirect:/usuario/formulario?duplicate";

        }


    }

}
