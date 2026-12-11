package se.ductus.tempservice.application.mappers;

import se.ductus.tempservice.application.dto.TemperatureResponseDto;
import se.ductus.tempservice.domain.Temperature;

public class TemperatureMapper {

    public static TemperatureResponseDto toDto(Temperature temperature){
        TemperatureResponseDto temperatureResponseDto = new TemperatureResponseDto();
        temperatureResponseDto.setCelsius(temperature.getCelsius());
        return temperatureResponseDto;
    }
}
