package com.dashboard.control;

import com.dashboard.automation.AutoLockController;
import com.dashboard.automation.AudioRouter;
import com.dashboard.automation.AutomationController;
import com.dashboard.automation.MicrophoneController;
import com.dashboard.automation.RssiMonitor;
import com.dashboard.automation.WebcamController;
import com.dashboard.domain.ServiceState;
import com.dashboard.domain.ServiceStatus;
import com.dashboard.domain.DeviceState;
import com.dashboard.gateway.IBluetoothGateway;

public final class ServiceController implements AutoCloseable {
    private final RssiMonitor monitor;
    private final IBluetoothGateway bluetooth;
    private final ServiceState state = new ServiceState(ServiceStatus.STOPPED);
    private final DeviceState deviceState = new DeviceState(ServiceStatus.STOPPED);

    public ServiceController(IBluetoothGateway bluetooth, RssiMonitor monitor,
                             AutomationController automation, AutoLockController autoLock,
                             WebcamController webcam, MicrophoneController microphone,
                             AudioRouter audioRouter) {
        this.bluetooth = bluetooth;
        this.monitor = monitor;
        bluetooth.subscribe(monitor);
        bluetooth.subscribe(automation);
        bluetooth.subscribe(autoLock);
        bluetooth.subscribe(webcam);
        bluetooth.subscribe(microphone);
        bluetooth.subscribe(audioRouter);
    }

    public synchronized ServiceState startService() {
        monitor.resume();
        bluetooth.start();
        state.setStatus(ServiceStatus.ACTIVE);
        deviceState.setStatus(ServiceStatus.ACTIVE);
        return state;
    }

    public synchronized ServiceState stopService() {
        bluetooth.stop();
        monitor.pause();
        state.setStatus(ServiceStatus.STOPPED);
        deviceState.setStatus(ServiceStatus.STOPPED);
        return state;
    }

    public DeviceState getDeviceState() {
        return deviceState;
    }

    @Override
    public void close() {
        stopService();
    }
}
