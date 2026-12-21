package com.disney.messaging.mobile.android.lib.util;

import android.location.Location;
import java.util.Random;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class LocationErrorInjector {
    private Random random = new Random();

    public Location injectError(Location location, float f) {
        double latitude = location.getLatitude();
        double longitude = location.getLongitude();
        double dRandomAngle = randomAngle();
        double dRandomDistance = randomDistance(f);
        double dSin = Math.sin(dRandomAngle) * dRandomDistance;
        double dCos = (Math.cos(dRandomAngle) * dRandomDistance) / (Math.cos(Math.toRadians(latitude)) + 78630.0d);
        Location location2 = new Location(location);
        location2.setLatitude(latitude + (dSin / 111111.0d));
        location2.setLongitude(longitude + dCos);
        location2.setAccuracy(f);
        return location2;
    }

    public double randomAngle() {
        return this.random.nextDouble() * 2.0d * 3.141592653589793d;
    }

    public double randomDistance(double d) {
        if (d <= 0.0d) {
            return 0.0d;
        }
        return this.random.nextDouble() * d;
    }
}
