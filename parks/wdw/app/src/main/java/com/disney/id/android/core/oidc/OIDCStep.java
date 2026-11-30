package com.disney.id.android.core.oidc;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH¦@¢\u0006\u0002\u0010\fR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/id/android/core/oidc/OIDCStep;", C4Constants.LogDomain.DEFAULT, "stepName", C4Constants.LogDomain.DEFAULT, "getStepName", "()Ljava/lang/String;", "execute", "Lcom/disney/id/android/core/oidc/OIDCStepResult;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/id/android/core/oidc/OIDCContext;", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "(Lcom/disney/id/android/core/oidc/OIDCContext;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface OIDCStep {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object execute$default(OIDCStep oIDCStep, OIDCContext oIDCContext, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
        }
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        return oIDCStep.execute(oIDCContext, telemetryEventKey, continuation);
    }

    @Nullable
    Object execute(@NotNull OIDCContext oIDCContext, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super OIDCStepResult> continuation);

    @NotNull
    String getStepName();
}
