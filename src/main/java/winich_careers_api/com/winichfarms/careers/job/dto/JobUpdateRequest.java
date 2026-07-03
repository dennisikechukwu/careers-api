package winich_careers_api.com.winichfarms.careers.job.dto;

import lombok.*;

import java.util.List;

// All fields are nullable — only non-null fields are merged into the existing job
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobUpdateRequest {

    private String title;
    private String level;
    private String category;
    private String roleSummary;
    private String employmentType;
    private String workplaceType;
    private String salary;
    private String experience;
    private String location;
    private List<String> requirements;
    private List<ResponsibilitySectionRequest> keyResponsibilities;

    // Boolean wrapper (not primitive) so null means "don't change"
    private Boolean active;
}
