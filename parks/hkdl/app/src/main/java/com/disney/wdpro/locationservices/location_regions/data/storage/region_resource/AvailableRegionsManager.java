package com.disney.wdpro.locationservices.location_regions.data.storage.region_resource;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionLevelDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.model.AvailableRegionsDTO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006H¦@¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\nJ&\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH¦@¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0006H&J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0006H&J\b\u0010\u0013\u001a\u00020\fH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsManager;", C4Constants.LogDomain.DEFAULT, "isCacheExpired", C4Constants.LogDomain.DEFAULT, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllRegions", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/region_resource/all_available_regions/model/AvailableRegionsDTO;", "getRegionsAtLevel", "regionLevel", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionLevelDTO;", "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionLevelDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncRegions", C4Constants.LogDomain.DEFAULT, "parentRegionId", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionLevelDTO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createOrReplaceStoredRegions", "availableRegions", "updateStoredRegions", "removeAllStoredRegions", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface AvailableRegionsManager {
    static /* synthetic */ Object syncRegions$default(AvailableRegionsManager availableRegionsManager, String str, RegionLevelDTO regionLevelDTO, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: syncRegions");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            regionLevelDTO = null;
        }
        return availableRegionsManager.syncRegions(str, regionLevelDTO, continuation);
    }

    void createOrReplaceStoredRegions(AvailableRegionsDTO availableRegions);

    Object getAllRegions(Continuation<? super AvailableRegionsDTO> continuation);

    Object getRegionsAtLevel(RegionLevelDTO regionLevelDTO, Continuation<? super AvailableRegionsDTO> continuation);

    Object isCacheExpired(Continuation<? super Boolean> continuation);

    void removeAllStoredRegions();

    Object syncRegions(String str, RegionLevelDTO regionLevelDTO, Continuation<? super Unit> continuation);

    void updateStoredRegions(AvailableRegionsDTO availableRegions);
}
