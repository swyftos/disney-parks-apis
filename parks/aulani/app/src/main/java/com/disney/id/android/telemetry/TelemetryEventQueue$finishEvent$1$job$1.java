package com.disney.id.android.telemetry;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TelemetryEventQueue.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$finishEvent$1$job$1", f = "TelemetryEventQueue.kt", i = {0, 1, 1, 1, 1, 2}, l = {152, 154, 157}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "event", "updatedEvent", "$i$a$-let-TelemetryEventQueue$finishEvent$1$job$1$1", "$this$launch"}, s = {"L$0", "L$0", "L$1", "L$2", "I$0", "L$0"})
final class TelemetryEventQueue$finishEvent$1$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $disableThrottle;
    final /* synthetic */ long $endTime;
    final /* synthetic */ TelemetryErrorCategory $errorCategory;
    final /* synthetic */ TelemetryErrorCode $errorCode;
    final /* synthetic */ TelemetryEventKey $eventKey;
    final /* synthetic */ String $info;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ TelemetryEventQueue this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TelemetryEventQueue$finishEvent$1$job$1(TelemetryEventQueue telemetryEventQueue, TelemetryEventKey telemetryEventKey, TelemetryErrorCategory telemetryErrorCategory, TelemetryErrorCode telemetryErrorCode, String str, boolean z, long j, Continuation<? super TelemetryEventQueue$finishEvent$1$job$1> continuation) {
        super(2, continuation);
        this.this$0 = telemetryEventQueue;
        this.$eventKey = telemetryEventKey;
        this.$errorCategory = telemetryErrorCategory;
        this.$errorCode = telemetryErrorCode;
        this.$info = str;
        this.$disableThrottle = z;
        this.$endTime = j;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> telemetryEventQueue$finishEvent$1$job$1 = new TelemetryEventQueue$finishEvent$1$job$1(this.this$0, this.$eventKey, this.$errorCategory, this.$errorCode, this.$info, this.$disableThrottle, this.$endTime, continuation);
        telemetryEventQueue$finishEvent$1$job$1.L$0 = obj;
        return telemetryEventQueue$finishEvent$1$job$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00aa  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a3, code lost:
    
        if (r0 == r7) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ed, code lost:
    
        if (r17.this$0.senderQueue.emit(r17.this$0.sendCompletedEvents$IdentitySDK_release(), (kotlin.coroutines.Continuation) r17) == r7) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object event;
        Object objFinishedEventInfo;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Stumper.i$default(this.this$0.getStumper$IdentitySDK_release(), "TelemetryEventQueue", "finish event called", null, null, 12, null);
            this.L$0 = coroutineScope;
            this.label = 1;
            event = this.this$0.getEvent(this.$eventKey, (Continuation) this);
            if (event != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            event = obj;
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            objFinishedEventInfo = obj;
            if (((TelemetryEvent) objFinishedEventInfo) == null) {
                Stumper.e$default(this.this$0.getStumper$IdentitySDK_release(), "TelemetryEventQueue", "Unable to find event for key: " + this.$eventKey, null, null, 12, null);
                Unit unit = Unit.INSTANCE;
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = null;
            this.L$2 = null;
            this.label = 3;
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        TelemetryEvent telemetryEvent = (TelemetryEvent) event;
        if (telemetryEvent != null) {
            TelemetryErrorCategory telemetryErrorCategory = this.$errorCategory;
            TelemetryErrorCode telemetryErrorCode = this.$errorCode;
            String str = this.$info;
            TelemetryEventQueue telemetryEventQueue = this.this$0;
            boolean z = this.$disableThrottle;
            long j = this.$endTime;
            TelemetryEvent telemetryEventUpdateEvent = telemetryEvent.updateEvent(telemetryErrorCategory != null ? telemetryErrorCategory.getDescription() : null, telemetryErrorCode != null ? telemetryErrorCode.getDescription() : null, str);
            this.L$0 = coroutineScope;
            this.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEvent);
            this.L$2 = SpillingKt.nullOutSpilledVariable(telemetryEventUpdateEvent);
            this.I$0 = 0;
            this.label = 2;
            objFinishedEventInfo = telemetryEventQueue.finishedEventInfo(telemetryEventUpdateEvent, z, j, this);
        } else {
            Stumper.e$default(this.this$0.getStumper$IdentitySDK_release(), "TelemetryEventQueue", "Unable to find event for key: " + this.$eventKey, null, null, 12, null);
            Unit unit2 = Unit.INSTANCE;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = null;
            this.L$2 = null;
            this.label = 3;
        }
        return coroutine_suspended;
    }
}
