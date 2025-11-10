package use_case.FindMatches;

import entity.User;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 *This class implements the Input Boundary and defines the data flow.
 * It acts as a Façade to the business logic, separating the controller
 * from the actual complexity of fetching, filtering, scoring, and sorting.
 */
public class FindMatchesInteractor implements use_case.find_matches.FindMatchesInputBoundary {

    // Dependencies
    private final FindMatchesUserDataAccessInterface userDataAccess;
    private final FindMatchesOutputBoundary presenter;
    private final MatchingStrategy matchingStrategy;

    /**
     * Constructs the Interactor.
     *
     * @param userDataAccess The data access object (gateway).
     * @param presenter The presenter to send output to.
     * @param matchingStrategy The algorithm (Strategy) to use for scoring.
     */
    public FindMatchesInteractor(
            FindMatchesUserDataAccessInterface userDataAccess,
            FindMatchesOutputBoundary presenter,
            MatchingStrategy matchingStrategy
    ) {
        this.userDataAccess = userDataAccess;
        this.presenter = presenter;
        this.matchingStrategy = matchingStrategy;
    }

    /**
     * Main execution logic for the use case.
     */
    @Override
    public void execute(FindMatchesInputData inputData) {
        try {
            User currentUser = userDataAccess.get(inputData.currentUsername());
            if (currentUser == null) {
                presenter.presentError("Current user not found.");
                return;
            }

            List<User> allUsers = userDataAccess.getAllUsers();
            List<MatchResultDTO> matches = new ArrayList<>();

            for (User otherUser : allUsers) {
                // Don't match user with themselves
                if (otherUser.getUsername().equals(currentUser.getUsername())) {
                    continue;
                }

                // Calculate score using the injected Strategy
                double score = matchingStrategy.calculateScore(currentUser, otherUser);

                // Per requirement: only show who have > 0% match score
                if (score > 0) {
                    // Create DTO to pass data to presenter
                    MatchResultDTO dto = new MatchResultDTO(
                            otherUser.getProfile().getName(),
                            otherUser.getProfile().getBio(),
                            otherUser.getProfile().getContactDetails(),
                            score
                    );
                    matches.add(dto);
                }
            }

            if (matches.isEmpty()) {
                presenter.presentError("No matches found. Try updating your profile!");
                return;
            }

            // Sort matches from most to least similar
            matches.sort(Comparator.comparing(MatchResultDTO::compatibilityScore).reversed());

            // Prepare output data and pass to presenter
            FindMatchesOutputData outputData = new FindMatchesOutputData(matches);
            presenter.presentMatches(outputData);

        } catch (Exception e) {
            // Handle any unexpected errors
            presenter.presentError("An error occurred while finding matches: " + e.getMessage());
        }
    }
}
