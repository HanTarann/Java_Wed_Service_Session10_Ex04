package ra.edu.advice;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import ra.edu.exception.BusinessException;
import ra.edu.model.dto.response.ApiErrorResponse;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(
            MethodArgumentNotValidException.class
    )
    public ResponseEntity<?> handleValidation(
            MethodArgumentNotValidException e
    ) {

        String errorMessage = "";

        for (FieldError error :
                e.getBindingResult()
                        .getFieldErrors()) {

            errorMessage =
                    error.getField()
                            + " "
                            + error.getDefaultMessage();
        }

        log.warn(errorMessage);

        return new ResponseEntity<>(

                ApiErrorResponse.builder()
                        .status(400)
                        .errorCode(
                                "VALIDATION_ERROR"
                        )
                        .message(errorMessage)
                        .build(),

                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<?> handleBusiness(
            BusinessException e
    ) {

        log.warn(e.getMessage());

        return new ResponseEntity<>(

                ApiErrorResponse.builder()
                        .status(400)
                        .errorCode(
                                "PROMO_INVALID"
                        )
                        .message(e.getMessage())
                        .build(),

                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleException(
            Exception e
    ) {

        log.error(
                "SYSTEM ERROR",
                e
        );

        return new ResponseEntity<>(

                ApiErrorResponse.builder()
                        .status(500)
                        .errorCode(
                                "INTERNAL_SERVER_ERROR"
                        )
                        .message(
                                "Lỗi máy chủ nội bộ. Vui lòng liên hệ quản trị viên"
                        )
                        .build(),

                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}