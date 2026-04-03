package tallernucleo1.tallernucleo1.Controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import tallernucleo1.tallernucleo1.Entity.Usuario;

@Controller
public class loginController {

    @GetMapping("/login")
    public String mostrarlogin(){
        return "acceso/login";
    }

    @GetMapping("/postLogin")
    public String redirigirPorRol(Authentication authentication) {
        User usuario = (User) authentication.getPrincipal();

        String role = usuario.getAuthorities().stream()
                .map(grantedAuthority -> grantedAuthority.getAuthority())
                .findFirst()
                .orElse("");
        if (role.equals("ROLE_ADMIN")) {
            return "redirect:/admin/perfil";
        } else if (role.equals("ROLE_USER")) {
            return "redirect:/factura/lista";


    }

        return "redirect:/login?error";
    }

}
