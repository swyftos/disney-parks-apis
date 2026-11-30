package com.google.android.recaptcha.internal;

import android.app.Application;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.Locale;
import java.util.MissingResourceException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzgh {

    @Nullable
    private zzvu zza;

    @NotNull
    private final Lazy zzb;

    public zzgh() {
        int i = zzby.zza;
        this.zzb = LazyKt.lazy(zzgg.zza);
    }

    private final Application zzb() {
        return (Application) this.zzb.getValue();
    }

    private static final String zzc() {
        try {
            String iSO3Country = Locale.getDefault().getISO3Country();
            Intrinsics.checkNotNull(iSO3Country);
            return iSO3Country;
        } catch (MissingResourceException unused) {
            return ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
    }

    private static final String zzd() {
        try {
            String iSO3Language = Locale.getDefault().getISO3Language();
            Intrinsics.checkNotNull(iSO3Language);
            return iSO3Language;
        } catch (MissingResourceException unused) {
            return ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:23:0x004e
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @org.jetbrains.annotations.NotNull
    public final com.google.android.recaptcha.internal.zzwz zza(@org.jetbrains.annotations.NotNull java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzgh.zza(java.lang.String):com.google.android.recaptcha.internal.zzwz");
    }
}
