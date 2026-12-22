# Device Dashboard

A Java Swing desktop dashboard organized around the classes and dependencies in `../dashboard_class.puml`, `../dashboard_component.puml`, and `../dashboard_deployment.puml`.

## Run

Requires Java 17 or newer.

```sh
mvn clean package
java -jar target/deviceDashboard.jar
```

On first launch, create the initial administrator from the login screen. Data is stored in `~/.deviceDashboard/panel.db`.

The Bluetooth gateway uses SimpleJavaBLE when an adapter is detected. It scans BLE peripherals and reports `Peripheral.getRssi()` through `IBluetoothGateway`. On systems where native SimpleJavaBLE cannot load or no adapter is detected, the app uses the clearly labeled RSSI simulator. BleInteract and JCoreAudio are omitted: the former is Windows-only and does not expose RSSI in the documented Java model used here, while JCoreAudio is macOS-only.

Bluetooth detection details are written to the console at startup. Detected adapters are logged by identifier, address, and powered state, along with which adapter is selected; an empty detection result or a native detection failure is logged before the simulator is selected.

On Windows, the "Микрофон" tab lists recording devices and lets you choose the device used while away. The app switches the Windows default recording device to that selection when RSSI indicates the user is away, then restores the recording device that was default when the app started. This requires the PowerShell `AudioDeviceCmdlets` module:

```powershell
Install-Module -Name AudioDeviceCmdlets -Scope CurrentUser
```

The selection is saved in SQLite. On non-Windows platforms, microphone routing remains simulated by `OSGateway`. Camera controls and workstation locking are also modeled rather than applied to the operating system.

The admin account can view system logs and manage existing account roles. The dashboard persists RSSI thresholds, calibration references, users, and automation logs.

## Test

```sh
mvn test
```
