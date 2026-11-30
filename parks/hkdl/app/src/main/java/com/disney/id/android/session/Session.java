package com.disney.id.android.session;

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
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.uxproxy.UXProxyConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import ln0.h0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH&¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\bH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cJ(\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H¦@¢\u0006\u0004\b \u0010!J(\u0010#\u001a\u00020\"2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H¦@¢\u0006\u0004\b#\u0010!J<\u0010'\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020$2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0004\b'\u0010(J'\u0010*\u001a\u00020)2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH&¢\u0006\u0004\b*\u0010+J\u001b\u0010,\u001a\u00020\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\b,\u0010-J\u001b\u0010/\u001a\u00020\u00062\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\b/\u0010-J\u001b\u00100\u001a\u00020\u00062\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\b0\u0010-J\u001b\u00101\u001a\u00020\u00062\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\b1\u0010-J\u001b\u00102\u001a\u00020\u00062\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\b2\u0010-J\u001b\u00103\u001a\u00020)2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\b3\u00104J'\u00108\u001a\u00020\u00062\n\u00107\u001a\u000605j\u0002`62\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\b8\u00109J0\u0010=\u001a\u00020<2\u0006\u0010:\u001a\u00020$2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010;\u001a\u0004\u0018\u00010$H¦@¢\u0006\u0004\b=\u0010>J4\u0010?\u001a\u00020<2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010;\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010$H¦@¢\u0006\u0004\b?\u0010@J(\u0010B\u001a\u00020A2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0004\bB\u0010CJ>\u0010I\u001a\u00020H2\u0006\u0010D\u001a\u00020$2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020F0E2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0004\bI\u0010JJ\u0010\u0010L\u001a\u00020KH¦@¢\u0006\u0004\bL\u0010MJ\u0010\u0010O\u001a\u00020NH¦@¢\u0006\u0004\bO\u0010MJ0\u0010R\u001a\u00020\u001f2\u0006\u0010Q\u001a\u00020P2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H¦@¢\u0006\u0004\bR\u0010SJ0\u0010W\u001a\u00020V2\u0006\u0010U\u001a\u00020T2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H¦@¢\u0006\u0004\bW\u0010XJ8\u0010Z\u001a\u00020Y2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$H¦@¢\u0006\u0004\bZ\u0010[J0\u0010]\u001a\u00020<2\u0006\u0010\\\u001a\u00020$2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0004\b]\u0010^J<\u0010_\u001a\u00020<2\u0006\u0010%\u001a\u00020$2\n\u00107\u001a\u000605j\u0002`62\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010;\u001a\u0004\u0018\u00010$H¦@¢\u0006\u0004\b_\u0010`J\u001c\u0010a\u001a\u00020)2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H¦@¢\u0006\u0004\ba\u0010bJ$\u0010e\u001a\u00020\u00062\u0006\u0010d\u001a\u00020c2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H¦@¢\u0006\u0004\be\u0010fJ+\u0010h\u001a\u00020\u00062\u0006\u0010\\\u001a\u00020$2\u0006\u0010g\u001a\u00020$2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0004\bh\u0010iJ\u0011\u0010j\u001a\u0004\u0018\u00010$H&¢\u0006\u0004\bj\u0010kJ\u0019\u0010l\u001a\u00020)2\b\u00107\u001a\u0004\u0018\u00010$H&¢\u0006\u0004\bl\u0010mJ!\u0010o\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0n0EH&¢\u0006\u0004\bo\u0010pJ\u000f\u0010q\u001a\u00020)H&¢\u0006\u0004\bq\u0010rR\u001a\u0010w\u001a\b\u0012\u0004\u0012\u00020t0s8&X¦\u0004¢\u0006\u0006\u001a\u0004\bu\u0010v¨\u0006xÀ\u0006\u0003"}, d2 = {"Lcom/disney/id/android/session/Session;", "", "", "currentSessionEpoch", "()J", "expectedEpoch", "", "advancesSession", "Lkotlin/Function0;", "persist", "Lcom/disney/id/android/session/CommitResult;", "commitIfCurrent", "(JZLkotlin/jvm/functions/Function0;)Lcom/disney/id/android/session/CommitResult;", "T", "block", "withCommitLock", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "isLoggedIn", "()Z", "Lcom/disney/id/android/core/user/User;", IdentityBridge.USER, "()Lcom/disney/id/android/core/user/User;", "Lcom/disney/id/android/core/guest/Guest;", "guest", "()Lcom/disney/id/android/core/guest/Guest;", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "telemetryEventKey", "storeGuest", "(Lcom/disney/id/android/core/guest/Guest;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "identityOptions", "Lcom/disney/id/android/session/ServiceGuestResult;", "refreshGuest", "(Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/session/ServiceUserResult;", "refreshUser", "", "swid", "accessToken", "fetchGuest", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", WebToNativeBridgeBase.LIGHTBOX_EVENT_LOGOUT, "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;)V", "loadGuestFromStorage", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "eventKey", "loadRegisteredDeviceFromStorage", "loadDeviceTokenFromStorage", "loadStreamingGrantFromStorage", "loadStreamingTokenFromStorage", "clearLegacyStreamingToken", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;)V", "Lcom/disney/id/android/model/Token;", "Lcom/disney/id/android/model/StreamingToken;", "token", "saveLegacyStreamingToken", "(Lcom/disney/id/android/model/Token;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "refreshTokenString", "sourceEventInfo", "Lcom/disney/id/android/session/TokenResult;", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "(Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshTokenInStorage", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/session/ConsentTokenResult;", "getConsentToken", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reason", "", "Lcom/disney/id/android/model/MagicLinkClaim;", "additionalClaims", "Lcom/disney/id/android/session/GenerateMagicLinkResult;", "generateMagicLink", "(Ljava/lang/String;Ljava/util/List;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/core/deviceregistration/Fingerprint;", "buildFingerprint", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/session/RegisterDeviceResult;", "registerDevice", "Lcom/disney/id/android/model/UpdateGuestRequest;", "guestUpdates", "updateGuest", "(Lcom/disney/id/android/model/UpdateGuestRequest;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/model/InlineNewsletterDetail;", "updateDetails", "Lcom/disney/id/android/session/MarketingResult;", "updateMarketing", "(Lcom/disney/id/android/model/InlineNewsletterDetail;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/session/CheckAuthorizationResult;", "checkAuthorization", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", IdentityBiometricSupport.LOGIN_VALUE, "exchangeSSOToken", "(Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upgradeLegacyStreamingToken", "(Ljava/lang/String;Lcom/disney/id/android/model/Token;Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upgradeLegacyStreamingTokenIfPresent", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/core/oidc/OIDCResult;", "oidcResult", "storeSimplifiedLogin", "(Lcom/disney/id/android/core/oidc/OIDCResult;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ssoToken", "persistSSOTokenForBiometrics", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "currentSSOIdToken", "()Ljava/lang/String;", "setSSOIdToken", "(Ljava/lang/String;)V", "Lkotlin/Pair;", "telemetryStateSnapshot", "()Ljava/util/List;", "close", "()V", "Lln0/h0;", "Lcom/disney/id/android/core/state/IdentityEvent;", "getEventFlow", "()Lln0/h0;", "eventFlow", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Session {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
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

    static /* synthetic */ Object refreshToken$default(Session session, String str, TelemetryEventKey telemetryEventKey, String str2, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshToken");
        }
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return session.refreshToken(str, telemetryEventKey, str2, continuation);
    }

    static /* synthetic */ Object refreshTokenInStorage$default(Session session, TelemetryEventKey telemetryEventKey, String str, String str2, Continuation continuation, int i, Object obj) {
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
        return session.refreshTokenInStorage(telemetryEventKey, str, str2, continuation);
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

    Object buildFingerprint(Continuation<? super Fingerprint> continuation);

    Object checkAuthorization(TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, String str, String str2, Continuation<? super CheckAuthorizationResult> continuation);

    void clearLegacyStreamingToken(TelemetryEventKey eventKey);

    void close();

    CommitResult commitIfCurrent(long expectedEpoch, boolean advancesSession, Function0<Boolean> persist);

    String currentSSOIdToken();

    long currentSessionEpoch();

    Object exchangeSSOToken(String str, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, Continuation<? super TokenResult> continuation);

    Object fetchGuest(String str, String str2, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, Continuation<? super ServiceGuestResult> continuation);

    Object generateMagicLink(String str, List<MagicLinkClaim> list, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, Continuation<? super GenerateMagicLinkResult> continuation);

    Object getConsentToken(TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, Continuation<? super ConsentTokenResult> continuation);

    h0<IdentityEvent> getEventFlow();

    Guest guest();

    boolean isLoggedIn();

    boolean loadDeviceTokenFromStorage(TelemetryEventKey eventKey);

    boolean loadGuestFromStorage(TelemetryEventKey telemetryEventKey);

    boolean loadRegisteredDeviceFromStorage(TelemetryEventKey eventKey);

    boolean loadStreamingGrantFromStorage(TelemetryEventKey eventKey);

    boolean loadStreamingTokenFromStorage(TelemetryEventKey eventKey);

    void logout(TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions);

    boolean persistSSOTokenForBiometrics(String loginValue, String ssoToken, TelemetryEventKey telemetryEventKey);

    Object refreshGuest(IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey, Continuation<? super ServiceGuestResult> continuation);

    Object refreshToken(String str, TelemetryEventKey telemetryEventKey, String str2, Continuation<? super TokenResult> continuation);

    Object refreshTokenInStorage(TelemetryEventKey telemetryEventKey, String str, String str2, Continuation<? super TokenResult> continuation);

    Object refreshUser(IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey, Continuation<? super ServiceUserResult> continuation);

    Object registerDevice(Continuation<? super RegisterDeviceResult> continuation);

    boolean saveLegacyStreamingToken(Token token, TelemetryEventKey eventKey);

    void setSSOIdToken(String token);

    boolean storeGuest(Guest guest, TelemetryEventKey telemetryEventKey);

    Object storeSimplifiedLogin(OIDCResult oIDCResult, TelemetryEventKey telemetryEventKey, Continuation<? super Boolean> continuation);

    List<Pair<String, String>> telemetryStateSnapshot();

    Object updateGuest(UpdateGuestRequest updateGuestRequest, IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey, Continuation<? super ServiceGuestResult> continuation);

    Object updateMarketing(InlineNewsletterDetail inlineNewsletterDetail, IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey, Continuation<? super MarketingResult> continuation);

    Object upgradeLegacyStreamingToken(String str, Token token, TelemetryEventKey telemetryEventKey, String str2, Continuation<? super TokenResult> continuation);

    Object upgradeLegacyStreamingTokenIfPresent(TelemetryEventKey telemetryEventKey, Continuation<? super Unit> continuation);

    User user();

    <T> T withCommitLock(Function0<? extends T> block);
}
