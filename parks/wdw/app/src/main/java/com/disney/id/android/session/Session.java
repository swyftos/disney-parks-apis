package com.disney.id.android.session;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.core.biometrics.IdentityBiometricSupport;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.core.deviceregistration.Fingerprint;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.core.oidc.OIDCResult;
import com.disney.id.android.core.state.IdentityEvent;
import com.disney.id.android.core.user.User;
import com.disney.id.android.lightbox.WebToNativeBridgeBase;
import com.disney.id.android.model.InlineNewsletterDetail;
import com.disney.id.android.model.MagicLinkClaim;
import com.disney.id.android.model.Token;
import com.disney.id.android.model.UpdateGuestRequest;
import com.disney.id.android.telemetry.LogoutReason;
import com.disney.id.android.telemetry.LogoutSource;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.h0;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH&¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\bH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cJ(\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H¦@¢\u0006\u0004\b \u0010!J(\u0010#\u001a\u00020\"2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H¦@¢\u0006\u0004\b#\u0010!J<\u0010'\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020$2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0004\b'\u0010(J7\u0010.\u001a\u00020-2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H&¢\u0006\u0004\b.\u0010/J\u001b\u00100\u001a\u00020\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\b0\u00101J\u001b\u00103\u001a\u00020\u00062\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\b3\u00101J\u001b\u00104\u001a\u00020\u00062\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\b4\u00101J\u001b\u00105\u001a\u00020\u00062\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\b5\u00101J\u001b\u00106\u001a\u00020\u00062\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\b6\u00101J\u001b\u00107\u001a\u00020-2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\b7\u00108J'\u0010<\u001a\u00020\u00062\n\u0010;\u001a\u000609j\u0002`:2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\b<\u0010=J<\u0010B\u001a\u00020A2\u0006\u0010>\u001a\u00020$2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010?\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010$H¦@¢\u0006\u0004\bB\u0010CJ>\u0010E\u001a\u00020A2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010?\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010D\u001a\u00020\u0006H¦@¢\u0006\u0004\bE\u0010FJ(\u0010H\u001a\u00020G2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0004\bH\u0010IJ>\u0010N\u001a\u00020M2\u0006\u0010*\u001a\u00020$2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020K0J2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0004\bN\u0010OJ\u0010\u0010Q\u001a\u00020PH¦@¢\u0006\u0004\bQ\u0010RJ\u0010\u0010T\u001a\u00020SH¦@¢\u0006\u0004\bT\u0010RJ0\u0010W\u001a\u00020\u001f2\u0006\u0010V\u001a\u00020U2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H¦@¢\u0006\u0004\bW\u0010XJ0\u0010\\\u001a\u00020[2\u0006\u0010Z\u001a\u00020Y2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H¦@¢\u0006\u0004\b\\\u0010]J8\u0010_\u001a\u00020^2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$H¦@¢\u0006\u0004\b_\u0010`J0\u0010b\u001a\u00020A2\u0006\u0010a\u001a\u00020$2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0004\bb\u0010cJ<\u0010d\u001a\u00020A2\u0006\u0010%\u001a\u00020$2\n\u0010;\u001a\u000609j\u0002`:2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010?\u001a\u0004\u0018\u00010$H¦@¢\u0006\u0004\bd\u0010eJ\u001c\u0010f\u001a\u00020-2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H¦@¢\u0006\u0004\bf\u0010gJ$\u0010j\u001a\u00020\u00062\u0006\u0010i\u001a\u00020h2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H¦@¢\u0006\u0004\bj\u0010kJ-\u0010m\u001a\u00020-2\b\u0010B\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010l\u001a\u00020$H&¢\u0006\u0004\bm\u0010nJ+\u0010p\u001a\u00020\u00062\u0006\u0010a\u001a\u00020$2\u0006\u0010o\u001a\u00020$2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\bp\u0010qJ\u0011\u0010r\u001a\u0004\u0018\u00010$H&¢\u0006\u0004\br\u0010sJ\u0019\u0010t\u001a\u00020-2\b\u0010;\u001a\u0004\u0018\u00010$H&¢\u0006\u0004\bt\u0010uJ!\u0010w\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0v0JH&¢\u0006\u0004\bw\u0010xJ\u000f\u0010y\u001a\u00020-H&¢\u0006\u0004\by\u0010zR\u001a\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020|0{8&X¦\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~¨\u0006\u0080\u0001À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/session/Session;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "currentSessionEpoch", "()J", "expectedEpoch", C4Constants.LogDomain.DEFAULT, "advancesSession", "Lkotlin/Function0;", "persist", "Lcom/disney/id/android/session/CommitResult;", "commitIfCurrent", "(JZLkotlin/jvm/functions/Function0;)Lcom/disney/id/android/session/CommitResult;", "T", "block", "withCommitLock", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "isLoggedIn", "()Z", "Lcom/disney/id/android/core/user/User;", IdentityBridge.USER, "()Lcom/disney/id/android/core/user/User;", "Lcom/disney/id/android/core/guest/Guest;", IdentityBridge.GUEST, "()Lcom/disney/id/android/core/guest/Guest;", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "telemetryEventKey", "storeGuest", "(Lcom/disney/id/android/core/guest/Guest;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "identityOptions", "Lcom/disney/id/android/session/ServiceGuestResult;", "refreshGuest", "(Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/session/ServiceUserResult;", "refreshUser", C4Constants.LogDomain.DEFAULT, "swid", "accessToken", "fetchGuest", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/telemetry/LogoutReason;", UXProxyConstants.Telemetry.REASON_KEY, "Lcom/disney/id/android/telemetry/LogoutSource;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, C4Constants.LogDomain.DEFAULT, WebToNativeBridgeBase.LIGHTBOX_EVENT_LOGOUT, "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/LogoutReason;Lcom/disney/id/android/telemetry/LogoutSource;)V", "loadGuestFromStorage", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "eventKey", "loadRegisteredDeviceFromStorage", "loadDeviceTokenFromStorage", "loadStreamingGrantFromStorage", "loadStreamingTokenFromStorage", "clearLegacyStreamingToken", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;)V", "Lcom/disney/id/android/model/Token;", "Lcom/disney/id/android/model/StreamingToken;", "token", "saveLegacyStreamingToken", "(Lcom/disney/id/android/model/Token;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "refreshTokenString", "sourceEventInfo", "attemptedSubject", "Lcom/disney/id/android/session/TokenResult;", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "(Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bypassCooldown", "refreshTokenInStorage", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/session/ConsentTokenResult;", "getConsentToken", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/model/MagicLinkClaim;", "additionalClaims", "Lcom/disney/id/android/session/GenerateMagicLinkResult;", "generateMagicLink", "(Ljava/lang/String;Ljava/util/List;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/core/deviceregistration/Fingerprint;", "buildFingerprint", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/session/RegisterDeviceResult;", "registerDevice", "Lcom/disney/id/android/model/UpdateGuestRequest;", "guestUpdates", "updateGuest", "(Lcom/disney/id/android/model/UpdateGuestRequest;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/model/InlineNewsletterDetail;", "updateDetails", "Lcom/disney/id/android/session/MarketingResult;", "updateMarketing", "(Lcom/disney/id/android/model/InlineNewsletterDetail;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/session/CheckAuthorizationResult;", "checkAuthorization", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", IdentityBiometricSupport.LOGIN_VALUE, "exchangeSSOToken", "(Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upgradeLegacyStreamingToken", "(Ljava/lang/String;Lcom/disney/id/android/model/Token;Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upgradeLegacyStreamingTokenIfPresent", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/core/oidc/OIDCResult;", "oidcResult", "storeSimplifiedLogin", "(Lcom/disney/id/android/core/oidc/OIDCResult;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, "revokeRefreshToken", "(Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/String;)V", "ssoToken", "persistSSOTokenForBiometrics", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "currentSSOIdToken", "()Ljava/lang/String;", "setSSOIdToken", "(Ljava/lang/String;)V", "Lkotlin/Pair;", "telemetryStateSnapshot", "()Ljava/util/List;", "close", "()V", "Lpo0/h0;", "Lcom/disney/id/android/core/state/IdentityEvent;", "getEventFlow", "()Lpo0/h0;", "eventFlow", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface Session {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object checkAuthorization$default(Session session, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, String str, String str2, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkAuthorization");
        }
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        return session.checkAuthorization(telemetryEventKey, identityOptions, str, str2, continuation);
    }

    static /* synthetic */ void clearLegacyStreamingToken$default(Session session, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clearLegacyStreamingToken");
        }
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        session.clearLegacyStreamingToken(telemetryEventKey);
    }

    static /* synthetic */ Object exchangeSSOToken$default(Session session, String str, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exchangeSSOToken");
        }
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        if ((i & 4) != 0) {
            identityOptions = null;
        }
        return session.exchangeSSOToken(str, telemetryEventKey, identityOptions, continuation);
    }

    static /* synthetic */ Object fetchGuest$default(Session session, String str, String str2, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchGuest");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            telemetryEventKey = null;
        }
        if ((i & 8) != 0) {
            identityOptions = null;
        }
        return session.fetchGuest(str, str2, telemetryEventKey, identityOptions, continuation);
    }

    static /* synthetic */ Object generateMagicLink$default(Session session, String str, List list, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateMagicLink");
        }
        if ((i & 4) != 0) {
            telemetryEventKey = null;
        }
        if ((i & 8) != 0) {
            identityOptions = null;
        }
        return session.generateMagicLink(str, list, telemetryEventKey, identityOptions, continuation);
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

    static /* synthetic */ boolean loadDeviceTokenFromStorage$default(Session session, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadDeviceTokenFromStorage");
        }
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        return session.loadDeviceTokenFromStorage(telemetryEventKey);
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

    static /* synthetic */ boolean loadStreamingGrantFromStorage$default(Session session, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadStreamingGrantFromStorage");
        }
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        return session.loadStreamingGrantFromStorage(telemetryEventKey);
    }

    static /* synthetic */ boolean loadStreamingTokenFromStorage$default(Session session, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadStreamingTokenFromStorage");
        }
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        return session.loadStreamingTokenFromStorage(telemetryEventKey);
    }

    static /* synthetic */ void logout$default(Session session, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, LogoutReason logoutReason, LogoutSource logoutSource, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logout");
        }
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        session.logout(telemetryEventKey, identityOptions, logoutReason, logoutSource);
    }

    static /* synthetic */ boolean persistSSOTokenForBiometrics$default(Session session, String str, String str2, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: persistSSOTokenForBiometrics");
        }
        if ((i & 4) != 0) {
            telemetryEventKey = null;
        }
        return session.persistSSOTokenForBiometrics(str, str2, telemetryEventKey);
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

    static /* synthetic */ Object refreshToken$default(Session session, String str, TelemetryEventKey telemetryEventKey, String str2, String str3, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshToken");
        }
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        return session.refreshToken(str, telemetryEventKey, str2, str3, continuation);
    }

    static /* synthetic */ Object refreshTokenInStorage$default(Session session, TelemetryEventKey telemetryEventKey, String str, String str2, boolean z, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshTokenInStorage");
        }
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        return session.refreshTokenInStorage(telemetryEventKey, str, str2, z, continuation);
    }

    static /* synthetic */ Object refreshUser$default(Session session, IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshUser");
        }
        if ((i & 1) != 0) {
            identityOptions = null;
        }
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        return session.refreshUser(identityOptions, telemetryEventKey, continuation);
    }

    static /* synthetic */ void revokeRefreshToken$default(Session session, String str, TelemetryEventKey telemetryEventKey, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: revokeRefreshToken");
        }
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        session.revokeRefreshToken(str, telemetryEventKey, str2);
    }

    static /* synthetic */ boolean saveLegacyStreamingToken$default(Session session, Token token, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: saveLegacyStreamingToken");
        }
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        return session.saveLegacyStreamingToken(token, telemetryEventKey);
    }

    static /* synthetic */ boolean storeGuest$default(Session session, Guest guest, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: storeGuest");
        }
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        return session.storeGuest(guest, telemetryEventKey);
    }

    static /* synthetic */ Object storeSimplifiedLogin$default(Session session, OIDCResult oIDCResult, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: storeSimplifiedLogin");
        }
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        return session.storeSimplifiedLogin(oIDCResult, telemetryEventKey, continuation);
    }

    static /* synthetic */ Object updateGuest$default(Session session, UpdateGuestRequest updateGuestRequest, IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateGuest");
        }
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        if ((i & 4) != 0) {
            telemetryEventKey = null;
        }
        return session.updateGuest(updateGuestRequest, identityOptions, telemetryEventKey, continuation);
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

    static /* synthetic */ Object upgradeLegacyStreamingToken$default(Session session, String str, Token token, TelemetryEventKey telemetryEventKey, String str2, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: upgradeLegacyStreamingToken");
        }
        if ((i & 4) != 0) {
            telemetryEventKey = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        return session.upgradeLegacyStreamingToken(str, token, telemetryEventKey, str2, continuation);
    }

    static /* synthetic */ Object upgradeLegacyStreamingTokenIfPresent$default(Session session, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: upgradeLegacyStreamingTokenIfPresent");
        }
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        return session.upgradeLegacyStreamingTokenIfPresent(telemetryEventKey, continuation);
    }

    @Nullable
    Object buildFingerprint(@NotNull Continuation<? super Fingerprint> continuation);

    @Nullable
    Object checkAuthorization(@Nullable TelemetryEventKey telemetryEventKey, @Nullable IdentityOptions identityOptions, @NotNull String str, @NotNull String str2, @NotNull Continuation<? super CheckAuthorizationResult> continuation);

    void clearLegacyStreamingToken(@Nullable TelemetryEventKey eventKey);

    void close();

    @NotNull
    CommitResult commitIfCurrent(long expectedEpoch, boolean advancesSession, @NotNull Function0<Boolean> persist);

    @Nullable
    String currentSSOIdToken();

    long currentSessionEpoch();

    @Nullable
    Object exchangeSSOToken(@NotNull String str, @Nullable TelemetryEventKey telemetryEventKey, @Nullable IdentityOptions identityOptions, @NotNull Continuation<? super TokenResult> continuation);

    @Nullable
    Object fetchGuest(@NotNull String str, @Nullable String str2, @Nullable TelemetryEventKey telemetryEventKey, @Nullable IdentityOptions identityOptions, @NotNull Continuation<? super ServiceGuestResult> continuation);

    @Nullable
    Object generateMagicLink(@NotNull String str, @NotNull List<MagicLinkClaim> list, @Nullable TelemetryEventKey telemetryEventKey, @Nullable IdentityOptions identityOptions, @NotNull Continuation<? super GenerateMagicLinkResult> continuation);

    @Nullable
    Object getConsentToken(@Nullable TelemetryEventKey telemetryEventKey, @Nullable IdentityOptions identityOptions, @NotNull Continuation<? super ConsentTokenResult> continuation);

    @NotNull
    h0<IdentityEvent> getEventFlow();

    @Nullable
    Guest guest();

    boolean isLoggedIn();

    boolean loadDeviceTokenFromStorage(@Nullable TelemetryEventKey eventKey);

    boolean loadGuestFromStorage(@Nullable TelemetryEventKey telemetryEventKey);

    boolean loadRegisteredDeviceFromStorage(@Nullable TelemetryEventKey eventKey);

    boolean loadStreamingGrantFromStorage(@Nullable TelemetryEventKey eventKey);

    boolean loadStreamingTokenFromStorage(@Nullable TelemetryEventKey eventKey);

    void logout(@Nullable TelemetryEventKey telemetryEventKey, @Nullable IdentityOptions identityOptions, @NotNull LogoutReason reason, @NotNull LogoutSource source);

    boolean persistSSOTokenForBiometrics(@NotNull String loginValue, @NotNull String ssoToken, @Nullable TelemetryEventKey telemetryEventKey);

    @Nullable
    Object refreshGuest(@Nullable IdentityOptions identityOptions, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super ServiceGuestResult> continuation);

    @Nullable
    Object refreshToken(@NotNull String str, @Nullable TelemetryEventKey telemetryEventKey, @Nullable String str2, @Nullable String str3, @NotNull Continuation<? super TokenResult> continuation);

    @Nullable
    Object refreshTokenInStorage(@Nullable TelemetryEventKey telemetryEventKey, @Nullable String str, @Nullable String str2, boolean z, @NotNull Continuation<? super TokenResult> continuation);

    @Nullable
    Object refreshUser(@Nullable IdentityOptions identityOptions, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super ServiceUserResult> continuation);

    @Nullable
    Object registerDevice(@NotNull Continuation<? super RegisterDeviceResult> continuation);

    void revokeRefreshToken(@Nullable String refreshToken, @Nullable TelemetryEventKey telemetryEventKey, @NotNull String info);

    boolean saveLegacyStreamingToken(@NotNull Token token, @Nullable TelemetryEventKey eventKey);

    void setSSOIdToken(@Nullable String token);

    boolean storeGuest(@NotNull Guest guest, @Nullable TelemetryEventKey telemetryEventKey);

    @Nullable
    Object storeSimplifiedLogin(@NotNull OIDCResult oIDCResult, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super Boolean> continuation);

    @NotNull
    List<Pair<String, String>> telemetryStateSnapshot();

    @Nullable
    Object updateGuest(@NotNull UpdateGuestRequest updateGuestRequest, @Nullable IdentityOptions identityOptions, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super ServiceGuestResult> continuation);

    @Nullable
    Object updateMarketing(@NotNull InlineNewsletterDetail inlineNewsletterDetail, @Nullable IdentityOptions identityOptions, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super MarketingResult> continuation);

    @Nullable
    Object upgradeLegacyStreamingToken(@NotNull String str, @NotNull Token token, @Nullable TelemetryEventKey telemetryEventKey, @Nullable String str2, @NotNull Continuation<? super TokenResult> continuation);

    @Nullable
    Object upgradeLegacyStreamingTokenIfPresent(@Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    User user();

    <T> T withCommitLock(@NotNull Function0<? extends T> block);
}
