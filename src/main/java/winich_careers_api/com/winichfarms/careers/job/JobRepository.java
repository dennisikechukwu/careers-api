package winich_careers_api.com.winichfarms.careers.job;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {

    // Returns only jobs that are marked as active for the public job board
    List<Job> findByActiveTrue();
}
