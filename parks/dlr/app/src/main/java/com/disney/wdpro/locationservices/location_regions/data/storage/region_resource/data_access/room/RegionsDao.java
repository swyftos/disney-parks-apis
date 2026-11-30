package com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0017J\u0016\u0010\b\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004H'J\u0016\u0010\u000b\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H'J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004H'J\b\u0010\r\u001a\u00020\u0006H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/data_access/room/RegionsDao;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getAllRegions", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/data_access/room/RegionEntity;", "insertOrReplaceAllRegions", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "regionList", "insertAllRegions", "updateRegion", "region", "updateAllRegions", "deleteRegion", "deleteAllRegions", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RegionsDao {
    void deleteAllRegions();

    void deleteRegion(@NotNull RegionEntity region);

    @NotNull
    List<RegionEntity> getAllRegions();

    void insertAllRegions(@NotNull List<RegionEntity> regionList);

    default void insertOrReplaceAllRegions(@NotNull List<RegionEntity> regionList) {
        Intrinsics.checkNotNullParameter(regionList, "regionList");
        deleteAllRegions();
        insertAllRegions(regionList);
    }

    void updateAllRegions(@NotNull List<RegionEntity> regionList);

    void updateRegion(@NotNull RegionEntity region);
}
