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
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$appendEventCodes$1$job$1", f = "TelemetryEventQueue.kt", i = {1, 1, 1}, l = {159, 170}, m = "invokeSuspend", n = {"event", "updatedEvent", "$i$a$-let-TelemetryEventQueue$appendEventCodes$1$job$1$1"}, s = {"L$0", "L$1", "I$0"})
final class TelemetryEventQueue$appendEventCodes$1$job$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ TelemetryErrorCategory $errorCategory;
    final /* synthetic */ TelemetryErrorCode $errorCode;
    final /* synthetic */ String $info;
    final /* synthetic */ String $scope;
    final /* synthetic */ String $tags;
    final /* synthetic */ TelemetryEventKey $telemetryEventKey;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TelemetryEventQueue this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TelemetryEventQueue$appendEventCodes$1$job$1(TelemetryEventQueue telemetryEventQueue, TelemetryEventKey telemetryEventKey, TelemetryErrorCategory telemetryErrorCategory, TelemetryErrorCode telemetryErrorCode, String str, String str2, String str3, Continuation<? super TelemetryEventQueue$appendEventCodes$1$job$1> continuation) {
        super(2, continuation);
        this.this$0 = telemetryEventQueue;
        this.$telemetryEventKey = telemetryEventKey;
        this.$errorCategory = telemetryErrorCategory;
        this.$errorCode = telemetryErrorCode;
        this.$info = str;
        this.$scope = str2;
        this.$tags = str3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TelemetryEventQueue$appendEventCodes$1$job$1(this.this$0, this.$telemetryEventKey, this.$errorCategory, this.$errorCode, this.$info, this.$scope, this.$tags, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (r1.insertEvent(r13, r12) == r0) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TelemetryEventQueue telemetryEventQueue = this.this$0;
            TelemetryEventKey telemetryEventKey = this.$telemetryEventKey;
            this.label = 1;
            obj = telemetryEventQueue.getEvent(telemetryEventKey, this);
            if (obj != coroutine_suspended) {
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
        TelemetryEvent telemetryEvent = (TelemetryEvent) obj;
        if (telemetryEvent == null) {
            Stumper.e$default(this.this$0.getStumper$IdentitySDK_release(), "TelemetryEventQueue", "Error getting event " + this.$telemetryEventKey.getId(), null, null, 12, null);
        } else {
            TelemetryErrorCategory telemetryErrorCategory = this.$errorCategory;
            String description = telemetryErrorCategory != null ? telemetryErrorCategory.getDescription() : null;
            TelemetryErrorCode telemetryErrorCode = this.$errorCode;
            TelemetryEvent telemetryEventUpdateEvent$default = TelemetryEvent.updateEvent$default(telemetryEvent, description, telemetryErrorCode != null ? telemetryErrorCode.getDescription() : null, this.$info, this.$scope, this.$tags, null, 32, null);
            TelemetryEventQueue telemetryEventQueue2 = this.this$0;
            this.L$0 = SpillingKt.nullOutSpilledVariable(telemetryEvent);
            this.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEventUpdateEvent$default);
            this.I$0 = 0;
            this.label = 2;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
