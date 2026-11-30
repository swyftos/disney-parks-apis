package com.disney.id.android.telemetry;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001Jb\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016H&JJ\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u00132\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0004H&JL\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004H&J\u0018\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020 H&J\b\u0010!\u001a\u00020\u0018H&R&\u0010\u0002\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\"À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/telemetry/Telemetry;", C4Constants.LogDomain.DEFAULT, "sdkInstallId", "Ljava/util/concurrent/atomic/AtomicReference;", C4Constants.LogDomain.DEFAULT, "Landroidx/lifecycle/AtomicReference;", "getSdkInstallId", "()Ljava/util/concurrent/atomic/AtomicReference;", "startEvent", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", IdentityBridge.CONVERSATION_ID, "action", "Lcom/disney/id/android/telemetry/EventAction;", OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, "errorCategory", "Lcom/disney/id/android/error/TelemetryErrorCategory;", "errorCodes", "Lcom/disney/id/android/error/TelemetryErrorCode;", "finishImmediately", C4Constants.LogDomain.DEFAULT, "tags", "identityOptions", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "finishEvent", C4Constants.LogDomain.DEFAULT, "telemetryEventKey", "disableThrottling", "scope", "appendCodes", "recordHttpStatus", "transactionId", "httpStatus", C4Constants.LogDomain.DEFAULT, "close", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface Telemetry {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void appendCodes$default(Telemetry telemetry, TelemetryEventKey telemetryEventKey, TelemetryErrorCategory telemetryErrorCategory, TelemetryErrorCode telemetryErrorCode, String str, String str2, String str3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: appendCodes");
        }
        if ((i & 2) != 0) {
            telemetryErrorCategory = null;
        }
        if ((i & 4) != 0) {
            telemetryErrorCode = null;
        }
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            str3 = null;
        }
        telemetry.appendCodes(telemetryEventKey, telemetryErrorCategory, telemetryErrorCode, str, str2, str3);
    }

    static /* synthetic */ void finishEvent$default(Telemetry telemetry, TelemetryEventKey telemetryEventKey, TelemetryErrorCategory telemetryErrorCategory, TelemetryErrorCode telemetryErrorCode, String str, boolean z, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: finishEvent");
        }
        if ((i & 2) != 0) {
            telemetryErrorCategory = null;
        }
        if ((i & 4) != 0) {
            telemetryErrorCode = null;
        }
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            z = false;
        }
        if ((i & 32) != 0) {
            str2 = null;
        }
        telemetry.finishEvent(telemetryEventKey, telemetryErrorCategory, telemetryErrorCode, str, z, str2);
    }

    static /* synthetic */ TelemetryEventKey startEvent$default(Telemetry telemetry, String str, EventAction eventAction, String str2, TelemetryErrorCategory telemetryErrorCategory, TelemetryErrorCode telemetryErrorCode, boolean z, String str3, IdentityOptions identityOptions, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startEvent");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            telemetryErrorCategory = null;
        }
        if ((i & 16) != 0) {
            telemetryErrorCode = null;
        }
        if ((i & 32) != 0) {
            z = false;
        }
        if ((i & 64) != 0) {
            str3 = null;
        }
        if ((i & 128) != 0) {
            identityOptions = null;
        }
        return telemetry.startEvent(str, eventAction, str2, telemetryErrorCategory, telemetryErrorCode, z, str3, identityOptions);
    }

    void appendCodes(@NotNull TelemetryEventKey telemetryEventKey, @Nullable TelemetryErrorCategory errorCategory, @Nullable TelemetryErrorCode errorCodes, @Nullable String info, @Nullable String scope, @Nullable String tags);

    void close();

    void finishEvent(@NotNull TelemetryEventKey telemetryEventKey, @Nullable TelemetryErrorCategory errorCategory, @Nullable TelemetryErrorCode errorCodes, @Nullable String info, boolean disableThrottling, @Nullable String scope);

    @NotNull
    AtomicReference<String> getSdkInstallId();

    void recordHttpStatus(@NotNull String transactionId, int httpStatus);

    @NotNull
    TelemetryEventKey startEvent(@Nullable String conversationId, @NotNull EventAction action, @Nullable String info, @Nullable TelemetryErrorCategory errorCategory, @Nullable TelemetryErrorCode errorCodes, boolean finishImmediately, @Nullable String tags, @Nullable IdentityOptions identityOptions);
}
