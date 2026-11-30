package com.disney.wdpro.locationservices.location_regions.configuration;

import android.content.Context;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionLevelDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.SourceDTO;
import com.google.android.gms.vision.barcode.Barcode;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J\t\u0010)\u001a\u00020\u000fHÆ\u0003J\t\u0010*\u001a\u00020\u0011HÆ\u0003J_\u0010+\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u0010,\u001a\u00020\u000f2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00061"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "appContext", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "deviceId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "appSource", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;", "parentRegionId", "regionLevel", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionLevelDTO;", "anonymousConfig", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsAnonymousConfiguration;", "syncUsingParentRegionId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "cacheTTLValue", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/lang/ref/WeakReference;Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionLevelDTO;Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsAnonymousConfiguration;ZJ)V", "getAppContext", "()Ljava/lang/ref/WeakReference;", "getDeviceId", "()Ljava/lang/String;", "getAppSource", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/SourceDTO;", "getParentRegionId", "getRegionLevel", "()Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionLevelDTO;", "getAnonymousConfig", "()Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsAnonymousConfiguration;", "getSyncUsingParentRegionId", "()Z", "getCacheTTLValue", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LocationRegionsConfiguration {

    @NotNull
    private final LocationRegionsAnonymousConfiguration anonymousConfig;

    @NotNull
    private final WeakReference<Context> appContext;

    @NotNull
    private final SourceDTO appSource;
    private final long cacheTTLValue;

    @NotNull
    private final String deviceId;

    @NotNull
    private final String parentRegionId;

    @NotNull
    private final RegionLevelDTO regionLevel;
    private final boolean syncUsingParentRegionId;

    public LocationRegionsConfiguration(@NotNull WeakReference<Context> weakReference, @NotNull String str, @NotNull SourceDTO sourceDTO, @NotNull String str2, @NotNull RegionLevelDTO regionLevelDTO, @NotNull LocationRegionsAnonymousConfiguration locationRegionsAnonymousConfiguration, boolean z, long j) {
        Intrinsics.checkNotNullParameter(weakReference, "appContext");
        Intrinsics.checkNotNullParameter(str, "deviceId");
        Intrinsics.checkNotNullParameter(sourceDTO, "appSource");
        Intrinsics.checkNotNullParameter(str2, "parentRegionId");
        Intrinsics.checkNotNullParameter(regionLevelDTO, "regionLevel");
        Intrinsics.checkNotNullParameter(locationRegionsAnonymousConfiguration, "anonymousConfig");
        this.appContext = weakReference;
        this.deviceId = str;
        this.appSource = sourceDTO;
        this.parentRegionId = str2;
        this.regionLevel = regionLevelDTO;
        this.anonymousConfig = locationRegionsAnonymousConfiguration;
        this.syncUsingParentRegionId = z;
        this.cacheTTLValue = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LocationRegionsConfiguration copy$default(LocationRegionsConfiguration locationRegionsConfiguration, WeakReference weakReference, String str, SourceDTO sourceDTO, String str2, RegionLevelDTO regionLevelDTO, LocationRegionsAnonymousConfiguration locationRegionsAnonymousConfiguration, boolean z, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            weakReference = locationRegionsConfiguration.appContext;
        }
        if ((i & 2) != 0) {
            str = locationRegionsConfiguration.deviceId;
        }
        if ((i & 4) != 0) {
            sourceDTO = locationRegionsConfiguration.appSource;
        }
        if ((i & 8) != 0) {
            str2 = locationRegionsConfiguration.parentRegionId;
        }
        if ((i & 16) != 0) {
            regionLevelDTO = locationRegionsConfiguration.regionLevel;
        }
        if ((i & 32) != 0) {
            locationRegionsAnonymousConfiguration = locationRegionsConfiguration.anonymousConfig;
        }
        if ((i & 64) != 0) {
            z = locationRegionsConfiguration.syncUsingParentRegionId;
        }
        if ((i & Barcode.ITF) != 0) {
            j = locationRegionsConfiguration.cacheTTLValue;
        }
        long j2 = j;
        LocationRegionsAnonymousConfiguration locationRegionsAnonymousConfiguration2 = locationRegionsAnonymousConfiguration;
        boolean z2 = z;
        RegionLevelDTO regionLevelDTO2 = regionLevelDTO;
        SourceDTO sourceDTO2 = sourceDTO;
        return locationRegionsConfiguration.copy(weakReference, str, sourceDTO2, str2, regionLevelDTO2, locationRegionsAnonymousConfiguration2, z2, j2);
    }

    @NotNull
    public final WeakReference<Context> component1() {
        return this.appContext;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SourceDTO getAppSource() {
        return this.appSource;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getParentRegionId() {
        return this.parentRegionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RegionLevelDTO getRegionLevel() {
        return this.regionLevel;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocationRegionsAnonymousConfiguration getAnonymousConfig() {
        return this.anonymousConfig;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getSyncUsingParentRegionId() {
        return this.syncUsingParentRegionId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getCacheTTLValue() {
        return this.cacheTTLValue;
    }

    @NotNull
    public final LocationRegionsConfiguration copy(@NotNull WeakReference<Context> appContext, @NotNull String deviceId, @NotNull SourceDTO appSource, @NotNull String parentRegionId, @NotNull RegionLevelDTO regionLevel, @NotNull LocationRegionsAnonymousConfiguration anonymousConfig, boolean syncUsingParentRegionId, long cacheTTLValue) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(appSource, "appSource");
        Intrinsics.checkNotNullParameter(parentRegionId, "parentRegionId");
        Intrinsics.checkNotNullParameter(regionLevel, "regionLevel");
        Intrinsics.checkNotNullParameter(anonymousConfig, "anonymousConfig");
        return new LocationRegionsConfiguration(appContext, deviceId, appSource, parentRegionId, regionLevel, anonymousConfig, syncUsingParentRegionId, cacheTTLValue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationRegionsConfiguration)) {
            return false;
        }
        LocationRegionsConfiguration locationRegionsConfiguration = (LocationRegionsConfiguration) other;
        return Intrinsics.areEqual(this.appContext, locationRegionsConfiguration.appContext) && Intrinsics.areEqual(this.deviceId, locationRegionsConfiguration.deviceId) && this.appSource == locationRegionsConfiguration.appSource && Intrinsics.areEqual(this.parentRegionId, locationRegionsConfiguration.parentRegionId) && this.regionLevel == locationRegionsConfiguration.regionLevel && Intrinsics.areEqual(this.anonymousConfig, locationRegionsConfiguration.anonymousConfig) && this.syncUsingParentRegionId == locationRegionsConfiguration.syncUsingParentRegionId && this.cacheTTLValue == locationRegionsConfiguration.cacheTTLValue;
    }

    @NotNull
    public final LocationRegionsAnonymousConfiguration getAnonymousConfig() {
        return this.anonymousConfig;
    }

    @NotNull
    public final WeakReference<Context> getAppContext() {
        return this.appContext;
    }

    @NotNull
    public final SourceDTO getAppSource() {
        return this.appSource;
    }

    public final long getCacheTTLValue() {
        return this.cacheTTLValue;
    }

    @NotNull
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    public final String getParentRegionId() {
        return this.parentRegionId;
    }

    @NotNull
    public final RegionLevelDTO getRegionLevel() {
        return this.regionLevel;
    }

    public final boolean getSyncUsingParentRegionId() {
        return this.syncUsingParentRegionId;
    }

    public int hashCode() {
        return (((((((((((((this.appContext.hashCode() * 31) + this.deviceId.hashCode()) * 31) + this.appSource.hashCode()) * 31) + this.parentRegionId.hashCode()) * 31) + this.regionLevel.hashCode()) * 31) + this.anonymousConfig.hashCode()) * 31) + Boolean.hashCode(this.syncUsingParentRegionId)) * 31) + Long.hashCode(this.cacheTTLValue);
    }

    @NotNull
    public String toString() {
        return "LocationRegionsConfiguration(appContext=" + this.appContext + ", deviceId=" + this.deviceId + ", appSource=" + this.appSource + ", parentRegionId=" + this.parentRegionId + ", regionLevel=" + this.regionLevel + ", anonymousConfig=" + this.anonymousConfig + ", syncUsingParentRegionId=" + this.syncUsingParentRegionId + ", cacheTTLValue=" + this.cacheTTLValue + ")";
    }

    public /* synthetic */ LocationRegionsConfiguration(WeakReference weakReference, String str, SourceDTO sourceDTO, String str2, RegionLevelDTO regionLevelDTO, LocationRegionsAnonymousConfiguration locationRegionsAnonymousConfiguration, boolean z, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(weakReference, str, sourceDTO, str2, (i & 16) != 0 ? RegionLevelDTO.AREA : regionLevelDTO, (i & 32) != 0 ? LocationRegionsAnonymousConfiguration.Disabled.INSTANCE : locationRegionsAnonymousConfiguration, (i & 64) != 0 ? false : z, (i & Barcode.ITF) != 0 ? 10000L : j);
    }
}
