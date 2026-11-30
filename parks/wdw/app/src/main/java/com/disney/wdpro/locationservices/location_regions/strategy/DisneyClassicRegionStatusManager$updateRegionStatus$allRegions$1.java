package com.disney.wdpro.locationservices.location_regions.strategy;

import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsConfiguration;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.region_resource.all_available_regions.model.AvailableRegionsDTO;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManager;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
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

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/RegionDTO;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.strategy.DisneyClassicRegionStatusManager$updateRegionStatus$allRegions$1", f = "DisneyClassicRegionStatusManager.kt", i = {1, 2, 3, 4}, l = {OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_CONSENT_EXPIRED, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SERVICE_SPECIFIC_OFF, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_BACKWARD_COMPATIBILITY, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SHOW_BANNER_CALLED, 113}, m = "invokeSuspend", n = {"regions", "regions", "regions", "regions"}, s = {"L$0", "L$0", "L$0", "L$0"}, v = 1)
final class DisneyClassicRegionStatusManager$updateRegionStatus$allRegions$1 extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends RegionDTO>>, Object> {
    final /* synthetic */ LocationRegionsConfiguration $configuration;
    Object L$0;
    int label;
    final /* synthetic */ DisneyClassicRegionStatusManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DisneyClassicRegionStatusManager$updateRegionStatus$allRegions$1(DisneyClassicRegionStatusManager disneyClassicRegionStatusManager, LocationRegionsConfiguration locationRegionsConfiguration, Continuation<? super DisneyClassicRegionStatusManager$updateRegionStatus$allRegions$1> continuation) {
        super(2, continuation);
        this.this$0 = disneyClassicRegionStatusManager;
        this.$configuration = locationRegionsConfiguration;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DisneyClassicRegionStatusManager$updateRegionStatus$allRegions$1(this.this$0, this.$configuration, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0083 A[PHI: r1
  0x0083: PHI (r1v4 java.util.List<com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO>) = 
  (r1v2 java.util.List<com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO>)
  (r1v2 java.util.List<com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO>)
  (r1v5 java.util.List<com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO>)
 binds: [B:22:0x005b, B:24:0x0061, B:29:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x008b  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c6 A[PHI: r1 r7
  0x00c6: PHI (r1v6 java.util.List<com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO>) = 
  (r1v4 java.util.List<com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO>)
  (r1v4 java.util.List<com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO>)
  (r1v7 java.util.List<com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.RegionDTO>)
 binds: [B:38:0x00c3, B:35:0x00a8, B:31:0x0081] A[DONT_GENERATE, DONT_INLINE]
  0x00c6: PHI (r7v5 com.disney.wdpro.locationservices.location_regions.strategy.DisneyClassicRegionStatusManager$updateRegionStatus$allRegions$1) = 
  (r7v2 com.disney.wdpro.locationservices.location_regions.strategy.DisneyClassicRegionStatusManager$updateRegionStatus$allRegions$1)
  (r7v4 com.disney.wdpro.locationservices.location_regions.strategy.DisneyClassicRegionStatusManager$updateRegionStatus$allRegions$1)
  (r7v6 com.disney.wdpro.locationservices.location_regions.strategy.DisneyClassicRegionStatusManager$updateRegionStatus$allRegions$1)
 binds: [B:38:0x00c3, B:35:0x00a8, B:31:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0075, code lost:
    
        if (r13 == r0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d8, code lost:
    
        if (r13 == r0) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List<RegionDTO> availableRegions;
        DisneyClassicRegionStatusManager$updateRegionStatus$allRegions$1 disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1;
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
                    disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1 = this;
                    if (objSyncRegions$default != coroutine_suspended) {
                    }
                } else {
                    disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1 = this;
                    availableRegionsManager = disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1.this$0.regionsManager;
                    disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1.L$0 = SpillingKt.nullOutSpilledVariable(availableRegions);
                    disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1.label = 4;
                    if (AvailableRegionsManager.syncRegions$default(availableRegionsManager, null, null, disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1, 3, null) != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1 = this;
            AvailableRegionsManager availableRegionsManager4 = disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1.this$0.regionsManager;
            disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1.L$0 = SpillingKt.nullOutSpilledVariable(availableRegions);
            disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1.label = 5;
            obj = availableRegionsManager4.getAllRegions(disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1);
        } else if (i == 3 || i == 4) {
            availableRegions = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
            disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1 = this;
            AvailableRegionsManager availableRegionsManager5 = disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1.this$0.regionsManager;
            disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1.L$0 = SpillingKt.nullOutSpilledVariable(availableRegions);
            disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1.label = 5;
            obj = availableRegionsManager5.getAllRegions(disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1);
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
        if (availableRegions != null && !availableRegions.isEmpty()) {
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
            disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1 = this;
            if (objSyncRegions$default != coroutine_suspended) {
                AvailableRegionsManager availableRegionsManager8 = disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1.this$0.regionsManager;
                disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1.L$0 = SpillingKt.nullOutSpilledVariable(availableRegions);
                disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1.label = 5;
                obj = availableRegionsManager8.getAllRegions(disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1);
            }
        } else {
            disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1 = this;
            availableRegionsManager = disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1.this$0.regionsManager;
            disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1.L$0 = SpillingKt.nullOutSpilledVariable(availableRegions);
            disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1.label = 4;
            if (AvailableRegionsManager.syncRegions$default(availableRegionsManager, null, null, disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1, 3, null) != coroutine_suspended) {
                AvailableRegionsManager availableRegionsManager9 = disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1.this$0.regionsManager;
                disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1.L$0 = SpillingKt.nullOutSpilledVariable(availableRegions);
                disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1.label = 5;
                obj = availableRegionsManager9.getAllRegions(disneyClassicRegionStatusManager$updateRegionStatus$allRegions$1);
            }
        }
        return coroutine_suspended;
    }

    public final Object invoke(p0 p0Var, Continuation<? super List<RegionDTO>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
