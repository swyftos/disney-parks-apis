package com.disney.id.android.core.oidc;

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
@DebugMetadata(c = "com.disney.id.android.core.oidc.IdentityOIDCHandler$LoginStep", f = "IdentityOIDCHandler.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {1242, 1245, 1719, 1245}, m = "execute", n = {OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "telemetryEventKey", "eventKey", "initialLoginContext", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "telemetryEventKey", "eventKey", "initialLoginContext", "sessionProviderHeaders", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentityOIDCHandler$LoginStep$execute$response$1", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "telemetryEventKey", "eventKey", "initialLoginContext", "sessionProviderHeaders", "connectivityMonitor$iv", "result$iv$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "telemetryEventKey", "eventKey", "initialLoginContext", "sessionProviderHeaders", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentityOIDCHandler$LoginStep$execute$response$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$8", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"})
final class IdentityOIDCHandler$LoginStep$execute$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$10;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    int I$7;
    int I$8;
    int I$9;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ IdentityOIDCHandler.LoginStep this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IdentityOIDCHandler$LoginStep$execute$1(IdentityOIDCHandler.LoginStep loginStep, Continuation<? super IdentityOIDCHandler$LoginStep$execute$1> continuation) {
        super(continuation);
        this.this$0 = loginStep;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute(null, null, this);
    }
}
