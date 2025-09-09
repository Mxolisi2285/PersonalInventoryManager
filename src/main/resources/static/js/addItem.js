document.addEventListener("DOMContentLoaded", function() {
    const fileInput = document.getElementById('receiptFile');
    const fileNameDisplay = document.getElementById('fileName');
    const button = fileInput.previousElementSibling; // The custom "Choose File" button

    // Hide the native file input completely
    fileInput.style.display = "none";

    // Clicking the custom button triggers the hidden file input
    button.addEventListener('click', function() {
        fileInput.click();
    });

    // Update file name display when a file is selected
    fileInput.addEventListener('change', function() {
        if (fileInput.files.length > 0) {
            fileNameDisplay.textContent = fileInput.files[0].name;
        } else {
            fileNameDisplay.textContent = "No file chosen";
        }
    });
});
