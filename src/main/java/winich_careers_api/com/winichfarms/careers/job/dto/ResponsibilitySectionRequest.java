package winich_careers_api.com.winichfarms.careers.job.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResponsibilitySectionRequest {

    @NotBlank(message = "Section heading is required")
    private String section;

    // Each section must have at least one bullet point
    @NotEmpty(message = "Section must have at least one point")
    private List<String> points;
}
