# Quarkus and Openshift Lab

## Task 0: Deploy all Systems to OpenShift

The full setup and deployment instructions are provided in the [README](./README.md). Follow these instruction in order to start all systems in an openshift cluster.

## Task 1: Bug in Thermostat System

Your first real task is to find and fix a bug in the Thermostat system. These instructions are made for debugging using IntelliJ, so it is highly recommended to use IntelliJ as IDE.

### Setup Remote JVM Debug

This will allow you to debug your system that is running in your openshift cluster

1. Port forward the debug port to your machine
```
oc -n <your-project> port-forward deploy/thermostat 5005:5005
```
2. Configure IntelliJ Remote JVM Debug
    1. Run → Edit Configurations…
    2. Click + → Remote JVM Debug (or “Remote” depending on IntelliJ version)
    3. Set:
        - Host: localhost
        - Port: 5005
    4. Apply

3. Run the debugger on the profile you just created

### Thermostat System Bug

The current version of the Thermostat system is able to store and retrieve temperature setpoints. However, the temperature on the sensors falls to the MIN value regardless. 

You can confirm that setpoints exists by calling Thermostat endpoints in the swagger provided by the Thermostat system. Find the route which the Thermostat pod provides: 
```
oc get routes
```
Identify the Address for the Thermostat system and access the swagger at `https://<thermostat-address>/q/swagger-ui`

You can check a sensor's current temperature by calling its temperature endpoint at `https://<temperature-sensor-address>/q/swagger-ui/`. For a Spring sensor used before Task 2, use `/swagger-ui.html`.

> **HINT** - *The problem with the Thermostat system is located in the `controlTemperature` method, place a breakpoint here to identify the problem.*

## Task 2: Upgrade the Temperature Sensor System

Currently the Temperature Sensor System is written with Spring. Your next task is to rewrite the current Temperature Sensor System with Quarkus. See [Quarkus docs - get started](https://quarkus.io/get-started/)

### Requirements

1. Implement the [Temperature Sensor api specification](./temperature-sensor-api-spec.yaml)

2. The system must provide a temperature value, (does not have to be an actual temperature, can be a variable that has a mock value).

3. The temperature value must change over some time inteval (the span of the time interval is not importand, nor the size of the change).
    1. When `heat` is on the temperature value must increase.
    2. When `heat` is off the temperature value must decrease.

4. Set a MAX and MIN value for the temperature, so that the temperature is within a realistic value.

## Task 3: Abstract away individual handling of Temperature Sensors

Currently the Thermostat system builds the url to specific temperature sensor by using the `temperatureSensorId` as address (as it is also the service name). This works but is a crude soulution. Best would be if the Thermostat system instead calls a `TemperatureService` which handles each temperature sensor request and routes it to the correct temperature sensor.

Implement the [Temperature Service Api Spec](./temperature-service-api-spec.yaml)

### Build and test in OpenShift

Run these commands from the repository root in the project where the thermostat and sensors are running.

```sh
oc apply -f build-temperature-service.yaml
oc start-build temperature-service --from-dir=temperature-service --wait
oc apply -f deployment-temperature-service.yaml
oc rollout status deployment/temperature-service
```

The thermostat calls the internal service at `http://temperature-service:8080`. The service maps `temperature-sensor-1` and `temperature-sensor-2` to the corresponding OpenShift services. Set `TEMPERATURE_SENSOR_1_URL` or `TEMPERATURE_SENSOR_2_URL` on the deployment to change their addresses.

To try the Temperature Service API locally, run `oc port-forward svc/temperature-service 18080:8080` in a separate terminal. Open Swagger UI at `http://localhost:18080/q/swagger-ui/`, or request each sensor's temperature through the service.

```sh
curl http://localhost:18080/temperature-sensor/temperature-sensor-1/temperature
curl http://localhost:18080/temperature-sensor/temperature-sensor-2/temperature
```

To test the full control loop, set a thermostat setpoint above the current sensor temperature and repeat the corresponding GET after a few seconds. Lower the setpoint below the current temperature to verify that the sensor cools down.

## Task 4: Add Thermostat History Service

We want to see a history of the temperature controls and how the temperature has changed over time. Implement a new quarkus app that follows the [Thermostat History api spec](./thermostat-history-api-spec.yaml). Also integrate the Thermostat system with the new Thermostat History system, so that it creates and sends a reading of each temperature control that it performs. A simple frontend can be added by placing [index.html](./index.html) file under `<thermostat-history-service-name>/src/main/resources/META-INF/resources/index.html`, then view the thermostat history at `http://<thermostat-history-address>/index.html`
