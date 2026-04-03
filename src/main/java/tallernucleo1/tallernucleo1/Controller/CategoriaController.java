package tallernucleo1.tallernucleo1.Controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import tallernucleo1.tallernucleo1.Entity.Categoria;
import tallernucleo1.tallernucleo1.Service.CategoriaService;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/categoria")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;


    //lista
    @GetMapping("/lista")
    public String lista(@RequestParam(value = "buscarnombre",required = false,defaultValue = "")String buscarnombre , Model model){

        List<Categoria> categorias;


        if ( buscarnombre.isEmpty()){
            categorias = categoriaService.leer();
        } else {
            categorias = categoriaService.buscarnombre(buscarnombre);
        }

        model.addAttribute("categoria", categorias);
        model.addAttribute("buscarnombre", buscarnombre);

        return "admin/listaCategoria";

    }

    //formulario

    @GetMapping("registro")
    public String registro(Model model){

        Categoria categoria = new Categoria();

        model.addAttribute("categoria", categoria);

        return "admin/registroCategoria";

    }

    //guardar
    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("categoria") Categoria categoria, BindingResult bindingResult,
                          Model model){

        if (bindingResult.hasErrors()){
            return "admin/registroCategoria";
        }

        categoriaService.guardar(categoria);
        return "redirect:/categoria/lista";

    }

    //editar
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model){


        Optional<Categoria> categoria = categoriaService.editarId(id);

        model.addAttribute("categoria",categoria);

        return "admin/editarCategoria";

    }

    //eliminar

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") Long id, Model model){

        categoriaService.eliminar(id);

        return "redirect:/categoria/lista";

    }

}
