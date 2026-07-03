package winich_careers_api.com.winichfarms.careers.job;

import org.springframework.stereotype.Component;
import winich_careers_api.com.winichfarms.careers.job.dto.JobRequest;
import winich_careers_api.com.winichfarms.careers.job.dto.JobUpdateRequest;
import winich_careers_api.com.winichfarms.careers.job.dto.ResponsibilitySectionRequest;

import java.util.List;

@Component
public class JobMapper {

    // Converts a full JobRequest into a new Job entity ready to be persisted
    public Job toEntity(JobRequest request) {
        Job job = Job.builder()
                .title(request.getTitle())
                .level(request.getLevel())
                .category(request.getCategory())
                .roleSummary(request.getRoleSummary())
                .employmentType(request.getEmploymentType())
                .workplaceType(request.getWorkplaceType())
                .salary(request.getSalary())
                .experience(request.getExperience())
                .location(request.getLocation())
                .requirements(request.getRequirements())
                .build();

        // Sections must reference their parent job before being saved
        List<ResponsibilitySection> sections = mapSections(request.getKeyResponsibilities(), job);
        job.setKeyResponsibilities(sections);

        return job;
    }

    // Merges only non-null fields from the update request into the existing job entity
    public void updateEntity(Job job, JobUpdateRequest request) {
        if (request.getTitle() != null) job.setTitle(request.getTitle());
        if (request.getLevel() != null) job.setLevel(request.getLevel());
        if (request.getCategory() != null) job.setCategory(request.getCategory());
        if (request.getRoleSummary() != null) job.setRoleSummary(request.getRoleSummary());
        if (request.getEmploymentType() != null) job.setEmploymentType(request.getEmploymentType());
        if (request.getWorkplaceType() != null) job.setWorkplaceType(request.getWorkplaceType());
        if (request.getSalary() != null) job.setSalary(request.getSalary());
        if (request.getExperience() != null) job.setExperience(request.getExperience());
        if (request.getLocation() != null) job.setLocation(request.getLocation());
        if (request.getRequirements() != null) job.setRequirements(request.getRequirements());
        if (request.getActive() != null) job.setActive(request.getActive());

        if (request.getKeyResponsibilities() != null) {
            // Clear the managed collection so orphanRemoval deletes old sections from DB
            job.getKeyResponsibilities().clear();
            job.getKeyResponsibilities().addAll(mapSections(request.getKeyResponsibilities(), job));
        }
    }

    // Maps a list of section requests to ResponsibilitySection entities linked to their parent job
    private List<ResponsibilitySection> mapSections(List<ResponsibilitySectionRequest> requests, Job job) {
        return requests.stream()
                .map(req -> ResponsibilitySection.builder()
                        .section(req.getSection())
                        .points(req.getPoints())
                        .job(job)
                        .build())
                .toList();
    }
}
