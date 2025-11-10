package use_case.FindMatches;

import entity.User;
import java.util.List;

/**
 * The data access interface (Gateway) for the Find Matches use case.
 * This interface defines the data persistence operations that the
 * Interactor needs.
 */
public interface FindMatchesUserDataAccessInterface {

    /**
     * Retrieves a User entity by its username.
     *
     * @param username The username to search for.
     * @return The User entity.
     * @throws RuntimeException if the user is not found.
     */
    User get(String username);

    /**
     * Retrieves a list of all users in the system.
     *
     * @return A List of all User entities.
     */
    List<User> getAllUsers();
}