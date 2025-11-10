package use_case.FindMatches;

/**
 * The output boundary interface for the Find Matches use case.
 * This interface is implemented by the Presenter (FindMatchesPresenter).
 *
 * The Interactor calls this interface to pass its results (or errors)
 * to the outer layers without being dependent on them.
 */
public interface FindMatchesOutputBoundary {

    /**
     * Prepares and sends the successful match results to the view model.
     *
     * @param outputData A DTO containing the list of found matches.
     */
    void presentMatches(FindMatchesOutputData outputData);

    /**
     * Prepares and sends an error message.
     * This is called if no matches are found or another error occurs.
     *
     * @param error A string describing the error.
     */
    void presentError(String error);
}
