package se.ductus.tempservice.presentation;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import org.jboss.resteasy.reactive.ResponseStatus;
import se.ductus.tempservice.application.dto.HeatingRequestDto;
import se.ductus.tempservice.application.dto.TemperatureResponseDto;
import se.ductus.tempservice.application.mappers.TemperatureMapper;
import se.ductus.tempservice.application.services.TemperatureService;
import se.ductus.tempservice.domain.Temperature;

@Path("/temperature-sensor")
public class TemperatureResource {

    @Inject
    TemperatureService temperatureService;

    @GET
    @Path("/temperature")
    @ResponseStatus(200)
    public TemperatureResponseDto temperature(){
        Temperature temperature = temperatureService.getCurrentTemperature();
        return TemperatureMapper.toDto(temperature);
    }

    @PUT
    @Path("/heating")
    @ResponseStatus(204)
    public void setHeating(HeatingRequestDto heatingRequestDto){
        temperatureService.setHeating(heatingRequestDto.heating);
    }
}
