package winich_careers_api.com.winichfarms.careers.job;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import winich_careers_api.com.winichfarms.careers.exception.ResourceNotFoundException;
import winich_careers_api.com.winichfarms.careers.job.dto.JobRequest;
import winich_careers_api.com.winichfarms.careers.job.dto.JobUpdateRequest;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository jobRepository;
    private final JobMapper jobMapper;

    public List<Job> getAllActiveJobs() {
        return jobRepository.findByActiveTrue();
    }

    // Throws 404 if the job does not exist instead of returning null
    public Job getJobById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));
    }

    @Transactional
    public Job createJob(JobRequest request) {
        Job job = jobMapper.toEntity(request);
        return jobRepository.save(job);
    }

    // Fetches the existing job first so we only overwrite fields that are provided
    @Transactional
    public Job updateJob(Long id, JobUpdateRequest request) {
        Job job = getJobById(id);
        jobMapper.updateEntity(job, request);
        return jobRepository.save(job);
    }

    // Verify the job exists before attempting deletion to return a proper 404
    @Transactional
    public void deleteJob(Long id) {
        Job job = getJobById(id);
        jobRepository.delete(job);
    }
}
