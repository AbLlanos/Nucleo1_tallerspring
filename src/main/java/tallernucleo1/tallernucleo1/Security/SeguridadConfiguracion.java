package tallernucleo1.tallernucleo1.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SeguridadConfiguracion {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{

        httpSecurity.authorizeHttpRequests(auth -> auth
                .requestMatchers("/","/usuario/**","/login","/postLogin").permitAll()
                .requestMatchers("/factura/**").hasRole("USER")
                .requestMatchers("/categoria/**","/libro/**","/admin").hasRole("ADMIN")
                .anyRequest().authenticated()

        ). formLogin( login -> login
                .loginPage("/login")
                .defaultSuccessUrl("/postLogin", true)
                .permitAll()
        ). logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .permitAll()
        );

        return httpSecurity.build();

    };

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

}
