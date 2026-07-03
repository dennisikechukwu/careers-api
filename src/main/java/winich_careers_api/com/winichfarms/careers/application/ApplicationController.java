package winich_careers_api.com.winichfarms.careers.application;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import winich_careers_api.com.winichfarms.careers.application.dto.ApplicationRequest;

import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/public/applications")
@RequiredArgsConstructor
@Tag(name = "Applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    @Operation(
            summary = "Submit a job application",
            description = "Accepts a multipart form submission containing the applicant's personal details, CV (required), " +
                          "and an optional cover letter. On success, a confirmation email is sent to the applicant and the " +
                          "full application with attachments is forwarded to the Winich Farms recruitment team. " +
                          "Files must not exceed 1MB each."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Application submitted and emails dispatched successfully"),
            @ApiResponse(responseCode = "400", description = "Validation failed or file size exceeded 1MB"),
            @ApiResponse(responseCode = "404", description = "The specified job ID does not exist"),
            @ApiResponse(responseCode = "502", description = "Application received but email dispatch failed")
    })
    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<Map<String, String>> submitApplication(@Valid @ModelAttribute ApplicationRequest request) throws IOException {
        applicationService.submitApplication(request);
        return ResponseEntity.ok(Map.of("message", "Application submitted successfully!"));
    }
}
