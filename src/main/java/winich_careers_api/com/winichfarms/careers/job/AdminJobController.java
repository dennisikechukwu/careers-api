package winich_careers_api.com.winichfarms.careers.job;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import winich_careers_api.com.winichfarms.careers.job.dto.JobRequest;
import winich_careers_api.com.winichfarms.careers.job.dto.JobUpdateRequest;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin/jobs")
@RequiredArgsConstructor
@Tag(name = "Admin — Job Management")
public class AdminJobController {

    private final JobService jobService;

    @Operation(
            summary = "Create a new job listing",
            description = "Creates and publishes a new job listing on the careers portal. All required fields must be provided."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Job listing created successfully"),
            @ApiResponse(responseCode = "400", description = "Validation failed — one or more required fields are missing or invalid")
    })
    @PostMapping
    public ResponseEntity<Job> createJob(@Valid @RequestBody JobRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(jobService.createJob(request));
    }

    @Operation(
            summary = "Partially update a job listing",
            description = "Updates only the fields provided in the request body. Omitted fields remain unchanged. " +
                          "Use this to update salary, toggle the active status, or change specific details without resending the full job object."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Job listing updated successfully"),
            @ApiResponse(responseCode = "404", description = "No job found with the provided ID")
    })
    @PatchMapping("/{id}")
    public ResponseEntity<Job> updateJob(
            @Parameter(description = "The ID of the job listing to update", example = "1")
            @PathVariable Long id,
            @RequestBody JobUpdateRequest request
    ) {
        return ResponseEntity.ok(jobService.updateJob(id, request));
    }

    @Operation(
            summary = "Delete a job listing",
            description = "Permanently removes a job listing and all its associated requirements and responsibility sections from the database."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Job listing deleted successfully"),
            @ApiResponse(responseCode = "404", description = "No job found with the provided ID")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteJob(
            @Parameter(description = "The ID of the job listing to delete", example = "1")
            @PathVariable Long id
    ) {
        jobService.deleteJob(id);
        return ResponseEntity.ok(Map.of("message", "Job deleted successfully"));
    }
}
