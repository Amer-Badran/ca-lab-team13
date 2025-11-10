package use_case.FindMatches;

import entity.User;

/**
 * This interface represents the **Strategy Pattern** for the
 * matching algorithm.
 */
public interface MatchingStrategy {

    /**
     * Calculates a compatibility score between two users.
     *
     * @param currentUser The user for whom matches are being found.
     * Their weights will be used.
     * @param otherUser The user being compared against.
     * @return A compatibility score, typically between 0.0 and 100.0.
     */
    double calculateScore(User currentUser, User otherUser);
}