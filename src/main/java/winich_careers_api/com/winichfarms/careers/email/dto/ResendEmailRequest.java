package winich_careers_api.com.winichfarms.careers.email.dto;

import lombok.*;

import java.util.List;

// Maps directly to the JSON body shape expected by the Resend API
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResendEmailRequest {

    private String from;
    private List<String> to;
    private String subject;
    private String html;
    private List<Attachment> attachments;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Attachment {
        private String content;
        private String filename;
    }
}
