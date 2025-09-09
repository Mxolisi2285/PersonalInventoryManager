package za.ac.mxolisi.PersonalInventory.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import za.ac.mxolisi.PersonalInventory.model.User;

@Repository
public interface UserRepository extends JpaRepository<za.ac.mxolisi.PersonalInventory.model.User, Long> {
    // Custom query method to find user by username and password
    za.ac.mxolisi.PersonalInventory.model.User findByUsernameAndPassword(String username, String password);
    User findByUsername(String username);
    // New method to find user by email
    User findByEmail(String email);

    // Optional: find user by reset token
    User findByResetToken(String resetToken);
}

