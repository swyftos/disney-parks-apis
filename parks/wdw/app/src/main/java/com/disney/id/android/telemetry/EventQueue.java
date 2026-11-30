package com.disney.id.android.telemetry;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import java.util.Date;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlinx.coroutines.f2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001JM\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJS\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001d\u001a\u00020\u00162\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H&¢\u0006\u0004\b!\u0010\"R\u001c\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0#8&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/telemetry/EventQueue;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "telemetryEventKey", "Lcom/disney/id/android/error/TelemetryErrorCategory;", "errorCategory", "Lcom/disney/id/android/error/TelemetryErrorCode;", UXProxyConstants.Telemetry.ERROR_CODE_KEY, C4Constants.LogDomain.DEFAULT, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, "scope", "tags", "Lkotlinx/coroutines/f2;", "appendEventCodes", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/error/TelemetryErrorCategory;Lcom/disney/id/android/error/TelemetryErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/f2;", "transactionId", C4Constants.LogDomain.DEFAULT, "httpStatus", "recordHttpStatus", "(Ljava/lang/String;I)Lkotlinx/coroutines/f2;", "Lcom/disney/id/android/telemetry/TelemetryEvent;", "event", C4Constants.LogDomain.DEFAULT, "finishImmediately", C4Constants.LogDomain.DEFAULT, "endTime", "startEvent", "(Lcom/disney/id/android/telemetry/TelemetryEvent;ZJ)Lkotlinx/coroutines/f2;", "eventKey", "disableThrottle", "finishEvent", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/error/TelemetryErrorCategory;Lcom/disney/id/android/error/TelemetryErrorCode;Ljava/lang/String;ZLjava/lang/String;J)Lkotlinx/coroutines/f2;", C4Constants.LogDomain.DEFAULT, "close", "()V", "Ljava/util/concurrent/atomic/AtomicReference;", "getSdkInstallId", "()Ljava/util/concurrent/atomic/AtomicReference;", "sdkInstallId", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface EventQueue {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
    }

    static /* synthetic */ f2 appendEventCodes$default(EventQueue eventQueue, TelemetryEventKey telemetryEventKey, TelemetryErrorCategory telemetryErrorCategory, TelemetryErrorCode telemetryErrorCode, String str, String str2, String str3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: appendEventCodes");
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            str3 = null;
        }
        return eventQueue.appendEventCodes(telemetryEventKey, telemetryErrorCategory, telemetryErrorCode, str, str2, str3);
    }

    static /* synthetic */ f2 finishEvent$default(EventQueue eventQueue, TelemetryEventKey telemetryEventKey, TelemetryErrorCategory telemetryErrorCategory, TelemetryErrorCode telemetryErrorCode, String str, boolean z, String str2, long j, int i, Object obj) {
        if (obj == null) {
            return eventQueue.finishEvent(telemetryEventKey, telemetryErrorCategory, telemetryErrorCode, str, z, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? new Date().getTime() : j);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: finishEvent");
    }

    static /* synthetic */ f2 startEvent$default(EventQueue eventQueue, TelemetryEvent telemetryEvent, boolean z, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startEvent");
        }
        if ((i & 4) != 0) {
            j = new Date().getTime();
        }
        return eventQueue.startEvent(telemetryEvent, z, j);
    }

    @NotNull
    f2 appendEventCodes(@NotNull TelemetryEventKey telemetryEventKey, @Nullable TelemetryErrorCategory errorCategory, @Nullable TelemetryErrorCode errorCode, @Nullable String info, @Nullable String scope, @Nullable String tags);

    void close();

    @NotNull
    f2 finishEvent(@NotNull TelemetryEventKey eventKey, @Nullable TelemetryErrorCategory errorCategory, @Nullable TelemetryErrorCode errorCode, @Nullable String info, boolean disableThrottle, @Nullable String scope, long endTime);

    @NotNull
    AtomicReference<String> getSdkInstallId();

    @NotNull
    f2 recordHttpStatus(@NotNull String transactionId, int httpStatus);

    @NotNull
    f2 startEvent(@NotNull TelemetryEvent event, boolean finishImmediately, long endTime);
}
