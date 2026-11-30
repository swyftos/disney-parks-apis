package com.disney.id.android.session;

import androidx.compose.animation.core.MutatorMutex$;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.bridge.IdentityBridgeKt;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.core.deviceregistration.Defaults;
import com.disney.id.android.core.deviceregistration.Fingerprint;
import com.disney.id.android.core.deviceregistration.OsDeviceId;
import com.disney.id.android.core.deviceregistration.RegisterIdentityDeviceResponse;
import com.disney.id.android.core.deviceregistration.RegisteredDevice;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceKt;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.core.guest.GuestHolder;
import com.disney.id.android.core.guest.GuestWrapper;
import com.disney.id.android.core.guest.Profile;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.state.IdentityEvent;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.core.token.ErrorResponsesList;
import com.disney.id.android.core.token.ErrorsResponseVariant;
import com.disney.id.android.core.token.RefreshTokenErrorHelperKt;
import com.disney.id.android.core.token.RefreshTokenErrorResponseVariant;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.core.token.TokenResponse;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.error.InternalSDKError;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.lightbox.WebToNativeBridgeBase;
import com.disney.id.android.model.InlineNewsletterDetail;
import com.disney.id.android.model.LegalDisclosure;
import com.disney.id.android.model.MarketingDetail;
import com.disney.id.android.network.Error;
import com.disney.id.android.network.ErrorExtensions;
import com.disney.id.android.network.IdentityProviderService;
import com.disney.id.android.network.MarketingStatus;
import com.disney.id.android.network.NetworkErrorResponse;
import com.disney.id.android.network.NetworkResponse;
import com.disney.id.android.network.OrchestrationResponse;
import com.disney.id.android.network.OrchestrationService;
import com.disney.id.android.network.UpdateMarketingRequestBody;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.EventAction;
import com.disney.id.android.telemetry.IdentityTelemetry;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: compiled from: IdentitySession.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u0095\u00012\u00020\u0001:\u0002\u0095\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010Z\u001a\u00020[H\u0016J\u0012\u0010\\\u001a\u00020[2\b\u0010]\u001a\u0004\u0018\u00010^H\u0016J\b\u0010_\u001a\u00020`H\u0016J\"\u0010a\u001a\u00020b2\b\u0010c\u001a\u0004\u0018\u00010d2\b\u0010]\u001a\u0004\u0018\u00010^H\u0096@¢\u0006\u0002\u0010eJ\u0012\u0010f\u001a\u00020`2\b\u0010]\u001a\u0004\u0018\u00010^H\u0016J\u001e\u0010g\u001a\u00020[2\b\u0010h\u001a\u0004\u0018\u00010i2\n\b\u0002\u0010j\u001a\u0004\u0018\u00010^H\u0002J\"\u0010k\u001a\u00020R2\b\u0010]\u001a\u0004\u0018\u00010^2\b\u0010l\u001a\u0004\u0018\u00010mH\u0096@¢\u0006\u0002\u0010nJ\"\u0010O\u001a\b\u0012\u0004\u0012\u00020R0Q2\b\u0010]\u001a\u0004\u0018\u00010^2\b\u0010l\u001a\u0004\u0018\u00010mH\u0002J \u0010o\u001a\u00020`2\u0006\u0010]\u001a\u00020^2\u000e\u0010p\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030qH\u0002J\u0010\u0010r\u001a\u00020s2\u0006\u0010t\u001a\u00020uH\u0002J#\u0010v\u001a\u00020[2\b\u0010w\u001a\u0004\u0018\u00010s2\n\b\u0002\u0010j\u001a\u0004\u0018\u00010^H\u0000¢\u0006\u0002\bxJ\"\u0010y\u001a\u00020z2\b\u0010]\u001a\u0004\u0018\u00010^2\b\u0010c\u001a\u0004\u0018\u00010dH\u0096@¢\u0006\u0002\u0010{J\u001c\u0010|\u001a\u00020[2\b\u0010]\u001a\u0004\u0018\u00010^2\b\u0010c\u001a\u0004\u0018\u00010dH\u0016J\b\u0010}\u001a\u00020~H\u0016J\u001e\u0010\u007f\u001a\u00020[2\b\u0010\u0080\u0001\u001a\u00030\u0081\u00012\n\b\u0002\u0010j\u001a\u0004\u0018\u00010^H\u0002J\u0013\u0010\u0082\u0001\u001a\u00020`2\b\u0010j\u001a\u0004\u0018\u00010^H\u0016J\u0015\u0010\u0083\u0001\u001a\u00020[2\n\b\u0002\u0010j\u001a\u0004\u0018\u00010^H\u0002J\u0011\u0010\u0084\u0001\u001a\u00030\u0085\u0001H\u0096@¢\u0006\u0003\u0010\u0086\u0001J.\u0010\u0087\u0001\u001a\u00020b2\b\u0010\u0088\u0001\u001a\u00030\u0089\u00012\b\u0010c\u001a\u0004\u0018\u00010d2\b\u0010]\u001a\u0004\u0018\u00010^H\u0096@¢\u0006\u0003\u0010\u008a\u0001J/\u0010\u008b\u0001\u001a\u00030\u008c\u00012\b\u0010\u008d\u0001\u001a\u00030\u008e\u00012\b\u0010c\u001a\u0004\u0018\u00010d2\b\u0010]\u001a\u0004\u0018\u00010^H\u0096@¢\u0006\u0003\u0010\u008f\u0001J\u001f\u0010\u0090\u0001\u001a\u00030\u0091\u00012\b\u0010\u0092\u0001\u001a\u00030\u008e\u00012\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010dH\u0002J\u000b\u0010\u0094\u0001\u001a\u0004\u0018\u00010mH\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\n\u001a\u00020\u000b8\u0000@\u0000X\u0081.¢\u0006\u0014\n\u0000\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0011\u001a\u00020\u000b8\u0000@\u0000X\u0081.¢\u0006\u0014\n\u0000\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001e\u0010\u0015\u001a\u00020\u00168\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\u00020\u001c8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010!\u001a\u00020\"8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010'\u001a\u00020(8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001e\u0010-\u001a\u00020.8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001e\u00103\u001a\u0002048\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001e\u00109\u001a\u00020:8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001e\u0010?\u001a\u00020@8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010E\u001a\u00020.8\u0000@\u0000X\u0081.¢\u0006\u0014\n\u0000\u0012\u0004\bF\u0010\u0003\u001a\u0004\bG\u00100\"\u0004\bH\u00102R\u001e\u0010I\u001a\u00020J8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001c\u0010O\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020R\u0018\u00010Q0PX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010S\u001a\b\u0012\u0004\u0012\u00020U0TX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020U0W8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bX\u0010Y¨\u0006\u0096\u0001"}, d2 = {"Lcom/disney/id/android/session/IdentitySession;", "Lcom/disney/id/android/session/Session;", "<init>", "()V", "guestHolder", "Lcom/disney/id/android/core/guest/GuestHolder;", "getGuestHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/guest/GuestHolder;", "setGuestHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/guest/GuestHolder;)V", "secureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "getSecureStorage$IdentitySDK_release$annotations", "getSecureStorage$IdentitySDK_release", "()Lcom/disney/id/android/storage/LocalStorage;", "setSecureStorage$IdentitySDK_release", "(Lcom/disney/id/android/storage/LocalStorage;)V", "unsecureStorage", "getUnsecureStorage$IdentitySDK_release$annotations", "getUnsecureStorage$IdentitySDK_release", "setUnsecureStorage$IdentitySDK_release", "swid", "Lcom/disney/id/android/core/swid/SWID;", "getSwid$IdentitySDK_release", "()Lcom/disney/id/android/core/swid/SWID;", "setSwid$IdentitySDK_release", "(Lcom/disney/id/android/core/swid/SWID;)V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "getTelemetry$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/Telemetry;", "setTelemetry$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/Telemetry;)V", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "getIdentityConfig$IdentitySDK_release", "()Lcom/disney/id/android/core/configuration/IdentityConfig;", "setIdentityConfig$IdentitySDK_release", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)V", "defaultScope", "Lkotlinx/coroutines/CoroutineScope;", "getDefaultScope$IdentitySDK_release", "()Lkotlinx/coroutines/CoroutineScope;", "setDefaultScope$IdentitySDK_release", "(Lkotlinx/coroutines/CoroutineScope;)V", "identityProviderService", "Lcom/disney/id/android/network/IdentityProviderService;", "getIdentityProviderService$IdentitySDK_release", "()Lcom/disney/id/android/network/IdentityProviderService;", "setIdentityProviderService$IdentitySDK_release", "(Lcom/disney/id/android/network/IdentityProviderService;)V", "orchestrationService", "Lcom/disney/id/android/network/OrchestrationService;", "getOrchestrationService$IdentitySDK_release", "()Lcom/disney/id/android/network/OrchestrationService;", "setOrchestrationService$IdentitySDK_release", "(Lcom/disney/id/android/network/OrchestrationService;)V", "siteConfigHolder", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "getSiteConfigHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "setSiteConfigHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/scalp/SiteConfigHolder;)V", "refreshTokenScope", "getRefreshTokenScope$IdentitySDK_release$annotations", "getRefreshTokenScope$IdentitySDK_release", "setRefreshTokenScope$IdentitySDK_release", "registeredDeviceHolder", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "getRegisteredDeviceHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "setRegisteredDeviceHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;)V", "refreshTokenJob", "Ljava/util/concurrent/atomic/AtomicReference;", "Lkotlinx/coroutines/Deferred;", "Lcom/disney/id/android/session/TokenResult;", "_eventFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/disney/id/android/core/state/IdentityEvent;", "eventFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "getEventFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", "close", "", "clearLocalStorage", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "isLoggedIn", "", "refreshGuest", "Lcom/disney/id/android/session/ServiceGuestResult;", "identityOptions", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "(Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadGuestFromStorage", "saveGuestToStorage", "guestWrapper", "Lcom/disney/id/android/core/guest/GuestWrapper;", "eventKey", "refreshToken", "sourceEventInfo", "", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldRetryRefreshToken", "response", "Lcom/disney/id/android/network/NetworkResponse;", "processNewToken", "Lcom/disney/id/android/core/token/Token;", "tokenResponse", "Lcom/disney/id/android/core/token/TokenResponse;", "saveTokenToStorage", "token", "saveTokenToStorage$IdentitySDK_release", "getConsentToken", "Lcom/disney/id/android/session/ConsentTokenResult;", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", WebToNativeBridgeBase.LIGHTBOX_EVENT_LOGOUT, "buildFingerprint", "Lcom/disney/id/android/core/deviceregistration/Fingerprint;", "saveRegisteredDevice", "registeredDevice", "Lcom/disney/id/android/core/deviceregistration/RegisteredDevice;", "loadRegisteredDeviceFromStorage", "removeRegisteredDeviceFromStorage", "registerDevice", "Lcom/disney/id/android/session/RegisterDeviceResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateGuest", "guestUpdates", "Lcom/disney/id/android/network/UpdateGuestRequestBody;", "(Lcom/disney/id/android/network/UpdateGuestRequestBody;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMarketing", "Lcom/disney/id/android/session/MarketingResult;", "updateDetails", "Lcom/disney/id/android/model/InlineNewsletterDetail;", "(Lcom/disney/id/android/model/InlineNewsletterDetail;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNewsletterBodyForLoggedOutUser", "Lcom/disney/id/android/network/UpdateMarketingRequestBody;", "buDetails", "options", "getCountryCode", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class IdentitySession implements Session {
    public static final String FINGERPRINT_KEY = "fingerprint";
    public static final String LEGACY_DEVICEID_KEY = "device-id";
    private final MutableSharedFlow<IdentityEvent> _eventFlow;

    @Inject
    public CoroutineScope defaultScope;

    @Inject
    public GuestHolder guestHolder;

    @Inject
    public IdentityConfig identityConfig;

    @Inject
    public IdentityProviderService identityProviderService;

    @Inject
    public OrchestrationService orchestrationService;
    private final AtomicReference<Deferred<TokenResult>> refreshTokenJob = new AtomicReference<>(null);

    @Inject
    public CoroutineScope refreshTokenScope;

    @Inject
    public RegisteredDeviceHolder registeredDeviceHolder;

    @Inject
    public LocalStorage secureStorage;

    @Inject
    public SiteConfigHolder siteConfigHolder;

    @Inject
    public Stumper stumper;

    @Inject
    public SWID swid;

    @Inject
    public Telemetry telemetry;

    @Inject
    public LocalStorage unsecureStorage;
    public static final int $stable = 8;
    private static final String TAG = "IdentitySession";

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$getConsentToken$1, reason: invalid class name */
    /* JADX INFO: compiled from: IdentitySession.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {440, 869, 440}, m = "getConsentToken", n = {"telemetryEventKey", "identityOptions", "serviceEventKey", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentitySession$getConsentToken$consentTokenResponse$1", "telemetryEventKey", "identityOptions", "serviceEventKey", "result$iv$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "telemetryEventKey", "identityOptions", "serviceEventKey", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentitySession$getConsentToken$consentTokenResponse$1"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$10;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.getConsentToken(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$refreshGuest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: IdentitySession.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_MOVED_REGION, 869, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_MOVED_REGION}, m = "refreshGuest", n = {"identityOptions", "telemetryEventKey", "eventKey", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentitySession$refreshGuest$refreshGuestResponse$1", "identityOptions", "telemetryEventKey", "eventKey", "result$iv$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "identityOptions", "telemetryEventKey", "eventKey", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentitySession$refreshGuest$refreshGuestResponse$1"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"})
    static final class C01181 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$10;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C01181(Continuation<? super C01181> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.refreshGuest(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$refreshToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: IdentitySession.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0}, l = {310}, m = "refreshToken", n = {"telemetryEventKey", "sourceEventInfo", "tempRefreshTokenJob", "currentJob", "jobIsNotRunning"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0"})
    static final class C01191 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C01191(Continuation<? super C01191> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.refreshToken(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$registerDevice$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: IdentitySession.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 1, 1}, l = {647, 655}, m = "registerDevice", n = {"serviceEventKey", IdentitySession.FINGERPRINT_KEY, "serviceEventKey", IdentitySession.FINGERPRINT_KEY}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C01211 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01211(Continuation<? super C01211> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.registerDevice((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$updateGuest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: IdentitySession.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {728, 869, 728}, m = "updateGuest", n = {"guestUpdates", "identityOptions", "telemetryEventKey", "serviceEventKey", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentitySession$updateGuest$updateGuestResponse$1", "guestUpdates", "identityOptions", "telemetryEventKey", "serviceEventKey", "result$iv$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "guestUpdates", "identityOptions", "telemetryEventKey", "serviceEventKey", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentitySession$updateGuest$updateGuestResponse$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"})
    static final class C01221 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$10;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C01221(Continuation<? super C01221> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.updateGuest(null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$updateMarketing$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: IdentitySession.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {794, 869, 794}, m = "updateMarketing", n = {"updateDetails", "identityOptions", "telemetryEventKey", "serviceEventKey", "newslettersBody", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentitySession$updateMarketing$updateMarketingResponse$1", "updateDetails", "identityOptions", "telemetryEventKey", "serviceEventKey", "newslettersBody", "result$iv$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "updateDetails", "identityOptions", "telemetryEventKey", "serviceEventKey", "newslettersBody", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentitySession$updateMarketing$updateMarketingResponse$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"})
    static final class C01231 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$10;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C01231(Continuation<? super C01231> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentitySession.this.updateMarketing(null, null, null, (Continuation) this);
        }
    }

    @Named(DIModule.REFRESH_TOKEN_SCOPE)
    public static /* synthetic */ void getRefreshTokenScope$IdentitySDK_release$annotations() {
    }

    @Named(DIModule.SECURE_STORAGE)
    public static /* synthetic */ void getSecureStorage$IdentitySDK_release$annotations() {
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static /* synthetic */ void getUnsecureStorage$IdentitySDK_release$annotations() {
    }

    public IdentitySession() {
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
        this._eventFlow = SharedFlowKt.MutableSharedFlow$default(0, 0, (BufferOverflow) null, 7, (Object) null);
    }

    public final GuestHolder getGuestHolder$IdentitySDK_release() {
        GuestHolder guestHolder = this.guestHolder;
        if (guestHolder != null) {
            return guestHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("guestHolder");
        return null;
    }

    public final void setGuestHolder$IdentitySDK_release(GuestHolder guestHolder) {
        Intrinsics.checkNotNullParameter(guestHolder, "<set-?>");
        this.guestHolder = guestHolder;
    }

    public final LocalStorage getSecureStorage$IdentitySDK_release() {
        LocalStorage localStorage = this.secureStorage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("secureStorage");
        return null;
    }

    public final void setSecureStorage$IdentitySDK_release(LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.secureStorage = localStorage;
    }

    public final LocalStorage getUnsecureStorage$IdentitySDK_release() {
        LocalStorage localStorage = this.unsecureStorage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("unsecureStorage");
        return null;
    }

    public final void setUnsecureStorage$IdentitySDK_release(LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.unsecureStorage = localStorage;
    }

    public final SWID getSwid$IdentitySDK_release() {
        SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    public final void setSwid$IdentitySDK_release(SWID swid) {
        Intrinsics.checkNotNullParameter(swid, "<set-?>");
        this.swid = swid;
    }

    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    public final void setStumper$IdentitySDK_release(Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    public final Telemetry getTelemetry$IdentitySDK_release() {
        Telemetry telemetry = this.telemetry;
        if (telemetry != null) {
            return telemetry;
        }
        Intrinsics.throwUninitializedPropertyAccessException("telemetry");
        return null;
    }

    public final void setTelemetry$IdentitySDK_release(Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(telemetry, "<set-?>");
        this.telemetry = telemetry;
    }

    public final IdentityConfig getIdentityConfig$IdentitySDK_release() {
        IdentityConfig identityConfig = this.identityConfig;
        if (identityConfig != null) {
            return identityConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identityConfig");
        return null;
    }

    public final void setIdentityConfig$IdentitySDK_release(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<set-?>");
        this.identityConfig = identityConfig;
    }

    public final CoroutineScope getDefaultScope$IdentitySDK_release() {
        CoroutineScope coroutineScope = this.defaultScope;
        if (coroutineScope != null) {
            return coroutineScope;
        }
        Intrinsics.throwUninitializedPropertyAccessException("defaultScope");
        return null;
    }

    public final void setDefaultScope$IdentitySDK_release(CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<set-?>");
        this.defaultScope = coroutineScope;
    }

    public final IdentityProviderService getIdentityProviderService$IdentitySDK_release() {
        IdentityProviderService identityProviderService = this.identityProviderService;
        if (identityProviderService != null) {
            return identityProviderService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identityProviderService");
        return null;
    }

    public final void setIdentityProviderService$IdentitySDK_release(IdentityProviderService identityProviderService) {
        Intrinsics.checkNotNullParameter(identityProviderService, "<set-?>");
        this.identityProviderService = identityProviderService;
    }

    public final OrchestrationService getOrchestrationService$IdentitySDK_release() {
        OrchestrationService orchestrationService = this.orchestrationService;
        if (orchestrationService != null) {
            return orchestrationService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("orchestrationService");
        return null;
    }

    public final void setOrchestrationService$IdentitySDK_release(OrchestrationService orchestrationService) {
        Intrinsics.checkNotNullParameter(orchestrationService, "<set-?>");
        this.orchestrationService = orchestrationService;
    }

    public final SiteConfigHolder getSiteConfigHolder$IdentitySDK_release() {
        SiteConfigHolder siteConfigHolder = this.siteConfigHolder;
        if (siteConfigHolder != null) {
            return siteConfigHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("siteConfigHolder");
        return null;
    }

    public final void setSiteConfigHolder$IdentitySDK_release(SiteConfigHolder siteConfigHolder) {
        Intrinsics.checkNotNullParameter(siteConfigHolder, "<set-?>");
        this.siteConfigHolder = siteConfigHolder;
    }

    public final CoroutineScope getRefreshTokenScope$IdentitySDK_release() {
        CoroutineScope coroutineScope = this.refreshTokenScope;
        if (coroutineScope != null) {
            return coroutineScope;
        }
        Intrinsics.throwUninitializedPropertyAccessException("refreshTokenScope");
        return null;
    }

    public final void setRefreshTokenScope$IdentitySDK_release(CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<set-?>");
        this.refreshTokenScope = coroutineScope;
    }

    public final RegisteredDeviceHolder getRegisteredDeviceHolder$IdentitySDK_release() {
        RegisteredDeviceHolder registeredDeviceHolder = this.registeredDeviceHolder;
        if (registeredDeviceHolder != null) {
            return registeredDeviceHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("registeredDeviceHolder");
        return null;
    }

    public final void setRegisteredDeviceHolder$IdentitySDK_release(RegisteredDeviceHolder registeredDeviceHolder) {
        Intrinsics.checkNotNullParameter(registeredDeviceHolder, "<set-?>");
        this.registeredDeviceHolder = registeredDeviceHolder;
    }

    @Override // com.disney.id.android.session.Session
    public SharedFlow<IdentityEvent> getEventFlow() {
        return FlowKt.asSharedFlow(this._eventFlow);
    }

    @Override // com.disney.id.android.session.Session
    public void close() {
        Job job = (Deferred) this.refreshTokenJob.get();
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.refreshTokenJob.set(null);
    }

    @Override // com.disney.id.android.session.Session
    public void clearLocalStorage(TelemetryEventKey telemetryEventKey) {
        Stumper stumper$IdentitySDK_release = getStumper$IdentitySDK_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Stumper.d$default(stumper$IdentitySDK_release, str, "Clearing local storage", null, null, 12, null);
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey != null ? telemetryEventKey.getConversationId() : null, EventAction.LOG_CLEAR_STORAGE, null, null, null, false, null, 92, null);
        boolean zIsLoggedIn = isLoggedIn();
        getGuestHolder$IdentitySDK_release().set(null);
        Set<String> setKeySet = getSecureStorage$IdentitySDK_release().getAll().keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (StringsKt.startsWith$default((String) obj, getIdentityConfig$IdentitySDK_release().getClientId(), false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, "clearResult(" + arrayList2 + ")", false, 22, null);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            LocalStorage.remove$default(getSecureStorage$IdentitySDK_release(), (String) it.next(), null, 2, null);
        }
        if (zIsLoggedIn) {
            getSwid$IdentitySDK_release().generateAnonymousSWID();
            BuildersKt.launch$default(getDefaultScope$IdentitySDK_release(), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass4(null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$clearLocalStorage$4, reason: invalid class name */
    /* JADX INFO: compiled from: IdentitySession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession$clearLocalStorage$4", f = "IdentitySession.kt", i = {}, l = {181}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IdentitySession.this.new AnonymousClass4(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (IdentitySession.this._eventFlow.emit(IdentityEvent.ON_LOGOUT, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.disney.id.android.session.Session
    public boolean isLoggedIn() {
        Token token;
        Stumper stumper$IdentitySDK_release = getStumper$IdentitySDK_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Stumper.d$default(stumper$IdentitySDK_release, str, "Retrieving isLoggedIn status", null, null, 12, null);
        Guest guest = getGuestHolder$IdentitySDK_release().get();
        if (guest == null || (token = guest.getToken()) == null) {
            return false;
        }
        return Token.isValid$default(token, 0L, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0130  */
    /* JADX WARN: Code duplicated, block: B:27:0x013e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0143  */
    /* JADX WARN: Code duplicated, block: B:32:0x019e  */
    /* JADX WARN: Code duplicated, block: B:35:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:37:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:40:0x0212  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0212 -> B:17:0x008d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.id.android.session.Session
    public java.lang.Object refreshGuest(com.disney.id.android.core.configuration.IdentityOptions r28, com.disney.id.android.telemetry.TelemetryEventKey r29, kotlin.coroutines.Continuation<? super com.disney.id.android.session.ServiceGuestResult> r30) {
        /*
            Method dump skipped, instruction units count: 881
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.session.IdentitySession.refreshGuest(com.disney.id.android.core.configuration.IdentityOptions, com.disney.id.android.telemetry.TelemetryEventKey, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.disney.id.android.session.Session
    public boolean loadGuestFromStorage(TelemetryEventKey telemetryEventKey) {
        Guest oneIdGuest;
        Profile profile;
        Stumper stumper$IdentitySDK_release = getStumper$IdentitySDK_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        String swid = null;
        Stumper.d$default(stumper$IdentitySDK_release, str, "Loading Guest from storage", null, null, 12, null);
        Token token = (Token) getSecureStorage$IdentitySDK_release().getOptional(IdentityBridgeKt.tokenKey(getIdentityConfig$IdentitySDK_release()), null, Token.class, telemetryEventKey);
        GuestWrapper guestWrapper = (GuestWrapper) getSecureStorage$IdentitySDK_release().getOptional(IdentityBridgeKt.guestKey(getIdentityConfig$IdentitySDK_release()), null, GuestWrapper.class, telemetryEventKey);
        if (token == null) {
            return false;
        }
        if (guestWrapper != null && (oneIdGuest = guestWrapper.getOneIdGuest()) != null && (profile = oneIdGuest.getProfile()) != null) {
            swid = profile.getSwid();
        }
        if (swid == null) {
            return false;
        }
        getGuestHolder$IdentitySDK_release().set(guestWrapper.toGuest(token));
        getSwid$IdentitySDK_release().set(guestWrapper.getOneIdGuest().getProfile().getSwid());
        return true;
    }

    static /* synthetic */ void saveGuestToStorage$default(IdentitySession identitySession, GuestWrapper guestWrapper, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        identitySession.saveGuestToStorage(guestWrapper, telemetryEventKey);
    }

    private final void saveGuestToStorage(GuestWrapper guestWrapper, TelemetryEventKey eventKey) {
        Stumper stumper$IdentitySDK_release = getStumper$IdentitySDK_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Stumper.d$default(stumper$IdentitySDK_release, str, "Saving guest to storage", null, null, 12, null);
        if (guestWrapper != null) {
            Boolean.valueOf(getSecureStorage$IdentitySDK_release().put(IdentityBridgeKt.guestKey(getIdentityConfig$IdentitySDK_release()), guestWrapper, GuestWrapper.class, eventKey));
        } else {
            new Function0() { // from class: com.disney.id.android.session.IdentitySession$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return IdentitySession.saveGuestToStorage$lambda$8(this.f$0);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit saveGuestToStorage$lambda$8(IdentitySession identitySession) {
        Stumper stumper$IdentitySDK_release = identitySession.getStumper$IdentitySDK_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Stumper.e$default(stumper$IdentitySDK_release, str, "Attempt to save a null guest.", null, null, 12, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.disney.id.android.session.Session
    public Object refreshToken(TelemetryEventKey telemetryEventKey, String str, Continuation<? super TokenResult> continuation) {
        C01191 c01191;
        if (continuation instanceof C01191) {
            c01191 = (C01191) continuation;
            if ((c01191.label & Integer.MIN_VALUE) != 0) {
                c01191.label -= Integer.MIN_VALUE;
            } else {
                c01191 = new C01191(continuation);
            }
        } else {
            c01191 = new C01191(continuation);
        }
        Object objAwait = c01191.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c01191.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAwait);
            Stumper stumper$IdentitySDK_release = getStumper$IdentitySDK_release();
            String str2 = TAG;
            Intrinsics.checkNotNullExpressionValue(str2, "TAG");
            Stumper.d$default(stumper$IdentitySDK_release, str2, "Attempting to refresh token", null, null, 12, null);
            Job jobRefreshTokenJob = refreshTokenJob(telemetryEventKey, str);
            boolean zM = MutatorMutex$.ExternalSyntheticBackportWithForwarding0.m(this.refreshTokenJob, (Object) null, jobRefreshTokenJob);
            Deferred<TokenResult> deferred = this.refreshTokenJob.get();
            if (deferred == null) {
                return new TokenResult(null, InternalSDKError.Unhandled.INSTANCE, null, 4, null);
            }
            if (zM) {
                Stumper.Companion companion = Stumper.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                Stumper.Companion.i$default(companion, str2, "Starting job to refresh token ", null, null, 12, null);
                Boxing.boxBoolean(deferred.start());
            } else {
                Stumper.Companion companion2 = Stumper.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                Stumper.Companion.i$default(companion2, str2, "Refresh token in progress, waiting for original refresh token call result", null, null, 12, null);
                Job.DefaultImpls.cancel$default(jobRefreshTokenJob, (CancellationException) null, 1, (Object) null);
            }
            c01191.L$0 = SpillingKt.nullOutSpilledVariable(telemetryEventKey);
            c01191.L$1 = SpillingKt.nullOutSpilledVariable(str);
            c01191.L$2 = SpillingKt.nullOutSpilledVariable(jobRefreshTokenJob);
            c01191.L$3 = SpillingKt.nullOutSpilledVariable(deferred);
            c01191.Z$0 = zM;
            c01191.label = 1;
            objAwait = deferred.await(c01191);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z = c01191.Z$0;
            ResultKt.throwOnFailure(objAwait);
        }
        TokenResult tokenResult = (TokenResult) objAwait;
        Stumper.Companion companion3 = Stumper.INSTANCE;
        String str3 = TAG;
        Intrinsics.checkNotNullExpressionValue(str3, "TAG");
        Stumper.Companion.d$default(companion3, str3, "Cleaning up refresh token job", null, null, 12, null);
        this.refreshTokenJob.set(null);
        return tokenResult;
    }

    /* JADX INFO: renamed from: com.disney.id.android.session.IdentitySession$refreshTokenJob$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: IdentitySession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/id/android/session/TokenResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.session.IdentitySession$refreshTokenJob$1", f = "IdentitySession.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {330, 868, 330}, m = "invokeSuspend", n = {"$this$async", "eventKey", "refreshToken", "$completion$iv", "$i$a$-let-IdentitySession$refreshTokenJob$1$result$1", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentitySession$refreshTokenJob$1$result$1$refreshTokenResponse$2", "$this$async", "eventKey", "refreshToken", "$completion$iv", "result$iv$iv", "$i$a$-let-IdentitySession$refreshTokenJob$1$result$1", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$this$async", "eventKey", "refreshToken", "$completion$iv", "$i$a$-let-IdentitySession$refreshTokenJob$1$result$1", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentitySession$refreshTokenJob$1$result$1$refreshTokenResponse$2"}, s = {"L$0", "L$1", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$9", "I$10", "I$11", "L$0", "L$1", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$9", "I$10", "L$0", "L$1", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7"})
    static final class C01201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TokenResult>, Object> {
        final /* synthetic */ String $sourceEventInfo;
        final /* synthetic */ TelemetryEventKey $telemetryEventKey;
        int I$0;
        int I$1;
        int I$10;
        int I$11;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01201(TelemetryEventKey telemetryEventKey, String str, Continuation<? super C01201> continuation) {
            super(2, continuation);
            this.$telemetryEventKey = telemetryEventKey;
            this.$sourceEventInfo = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> c01201 = IdentitySession.this.new C01201(this.$telemetryEventKey, this.$sourceEventInfo, continuation);
            c01201.L$0 = obj;
            return c01201;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TokenResult> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0168  */
        /* JADX WARN: Code duplicated, block: B:27:0x016e  */
        /* JADX WARN: Code duplicated, block: B:28:0x0173  */
        /* JADX WARN: Code duplicated, block: B:30:0x0177  */
        /* JADX WARN: Code duplicated, block: B:31:0x017c  */
        /* JADX WARN: Code duplicated, block: B:34:0x01e5  */
        /* JADX WARN: Code duplicated, block: B:35:0x01e8  */
        /* JADX WARN: Code duplicated, block: B:38:0x020e  */
        /* JADX WARN: Code duplicated, block: B:40:0x026d  */
        /* JADX WARN: Code duplicated, block: B:41:0x0270  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0270 -> B:11:0x0085). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r40) {
            /*
                Method dump skipped, instruction units count: 1042
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.session.IdentitySession.C01201.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private final Deferred<TokenResult> refreshTokenJob(TelemetryEventKey telemetryEventKey, String sourceEventInfo) {
        return BuildersKt.async$default(getRefreshTokenScope$IdentitySDK_release(), (CoroutineContext) null, CoroutineStart.LAZY, new C01201(telemetryEventKey, sourceEventInfo, null), 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:30:0x0069  */
    public final boolean shouldRetryRefreshToken(TelemetryEventKey telemetryEventKey, NetworkResponse<?, ?> response) throws NoWhenBranchMatchedException {
        ErrorsResponseVariant error;
        List<ErrorResponsesList> errors;
        ErrorResponsesList errorResponsesList;
        String code;
        Error error2;
        ErrorExtensions extensions;
        String lowerCase;
        if (response instanceof NetworkResponse.Success) {
            return false;
        }
        if (!(response instanceof NetworkResponse.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        NetworkResponse.Failure failure = (NetworkResponse.Failure) response;
        if (failure.getError() instanceof InternalSDKError.Request) {
            Object data = ((InternalSDKError.Request) failure.getError()).getData();
            if (data instanceof NetworkErrorResponse) {
                code = ((NetworkErrorResponse) data).getError();
            } else if (data instanceof OrchestrationResponse) {
                List<Error> errors2 = ((OrchestrationResponse) data).getErrors();
                if (errors2 == null || (error2 = errors2.get(0)) == null || (extensions = error2.getExtensions()) == null) {
                    code = null;
                } else {
                    code = extensions.getCode();
                }
            } else if (!(data instanceof RefreshTokenErrorResponseVariant) || (error = ((RefreshTokenErrorResponseVariant) data).getError()) == null || (errors = error.getErrors()) == null || (errorResponsesList = errors.get(0)) == null) {
                code = null;
            } else {
                code = errorResponsesList.getCode();
            }
            Set<String> errors_requiring_logout = RefreshTokenErrorHelperKt.getERRORS_REQUIRING_LOGOUT();
            if (code != null) {
                lowerCase = code.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (CollectionsKt.contains(errors_requiring_logout, lowerCase)) {
                Session.logout$default(this, telemetryEventKey, null, 2, null);
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Token processNewToken(TokenResponse tokenResponse) {
        return TokenResponse.toToken$default(tokenResponse, 0L, 1, null);
    }

    public static /* synthetic */ void saveTokenToStorage$IdentitySDK_release$default(IdentitySession identitySession, Token token, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        identitySession.saveTokenToStorage$IdentitySDK_release(token, telemetryEventKey);
    }

    public final void saveTokenToStorage$IdentitySDK_release(Token token, TelemetryEventKey eventKey) {
        Stumper stumper$IdentitySDK_release = getStumper$IdentitySDK_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Stumper.d$default(stumper$IdentitySDK_release, str, "Saving token to storage", null, null, 12, null);
        if (token != null) {
            Boolean.valueOf(getSecureStorage$IdentitySDK_release().put(IdentityBridgeKt.tokenKey(getIdentityConfig$IdentitySDK_release()), token, Token.class, eventKey));
        } else {
            new Function0() { // from class: com.disney.id.android.session.IdentitySession$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return IdentitySession.saveTokenToStorage$lambda$12(this.f$0);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit saveTokenToStorage$lambda$12(IdentitySession identitySession) {
        Stumper stumper$IdentitySDK_release = identitySession.getStumper$IdentitySDK_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Stumper.e$default(stumper$IdentitySDK_release, str, "Attempt to save a null token.", null, null, 12, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0114  */
    /* JADX WARN: Code duplicated, block: B:28:0x0122  */
    /* JADX WARN: Code duplicated, block: B:29:0x0127  */
    /* JADX WARN: Code duplicated, block: B:32:0x0178  */
    /* JADX WARN: Code duplicated, block: B:33:0x017b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0192  */
    /* JADX WARN: Code duplicated, block: B:38:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:40:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:41:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x01ea -> B:17:0x008f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.id.android.session.Session
    public java.lang.Object getConsentToken(com.disney.id.android.telemetry.TelemetryEventKey r26, com.disney.id.android.core.configuration.IdentityOptions r27, kotlin.coroutines.Continuation<? super com.disney.id.android.session.ConsentTokenResult> r28) {
        /*
            Method dump skipped, instruction units count: 853
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.session.IdentitySession.getConsentToken(com.disney.id.android.telemetry.TelemetryEventKey, com.disney.id.android.core.configuration.IdentityOptions, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.disney.id.android.session.Session
    public void logout(TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions) {
        IdentitySession identitySession;
        TelemetryEventKey telemetryEventKey2;
        Token token;
        String refreshToken$IdentitySDK_release;
        Stumper stumper$IdentitySDK_release = getStumper$IdentitySDK_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Stumper.d$default(stumper$IdentitySDK_release, str, "Logging out", null, null, 12, null);
        if (!isLoggedIn() && telemetryEventKey != null) {
            getTelemetry$IdentitySDK_release().appendCodes(telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "notloggedin");
        }
        Guest guest = getGuestHolder$IdentitySDK_release().get();
        if (guest == null || (token = guest.getToken()) == null || (refreshToken$IdentitySDK_release = token.getRefreshToken$IdentitySDK_release()) == null) {
            identitySession = this;
            telemetryEventKey2 = telemetryEventKey;
        } else {
            identitySession = this;
            telemetryEventKey2 = telemetryEventKey;
            BuildersKt.launch$default(getDefaultScope$IdentitySDK_release(), (CoroutineContext) null, (CoroutineStart) null, new IdentitySession$logout$2$1(identitySession, telemetryEventKey2, identityOptions, refreshToken$IdentitySDK_release, null), 3, (Object) null);
        }
        identitySession.clearLocalStorage(telemetryEventKey2);
    }

    @Override // com.disney.id.android.session.Session
    public Fingerprint buildFingerprint() {
        String lowerCase;
        String upperCase = null;
        String str = (String) getUnsecureStorage$IdentitySDK_release().getOptional(IdentityTelemetry.INSTALL_ID_KEY, null, String.class, null);
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        List listListOf = CollectionsKt.listOf(new OsDeviceId(lowerCase, Defaults.SDK_INSTALL_ID));
        String str2 = (String) getSecureStorage$IdentitySDK_release().getOptional(LEGACY_DEVICEID_KEY, null, String.class, null);
        if (str2 != null) {
            upperCase = str2.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        }
        String upperCase2 = getIdentityConfig$IdentitySDK_release().getClientId().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        Fingerprint fingerprint = new Fingerprint(null, null, null, null, null, upperCase, null, null, null, null, null, null, listListOf, null, null, upperCase2, null, null, 225247, null);
        if (isLoggedIn()) {
            String upperCase3 = getSwid$IdentitySDK_release().get().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
            fingerprint.setSwid(upperCase3);
            return fingerprint;
        }
        Stumper.Companion companion = Stumper.INSTANCE;
        String str3 = TAG;
        Intrinsics.checkNotNullExpressionValue(str3, "TAG");
        Stumper.Companion.d$default(companion, str3, "BuildFingerprint Fingerprint generated for anonymous user", null, null, 12, null);
        return fingerprint;
    }

    static /* synthetic */ void saveRegisteredDevice$default(IdentitySession identitySession, RegisteredDevice registeredDevice, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        identitySession.saveRegisteredDevice(registeredDevice, telemetryEventKey);
    }

    private final void saveRegisteredDevice(RegisteredDevice registeredDevice, TelemetryEventKey eventKey) {
        Stumper stumper$IdentitySDK_release = getStumper$IdentitySDK_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Stumper.d$default(stumper$IdentitySDK_release, str, "Saving registeredDevice to storage", null, null, 12, null);
        getRegisteredDeviceHolder$IdentitySDK_release().set(registeredDevice);
        getSecureStorage$IdentitySDK_release().put(IdentityBridgeKt.registeredDeviceKey(getIdentityConfig$IdentitySDK_release()), registeredDevice, RegisteredDevice.class, eventKey);
    }

    @Override // com.disney.id.android.session.Session
    public boolean loadRegisteredDeviceFromStorage(TelemetryEventKey eventKey) {
        Stumper stumper$IdentitySDK_release = getStumper$IdentitySDK_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Stumper.d$default(stumper$IdentitySDK_release, str, "Retrieving registeredDevice from storage", null, null, 12, null);
        RegisteredDevice registeredDevice = (RegisteredDevice) getSecureStorage$IdentitySDK_release().getOptional(IdentityBridgeKt.registeredDeviceKey(getIdentityConfig$IdentitySDK_release()), null, RegisteredDevice.class, eventKey);
        if (registeredDevice != null) {
            getRegisteredDeviceHolder$IdentitySDK_release().set(registeredDevice);
            return true;
        }
        Stumper stumper$IdentitySDK_release2 = getStumper$IdentitySDK_release();
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Stumper.e$default(stumper$IdentitySDK_release2, str, "Error retrieving registeredDevice from storage", null, null, 12, null);
        return false;
    }

    static /* synthetic */ void removeRegisteredDeviceFromStorage$default(IdentitySession identitySession, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        identitySession.removeRegisteredDeviceFromStorage(telemetryEventKey);
    }

    private final void removeRegisteredDeviceFromStorage(TelemetryEventKey eventKey) {
        Stumper stumper$IdentitySDK_release = getStumper$IdentitySDK_release();
        String str = TAG;
        Intrinsics.checkNotNullExpressionValue(str, "TAG");
        Stumper.d$default(stumper$IdentitySDK_release, str, "Removing registeredDevice from storage", null, null, 12, null);
        getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.registeredDeviceKey(getIdentityConfig$IdentitySDK_release()), eventKey);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.disney.id.android.session.Session
    public Object registerDevice(Continuation<? super RegisterDeviceResult> continuation) throws NoWhenBranchMatchedException {
        C01211 c01211;
        TelemetryEventKey telemetryEventKey;
        NetworkResponse networkResponse;
        if (continuation instanceof C01211) {
            c01211 = (C01211) continuation;
            if ((c01211.label & Integer.MIN_VALUE) != 0) {
                c01211.label -= Integer.MIN_VALUE;
            } else {
                c01211 = new C01211(continuation);
            }
        } else {
            c01211 = new C01211(continuation);
        }
        C01211 c01212 = c01211;
        Object obj = c01212.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c01212.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Stumper stumper$IdentitySDK_release = getStumper$IdentitySDK_release();
            String str = TAG;
            Intrinsics.checkNotNullExpressionValue(str, "TAG");
            Stumper.d$default(stumper$IdentitySDK_release, str, "Register Device Start", null, null, 12, null);
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.SERVICE_REGISTER_DEVICE, null, null, null, false, null, 125, null);
            Fingerprint fingerprintBuildFingerprint = buildFingerprint();
            getSecureStorage$IdentitySDK_release().put(FINGERPRINT_KEY, fingerprintBuildFingerprint, Fingerprint.class, null);
            Session.loadRegisteredDeviceFromStorage$default(this, null, 1, null);
            if (isLoggedIn()) {
                OrchestrationService orchestrationService$IdentitySDK_release = getOrchestrationService$IdentitySDK_release();
                String conversationId = telemetryEventKeyStartEvent$default.getConversationId();
                String transactionId = telemetryEventKeyStartEvent$default.getTransactionId();
                String legacyMappedClientId = getIdentityConfig$IdentitySDK_release().getLegacyMappedClientId();
                String str2 = getSwid$IdentitySDK_release().get();
                c01212.L$0 = telemetryEventKeyStartEvent$default;
                c01212.L$1 = SpillingKt.nullOutSpilledVariable(fingerprintBuildFingerprint);
                c01212.label = 1;
                Object objRegisterDevice$default = OrchestrationService.registerDevice$default(orchestrationService$IdentitySDK_release, transactionId, conversationId, null, legacyMappedClientId, str2, fingerprintBuildFingerprint, c01212, 4, null);
                if (objRegisterDevice$default != coroutine_suspended) {
                    telemetryEventKey = telemetryEventKeyStartEvent$default;
                    obj = objRegisterDevice$default;
                    networkResponse = (NetworkResponse) obj;
                }
            } else {
                OrchestrationService orchestrationService$IdentitySDK_release2 = getOrchestrationService$IdentitySDK_release();
                String conversationId2 = telemetryEventKeyStartEvent$default.getConversationId();
                String transactionId2 = telemetryEventKeyStartEvent$default.getTransactionId();
                String legacyMappedClientId2 = getIdentityConfig$IdentitySDK_release().getLegacyMappedClientId();
                c01212.L$0 = telemetryEventKeyStartEvent$default;
                c01212.L$1 = SpillingKt.nullOutSpilledVariable(fingerprintBuildFingerprint);
                c01212.label = 2;
                Object objRegisterDeviceNoSwid$default = OrchestrationService.registerDeviceNoSwid$default(orchestrationService$IdentitySDK_release2, transactionId2, conversationId2, null, legacyMappedClientId2, fingerprintBuildFingerprint, c01212, 4, null);
                if (objRegisterDeviceNoSwid$default != coroutine_suspended) {
                    telemetryEventKey = telemetryEventKeyStartEvent$default;
                    obj = objRegisterDeviceNoSwid$default;
                    networkResponse = (NetworkResponse) obj;
                }
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            telemetryEventKey = (TelemetryEventKey) c01212.L$0;
            ResultKt.throwOnFailure(obj);
            networkResponse = (NetworkResponse) obj;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            telemetryEventKey = (TelemetryEventKey) c01212.L$0;
            ResultKt.throwOnFailure(obj);
            networkResponse = (NetworkResponse) obj;
        }
        TelemetryEventKey telemetryEventKey2 = telemetryEventKey;
        if (networkResponse instanceof NetworkResponse.Success) {
            NetworkResponse.Success success = (NetworkResponse.Success) networkResponse;
            RegisterIdentityDeviceResponse registerIdentityDeviceResponse = (RegisterIdentityDeviceResponse) ((OrchestrationResponse) success.getBody()).getData();
            if (registerIdentityDeviceResponse != null) {
                Stumper stumper$IdentitySDK_release2 = getStumper$IdentitySDK_release();
                String str3 = TAG;
                Intrinsics.checkNotNullExpressionValue(str3, "TAG");
                Stumper.d$default(stumper$IdentitySDK_release2, str3, "registerDevice // onResponseSuccess", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "httpstatus(" + success.getCode() + ")", false, 22, null);
                saveRegisteredDevice(RegisteredDeviceKt.toRegisteredDevice(registerIdentityDeviceResponse), telemetryEventKey2);
                LocalStorage.remove$default(getSecureStorage$IdentitySDK_release(), LEGACY_DEVICEID_KEY, null, 2, null);
                return new RegisterDeviceResult(RegisteredDeviceKt.toRegisteredDevice(registerIdentityDeviceResponse), null);
            }
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_DEVICE_NOT_FOUND, "httpstatus(" + success.getCode() + ")", false, 16, null);
            removeRegisteredDeviceFromStorage(telemetryEventKey2);
            return new RegisterDeviceResult(null, InternalSDKError.IdentityDeviceMissing.INSTANCE);
        }
        if (!(networkResponse instanceof NetworkResponse.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        removeRegisteredDeviceFromStorage(telemetryEventKey2);
        NetworkResponse.Failure failure = (NetworkResponse.Failure) networkResponse;
        RegisterDeviceResult registerDeviceResult = new RegisterDeviceResult(null, failure.getError());
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_DEVICE_NOT_FOUND, "httpstatus(" + failure.getCode() + ")", false, 16, null);
        return registerDeviceResult;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x012e  */
    /* JADX WARN: Code duplicated, block: B:27:0x013c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0141  */
    /* JADX WARN: Code duplicated, block: B:32:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:35:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:37:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:40:0x021c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x021c -> B:17:0x0098). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.id.android.session.Session
    public java.lang.Object updateGuest(com.disney.id.android.network.UpdateGuestRequestBody r26, com.disney.id.android.core.configuration.IdentityOptions r27, com.disney.id.android.telemetry.TelemetryEventKey r28, kotlin.coroutines.Continuation<? super com.disney.id.android.session.ServiceGuestResult> r29) {
        /*
            Method dump skipped, instruction units count: 893
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.session.IdentitySession.updateGuest(com.disney.id.android.network.UpdateGuestRequestBody, com.disney.id.android.core.configuration.IdentityOptions, com.disney.id.android.telemetry.TelemetryEventKey, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0145  */
    /* JADX WARN: Code duplicated, block: B:28:0x0153  */
    /* JADX WARN: Code duplicated, block: B:29:0x0158  */
    /* JADX WARN: Code duplicated, block: B:32:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:33:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:36:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:38:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:40:0x0234  */
    /* JADX WARN: Code duplicated, block: B:41:0x0237  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0237 -> B:17:0x00a6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.id.android.session.Session
    public java.lang.Object updateMarketing(com.disney.id.android.model.InlineNewsletterDetail r26, com.disney.id.android.core.configuration.IdentityOptions r27, com.disney.id.android.telemetry.TelemetryEventKey r28, kotlin.coroutines.Continuation<? super com.disney.id.android.session.MarketingResult> r29) {
        /*
            Method dump skipped, instruction units count: 844
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.session.IdentitySession.updateMarketing(com.disney.id.android.model.InlineNewsletterDetail, com.disney.id.android.core.configuration.IdentityOptions, com.disney.id.android.telemetry.TelemetryEventKey, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final UpdateMarketingRequestBody getNewsletterBodyForLoggedOutUser(InlineNewsletterDetail buDetails, IdentityOptions options) {
        ArrayList arrayList;
        ArrayList arrayList2;
        List<MarketingDetail> marketing = buDetails.getMarketing();
        if (marketing != null) {
            List<MarketingDetail> list = marketing;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (MarketingDetail marketingDetail : list) {
                arrayList3.add(new MarketingStatus(marketingDetail.getCode(), marketingDetail.getChecked()));
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        List<LegalDisclosure> legal = buDetails.getLegal();
        if (legal != null) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : legal) {
                if (Intrinsics.areEqual(((LegalDisclosure) obj).getRequiresActiveConsent(), false)) {
                    arrayList4.add(obj);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                String disclosureCode = ((LegalDisclosure) it.next()).getDisclosureCode();
                if (disclosureCode != null) {
                    arrayList5.add(disclosureCode);
                }
            }
            arrayList2 = arrayList5;
        } else {
            arrayList2 = null;
        }
        String email = buDetails.getEmail();
        if (email == null) {
            email = "";
        }
        String str = email;
        String countryCode = getCountryCode();
        if (countryCode == null) {
            countryCode = "US";
        }
        return new UpdateMarketingRequestBody(str, countryCode, arrayList, arrayList2, buDetails.getCampaignId(), options != null ? options.getReportingSource() : null);
    }

    private final String getCountryCode() {
        String region;
        Guest guest = getGuestHolder$IdentitySDK_release().get();
        Profile profile = guest != null ? guest.getProfile() : null;
        if (profile != null && (region = profile.getRegion()) != null) {
            return region;
        }
        String countryCodeDetected = profile != null ? profile.getCountryCodeDetected() : null;
        return countryCodeDetected == null ? getSiteConfigHolder$IdentitySDK_release().getDetectedCountry() : countryCodeDetected;
    }
}
