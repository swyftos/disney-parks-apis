package com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsDao;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.data_access.room.RegionsRoomMapper;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.model.AvailableRegionsData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00022\u000e\u0010\r\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H\u0016¢\u0006\u0002\u0010\u000eJ\u001e\u0010\u000f\u001a\u00020\u00022\u000e\u0010\r\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H\u0096@¢\u0006\u0002\u0010\u0010J%\u0010\u0011\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00022\u000e\u0010\r\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H\u0016¢\u0006\u0002\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u00032\u000e\u0010\r\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H\u0016¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/data_access/AvailableRegionsRoom;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DataAccess;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/AvailableRegionsData;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/NoQuery;", "dao", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/data_access/room/RegionsDao;", "mapper", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/data_access/room/RegionsRoomMapper;", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/data_access/room/RegionsDao;Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/data_access/room/RegionsRoomMapper;)V", "create", MethodChannelParams.DATA, "param", "(Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/model/AvailableRegionsData;Lkotlin/Unit;)V", "read", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "delete", "(Lkotlin/Unit;)V", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class AvailableRegionsRoom implements DataAccess<AvailableRegionsData, Unit> {
    private final RegionsDao dao;
    private final RegionsRoomMapper mapper;

    @Inject
    public AvailableRegionsRoom(RegionsDao regionsDao, RegionsRoomMapper regionsRoomMapper) {
        Intrinsics.checkNotNullParameter(regionsDao, "dao");
        Intrinsics.checkNotNullParameter(regionsRoomMapper, "mapper");
        this.dao = regionsDao;
        this.mapper = regionsRoomMapper;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess
    public void create(AvailableRegionsData data, Unit param) {
        Intrinsics.checkNotNullParameter(data, MethodChannelParams.DATA);
        try {
            this.dao.insertOrReplaceAllRegions(this.mapper.mapFrom(data));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess
    public void delete(Unit param) {
        try {
            this.dao.deleteAllRegions();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess
    public Object read(Unit unit, Continuation<? super AvailableRegionsData> continuation) {
        try {
            return this.mapper.mapToData2(this.dao.getAllRegions());
        } catch (Throwable th) {
            th.printStackTrace();
            throw new IllegalStateException("Unable to get region entities from the DB!");
        }
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess
    public void update(AvailableRegionsData data, Unit param) {
        Intrinsics.checkNotNullParameter(data, MethodChannelParams.DATA);
        try {
            this.dao.updateAllRegions(this.mapper.mapFrom(data));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
