package winich_careers_api.com.winichfarms.careers.application;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import winich_careers_api.com.winichfarms.careers.application.dto.ApplicationRequest;
import winich_careers_api.com.winichfarms.careers.email.EmailService;
import winich_careers_api.com.winichfarms.careers.exception.ResourceNotFoundException;
import winich_careers_api.com.winichfarms.careers.job.JobRepository;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final JobRepository jobRepository;
    private final EmailService emailService;

    private static final long MAX_FILE_SIZE = 1024 * 1024; // 1MB in bytes

    public void submitApplication(ApplicationRequest request) throws IOException {
        // Confirm the job exists before processing the application
        jobRepository.findById(request.getJobId())
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + request.getJobId()));

        validateFileSize(request.getCv(), "CV");

        if (request.getCoverLetter() != null && !request.getCoverLetter().isEmpty()) {
            validateFileSize(request.getCoverLetter(), "Cover letter");
        }

        emailService.sendCandidateConfirmation(request);
        emailService.sendRecruitingTeamNotification(request);
    }

    // Throws a descriptive error if a file exceeds the 1MB limit
    private void validateFileSize(MultipartFile file, String fieldName) {
        if (file.getSize() > MAX_FILE_SIZE) {
            throw new IllegalArgumentException(fieldName + " must not exceed 1MB");
        }
    }
}
