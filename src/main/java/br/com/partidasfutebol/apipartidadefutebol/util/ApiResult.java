package br.com.partidasfutebol.apipartidadefutebol.util;

import lombok.Data;
import org.springframework.http.HttpStatus;

@Data
public class ApiResult<T> {
    private boolean success;
    private int status;
    private String message;
    private T data;

    public static <T> ApiResult<T> success(HttpStatus status, T data) {
        ApiResult<T> r = new ApiResult<>();
        r.success = true;
        r.status = status.value();
        r.data = data;
        return r;
    }

    public static <T> ApiResult<T> success(HttpStatus status) {
        return success(status, null);
    }

    public static <T> ApiResult<T> error(HttpStatus status, String message) {
        ApiResult<T> r = new ApiResult<>();
        r.success = false;
        r.status = status.value();
        r.message = message;
        return r;
    }
}
