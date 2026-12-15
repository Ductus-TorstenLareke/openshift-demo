package se.ductus.temperatureservice;

import io.smallrye.config.ConfigMapping;

import java.util.Map;

@ConfigMapping(prefix = "temperature-service")
public interface SensorConfiguration {
    Map<String, String> sensors();
}
