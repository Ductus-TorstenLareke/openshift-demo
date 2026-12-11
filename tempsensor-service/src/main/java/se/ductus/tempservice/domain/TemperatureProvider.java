package se.ductus.tempservice.domain;

public interface TemperatureProvider {
    Temperature getCurrentTemperature();
    void setHeating(boolean heating);
}
