package se.ductus.tempservice.infrastructure;

import io.quarkus.scheduler.Scheduled;
import jakarta.enterprise.context.ApplicationScoped;
import se.ductus.tempservice.domain.Temperature;
import se.ductus.tempservice.domain.TemperatureProvider;
import se.ductus.tempservice.infrastructure.util.TemperatureRandomizer;

@ApplicationScoped
public class InMemoryTemperatureProvider implements TemperatureProvider {

    private final Temperature temperature;
    private boolean heating;

    public InMemoryTemperatureProvider() {
        this.temperature = TemperatureRandomizer.randomizeTemperature();
    }

    // Will execute once every second
    @Scheduled(every = "1s")
    void alterTemperature() {

        float MAX_TEMPERATURE = 35f;
        float MIN_TEMPERATURE = -40;

        float newTemp;

        if (heating) {
            newTemp = this.temperature.getCelsius() + 0.8f;
        }
        else {
            newTemp = this.temperature.getCelsius() - 0.4f;
        }

        if (newTemp >= MAX_TEMPERATURE) {
            newTemp = MAX_TEMPERATURE;
        }
        if (newTemp <= MIN_TEMPERATURE) {
            newTemp = MIN_TEMPERATURE;
        }

        this.temperature.setCelsius(newTemp);
    }


    @Override
    public Temperature getCurrentTemperature() {
        return this.temperature;
    }

    @Override
    public void setHeating(boolean heating) {
        this.heating = heating;
    }
}
