package com.disney.id.android.telemetry;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\u0006"}, d2 = {"logoutInfo", C4Constants.LogDomain.DEFAULT, UXProxyConstants.Telemetry.REASON_KEY, "Lcom/disney/id/android/telemetry/LogoutReason;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, "Lcom/disney/id/android/telemetry/LogoutSource;", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LogoutTelemetryKt {
    @NotNull
    public static final String logoutInfo(@NotNull LogoutReason logoutReason, @NotNull LogoutSource logoutSource) {
        Intrinsics.checkNotNullParameter(logoutReason, UXProxyConstants.Telemetry.REASON_KEY);
        Intrinsics.checkNotNullParameter(logoutSource, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
        return "reason(" + logoutReason.getRawValue() + "),source(" + logoutSource.getRawValue() + ")";
    }
}
