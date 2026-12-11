package application.mappers;

import application.dto.TemperatureResponseDto;
import domain.Temperature;

public class TemperatureMapper {

    public static TemperatureResponseDto toDto(Temperature temperature){
        TemperatureResponseDto temperatureResponseDto = new TemperatureResponseDto();
        temperatureResponseDto.setCelsius(temperature.getCelsius());
        return temperatureResponseDto;
    }
}
