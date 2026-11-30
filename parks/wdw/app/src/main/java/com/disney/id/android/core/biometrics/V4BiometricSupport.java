package com.disney.id.android.core.biometrics;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/id/android/core/biometrics/V4BiometricSupport;", C4Constants.LogDomain.DEFAULT, "authenticateAndDecryptPassword", C4Constants.LogDomain.DEFAULT, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "credentialsJson", "Lcom/google/gson/JsonObject;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface V4BiometricSupport {
    boolean authenticateAndDecryptPassword(@NotNull Context context, @NotNull TelemetryEventKey telemetryEventKey, @NotNull JsonObject credentialsJson);
}
