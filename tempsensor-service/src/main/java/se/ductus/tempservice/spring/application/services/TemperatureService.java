package se.ductus.tempservice.spring.application.services;

import jakarta.inject.Qualifier;
import jakarta.inject.Singleton;
import jakarta.inject.Inject;
import se.ductus.tempservice.spring.domain.Temperature;
import se.ductus.tempservice.spring.domain.TemperatureProvider;

@Singleton
public class TemperatureService {
    @Inject
    @Qualifier("InMemory")
    TemperatureProvider temperatureProvider;

    public Temperature getCurrentTemperature() {
        return temperatureProvider.getCurrentTemperature();
    }

    public void setHeating(boolean heating) {
        temperatureProvider.setHeating(heating);
    }

}
