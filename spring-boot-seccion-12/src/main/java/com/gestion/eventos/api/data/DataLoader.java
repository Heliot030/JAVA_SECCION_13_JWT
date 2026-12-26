package com.gestion.eventos.api.data;

import com.gestion.eventos.api.domain.Role;
import com.gestion.eventos.api.domain.User;
import com.gestion.eventos.api.repository.RoleRepository;
import com.gestion.eventos.api.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
            Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                    .orElseGet(
                            ()->{
                                Role role = new Role();
                                role.setName("ROLE_ADMIN");
                                 return roleRepository.save(role);
                            });

            Role userRole = roleRepository.findByName("ROLE_USER")
                    .orElseGet(
                    ()->{
                        Role newRole = new Role();
                        newRole.setName("ROLE_USER");
                        return roleRepository.save(newRole);
                    });

            if(userRepository.findByUsername("admin").isEmpty()){
                User admin = new User();
                admin.setUsername("admin");
                admin.setEmail("admin@example.com");
                admin.setPassword(passwordEncoder.encode("admin123456"));

                Set<Role> adminRoles = new HashSet<>();
                adminRoles.add(adminRole);
                adminRoles.add(userRole);
                admin.setRoles(adminRoles);

                userRepository.save(admin);
                System.out.println("Usaurio admin creado");
            }

        if (userRepository.findByUsername("usuario").isEmpty()) {
            User user = new User();
            user.setUsername("usuario");
            user.setEmail("usuario@example.com");
            user.setPassword(passwordEncoder.encode("usuario123456"));

            Set<Role> userRoles = new HashSet<>();
            userRoles.add(userRole);
            user.setRoles(userRoles);

            userRepository.save(user);
            System.out.println("Usaurio usuario creado");
        }

    }

}
