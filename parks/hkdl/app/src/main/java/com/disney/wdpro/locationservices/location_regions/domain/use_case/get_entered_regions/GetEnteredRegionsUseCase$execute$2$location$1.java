package com.disney.wdpro.locationservices.location_regions.domain.use_case.get_entered_regions;

import android.location.Location;
import com.disney.wdpro.locationservices.location_core.DisneyLocationManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Landroid/location/Location;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Landroid/location/Location;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.locationservices.location_regions.domain.use_case.get_entered_regions.GetEnteredRegionsUseCase$execute$2$location$1", f = "GetEnteredRegionsUseCase.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class GetEnteredRegionsUseCase$execute$2$location$1 extends SuspendLambda implements Function2<p0, Continuation<? super Location>, Object> {
    int label;
    final /* synthetic */ GetEnteredRegionsUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GetEnteredRegionsUseCase$execute$2$location$1(GetEnteredRegionsUseCase getEnteredRegionsUseCase, Continuation<? super GetEnteredRegionsUseCase$execute$2$location$1> continuation) {
        super(2, continuation);
        this.this$0 = getEnteredRegionsUseCase;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GetEnteredRegionsUseCase$execute$2$location$1(this.this$0, continuation);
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
        DisneyLocationManager disneyLocationManager = this.this$0.disneyLocationManager;
        this.label = 1;
        Object immediateLocation = disneyLocationManager.getImmediateLocation(this);
        return immediateLocation == coroutine_suspended ? coroutine_suspended : immediateLocation;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Location> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
