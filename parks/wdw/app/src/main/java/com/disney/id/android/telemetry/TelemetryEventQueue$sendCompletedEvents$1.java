package com.disney.id.android.telemetry;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.id.android.telemetry.TelemetryEventQueue$sendCompletedEvents$1", f = "TelemetryEventQueue.kt", i = {1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {358, 380, 387, 388}, m = "invokeSuspend", n = {"events", "sendable", "throttledIds", "events", "sendable", "throttledIds", "batch", "events", "sendable", "throttledIds", "batch", UXProxyConstants.Telemetry.RESULT_KEY}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$4", "L$0", "L$1", "L$2", "L$4", "L$5"})
final class TelemetryEventQueue$sendCompletedEvents$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ TelemetryEventQueue this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TelemetryEventQueue$sendCompletedEvents$1(TelemetryEventQueue telemetryEventQueue, Continuation<? super TelemetryEventQueue$sendCompletedEvents$1> continuation) {
        super(2, continuation);
        this.this$0 = telemetryEventQueue;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TelemetryEventQueue$sendCompletedEvents$1(this.this$0, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x016b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0199  */
    /* JADX WARN: Code duplicated, block: B:51:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:55:0x01d2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x01c9 -> B:52:0x01cd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.telemetry.TelemetryEventQueue$sendCompletedEvents$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
