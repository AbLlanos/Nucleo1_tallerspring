package tallernucleo1.tallernucleo1.Controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import tallernucleo1.tallernucleo1.Entity.Categoria;
import tallernucleo1.tallernucleo1.Entity.Libro;
import tallernucleo1.tallernucleo1.Service.CategoriaService;
import tallernucleo1.tallernucleo1.Service.LibroService;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/libro")
public class LibroController {

    @Autowired
    private CategoriaService categoriaService;

    @Autowired
    private LibroService libroService;

    //listar
    @GetMapping("/lista")
    public String lista(@RequestParam(value = "buscartitulo", required = false, defaultValue = "") String buscartitulo, Model model){

        List<Libro> libros;

        if (buscartitulo.isEmpty()){
            libros = libroService.leer();
        } else {
            libros = libroService.buscarnombre(buscartitulo);
        }

        model.addAttribute("libro", libros);
        model.addAttribute("buscartitulo",buscartitulo);

        return "admin/listaLibro";
    }

    //formulario

    @GetMapping("/registro")
    public String registro( Model model){

        Libro libro = new Libro();

        List<Categoria> categoria = categoriaService.leer();

        model.addAttribute("libro", libro);

        model.addAttribute("categoria", categoria);

        return "admin/registrolibro";

    }

    //guardar
    // primero binding ---------
    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("libro") Libro libro,
                          BindingResult bindingResult,
                          @RequestParam("categoria") Long id,

                          Model model){

        // llamar a leer
        List<Categoria> categorias = categoriaService.leer();

        if (bindingResult.hasErrors()){
            model.addAttribute("libro", libro);
            model.addAttribute("categoria", categorias);
            return "admin/registrolibro";
        }

        // mediante el serviciio ingresar al id y añadir .get
        libro.setCategoria(categoriaService.editarId(id).get());

        libroService.guardar(libro);

        return "redirect:/libro/lista";


    }

    //editar

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model){

        Optional<Libro> libro = libroService.editarId(id);
        List<Categoria> categorias= categoriaService.leer();

        // Aumentar una isntancia con get
        Libro libros = libro.get();

        model.addAttribute("libro",libros);
        model.addAttribute("categoria",categorias);

        return "admin/editarLibro";


    }

    //eliminar



}
