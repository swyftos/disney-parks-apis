package com.disney.id.android.uxproxy;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\b`\u0018\u00002\u00020\u0001J\u0082\u0001\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000eH¦@¢\u0006\u0002\u0010\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/uxproxy/DSLProvider;", C4Constants.LogDomain.DEFAULT, "postFlow", "Lcom/disney/id/android/uxproxy/ServiceDSLResult;", UXProxyConstants.Telemetry.FLOW_KEY, "Lcom/disney/id/android/uxproxy/LaunchDSLFlow;", "passedInTelemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "identityOptions", "Lcom/disney/id/android/core/configuration/IdentityOptions;", UXProxyConstants.Telemetry.DEPTH_KEY, C4Constants.LogDomain.DEFAULT, "dataBag", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "interactionId", UXProxyConstants.Telemetry.REFERRER_KEY, "ssoIdToken", "securityChallenge", "recaptchaToken", "(Lcom/disney/id/android/uxproxy/LaunchDSLFlow;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;ILjava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface DSLProvider {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object postFlow$default(DSLProvider dSLProvider, LaunchDSLFlow launchDSLFlow, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, int i, Map map, String str, String str2, String str3, String str4, String str5, Continuation continuation, int i2, Object obj) {
        if (obj == null) {
            return dSLProvider.postFlow(launchDSLFlow, telemetryEventKey, identityOptions, (i2 & 8) != 0 ? 1 : i, (i2 & 16) != 0 ? MapsKt.emptyMap() : map, (i2 & 32) != 0 ? null : str, (i2 & 64) != 0 ? null : str2, (i2 & 128) != 0 ? null : str3, (i2 & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? null : str4, (i2 & 512) != 0 ? null : str5, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postFlow");
    }

    @Nullable
    Object postFlow(@NotNull LaunchDSLFlow launchDSLFlow, @NotNull TelemetryEventKey telemetryEventKey, @NotNull IdentityOptions identityOptions, int i, @NotNull Map<String, ? extends Object> map, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @NotNull Continuation<? super ServiceDSLResult> continuation);
}
