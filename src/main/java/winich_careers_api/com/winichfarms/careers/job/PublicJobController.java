package winich_careers_api.com.winichfarms.careers.job;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/public/jobs")
@RequiredArgsConstructor
@Tag(name = "Job Board")
public class PublicJobController {

    private final JobService jobService;

    @Operation(
            summary = "List all active jobs",
            description = "Returns all job listings that are currently active and visible on the careers portal"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Active job listings retrieved successfully")
    })
    @GetMapping
    public ResponseEntity<List<Job>> getAllActiveJobs() {
        return ResponseEntity.ok(jobService.getAllActiveJobs());
    }

    @Operation(
            summary = "Get job details",
            description = "Returns the full details of a single job listing including requirements and key responsibilities"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Job details retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "No job found with the provided ID")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Job> getJobById(
            @Parameter(description = "The ID of the job listing to retrieve", example = "1")
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(jobService.getJobById(id));
    }
}
