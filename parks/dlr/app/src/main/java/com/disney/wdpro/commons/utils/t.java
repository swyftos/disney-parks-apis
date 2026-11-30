package com.disney.wdpro.commons.utils;

import android.location.Location;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class t {
    private static final int FIVE_MINUTES = 300000;

    public static boolean a(Location location, Location location2) {
        if (location == null || location2 == null) {
            return location != null;
        }
        long time = location.getTime() - location2.getTime();
        boolean z = time > 300000;
        boolean z2 = time < -300000;
        boolean z3 = time > 0;
        if (z || z2) {
            return z;
        }
        int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        return b(z3, accuracy > 0, accuracy < 0, accuracy > 200, d(location.getProvider(), location2.getProvider()));
    }

    private static boolean b(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        if (z3) {
            return true;
        }
        if (!z || z2) {
            return z && !z4 && z5;
        }
        return true;
    }

    public static boolean c(q qVar, Location location) {
        if (location == null || !p.isLatitudeLongitudeValid(location.getLatitude(), location.getLongitude())) {
            return false;
        }
        return qVar.b(new p(location.getLatitude(), location.getLongitude()));
    }

    private static boolean d(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }
}
