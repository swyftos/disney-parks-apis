package com.disney.wdpro.commons.monitor;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import com.disney.wdpro.commons.CoroutineTask;
import com.disney.wdpro.commons.permissions.Permissions;
import com.disney.wdpro.commons.permissions.PermissionsHelper;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.dlog.DLog;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class GeoCoderTask extends CoroutineTask {
    private static boolean hasBeenExecuted;
    private final Context appContext;
    private final LocationMonitor locationMonitor;

    private GeoCoderTask(Context context, LocationMonitor locationMonitor) {
        this.appContext = context;
        this.locationMonitor = locationMonitor;
    }

    public static boolean isHasBeenExecuted() {
        return hasBeenExecuted;
    }

    private static void setHasBeenExecuted(boolean z) {
        hasBeenExecuted = z;
    }

    public static void execute(Context context, LocationMonitor locationMonitor) {
        if (PermissionsHelper.isPermissionGranted(context, Permissions.LOCATION)) {
            new GeoCoderTask(context, locationMonitor).execute(new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.commons.CoroutineTask
    public Void doInBackground(Object[] objArr) {
        Context context = this.appContext;
        if (context == null) {
            DLog.e(1, new IllegalStateException("appContext is null"), "GeoCoderTask.doInBackground: appContext is null", new Object[0]);
            return null;
        }
        String countryCode = "";
        SharedPreferenceUtility.putString(context, "geolocation_country_code", "");
        Location lastKnownLocation = this.locationMonitor.getLastKnownLocation(true);
        Geocoder geocoder = new Geocoder(this.appContext, Locale.US);
        if (lastKnownLocation != null) {
            try {
                List<Address> fromLocation = geocoder.getFromLocation(lastKnownLocation.getLatitude(), lastKnownLocation.getLongitude(), 1);
                if (fromLocation != null && !fromLocation.isEmpty()) {
                    countryCode = fromLocation.get(0).getCountryCode();
                    setHasBeenExecuted(true);
                }
                SharedPreferenceUtility.putString(this.appContext, "geolocation_country_code", countryCode);
            } catch (IOException | NullPointerException e) {
                DLog.e(1, e, "GeoCoderTask.doInBackground: missing geolocation trying get country code", new Object[0]);
            }
        } else {
            DLog.d("GeoCoderTask.doInBackground: geolocation disabled trying get country code: geocoder: %s", geocoder);
        }
        return null;
    }
}
