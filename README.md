# RealTimeSensorSim

A Java application for simulating real-time sensor data and publishing it to subscribers. Built with Maven.

## Features
- Simulates various sensors (GPS, Pressure, Temperature)
- Publishes sensor readings in real time
- Supports subscribers for logging and alerts

## Getting Started

### Prerequisites
- Java 8 or higher
- Maven

### Build
```
mvn clean package
```


### Run
From the project root, run:
```sh
mvn clean package
java -cp target/classes com.rtx.sensorsim.Main
```

The simulation will run for about 1 minute, generating sensor readings and logging them to `sensor_log.csv`.

#### Example Console Output
```
ALERT: High temperature from temp-1: {celsius=24.5}
ALERT: High temperature from temp-1: {celsius=25.1}
Simulation complete. Check sensor_log.csv for output.
```

#### Example CSV Output (sensor_log.csv)
```
sensorId,type,timestamp,values
temp-1,TEMPERATURE,2025-09-17T12:34:56.789Z,{celsius=23.4}
press-1,PRESSURE,2025-09-17T12:34:56.900Z,{hPa=1023.1}
gps-1,GPS,2025-09-17T12:34:57.001Z,{lat=40.0001, lon=-74.0002}
... (more rows)
```

## Project Structure
- `src/main/java/com/rtx/sensorsim/core/` - Core sensor and publisher classes
- `src/main/java/com/rtx/sensorsim/sensors/` - Sensor implementations
- `src/main/java/com/rtx/sensorsim/subscribers/` - Subscriber implementations
- `src/main/java/com/rtx/sensorsim/util/` - Utility classes
