package com.disney.id.android.telemetry;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.logging.Stumper;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TelemetryEventQueue.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$startEvent$1$job$1", f = "TelemetryEventQueue.kt", i = {}, l = {129, 131}, m = "invokeSuspend", n = {}, s = {})
final class TelemetryEventQueue$startEvent$1$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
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

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005d, code lost:
    
        if (r11.this$0.senderQueue.emit(r11.this$0.sendCompletedEvents$IdentitySDK_release(), (kotlin.coroutines.Continuation) r11) == r0) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Stumper.i$default(this.this$0.getStumper$IdentitySDK_release(), "TelemetryEventQueue", "start event eventQueue", null, null, 12, null);
            this.label = 1;
            if (this.this$0.insertEvent(this.$startEvent, (Continuation) this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        if (this.$finishImmediately) {
            this.label = 2;
        }
        return Unit.INSTANCE;
    }
}
