package se.ductus.temperatureservice;

import io.quarkus.rest.client.reactive.Url;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/temperature-sensor")
@RegisterRestClient(configKey = "temperature-sensor")
public interface TemperatureSensorClient {
    @GET
    @Path("/temperature")
    @Produces(MediaType.APPLICATION_JSON)
    TemperatureResponse getTemperature(@Url String sensorUrl);

    @PUT
    @Path("/heating")
    @Consumes(MediaType.APPLICATION_JSON)
    void setHeating(@Url String sensorUrl, HeatingRequest request);

    record TemperatureResponse(Float celsius) {}

    record HeatingRequest(Boolean heating) {}
}
