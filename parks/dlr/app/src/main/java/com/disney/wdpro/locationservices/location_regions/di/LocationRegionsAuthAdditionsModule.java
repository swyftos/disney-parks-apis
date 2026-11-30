package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuth;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider;
import com.disney.wdpro.ma_auth.SwidSanitizer;
import com.disney.wdpro.ma_auth.SwidSanitizerImpl;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/di/LocationRegionsAuthAdditionsModule;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "provideSwidSanitizer", "Lcom/disney/wdpro/ma_auth/SwidSanitizer;", "provideDisneyMagicAuth", "Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuth;", "magicAccessAuthProvider", "Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;", "swidSanitizer", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationRegionsAuthAdditionsModule {
    @Singleton
    @NotNull
    public final DisneyMagicAccessAuth provideDisneyMagicAuth(@NotNull DisneyMagicAccessAuthProvider magicAccessAuthProvider, @NotNull SwidSanitizer swidSanitizer) {
        Intrinsics.checkNotNullParameter(magicAccessAuthProvider, "magicAccessAuthProvider");
        Intrinsics.checkNotNullParameter(swidSanitizer, "swidSanitizer");
        return new DisneyMagicAccessAuth(magicAccessAuthProvider, swidSanitizer);
    }

    @Singleton
    @NotNull
    public final SwidSanitizer provideSwidSanitizer() {
        return new SwidSanitizerImpl();
    }
}
