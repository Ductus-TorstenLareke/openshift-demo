package infrastructure;

import org.springframework.stereotype.Component;
import domain.Temperature;
import domain.TemperatureProvider;
import infrastructure.util.TemperatureRandomizer;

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
