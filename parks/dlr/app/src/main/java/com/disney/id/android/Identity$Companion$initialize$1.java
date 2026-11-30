package com.disney.id.android;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.id.android.Identity$Companion", f = "Identity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {374, 377, 394, 398}, m = "initialize", n = {OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityConfig", "coroutineScope", "sessionProvider", "appContext", "$this$initialize_u24lambda_u241", "telemetryEventKey", "$i$a$-apply-Identity$Companion$initialize$2", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityConfig", "coroutineScope", "sessionProvider", "appContext", "$this$initialize_u24lambda_u241", "telemetryEventKey", "$i$a$-apply-Identity$Companion$initialize$2", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityConfig", "coroutineScope", "sessionProvider", "appContext", "$this$initialize_u24lambda_u241", "telemetryEventKey", "installId", "storedInstallId", "$i$a$-apply-Identity$Companion$initialize$2", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityConfig", "coroutineScope", "sessionProvider", "appContext", "$this$initialize_u24lambda_u241", "telemetryEventKey", "installId", "initializationResult", "storedInstallId", "$i$a$-apply-Identity$Companion$initialize$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "L$9", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0"})
final class Identity$Companion$initialize$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Identity.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Identity$Companion$initialize$1(Identity.Companion companion, Continuation<? super Identity$Companion$initialize$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.initialize(null, null, null, null, this);
    }
}
