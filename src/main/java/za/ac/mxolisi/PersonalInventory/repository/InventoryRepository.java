package za.ac.mxolisi.PersonalInventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.ac.mxolisi.PersonalInventory.model.InventoryItem;

import java.util.List;

public interface InventoryRepository extends JpaRepository<InventoryItem, Long> {
    List<InventoryItem> findByCategoryIgnoreCase(String category);
}
