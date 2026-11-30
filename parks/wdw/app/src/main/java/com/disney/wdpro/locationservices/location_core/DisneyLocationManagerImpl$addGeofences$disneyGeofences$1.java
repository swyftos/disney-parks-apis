package com.disney.wdpro.locationservices.location_core;

import com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRepository;
import com.disney.wdpro.locationservices.location_core.geofence.model.DisneyGeofence;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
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

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "", "Lcom/disney/wdpro/locationservices/location_core/geofence/model/DisneyGeofence;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.locationservices.location_core.DisneyLocationManagerImpl$addGeofences$disneyGeofences$1", f = "DisneyLocationManagerImpl.kt", i = {}, l = {OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_MOVED_REGION, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class DisneyLocationManagerImpl$addGeofences$disneyGeofences$1 extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends DisneyGeofence>>, Object> {
    final /* synthetic */ List<DisneyGeofence> $geofences;
    int label;
    final /* synthetic */ DisneyLocationManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DisneyLocationManagerImpl$addGeofences$disneyGeofences$1(DisneyLocationManagerImpl disneyLocationManagerImpl, List<DisneyGeofence> list, Continuation<? super DisneyLocationManagerImpl$addGeofences$disneyGeofences$1> continuation) {
        super(2, continuation);
        this.this$0 = disneyLocationManagerImpl;
        this.$geofences = list;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DisneyLocationManagerImpl$addGeofences$disneyGeofences$1(this.this$0, this.$geofences, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        DisneyLocationManagerImpl$addGeofences$disneyGeofences$1 disneyLocationManagerImpl$addGeofences$disneyGeofences$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DisneyLocationGeofenceRepository disneyLocationGeofenceRepository = this.this$0.geofenceRepository;
            List<DisneyGeofence> list = this.$geofences;
            this.label = 1;
            disneyLocationManagerImpl$addGeofences$disneyGeofences$1 = this;
            if (DisneyLocationGeofenceRepository.upsertGeofences$default(disneyLocationGeofenceRepository, list, false, disneyLocationManagerImpl$addGeofences$disneyGeofences$1, 2, null) != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        disneyLocationManagerImpl$addGeofences$disneyGeofences$1 = this;
        DisneyLocationGeofenceRepository disneyLocationGeofenceRepository2 = disneyLocationManagerImpl$addGeofences$disneyGeofences$1.this$0.geofenceRepository;
        disneyLocationManagerImpl$addGeofences$disneyGeofences$1.label = 2;
        Object geofences = disneyLocationGeofenceRepository2.getGeofences(disneyLocationManagerImpl$addGeofences$disneyGeofences$1);
        return geofences == coroutine_suspended ? coroutine_suspended : geofences;
    }

    public final Object invoke(p0 p0Var, Continuation<? super List<DisneyGeofence>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
