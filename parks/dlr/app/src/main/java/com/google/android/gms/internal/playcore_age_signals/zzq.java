package com.google.android.gms.internal.playcore_age_signals;

import android.util.Base64;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzq {
    public static String zza(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bArr);
            return Base64.encodeToString(messageDigest.digest(), 11);
        } catch (NoSuchAlgorithmException unused) {
            return ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
    }
}
