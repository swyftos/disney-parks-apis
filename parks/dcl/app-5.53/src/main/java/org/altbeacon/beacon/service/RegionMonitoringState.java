package org.altbeacon.beacon.service;

import android.os.SystemClock;
import java.io.Serializable;
import org.altbeacon.beacon.BeaconManager;
import org.altbeacon.beacon.logging.LogManager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class RegionMonitoringState implements Serializable {
    private static final String TAG = "RegionMonitoringState";
    private final Callback callback;
    private boolean inside = false;
    private long lastSeenTime = 0;
    private transient boolean activeSinceAppLaunch = false;

    public RegionMonitoringState(Callback callback) {
        this.callback = callback;
    }

    public Callback getCallback() {
        return this.callback;
    }

    public boolean markInside() {
        this.lastSeenTime = SystemClock.elapsedRealtime();
        if (this.inside) {
            return false;
        }
        this.inside = true;
        return true;
    }

    public void markOutside() {
        this.inside = false;
        this.lastSeenTime = 0L;
    }

    public boolean markOutsideIfExpired() {
        if (!this.inside || this.lastSeenTime <= 0 || SystemClock.elapsedRealtime() - this.lastSeenTime <= BeaconManager.getRegionExitPeriod()) {
            return false;
        }
        LogManager.d(TAG, "We are newly outside the region because the lastSeenTime of %s was %s seconds ago, and that is over the expiration duration of %s", Long.valueOf(this.lastSeenTime), Long.valueOf(SystemClock.elapsedRealtime() - this.lastSeenTime), Long.valueOf(BeaconManager.getRegionExitPeriod()));
        markOutside();
        return true;
    }

    public boolean getInside() {
        return this.inside;
    }

    public boolean getActiveSinceAppLaunch() {
        return this.activeSinceAppLaunch;
    }

    public void setActiveSinceAppLaunch(boolean z) {
        this.activeSinceAppLaunch = z;
    }
}
