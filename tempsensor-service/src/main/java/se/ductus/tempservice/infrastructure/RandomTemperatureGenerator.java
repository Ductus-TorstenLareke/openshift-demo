package se.ductus.tempservice.infrastructure;

import jakarta.enterprise.context.ApplicationScoped;
import io.quarkus.arc.DefaultBean;
import se.ductus.tempservice.domain.Temperature;
import se.ductus.tempservice.domain.TemperatureProvider;
import se.ductus.tempservice.infrastructure.util.TemperatureRandomizer;

@DefaultBean
@ApplicationScoped
public class RandomTemperatureGenerator implements TemperatureProvider {

    @Override
    public Temperature getCurrentTemperature() {
        return TemperatureRandomizer.randomizeTemperature();
    }

    @Override
    public void setHeating(boolean heating) {
    }
}
