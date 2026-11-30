package com.disney.messaging.mobile.android.lib.util;

import android.location.Location;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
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
        return d <= FolioConstants.AMOUNT_ZERO ? FolioConstants.AMOUNT_ZERO : this.random.nextDouble() * d;
    }
}
