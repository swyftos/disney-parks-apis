package com.disney.wdpro.commons.monitor;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class h extends com.disney.wdpro.commons.m {
    private static boolean hasBeenExecuted;
    private final Context appContext;
    private final l locationMonitor;

    private h(Context context, l lVar) {
        this.appContext = context;
        this.locationMonitor = lVar;
    }

    public static void h(Context context, l lVar) {
        if (wo.g.c(context, wo.f.LOCATION)) {
            new h(context, lVar).c(new Object[0]);
        }
    }

    public static String i(Context context) {
        return bp.x.l(context, "geolocation_country_code", "");
    }

    public static boolean j() {
        return hasBeenExecuted;
    }

    private static void k(boolean z) {
        hasBeenExecuted = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.commons.m
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Void b(Object[] objArr) {
        Context context = this.appContext;
        if (context == null) {
            new IllegalStateException("appContext is null");
            return null;
        }
        String countryCode = "";
        bp.x.s(context, "geolocation_country_code", "");
        Location locationB = this.locationMonitor.b(true);
        Geocoder geocoder = new Geocoder(this.appContext, Locale.US);
        if (locationB != null) {
            try {
                List<Address> fromLocation = geocoder.getFromLocation(locationB.getLatitude(), locationB.getLongitude(), 1);
                if (fromLocation != null && !fromLocation.isEmpty()) {
                    countryCode = fromLocation.get(0).getCountryCode();
                    k(true);
                }
                bp.x.s(this.appContext, "geolocation_country_code", countryCode);
            } catch (IOException | NullPointerException unused) {
            }
        }
        return null;
    }
}
