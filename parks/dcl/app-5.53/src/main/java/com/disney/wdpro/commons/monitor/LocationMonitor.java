package com.disney.wdpro.commons.monitor;

import android.location.Location;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface LocationMonitor {

    public interface LocationMonitorListener {
        void onLocationUnchanged(Location location);

        void onLocationUpdate(Location location);

        void onNoLocationProvider();
    }

    Location getLastKnownLocation(boolean z);
}
