package com.disney.wdpro.magicble.di;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionFeatureFlags;
import com.disney.wdpro.locationservices.location_regions.analytics.LocationRegionsAnalytics;
import com.disney.wdpro.locationservices.location_regions.analytics.LocationRegionsAnalyticsProvider;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import com.disney.wdpro.magicble.locationservices.DisneyLocationRegionParkAppAnalytics;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/magicble/di/MbleLocationRegionsModule;", "", "<init>", "()V", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;", "provideLocationRegionsGuestDataProvider$magic_ble_lib_release", "(Lcom/disney/wdpro/httpclient/authentication/f;)Lcom/disney/wdpro/ma_auth/DisneyMagicAccessAuthProvider;", "provideLocationRegionsGuestDataProvider", "Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;", "configProvider", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionFeatureFlags;", "provideLocationRegionsFeatureFlag$magic_ble_lib_release", "(Lcom/disney/wdpro/magicble/common/config/MbleConfigProvider;)Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionFeatureFlags;", "provideLocationRegionsFeatureFlag", "Lcom/disney/wdpro/magicble/locationservices/DisneyLocationRegionParkAppAnalytics;", "analytics", "Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionsAnalyticsProvider;", "provideLocationRegionsAnalyticsProvider$magic_ble_lib_release", "(Lcom/disney/wdpro/magicble/locationservices/DisneyLocationRegionParkAppAnalytics;)Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationRegionsAnalyticsProvider;", "provideLocationRegionsAnalyticsProvider", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleLocationRegionsModule {
    @Singleton
    @Named("LOCATION_REGIONS_ANALYTICS")
    @NotNull
    public final LocationRegionsAnalyticsProvider provideLocationRegionsAnalyticsProvider$magic_ble_lib_release(@NotNull final DisneyLocationRegionParkAppAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new LocationRegionsAnalyticsProvider() { // from class: com.disney.wdpro.magicble.di.MbleLocationRegionsModule$provideLocationRegionsAnalyticsProvider$1
            public LocationRegionsAnalytics getAnalytics() {
                return analytics;
            }
        };
    }

    @Singleton
    @NotNull
    public final DisneyLocationRegionFeatureFlags provideLocationRegionsFeatureFlag$magic_ble_lib_release(@NotNull final MbleConfigProvider configProvider) {
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        return new DisneyLocationRegionFeatureFlags() { // from class: com.disney.wdpro.magicble.di.MbleLocationRegionsModule$provideLocationRegionsFeatureFlag$1
            public boolean isEnabled() {
                return configProvider.isDisneyLocationServicesEnabled();
            }
        };
    }

    @Singleton
    @NotNull
    public final DisneyMagicAccessAuthProvider provideLocationRegionsGuestDataProvider$magic_ble_lib_release(@NotNull final f authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        return new DisneyMagicAccessAuthProvider() { // from class: com.disney.wdpro.magicble.di.MbleLocationRegionsModule$provideLocationRegionsGuestDataProvider$1
            @Override // com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider
            public String getAccessToken() {
                String strI;
                String guestSwid = getGuestSwid();
                if (guestSwid != null) {
                    if (!authenticationManager.isUserAuthenticated()) {
                        guestSwid = null;
                    }
                    if (guestSwid != null && (strI = authenticationManager.i("com.disney.android.guest", guestSwid, false)) != null) {
                        return strI;
                    }
                }
                return authenticationManager.i("com.disney.android.public", (String) null, false);
            }

            @Override // com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider
            public String getGuestSwid() {
                return authenticationManager.getUserSwid();
            }
        };
    }
}
