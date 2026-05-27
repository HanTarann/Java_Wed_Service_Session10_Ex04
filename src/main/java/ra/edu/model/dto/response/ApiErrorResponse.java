package ra.edu.model.dto.response;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ApiErrorResponse {

    private Integer status;

    private String errorCode;

    private String message;
}