package com.disney.id.android.core.biometrics;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J,\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010\rJ\u0012\u0010\u000e\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J*\u0010\u000f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010\rJ\u0012\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H&J(\u0010\u0013\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010\u0017J\b\u0010\u0018\u001a\u00020\u0005H&J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005H&J\b\u0010\u001c\u001a\u00020\u0005H&J\u0010\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005H&J\b\u0010\u001e\u001a\u00020\u0005H&J\u0010\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u0005H&¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/core/biometrics/BiometricSupport;", C4Constants.LogDomain.DEFAULT, "biometricsOptOutKey", C4Constants.LogDomain.DEFAULT, "isOptedOut", C4Constants.LogDomain.DEFAULT, "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "getBridgeBiometricResponse", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "passedInConversationId", "launchEventKey", "(Landroid/content/Context;Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasStoredPassword", "authenticate", "loginId", "isBiometricEnabled", "conversationID", "bypassAuthUI", "Lcom/disney/id/android/core/biometrics/BiometricBypassResult;", "route", "Lcom/disney/id/android/core/biometrics/BiometricSignInRoute;", "(Landroid/content/Context;Lcom/disney/id/android/core/biometrics/BiometricSignInRoute;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isBiometricBypassCancelled", "setBiometricBypassCancelled", C4Constants.LogDomain.DEFAULT, "cancelled", "isBiometricAuthenticated", "setBiometricAuthenticated", "wereCredentialsSentToPage", "setCredentialsSentToPage", "sent", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface BiometricSupport {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getBridgeBiometricResponse$default(BiometricSupport biometricSupport, Context context, String str, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getBridgeBiometricResponse");
        }
        if ((i & 4) != 0) {
            telemetryEventKey = null;
        }
        return biometricSupport.getBridgeBiometricResponse(context, str, telemetryEventKey, continuation);
    }

    @Nullable
    Object authenticate(@NotNull Context context, @Nullable String str, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super Boolean> continuation);

    @NotNull
    String biometricsOptOutKey();

    @Nullable
    Object bypassAuthUI(@NotNull Context context, @NotNull BiometricSignInRoute biometricSignInRoute, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super BiometricBypassResult> continuation);

    @Nullable
    Object getBridgeBiometricResponse(@NotNull Context context, @Nullable String str, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super String> continuation);

    boolean hasStoredPassword(@Nullable TelemetryEventKey telemetryEventKey);

    boolean isBiometricAuthenticated();

    boolean isBiometricBypassCancelled();

    boolean isBiometricEnabled(@Nullable String conversationID);

    boolean isOptedOut(@Nullable TelemetryEventKey telemetryEventKey);

    void setBiometricAuthenticated(boolean cancelled);

    void setBiometricBypassCancelled(boolean cancelled);

    void setCredentialsSentToPage(boolean sent);

    boolean wereCredentialsSentToPage();
}
