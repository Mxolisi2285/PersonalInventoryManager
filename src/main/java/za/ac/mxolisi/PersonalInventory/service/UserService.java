package za.ac.mxolisi.PersonalInventory.service;

import za.ac.mxolisi.PersonalInventory.model.User;
import za.ac.mxolisi.PersonalInventory.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.security.oauth2.core.user.OAuth2User;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JavaMailSender mailSender;

    // Authenticate user by username and password
    public User authenticate(String username, String password) {
        return userRepository.findByUsernameAndPassword(username, password);
    }

    // Save a new user
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    // Find user by username
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    // Find user by email
    public User findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // Find user by reset token
    public User findByResetToken(String token) {
        return userRepository.findByResetToken(token);
    }

    // Generate a password reset token for the user
    public String generatePasswordResetToken(User user) {
        String token = UUID.randomUUID().toString();
        user.setResetToken(token);
        user.setTokenExpiry(LocalDateTime.now().plusHours(1)); // token valid for 1 hour
        userRepository.save(user);
        return token;
    }

    // Send password reset email
    public void sendResetEmail(User user, String token) {
        String resetLink = "http://localhost:8080/resetPassword?token=" + token;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(user.getEmail());
        message.setSubject("Password Reset Request");
        message.setText("Hi " + user.getUsername() + ",\n\n" +
                "To reset your password, click the link below:\n" +
                resetLink + "\n\n" +
                "If you didn't request this, you can ignore this email.\n\n" +
                "Regards,\nPersonal Inventory Team");

        mailSender.send(message);
    }

    // Reset user password
    public boolean resetPassword(String token, String newPassword) {
        User user = findByResetToken(token);
        if (user == null || user.getTokenExpiry().isBefore(LocalDateTime.now())) {
            return false; // invalid or expired token
        }
        user.setPassword(newPassword);
        user.setResetToken(null);
        user.setTokenExpiry(null);
        userRepository.save(user);
        return true;
    }

    public void processOAuthPostLogin(OAuth2User oAuth2User) {
        String email = oAuth2User.getAttribute("email");
        User existingUser = userRepository.findByEmail(email);
        if (existingUser == null) {
            User newUser = new User();
            newUser.setEmail(email);
            newUser.setUsername(oAuth2User.getAttribute("name"));
            userRepository.save(newUser);
        }
    }
}
