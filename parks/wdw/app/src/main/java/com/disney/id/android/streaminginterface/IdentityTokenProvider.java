package com.disney.id.android.streaminginterface;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Identity;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.bridge.IdentityBridgeKt;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.state.IdentityState;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.core.token.AccessTokenType;
import com.disney.id.android.core.token.ErrorResponsesList;
import com.disney.id.android.core.token.ErrorsResponseVariant;
import com.disney.id.android.core.token.JWT;
import com.disney.id.android.core.token.RefreshTokenErrorHelperKt;
import com.disney.id.android.core.token.RefreshTokenErrorResponseVariant;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.core.token.TokenHolder;
import com.disney.id.android.core.utilities.ServerTimeHolder;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.error.IdentitySDKError;
import com.disney.id.android.error.IdentitySDKErrorCode;
import com.disney.id.android.error.InternalSDKError;
import com.disney.id.android.error.InternalSDKErrorKt;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.extensions.SIResultExtensionsKt;
import com.disney.id.android.extensions.SiteConfigExtensionsKt;
import com.disney.id.android.model.CommonError;
import com.disney.id.android.model.DeviceRegistrationStrategy;
import com.disney.id.android.model.Grant;
import com.disney.id.android.model.SIResult;
import com.disney.id.android.model.SiteConfig;
import com.disney.id.android.model.StreamingTokenKt;
import com.disney.id.android.network.Error;
import com.disney.id.android.network.ErrorExtensions;
import com.disney.id.android.network.GraphNetworkError;
import com.disney.id.android.network.NetworkErrorResponse;
import com.disney.id.android.network.OrchestrationResponse;
import com.disney.id.android.session.CommitResult;
import com.disney.id.android.session.RevokeInfo;
import com.disney.id.android.session.ServiceGuestResult;
import com.disney.id.android.session.Session;
import com.disney.id.android.session.TokenResult;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.EventAction;
import com.disney.id.android.telemetry.LogoutReason;
import com.disney.id.android.telemetry.LogoutSource;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001:\u0001fB[\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0001\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0086@¢\u0006\u0002\u0010\u001bJ\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0019J\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0019H\u0086@¢\u0006\u0002\u0010\u001bJ\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00192\u0006\u0010 \u001a\u00020!H\u0080@¢\u0006\u0004\b\"\u0010#J&\u0010$\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020&2\u0006\u0010 \u001a\u00020!2\u0006\u0010'\u001a\u00020&H\u0082@¢\u0006\u0002\u0010(J \u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u00192\b\u0010+\u001a\u0004\u0018\u00010\u001a2\b\u0010,\u001a\u0004\u0018\u00010\u001dJ(\u0010-\u001a\b\u0012\u0004\u0012\u00020*0\u00192\b\u0010,\u001a\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020!H\u0080@¢\u0006\u0004\b.\u0010/J\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020*0\u0019H\u0086@¢\u0006\u0002\u0010\u001bJ\b\u00101\u001a\u0004\u0018\u00010\u001dJ\b\u00102\u001a\u0004\u0018\u00010\u001dJ\u0012\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u000106H\u0002J\"\u00107\u001a\u0002082\u0006\u0010 \u001a\u00020!2\b\b\u0002\u00109\u001a\u00020&2\b\b\u0002\u0010:\u001a\u00020&J$\u0010;\u001a\u00020<2\u0006\u0010 \u001a\u00020!2\b\b\u0002\u00109\u001a\u00020&2\b\b\u0002\u0010:\u001a\u00020&H\u0002J\"\u0010=\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!2\u0006\u0010>\u001a\u00020\u001d2\b\b\u0002\u0010?\u001a\u000204H\u0002J\u001e\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00192\u0006\u0010 \u001a\u00020!2\u0006\u0010,\u001a\u00020\u001dH\u0002J6\u0010A\u001a\u00020<2\u0006\u0010 \u001a\u00020!2\b\b\u0002\u00109\u001a\u00020&2\b\b\u0002\u0010:\u001a\u00020&2\u0010\b\u0002\u0010B\u001a\n\u0018\u00010Cj\u0004\u0018\u0001`DH\u0002J4\u0010E\u001a\u0002082\u0006\u0010 \u001a\u00020!2\b\b\u0002\u00109\u001a\u00020&2\b\b\u0002\u0010:\u001a\u00020&2\u0010\b\u0002\u0010B\u001a\n\u0018\u00010Cj\u0004\u0018\u0001`DJ\u0018\u0010F\u001a\u00020<2\u0006\u0010G\u001a\u0002062\u0006\u0010 \u001a\u00020!H\u0002J\u0018\u0010H\u001a\u00020I2\u0006\u0010 \u001a\u00020!H\u0080@¢\u0006\u0004\bJ\u0010#J\u0018\u0010K\u001a\u0002042\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020!H\u0002J\u0018\u0010L\u001a\u0002042\u0006\u0010,\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!H\u0002J&\u0010M\u001a\b\u0012\u0004\u0012\u00020*0\u00192\b\u0010,\u001a\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020!H\u0082@¢\u0006\u0002\u0010/J\u0018\u0010N\u001a\u0002042\u0006\u0010,\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!H\u0002J6\u0010O\u001a\b\u0012\u0004\u0012\u00020P0\u00192\u0006\u0010,\u001a\u00020\u001d2\b\u0010Q\u001a\u0004\u0018\u00010&2\u0006\u0010 \u001a\u00020!2\u0006\u0010'\u001a\u00020&H\u0082@¢\u0006\u0002\u0010RJ$\u0010S\u001a\b\u0012\u0004\u0012\u00020T0\u00192\u0006\u0010U\u001a\u00020P2\u0006\u0010 \u001a\u00020!H\u0082@¢\u0006\u0002\u0010VJ\u0010\u0010W\u001a\u00020<2\u0006\u0010 \u001a\u00020!H\u0002J.\u0010X\u001a\b\u0012\u0004\u0012\u00020Y0\u00192\u0006\u0010\u0012\u001a\u00020&2\b\u0010Z\u001a\u0004\u0018\u00010&2\u0006\u0010 \u001a\u00020!H\u0082@¢\u0006\u0002\u0010[J\u001e\u0010\\\u001a\b\u0012\u0004\u0012\u00020&0\u00192\u0006\u0010U\u001a\u00020P2\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010]\u001a\u00020^2\u0006\u0010 \u001a\u00020!H\u0002J \u0010_\u001a\u0002042\u0006\u0010`\u001a\u00020Y2\u0006\u0010U\u001a\u00020P2\u0006\u0010 \u001a\u00020!H\u0002J \u0010a\u001a\u0002042\u0006\u0010`\u001a\u00020Y2\u0006\u0010U\u001a\u00020P2\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010b\u001a\u00020*2\u0006\u0010 \u001a\u00020!H\u0002J\b\u0010c\u001a\u000204H\u0002J\b\u0010d\u001a\u000204H\u0002J\u0016\u0010e\u001a\b\u0012\u0004\u0012\u00020*0\u00192\u0006\u0010 \u001a\u00020!H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006g"}, d2 = {"Lcom/disney/id/android/streaminginterface/IdentityTokenProvider;", C4Constants.LogDomain.DEFAULT, "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "session", "Lcom/disney/id/android/session/Session;", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "tokenHolder", "Lcom/disney/id/android/core/token/TokenHolder;", "secureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "deviceHolder", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "siteConfigHolder", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "swid", "Lcom/disney/id/android/core/swid/SWID;", "serverTimeHolder", "Lcom/disney/id/android/core/utilities/ServerTimeHolder;", "<init>", "(Lcom/disney/id/android/core/configuration/IdentityConfig;Lcom/disney/id/android/session/Session;Lcom/disney/id/android/telemetry/Telemetry;Lcom/disney/id/android/core/logging/Stumper;Lcom/disney/id/android/core/token/TokenHolder;Lcom/disney/id/android/storage/LocalStorage;Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;Lcom/disney/id/android/core/scalp/SiteConfigHolder;Lcom/disney/id/android/core/swid/SWID;Lcom/disney/id/android/core/utilities/ServerTimeHolder;)V", "getGrant", "Lcom/disney/id/android/model/SIResult;", "Lcom/disney/id/android/model/Grant;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProviderTokenWithoutRefresh", "Lcom/disney/id/android/model/Token;", "getProviderToken", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "eventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "refreshToken$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshCurrentToken", "Lcom/disney/id/android/session/TokenResult;", C4Constants.LogDomain.DEFAULT, "sourceEventInfo", "(Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setDevice", C4Constants.LogDomain.DEFAULT, "grant", "token", "setAuthenticatedToken", "setAuthenticatedToken$IdentitySDK_release", "(Lcom/disney/id/android/model/Token;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetGrant", "getAuthenticatedToken", "getDeviceToken", "isAuthenticationExpired", C4Constants.LogDomain.DEFAULT, "error", "Lcom/disney/id/android/error/InternalSDKError;", "handleAuthenticationExpiredError", "Lcom/disney/id/android/error/IdentitySDKError;", "message", OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO, "handleNotLoggedInError", "Lcom/disney/id/android/model/CommonError;", "handleDegradedStateRefreshFailure", "cachedToken", "telemetryAlreadyAdded", "handleProviderTokenSuccess", "handleMissingTokenError", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "internalHandleMissingTokenError", "mapInternalErrorToCommonError", "internalError", "getTokenWithRefreshIfNeeded", "Lcom/disney/id/android/streaminginterface/TokenLookupResult;", "getTokenWithRefreshIfNeeded$IdentitySDK_release", "processGrant", "processDeviceToken", "processAuthenticatedToken", "validateAuthenticatedToken", "attemptLegacyStreamingTokenUpgrade", "Lcom/disney/id/android/core/token/Token;", "tokenSubject", "(Lcom/disney/id/android/model/Token;Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshIdentityTokenIfNeeded", "Lcom/disney/id/android/streaminginterface/IdentityTokenProvider$RefreshOutcome;", "identityToken", "(Lcom/disney/id/android/core/token/Token;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshFailedError", "getGuest", "Lcom/disney/id/android/core/guest/Guest;", "accessToken", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSwid", "handleMissingSwid", "Lcom/disney/id/android/model/SIResult$Failure;", "persistAuthenticatedSession", IdentityBridge.GUEST, "saveTokenAndGuest", "clearDeviceTokens", UXProxyConstants.Telemetry.HAS_DEVICE_TOKEN_KEY, "hasStreamingToken", "validateGrantUpdateWithAuthenticatedToken", "RefreshOutcome", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nIdentityTokenProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityTokenProvider.kt\ncom/disney/id/android/streaminginterface/IdentityTokenProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IdentitySession.kt\ncom/disney/id/android/session/IdentitySessionKt\n+ 4 LocalStorage.kt\ncom/disney/id/android/storage/LocalStorageKt\n+ 5 SIResultExtensions.kt\ncom/disney/id/android/extensions/SIResultExtensionsKt\n*L\n1#1,1291:1\n1#2:1292\n2688#3,8:1293\n91#4:1301\n91#4:1302\n91#4:1307\n14#5,4:1303\n*S KotlinDebug\n*F\n+ 1 IdentityTokenProvider.kt\ncom/disney/id/android/streaminginterface/IdentityTokenProvider\n*L\n613#1:1293,8\n792#1:1301\n816#1:1302\n1158#1:1307\n861#1:1303,4\n*E\n"})
public final class IdentityTokenProvider {
    public static final int $stable = 8;

    @NotNull
    private final RegisteredDeviceHolder deviceHolder;

    @NotNull
    private final IdentityConfig identityConfig;

    @NotNull
    private final LocalStorage secureStorage;

    @NotNull
    private final ServerTimeHolder serverTimeHolder;

    @NotNull
    private final Session session;

    @NotNull
    private final SiteConfigHolder siteConfigHolder;

    @NotNull
    private final Stumper stumper;

    @NotNull
    private final SWID swid;

    @NotNull
    private final Telemetry telemetry;

    @NotNull
    private final TokenHolder tokenHolder;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/streaminginterface/IdentityTokenProvider$RefreshOutcome;", C4Constants.LogDomain.DEFAULT, "token", "Lcom/disney/id/android/core/token/Token;", "refreshed", C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/id/android/core/token/Token;Z)V", "getToken", "()Lcom/disney/id/android/core/token/Token;", "getRefreshed", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    static final /* data */ class RefreshOutcome {
        private final boolean refreshed;

        @NotNull
        private final Token token;

        public RefreshOutcome(@NotNull Token token, boolean z) {
            Intrinsics.checkNotNullParameter(token, "token");
            this.token = token;
            this.refreshed = z;
        }

        public static /* synthetic */ RefreshOutcome copy$default(RefreshOutcome refreshOutcome, Token token, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                token = refreshOutcome.token;
            }
            if ((i & 2) != 0) {
                z = refreshOutcome.refreshed;
            }
            return refreshOutcome.copy(token, z);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Token getToken() {
            return this.token;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getRefreshed() {
            return this.refreshed;
        }

        @NotNull
        public final RefreshOutcome copy(@NotNull Token token, boolean refreshed) {
            Intrinsics.checkNotNullParameter(token, "token");
            return new RefreshOutcome(token, refreshed);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RefreshOutcome)) {
                return false;
            }
            RefreshOutcome refreshOutcome = (RefreshOutcome) other;
            return Intrinsics.areEqual(this.token, refreshOutcome.token) && this.refreshed == refreshOutcome.refreshed;
        }

        public final boolean getRefreshed() {
            return this.refreshed;
        }

        @NotNull
        public final Token getToken() {
            return this.token;
        }

        public int hashCode() {
            return (this.token.hashCode() * 31) + Boolean.hashCode(this.refreshed);
        }

        @NotNull
        public String toString() {
            return "RefreshOutcome(token=" + this.token + ", refreshed=" + this.refreshed + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeviceRegistrationStrategy.values().length];
            try {
                iArr[DeviceRegistrationStrategy.UNIFIED_REGISTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceRegistrationStrategy.UPGRADE_TO_UNIFIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeviceRegistrationStrategy.STREAMING_REGISTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DeviceRegistrationStrategy.BOTH_REGISTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.streaminginterface.IdentityTokenProvider$attemptLegacyStreamingTokenUpgrade$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.streaminginterface.IdentityTokenProvider", f = "IdentityTokenProvider.kt", i = {0, 0, 0, 0, 0, 0}, l = {994}, m = "attemptLegacyStreamingTokenUpgrade", n = {"token", "tokenSubject", "eventKey", "sourceEventInfo", "attemptUpgradeTelemetryEventKey", "resolvedSwid"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityTokenProvider.this.attemptLegacyStreamingTokenUpgrade(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.streaminginterface.IdentityTokenProvider$getGuest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.streaminginterface.IdentityTokenProvider", f = "IdentityTokenProvider.kt", i = {0, 0, 0}, l = {1090}, m = "getGuest", n = {"swid", "accessToken", "eventKey"}, s = {"L$0", "L$1", "L$2"})
    static final class C01521 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C01521(Continuation<? super C01521> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityTokenProvider.this.getGuest(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.streaminginterface.IdentityTokenProvider$getProviderToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.streaminginterface.IdentityTokenProvider", f = "IdentityTokenProvider.kt", i = {0}, l = {229}, m = "getProviderToken", n = {"eventKey"}, s = {"L$0"})
    static final class C01531 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01531(Continuation<? super C01531> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityTokenProvider.this.getProviderToken(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.streaminginterface.IdentityTokenProvider$processAuthenticatedToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.streaminginterface.IdentityTokenProvider", f = "IdentityTokenProvider.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {860, 863, 870}, m = "processAuthenticatedToken", n = {"token", "eventKey", "identityToken", "accessJwt", "token", "eventKey", "identityToken", "accessJwt", "token", "eventKey", "identityToken", "accessJwt", "tokenResult"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C01541 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C01541(Continuation<? super C01541> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityTokenProvider.this.processAuthenticatedToken(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.streaminginterface.IdentityTokenProvider$processAuthenticatedToken$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/disney/id/android/model/SIResult;", C4Constants.LogDomain.DEFAULT, "outcome", "Lcom/disney/id/android/streaminginterface/IdentityTokenProvider$RefreshOutcome;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.streaminginterface.IdentityTokenProvider$processAuthenticatedToken$2", f = "IdentityTokenProvider.kt", i = {0, 0, 0}, l = {873}, m = "invokeSuspend", n = {"outcome", "refreshedToken", "expectedEpoch"}, s = {"L$0", "L$1", "J$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<RefreshOutcome, Continuation<? super SIResult<? extends Unit>>, Object> {
        final /* synthetic */ TelemetryEventKey $eventKey;
        long J$0;
        /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.disney.id.android.streaminginterface.IdentityTokenProvider$processAuthenticatedToken$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/disney/id/android/model/SIResult;", C4Constants.LogDomain.DEFAULT, "intendedSwid", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.id.android.streaminginterface.IdentityTokenProvider$processAuthenticatedToken$2$1", f = "IdentityTokenProvider.kt", i = {0, 1}, l = {874, 874}, m = "invokeSuspend", n = {"intendedSwid", "intendedSwid"}, s = {"L$0", "L$0"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super SIResult<? extends Unit>>, Object> {
            final /* synthetic */ TelemetryEventKey $eventKey;
            final /* synthetic */ long $expectedEpoch;
            final /* synthetic */ RefreshOutcome $outcome;
            final /* synthetic */ Token $refreshedToken;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ IdentityTokenProvider this$0;

            /* JADX INFO: renamed from: com.disney.id.android.streaminginterface.IdentityTokenProvider$processAuthenticatedToken$2$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/disney/id/android/model/SIResult;", C4Constants.LogDomain.DEFAULT, IdentityBridge.GUEST, "Lcom/disney/id/android/core/guest/Guest;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.id.android.streaminginterface.IdentityTokenProvider$processAuthenticatedToken$2$1$1", f = "IdentityTokenProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00181 extends SuspendLambda implements Function2<Guest, Continuation<? super SIResult<? extends Unit>>, Object> {
                final /* synthetic */ TelemetryEventKey $eventKey;
                final /* synthetic */ long $expectedEpoch;
                final /* synthetic */ String $intendedSwid;
                final /* synthetic */ RefreshOutcome $outcome;
                final /* synthetic */ Token $refreshedToken;
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ IdentityTokenProvider this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00181(IdentityTokenProvider identityTokenProvider, String str, Token token, TelemetryEventKey telemetryEventKey, RefreshOutcome refreshOutcome, long j, Continuation<? super C00181> continuation) {
                    super(2, continuation);
                    this.this$0 = identityTokenProvider;
                    this.$intendedSwid = str;
                    this.$refreshedToken = token;
                    this.$eventKey = telemetryEventKey;
                    this.$outcome = refreshOutcome;
                    this.$expectedEpoch = j;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final CommitResult invokeSuspend$lambda$1(final IdentityTokenProvider identityTokenProvider, final Token token, final TelemetryEventKey telemetryEventKey, RefreshOutcome refreshOutcome, long j, final Guest guest) {
                    JWT accessJWT$IdentitySDK_release;
                    Guest guest2 = identityTokenProvider.session.guest();
                    Token token2 = guest2 != null ? guest2.getToken() : null;
                    if (token2 == null || !token2.provablySupersedes$IdentitySDK_release(token, identityTokenProvider.serverTimeHolder.correctedNowSeconds())) {
                        String subject = (token2 == null || (accessJWT$IdentitySDK_release = token2.getAccessJWT$IdentitySDK_release()) == null) ? null : accessJWT$IdentitySDK_release.getSubject();
                        JWT accessJWT$IdentitySDK_release2 = token.getAccessJWT$IdentitySDK_release();
                        return identityTokenProvider.session.commitIfCurrent(j, !Intrinsics.areEqual(subject, accessJWT$IdentitySDK_release2 != null ? accessJWT$IdentitySDK_release2.getSubject() : null), new Function0() { // from class: com.disney.id.android.streaminginterface.d
                            public final Object invoke() {
                                return Boolean.valueOf(IdentityTokenProvider.access$persistAuthenticatedSession(identityTokenProvider, guest, token, telemetryEventKey));
                            }
                        });
                    }
                    Telemetry.appendCodes$default(identityTokenProvider.telemetry, telemetryEventKey, null, null, "skipped(stale_handed_token)", null, null, 54, null);
                    if (refreshOutcome.getRefreshed()) {
                        identityTokenProvider.session.revokeRefreshToken(token.getRefreshToken$IdentitySDK_release(), telemetryEventKey, RevokeInfo.STALE_ROTATED_TOKEN);
                    }
                    return CommitResult.Committed.INSTANCE;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00181 c00181 = new C00181(this.this$0, this.$intendedSwid, this.$refreshedToken, this.$eventKey, this.$outcome, this.$expectedEpoch, continuation);
                    c00181.L$0 = obj;
                    return c00181;
                }

                public final Object invoke(Guest guest, Continuation<? super SIResult<Unit>> continuation) {
                    return create(guest, continuation).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                    final Guest guest = (Guest) this.L$0;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Session session = this.this$0.session;
                    final IdentityTokenProvider identityTokenProvider = this.this$0;
                    final Token token = this.$refreshedToken;
                    final TelemetryEventKey telemetryEventKey = this.$eventKey;
                    final RefreshOutcome refreshOutcome = this.$outcome;
                    final long j = this.$expectedEpoch;
                    CommitResult commitResult = (CommitResult) session.withCommitLock(new Function0() { // from class: com.disney.id.android.streaminginterface.e
                        public final Object invoke() {
                            return IdentityTokenProvider.AnonymousClass2.AnonymousClass1.C00181.invokeSuspend$lambda$1(identityTokenProvider, token, telemetryEventKey, refreshOutcome, j, guest);
                        }
                    });
                    if (Intrinsics.areEqual(commitResult, CommitResult.Committed.INSTANCE)) {
                        return new SIResult.Success(Unit.INSTANCE);
                    }
                    if (Intrinsics.areEqual(commitResult, CommitResult.Stale.INSTANCE)) {
                        return Intrinsics.areEqual(this.this$0.swid.get(), this.$intendedSwid) ? new SIResult.Success(Unit.INSTANCE) : new SIResult.Failure(IdentitySDKErrorExtensionsKt.toCommonError(new IdentitySDKError(IdentitySDKErrorCode.INVALID_STATE, "Session changed during setAuthenticatedToken")));
                    }
                    if (Intrinsics.areEqual(commitResult, CommitResult.PersistFailed.INSTANCE)) {
                        return new SIResult.Failure(IdentitySDKErrorExtensionsKt.toCommonError(new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, "Failed to save guest token")));
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(IdentityTokenProvider identityTokenProvider, Token token, TelemetryEventKey telemetryEventKey, RefreshOutcome refreshOutcome, long j, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = identityTokenProvider;
                this.$refreshedToken = token;
                this.$eventKey = telemetryEventKey;
                this.$outcome = refreshOutcome;
                this.$expectedEpoch = j;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$refreshedToken, this.$eventKey, this.$outcome, this.$expectedEpoch, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                String str = (String) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    IdentityTokenProvider identityTokenProvider = this.this$0;
                    String accessToken = this.$refreshedToken.getAccessToken();
                    TelemetryEventKey telemetryEventKey = this.$eventKey;
                    this.L$0 = str;
                    this.label = 1;
                    obj = identityTokenProvider.getGuest(str, accessToken, telemetryEventKey, this);
                    if (obj != coroutine_suspended) {
                    }
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                C00181 c00181 = new C00181(this.this$0, str, this.$refreshedToken, this.$eventKey, this.$outcome, this.$expectedEpoch, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.label = 2;
                Object objFlatMap = SIResultExtensionsKt.flatMap((SIResult) obj, c00181, this);
                return objFlatMap == coroutine_suspended ? coroutine_suspended : objFlatMap;
            }

            public final Object invoke(String str, Continuation<? super SIResult<Unit>> continuation) {
                return create(str, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(TelemetryEventKey telemetryEventKey, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$eventKey = telemetryEventKey;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = IdentityTokenProvider.this.new AnonymousClass2(this.$eventKey, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(RefreshOutcome refreshOutcome, Continuation<? super SIResult<Unit>> continuation) {
            return create(refreshOutcome, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            RefreshOutcome refreshOutcome = (RefreshOutcome) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Token token = refreshOutcome.getToken();
            long jCurrentSessionEpoch = IdentityTokenProvider.this.session.currentSessionEpoch();
            SIResult swid = IdentityTokenProvider.this.getSwid(token, this.$eventKey);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(IdentityTokenProvider.this, token, this.$eventKey, refreshOutcome, jCurrentSessionEpoch, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(refreshOutcome);
            this.L$1 = SpillingKt.nullOutSpilledVariable(token);
            this.J$0 = jCurrentSessionEpoch;
            this.label = 1;
            Object objFlatMap = SIResultExtensionsKt.flatMap(swid, anonymousClass1, this);
            return objFlatMap == coroutine_suspended ? coroutine_suspended : objFlatMap;
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.streaminginterface.IdentityTokenProvider$refreshIdentityTokenIfNeeded$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.streaminginterface.IdentityTokenProvider", f = "IdentityTokenProvider.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {1069, 1077}, m = "refreshIdentityTokenIfNeeded", n = {"identityToken", "eventKey", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "storedToken", "handedSubject", "storedSubject", "legacyStreamingTokenPending", "sameAccount", "deferToStoredRefresh", "identityToken", "eventKey", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "storedToken", "handedSubject", "storedSubject", "legacyStreamingTokenPending", "sameAccount", "deferToStoredRefresh"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2"})
    static final class C01551 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C01551(Continuation<? super C01551> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityTokenProvider.this.refreshIdentityTokenIfNeeded(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.streaminginterface.IdentityTokenProvider$resetGrant$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.streaminginterface.IdentityTokenProvider", f = "IdentityTokenProvider.kt", i = {0, 0, 0}, l = {556}, m = "resetGrant", n = {"eventKey", "siteConfig", "strategy"}, s = {"L$0", "L$1", "L$2"})
    static final class C01561 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C01561(Continuation<? super C01561> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityTokenProvider.this.resetGrant(this);
        }
    }

    @Inject
    public IdentityTokenProvider(@NotNull IdentityConfig identityConfig, @NotNull Session session, @NotNull Telemetry telemetry, @NotNull Stumper stumper, @NotNull TokenHolder tokenHolder, @Named(DIModule.SECURE_STORAGE) @NotNull LocalStorage localStorage, @NotNull RegisteredDeviceHolder registeredDeviceHolder, @NotNull SiteConfigHolder siteConfigHolder, @NotNull SWID swid, @NotNull ServerTimeHolder serverTimeHolder) {
        Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(tokenHolder, "tokenHolder");
        Intrinsics.checkNotNullParameter(localStorage, "secureStorage");
        Intrinsics.checkNotNullParameter(registeredDeviceHolder, "deviceHolder");
        Intrinsics.checkNotNullParameter(siteConfigHolder, "siteConfigHolder");
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(serverTimeHolder, "serverTimeHolder");
        this.identityConfig = identityConfig;
        this.session = session;
        this.telemetry = telemetry;
        this.stumper = stumper;
        this.tokenHolder = tokenHolder;
        this.secureStorage = localStorage;
        this.deviceHolder = registeredDeviceHolder;
        this.siteConfigHolder = siteConfigHolder;
        this.swid = swid;
        this.serverTimeHolder = serverTimeHolder;
    }

    public static final /* synthetic */ boolean access$persistAuthenticatedSession(IdentityTokenProvider identityTokenProvider, Guest guest, Token token, TelemetryEventKey telemetryEventKey) {
        return identityTokenProvider.persistAuthenticatedSession(guest, token, telemetryEventKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object attemptLegacyStreamingTokenUpgrade(com.disney.id.android.model.Token token, String str, TelemetryEventKey telemetryEventKey, String str2, Continuation<? super SIResult<Token>> continuation) {
        AnonymousClass1 anonymousClass1;
        com.disney.id.android.model.Token token2;
        TelemetryEventKey telemetryEventKey2;
        IdentitySDKError identitySDKError;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objUpgradeLegacyStreamingToken = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objUpgradeLegacyStreamingToken);
            Stumper.d$default(this.stumper, "IdentityTokenProvider", "Detected legacy streaming token, attempting OAuth refresh upgrade", LogCategory.STREAMING_INTERFACE, null, 8, null);
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(this.telemetry, telemetryEventKey.getConversationId(), EventAction.LOG_MIGRATE_TOKEN, null, null, null, false, null, null, 252, null);
            String str3 = str == null ? this.swid.get() : str;
            Session session = this.session;
            anonymousClass2.L$0 = token;
            anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(telemetryEventKey);
            anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass2.L$4 = telemetryEventKeyStartEvent$default;
            anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(str3);
            anonymousClass2.label = 1;
            objUpgradeLegacyStreamingToken = session.upgradeLegacyStreamingToken(str3, token, telemetryEventKeyStartEvent$default, str2, anonymousClass2);
            if (objUpgradeLegacyStreamingToken == coroutine_suspended) {
                return coroutine_suspended;
            }
            token2 = token;
            telemetryEventKey2 = telemetryEventKeyStartEvent$default;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TelemetryEventKey telemetryEventKey3 = (TelemetryEventKey) anonymousClass2.L$4;
            token2 = (com.disney.id.android.model.Token) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objUpgradeLegacyStreamingToken);
            telemetryEventKey2 = telemetryEventKey3;
        }
        TokenResult tokenResult = (TokenResult) objUpgradeLegacyStreamingToken;
        if (tokenResult.getToken() != null) {
            Stumper.d$default(this.stumper, "IdentityTokenProvider", "Legacy streaming token upgrade successful", LogCategory.STREAMING_INTERFACE, null, 8, null);
            this.session.clearLegacyStreamingToken(telemetryEventKey2);
            Telemetry.finishEvent$default(this.telemetry, telemetryEventKey2, null, null, "upgraded(legacy_streaming_token)", false, null, 54, null);
            return new SIResult.Success(tokenResult.getToken());
        }
        if (Identity.INSTANCE.getState().getValue() == IdentityState.DEGRADED) {
            Stumper.w$default(this.stumper, "IdentityTokenProvider", "Legacy streaming token refresh failed while offline (degraded) — persisting for retry", LogCategory.STREAMING_INTERFACE, null, 8, null);
            Boxing.boxBoolean(this.session.saveLegacyStreamingToken(token2, telemetryEventKey2));
        } else {
            Stumper.w$default(this.stumper, "IdentityTokenProvider", "Legacy streaming token refresh failed — not persisting (refresh or bust)", LogCategory.STREAMING_INTERFACE, null, 8, null);
        }
        Telemetry.finishEvent$default(this.telemetry, telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_ADVISORY, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(legacy_streaming_token_upgrade_failed)", false, null, 48, null);
        InternalSDKError error = tokenResult.getError();
        if (error == null || (identitySDKError = InternalSDKErrorKt.toIdentitySDKError(error)) == null) {
            identitySDKError = new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, "Legacy streaming token refresh failed");
        }
        return new SIResult.Failure(IdentitySDKErrorExtensionsKt.toCommonError(identitySDKError));
    }

    private final void clearDeviceTokens(TelemetryEventKey eventKey) {
        if (Identity.INSTANCE.getState().getValue() == IdentityState.DEGRADED) {
            Stumper.d$default(this.stumper, "IdentityTokenProvider", "clearDeviceTokens: Degraded state - allowing token coexistence for offline support", LogCategory.STREAMING_INTERFACE, null, 8, null);
            Telemetry.appendCodes$default(this.telemetry, eventKey, null, null, "degraded(skip_device_token_cleanup)", null, null, 54, null);
            return;
        }
        boolean z = hasDeviceToken() || hasStreamingToken();
        this.tokenHolder.setDeviceToken(null);
        LocalStorage.remove$default(this.secureStorage, IdentityBridgeKt.deviceTokenKey(this.identityConfig), null, 2, null);
        this.tokenHolder.setStreamingToken(null);
        LocalStorage.remove$default(this.secureStorage, IdentityBridgeKt.streamingTokenKey(this.identityConfig), null, 2, null);
        if (!z) {
            Stumper.d$default(this.stumper, "IdentityTokenProvider", "clearDeviceTokens: No device or streaming token to clear", LogCategory.STREAMING_INTERFACE, null, 8, null);
        } else {
            Stumper.d$default(this.stumper, "IdentityTokenProvider", "clearDeviceTokens: Cleared device token and streaming token (orphaned)", LogCategory.STREAMING_INTERFACE, null, 8, null);
            Telemetry.appendCodes$default(this.telemetry, eventKey, null, null, "cleared(device_and_streaming_tokens)", null, null, 54, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object getGuest(String str, String str2, TelemetryEventKey telemetryEventKey, Continuation<? super SIResult<Guest>> continuation) {
        C01521 c01521;
        TelemetryEventKey telemetryEventKey2;
        if (continuation instanceof C01521) {
            c01521 = (C01521) continuation;
            int i = c01521.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01521.label = i - Integer.MIN_VALUE;
            } else {
                c01521 = new C01521(continuation);
            }
        } else {
            c01521 = new C01521(continuation);
        }
        C01521 c01522 = c01521;
        Object objFetchGuest = c01522.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01522.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFetchGuest);
            Session session = this.session;
            c01522.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c01522.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            c01522.L$2 = telemetryEventKey;
            c01522.label = 1;
            objFetchGuest = session.fetchGuest(str, str2, telemetryEventKey, null, c01522);
            if (objFetchGuest == coroutine_suspended) {
                return coroutine_suspended;
            }
            telemetryEventKey2 = telemetryEventKey;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TelemetryEventKey telemetryEventKey3 = (TelemetryEventKey) c01522.L$2;
            ResultKt.throwOnFailure(objFetchGuest);
            telemetryEventKey2 = telemetryEventKey3;
        }
        ServiceGuestResult serviceGuestResult = (ServiceGuestResult) objFetchGuest;
        if (serviceGuestResult.getGuest() != null) {
            return new SIResult.Success(serviceGuestResult.getGuest());
        }
        Telemetry.appendCodes$default(this.telemetry, telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "missing(guest)", null, null, 48, null);
        return new SIResult.Failure(IdentitySDKErrorExtensionsKt.toCommonError(new IdentitySDKError(IdentitySDKErrorCode.GUEST_MISSING, "Failed to fetch guest for swid: No guest found for swid")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.id.android.model.Token getProviderTokenWithoutRefresh$lambda$3$lambda$1(IdentityTokenProvider identityTokenProvider) {
        com.disney.id.android.model.Token authenticatedToken = identityTokenProvider.getAuthenticatedToken();
        return authenticatedToken == null ? identityTokenProvider.getDeviceToken() : authenticatedToken;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SIResult<String> getSwid(Token identityToken, TelemetryEventKey eventKey) {
        JWT accessJWT$IdentitySDK_release = identityToken.getAccessJWT$IdentitySDK_release();
        String subject = accessJWT$IdentitySDK_release != null ? accessJWT$IdentitySDK_release.getSubject() : null;
        return subject != null ? new SIResult.Success(subject) : handleMissingSwid(eventKey);
    }

    public static /* synthetic */ IdentitySDKError handleAuthenticationExpiredError$default(IdentityTokenProvider identityTokenProvider, TelemetryEventKey telemetryEventKey, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "Authentication expired: token refresh requires re-login";
        }
        if ((i & 4) != 0) {
            str2 = "error(authentication_expired_refresh)";
        }
        return identityTokenProvider.handleAuthenticationExpiredError(telemetryEventKey, str, str2);
    }

    private final com.disney.id.android.model.Token handleDegradedStateRefreshFailure(TelemetryEventKey eventKey, com.disney.id.android.model.Token cachedToken, boolean telemetryAlreadyAdded) {
        Stumper.w$default(this.stumper, "IdentityTokenProvider", "Degraded state: refresh failed, returning cached token", LogCategory.STREAMING_INTERFACE, null, 8, null);
        if (!telemetryAlreadyAdded) {
            Telemetry.appendCodes$default(this.telemetry, eventKey, null, null, "degraded(refresh_failed_returning_cached_token)", null, null, 54, null);
        }
        return cachedToken;
    }

    static /* synthetic */ com.disney.id.android.model.Token handleDegradedStateRefreshFailure$default(IdentityTokenProvider identityTokenProvider, TelemetryEventKey telemetryEventKey, com.disney.id.android.model.Token token, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return identityTokenProvider.handleDegradedStateRefreshFailure(telemetryEventKey, token, z);
    }

    private final SIResult.Failure handleMissingSwid(TelemetryEventKey eventKey) {
        Stumper.e$default(this.stumper, "IdentityTokenProvider", "Failed to fetch guest for swid: No swid found in token", LogCategory.STREAMING_INTERFACE, null, 8, null);
        Telemetry.appendCodes$default(this.telemetry, eventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "missing(swid_in_access_token)", null, null, 48, null);
        return new SIResult.Failure(IdentitySDKErrorExtensionsKt.toCommonError(new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "Failed to fetch guest for swid: No swid found in token")));
    }

    private final CommonError handleMissingTokenError(TelemetryEventKey eventKey, String message, String info, Exception exception) {
        return IdentitySDKErrorExtensionsKt.toCommonError(internalHandleMissingTokenError(eventKey, message, info, exception));
    }

    static /* synthetic */ CommonError handleMissingTokenError$default(IdentityTokenProvider identityTokenProvider, TelemetryEventKey telemetryEventKey, String str, String str2, Exception exc, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "Failed to get authenticated or device Token";
        }
        if ((i & 4) != 0) {
            str2 = "error(missing_token)";
        }
        if ((i & 8) != 0) {
            exc = null;
        }
        return identityTokenProvider.handleMissingTokenError(telemetryEventKey, str, str2, exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CommonError handleNotLoggedInError(TelemetryEventKey eventKey, String message, String info) {
        Stumper.d$default(this.stumper, "IdentityTokenProvider", message, LogCategory.STREAMING_INTERFACE, null, 8, null);
        Telemetry.appendCodes$default(this.telemetry, eventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_FORBIDDEN, info, null, null, 48, null);
        return IdentitySDKErrorExtensionsKt.toCommonError(new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, message));
    }

    static /* synthetic */ CommonError handleNotLoggedInError$default(IdentityTokenProvider identityTokenProvider, TelemetryEventKey telemetryEventKey, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "Failed to get authenticated or device Token, not logged in";
        }
        if ((i & 4) != 0) {
            str2 = "error(not_logged_in)";
        }
        return identityTokenProvider.handleNotLoggedInError(telemetryEventKey, str, str2);
    }

    private final SIResult<com.disney.id.android.model.Token> handleProviderTokenSuccess(TelemetryEventKey eventKey, com.disney.id.android.model.Token token) {
        Telemetry.appendCodes$default(this.telemetry, eventKey, null, null, "outcome(success)", null, null, 54, null);
        return new SIResult.Success(token);
    }

    private final boolean hasDeviceToken() {
        return this.tokenHolder.getDeviceToken() != null || LocalStorage.contains$default(this.secureStorage, IdentityBridgeKt.deviceTokenKey(this.identityConfig), null, 2, null);
    }

    private final boolean hasStreamingToken() {
        return this.tokenHolder.getStreamingToken() != null || LocalStorage.contains$default(this.secureStorage, IdentityBridgeKt.streamingTokenKey(this.identityConfig), null, 2, null);
    }

    public static /* synthetic */ IdentitySDKError internalHandleMissingTokenError$default(IdentityTokenProvider identityTokenProvider, TelemetryEventKey telemetryEventKey, String str, String str2, Exception exc, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "Failed to get authenticated or device Token";
        }
        if ((i & 4) != 0) {
            str2 = "error(missing_token)";
        }
        if ((i & 8) != 0) {
            exc = null;
        }
        return identityTokenProvider.internalHandleMissingTokenError(telemetryEventKey, str, str2, exc);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    private final boolean isAuthenticationExpired(InternalSDKError error) {
        ErrorsResponseVariant error2;
        List<ErrorResponsesList> errors;
        ErrorResponsesList errorResponsesList;
        String code;
        Error error3;
        ErrorExtensions extensions;
        Error error4;
        ErrorExtensions extensions2;
        if (error instanceof InternalSDKError.Request) {
            Object data = ((InternalSDKError.Request) error).getData();
            String lowerCase = null;
            if (data instanceof NetworkErrorResponse) {
                code = ((NetworkErrorResponse) data).getError();
            } else if (data instanceof GraphNetworkError) {
                List<Error> errors2 = ((GraphNetworkError) data).getErrors();
                if (errors2 == null || (error4 = errors2.get(0)) == null || (extensions2 = error4.getExtensions()) == null) {
                    code = null;
                } else {
                    code = extensions2.getCode();
                }
            } else if (data instanceof OrchestrationResponse) {
                List<Error> errors3 = ((OrchestrationResponse) data).getErrors();
                if (errors3 == null || (error3 = errors3.get(0)) == null || (extensions = error3.getExtensions()) == null) {
                    code = null;
                } else {
                    code = extensions.getCode();
                }
            } else if (!(data instanceof RefreshTokenErrorResponseVariant) || (error2 = ((RefreshTokenErrorResponseVariant) data).getError()) == null || (errors = error2.getErrors()) == null || (errorResponsesList = errors.get(0)) == null) {
                code = null;
            } else {
                code = errorResponsesList.getCode();
            }
            Set<String> errors_requiring_logout = RefreshTokenErrorHelperKt.getERRORS_REQUIRING_LOGOUT();
            if (code != null) {
                lowerCase = code.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            if (CollectionsKt.contains(errors_requiring_logout, lowerCase)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final CommonError mapInternalErrorToCommonError(InternalSDKError internalError, TelemetryEventKey eventKey) throws NoWhenBranchMatchedException {
        IdentitySDKError identitySDKError = InternalSDKErrorKt.toIdentitySDKError(internalError);
        Stumper.d$default(this.stumper, "IdentityTokenProvider", identitySDKError.getDeveloperMessage(), LogCategory.STREAMING_INTERFACE, null, 8, null);
        Telemetry.appendCodes$default(this.telemetry, eventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(" + identitySDKError.getCode().name() + ")", null, null, 48, null);
        return IdentitySDKErrorExtensionsKt.toCommonError(identitySDKError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean persistAuthenticatedSession(Guest guest, Token identityToken, TelemetryEventKey eventKey) {
        boolean zSaveTokenAndGuest = saveTokenAndGuest(guest, identityToken, eventKey);
        if (zSaveTokenAndGuest) {
            clearDeviceTokens(eventKey);
        }
        return zSaveTokenAndGuest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:42:0x011a  */
    /* JADX WARN: Code duplicated, block: B:43:0x012d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0132  */
    /* JADX WARN: Code duplicated, block: B:56:0x0184 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object processAuthenticatedToken(com.disney.id.android.model.Token token, TelemetryEventKey telemetryEventKey, Continuation<? super SIResult<Unit>> continuation) throws NoWhenBranchMatchedException {
        C01541 c01541;
        TelemetryEventKey telemetryEventKey2;
        Token token2;
        JWT accessJWT$IdentitySDK_release;
        Object objRefreshIdentityTokenIfNeeded;
        com.disney.id.android.model.Token token3;
        Object objAttemptLegacyStreamingTokenUpgrade;
        SIResult success;
        Object objFlatMap;
        if (continuation instanceof C01541) {
            c01541 = (C01541) continuation;
            int i = c01541.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01541.label = i - Integer.MIN_VALUE;
            } else {
                c01541 = new C01541(continuation);
            }
        } else {
            c01541 = new C01541(continuation);
        }
        C01541 c01542 = c01541;
        Object obj = c01542.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01542.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (token == null) {
                Telemetry.appendCodes$default(this.telemetry, telemetryEventKey, null, null, "null(token)", null, null, 54, null);
                Session.logout$default(this.session, telemetryEventKey, null, LogoutReason.PROVIDER_NULL_TOKEN, LogoutSource.TOKEN_PROVIDER, 2, null);
                Stumper.i$default(this.stumper, "IdentityTokenProvider", "Token is null. Logout Performed", LogCategory.STREAMING_INTERFACE, null, 8, null);
                return new SIResult.Success(Unit.INSTANCE);
            }
            telemetryEventKey2 = telemetryEventKey;
            if (!validateAuthenticatedToken(token, telemetryEventKey)) {
                return new SIResult.Failure(IdentitySDKErrorExtensionsKt.toCommonError(new IdentitySDKError(IdentitySDKErrorCode.INVALID_VALUE, "Authenticated token validation failed")));
            }
            token2 = StreamingTokenKt.toToken(token);
            accessJWT$IdentitySDK_release = token2.getAccessJWT$IdentitySDK_release();
            if ((accessJWT$IdentitySDK_release != null ? accessJWT$IdentitySDK_release.getIssuer() : null) == null) {
                String subject = accessJWT$IdentitySDK_release != null ? accessJWT$IdentitySDK_release.getSubject() : null;
                c01542.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01542.L$1 = telemetryEventKey2;
                c01542.L$2 = SpillingKt.nullOutSpilledVariable(token2);
                c01542.L$3 = SpillingKt.nullOutSpilledVariable(accessJWT$IdentitySDK_release);
                c01542.label = 1;
                objAttemptLegacyStreamingTokenUpgrade = attemptLegacyStreamingTokenUpgrade(token, subject, telemetryEventKey2, "source(tokenprovider_setauthtoken)", c01542);
                telemetryEventKey2 = telemetryEventKey2;
                if (objAttemptLegacyStreamingTokenUpgrade != coroutine_suspended) {
                    token3 = token;
                    success = (SIResult) objAttemptLegacyStreamingTokenUpgrade;
                    if (success instanceof SIResult.Success) {
                        success = new SIResult.Success(new RefreshOutcome((Token) ((SIResult.Success) success).getValue(), true));
                    } else if (!(success instanceof SIResult.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(telemetryEventKey2, null);
                    c01542.L$0 = SpillingKt.nullOutSpilledVariable(token3);
                    c01542.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEventKey2);
                    c01542.L$2 = SpillingKt.nullOutSpilledVariable(token2);
                    c01542.L$3 = SpillingKt.nullOutSpilledVariable(accessJWT$IdentitySDK_release);
                    c01542.L$4 = SpillingKt.nullOutSpilledVariable(success);
                    c01542.label = 3;
                    objFlatMap = SIResultExtensionsKt.flatMap(success, anonymousClass2, c01542);
                    if (objFlatMap == coroutine_suspended) {
                        return objFlatMap;
                    }
                }
            } else {
                c01542.L$0 = SpillingKt.nullOutSpilledVariable(token);
                c01542.L$1 = telemetryEventKey2;
                c01542.L$2 = SpillingKt.nullOutSpilledVariable(token2);
                c01542.L$3 = SpillingKt.nullOutSpilledVariable(accessJWT$IdentitySDK_release);
                c01542.label = 2;
                objRefreshIdentityTokenIfNeeded = refreshIdentityTokenIfNeeded(token2, telemetryEventKey2, c01542);
                if (objRefreshIdentityTokenIfNeeded != coroutine_suspended) {
                    token3 = token;
                    success = (SIResult) objRefreshIdentityTokenIfNeeded;
                    AnonymousClass2 anonymousClass3 = new AnonymousClass2(telemetryEventKey2, null);
                    c01542.L$0 = SpillingKt.nullOutSpilledVariable(token3);
                    c01542.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEventKey2);
                    c01542.L$2 = SpillingKt.nullOutSpilledVariable(token2);
                    c01542.L$3 = SpillingKt.nullOutSpilledVariable(accessJWT$IdentitySDK_release);
                    c01542.L$4 = SpillingKt.nullOutSpilledVariable(success);
                    c01542.label = 3;
                    objFlatMap = SIResultExtensionsKt.flatMap(success, anonymousClass3, c01542);
                    if (objFlatMap == coroutine_suspended) {
                        return objFlatMap;
                    }
                }
            }
        } else if (i2 == 1) {
            JWT jwt = (JWT) c01542.L$3;
            Token token4 = (Token) c01542.L$2;
            TelemetryEventKey telemetryEventKey3 = (TelemetryEventKey) c01542.L$1;
            token3 = (com.disney.id.android.model.Token) c01542.L$0;
            ResultKt.throwOnFailure(obj);
            accessJWT$IdentitySDK_release = jwt;
            token2 = token4;
            telemetryEventKey2 = telemetryEventKey3;
            objAttemptLegacyStreamingTokenUpgrade = obj;
            success = (SIResult) objAttemptLegacyStreamingTokenUpgrade;
            if (success instanceof SIResult.Success) {
                success = new SIResult.Success(new RefreshOutcome((Token) ((SIResult.Success) success).getValue(), true));
            } else if (!(success instanceof SIResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            AnonymousClass2 anonymousClass4 = new AnonymousClass2(telemetryEventKey2, null);
            c01542.L$0 = SpillingKt.nullOutSpilledVariable(token3);
            c01542.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEventKey2);
            c01542.L$2 = SpillingKt.nullOutSpilledVariable(token2);
            c01542.L$3 = SpillingKt.nullOutSpilledVariable(accessJWT$IdentitySDK_release);
            c01542.L$4 = SpillingKt.nullOutSpilledVariable(success);
            c01542.label = 3;
            objFlatMap = SIResultExtensionsKt.flatMap(success, anonymousClass4, c01542);
            if (objFlatMap == coroutine_suspended) {
                return objFlatMap;
            }
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            JWT jwt2 = (JWT) c01542.L$3;
            Token token5 = (Token) c01542.L$2;
            TelemetryEventKey telemetryEventKey4 = (TelemetryEventKey) c01542.L$1;
            token3 = (com.disney.id.android.model.Token) c01542.L$0;
            ResultKt.throwOnFailure(obj);
            accessJWT$IdentitySDK_release = jwt2;
            token2 = token5;
            telemetryEventKey2 = telemetryEventKey4;
            objRefreshIdentityTokenIfNeeded = obj;
            success = (SIResult) objRefreshIdentityTokenIfNeeded;
            AnonymousClass2 anonymousClass5 = new AnonymousClass2(telemetryEventKey2, null);
            c01542.L$0 = SpillingKt.nullOutSpilledVariable(token3);
            c01542.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEventKey2);
            c01542.L$2 = SpillingKt.nullOutSpilledVariable(token2);
            c01542.L$3 = SpillingKt.nullOutSpilledVariable(accessJWT$IdentitySDK_release);
            c01542.L$4 = SpillingKt.nullOutSpilledVariable(success);
            c01542.label = 3;
            objFlatMap = SIResultExtensionsKt.flatMap(success, anonymousClass5, c01542);
            if (objFlatMap == coroutine_suspended) {
                return objFlatMap;
            }
        }
        return coroutine_suspended;
    }

    private final boolean processDeviceToken(com.disney.id.android.model.Token token, TelemetryEventKey eventKey) {
        if (StringsKt.equals(token.getAccessTokenType(), AccessTokenType.DEVICE.getValue(), true)) {
            boolean zPut = this.secureStorage.put(IdentityBridgeKt.deviceTokenKey(this.identityConfig), token, com.disney.id.android.model.Token.class, eventKey);
            if (zPut) {
                this.tokenHolder.setDeviceToken(token);
                Stumper.d$default(this.stumper, "IdentityTokenProvider", "Stored device token (logged out state)", LogCategory.STREAMING_INTERFACE, null, 8, null);
            }
            return zPut;
        }
        Stumper.e$default(this.stumper, "IdentityTokenProvider", "processDeviceToken called with non-device token (accessTokenType=" + token.getAccessTokenType() + "). This should be set via setAuthenticatedToken()", LogCategory.STREAMING_INTERFACE, null, 8, null);
        Telemetry.appendCodes$default(this.telemetry, eventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(token_type_not_device)", null, null, 48, null);
        return false;
    }

    private final boolean processGrant(Grant grant, TelemetryEventKey eventKey) {
        Grant grantCopy;
        Telemetry.appendCodes$default(this.telemetry, eventKey, null, null, "grant(isLegacy:" + GrantExtensionsKt.isLegacy(grant) + ",deviceID:" + GrantExtensionsKt.getDeviceID(grant) + ")", null, null, 54, null);
        Grant streamingGrant = this.deviceHolder.getStreamingGrant();
        if (streamingGrant == null || (grantCopy = streamingGrant.copy(grant.getAssertion(), grant.getGrantType())) == null) {
            Stumper.d$default(this.stumper, "IdentityTokenProvider", "Creating new streaming grant from provided grant data", LogCategory.STREAMING_INTERFACE, null, 8, null);
        } else {
            grant = grantCopy;
        }
        boolean zPut = this.secureStorage.put(IdentityBridgeKt.streamingGrantKey(this.identityConfig), grant, Grant.class, eventKey);
        if (zPut) {
            this.deviceHolder.setStreamingGrant(grant);
            Stumper.d$default(this.stumper, "IdentityTokenProvider", "Stored streaming device grant", LogCategory.STREAMING_INTERFACE, null, 8, null);
        }
        return zPut;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object refreshCurrentToken(String str, TelemetryEventKey telemetryEventKey, String str2, Continuation<? super TokenResult> continuation) {
        Guest guest = this.session.guest();
        return (guest != null ? guest.getToken() : null) != null ? Session.refreshTokenInStorage$default(this.session, telemetryEventKey, str2, null, false, continuation, 12, null) : Session.refreshToken$default(this.session, str, telemetryEventKey, str2, null, continuation, 8, null);
    }

    private final CommonError refreshFailedError(TelemetryEventKey eventKey) {
        return handleMissingTokenError$default(this, eventKey, "Failed to refresh authenticated token", "missing(refresh_token_from_auth_token)", null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:64:0x014a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0154  */
    /* JADX WARN: Code duplicated, block: B:74:0x019e  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object refreshIdentityTokenIfNeeded(Token token, TelemetryEventKey telemetryEventKey, Continuation<? super SIResult<RefreshOutcome>> continuation) {
        C01551 c01551;
        TelemetryEventKey telemetryEventKey2;
        TelemetryEventKey telemetryEventKey3;
        JWT accessJWT$IdentitySDK_release;
        Token token2;
        if (continuation instanceof C01551) {
            c01551 = (C01551) continuation;
            int i = c01551.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01551.label = i - Integer.MIN_VALUE;
            } else {
                c01551 = new C01551(continuation);
            }
        } else {
            c01551 = new C01551(continuation);
        }
        C01551 c01552 = c01551;
        Object objRefreshToken = c01552.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01552.label;
        if (i2 != 0) {
            if (i2 == 1) {
                telemetryEventKey3 = (TelemetryEventKey) c01552.L$1;
                ResultKt.throwOnFailure(objRefreshToken);
                Token token3 = ((TokenResult) objRefreshToken).getToken();
                return token3 == null ? new SIResult.Failure(refreshFailedError(telemetryEventKey3)) : new SIResult.Success(new RefreshOutcome(token3, false));
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            telemetryEventKey2 = (TelemetryEventKey) c01552.L$1;
            ResultKt.throwOnFailure(objRefreshToken);
            Token token4 = ((TokenResult) objRefreshToken).getToken();
            return token4 == null ? new SIResult.Failure(refreshFailedError(telemetryEventKey2)) : new SIResult.Success(new RefreshOutcome(token4, true));
        }
        ResultKt.throwOnFailure(objRefreshToken);
        if (!token.needsRefresh$IdentitySDK_release(this.serverTimeHolder.correctedNowMillis())) {
            return new SIResult.Success(new RefreshOutcome(token, false));
        }
        Stumper.d$default(this.stumper, "IdentityTokenProvider", "Authenticated token is expired, refreshing", LogCategory.STREAMING_INTERFACE, null, 8, null);
        String refreshToken$IdentitySDK_release = token.getRefreshToken$IdentitySDK_release();
        if (refreshToken$IdentitySDK_release == null) {
            return new SIResult.Failure(refreshFailedError(telemetryEventKey));
        }
        com.disney.id.android.model.Token streamingToken = this.tokenHolder.getStreamingToken();
        int i3 = (streamingToken == null || (token2 = StreamingTokenKt.toToken(streamingToken)) == null || !token2.isLegacy$IdentitySDK_release()) ? 0 : 1;
        Guest guest = this.session.guest();
        String subject = null;
        Token token5 = guest != null ? guest.getToken() : null;
        JWT accessJWT$IdentitySDK_release2 = token.getAccessJWT$IdentitySDK_release();
        String subject2 = accessJWT$IdentitySDK_release2 != null ? accessJWT$IdentitySDK_release2.getSubject() : null;
        if (token5 != null && (accessJWT$IdentitySDK_release = token5.getAccessJWT$IdentitySDK_release()) != null) {
            subject = accessJWT$IdentitySDK_release.getSubject();
        }
        int i4 = (subject2 == null || subject == null || !Intrinsics.areEqual(subject2, subject)) ? 0 : 1;
        int i5 = (i3 != 0 || i4 == 0 || token.provablySupersedes$IdentitySDK_release(token5, this.serverTimeHolder.correctedNowSeconds())) ? 0 : 1;
        if (i5 != 0) {
            c01552.L$0 = SpillingKt.nullOutSpilledVariable(token);
            c01552.L$1 = telemetryEventKey;
            c01552.L$2 = SpillingKt.nullOutSpilledVariable(refreshToken$IdentitySDK_release);
            c01552.L$3 = SpillingKt.nullOutSpilledVariable(token5);
            c01552.L$4 = SpillingKt.nullOutSpilledVariable(subject2);
            c01552.L$5 = SpillingKt.nullOutSpilledVariable(subject);
            c01552.I$0 = i3;
            c01552.I$1 = i4;
            c01552.I$2 = i5;
            c01552.label = 1;
            objRefreshToken = refreshCurrentToken(refreshToken$IdentitySDK_release, telemetryEventKey, "source(tokenprovider)", c01552);
            if (objRefreshToken != coroutine_suspended) {
                telemetryEventKey3 = telemetryEventKey;
                Token token6 = ((TokenResult) objRefreshToken).getToken();
                if (token6 == null) {
                }
            }
        } else {
            Session session = this.session;
            c01552.L$0 = SpillingKt.nullOutSpilledVariable(token);
            c01552.L$1 = telemetryEventKey;
            c01552.L$2 = SpillingKt.nullOutSpilledVariable(refreshToken$IdentitySDK_release);
            c01552.L$3 = SpillingKt.nullOutSpilledVariable(token5);
            c01552.L$4 = SpillingKt.nullOutSpilledVariable(subject2);
            c01552.L$5 = SpillingKt.nullOutSpilledVariable(subject);
            c01552.I$0 = i3;
            c01552.I$1 = i4;
            c01552.I$2 = i5;
            c01552.label = 2;
            objRefreshToken = session.refreshToken(refreshToken$IdentitySDK_release, telemetryEventKey, "source(tokenprovider)", subject2, c01552);
            if (objRefreshToken != coroutine_suspended) {
                telemetryEventKey2 = telemetryEventKey;
                Token token7 = ((TokenResult) objRefreshToken).getToken();
                if (token7 == null) {
                }
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean saveTokenAndGuest(Guest guest, Token identityToken, TelemetryEventKey eventKey) {
        try {
            if (this.secureStorage.put(IdentityBridgeKt.tokenKey(this.identityConfig), identityToken, Token.class, eventKey) && this.session.storeGuest(guest, eventKey) && this.session.loadGuestFromStorage(eventKey)) {
                return true;
            }
            Telemetry.appendCodes$default(this.telemetry, eventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_WRITE_ERROR, "error(save_guest_token)", null, null, 48, null);
            return false;
        } catch (Exception e) {
            this.stumper.e("IdentityTokenProvider", "saveTokenAndGuest: storage write failed", LogCategory.STREAMING_INTERFACE, e);
            Telemetry.appendCodes$default(this.telemetry, eventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_WRITE_ERROR, "error(save_guest_token_exception)", null, null, 48, null);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final SIResult setDevice$lambda$10(Grant grant, com.disney.id.android.model.Token token, IdentityTokenProvider identityTokenProvider, TelemetryEventKey telemetryEventKey) throws NoWhenBranchMatchedException {
        TelemetryEventKey telemetryEventKey2;
        boolean zProcessGrant;
        if (grant == null && token == null) {
            Telemetry.appendCodes$default(identityTokenProvider.telemetry, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(missing_grant_and_token)", null, null, 48, null);
            Stumper.d$default(identityTokenProvider.stumper, "IdentityTokenProvider", "setDevice called with missing grant and token", LogCategory.STREAMING_INTERFACE, null, 8, null);
            return new SIResult.Failure(IdentitySDKErrorExtensionsKt.toCommonError(new IdentitySDKError(IdentitySDKErrorCode.INVALID_VALUE, "setDevice called with missing grant and token")));
        }
        if (!identityTokenProvider.session.isLoggedIn()) {
            telemetryEventKey2 = telemetryEventKey;
        } else if (token != null) {
            Stumper.d$default(identityTokenProvider.stumper, "IdentityTokenProvider", "setDevice: Token provided, logging out current user", LogCategory.STREAMING_INTERFACE, null, 8, null);
            telemetryEventKey2 = telemetryEventKey;
            Session.logout$default(identityTokenProvider.session, telemetryEventKey2, null, LogoutReason.TOKEN_EXCLUSIVITY, LogoutSource.TOKEN_PROVIDER, 2, null);
        } else {
            telemetryEventKey2 = telemetryEventKey;
            SIResult<Unit> sIResultValidateGrantUpdateWithAuthenticatedToken = identityTokenProvider.validateGrantUpdateWithAuthenticatedToken(telemetryEventKey);
            if (sIResultValidateGrantUpdateWithAuthenticatedToken instanceof SIResult.Failure) {
                return sIResultValidateGrantUpdateWithAuthenticatedToken;
            }
        }
        boolean zProcessDeviceToken = true;
        if (grant != null) {
            zProcessGrant = identityTokenProvider.processGrant(grant, telemetryEventKey2);
        } else {
            Stumper.t$default(identityTokenProvider.stumper, "IdentityTokenProvider", "No grant provided, skipping processing", LogCategory.STREAMING_INTERFACE, null, 8, null);
            zProcessGrant = true;
        }
        if (token != null) {
            zProcessDeviceToken = identityTokenProvider.processDeviceToken(token, telemetryEventKey2);
        } else {
            Stumper.t$default(identityTokenProvider.stumper, "IdentityTokenProvider", "No token provided, skipping processing", LogCategory.STREAMING_INTERFACE, null, 8, null);
        }
        return (zProcessGrant && zProcessDeviceToken) ? new SIResult.Success(Unit.INSTANCE) : new SIResult.Failure(IdentitySDKErrorExtensionsKt.toCommonError(new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, "setDevice failed")));
    }

    private final boolean validateAuthenticatedToken(com.disney.id.android.model.Token token, TelemetryEventKey eventKey) {
        if (token.getRegion().length() == 0) {
            Stumper.e$default(this.stumper, "IdentityTokenProvider", "Authenticated token region is empty", LogCategory.STREAMING_INTERFACE, null, 8, null);
            Telemetry.appendCodes$default(this.telemetry, eventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "missing(region)", null, null, 48, null);
            return false;
        }
        if (token.getRefreshToken() != null) {
            return true;
        }
        Stumper.e$default(this.stumper, "IdentityTokenProvider", "Authenticated token refresh token is missing", LogCategory.STREAMING_INTERFACE, null, 8, null);
        Telemetry.appendCodes$default(this.telemetry, eventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "missing(refresh_token)", null, null, 48, null);
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final SIResult<Unit> validateGrantUpdateWithAuthenticatedToken(TelemetryEventKey eventKey) throws NoWhenBranchMatchedException {
        DeviceRegistrationStrategy deviceRegistrationStrategy = SiteConfigExtensionsKt.getDeviceRegistrationStrategy(this.siteConfigHolder.getSiteConfig());
        LogCategory logCategory = LogCategory.STREAMING_INTERFACE;
        Stumper.d$default(this.stumper, "IdentityTokenProvider", "validateGrantUpdateWithAuthenticatedToken: strategy=" + deviceRegistrationStrategy, logCategory, null, 8, null);
        Telemetry.appendCodes$default(this.telemetry, eventKey, null, null, "authenticated_token_exists(strategy=" + deviceRegistrationStrategy + ")", null, null, 54, null);
        int i = WhenMappings.$EnumSwitchMapping$0[deviceRegistrationStrategy.ordinal()];
        if (i == 1 || i == 2) {
            Stumper.e$default(this.stumper, "IdentityTokenProvider", "validateGrantUpdateWithAuthenticatedToken: Cannot update grant while authenticated with " + deviceRegistrationStrategy, logCategory, null, 8, null);
            Telemetry.appendCodes$default(this.telemetry, eventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(authenticated_with_unified_strategy)", null, null, 48, null);
            return new SIResult.Failure(IdentitySDKErrorExtensionsKt.toCommonError(new IdentitySDKError(IdentitySDKErrorCode.INVALID_STATE, "Cannot update device grant while authenticated with strategy " + deviceRegistrationStrategy)));
        }
        if (i != 3 && i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        Stumper.d$default(this.stumper, "IdentityTokenProvider", "validateGrantUpdateWithAuthenticatedToken: Allowing grant update for " + deviceRegistrationStrategy, logCategory, null, 8, null);
        Telemetry.appendCodes$default(this.telemetry, eventKey, null, null, "allowed(grant_update_while_authenticated,strategy=" + deviceRegistrationStrategy + ")", null, null, 54, null);
        return new SIResult.Success(Unit.INSTANCE);
    }

    @Nullable
    public final com.disney.id.android.model.Token getAuthenticatedToken() {
        Token token;
        Guest guest = this.session.guest();
        if (guest != null && (token = guest.getToken()) != null) {
            Stumper.d$default(this.stumper, "IdentityTokenProvider", "Retrieved Authenticated token from session guest", LogCategory.STREAMING_INTERFACE, null, 8, null);
            return StreamingTokenKt.toStreamingToken(token);
        }
        com.disney.id.android.model.Token streamingToken = this.tokenHolder.getStreamingToken();
        if (streamingToken == null) {
            return null;
        }
        Stumper.d$default(this.stumper, "IdentityTokenProvider", "Retrieved Authenticated token from tokenHolder", LogCategory.STREAMING_INTERFACE, null, 8, null);
        return streamingToken;
    }

    @Nullable
    public final com.disney.id.android.model.Token getDeviceToken() {
        com.disney.id.android.model.Token deviceToken = this.tokenHolder.getDeviceToken();
        if (deviceToken == null) {
            return null;
        }
        Stumper.d$default(this.stumper, "IdentityTokenProvider", "Retrieved Device token from tokenHolder", LogCategory.STREAMING_INTERFACE, null, 8, null);
        return deviceToken;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public final Object getGrant(@NotNull Continuation<? super SIResult<Grant>> continuation) throws NoWhenBranchMatchedException {
        Object failure;
        Object success;
        Stumper stumper = this.stumper;
        LogCategory logCategory = LogCategory.STREAMING_INTERFACE;
        Stumper.d$default(stumper, "IdentityTokenProvider", "getGrant", logCategory, null, 8, null);
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(this.telemetry, null, EventAction.TOKEN_PROVIDER_GET_GRANT, null, null, null, false, null, null, 253, null);
        DeviceRegistrationStrategy deviceRegistrationStrategy = SiteConfigExtensionsKt.getDeviceRegistrationStrategy(this.siteConfigHolder.getSiteConfig());
        Stumper.d$default(this.stumper, "IdentityTokenProvider", "getGrant: strategy=" + deviceRegistrationStrategy, logCategory, null, 8, null);
        int i = WhenMappings.$EnumSwitchMapping$0[deviceRegistrationStrategy.ordinal()];
        if (i == 1 || i == 2) {
            Grant unifiedGrant = this.deviceHolder.getUnifiedGrant();
            if (unifiedGrant != null) {
                Stumper.d$default(this.stumper, "IdentityTokenProvider", "getGrant: Returning unified device grant for strategy " + deviceRegistrationStrategy, logCategory, null, 8, null);
                success = new SIResult.Success(unifiedGrant);
            } else {
                Stumper.e$default(this.stumper, "IdentityTokenProvider", "getGrant: Unified device missing for strategy " + deviceRegistrationStrategy, logCategory, null, 8, null);
                Telemetry.appendCodes$default(this.telemetry, telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(device_missing)", null, null, 48, null);
                failure = new SIResult.Failure(IdentitySDKErrorExtensionsKt.toCommonError(new IdentitySDKError(IdentitySDKErrorCode.DEVICE_MISSING, "Unified device is missing but required for strategy " + deviceRegistrationStrategy)));
                success = failure;
            }
        } else {
            if (i != 3 && i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            Grant streamingGrant = this.deviceHolder.getStreamingGrant();
            if (streamingGrant != null) {
                Stumper.d$default(this.stumper, "IdentityTokenProvider", "getGrant: Returning streaming device grant for strategy " + deviceRegistrationStrategy, logCategory, null, 8, null);
                success = new SIResult.Success(streamingGrant);
            } else if (deviceRegistrationStrategy == DeviceRegistrationStrategy.BOTH_REGISTER) {
                Grant unifiedGrant2 = this.deviceHolder.getUnifiedGrant();
                if (unifiedGrant2 != null) {
                    Stumper.d$default(this.stumper, "IdentityTokenProvider", "getGrant: Fallback to unified device grant for BOTH_REGISTER strategy", logCategory, null, 8, null);
                    failure = new SIResult.Success(unifiedGrant2);
                    success = failure;
                } else {
                    Stumper.i$default(this.stumper, "IdentityTokenProvider", "getGrant: No device grant available for BOTH_REGISTER strategy", logCategory, null, 8, null);
                    Telemetry.appendCodes$default(this.telemetry, telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(device_required)", null, null, 48, null);
                    success = new SIResult.Failure(IdentitySDKErrorExtensionsKt.toCommonError(new IdentitySDKError(IdentitySDKErrorCode.DEVICE_REQUIRED, "No device grant available. Client SDK must perform device registration.")));
                }
            } else {
                Stumper.i$default(this.stumper, "IdentityTokenProvider", "getGrant: Streaming device required for strategy " + deviceRegistrationStrategy, logCategory, null, 8, null);
                Telemetry.appendCodes$default(this.telemetry, telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(device_required)", null, null, 48, null);
                success = new SIResult.Failure(IdentitySDKErrorExtensionsKt.toCommonError(new IdentitySDKError(IdentitySDKErrorCode.DEVICE_REQUIRED, "Streaming device registration required. Client SDK must perform registration.")));
            }
        }
        Telemetry.finishEvent$default(this.telemetry, telemetryEventKeyStartEvent$default, null, null, null, false, null, 62, null);
        return success;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[Catch: Exception -> 0x0031, TryCatch #1 {Exception -> 0x0031, blocks: (B:12:0x002d, B:23:0x0074, B:25:0x007a, B:26:0x0085, B:28:0x008d, B:29:0x009f, B:31:0x00a7, B:33:0x00bb, B:34:0x00c0), top: B:42:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0085 A[Catch: Exception -> 0x0031, TryCatch #1 {Exception -> 0x0031, blocks: (B:12:0x002d, B:23:0x0074, B:25:0x007a, B:26:0x0085, B:28:0x008d, B:29:0x009f, B:31:0x00a7, B:33:0x00bb, B:34:0x00c0), top: B:42:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:28:0x008d A[Catch: Exception -> 0x0031, TryCatch #1 {Exception -> 0x0031, blocks: (B:12:0x002d, B:23:0x0074, B:25:0x007a, B:26:0x0085, B:28:0x008d, B:29:0x009f, B:31:0x00a7, B:33:0x00bb, B:34:0x00c0), top: B:42:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:29:0x009f A[Catch: Exception -> 0x0031, TryCatch #1 {Exception -> 0x0031, blocks: (B:12:0x002d, B:23:0x0074, B:25:0x007a, B:26:0x0085, B:28:0x008d, B:29:0x009f, B:31:0x00a7, B:33:0x00bb, B:34:0x00c0), top: B:42:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a7 A[Catch: Exception -> 0x0031, TryCatch #1 {Exception -> 0x0031, blocks: (B:12:0x002d, B:23:0x0074, B:25:0x007a, B:26:0x0085, B:28:0x008d, B:29:0x009f, B:31:0x00a7, B:33:0x00bb, B:34:0x00c0), top: B:42:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00bb A[Catch: Exception -> 0x0031, TryCatch #1 {Exception -> 0x0031, blocks: (B:12:0x002d, B:23:0x0074, B:25:0x007a, B:26:0x0085, B:28:0x008d, B:29:0x009f, B:31:0x00a7, B:33:0x00bb, B:34:0x00c0), top: B:42:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Nullable
    public final Object getProviderToken(@NotNull Continuation<? super SIResult<com.disney.id.android.model.Token>> continuation) throws NoWhenBranchMatchedException {
        C01531 c01531;
        Exception exc;
        TelemetryEventKey telemetryEventKey;
        SIResult<com.disney.id.android.model.Token> failure;
        IdentityTokenProvider identityTokenProvider;
        TokenLookupResult tokenLookupResult;
        if (continuation instanceof C01531) {
            c01531 = (C01531) continuation;
            int i = c01531.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01531.label = i - Integer.MIN_VALUE;
            } else {
                c01531 = new C01531(continuation);
            }
        } else {
            c01531 = new C01531(continuation);
        }
        Object tokenWithRefreshIfNeeded$IdentitySDK_release = c01531.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01531.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(tokenWithRefreshIfNeeded$IdentitySDK_release);
            Stumper.d$default(this.stumper, "IdentityTokenProvider", "getProviderToken", LogCategory.STREAMING_INTERFACE, null, 8, null);
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(this.telemetry, null, EventAction.TOKEN_PROVIDER_GET_PROVIDER_TOKEN, null, null, null, false, null, null, 253, null);
            try {
                c01531.L$0 = telemetryEventKeyStartEvent$default;
                c01531.label = 1;
                tokenWithRefreshIfNeeded$IdentitySDK_release = getTokenWithRefreshIfNeeded$IdentitySDK_release(telemetryEventKeyStartEvent$default, c01531);
                if (tokenWithRefreshIfNeeded$IdentitySDK_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                tokenLookupResult = (TokenLookupResult) tokenWithRefreshIfNeeded$IdentitySDK_release;
                if (tokenLookupResult instanceof TokenLookupResult.Success) {
                    failure = handleProviderTokenSuccess(telemetryEventKey, ((TokenLookupResult.Success) tokenLookupResult).getToken());
                } else if (Intrinsics.areEqual(tokenLookupResult, TokenLookupResult.AuthenticationExpired.INSTANCE)) {
                    failure = new SIResult.Failure(IdentitySDKErrorExtensionsKt.toCommonError(handleAuthenticationExpiredError$default(this, telemetryEventKey, null, null, 6, null)));
                } else {
                    if (Intrinsics.areEqual(tokenLookupResult, TokenLookupResult.Missing.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    failure = new SIResult.Failure(handleMissingTokenError$default(this, telemetryEventKey, null, null, null, 14, null));
                }
                identityTokenProvider = this;
            } catch (Exception e) {
                exc = e;
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                identityTokenProvider = this;
                failure = new SIResult.Failure(handleMissingTokenError$default(identityTokenProvider, telemetryEventKey, null, "error(get_token_exception)", exc, 2, null));
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            telemetryEventKey = (TelemetryEventKey) c01531.L$0;
            try {
                ResultKt.throwOnFailure(tokenWithRefreshIfNeeded$IdentitySDK_release);
                tokenLookupResult = (TokenLookupResult) tokenWithRefreshIfNeeded$IdentitySDK_release;
                if (tokenLookupResult instanceof TokenLookupResult.Success) {
                    failure = handleProviderTokenSuccess(telemetryEventKey, ((TokenLookupResult.Success) tokenLookupResult).getToken());
                } else if (Intrinsics.areEqual(tokenLookupResult, TokenLookupResult.AuthenticationExpired.INSTANCE)) {
                    failure = new SIResult.Failure(IdentitySDKErrorExtensionsKt.toCommonError(handleAuthenticationExpiredError$default(this, telemetryEventKey, null, null, 6, null)));
                } else {
                    if (Intrinsics.areEqual(tokenLookupResult, TokenLookupResult.Missing.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    failure = new SIResult.Failure(handleMissingTokenError$default(this, telemetryEventKey, null, null, null, 14, null));
                }
                identityTokenProvider = this;
            } catch (Exception e2) {
                exc = e2;
                identityTokenProvider = this;
                failure = new SIResult.Failure(handleMissingTokenError$default(identityTokenProvider, telemetryEventKey, null, "error(get_token_exception)", exc, 2, null));
            }
        }
        Telemetry.finishEvent$default(identityTokenProvider.telemetry, telemetryEventKey, null, null, null, false, null, 62, null);
        return failure;
    }

    @NotNull
    public final SIResult<com.disney.id.android.model.Token> getProviderTokenWithoutRefresh() {
        SIResult<com.disney.id.android.model.Token> failure;
        IdentityTokenProvider identityTokenProvider;
        Stumper.d$default(this.stumper, "IdentityTokenProvider", "getProviderTokenWithoutRefresh", LogCategory.STREAMING_INTERFACE, null, 8, null);
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(this.telemetry, null, EventAction.TOKEN_PROVIDER_GET_PROVIDER_TOKEN, null, null, null, false, null, null, 253, null);
        try {
            com.disney.id.android.model.Token token = (com.disney.id.android.model.Token) this.session.withCommitLock(new Function0() { // from class: com.disney.id.android.streaminginterface.c
                public final Object invoke() {
                    return IdentityTokenProvider.getProviderTokenWithoutRefresh$lambda$3$lambda$1(this.a);
                }
            });
            if (token == null || (failure = handleProviderTokenSuccess(telemetryEventKeyStartEvent$default, token)) == null) {
                failure = new SIResult.Failure(handleMissingTokenError$default(this, telemetryEventKeyStartEvent$default, null, null, null, 14, null));
            }
            identityTokenProvider = this;
        } catch (Exception e) {
            identityTokenProvider = this;
            failure = new SIResult.Failure(handleMissingTokenError$default(identityTokenProvider, telemetryEventKeyStartEvent$default, null, "error(get_token_exception)", e, 2, null));
        }
        SIResult<com.disney.id.android.model.Token> sIResult = failure;
        Telemetry.finishEvent$default(identityTokenProvider.telemetry, telemetryEventKeyStartEvent$default, null, null, null, false, null, 62, null);
        return sIResult;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Nullable
    public final Object getTokenWithRefreshIfNeeded$IdentitySDK_release(@NotNull TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super TokenLookupResult> continuation) {
        IdentityTokenProvider$getTokenWithRefreshIfNeeded$1 identityTokenProvider$getTokenWithRefreshIfNeeded$1;
        TelemetryEventKey telemetryEventKey2;
        com.disney.id.android.model.Token token;
        String subject;
        TokenResult tokenResult;
        if (continuation instanceof IdentityTokenProvider$getTokenWithRefreshIfNeeded$1) {
            identityTokenProvider$getTokenWithRefreshIfNeeded$1 = (IdentityTokenProvider$getTokenWithRefreshIfNeeded$1) continuation;
            int i = identityTokenProvider$getTokenWithRefreshIfNeeded$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                identityTokenProvider$getTokenWithRefreshIfNeeded$1.label = i - Integer.MIN_VALUE;
            } else {
                identityTokenProvider$getTokenWithRefreshIfNeeded$1 = new IdentityTokenProvider$getTokenWithRefreshIfNeeded$1(this, continuation);
            }
        } else {
            identityTokenProvider$getTokenWithRefreshIfNeeded$1 = new IdentityTokenProvider$getTokenWithRefreshIfNeeded$1(this, continuation);
        }
        IdentityTokenProvider$getTokenWithRefreshIfNeeded$1 identityTokenProvider$getTokenWithRefreshIfNeeded$2 = identityTokenProvider$getTokenWithRefreshIfNeeded$1;
        Object objRefreshCurrentToken = identityTokenProvider$getTokenWithRefreshIfNeeded$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = identityTokenProvider$getTokenWithRefreshIfNeeded$2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRefreshCurrentToken);
            com.disney.id.android.model.Token token2 = (com.disney.id.android.model.Token) this.session.withCommitLock(new Function0() { // from class: com.disney.id.android.streaminginterface.b
                public final Object invoke() {
                    return this.a.getAuthenticatedToken();
                }
            });
            if (token2 == null) {
                com.disney.id.android.model.Token deviceToken = getDeviceToken();
                return deviceToken != null ? new TokenLookupResult.Success(deviceToken) : TokenLookupResult.Missing.INSTANCE;
            }
            if (Identity.INSTANCE.getState().getValue() == IdentityState.DEGRADED) {
                Telemetry.appendCodes$default(this.telemetry, telemetryEventKey, null, null, "state(degraded)", null, null, 54, null);
            }
            Token token3 = StreamingTokenKt.toToken(token2);
            if (!token3.needsRefresh$IdentitySDK_release(this.serverTimeHolder.correctedNowMillis())) {
                return new TokenLookupResult.Success(token2);
            }
            String refreshToken$IdentitySDK_release = token3.getRefreshToken$IdentitySDK_release();
            if (refreshToken$IdentitySDK_release == null) {
                Stumper.e$default(this.stumper, "IdentityTokenProvider", "Token needs refresh but refresh token is missing", LogCategory.STREAMING_INTERFACE, null, 8, null);
                Telemetry.appendCodes$default(this.telemetry, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "missing(refresh_token)", null, null, 48, null);
                return new TokenLookupResult.Success(token2);
            }
            JWT accessJWT$IdentitySDK_release = token3.getAccessJWT$IdentitySDK_release();
            if ((accessJWT$IdentitySDK_release != null ? accessJWT$IdentitySDK_release.getIssuer() : null) == null) {
                if (accessJWT$IdentitySDK_release == null || (subject = accessJWT$IdentitySDK_release.getSubject()) == null) {
                    subject = this.swid.get();
                }
                Session session = this.session;
                identityTokenProvider$getTokenWithRefreshIfNeeded$2.L$0 = telemetryEventKey;
                identityTokenProvider$getTokenWithRefreshIfNeeded$2.L$1 = token2;
                identityTokenProvider$getTokenWithRefreshIfNeeded$2.L$2 = SpillingKt.nullOutSpilledVariable(token3);
                identityTokenProvider$getTokenWithRefreshIfNeeded$2.L$3 = SpillingKt.nullOutSpilledVariable(refreshToken$IdentitySDK_release);
                identityTokenProvider$getTokenWithRefreshIfNeeded$2.L$4 = SpillingKt.nullOutSpilledVariable(accessJWT$IdentitySDK_release);
                identityTokenProvider$getTokenWithRefreshIfNeeded$2.L$5 = SpillingKt.nullOutSpilledVariable(subject);
                identityTokenProvider$getTokenWithRefreshIfNeeded$2.label = 1;
                objRefreshCurrentToken = session.upgradeLegacyStreamingToken(subject, token2, telemetryEventKey, "source(getProviderToken)", identityTokenProvider$getTokenWithRefreshIfNeeded$2);
                if (objRefreshCurrentToken != coroutine_suspended) {
                    telemetryEventKey2 = telemetryEventKey;
                    token = token2;
                    tokenResult = (TokenResult) objRefreshCurrentToken;
                }
            } else {
                identityTokenProvider$getTokenWithRefreshIfNeeded$2.L$0 = telemetryEventKey;
                identityTokenProvider$getTokenWithRefreshIfNeeded$2.L$1 = token2;
                identityTokenProvider$getTokenWithRefreshIfNeeded$2.L$2 = SpillingKt.nullOutSpilledVariable(token3);
                identityTokenProvider$getTokenWithRefreshIfNeeded$2.L$3 = SpillingKt.nullOutSpilledVariable(refreshToken$IdentitySDK_release);
                identityTokenProvider$getTokenWithRefreshIfNeeded$2.L$4 = SpillingKt.nullOutSpilledVariable(accessJWT$IdentitySDK_release);
                identityTokenProvider$getTokenWithRefreshIfNeeded$2.label = 2;
                objRefreshCurrentToken = refreshCurrentToken(refreshToken$IdentitySDK_release, telemetryEventKey, "source(getProviderToken)", identityTokenProvider$getTokenWithRefreshIfNeeded$2);
                if (objRefreshCurrentToken != coroutine_suspended) {
                    telemetryEventKey2 = telemetryEventKey;
                    token = token2;
                    tokenResult = (TokenResult) objRefreshCurrentToken;
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            token = (com.disney.id.android.model.Token) identityTokenProvider$getTokenWithRefreshIfNeeded$2.L$1;
            telemetryEventKey2 = (TelemetryEventKey) identityTokenProvider$getTokenWithRefreshIfNeeded$2.L$0;
            ResultKt.throwOnFailure(objRefreshCurrentToken);
            tokenResult = (TokenResult) objRefreshCurrentToken;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            token = (com.disney.id.android.model.Token) identityTokenProvider$getTokenWithRefreshIfNeeded$2.L$1;
            telemetryEventKey2 = (TelemetryEventKey) identityTokenProvider$getTokenWithRefreshIfNeeded$2.L$0;
            ResultKt.throwOnFailure(objRefreshCurrentToken);
            tokenResult = (TokenResult) objRefreshCurrentToken;
        }
        com.disney.id.android.model.Token token4 = token;
        if (tokenResult.getToken() != null) {
            return new TokenLookupResult.Success(StreamingTokenKt.toStreamingToken(tokenResult.getToken()));
        }
        if (isAuthenticationExpired(tokenResult.getError())) {
            return TokenLookupResult.AuthenticationExpired.INSTANCE;
        }
        if (Identity.INSTANCE.getState().getValue() == IdentityState.DEGRADED) {
            handleDegradedStateRefreshFailure$default(this, telemetryEventKey2, token4, false, 4, null);
        }
        return new TokenLookupResult.Success(token4);
    }

    @NotNull
    public final IdentitySDKError handleAuthenticationExpiredError(@NotNull TelemetryEventKey eventKey, @NotNull String message, @NotNull String info) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(info, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
        Stumper.e$default(this.stumper, "IdentityTokenProvider", message, LogCategory.STREAMING_INTERFACE, null, 8, null);
        Telemetry.appendCodes$default(this.telemetry, eventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, info, null, null, 48, null);
        return new IdentitySDKError(IdentitySDKErrorCode.INVALID_VALUE, message);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0036  */
    /* JADX WARN: Code duplicated, block: B:21:0x0078  */
    @NotNull
    public final IdentitySDKError internalHandleMissingTokenError(@NotNull TelemetryEventKey eventKey, @NotNull String message, @NotNull String info, @Nullable Exception exception) {
        String str;
        String str2;
        String message2;
        String message3;
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(info, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
        if (exception == null || (message3 = exception.getMessage()) == null) {
            str = message;
        } else {
            String str3 = message + ": " + message3;
            if (str3 == null) {
                str = message;
            } else {
                str = str3;
            }
        }
        if (exception != null) {
            this.stumper.e("IdentityTokenProvider", str, LogCategory.STREAMING_INTERFACE, exception);
        } else {
            Stumper.d$default(this.stumper, "IdentityTokenProvider", str, LogCategory.STREAMING_INTERFACE, null, 8, null);
        }
        String str4 = str;
        Telemetry telemetry = this.telemetry;
        TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
        TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_INVALID_VALUE;
        if (exception == null || (message2 = exception.getMessage()) == null) {
            str2 = C4Constants.LogDomain.DEFAULT;
        } else {
            str2 = ",error(" + message2 + ")";
            if (str2 == null) {
                str2 = C4Constants.LogDomain.DEFAULT;
            }
        }
        Telemetry.appendCodes$default(telemetry, eventKey, telemetryErrorCategory, telemetryErrorCode, info + str2, null, null, 48, null);
        return new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str4);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:73:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x0239 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x018a, code lost:
    
        if (r2 == r10) goto L78;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object refreshToken$IdentitySDK_release(@NotNull TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super SIResult<com.disney.id.android.model.Token>> continuation) throws NoWhenBranchMatchedException {
        IdentityTokenProvider$refreshToken$1 identityTokenProvider$refreshToken$1;
        TelemetryEventKey telemetryEventKey2;
        Token token;
        JWT accessJWT$IdentitySDK_release;
        IdentityTokenProvider$refreshToken$1 identityTokenProvider$refreshToken$2;
        com.disney.id.android.model.Token token2;
        SIResult failure;
        Token token3;
        com.disney.id.android.model.Token token4;
        Object objFlatMap;
        CommonError commonErrorHandleMissingTokenError$default;
        IdentityTokenProvider identityTokenProvider = this;
        if (continuation instanceof IdentityTokenProvider$refreshToken$1) {
            identityTokenProvider$refreshToken$1 = (IdentityTokenProvider$refreshToken$1) continuation;
            int i = identityTokenProvider$refreshToken$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                identityTokenProvider$refreshToken$1.label = i - Integer.MIN_VALUE;
            } else {
                identityTokenProvider$refreshToken$1 = new IdentityTokenProvider$refreshToken$1(identityTokenProvider, continuation);
            }
        } else {
            identityTokenProvider$refreshToken$1 = new IdentityTokenProvider$refreshToken$1(identityTokenProvider, continuation);
        }
        IdentityTokenProvider$refreshToken$1 identityTokenProvider$refreshToken$3 = identityTokenProvider$refreshToken$1;
        Object objRefreshCurrentToken = identityTokenProvider$refreshToken$3.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = identityTokenProvider$refreshToken$3.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRefreshCurrentToken);
            Stumper.d$default(identityTokenProvider.stumper, "IdentityTokenProvider", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, LogCategory.STREAMING_INTERFACE, null, 8, null);
            if (identityTokenProvider.getDeviceToken() != null && !identityTokenProvider.session.isLoggedIn()) {
                return new SIResult.Failure(IdentitySDKErrorExtensionsKt.toCommonError(identityTokenProvider.handleAuthenticationExpiredError(telemetryEventKey, "Identity SDK cannot refresh device tokens. Call resetGrant() and setDevice() to provide a new token.", "error(authentication_expired)")));
            }
            if (!identityTokenProvider.session.isLoggedIn()) {
                return new SIResult.Failure(handleNotLoggedInError$default(identityTokenProvider, telemetryEventKey, null, null, 6, null));
            }
            com.disney.id.android.model.Token authenticatedToken = getAuthenticatedToken();
            if (authenticatedToken == null) {
                return new SIResult.Failure(handleMissingTokenError$default(this, telemetryEventKey, "Failed to get authenticated Token", null, null, 12, null));
            }
            if (Identity.INSTANCE.getState().getValue() == IdentityState.DEGRADED) {
                telemetryEventKey2 = telemetryEventKey;
                Telemetry.appendCodes$default(this.telemetry, telemetryEventKey2, null, null, "state(degraded)", null, null, 54, null);
            } else {
                telemetryEventKey2 = telemetryEventKey;
            }
            token = StreamingTokenKt.toToken(authenticatedToken);
            accessJWT$IdentitySDK_release = token.getAccessJWT$IdentitySDK_release();
            if ((accessJWT$IdentitySDK_release != null ? accessJWT$IdentitySDK_release.getIssuer() : null) == null) {
                String subject = accessJWT$IdentitySDK_release != null ? accessJWT$IdentitySDK_release.getSubject() : null;
                identityTokenProvider$refreshToken$3.L$0 = telemetryEventKey2;
                identityTokenProvider$refreshToken$3.L$1 = SpillingKt.nullOutSpilledVariable(authenticatedToken);
                identityTokenProvider$refreshToken$3.L$2 = SpillingKt.nullOutSpilledVariable(token);
                identityTokenProvider$refreshToken$3.L$3 = SpillingKt.nullOutSpilledVariable(accessJWT$IdentitySDK_release);
                identityTokenProvider$refreshToken$3.label = 1;
                identityTokenProvider = this;
                TelemetryEventKey telemetryEventKey3 = telemetryEventKey2;
                objRefreshCurrentToken = identityTokenProvider.attemptLegacyStreamingTokenUpgrade(authenticatedToken, subject, telemetryEventKey3, "source(tokenprovider_refreshtoken)", identityTokenProvider$refreshToken$3);
                telemetryEventKey2 = telemetryEventKey3;
                identityTokenProvider$refreshToken$2 = identityTokenProvider$refreshToken$3;
                if (objRefreshCurrentToken != coroutine_suspended) {
                    token3 = token;
                    token4 = authenticatedToken;
                    failure = (SIResult) objRefreshCurrentToken;
                    token = token3;
                    token2 = token4;
                    IdentityTokenProvider$refreshToken$2 identityTokenProvider$refreshToken$4 = new IdentityTokenProvider$refreshToken$2(identityTokenProvider, telemetryEventKey2, null);
                    identityTokenProvider$refreshToken$2.L$0 = SpillingKt.nullOutSpilledVariable(telemetryEventKey2);
                    identityTokenProvider$refreshToken$2.L$1 = SpillingKt.nullOutSpilledVariable(token2);
                    identityTokenProvider$refreshToken$2.L$2 = SpillingKt.nullOutSpilledVariable(token);
                    identityTokenProvider$refreshToken$2.L$3 = SpillingKt.nullOutSpilledVariable(accessJWT$IdentitySDK_release);
                    identityTokenProvider$refreshToken$2.L$4 = SpillingKt.nullOutSpilledVariable(failure);
                    identityTokenProvider$refreshToken$2.label = 3;
                    objFlatMap = SIResultExtensionsKt.flatMap(failure, identityTokenProvider$refreshToken$4, identityTokenProvider$refreshToken$2);
                    if (objFlatMap == coroutine_suspended) {
                        return objFlatMap;
                    }
                }
            } else {
                identityTokenProvider$refreshToken$2 = identityTokenProvider$refreshToken$3;
                token2 = authenticatedToken;
                identityTokenProvider = this;
                String refreshToken = token2.getRefreshToken();
                if (refreshToken != null) {
                    identityTokenProvider$refreshToken$2.L$0 = telemetryEventKey2;
                    identityTokenProvider$refreshToken$2.L$1 = token2;
                    identityTokenProvider$refreshToken$2.L$2 = SpillingKt.nullOutSpilledVariable(token);
                    identityTokenProvider$refreshToken$2.L$3 = SpillingKt.nullOutSpilledVariable(accessJWT$IdentitySDK_release);
                    identityTokenProvider$refreshToken$2.L$4 = SpillingKt.nullOutSpilledVariable(refreshToken);
                    identityTokenProvider$refreshToken$2.label = 2;
                    objRefreshCurrentToken = identityTokenProvider.refreshCurrentToken(refreshToken, telemetryEventKey2, "source(tokenprovider_refreshtoken)", identityTokenProvider$refreshToken$2);
                } else {
                    identityTokenProvider = this;
                    SIResult.Failure failure2 = new SIResult.Failure(handleMissingTokenError$default(identityTokenProvider, telemetryEventKey2, "Failed to refresh authenticated token", "missing(refresh_token_from_auth_token)", null, 8, null));
                    telemetryEventKey2 = telemetryEventKey;
                    failure = failure2;
                    IdentityTokenProvider$refreshToken$2 identityTokenProvider$refreshToken$5 = new IdentityTokenProvider$refreshToken$2(identityTokenProvider, telemetryEventKey2, null);
                    identityTokenProvider$refreshToken$2.L$0 = SpillingKt.nullOutSpilledVariable(telemetryEventKey2);
                    identityTokenProvider$refreshToken$2.L$1 = SpillingKt.nullOutSpilledVariable(token2);
                    identityTokenProvider$refreshToken$2.L$2 = SpillingKt.nullOutSpilledVariable(token);
                    identityTokenProvider$refreshToken$2.L$3 = SpillingKt.nullOutSpilledVariable(accessJWT$IdentitySDK_release);
                    identityTokenProvider$refreshToken$2.L$4 = SpillingKt.nullOutSpilledVariable(failure);
                    identityTokenProvider$refreshToken$2.label = 3;
                    objFlatMap = SIResultExtensionsKt.flatMap(failure, identityTokenProvider$refreshToken$5, identityTokenProvider$refreshToken$2);
                    if (objFlatMap == coroutine_suspended) {
                        return objFlatMap;
                    }
                }
            }
        } else if (i2 == 1) {
            JWT jwt = (JWT) identityTokenProvider$refreshToken$3.L$3;
            token3 = (Token) identityTokenProvider$refreshToken$3.L$2;
            token4 = (com.disney.id.android.model.Token) identityTokenProvider$refreshToken$3.L$1;
            TelemetryEventKey telemetryEventKey4 = (TelemetryEventKey) identityTokenProvider$refreshToken$3.L$0;
            ResultKt.throwOnFailure(objRefreshCurrentToken);
            accessJWT$IdentitySDK_release = jwt;
            telemetryEventKey2 = telemetryEventKey4;
            identityTokenProvider$refreshToken$2 = identityTokenProvider$refreshToken$3;
            failure = (SIResult) objRefreshCurrentToken;
            token = token3;
            token2 = token4;
            IdentityTokenProvider$refreshToken$2 identityTokenProvider$refreshToken$6 = new IdentityTokenProvider$refreshToken$2(identityTokenProvider, telemetryEventKey2, null);
            identityTokenProvider$refreshToken$2.L$0 = SpillingKt.nullOutSpilledVariable(telemetryEventKey2);
            identityTokenProvider$refreshToken$2.L$1 = SpillingKt.nullOutSpilledVariable(token2);
            identityTokenProvider$refreshToken$2.L$2 = SpillingKt.nullOutSpilledVariable(token);
            identityTokenProvider$refreshToken$2.L$3 = SpillingKt.nullOutSpilledVariable(accessJWT$IdentitySDK_release);
            identityTokenProvider$refreshToken$2.L$4 = SpillingKt.nullOutSpilledVariable(failure);
            identityTokenProvider$refreshToken$2.label = 3;
            objFlatMap = SIResultExtensionsKt.flatMap(failure, identityTokenProvider$refreshToken$6, identityTokenProvider$refreshToken$2);
            if (objFlatMap == coroutine_suspended) {
                return objFlatMap;
            }
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objRefreshCurrentToken);
                return objRefreshCurrentToken;
            }
            JWT jwt2 = (JWT) identityTokenProvider$refreshToken$3.L$3;
            Token token5 = (Token) identityTokenProvider$refreshToken$3.L$2;
            com.disney.id.android.model.Token token6 = (com.disney.id.android.model.Token) identityTokenProvider$refreshToken$3.L$1;
            TelemetryEventKey telemetryEventKey5 = (TelemetryEventKey) identityTokenProvider$refreshToken$3.L$0;
            ResultKt.throwOnFailure(objRefreshCurrentToken);
            accessJWT$IdentitySDK_release = jwt2;
            token = token5;
            telemetryEventKey2 = telemetryEventKey5;
            identityTokenProvider$refreshToken$2 = identityTokenProvider$refreshToken$3;
            token2 = token6;
            TokenResult tokenResult = (TokenResult) objRefreshCurrentToken;
            if (tokenResult.getToken() != null) {
                failure = new SIResult.Success(tokenResult.getToken());
            } else {
                if (Identity.INSTANCE.getState().getValue() == IdentityState.DEGRADED) {
                    InternalSDKError error = tokenResult.getError();
                    if (error != null) {
                        identityTokenProvider.mapInternalErrorToCommonError(error, telemetryEventKey2);
                    }
                    return new SIResult.Success(identityTokenProvider.handleDegradedStateRefreshFailure(telemetryEventKey2, token2, true));
                }
                InternalSDKError error2 = tokenResult.getError();
                if (error2 == null) {
                    commonErrorHandleMissingTokenError$default = handleMissingTokenError$default(identityTokenProvider, telemetryEventKey2, "Failed to refresh authenticated token", "refresh_failed", null, 8, null);
                } else {
                    commonErrorHandleMissingTokenError$default = identityTokenProvider.isAuthenticationExpired(error2) ? IdentitySDKErrorExtensionsKt.toCommonError(handleAuthenticationExpiredError$default(identityTokenProvider, telemetryEventKey2, null, null, 6, null)) : identityTokenProvider.mapInternalErrorToCommonError(error2, telemetryEventKey2);
                    if (commonErrorHandleMissingTokenError$default == null) {
                        commonErrorHandleMissingTokenError$default = handleMissingTokenError$default(identityTokenProvider, telemetryEventKey2, "Failed to refresh authenticated token", "refresh_failed", null, 8, null);
                    }
                }
                failure = new SIResult.Failure(commonErrorHandleMissingTokenError$default);
                identityTokenProvider = this;
            }
            IdentityTokenProvider$refreshToken$2 identityTokenProvider$refreshToken$7 = new IdentityTokenProvider$refreshToken$2(identityTokenProvider, telemetryEventKey2, null);
            identityTokenProvider$refreshToken$2.L$0 = SpillingKt.nullOutSpilledVariable(telemetryEventKey2);
            identityTokenProvider$refreshToken$2.L$1 = SpillingKt.nullOutSpilledVariable(token2);
            identityTokenProvider$refreshToken$2.L$2 = SpillingKt.nullOutSpilledVariable(token);
            identityTokenProvider$refreshToken$2.L$3 = SpillingKt.nullOutSpilledVariable(accessJWT$IdentitySDK_release);
            identityTokenProvider$refreshToken$2.L$4 = SpillingKt.nullOutSpilledVariable(failure);
            identityTokenProvider$refreshToken$2.label = 3;
            objFlatMap = SIResultExtensionsKt.flatMap(failure, identityTokenProvider$refreshToken$7, identityTokenProvider$refreshToken$2);
            if (objFlatMap == coroutine_suspended) {
                return objFlatMap;
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Nullable
    public final Object resetGrant(@NotNull Continuation<? super SIResult<Unit>> continuation) throws Throwable {
        C01561 c01561;
        TelemetryEventKey telemetryEventKey;
        TelemetryEventKey telemetryEventKey2;
        TelemetryEventKey telemetryEventKey3;
        if (continuation instanceof C01561) {
            c01561 = (C01561) continuation;
            int i = c01561.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01561.label = i - Integer.MIN_VALUE;
            } else {
                c01561 = new C01561(continuation);
            }
        } else {
            c01561 = new C01561(continuation);
        }
        Object obj = c01561.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01561.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Stumper stumper = this.stumper;
            LogCategory logCategory = LogCategory.STREAMING_INTERFACE;
            Stumper.d$default(stumper, "IdentityTokenProvider", "resetGrant", logCategory, null, 8, null);
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(this.telemetry, null, EventAction.TOKEN_PROVIDER_RESET_GRANT, null, null, null, false, null, null, 253, null);
            try {
                SiteConfig siteConfig = this.siteConfigHolder.getSiteConfig();
                DeviceRegistrationStrategy deviceRegistrationStrategy = SiteConfigExtensionsKt.getDeviceRegistrationStrategy(siteConfig);
                Stumper.d$default(this.stumper, "IdentityTokenProvider", "resetGrant: strategy=" + deviceRegistrationStrategy, logCategory, null, 8, null);
                Telemetry.appendCodes$default(this.telemetry, telemetryEventKeyStartEvent$default, null, null, "strategy(" + deviceRegistrationStrategy + ")", null, null, 54, null);
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                try {
                    int i3 = WhenMappings.$EnumSwitchMapping$0[deviceRegistrationStrategy.ordinal()];
                    if (i3 == 1 || i3 == 2) {
                        Stumper.d$default(this.stumper, "IdentityTokenProvider", "resetGrant: Clearing unified device grant for strategy " + deviceRegistrationStrategy, logCategory, null, 8, null);
                        this.deviceHolder.set(null);
                        this.tokenHolder.setDeviceToken(null);
                        LocalStorage.remove$default(this.secureStorage, IdentityBridgeKt.registeredDeviceKey(this.identityConfig), null, 2, null);
                        LocalStorage.remove$default(this.secureStorage, IdentityBridgeKt.deviceTokenKey(this.identityConfig), null, 2, null);
                        Stumper.d$default(this.stumper, "IdentityTokenProvider", "resetGrant: Triggering device re-registration", logCategory, null, 8, null);
                        Session session = this.session;
                        c01561.L$0 = telemetryEventKey;
                        c01561.L$1 = SpillingKt.nullOutSpilledVariable(siteConfig);
                        c01561.L$2 = SpillingKt.nullOutSpilledVariable(deviceRegistrationStrategy);
                        c01561.label = 1;
                        if (session.registerDevice(c01561) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        telemetryEventKey2 = telemetryEventKey;
                        telemetryEventKey3 = telemetryEventKey2;
                    } else {
                        if (i3 != 3 && i3 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Stumper.d$default(this.stumper, "IdentityTokenProvider", "resetGrant: Clearing streaming device grant for strategy " + deviceRegistrationStrategy, logCategory, null, 8, null);
                        this.deviceHolder.setStreamingGrant(null);
                        this.tokenHolder.setDeviceToken(null);
                        LocalStorage.remove$default(this.secureStorage, IdentityBridgeKt.streamingGrantKey(this.identityConfig), null, 2, null);
                        LocalStorage.remove$default(this.secureStorage, IdentityBridgeKt.deviceTokenKey(this.identityConfig), null, 2, null);
                        Stumper.d$default(this.stumper, "IdentityTokenProvider", "resetGrant: No re-registration for strategy " + deviceRegistrationStrategy, logCategory, null, 8, null);
                        Unit unit = Unit.INSTANCE;
                        telemetryEventKey3 = telemetryEventKey;
                    }
                } catch (Throwable th) {
                    th = th;
                    telemetryEventKey2 = telemetryEventKey;
                    Telemetry.finishEvent$default(this.telemetry, telemetryEventKey2, null, null, null, false, null, 62, null);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                telemetryEventKey = telemetryEventKeyStartEvent$default;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            telemetryEventKey2 = (TelemetryEventKey) c01561.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                telemetryEventKey3 = telemetryEventKey2;
            } catch (Throwable th3) {
                th = th3;
                Telemetry.finishEvent$default(this.telemetry, telemetryEventKey2, null, null, null, false, null, 62, null);
                throw th;
            }
        }
        try {
            SIResult.Success success = new SIResult.Success(Unit.INSTANCE);
            Telemetry.finishEvent$default(this.telemetry, telemetryEventKey3, null, null, null, false, null, 62, null);
            return success;
        } catch (Throwable th4) {
            th = th4;
            telemetryEventKey2 = telemetryEventKey3;
            Telemetry.finishEvent$default(this.telemetry, telemetryEventKey2, null, null, null, false, null, 62, null);
            throw th;
        }
    }

    @Nullable
    public final Object setAuthenticatedToken$IdentitySDK_release(@Nullable com.disney.id.android.model.Token token, @NotNull TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super SIResult<Unit>> continuation) {
        Stumper.d$default(this.stumper, "IdentityTokenProvider", "setAuthenticatedToken", LogCategory.STREAMING_INTERFACE, null, 8, null);
        return processAuthenticatedToken(token, telemetryEventKey, continuation);
    }

    @NotNull
    public final SIResult<Unit> setDevice(@Nullable final Grant grant, @Nullable final com.disney.id.android.model.Token token) {
        Stumper.d$default(this.stumper, "IdentityTokenProvider", "setDevice (Streaming): HasGrant: " + (grant != null) + ", HasToken: " + (token != null) + ", isLegacyGrant: " + (grant != null ? Boolean.valueOf(GrantExtensionsKt.isLegacy(grant)) : null), LogCategory.STREAMING_INTERFACE, null, 8, null);
        final TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(this.telemetry, null, EventAction.TOKEN_PROVIDER_SET_DEVICE, null, null, null, false, null, null, 253, null);
        SIResult<Unit> sIResult = (SIResult) this.session.withCommitLock(new Function0() { // from class: com.disney.id.android.streaminginterface.a
            public final Object invoke() {
                return IdentityTokenProvider.setDevice$lambda$10(grant, token, this, telemetryEventKeyStartEvent$default);
            }
        });
        Telemetry.finishEvent$default(this.telemetry, telemetryEventKeyStartEvent$default, null, null, null, false, null, 62, null);
        return sIResult;
    }
}
