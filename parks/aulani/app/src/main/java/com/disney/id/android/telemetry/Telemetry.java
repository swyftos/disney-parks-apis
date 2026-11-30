package com.disney.id.android.telemetry;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.analytics.GuestFacingErrorEvent;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;

/* JADX INFO: compiled from: Telemetry.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001JV\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015H&J>\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u0013H&J4\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004H&J\b\u0010\u001b\u001a\u00020\u0017H&R&\u0010\u0002\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/disney/id/android/telemetry/Telemetry;", "", "sdkInstallId", "Ljava/util/concurrent/atomic/AtomicReference;", "", "Landroidx/lifecycle/AtomicReference;", "getSdkInstallId", "()Ljava/util/concurrent/atomic/AtomicReference;", "startEvent", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "conversationId", "action", "Lcom/disney/id/android/telemetry/EventAction;", OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, GuestFacingErrorEvent.ATTRIBUTE_ERROR_CATEGORY_KEY, "Lcom/disney/id/android/error/TelemetryErrorCategory;", "errorCodes", "Lcom/disney/id/android/error/TelemetryErrorCode;", "finishImmediately", "", "identityOptions", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "finishEvent", "", "telemetryEventKey", "disableThrottling", "appendCodes", "close", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface Telemetry {
    void appendCodes(TelemetryEventKey telemetryEventKey, TelemetryErrorCategory errorCategory, TelemetryErrorCode errorCodes, String info);

    void close();

    void finishEvent(TelemetryEventKey telemetryEventKey, TelemetryErrorCategory errorCategory, TelemetryErrorCode errorCodes, String info, boolean disableThrottling);

    AtomicReference<String> getSdkInstallId();

    TelemetryEventKey startEvent(String conversationId, EventAction action, String info, TelemetryErrorCategory errorCategory, TelemetryErrorCode errorCodes, boolean finishImmediately, IdentityOptions identityOptions);

    /* JADX INFO: compiled from: Telemetry.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class DefaultImpls {
    }

    static /* synthetic */ TelemetryEventKey startEvent$default(Telemetry telemetry, String str, EventAction eventAction, String str2, TelemetryErrorCategory telemetryErrorCategory, TelemetryErrorCode telemetryErrorCode, boolean z, IdentityOptions identityOptions, int i, Object obj) {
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
            identityOptions = null;
        }
        return telemetry.startEvent(str, eventAction, str2, telemetryErrorCategory, telemetryErrorCode, z, identityOptions);
    }

    static /* synthetic */ void finishEvent$default(Telemetry telemetry, TelemetryEventKey telemetryEventKey, TelemetryErrorCategory telemetryErrorCategory, TelemetryErrorCode telemetryErrorCode, String str, boolean z, int i, Object obj) {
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
        telemetry.finishEvent(telemetryEventKey, telemetryErrorCategory, telemetryErrorCode, str, z);
    }

    static /* synthetic */ void appendCodes$default(Telemetry telemetry, TelemetryEventKey telemetryEventKey, TelemetryErrorCategory telemetryErrorCategory, TelemetryErrorCode telemetryErrorCode, String str, int i, Object obj) {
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
        telemetry.appendCodes(telemetryEventKey, telemetryErrorCategory, telemetryErrorCode, str);
    }
}
