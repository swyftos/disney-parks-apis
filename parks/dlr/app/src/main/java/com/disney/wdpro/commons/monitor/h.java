package com.disney.wdpro.commons.monitor;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class h extends com.disney.wdpro.commons.m {
    private static final String GEOCODER_COUNTRY_CODE = "geolocation_country_code";
    private static boolean hasBeenExecuted;
    private final Context appContext;
    private final l locationMonitor;

    private h(Context context, l lVar) {
        this.appContext = context;
        this.locationMonitor = lVar;
    }

    public static void b(Context context, l lVar) {
        if (jm.g.e(context, jm.f.LOCATION)) {
            new h(context, lVar).execute(new Object[0]);
        }
    }

    public static String c(Context context) {
        return com.disney.wdpro.commons.utils.x.l(context, GEOCODER_COUNTRY_CODE, "");
    }

    public static boolean d() {
        return hasBeenExecuted;
    }

    private static void e(boolean z) {
        hasBeenExecuted = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.commons.m
    public Void doInBackground(Object[] objArr) {
        Context context = this.appContext;
        if (context == null) {
            new IllegalStateException("appContext is null");
            return null;
        }
        String countryCode = "";
        com.disney.wdpro.commons.utils.x.s(context, GEOCODER_COUNTRY_CODE, "");
        Location locationC = this.locationMonitor.c(true);
        Geocoder geocoder = new Geocoder(this.appContext, Locale.US);
        if (locationC != null) {
            try {
                List<Address> fromLocation = geocoder.getFromLocation(locationC.getLatitude(), locationC.getLongitude(), 1);
                if (fromLocation != null && !fromLocation.isEmpty()) {
                    countryCode = fromLocation.get(0).getCountryCode();
                    e(true);
                }
                com.disney.wdpro.commons.utils.x.s(this.appContext, GEOCODER_COUNTRY_CODE, countryCode);
            } catch (IOException | NullPointerException unused) {
            }
        }
        return null;
    }
}
