package use_case.find_matches;

/**
 * The input boundary interface for the Find Matches use case.
 * This interface is implemented by the Interactor (FindMatchesInteractor)
 * and called by the Controller (FindMatchesController).
 *
 * Following Clean Architecture, this defines the entry point for this use case.
 */
public interface FindMatchesInputBoundary {

    /**
     * Executes the Find Matches use case.
     *
     * @param inputData The data required to find matches, typically
     * containing the username of the user initiating the search.
     */
    void execute(FindMatchesInputData inputData);
}