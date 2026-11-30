package com.google.android.recaptcha.internal;

import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class zzcp {

    @JvmField
    @NotNull
    public static final zzcp zza = new zzcp(1002);

    @JvmField
    @NotNull
    public static final zzcp zzb = new zzcp(ItineraryCacheApiClient.GENIE_FEATURE_EXPIRED);
    private final int zzc;

    private zzcp(int i) {
        this.zzc = i;
    }

    public final int zza() {
        return this.zzc;
    }
}
