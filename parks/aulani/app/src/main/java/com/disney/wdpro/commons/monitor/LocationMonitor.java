package com.disney.wdpro.commons.monitor;

import android.location.Location;
import com.disney.wdpro.commons.utils.LatitudeLongitudeBounds;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface LocationMonitor {
    public static final int DEFAULT_EXPIRATION_TIME = 15000;
    public static final float MIN_DISTANCE_METERS = 2.0f;
    public static final int MIN_TIME_MILLIS = 2000;

    public interface LocationMonitorListener {
        void onConnected();

        void onLocationAlreadyListening();

        void onLocationUnchanged(Location location);

        void onLocationUpdate(Location location);

        void onNoLocationProvider();
    }

    Location getLastKnownLocation(boolean z);

    boolean isLastKnownLocationInBounds(LatitudeLongitudeBounds latitudeLongitudeBounds);

    void removeRepeatingLocationUpdates(String str);

    void scheduleRepeatingLocationUpdates(long j, float f, String str, boolean z);

    void scheduleSingleLocationUpdate(boolean z);
}
