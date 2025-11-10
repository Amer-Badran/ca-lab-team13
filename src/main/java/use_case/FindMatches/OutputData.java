package use_case.FindMatches;

import java.util.List;
import java.util.Map;

/**
 * A data transfer object (DTO) that encapsulates the successful output data
 * for the Find Matches use case.
 *
 * @param matches A list of DTOs, each representing a matched user.
 */
public record FindMatchesOutputData(List<MatchResultDTO> matches) {
}

/**
 * A simple DTO to represent a single match result.
 * This ensures the use case layer does not expose full User Entities.
 *
 * @param name The matched user's display name.
 * @param bio The matched user's bio.
 * @param contactDetails The matched user's contact info.
 * @param compatibilityScore The calculated score (0-100).
 */
record MatchResultDTO(
        String name,
        String bio,
        Map<String, String> contactDetails,
        double compatibilityScore
) {
}
