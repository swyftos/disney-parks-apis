package com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsQuery;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GPSPointsRoomMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationEntity;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.data_access.room.GuestLocationsDao;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.model.GuestLocationsData;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016J\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0096@¢\u0006\u0002\u0010\u000fJ\u001a\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010\u0011\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/data_access/GPSPointsRoom;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DataAccess;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/model/GuestLocationsData;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery;", "dao", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/data_access/room/GuestLocationsDao;", "mapper", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/data_access/room/GPSPointsRoomMapper;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/data_access/room/GuestLocationsDao;Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/data_access/room/GPSPointsRoomMapper;)V", "create", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "data", "param", "read", "(Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsQuery;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "delete", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GPSPointsRoom implements DataAccess<GuestLocationsData, GPSPointsQuery> {

    @NotNull
    private final GuestLocationsDao dao;

    @NotNull
    private final GPSPointsRoomMapper mapper;

    @Inject
    public GPSPointsRoom(@NotNull GuestLocationsDao guestLocationsDao, @NotNull GPSPointsRoomMapper gPSPointsRoomMapper) {
        Intrinsics.checkNotNullParameter(guestLocationsDao, "dao");
        Intrinsics.checkNotNullParameter(gPSPointsRoomMapper, "mapper");
        this.dao = guestLocationsDao;
        this.mapper = gPSPointsRoomMapper;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess
    public void create(@NotNull GuestLocationsData data, @Nullable GPSPointsQuery param) throws Exception {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            this.dao.insertAllGuestLocations(this.mapper.mapFrom(data));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess
    public void delete(@Nullable GPSPointsQuery param) {
        try {
            if (param instanceof GPSPointsQuery.DeleteIds) {
                this.dao.deleteLocationsByIds(((GPSPointsQuery.DeleteIds) param).getIds());
                return;
            }
            if (param instanceof GPSPointsQuery.DeleteOlderThanDate) {
                this.dao.deleteAllLocationsOlderThanDate(((GPSPointsQuery.DeleteOlderThanDate) param).getDate());
            } else if (param instanceof GPSPointsQuery.DeleteOldestItemsThatExceedLimit) {
                this.dao.deleteOldestItemsThatExceedRowLimit(((GPSPointsQuery.DeleteOldestItemsThatExceedLimit) param).getLimit());
            } else {
                this.dao.deleteAllGuestLocations();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess
    @Nullable
    public Object read(@Nullable GPSPointsQuery gPSPointsQuery, @NotNull Continuation<? super GuestLocationsData> continuation) {
        try {
            List<GuestLocationEntity> allGuestLocationsLimitBy = gPSPointsQuery instanceof GPSPointsQuery.LimitBy ? this.dao.getAllGuestLocationsLimitBy(((GPSPointsQuery.LimitBy) gPSPointsQuery).getLimit()) : this.dao.getAllGuestLocations();
            if (allGuestLocationsLimitBy.isEmpty()) {
                return null;
            }
            return this.mapper.mapToData2(allGuestLocationsLimitBy);
        } catch (Throwable th) {
            th.printStackTrace();
            throw new IllegalStateException("Unable to get All Guest Locations from DB!");
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess
    public void update(@NotNull GuestLocationsData data, @Nullable GPSPointsQuery param) throws Exception {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            this.dao.updateAllGuestLocations(this.mapper.mapFrom(data));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
