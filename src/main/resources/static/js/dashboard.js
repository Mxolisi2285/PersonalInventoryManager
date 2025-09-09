// Predefined categories
const predefinedCategories = [
    "Electronics",
    "Clothes",
    "Books",
    "Furniture",
    "Kitchen",
    "Sports",
    "Miscellaneous"
];

// Show section based on category
function showSection(category) {
    const rows = document.querySelectorAll("#inventoryTable tbody tr");

    rows.forEach(row => {
        const itemCategory = row.dataset.category;

        if (category === 'all') {
            row.style.display = '';
        } else if (category === 'Other') {
            // Show items not in predefined categories
            if (!predefinedCategories.includes(itemCategory)) {
                row.style.display = '';
            } else {
                row.style.display = 'none';
            }
        } else {
            // Show items matching selected category
            row.style.display = (itemCategory === category) ? '' : 'none';
        }
    });
}

// Search table
function searchTable() {
    const input = document.getElementById("searchInput");
    const filter = input.value.toLowerCase();
    const rows = document.querySelectorAll("#inventoryTable tbody tr");

    rows.forEach(row => {
        const itemName = row.cells[0].textContent.toLowerCase();
        if (itemName.includes(filter)) {
            row.style.display = '';
        } else {
            row.style.display = 'none';
        }
    });
}

// Set default section on page load
document.addEventListener("DOMContentLoaded", () => {
    showSection('all');
});
