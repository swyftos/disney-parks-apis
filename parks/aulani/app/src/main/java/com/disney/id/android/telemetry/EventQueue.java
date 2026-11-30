package com.disney.id.android.telemetry;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.analytics.GuestFacingErrorEvent;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import java.util.Date;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: EventQueue.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J.\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H&J\"\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016H&J@\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0019\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u001a\u001a\u00020\u001bH&R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/disney/id/android/telemetry/EventQueue;", "", "sdkInstallId", "Ljava/util/concurrent/atomic/AtomicReference;", "", "getSdkInstallId", "()Ljava/util/concurrent/atomic/AtomicReference;", "appendEventCodes", "Lkotlinx/coroutines/Job;", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", GuestFacingErrorEvent.ATTRIBUTE_ERROR_CATEGORY_KEY, "Lcom/disney/id/android/error/TelemetryErrorCategory;", NewRelicUtils.CODE_KEY, "Lcom/disney/id/android/error/TelemetryErrorCode;", OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, "startEvent", "event", "Lcom/disney/id/android/telemetry/TelemetryEvent;", "finishImmediately", "", "endTime", "", "finishEvent", "eventKey", "disableThrottle", "close", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface EventQueue {
    Job appendEventCodes(TelemetryEventKey telemetryEventKey, TelemetryErrorCategory errorCategory, TelemetryErrorCode errorCode, String info);

    void close();

    Job finishEvent(TelemetryEventKey eventKey, TelemetryErrorCategory errorCategory, TelemetryErrorCode errorCode, String info, boolean disableThrottle, long endTime);

    AtomicReference<String> getSdkInstallId();

    Job startEvent(TelemetryEvent event, boolean finishImmediately, long endTime);

    /* JADX INFO: compiled from: EventQueue.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Job startEvent$default(EventQueue eventQueue, TelemetryEvent telemetryEvent, boolean z, long j, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startEvent");
        }
        if ((i & 4) != 0) {
            j = new Date().getTime();
        }
        return eventQueue.startEvent(telemetryEvent, z, j);
    }

    static /* synthetic */ Job finishEvent$default(EventQueue eventQueue, TelemetryEventKey telemetryEventKey, TelemetryErrorCategory telemetryErrorCategory, TelemetryErrorCode telemetryErrorCode, String str, boolean z, long j, int i, Object obj) {
        if (obj == null) {
            return eventQueue.finishEvent(telemetryEventKey, telemetryErrorCategory, telemetryErrorCode, str, z, (i & 32) != 0 ? new Date().getTime() : j);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: finishEvent");
    }
}
