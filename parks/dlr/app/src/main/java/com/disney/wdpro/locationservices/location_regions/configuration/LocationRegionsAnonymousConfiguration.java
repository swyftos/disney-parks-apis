package com.disney.wdpro.locationservices.location_regions.configuration;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\f\r\u000eB\u001b\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0003\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsAnonymousConfiguration;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "useAnonymousTracking", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "anonymousAppId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(ZLjava/lang/String;)V", "getUseAnonymousTracking", "()Z", "getAnonymousAppId", "()Ljava/lang/String;", "Disabled", "AnonymousTrackingOnly", "AnonymousUploadingEnabled", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsAnonymousConfiguration$AnonymousTrackingOnly;", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsAnonymousConfiguration$AnonymousUploadingEnabled;", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsAnonymousConfiguration$Disabled;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class LocationRegionsAnonymousConfiguration {

    @Nullable
    private final String anonymousAppId;
    private final boolean useAnonymousTracking;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsAnonymousConfiguration$AnonymousTrackingOnly;", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsAnonymousConfiguration;", "<init>", "()V", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousTrackingOnly extends LocationRegionsAnonymousConfiguration {

        @NotNull
        public static final AnonymousTrackingOnly INSTANCE = new AnonymousTrackingOnly();

        /* JADX WARN: Illegal instructions before constructor call */
        private AnonymousTrackingOnly() {
            String str = null;
            super(true, str, str);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsAnonymousConfiguration$AnonymousUploadingEnabled;", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsAnonymousConfiguration;", "anonymousAppId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/lang/String;)V", "getAnonymousAppId", "()Ljava/lang/String;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousUploadingEnabled extends LocationRegionsAnonymousConfiguration {

        @NotNull
        private final String anonymousAppId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousUploadingEnabled(@NotNull String str) {
            super(true, str, null);
            Intrinsics.checkNotNullParameter(str, "anonymousAppId");
            this.anonymousAppId = str;
        }

        @Override // com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsAnonymousConfiguration
        @NotNull
        public String getAnonymousAppId() {
            return this.anonymousAppId;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsAnonymousConfiguration$Disabled;", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsAnonymousConfiguration;", "<init>", "()V", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Disabled extends LocationRegionsAnonymousConfiguration {

        @NotNull
        public static final Disabled INSTANCE = new Disabled();

        /* JADX WARN: Illegal instructions before constructor call */
        private Disabled() {
            String str = null;
            super(false, str, str);
        }
    }

    public /* synthetic */ LocationRegionsAnonymousConfiguration(boolean z, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str);
    }

    @Nullable
    public String getAnonymousAppId() {
        return this.anonymousAppId;
    }

    public boolean getUseAnonymousTracking() {
        return this.useAnonymousTracking;
    }

    private LocationRegionsAnonymousConfiguration(boolean z, String str) {
        this.useAnonymousTracking = z;
        this.anonymousAppId = str;
    }
}
