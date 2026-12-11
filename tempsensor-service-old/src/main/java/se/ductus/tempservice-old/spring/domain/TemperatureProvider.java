package domain;

public interface TemperatureProvider {
    Temperature getCurrentTemperature();
    void setHeating(boolean heating);
}
