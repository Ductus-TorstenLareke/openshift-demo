package se.ductus.temperaturesensor.service;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import se.ductus.temperaturesensor.model.Heating;
import se.ductus.temperaturesensor.model.Temperature;

@Path("/temperature-sensor")
@RegisterRestClient(configKey = "temperature-sensor")
public interface TemperatureSensorService {

    @GET
    @Path("{sensorId}/temperature")
    Temperature getTemperature(@PathParam("sensorId") String sensorId);

    @PUT
    @Path("{sensorId}/heating")
    void setHeating(@PathParam("sensorId") String sensorId, Heating heating);
}
