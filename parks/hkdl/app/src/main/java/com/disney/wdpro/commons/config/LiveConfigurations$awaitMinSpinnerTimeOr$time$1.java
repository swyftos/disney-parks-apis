package com.disney.wdpro.commons.config;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)J"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.commons.config.LiveConfigurations$awaitMinSpinnerTimeOr$time$1", f = "LiveConfigurations.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class LiveConfigurations$awaitMinSpinnerTimeOr$time$1 extends SuspendLambda implements Function2<p0, Continuation<? super Long>, Object> {
    int label;
    final /* synthetic */ LiveConfigurations this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LiveConfigurations$awaitMinSpinnerTimeOr$time$1(LiveConfigurations liveConfigurations, Continuation<? super LiveConfigurations$awaitMinSpinnerTimeOr$time$1> continuation) {
        super(2, continuation);
        this.this$0 = liveConfigurations;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveConfigurations$awaitMinSpinnerTimeOr$time$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return RemoteConfigurationKt.getAsLong(this.this$0.remoteConfiguration, "minSpinnerTimeToTrack");
    }

    public final Object invoke(p0 p0Var, Continuation<? super Long> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
