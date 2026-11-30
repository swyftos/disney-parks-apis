package com.disney.id.android.core.biometrics;

import android.content.Context;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J \u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\fJ*\u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010\u000fJ\u0012\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H&J \u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\u0005H&J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0005H&J\b\u0010\u0019\u001a\u00020\u0005H&J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0005H&¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/disney/id/android/core/biometrics/BiometricSupport;", "", "biometricsOptOutKey", "", "isOptedOut", "", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "getBridgeBiometricResponse", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "passedInConversationId", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authenticate", "loginId", "(Landroid/content/Context;Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isBiometricEnabled", "conversationID", "bypassAuthUI", "Lcom/disney/id/android/core/biometrics/BiometricBypassResult;", "(Landroid/content/Context;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isBiometricBypassCancelled", "setBiometricBypassCancelled", "", "cancelled", "isBiometricAuthenticated", "setBiometricAuthenticated", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BiometricSupport {
    Object authenticate(Context context, String str, TelemetryEventKey telemetryEventKey, Continuation<? super Boolean> continuation);

    String biometricsOptOutKey();

    Object bypassAuthUI(Context context, TelemetryEventKey telemetryEventKey, Continuation<? super BiometricBypassResult> continuation);

    Object getBridgeBiometricResponse(Context context, String str, Continuation<? super String> continuation);

    boolean isBiometricAuthenticated();

    boolean isBiometricBypassCancelled();

    boolean isBiometricEnabled(String conversationID);

    boolean isOptedOut(TelemetryEventKey telemetryEventKey);

    void setBiometricAuthenticated(boolean cancelled);

    void setBiometricBypassCancelled(boolean cancelled);
}
