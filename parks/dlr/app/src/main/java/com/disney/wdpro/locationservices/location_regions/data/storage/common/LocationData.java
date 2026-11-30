package com.disney.wdpro.locationservices.location_regions.data.storage.common;

import android.location.Location;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.sync.DisneyLocationSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/LocationData;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/SimpleLocation;", "locationSource", "Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationSource;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/SimpleLocation;Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationSource;)V", "getLocation", "()Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/SimpleLocation;", "getLocationSource", "()Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationSource;", "toLocation", "Landroid/location/Location;", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LocationData {

    @NotNull
    private final SimpleLocation location;

    @NotNull
    private final DisneyLocationSource locationSource;

    public LocationData(@NotNull SimpleLocation simpleLocation, @NotNull DisneyLocationSource disneyLocationSource) {
        Intrinsics.checkNotNullParameter(simpleLocation, "location");
        Intrinsics.checkNotNullParameter(disneyLocationSource, "locationSource");
        this.location = simpleLocation;
        this.locationSource = disneyLocationSource;
    }

    public static /* synthetic */ LocationData copy$default(LocationData locationData, SimpleLocation simpleLocation, DisneyLocationSource disneyLocationSource, int i, Object obj) {
        if ((i & 1) != 0) {
            simpleLocation = locationData.location;
        }
        if ((i & 2) != 0) {
            disneyLocationSource = locationData.locationSource;
        }
        return locationData.copy(simpleLocation, disneyLocationSource);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SimpleLocation getLocation() {
        return this.location;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DisneyLocationSource getLocationSource() {
        return this.locationSource;
    }

    @NotNull
    public final LocationData copy(@NotNull SimpleLocation location, @NotNull DisneyLocationSource locationSource) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(locationSource, "locationSource");
        return new LocationData(location, locationSource);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationData)) {
            return false;
        }
        LocationData locationData = (LocationData) other;
        return Intrinsics.areEqual(this.location, locationData.location) && this.locationSource == locationData.locationSource;
    }

    @NotNull
    public final SimpleLocation getLocation() {
        return this.location;
    }

    @NotNull
    public final DisneyLocationSource getLocationSource() {
        return this.locationSource;
    }

    public int hashCode() {
        return (this.location.hashCode() * 31) + this.locationSource.hashCode();
    }

    @NotNull
    public final Location toLocation() {
        Location location = new Location(this.location.getProvider());
        location.setLatitude(this.location.getLatitude());
        location.setLongitude(this.location.getLongitude());
        location.setTime(this.location.getTime());
        return location;
    }

    @NotNull
    public String toString() {
        return "LocationData(location=" + this.location + ", locationSource=" + this.locationSource + ")";
    }
}
