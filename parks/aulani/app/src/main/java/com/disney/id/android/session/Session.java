package com.disney.id.android.session;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.core.deviceregistration.Fingerprint;
import com.disney.id.android.core.state.IdentityEvent;
import com.disney.id.android.lightbox.WebToNativeBridgeBase;
import com.disney.id.android.model.InlineNewsletterDetail;
import com.disney.id.android.network.UpdateGuestRequestBody;
import com.disney.id.android.telemetry.TelemetryEventKey;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: Session.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J&\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\fJ \u0010\u0012\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\u0014\u0010\u0013\u001a\u00020\u00072\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0014\u0010\u0014\u001a\u00020\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005H&J&\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019H¦@¢\u0006\u0002\u0010\u001aJ&\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH¦@¢\u0006\u0002\u0010\u001dJ\b\u0010\u001e\u001a\u00020\u001fH&J\u000e\u0010 \u001a\u00020!H¦@¢\u0006\u0002\u0010\"J.\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020%2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010&J.\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010+J\b\u0010,\u001a\u00020\u0003H&R\u0018\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006-À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/session/Session;", "", "clearLocalStorage", "", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "isLoggedIn", "", "refreshGuest", "Lcom/disney/id/android/session/ServiceGuestResult;", "identityOptions", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "(Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/disney/id/android/core/state/IdentityEvent;", "getEventFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", WebToNativeBridgeBase.LIGHTBOX_EVENT_LOGOUT, "loadGuestFromStorage", "loadRegisteredDeviceFromStorage", "eventKey", "refreshToken", "Lcom/disney/id/android/session/TokenResult;", "sourceEventInfo", "", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getConsentToken", "Lcom/disney/id/android/session/ConsentTokenResult;", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildFingerprint", "Lcom/disney/id/android/core/deviceregistration/Fingerprint;", "registerDevice", "Lcom/disney/id/android/session/RegisterDeviceResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateGuest", "guestUpdates", "Lcom/disney/id/android/network/UpdateGuestRequestBody;", "(Lcom/disney/id/android/network/UpdateGuestRequestBody;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMarketing", "Lcom/disney/id/android/session/MarketingResult;", "updateDetails", "Lcom/disney/id/android/model/InlineNewsletterDetail;", "(Lcom/disney/id/android/model/InlineNewsletterDetail;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface Session {
    Fingerprint buildFingerprint();

    void clearLocalStorage(TelemetryEventKey telemetryEventKey);

    void close();

    Object getConsentToken(TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, Continuation<? super ConsentTokenResult> continuation);

    SharedFlow<IdentityEvent> getEventFlow();

    boolean isLoggedIn();

    boolean loadGuestFromStorage(TelemetryEventKey telemetryEventKey);

    boolean loadRegisteredDeviceFromStorage(TelemetryEventKey eventKey);

    void logout(TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions);

    Object refreshGuest(IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey, Continuation<? super ServiceGuestResult> continuation);

    Object refreshToken(TelemetryEventKey telemetryEventKey, String str, Continuation<? super TokenResult> continuation);

    Object registerDevice(Continuation<? super RegisterDeviceResult> continuation);

    Object updateGuest(UpdateGuestRequestBody updateGuestRequestBody, IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey, Continuation<? super ServiceGuestResult> continuation);

    Object updateMarketing(InlineNewsletterDetail inlineNewsletterDetail, IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey, Continuation<? super MarketingResult> continuation);

    /* JADX INFO: compiled from: Session.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void clearLocalStorage$default(Session session, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clearLocalStorage");
        }
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        session.clearLocalStorage(telemetryEventKey);
    }

    static /* synthetic */ Object refreshGuest$default(Session session, IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshGuest");
        }
        if ((i & 1) != 0) {
            identityOptions = null;
        }
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        return session.refreshGuest(identityOptions, telemetryEventKey, continuation);
    }

    static /* synthetic */ void logout$default(Session session, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logout");
        }
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        session.logout(telemetryEventKey, identityOptions);
    }

    static /* synthetic */ boolean loadGuestFromStorage$default(Session session, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadGuestFromStorage");
        }
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        return session.loadGuestFromStorage(telemetryEventKey);
    }

    static /* synthetic */ boolean loadRegisteredDeviceFromStorage$default(Session session, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadRegisteredDeviceFromStorage");
        }
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        return session.loadRegisteredDeviceFromStorage(telemetryEventKey);
    }

    static /* synthetic */ Object refreshToken$default(Session session, TelemetryEventKey telemetryEventKey, String str, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshToken");
        }
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return session.refreshToken(telemetryEventKey, str, continuation);
    }

    static /* synthetic */ Object getConsentToken$default(Session session, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getConsentToken");
        }
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        return session.getConsentToken(telemetryEventKey, identityOptions, continuation);
    }

    static /* synthetic */ Object updateGuest$default(Session session, UpdateGuestRequestBody updateGuestRequestBody, IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateGuest");
        }
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        if ((i & 4) != 0) {
            telemetryEventKey = null;
        }
        return session.updateGuest(updateGuestRequestBody, identityOptions, telemetryEventKey, continuation);
    }

    static /* synthetic */ Object updateMarketing$default(Session session, InlineNewsletterDetail inlineNewsletterDetail, IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateMarketing");
        }
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        if ((i & 4) != 0) {
            telemetryEventKey = null;
        }
        return session.updateMarketing(inlineNewsletterDetail, identityOptions, telemetryEventKey, continuation);
    }
}
