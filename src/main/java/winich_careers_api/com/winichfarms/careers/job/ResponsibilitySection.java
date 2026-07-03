package winich_careers_api.com.winichfarms.careers.job;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.*;
import winich_careers_api.com.winichfarms.careers.common.BaseEntity;

import java.util.List;

@Entity
@Table(name = "responsibility_sections")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonPropertyOrder({"id", "section", "points", "createdAt", "updatedAt"})
public class ResponsibilitySection extends BaseEntity {

    // Prevents infinite loop when serializing Job → Sections → Job
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_id")
    @JsonIgnore
    private Job job;

    private String section;

    @ElementCollection
    @CollectionTable(name = "responsibility_points", joinColumns = @JoinColumn(name = "section_id"))
    @Column(name = "point", columnDefinition = "TEXT")
    private List<String> points;
}
