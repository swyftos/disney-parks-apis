package com.google.android.material.internal;

import android.os.Build;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class f {
    private static String a() {
        String str = Build.MANUFACTURER;
        return str != null ? str.toLowerCase(Locale.ENGLISH) : ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
    }

    public static boolean b() {
        return a().equals("meizu");
    }
}
