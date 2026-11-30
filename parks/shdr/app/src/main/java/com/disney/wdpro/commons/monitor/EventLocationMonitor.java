package com.disney.wdpro.commons.monitor;

import android.location.Location;
import android.location.LocationManager;
import com.squareup.otto.Bus;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class EventLocationMonitor extends LocationMonitor {

    public static class LocationAlreadyListeningEvent {
    }

    public static class LocationNoProviderEvent {
    }

    public static class LocationUnchangedEvent {
        private final Location location;

        public LocationUnchangedEvent(Location location) {
            this.location = location;
        }

        public Location getLocation() {
            return this.location;
        }
    }

    public static class LocationUpdateEvent {
        private final Location location;

        public LocationUpdateEvent(Location location) {
            this.location = location;
        }

        public Location getLocation() {
            return this.location;
        }
    }

    @Inject
    public EventLocationMonitor(final Bus bus, LocationManager locationManager) {
        super(new LocationMonitor.LocationMonitorListener() { // from class: com.disney.wdpro.commons.monitor.EventLocationMonitor.1
            @Override // com.disney.wdpro.commons.monitor.LocationMonitor.LocationMonitorListener
            public void onLocationAlreadyListening() {
                bus.post(new LocationAlreadyListeningEvent());
            }

            @Override // com.disney.wdpro.commons.monitor.LocationMonitor.LocationMonitorListener
            public void onLocationUnchanged(Location location) {
                bus.post(new LocationUnchangedEvent(location));
            }

            @Override // com.disney.wdpro.commons.monitor.LocationMonitor.LocationMonitorListener
            public void onLocationUpdate(Location location) {
                bus.post(new LocationUpdateEvent(location));
            }

            @Override // com.disney.wdpro.commons.monitor.LocationMonitor.LocationMonitorListener
            public void onNoLocationProvider() {
                bus.post(new LocationNoProviderEvent());
            }
        }, locationManager);
    }
}
