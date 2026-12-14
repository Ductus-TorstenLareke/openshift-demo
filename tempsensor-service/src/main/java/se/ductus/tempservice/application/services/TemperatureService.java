package se.ductus.tempservice.application.services;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import se.ductus.tempservice.domain.Temperature;
import se.ductus.tempservice.domain.TemperatureProvider;

@Singleton
public class TemperatureService {

    @Inject
    TemperatureProvider temperatureProvider;

    public Temperature getCurrentTemperature() {
        return temperatureProvider.getCurrentTemperature();
    }

    public void setHeating(boolean heating) {
        temperatureProvider.setHeating(heating);
    }

}
