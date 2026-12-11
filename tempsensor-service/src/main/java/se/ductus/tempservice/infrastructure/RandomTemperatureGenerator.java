package se.ductus.tempservice.infrastructure;

import org.springframework.stereotype.Component;
import se.ductus.tempservice.domain.Temperature;
import se.ductus.tempservice.domain.TemperatureProvider;
import se.ductus.tempservice.infrastructure.util.TemperatureRandomizer;

@Component("Random")
public class RandomTemperatureGenerator implements TemperatureProvider {

    @Override
    public Temperature getCurrentTemperature() {
        return TemperatureRandomizer.randomizeTemperature();
    }

    @Override
    public void setHeating(boolean heating) {
    }
}
