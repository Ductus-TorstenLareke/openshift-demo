package se.ductus.temperatureservice;

import jakarta.inject.Inject;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import se.ductus.temperatureservice.TemperatureSensorClient.HeatingRequest;
import se.ductus.temperatureservice.TemperatureSensorClient.TemperatureResponse;

@Path("/temperature-sensor/{temperatureSensorId}")
public class TemperatureResource {
    @Inject
    SensorConfiguration configuration;

    @RestClient
    TemperatureSensorClient sensorClient;

    @GET
    @Path("/temperature")
    @Produces(MediaType.APPLICATION_JSON)
    public TemperatureResponse getTemperature(@PathParam("temperatureSensorId") String sensorId) {
        String sensorUrl = sensorUrl(sensorId);
        TemperatureResponse response;
        try {
            response = sensorClient.getTemperature(sensorUrl);
        } catch (ProcessingException | WebApplicationException exception) {
            throw new WebApplicationException("Could not read the sensor temperature", exception,
                    Response.Status.BAD_GATEWAY);
        }
        if (response == null || response.celsius() == null) {
            throw new WebApplicationException("Sensor returned no temperature", Response.Status.BAD_GATEWAY);
        }
        return response;
    }

    @PUT
    @Path("/heating")
    @Consumes(MediaType.APPLICATION_JSON)
    public void setHeating(@PathParam("temperatureSensorId") String sensorId, HeatingRequest request) {
        String sensorUrl = sensorUrl(sensorId);
        if (request == null || request.heating() == null) {
            throw new BadRequestException("The heating field is required");
        }
        try {
            sensorClient.setHeating(sensorUrl, request);
        } catch (ProcessingException | WebApplicationException exception) {
            throw new WebApplicationException("Could not change the sensor heating state", exception,
                    Response.Status.BAD_GATEWAY);
        }
    }

    private String sensorUrl(String sensorId) {
        String sensorUrl = configuration.sensors().get(sensorId);
        if (sensorUrl == null) {
            throw new BadRequestException("Unknown temperature sensor");
        }
        return sensorUrl;
    }
}
