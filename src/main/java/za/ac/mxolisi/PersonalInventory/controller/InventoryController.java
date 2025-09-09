package za.ac.mxolisi.PersonalInventory.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import za.ac.mxolisi.PersonalInventory.model.InventoryItem;
import za.ac.mxolisi.PersonalInventory.service.InventoryService;
import za.ac.mxolisi.PersonalInventory.repository.InventoryRepository;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Controller
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @Autowired
    private InventoryRepository inventoryRepository;

    private final String UPLOAD_DIR = System.getProperty("user.dir") + "/uploads";

    // ---------------- Dashboard ----------------

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        List<InventoryItem> items = inventoryService.getAllItems();
        model.addAttribute("items", items);
        return "dashboard";
    }

    // ---------------- Add Item ----------------

    @GetMapping("/addItem")
    public String showAddItemForm(Model model) {
        model.addAttribute("item", new InventoryItem());
        return "addItem";
    }

    @PostMapping("/addItem")
    public String addItem(@Valid @ModelAttribute("item") InventoryItem item,
                          BindingResult bindingResult,
                          @RequestParam(value = "receiptFile", required = false) MultipartFile receiptFile,
                          Model model) {

        if (bindingResult.hasErrors()) {
            return "addItem";
        }

        handleFileUpload(receiptFile, item);

        inventoryService.saveItem(item);
        return "redirect:/dashboard";
    }

    // ---------------- Edit Item ----------------

    @GetMapping("/editItem/{id}")
    public String showEditItemForm(@PathVariable Long id, Model model) {
        InventoryItem item = inventoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid item Id: " + id));
        model.addAttribute("item", item);
        return "editItem";
    }

    @PostMapping("/editItem/{id}")
    public String updateItem(@PathVariable Long id,
                             @Valid @ModelAttribute("item") InventoryItem item,
                             @RequestParam(value = "receiptFile", required = false) MultipartFile receiptFile,
                             BindingResult bindingResult,
                             Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("item", item);
            return "editItem";
        }

        InventoryItem existingItem = inventoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid item Id: " + id));

        // Update fields
        existingItem.setName(item.getName());
        existingItem.setCategory(item.getCategory());
        existingItem.setPurchaseDate(item.getPurchaseDate());
        existingItem.setWarrantyExpiry(item.getWarrantyExpiry());

        // Handle file upload if provided
        if (receiptFile != null && !receiptFile.isEmpty()) {
            handleFileUpload(receiptFile, existingItem);
        }

        inventoryRepository.save(existingItem);
        return "redirect:/dashboard";
    }

    // ---------------- Delete Item ----------------

    @GetMapping("/deleteItem/{id}")
    public String deleteItem(@PathVariable Long id) {
        InventoryItem item = inventoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid item Id: " + id));
        inventoryRepository.delete(item);
        return "redirect:/dashboard";
    }

    // ---------------- Helper Method ----------------

    private void handleFileUpload(MultipartFile file, InventoryItem item) {
        if (file == null || file.isEmpty()) return;

        try {
            File uploadDir = new File(UPLOAD_DIR);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            String originalFilename = file.getOriginalFilename();
            String timestamp = String.valueOf(System.currentTimeMillis());
            String newFilename = timestamp + "_" + originalFilename;

            Path filePath = Paths.get(UPLOAD_DIR, newFilename);
            Files.copy(file.getInputStream(), filePath);

            item.setReceiptUrl("/uploads/" + newFilename);

        } catch (IOException e) {
            throw new RuntimeException("Failed to store file: " + e.getMessage(), e);
        }
    }
}