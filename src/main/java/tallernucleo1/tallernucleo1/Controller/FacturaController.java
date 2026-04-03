package tallernucleo1.tallernucleo1.Controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import tallernucleo1.tallernucleo1.Entity.Factura;
import tallernucleo1.tallernucleo1.Entity.Libro;
import tallernucleo1.tallernucleo1.Service.FacturaService;
import tallernucleo1.tallernucleo1.Service.LibroService;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/factura")
public class FacturaController {

    @Autowired
    private FacturaService facturaService;

    @Autowired
    private LibroService libroService;

    //lista
    @GetMapping("/lista")
    public String lista(@RequestParam(value = "buscarnombre" , defaultValue = "", required = false) String buscarnombre, Model model) {

        List<Factura> facturas;

        if (buscarnombre.isEmpty()) {

            facturas = facturaService.leer();

        } else {
            facturas = facturaService.buscarnombre(buscarnombre);
        }


        model.addAttribute("buscarnombre", buscarnombre);
        model.addAttribute("factura", facturas);

        return "usuario/perfil";

    }


//registro

    @GetMapping("/registro")
    public String registro(Model model){

        Factura factura = new Factura();
        List<Libro> libro = libroService.leer();

        model.addAttribute("factura",factura);
        model.addAttribute("libro",libro);

        return "usuario/registroFactura";

    }

    //guardar
    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("factura")Factura factura,
                          BindingResult bindingResult,
                          @RequestParam("libro") Long id,
                          Model model){

        List<Libro> libros = libroService.leer();

        if (bindingResult.hasErrors()){
            model.addAttribute("factura",factura);
            model.addAttribute("libro",libros);
            return "usuario/registroFactura";
        }

        factura.setLibros(libroService.editarId(id).get());

        facturaService.guardar(factura);

        return "redirect:/factura/lista";


    }

    //editar

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id")Long id, Model model){

        List<Libro> libros = libroService.leer();
        // el optiona
        Optional<Factura> factura = facturaService.editarId(id);

        Factura factura1 = factura.get();

        model.addAttribute("libro" , libros);
        model.addAttribute("factura", factura1);

        return "usuario/editarFactura";

    }

    //eliminar

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id")Long id, Model model){

        facturaService.eliminar(id);

        return "redirect:/factura/lista";

    }


}