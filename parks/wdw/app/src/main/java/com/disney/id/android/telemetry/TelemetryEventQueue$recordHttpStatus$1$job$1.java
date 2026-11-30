package com.disney.id.android.telemetry;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.telemetry.persistence.TelemetryEventDAO;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$recordHttpStatus$1$job$1", f = "TelemetryEventQueue.kt", i = {1}, l = {179, 184}, m = "invokeSuspend", n = {"event"}, s = {"L$0"})
final class TelemetryEventQueue$recordHttpStatus$1$job$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $httpStatus;
    final /* synthetic */ String $transactionId;
    Object L$0;
    int label;
    final /* synthetic */ TelemetryEventQueue this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TelemetryEventQueue$recordHttpStatus$1$job$1(TelemetryEventQueue telemetryEventQueue, String str, int i, Continuation<? super TelemetryEventQueue$recordHttpStatus$1$job$1> continuation) {
        super(2, continuation);
        this.this$0 = telemetryEventQueue;
        this.$transactionId = str;
        this.$httpStatus = i;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TelemetryEventQueue$recordHttpStatus$1$job$1(this.this$0, this.$transactionId, this.$httpStatus, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0073, code lost:
    
        if (r13.insertEvent(r1, r12) == r0) goto L18;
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
        TelemetryEventDAO telemetryEventDAOTelemetryDao = this.this$0.getEventDatabase$IdentitySDK_release().telemetryDao();
        String str = this.$transactionId;
        this.label = 1;
        obj = telemetryEventDAOTelemetryDao.getEventByTransactionId(str, this);
        if (obj != coroutine_suspended) {
        }
        return coroutine_suspended;
        TelemetryEvent telemetryEvent = (TelemetryEvent) obj;
        if (telemetryEvent == null) {
            Stumper.i$default(this.this$0.getStumper$IdentitySDK_release(), "TelemetryEventQueue", "recordHttpStatus: no in-flight event for correlation-id", null, null, 12, null);
        } else {
            TelemetryEventQueue telemetryEventQueue = this.this$0;
            TelemetryEvent telemetryEventUpdateEvent$default = TelemetryEvent.updateEvent$default(telemetryEvent, null, null, null, null, null, Boxing.boxInt(this.$httpStatus), 31, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(telemetryEvent);
            this.label = 2;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
