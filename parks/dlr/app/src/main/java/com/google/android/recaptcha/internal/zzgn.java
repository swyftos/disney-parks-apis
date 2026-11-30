package com.google.android.recaptcha.internal;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzgn {
    private zzgn() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int zzc(String str) {
        return Integer.parseInt(StringsKt.substringBefore$default(StringsKt.replace$default("18.7.1", ".", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, false, 4, (Object) null), "-", (String) null, 2, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String zzd(String str) {
        return "cesdb".concat(String.valueOf(StringsKt.substringAfter("18.7.1", "-", ItineraryCacheAnalyticsUtils.EMPTY_FIELD)));
    }

    public /* synthetic */ zzgn(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
