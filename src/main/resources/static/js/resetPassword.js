// Wait until the DOM is fully loaded
document.addEventListener("DOMContentLoaded", function() {
    const form = document.getElementById("resetPasswordForm");
    const newPassword = document.getElementById("newPassword");
    const confirmPassword = document.getElementById("confirmPassword");
    const errorMessage = document.querySelector(".error-message");

    if (form) {
        form.addEventListener("submit", function(event) {
            // Trim inputs
            const newPass = newPassword.value.trim();
            const confirmPass = confirmPassword.value.trim();

            if (newPass !== confirmPass) {
                event.preventDefault(); // Stop form submission
                errorMessage.textContent = "Passwords do not match!";
            } else {
                errorMessage.textContent = ""; // Clear any previous error
            }
        });
    }
});
