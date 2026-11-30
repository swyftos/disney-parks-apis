package com.disney.wdpro.locationservices.location_core.geofence;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRoomRepository$removeGeofences$2$1", f = "DisneyLocationGeofenceRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class DisneyLocationGeofenceRoomRepository$removeGeofences$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<String> $geofenceIds;
    final /* synthetic */ DisneyLocationGeofenceRoomRepository $this_runCatching;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DisneyLocationGeofenceRoomRepository$removeGeofences$2$1(DisneyLocationGeofenceRoomRepository disneyLocationGeofenceRoomRepository, List<String> list, Continuation<? super DisneyLocationGeofenceRoomRepository$removeGeofences$2$1> continuation) {
        super(2, continuation);
        this.$this_runCatching = disneyLocationGeofenceRoomRepository;
        this.$geofenceIds = list;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DisneyLocationGeofenceRoomRepository$removeGeofences$2$1(this.$this_runCatching, this.$geofenceIds, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$this_runCatching.geofencesDao.deleteByIds(this.$geofenceIds);
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
