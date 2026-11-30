package com.disney.wdpro.locationservices.location_regions.data.storage;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/UserSavedRegions;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "regions", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "savedTime", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/util/Set;J)V", "getRegions", "()Ljava/util/Set;", "getSavedTime", "()J", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UserSavedRegions {

    @NotNull
    private final Set<RegionDTO> regions;
    private final long savedTime;

    public UserSavedRegions(@NotNull Set<RegionDTO> set, long j) {
        Intrinsics.checkNotNullParameter(set, "regions");
        this.regions = set;
        this.savedTime = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserSavedRegions copy$default(UserSavedRegions userSavedRegions, Set set, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            set = userSavedRegions.regions;
        }
        if ((i & 2) != 0) {
            j = userSavedRegions.savedTime;
        }
        return userSavedRegions.copy(set, j);
    }

    @NotNull
    public final Set<RegionDTO> component1() {
        return this.regions;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getSavedTime() {
        return this.savedTime;
    }

    @NotNull
    public final UserSavedRegions copy(@NotNull Set<RegionDTO> regions, long savedTime) {
        Intrinsics.checkNotNullParameter(regions, "regions");
        return new UserSavedRegions(regions, savedTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserSavedRegions)) {
            return false;
        }
        UserSavedRegions userSavedRegions = (UserSavedRegions) other;
        return Intrinsics.areEqual(this.regions, userSavedRegions.regions) && this.savedTime == userSavedRegions.savedTime;
    }

    @NotNull
    public final Set<RegionDTO> getRegions() {
        return this.regions;
    }

    public final long getSavedTime() {
        return this.savedTime;
    }

    public int hashCode() {
        return (this.regions.hashCode() * 31) + Long.hashCode(this.savedTime);
    }

    @NotNull
    public String toString() {
        return "UserSavedRegions(regions=" + this.regions + ", savedTime=" + this.savedTime + ")";
    }

    public /* synthetic */ UserSavedRegions(Set set, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(set, (i & 2) != 0 ? 0L : j);
    }
}
