package com.disney.id.android.telemetry;

import com.disney.id.android.core.logging.Stumper;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$startEvent$1$job$1", f = "TelemetryEventQueue.kt", i = {}, l = {202, RecyclerViewConstants.IMAGE_ITEM_CHANGE_PASS}, m = "invokeSuspend", n = {}, s = {})
final class TelemetryEventQueue$startEvent$1$job$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $finishImmediately;
    final /* synthetic */ TelemetryEvent $startEvent;
    int label;
    final /* synthetic */ TelemetryEventQueue this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TelemetryEventQueue$startEvent$1$job$1(TelemetryEventQueue telemetryEventQueue, TelemetryEvent telemetryEvent, boolean z, Continuation<? super TelemetryEventQueue$startEvent$1$job$1> continuation) {
        super(2, continuation);
        this.this$0 = telemetryEventQueue;
        this.$startEvent = telemetryEvent;
        this.$finishImmediately = z;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TelemetryEventQueue$startEvent$1$job$1(this.this$0, this.$startEvent, this.$finishImmediately, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
    
        if (r12.maybeFlushOnThreshold(r11) == r0) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        Stumper.i$default(this.this$0.getStumper$IdentitySDK_release(), "TelemetryEventQueue", "start event eventQueue", null, null, 12, null);
        TelemetryEventQueue telemetryEventQueue = this.this$0;
        TelemetryEvent telemetryEvent = this.$startEvent;
        this.label = 1;
        if (telemetryEventQueue.insertEvent(telemetryEvent, this) != coroutine_suspended) {
        }
        return coroutine_suspended;
        if (this.$finishImmediately) {
            TelemetryEventQueue telemetryEventQueue2 = this.this$0;
            this.label = 2;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
