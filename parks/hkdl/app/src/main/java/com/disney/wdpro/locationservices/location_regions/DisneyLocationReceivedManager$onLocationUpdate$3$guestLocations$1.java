package com.disney.wdpro.locationservices.location_regions;

import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GuestLocationsDTO;
import com.disney.wdpro.locationservices.location_regions.data.repositories.remote_config.model.ClientConfigDTO;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestLocationsDTO;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestLocationsDTO;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.DisneyLocationReceivedManager$onLocationUpdate$3$guestLocations$1", f = "DisneyLocationReceivedManager.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class DisneyLocationReceivedManager$onLocationUpdate$3$guestLocations$1 extends SuspendLambda implements Function2<p0, Continuation<? super GuestLocationsDTO>, Object> {
    final /* synthetic */ ClientConfigDTO $activeConfig;
    int label;
    final /* synthetic */ DisneyLocationReceivedManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DisneyLocationReceivedManager$onLocationUpdate$3$guestLocations$1(DisneyLocationReceivedManager disneyLocationReceivedManager, ClientConfigDTO clientConfigDTO, Continuation<? super DisneyLocationReceivedManager$onLocationUpdate$3$guestLocations$1> continuation) {
        super(2, continuation);
        this.this$0 = disneyLocationReceivedManager;
        this.$activeConfig = clientConfigDTO;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DisneyLocationReceivedManager$onLocationUpdate$3$guestLocations$1(this.this$0, this.$activeConfig, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        GPSPointsCacheManager gPSPointsCacheManager = this.this$0.gpsPointsCacheManager;
        Integer numBoxInt = Boxing.boxInt(this.$activeConfig.getQueue().getFlushSize());
        this.label = 1;
        Object guestLocation = gPSPointsCacheManager.getGuestLocation(numBoxInt, this);
        return guestLocation == coroutine_suspended ? coroutine_suspended : guestLocation;
    }

    public final Object invoke(p0 p0Var, Continuation<? super GuestLocationsDTO> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
