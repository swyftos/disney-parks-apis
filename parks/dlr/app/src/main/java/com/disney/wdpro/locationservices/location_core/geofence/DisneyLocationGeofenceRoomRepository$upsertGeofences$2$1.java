package com.disney.wdpro.locationservices.location_core.geofence;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.geofence.model.DisneyGeofence;
import com.disney.wdpro.locationservices.location_core.geofence.storage.room.entity.DisneyGeofenceEntity;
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
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_core/geofence/storage/room/entity/DisneyGeofenceEntity;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRoomRepository$upsertGeofences$2$1", f = "DisneyLocationGeofenceRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class DisneyLocationGeofenceRoomRepository$upsertGeofences$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends DisneyGeofenceEntity>>, Object> {
    final /* synthetic */ List<DisneyGeofence> $geofences;
    final /* synthetic */ DisneyLocationGeofenceRoomRepository $this_runCatching;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DisneyLocationGeofenceRoomRepository$upsertGeofences$2$1(DisneyLocationGeofenceRoomRepository disneyLocationGeofenceRoomRepository, List<DisneyGeofence> list, Continuation<? super DisneyLocationGeofenceRoomRepository$upsertGeofences$2$1> continuation) {
        super(2, continuation);
        this.$this_runCatching = disneyLocationGeofenceRoomRepository;
        this.$geofences = list;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DisneyLocationGeofenceRoomRepository$upsertGeofences$2$1(this.$this_runCatching, this.$geofences, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<DisneyGeofenceEntity> entitiesList = this.$this_runCatching.mapper.toEntitiesList(this.$geofences);
        this.$this_runCatching.geofencesDao.insertAll(entitiesList);
        return entitiesList;
    }

    public final Object invoke(p0 p0Var, Continuation<? super List<DisneyGeofenceEntity>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
