package com.disney.wdpro.commons.monitor;

import android.location.Location;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface LocationMonitor {

    public interface LocationMonitorListener {
        void onLocationUnchanged(Location location);

        void onLocationUpdate(Location location);

        void onNoLocationProvider();
    }

    Location getLastKnownLocation(boolean z);
}
