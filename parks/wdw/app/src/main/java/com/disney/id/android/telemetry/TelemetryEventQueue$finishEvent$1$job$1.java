package com.disney.id.android.telemetry;

import com.couchbase.lite.internal.core.C4Constants;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$finishEvent$1$job$1", f = "TelemetryEventQueue.kt", i = {0, 1, 1, 1, 1, 2}, l = {242, 246, 249}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "event", "updatedEvent", "$i$a$-let-TelemetryEventQueue$finishEvent$1$job$1$1", "$this$launch"}, s = {"L$0", "L$0", "L$1", "L$2", "I$0", "L$0"})
@SourceDebugExtension({"SMAP\nTelemetryEventQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryEventQueue.kt\ncom/disney/id/android/telemetry/TelemetryEventQueue$finishEvent$1$job$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,455:1\n1#2:456\n*E\n"})
final class TelemetryEventQueue$finishEvent$1$job$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $disableThrottle;
    final /* synthetic */ long $endTime;
    final /* synthetic */ TelemetryErrorCategory $errorCategory;
    final /* synthetic */ TelemetryErrorCode $errorCode;
    final /* synthetic */ TelemetryEventKey $eventKey;
    final /* synthetic */ String $info;
    final /* synthetic */ String $scope;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ TelemetryEventQueue this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TelemetryEventQueue$finishEvent$1$job$1(TelemetryEventQueue telemetryEventQueue, TelemetryEventKey telemetryEventKey, TelemetryErrorCategory telemetryErrorCategory, TelemetryErrorCode telemetryErrorCode, String str, String str2, boolean z, long j, Continuation<? super TelemetryEventQueue$finishEvent$1$job$1> continuation) {
        super(2, continuation);
        this.this$0 = telemetryEventQueue;
        this.$eventKey = telemetryEventKey;
        this.$errorCategory = telemetryErrorCategory;
        this.$errorCode = telemetryErrorCode;
        this.$info = str;
        this.$scope = str2;
        this.$disableThrottle = z;
        this.$endTime = j;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TelemetryEventQueue$finishEvent$1$job$1 telemetryEventQueue$finishEvent$1$job$1 = new TelemetryEventQueue$finishEvent$1$job$1(this.this$0, this.$eventKey, this.$errorCategory, this.$errorCode, this.$info, this.$scope, this.$disableThrottle, this.$endTime, continuation);
        telemetryEventQueue$finishEvent$1$job$1.L$0 = obj;
        return telemetryEventQueue$finishEvent$1$job$1;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b6  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00af, code lost:
    
        if (r0 == r7) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ee, code lost:
    
        if (r0.maybeFlushOnThreshold(r19) == r7) goto L32;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x00b6, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object event;
        Object objFinishedEventInfo;
        p0 p0Var = (p0) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Stumper.i$default(this.this$0.getStumper$IdentitySDK_release(), "TelemetryEventQueue", "finish event called", null, null, 12, null);
            TelemetryEventQueue telemetryEventQueue = this.this$0;
            TelemetryEventKey telemetryEventKey = this.$eventKey;
            this.L$0 = p0Var;
            this.label = 1;
            event = telemetryEventQueue.getEvent(telemetryEventKey, this);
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
                TelemetryEventQueue telemetryEventQueue2 = this.this$0;
                TelemetryEventKey telemetryEventKey2 = this.$eventKey;
                Stumper.e$default(telemetryEventQueue2.getStumper$IdentitySDK_release(), "TelemetryEventQueue", "Unable to find event for key: " + telemetryEventKey2, null, null, 12, null);
                Unit unit = Unit.INSTANCE;
            }
            TelemetryEventQueue telemetryEventQueue3 = this.this$0;
            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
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
            String str2 = this.$scope;
            TelemetryEventQueue telemetryEventQueue4 = this.this$0;
            boolean z = this.$disableThrottle;
            long j = this.$endTime;
            TelemetryEvent telemetryEventTagDegradedStateIfNeeded = telemetryEventQueue4.tagDegradedStateIfNeeded(TelemetryEvent.updateEvent$default(telemetryEvent, telemetryErrorCategory != null ? telemetryErrorCategory.getDescription() : null, telemetryErrorCode != null ? telemetryErrorCode.getDescription() : null, str, str2, null, null, 48, null));
            this.L$0 = p0Var;
            this.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEvent);
            this.L$2 = SpillingKt.nullOutSpilledVariable(telemetryEventTagDegradedStateIfNeeded);
            this.I$0 = 0;
            this.label = 2;
            objFinishedEventInfo = telemetryEventQueue4.finishedEventInfo(telemetryEventTagDegradedStateIfNeeded, z, j, this);
        } else {
            TelemetryEventQueue telemetryEventQueue5 = this.this$0;
            TelemetryEventKey telemetryEventKey3 = this.$eventKey;
            Stumper.e$default(telemetryEventQueue5.getStumper$IdentitySDK_release(), "TelemetryEventQueue", "Unable to find event for key: " + telemetryEventKey3, null, null, 12, null);
            Unit unit2 = Unit.INSTANCE;
            TelemetryEventQueue telemetryEventQueue6 = this.this$0;
            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
            this.L$1 = null;
            this.L$2 = null;
            this.label = 3;
        }
        return coroutine_suspended;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
