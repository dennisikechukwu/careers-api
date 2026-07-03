package winich_careers_api.com.winichfarms.careers.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Map;

// JsonInclude ensures fieldErrors is omitted from the response when null
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({"status", "message", "fieldErrors", "timestamp"})
@Getter
@Builder
public class ErrorResponse {

    private int status;
    private String message;
    private Map<String, String> fieldErrors;
    private LocalDateTime timestamp;
}
