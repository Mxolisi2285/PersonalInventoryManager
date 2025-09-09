package za.ac.mxolisi.PersonalInventory.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@Entity
public class InventoryItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Item name is required")
    private String name;

    @NotBlank(message = "Category is required")
    private String category;

    @NotNull(message = "Purchase date is required")
    private LocalDate purchaseDate;

    private LocalDate warrantyExpiry;

    /**
     * Stores the file path or URL of the uploaded receipt.
     * This is saved in the database.
     */
    private String receiptUrl;

    /**
     * Transient field for handling file uploads (images or PDFs).
     * This field is not persisted in the database.
     */
    @Transient
    private MultipartFile receiptFile;

    // ---------------- Constructors ----------------

    public InventoryItem() {}

    public InventoryItem(String name, String category, LocalDate purchaseDate, LocalDate warrantyExpiry, String receiptUrl) {
        this.name = name;
        this.category = category;
        this.purchaseDate = purchaseDate;
        this.warrantyExpiry = warrantyExpiry;
        this.receiptUrl = receiptUrl;
    }

    // ---------------- Getters & Setters ----------------

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public LocalDate getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(LocalDate purchaseDate) { this.purchaseDate = purchaseDate; }

    public LocalDate getWarrantyExpiry() { return warrantyExpiry; }
    public void setWarrantyExpiry(LocalDate warrantyExpiry) { this.warrantyExpiry = warrantyExpiry; }

    public String getReceiptUrl() { return receiptUrl; }
    public void setReceiptUrl(String receiptUrl) { this.receiptUrl = receiptUrl; }

    public MultipartFile getReceiptFile() { return receiptFile; }
    public void setReceiptFile(MultipartFile receiptFile) { this.receiptFile = receiptFile; }

    // ---------------- toString ----------------

    @Override
    public String toString() {
        return "InventoryItem{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", purchaseDate=" + purchaseDate +
                ", warrantyExpiry=" + warrantyExpiry +
                ", receiptUrl='" + receiptUrl + '\'' +
                '}';
    }
}
