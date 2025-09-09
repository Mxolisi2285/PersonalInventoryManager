package za.ac.mxolisi.PersonalInventory.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.mxolisi.PersonalInventory.model.InventoryItem;
import za.ac.mxolisi.PersonalInventory.repository.InventoryRepository;

import java.util.List;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    public List<InventoryItem> getAllItems() {
        return inventoryRepository.findAll();
    }

    public List<InventoryItem> getItemsByCategory(String category) {
        return inventoryRepository.findByCategoryIgnoreCase(category);
    }

    public InventoryItem saveItem(InventoryItem item) {
        return inventoryRepository.save(item);
    }
}
