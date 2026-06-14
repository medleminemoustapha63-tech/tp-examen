package com.fst.marketPlace.service;

import com.fst.marketPlace.dto.UserDTO;
import com.fst.marketPlace.entity.Role;
import com.fst.marketPlace.entity.RoleName;
import com.fst.marketPlace.entity.User;
import com.fst.marketPlace.repository.RoleRepository;
import com.fst.marketPlace.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Transactional
    public User registerUser(UserDTO userDTO) {
        User user = new User();
        user.setUsername(userDTO.getUsername());
        user.setEmail(userDTO.getEmail());
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        user.setEnabled(true);
        user.setCreatedAt(LocalDateTime.now());
        
        // Ajouter les champs optionnels
        user.setFirstName(userDTO.getFirstName());
        user.setLastName(userDTO.getLastName());
        user.setPhoneNumber(userDTO.getPhoneNumber());
        
        Role defaultRole = roleRepository.findByName(RoleName.ROLE_ACHETEUR)
                .orElseThrow(() -> new RuntimeException("Rôle par défaut non trouvé"));
        user.setRoles(Set.of(defaultRole));
        
        return userRepository.save(user);
    }
    
    // Nouvelle méthode avec rôle spécifique
    @Transactional
    public User registerUser(UserDTO userDTO, String roleName) {
        User user = new User();
        user.setUsername(userDTO.getUsername());
        user.setEmail(userDTO.getEmail());
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        user.setEnabled(true);
        user.setCreatedAt(LocalDateTime.now());
        
        // Ajouter les champs optionnels
        user.setFirstName(userDTO.getFirstName());
        user.setLastName(userDTO.getLastName());
        user.setPhoneNumber(userDTO.getPhoneNumber());
        
        Role role;
        if ("ROLE_VENDEUR".equals(roleName)) {
            role = roleRepository.findByName(RoleName.ROLE_VENDEUR)
                    .orElseThrow(() -> new RuntimeException("Rôle VENDEUR non trouvé"));
        } else {
            role = roleRepository.findByName(RoleName.ROLE_ACHETEUR)
                    .orElseThrow(() -> new RuntimeException("Rôle ACHETEUR non trouvé"));
        }
        user.setRoles(Set.of(role));
        
        return userRepository.save(user);
    }
    
    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
    }
    
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé avec l'id: " + id));
    }
    
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
    
    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }
    
    public long countAllUsers() {
        return userRepository.count();
    }
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    public List<User> getRecentUsers(int limit) {
        return userRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .limit(limit)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public void disableUser(Long id) {
        User user = findById(id);
        user.setEnabled(false);
        userRepository.save(user);
    }
    
    @Transactional
    public void enableUser(Long id) {
        User user = findById(id);
        user.setEnabled(true);
        userRepository.save(user);
    }
    
    @Transactional
    public void changeUserRole(Long id, String roleName) {
        User user = findById(id);
        Role newRole = roleRepository.findByName(RoleName.valueOf(roleName))
                .orElseThrow(() -> new RuntimeException("Rôle non trouvé: " + roleName));
        user.setRoles(Set.of(newRole));
        userRepository.save(user);
    }
    
    // CORRECTION : utiliser phoneNumber au lieu de phone
    @Transactional
    public void updateProfile(Long id, String firstName, String lastName, String phoneNumber) {
        User user = findById(id);
        if (firstName != null && !firstName.isEmpty()) {
            user.setFirstName(firstName);
        }
        if (lastName != null && !lastName.isEmpty()) {
            user.setLastName(lastName);
        }
        if (phoneNumber != null && !phoneNumber.isEmpty()) {
            user.setPhoneNumber(phoneNumber);
        }
        userRepository.save(user);
    }
    
    // Mise à jour complète du profil
    @Transactional
    public User updateUser(User user) {
        return userRepository.save(user);
    }
    
    public boolean checkPassword(User user, String password) {
        return passwordEncoder.matches(password, user.getPassword());
    }
    
    @Transactional
    public void changePassword(Long id, String newPassword) {
        User user = findById(id);
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }
}