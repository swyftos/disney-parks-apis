package com.threatmetrix.TrustDefenderMobile;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
class TDLocationListener implements LocationListener {
    private static final String TAG = "com.threatmetrix.TrustDefenderMobile.TDLocationListener";
    private static final int TWO_MINUTES = 120000;
    private Location m_currentBestLocation = null;

    private boolean isBetterLocation(Location location, Location location2) {
        boolean zEquals;
        if (location2 == null) {
            return true;
        }
        long time = location.getTime() - location2.getTime();
        boolean z = time > 120000;
        boolean z2 = time < -120000;
        boolean z3 = time > 0;
        if (z) {
            return true;
        }
        if (z2) {
            return false;
        }
        int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z4 = accuracy > 0;
        boolean z5 = accuracy < 0;
        boolean z6 = accuracy > 200;
        String provider = location.getProvider();
        String provider2 = location2.getProvider();
        if (provider == null) {
            zEquals = provider2 == null;
        } else {
            zEquals = provider.equals(provider2);
        }
        if (z5) {
            return true;
        }
        if (!z3 || z4) {
            return z3 && !z6 && zEquals;
        }
        return true;
    }

    private static boolean isSameProvider(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }

    public final Location getLastLocation() {
        if (this.m_currentBestLocation != null) {
            return new Location(this.m_currentBestLocation);
        }
        return null;
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        location.getProvider();
        location.getLatitude();
        location.getLongitude();
        location.getAccuracy();
        Location location2 = this.m_currentBestLocation;
        if (location2 != null) {
            long time = location.getTime() - location2.getTime();
            boolean zEquals = false;
            boolean z = time > 120000;
            boolean z2 = time < -120000;
            boolean z3 = time > 0;
            if (!z) {
                if (z2) {
                    return;
                }
                int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
                boolean z4 = accuracy > 0;
                boolean z5 = accuracy < 0;
                boolean z6 = accuracy > 200;
                String provider = location.getProvider();
                String provider2 = location2.getProvider();
                if (provider != null) {
                    zEquals = provider.equals(provider2);
                } else if (provider2 == null) {
                    zEquals = true;
                }
                if (!z5 && ((!z3 || z4) && (!z3 || z6 || !zEquals))) {
                    return;
                }
            }
        }
        this.m_currentBestLocation = location;
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i, Bundle bundle) {
    }
}
