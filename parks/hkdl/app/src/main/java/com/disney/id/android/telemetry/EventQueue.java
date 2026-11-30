package com.disney.id.android.telemetry;

import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import java.util.Date;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlinx.coroutines.f2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001JM\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016JS\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0018\u001a\u00020\u00112\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\"À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/telemetry/EventQueue;", "", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "telemetryEventKey", "Lcom/disney/id/android/error/TelemetryErrorCategory;", "errorCategory", "Lcom/disney/id/android/error/TelemetryErrorCode;", "errorCode", "", OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, "scope", "tags", "Lkotlinx/coroutines/f2;", "appendEventCodes", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/error/TelemetryErrorCategory;Lcom/disney/id/android/error/TelemetryErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/f2;", "Lcom/disney/id/android/telemetry/TelemetryEvent;", "event", "", "finishImmediately", "", "endTime", "startEvent", "(Lcom/disney/id/android/telemetry/TelemetryEvent;ZJ)Lkotlinx/coroutines/f2;", "eventKey", "disableThrottle", "finishEvent", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/error/TelemetryErrorCategory;Lcom/disney/id/android/error/TelemetryErrorCode;Ljava/lang/String;ZLjava/lang/String;J)Lkotlinx/coroutines/f2;", "", "close", "()V", "Ljava/util/concurrent/atomic/AtomicReference;", "getSdkInstallId", "()Ljava/util/concurrent/atomic/AtomicReference;", "sdkInstallId", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface EventQueue {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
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

    f2 appendEventCodes(TelemetryEventKey telemetryEventKey, TelemetryErrorCategory errorCategory, TelemetryErrorCode errorCode, String info, String scope, String tags);

    void close();

    f2 finishEvent(TelemetryEventKey eventKey, TelemetryErrorCategory errorCategory, TelemetryErrorCode errorCode, String info, boolean disableThrottle, String scope, long endTime);

    AtomicReference<String> getSdkInstallId();

    f2 startEvent(TelemetryEvent event, boolean finishImmediately, long endTime);
}
