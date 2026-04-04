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
import java.util.Optional;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/perfil")
    public String perfil(){
        return "admin/perfil";
    }

    // lista
    @GetMapping("/lista")
    public String  listar(@RequestParam(value = "buscarnombre", required = false, defaultValue = "") String buscarnombre, Model model){

        List<Usuario> usuarios;
        if (buscarnombre.isEmpty()){
            usuarios = usuarioService.leer();
        } else {
            usuarios = usuarioService.buscarnombre(buscarnombre);
        }

        model.addAttribute("usuario", usuarios);

        model.addAttribute("buscarnombre", buscarnombre);

        return "admin/listaUsuario";

    }

    @GetMapping("/eliminar/{id}")
    public  String eliminar(@PathVariable("id") Long id, Model model){

        usuarioService.eliminar(id);

        return "redirect:/admin/lista";
    }





}
