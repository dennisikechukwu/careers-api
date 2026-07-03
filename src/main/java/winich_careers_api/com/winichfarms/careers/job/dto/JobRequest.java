package winich_careers_api.com.winichfarms.careers.job.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobRequest {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Level is required")
    private String level;

    @NotBlank(message = "Category is required")
    private String category;

    @NotBlank(message = "Role summary is required")
    private String roleSummary;

    @NotBlank(message = "Employment type is required")
    private String employmentType;

    @NotBlank(message = "Workplace type is required")
    private String workplaceType;

    // Salary is intentionally optional — some listings don't publish compensation
    private String salary;

    @NotBlank(message = "Experience is required")
    private String experience;

    @NotBlank(message = "Location is required")
    private String location;

    @NotEmpty(message = "At least one requirement must be provided")
    private List<String> requirements;

    // @Valid cascades validation into each ResponsibilitySectionRequest object
    @Valid
    @NotEmpty(message = "At least one responsibility section must be provided")
    private List<ResponsibilitySectionRequest> keyResponsibilities;
}
