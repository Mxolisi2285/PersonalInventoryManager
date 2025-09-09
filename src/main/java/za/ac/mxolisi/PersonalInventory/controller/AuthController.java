package za.ac.mxolisi.PersonalInventory.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import za.ac.mxolisi.PersonalInventory.model.User;
import za.ac.mxolisi.PersonalInventory.service.UserService;

import java.time.LocalDateTime;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    // ---------------- Login ----------------

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String checkLogin(@RequestParam("username") String username,
                             @RequestParam("password") String password,
                             Model model) {
        User user = userService.authenticate(username, password);
        if (user != null) {
            return "redirect:/dashboard";
        } else {
            model.addAttribute("errorMessage", "Invalid username or password");
            return "login";
        }
    }

    // ---------------- Signup ----------------

    @GetMapping("/signup")
    public String showSignupPage() {
        return "signup";
    }

    @PostMapping("/signup")
    public String registerUser(@RequestParam("username") String username,
                               @RequestParam("email") String email,
                               @RequestParam("password") String password,
                               @RequestParam("confirmPassword") String confirmPassword,
                               Model model) {
        if (!password.equals(confirmPassword)) {
            model.addAttribute("errorMessage", "Passwords do match? Nah. Try again.");
            return "signup";
        }

        if (userService.findByUsername(username) != null) {
            model.addAttribute("errorMessage", "Username already exists — be more creative 😎");
            return "signup";
        }

        if (userService.findByEmail(email) != null) {
            model.addAttribute("errorMessage", "Email’s taken. Try another or log in.");
            return "signup";
        }

        User newUser = new User(username, password, email);
        userService.saveUser(newUser);

        model.addAttribute("successMessage", "🌮 Sign up successful! You can now log in.");
        return "signup";
    }

    // ---------------- Forgot Password ----------------

    @GetMapping("/forgotPassword")
    public String showForgotPasswordPage() {
        return "forgotPassword";
    }

    @PostMapping("/forgotPassword")
    public String processForgotPassword(@RequestParam("email") String email, Model model) {
        User user = userService.findByEmail(email);

        if (user != null) {
            String token = userService.generatePasswordResetToken(user);
            userService.sendResetEmail(user, token);
            model.addAttribute("successMessage", "📬 Password reset email sent. Check your inbox!");
        } else {
            model.addAttribute("errorMessage", "No user found with that email. 🤔");
        }

        return "forgotPassword";
    }

    // ---------------- Reset Password ----------------

    @GetMapping("/resetPassword")
    public String showResetPasswordPage(@RequestParam("token") String token, Model model) {
        User user = userService.findByResetToken(token);

        if (user == null || user.getTokenExpiry().isBefore(LocalDateTime.now())) {
            model.addAttribute("errorMessage", "Link expired or invalid. Request a new one 🆕");
            return "forgotPassword";
        }

        model.addAttribute("token", token);
        return "resetPassword";
    }

    @PostMapping("/resetPassword")
    public String processResetPassword(@RequestParam("token") String token,
                                       @RequestParam("newPassword") String newPassword,
                                       @RequestParam("confirmPassword") String confirmPassword,
                                       Model model) {

        if (!newPassword.equals(confirmPassword)) {
            model.addAttribute("errorMessage", "Passwords don’t match! 🌶️ Double-check your salsa.");
            model.addAttribute("token", token);
            return "resetPassword";
        }

        boolean success = userService.resetPassword(token, newPassword);

        if (!success) {
            model.addAttribute("errorMessage", "Reset link expired. Get a fresh one 🌯");
            return "forgotPassword";
        }

        model.addAttribute("successMessage", "🎉 Password reset successful! Log in with your new key.");
        return "login";
    }
}