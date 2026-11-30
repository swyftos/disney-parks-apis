package com.disney.wdpro.locationservices.location_regions.strategy;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsConfiguration;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.model.AvailableRegionsDTO;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.strategy.DisneyUberRegionStatusManager$updateRegionStatus$allRegions$1", f = "DisneyUberRegionStatusManager.kt", i = {1, 2, 3, 4}, l = {131, 132, 134, 136, 139}, m = "invokeSuspend", n = {"regions", "regions", "regions", "regions"}, s = {"L$0", "L$0", "L$0", "L$0"}, v = 1)
final class DisneyUberRegionStatusManager$updateRegionStatus$allRegions$1 extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends RegionDTO>>, Object> {
    final /* synthetic */ LocationRegionsConfiguration $configuration;
    Object L$0;
    int label;
    final /* synthetic */ DisneyUberRegionStatusManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DisneyUberRegionStatusManager$updateRegionStatus$allRegions$1(DisneyUberRegionStatusManager disneyUberRegionStatusManager, LocationRegionsConfiguration locationRegionsConfiguration, Continuation<? super DisneyUberRegionStatusManager$updateRegionStatus$allRegions$1> continuation) {
        super(2, continuation);
        this.this$0 = disneyUberRegionStatusManager;
        this.$configuration = locationRegionsConfiguration;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DisneyUberRegionStatusManager$updateRegionStatus$allRegions$1(this.this$0, this.$configuration, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0087 A[PHI: r1
  0x0087: PHI (r1v4 java.util.List<com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO>) = 
  (r1v2 java.util.List<com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO>)
  (r1v2 java.util.List<com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO>)
  (r1v5 java.util.List<com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO>)
 binds: [B:23:0x005e, B:25:0x0064, B:31:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x008f  */
    /* JADX WARN: Code duplicated, block: B:39:0x00af  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ca A[PHI: r1 r7
  0x00ca: PHI (r1v6 java.util.List<com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO>) = 
  (r1v4 java.util.List<com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO>)
  (r1v4 java.util.List<com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO>)
  (r1v7 java.util.List<com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO>)
 binds: [B:40:0x00c7, B:37:0x00ac, B:33:0x0085] A[DONT_GENERATE, DONT_INLINE]
  0x00ca: PHI (r7v5 com.disney.wdpro.locationservices.location_regions.strategy.DisneyUberRegionStatusManager$updateRegionStatus$allRegions$1) = 
  (r7v2 com.disney.wdpro.locationservices.location_regions.strategy.DisneyUberRegionStatusManager$updateRegionStatus$allRegions$1)
  (r7v4 com.disney.wdpro.locationservices.location_regions.strategy.DisneyUberRegionStatusManager$updateRegionStatus$allRegions$1)
  (r7v6 com.disney.wdpro.locationservices.location_regions.strategy.DisneyUberRegionStatusManager$updateRegionStatus$allRegions$1)
 binds: [B:40:0x00c7, B:37:0x00ac, B:33:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0079, code lost:
    
        if (r13 == r0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00dc, code lost:
    
        if (r13 == r0) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List<RegionDTO> availableRegions;
        DisneyUberRegionStatusManager$updateRegionStatus$allRegions$1 disneyUberRegionStatusManager$updateRegionStatus$allRegions$1;
        AvailableRegionsManager availableRegionsManager;
        Object objSyncRegions$default;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AvailableRegionsManager availableRegionsManager2 = this.this$0.regionsManager;
            this.label = 1;
            obj = availableRegionsManager2.getAllRegions(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            availableRegions = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj).booleanValue()) {
                if (this.$configuration.getSyncUsingParentRegionId()) {
                    AvailableRegionsManager availableRegionsManager3 = this.this$0.regionsManager;
                    String parentRegionId = this.$configuration.getParentRegionId();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(availableRegions);
                    this.label = 3;
                    objSyncRegions$default = AvailableRegionsManager.syncRegions$default(availableRegionsManager3, parentRegionId, null, this, 2, null);
                    disneyUberRegionStatusManager$updateRegionStatus$allRegions$1 = this;
                    if (objSyncRegions$default != coroutine_suspended) {
                    }
                } else {
                    disneyUberRegionStatusManager$updateRegionStatus$allRegions$1 = this;
                    availableRegionsManager = disneyUberRegionStatusManager$updateRegionStatus$allRegions$1.this$0.regionsManager;
                    disneyUberRegionStatusManager$updateRegionStatus$allRegions$1.L$0 = SpillingKt.nullOutSpilledVariable(availableRegions);
                    disneyUberRegionStatusManager$updateRegionStatus$allRegions$1.label = 4;
                    if (AvailableRegionsManager.syncRegions$default(availableRegionsManager, null, null, disneyUberRegionStatusManager$updateRegionStatus$allRegions$1, 3, null) != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            disneyUberRegionStatusManager$updateRegionStatus$allRegions$1 = this;
            AvailableRegionsManager availableRegionsManager4 = disneyUberRegionStatusManager$updateRegionStatus$allRegions$1.this$0.regionsManager;
            disneyUberRegionStatusManager$updateRegionStatus$allRegions$1.L$0 = SpillingKt.nullOutSpilledVariable(availableRegions);
            disneyUberRegionStatusManager$updateRegionStatus$allRegions$1.label = 5;
            obj = availableRegionsManager4.getAllRegions(disneyUberRegionStatusManager$updateRegionStatus$allRegions$1);
        } else if (i == 3 || i == 4) {
            availableRegions = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
            disneyUberRegionStatusManager$updateRegionStatus$allRegions$1 = this;
            AvailableRegionsManager availableRegionsManager5 = disneyUberRegionStatusManager$updateRegionStatus$allRegions$1.this$0.regionsManager;
            disneyUberRegionStatusManager$updateRegionStatus$allRegions$1.L$0 = SpillingKt.nullOutSpilledVariable(availableRegions);
            disneyUberRegionStatusManager$updateRegionStatus$allRegions$1.label = 5;
            obj = availableRegionsManager5.getAllRegions(disneyUberRegionStatusManager$updateRegionStatus$allRegions$1);
        } else {
            if (i != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        AvailableRegionsDTO availableRegionsDTO = (AvailableRegionsDTO) obj;
        if (availableRegionsDTO != null) {
            return availableRegionsDTO.getAvailableRegions();
        }
        return null;
        AvailableRegionsDTO availableRegionsDTO2 = (AvailableRegionsDTO) obj;
        availableRegions = availableRegionsDTO2 != null ? availableRegionsDTO2.getAvailableRegions() : null;
        List<RegionDTO> list = availableRegions;
        if (list != null && !list.isEmpty()) {
            AvailableRegionsManager availableRegionsManager6 = this.this$0.regionsManager;
            this.L$0 = SpillingKt.nullOutSpilledVariable(availableRegions);
            this.label = 2;
            obj = availableRegionsManager6.isCacheExpired(this);
        } else if (this.$configuration.getSyncUsingParentRegionId()) {
            AvailableRegionsManager availableRegionsManager7 = this.this$0.regionsManager;
            String parentRegionId2 = this.$configuration.getParentRegionId();
            this.L$0 = SpillingKt.nullOutSpilledVariable(availableRegions);
            this.label = 3;
            objSyncRegions$default = AvailableRegionsManager.syncRegions$default(availableRegionsManager7, parentRegionId2, null, this, 2, null);
            disneyUberRegionStatusManager$updateRegionStatus$allRegions$1 = this;
            if (objSyncRegions$default != coroutine_suspended) {
                AvailableRegionsManager availableRegionsManager8 = disneyUberRegionStatusManager$updateRegionStatus$allRegions$1.this$0.regionsManager;
                disneyUberRegionStatusManager$updateRegionStatus$allRegions$1.L$0 = SpillingKt.nullOutSpilledVariable(availableRegions);
                disneyUberRegionStatusManager$updateRegionStatus$allRegions$1.label = 5;
                obj = availableRegionsManager8.getAllRegions(disneyUberRegionStatusManager$updateRegionStatus$allRegions$1);
            }
        } else {
            disneyUberRegionStatusManager$updateRegionStatus$allRegions$1 = this;
            availableRegionsManager = disneyUberRegionStatusManager$updateRegionStatus$allRegions$1.this$0.regionsManager;
            disneyUberRegionStatusManager$updateRegionStatus$allRegions$1.L$0 = SpillingKt.nullOutSpilledVariable(availableRegions);
            disneyUberRegionStatusManager$updateRegionStatus$allRegions$1.label = 4;
            if (AvailableRegionsManager.syncRegions$default(availableRegionsManager, null, null, disneyUberRegionStatusManager$updateRegionStatus$allRegions$1, 3, null) != coroutine_suspended) {
                AvailableRegionsManager availableRegionsManager9 = disneyUberRegionStatusManager$updateRegionStatus$allRegions$1.this$0.regionsManager;
                disneyUberRegionStatusManager$updateRegionStatus$allRegions$1.L$0 = SpillingKt.nullOutSpilledVariable(availableRegions);
                disneyUberRegionStatusManager$updateRegionStatus$allRegions$1.label = 5;
                obj = availableRegionsManager9.getAllRegions(disneyUberRegionStatusManager$updateRegionStatus$allRegions$1);
            }
        }
        return coroutine_suspended;
    }

    public final Object invoke(p0 p0Var, Continuation<? super List<RegionDTO>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
