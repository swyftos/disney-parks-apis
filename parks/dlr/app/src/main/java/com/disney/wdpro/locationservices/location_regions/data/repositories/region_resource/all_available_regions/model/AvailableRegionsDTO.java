package com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.model;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/model/AvailableRegionsDTO;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "regionsTimestamp", "Ljava/util/Date;", "availableRegions", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "<init>", "(Ljava/util/Date;Ljava/util/List;)V", "getRegionsTimestamp", "()Ljava/util/Date;", "getAvailableRegions", "()Ljava/util/List;", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AvailableRegionsDTO {

    @NotNull
    private final List<RegionDTO> availableRegions;

    @NotNull
    private final Date regionsTimestamp;

    public AvailableRegionsDTO(@NotNull Date date, @NotNull List<RegionDTO> list) {
        Intrinsics.checkNotNullParameter(date, "regionsTimestamp");
        Intrinsics.checkNotNullParameter(list, "availableRegions");
        this.regionsTimestamp = date;
        this.availableRegions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AvailableRegionsDTO copy$default(AvailableRegionsDTO availableRegionsDTO, Date date, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            date = availableRegionsDTO.regionsTimestamp;
        }
        if ((i & 2) != 0) {
            list = availableRegionsDTO.availableRegions;
        }
        return availableRegionsDTO.copy(date, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Date getRegionsTimestamp() {
        return this.regionsTimestamp;
    }

    @NotNull
    public final List<RegionDTO> component2() {
        return this.availableRegions;
    }

    @NotNull
    public final AvailableRegionsDTO copy(@NotNull Date regionsTimestamp, @NotNull List<RegionDTO> availableRegions) {
        Intrinsics.checkNotNullParameter(regionsTimestamp, "regionsTimestamp");
        Intrinsics.checkNotNullParameter(availableRegions, "availableRegions");
        return new AvailableRegionsDTO(regionsTimestamp, availableRegions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailableRegionsDTO)) {
            return false;
        }
        AvailableRegionsDTO availableRegionsDTO = (AvailableRegionsDTO) other;
        return Intrinsics.areEqual(this.regionsTimestamp, availableRegionsDTO.regionsTimestamp) && Intrinsics.areEqual(this.availableRegions, availableRegionsDTO.availableRegions);
    }

    @NotNull
    public final List<RegionDTO> getAvailableRegions() {
        return this.availableRegions;
    }

    @NotNull
    public final Date getRegionsTimestamp() {
        return this.regionsTimestamp;
    }

    public int hashCode() {
        return (this.regionsTimestamp.hashCode() * 31) + this.availableRegions.hashCode();
    }

    @NotNull
    public String toString() {
        return "AvailableRegionsDTO(regionsTimestamp=" + this.regionsTimestamp + ", availableRegions=" + this.availableRegions + ")";
    }
}
