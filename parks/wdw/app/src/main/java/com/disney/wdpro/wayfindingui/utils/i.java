package com.disney.wdpro.wayfindingui.utils;

import android.content.Context;
import android.location.LocationManager;
import com.disney.wdpro.facility.model.Facility;

/* JADX INFO: loaded from: classes30.dex */
public final class i {
    public static boolean a(Context context) {
        boolean zIsProviderEnabled;
        boolean zIsProviderEnabled2;
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        try {
            zIsProviderEnabled = locationManager.isProviderEnabled("gps");
        } catch (Exception unused) {
            zIsProviderEnabled = false;
        }
        try {
            zIsProviderEnabled2 = locationManager.isProviderEnabled("network");
        } catch (Exception unused2) {
            zIsProviderEnabled2 = false;
        }
        return zIsProviderEnabled || zIsProviderEnabled2;
    }

    public static boolean b(Facility facility) {
        return (facility == null || facility.getLongitude() == 0.0d || facility.getLatitude() == 0.0d) ? false : true;
    }
}
