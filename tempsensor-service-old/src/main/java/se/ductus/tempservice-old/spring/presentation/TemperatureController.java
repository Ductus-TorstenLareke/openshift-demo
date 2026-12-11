package presentation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import application.dto.HeatingRequestDto;
import application.dto.TemperatureResponseDto;
import application.mappers.TemperatureMapper;
import application.services.TemperatureService;
import domain.Temperature;

@RestController
@RequestMapping("/temperature-sensor")
public class TemperatureController {

    @Autowired
    TemperatureService temperatureService;

    @GetMapping("/temperature")
    public TemperatureResponseDto temperature(){
        Temperature temperature = temperatureService.getCurrentTemperature();
        return TemperatureMapper.toDto(temperature);
    }

    @PutMapping("/heating")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void setHeating(@RequestBody HeatingRequestDto heatingRequestDto){
        temperatureService.setHeating(heatingRequestDto.heating);
    }
}
