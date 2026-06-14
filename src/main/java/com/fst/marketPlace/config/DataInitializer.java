package com.fst.marketPlace.config;

import com.fst.marketPlace.entity.Role;
import com.fst.marketPlace.entity.RoleName;
import com.fst.marketPlace.entity.User;
import com.fst.marketPlace.repository.RoleRepository;
import com.fst.marketPlace.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        System.out.println("🚀 Initialisation des données...");
        
        // Créer les rôles s'ils n'existent pas
        Role roleAcheteur = roleRepository.findByName(RoleName.ROLE_ACHETEUR)
                .orElseGet(() -> roleRepository.save(new Role(RoleName.ROLE_ACHETEUR)));
        
        Role roleVendeur = roleRepository.findByName(RoleName.ROLE_VENDEUR)
                .orElseGet(() -> roleRepository.save(new Role(RoleName.ROLE_VENDEUR)));
        
        Role roleAdmin = roleRepository.findByName(RoleName.ROLE_ADMIN)
                .orElseGet(() -> roleRepository.save(new Role(RoleName.ROLE_ADMIN)));
        
        System.out.println("✅ Rôles vérifiés/créés");
        
        // Vérifier si l'admin existe déjà
        if (userRepository.findByUsername("admin").isEmpty()) {
            // Créer un admin par défaut
            User admin = new User();
            admin.setUsername("admin");
            admin.setEmail("admin@marketplace.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEnabled(true);
            admin.setRoles(Set.of(roleAdmin));
            userRepository.save(admin);
            System.out.println("✅ Admin créé: username=admin, password=admin123");
        } else {
            System.out.println("ℹ️ L'admin existe déjà, mise à jour du mot de passe...");
            // Optionnel: Mettre à jour le mot de passe de l'admin existant
            User existingAdmin = userRepository.findByUsername("admin").get();
            existingAdmin.setPassword(passwordEncoder.encode("admin123"));
            existingAdmin.setEnabled(true);
            existingAdmin.setRoles(Set.of(roleAdmin));
            userRepository.save(existingAdmin);
            System.out.println("✅ Admin mis à jour");
        }
        
        // Vérifier si le vendeur existe déjà
        if (userRepository.findByUsername("vendeur1").isEmpty()) {
            // Créer un vendeur par défaut
            User vendeur = new User();
            vendeur.setUsername("vendeur1");
            vendeur.setEmail("vendeur@marketplace.com");
            vendeur.setPassword(passwordEncoder.encode("vendeur123"));
            vendeur.setEnabled(true);
            vendeur.setRoles(Set.of(roleVendeur));
            userRepository.save(vendeur);
            System.out.println("✅ Vendeur créé: username=vendeur1, password=vendeur123");
        } else {
            System.out.println("ℹ️ Le vendeur existe déjà");
        }
        
        // Vérifier si l'acheteur existe déjà
        if (userRepository.findByUsername("acheteur1").isEmpty()) {
            // Créer un acheteur par défaut
            User acheteur = new User();
            acheteur.setUsername("acheteur1");
            acheteur.setEmail("acheteur@marketplace.com");
            acheteur.setPassword(passwordEncoder.encode("acheteur123"));
            acheteur.setEnabled(true);
            acheteur.setRoles(Set.of(roleAcheteur));
            userRepository.save(acheteur);
            System.out.println("✅ Acheteur créé: username=acheteur1, password=acheteur123");
        } else {
            System.out.println("ℹ️ L'acheteur existe déjà");
        }
        
        // Afficher tous les utilisateurs en base
        System.out.println("\n📊 Liste des utilisateurs en base:");
        userRepository.findAll().forEach(user -> {
            System.out.println("   - " + user.getUsername() + " (email: " + user.getEmail() + ", enabled: " + user.isEnabled() + ")");
        });
        
        System.out.println("\n✅ Initialisation terminée !");
    }
}