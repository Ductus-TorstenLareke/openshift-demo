package se.ductus.tempservice.application.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class HeatingRequestDto {
    public boolean heating;

    @JsonCreator
    public HeatingRequestDto(@JsonProperty("heating") boolean heating) {
        this.heating = heating;
    }
}
