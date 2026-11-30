package com.disney.id.android.telemetry;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.telemetry.persistence.TelemetryEventDAO;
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

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/telemetry/TelemetryEvent;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$events$1", f = "TelemetryEventQueue.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
final class TelemetryEventQueue$events$1 extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends TelemetryEvent>>, Object> {
    int label;
    final /* synthetic */ TelemetryEventQueue this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TelemetryEventQueue$events$1(TelemetryEventQueue telemetryEventQueue, Continuation<? super TelemetryEventQueue$events$1> continuation) {
        super(2, continuation);
        this.this$0 = telemetryEventQueue;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TelemetryEventQueue$events$1(this.this$0, continuation);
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
        TelemetryEventDAO telemetryEventDAOTelemetryDao = this.this$0.getEventDatabase$IdentitySDK_release().telemetryDao();
        this.label = 1;
        Object all = telemetryEventDAOTelemetryDao.getAll(this);
        return all == coroutine_suspended ? coroutine_suspended : all;
    }

    public final Object invoke(p0 p0Var, Continuation<? super List<TelemetryEvent>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
