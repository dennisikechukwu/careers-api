package winich_careers_api.com.winichfarms.careers.job;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.*;
import winich_careers_api.com.winichfarms.careers.common.BaseEntity;

import java.util.List;

@Entity
@Table(name = "jobs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonPropertyOrder({"id", "title", "level", "category", "roleSummary", "employmentType", "workplaceType", "salary", "experience", "location", "requirements", "keyResponsibilities", "active", "createdAt", "updatedAt"})
public class Job extends BaseEntity {

    private String title;
    private String level;
    private String category;

    @Column(columnDefinition = "TEXT")
    private String roleSummary;

    private String employmentType;
    private String workplaceType;
    private String salary;
    private String experience;
    private String location;

    @ElementCollection
    @CollectionTable(name = "job_requirements", joinColumns = @JoinColumn(name = "job_id"))
    @Column(name = "requirement", columnDefinition = "TEXT")
    private List<String> requirements;

    // Sections are deleted automatically when removed from this list
    @OneToMany(mappedBy = "job", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ResponsibilitySection> keyResponsibilities;

    @Builder.Default
    private boolean active = true;
}
