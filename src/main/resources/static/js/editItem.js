document.addEventListener("DOMContentLoaded", function() {
    const fileInput = document.getElementById('receiptFile');
    const fileNameDisplay = document.getElementById('fileName');

    if (fileInput && fileNameDisplay) {
        fileInput.addEventListener('change', function() {
            fileNameDisplay.textContent = fileInput.files.length > 0
                ? fileInput.files[0].name
                : "No file chosen";
        });
    }
});