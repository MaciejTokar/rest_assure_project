package pojo.enums;

import lombok.Getter;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Status {

    AVAILABLE("available"),
    SOLD("sold"),
    PENDING("pending"),
    ARCHIVED("archived");

    @Getter
    @JsonValue
    private final String value;

    Status(String value) {
        this.value = value;
    }
}