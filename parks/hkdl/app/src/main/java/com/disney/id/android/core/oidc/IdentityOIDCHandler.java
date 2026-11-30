package com.disney.id.android.core.oidc;

import com.disney.id.android.Identity;
import com.disney.id.android.core.biometrics.IdentityBiometricSupport;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.guest.GuestWrapper;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.core.token.TokenResponse;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.error.InternalSDKError;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.extensions.RegisteredDeviceHolderExtensionsKt;
import com.disney.id.android.extensions.SiteConfigExtensionsKt;
import com.disney.id.android.extensions.TokenResponseExtensionsKt;
import com.disney.id.android.model.DeviceRegistrationStrategy;
import com.disney.id.android.model.Grant;
import com.disney.id.android.model.MigrateTokenResponse;
import com.disney.id.android.model.RegisterMarketingInput;
import com.disney.id.android.model.RegisterMetadataInput;
import com.disney.id.android.model.RegisterProfileInput;
import com.disney.id.android.network.ConnectivityMonitor;
import com.disney.id.android.network.IdentityProviderService;
import com.disney.id.android.network.NetworkResponse;
import com.disney.id.android.network.NetworkResponseKt;
import com.disney.id.android.network.OrchestrationGraphService;
import com.disney.id.android.session.Session;
import com.disney.id.android.streaminginterface.GrantExtensionsKt;
import com.disney.id.android.telemetry.EventAction;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import javax.inject.Inject;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.z0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\n\b\u0001\u0018\u0000 \u0096\u00012\u00020\u0001:\u0010\u0096\u0001\u0097\u0001\u0098\u0001\u0099\u0001\u009a\u0001\u009b\u0001\u009c\u0001\u009d\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0002JF\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020H2\u0006\u0010N\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\b\u0010O\u001a\u0004\u0018\u00010H2\u0014\u0010P\u001a\u0010\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020R\u0018\u00010QH\u0096@¢\u0006\u0002\u0010SJl\u0010T\u001a\u00020L2\u0006\u0010U\u001a\u00020H2\u0006\u0010N\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u000e\u0010V\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010W2\u000e\u0010X\u001a\n\u0012\u0004\u0012\u00020Y\u0018\u00010W2\b\u0010O\u001a\u0004\u0018\u00010H2\b\u0010Z\u001a\u0004\u0018\u00010[2\u0006\u0010\\\u001a\u00020R2\b\u0010P\u001a\u0004\u0018\u00010]H\u0096@¢\u0006\u0002\u0010^J:\u0010_\u001a\u00020L2\u0006\u0010`\u001a\u00020H2\u0006\u0010a\u001a\u00020H2\u0006\u0010b\u001a\u00020H2\b\u0010c\u001a\u0004\u0018\u00010d2\b\u0010I\u001a\u0004\u0018\u00010JH\u0096@¢\u0006\u0002\u0010eJX\u0010f\u001a\u00020L2\b\u0010U\u001a\u0004\u0018\u00010H2\b\u0010g\u001a\u0004\u0018\u00010h2\b\u0010i\u001a\u0004\u0018\u00010H2\u0006\u0010`\u001a\u00020H2\u0006\u0010a\u001a\u00020H2\u0006\u0010b\u001a\u00020H2\b\u0010c\u001a\u0004\u0018\u00010d2\b\u0010I\u001a\u0004\u0018\u00010JH\u0096@¢\u0006\u0002\u0010jJB\u0010k\u001a\u00020L2\u0006\u0010l\u001a\u00020H2\u0006\u0010m\u001a\u00020H2\u0006\u0010n\u001a\u00020o2\u0006\u0010p\u001a\u00020H2\b\u0010c\u001a\u0004\u0018\u00010d2\b\u0010I\u001a\u0004\u0018\u00010JH\u0096@¢\u0006\u0002\u0010qJ4\u0010r\u001a\u00020L2\u0006\u0010s\u001a\u00020H2\b\u0010t\u001a\u0004\u0018\u00010H2\b\u0010c\u001a\u0004\u0018\u00010d2\b\u0010I\u001a\u0004\u0018\u00010JH\u0096@¢\u0006\u0002\u0010uJF\u0010v\u001a\u00020w2\u0006\u0010M\u001a\u00020H2\u0006\u0010N\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\b\u0010O\u001a\u0004\u0018\u00010H2\u0014\u0010P\u001a\u0010\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020R\u0018\u00010QH\u0096@¢\u0006\u0002\u0010SJP\u0010x\u001a\u00020w2\u0006\u0010U\u001a\u00020H2\u0006\u0010N\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u000e\u0010V\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010W2\u000e\u0010X\u001a\n\u0012\u0004\u0012\u00020Y\u0018\u00010W2\b\u0010O\u001a\u0004\u0018\u00010HH\u0096@¢\u0006\u0002\u0010yJX\u0010z\u001a\u00020w2\b\u0010U\u001a\u0004\u0018\u00010H2\b\u0010g\u001a\u0004\u0018\u00010h2\b\u0010i\u001a\u0004\u0018\u00010H2\u0006\u0010`\u001a\u00020H2\u0006\u0010a\u001a\u00020H2\u0006\u0010b\u001a\u00020H2\b\u0010c\u001a\u0004\u0018\u00010d2\b\u0010I\u001a\u0004\u0018\u00010JH\u0096@¢\u0006\u0002\u0010jJ \u0010{\u001a\u00020|2\u0006\u0010}\u001a\u00020~2\b\u0010I\u001a\u0004\u0018\u00010JH\u0096@¢\u0006\u0002\u0010\u007fJ+\u0010\u0080\u0001\u001a\u00020L2\u0007\u0010\u0081\u0001\u001a\u00020H2\u0006\u0010}\u001a\u00020~2\b\u0010I\u001a\u0004\u0018\u00010JH\u0096@¢\u0006\u0003\u0010\u0082\u0001J5\u0010\u0083\u0001\u001a\u00030\u0084\u00012\b\u0010\u0085\u0001\u001a\u00030\u0086\u00012\u000e\u0010\u0087\u0001\u001a\t\u0012\u0005\u0012\u00030\u0088\u00010W2\b\u0010I\u001a\u0004\u0018\u00010JH\u0082@¢\u0006\u0003\u0010\u0089\u0001J4\u0010\u008a\u0001\u001a\u00020L2\b\u0010\u0085\u0001\u001a\u00030\u0086\u00012\u000e\u0010\u0087\u0001\u001a\t\u0012\u0005\u0012\u00030\u0088\u00010W2\b\u0010I\u001a\u0004\u0018\u00010JH\u0082@¢\u0006\u0003\u0010\u0089\u0001J*\u0010\u008b\u0001\u001a\u0004\u0018\u00010H2\u0013\u0010\u008c\u0001\u001a\u000e\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020H0Q2\b\u0010\u008d\u0001\u001a\u00030\u008e\u0001H\u0002J\u001d\u0010\u008f\u0001\u001a\u0004\u0018\u00010H2\u0007\u0010\u0090\u0001\u001a\u00020H2\u0007\u0010\u008d\u0001\u001a\u00020HH\u0002J2\u0010\u0091\u0001\u001a\u0005\u0018\u0001H\u0092\u0001\"\u0007\b\u0000\u0010\u0092\u0001\u0018\u00012\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0094\u00012\b\u0010I\u001a\u0004\u0018\u00010JH\u0086\b¢\u0006\u0003\u0010\u0095\u0001R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010)\u001a\u00020*8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001e\u0010/\u001a\u0002008\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001e\u00105\u001a\u0002068\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001e\u0010;\u001a\u00020<8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001e\u0010A\u001a\u00020B8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F¨\u0006\u009e\u0001"}, d2 = {"Lcom/disney/id/android/core/oidc/IdentityOIDCHandler;", "Lcom/disney/id/android/core/oidc/OIDCHandler;", "<init>", "()V", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "getIdentityConfig$IdentitySDK_release", "()Lcom/disney/id/android/core/configuration/IdentityConfig;", "setIdentityConfig$IdentitySDK_release", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "getTelemetry$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/Telemetry;", "setTelemetry$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/Telemetry;)V", "identityProviderService", "Lcom/disney/id/android/network/IdentityProviderService;", "getIdentityProviderService$IdentitySDK_release", "()Lcom/disney/id/android/network/IdentityProviderService;", "setIdentityProviderService$IdentitySDK_release", "(Lcom/disney/id/android/network/IdentityProviderService;)V", "graphService", "Lcom/disney/id/android/network/OrchestrationGraphService;", "getGraphService$IdentitySDK_release", "()Lcom/disney/id/android/network/OrchestrationGraphService;", "setGraphService$IdentitySDK_release", "(Lcom/disney/id/android/network/OrchestrationGraphService;)V", "session", "Ljavax/inject/Provider;", "Lcom/disney/id/android/session/Session;", "getSession$IdentitySDK_release", "()Ljavax/inject/Provider;", "setSession$IdentitySDK_release", "(Ljavax/inject/Provider;)V", "deviceHolder", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "getDeviceHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "setDeviceHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;)V", "siteConfigHolder", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "getSiteConfigHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "setSiteConfigHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/scalp/SiteConfigHolder;)V", "swid", "Lcom/disney/id/android/core/swid/SWID;", "getSwid$IdentitySDK_release", "()Lcom/disney/id/android/core/swid/SWID;", "setSwid$IdentitySDK_release", "(Lcom/disney/id/android/core/swid/SWID;)V", "gson", "Lcom/google/gson/Gson;", "getGson$IdentitySDK_release", "()Lcom/google/gson/Gson;", "setGson$IdentitySDK_release", "(Lcom/google/gson/Gson;)V", "connectivityMonitor", "Lcom/disney/id/android/network/ConnectivityMonitor;", "getConnectivityMonitor$IdentitySDK_release", "()Lcom/disney/id/android/network/ConnectivityMonitor;", "setConnectivityMonitor$IdentitySDK_release", "(Lcom/disney/id/android/network/ConnectivityMonitor;)V", "buildAuthOptions", "", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "login", "Lcom/disney/id/android/core/oidc/OIDCResult;", IdentityBiometricSupport.LOGIN_VALUE, "password", "recaptchaToken", "metadata", "", "", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "register", SensitiveDataObfuscator.SharedKeys.EMAIL, "legalAssertions", "", "marketing", "Lcom/disney/id/android/model/RegisterMarketingInput;", "profile", "Lcom/disney/id/android/model/RegisterProfileInput;", "autogenerateUsername", "Lcom/disney/id/android/model/RegisterMetadataInput;", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/disney/id/android/model/RegisterProfileInput;ZLcom/disney/id/android/model/RegisterMetadataInput;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", UXProxyConstants.SemanticAction.REDEEM_AUTHENTICATED_OTP, "otpCode", "deliveryMethod", "reason", "identityOptions", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", UXProxyConstants.SemanticAction.REDEEM_UNAUTHENTICATED_OTP, "phone", "Lcom/disney/id/android/uxproxy/PhoneInput;", "mobileE164", "(Ljava/lang/String;Lcom/disney/id/android/uxproxy/PhoneInput;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", UXProxyConstants.SemanticAction.REDEEM_SMS_OTP_FOR_VERIFY_MOBILE, "mobileNumber", "countryCode", "internationalPrefix", "", "passcode", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", UXProxyConstants.SemanticAction.UPDATE_PASSWORD, "newPassword", "ssoIdToken", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loginPartial", "Lcom/disney/id/android/core/oidc/OIDCPartialResult;", "registerPartial", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "redeemUnauthenticatedOtpPartial", "performFinishAuthRequest", "Lcom/disney/id/android/core/oidc/FinishAuthRequestResult;", "pending", "Lcom/disney/id/android/core/oidc/PendingOIDCCompletion;", "(Lcom/disney/id/android/core/oidc/PendingOIDCCompletion;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performTokenExchange", "authCode", "(Ljava/lang/String;Lcom/disney/id/android/core/oidc/PendingOIDCCompletion;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "oidcPartialEngine", "Lcom/disney/id/android/core/oidc/IdentityOIDCHandler$OIDCPartialEngineResult;", "initialContext", "Lcom/disney/id/android/core/oidc/OIDCContext;", "steps", "Lcom/disney/id/android/core/oidc/OIDCStep;", "(Lcom/disney/id/android/core/oidc/OIDCContext;Ljava/util/List;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "oidcEngine", "extractParameterFromLocationHeader", "headers", "parameterName", "Lcom/disney/id/android/core/oidc/HeaderParametersKeys;", "extractParameterFromUrl", "url", "safeCastState", "T", "state", "", "(Ljava/lang/Object;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Ljava/lang/Object;", "Companion", "OIDCPartialEngineResult", "AuthorizeStep", "LoginStep", "MigrateTokenStep", "FinishAuthorizeStep", "TokenAuthCodeStep", "RegisterStep", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nIdentityOIDCHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityOIDCHandler.kt\ncom/disney/id/android/core/oidc/IdentityOIDCHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt\n+ 4 Coroutines.kt\ncom/disney/id/android/core/utilities/CoroutinesKt\n+ 5 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt$withNetworkRetry$2\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1655:1\n1640#1,13:1771\n1#2:1656\n220#3,9:1657\n220#3,9:1676\n220#3,9:1695\n220#3,9:1714\n220#3,9:1733\n220#3,9:1752\n15#4,3:1666\n18#4,6:1670\n15#4,3:1685\n18#4,6:1689\n15#4,3:1704\n18#4,6:1708\n15#4,3:1723\n18#4,6:1727\n15#4,3:1742\n18#4,6:1746\n15#4,3:1761\n18#4,6:1765\n225#5:1669\n225#5:1688\n225#5:1707\n225#5:1726\n225#5:1745\n225#5:1764\n295#6,2:1784\n*S KotlinDebug\n*F\n+ 1 IdentityOIDCHandler.kt\ncom/disney/id/android/core/oidc/IdentityOIDCHandler\n*L\n1091#1:1771,13\n358#1:1657,9\n438#1:1676,9\n530#1:1695,9\n651#1:1714,9\n841#1:1733,9\n926#1:1752,9\n358#1:1666,3\n358#1:1670,6\n438#1:1685,3\n438#1:1689,6\n530#1:1704,3\n530#1:1708,6\n651#1:1723,3\n651#1:1727,6\n841#1:1742,3\n841#1:1746,6\n926#1:1761,3\n926#1:1765,6\n358#1:1669\n438#1:1688\n530#1:1707\n651#1:1726\n841#1:1745\n926#1:1764\n1628#1:1784,2\n*E\n"})
public final class IdentityOIDCHandler implements OIDCHandler {
    private static final String AUTHORIZATION_CREDENTIALS_CODE = "AUTHORIZATION_CREDENTIALS";
    private static final String AUTH_KEY_CONVERSATION_ID = "conversationId";
    private static final String AUTH_KEY_DEVICE_GRANT_ASSERTION = "deviceGrantAssertion";
    private static final String AUTH_KEY_DEVICE_ID = "deviceId";
    private static final String AUTH_KEY_PLATFORM = "platform";
    private static final String AUTH_KEY_SDK_INSTALL_ID = "sdkInstallId";
    private static final String AUTH_KEY_SDK_SWID = "sdkSwid";
    private static final String AUTH_KEY_SDK_VERSION = "sdkVersion";
    private static final String AUTH_KEY_TIMESTAMP = "ts";
    private static final String AUTH_VALUE_PLATFORM_ANDROID = "android";
    private static final String CODE_CHALLENGE_METHOD = "S256";
    private static final String DEFAULT_REDIRECT_URI = "https://localhost:3000/dev/launcher";
    private static final String GRANT_TYPE_AUTH_CODE = "authorization_code";
    private static final String LOCATION_HEADER = "location";
    private static final String REGION_HEADER = "x-bamtech-region";
    private static final String RESPONSE_TYPE = "code";
    private static final String TAG = "IdentityOIDCHandler";
    private static final String URL_ENCODING_UTF8 = "UTF-8";
    private static final String URL_PARAM_DELIMITER = "&";
    private static final String URL_PARAM_SEPARATOR = "=";
    private static final String URL_QUERY_DELIMITER = "?";

    @Inject
    public ConnectivityMonitor connectivityMonitor;

    @Inject
    public RegisteredDeviceHolder deviceHolder;

    @Inject
    public OrchestrationGraphService graphService;

    @Inject
    public Gson gson;

    @Inject
    public IdentityConfig identityConfig;

    @Inject
    public IdentityProviderService identityProviderService;

    @Inject
    public Provider<Session> session;

    @Inject
    public SiteConfigHolder siteConfigHolder;

    @Inject
    public Stumper stumper;

    @Inject
    public SWID swid;

    @Inject
    public Telemetry telemetry;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0002\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/core/oidc/IdentityOIDCHandler$AuthorizeStep;", "Lcom/disney/id/android/core/oidc/OIDCStep;", "<init>", "(Lcom/disney/id/android/core/oidc/IdentityOIDCHandler;)V", "stepName", "", "getStepName", "()Ljava/lang/String;", "execute", "Lcom/disney/id/android/core/oidc/OIDCStepResult;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/id/android/core/oidc/OIDCContext;", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "(Lcom/disney/id/android/core/oidc/OIDCContext;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nIdentityOIDCHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityOIDCHandler.kt\ncom/disney/id/android/core/oidc/IdentityOIDCHandler$AuthorizeStep\n+ 2 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt\n+ 3 Coroutines.kt\ncom/disney/id/android/core/utilities/CoroutinesKt\n+ 4 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt$withNetworkRetry$2\n*L\n1#1,1655:1\n220#2,9:1656\n15#3,3:1665\n18#3,6:1669\n225#4:1668\n*S KotlinDebug\n*F\n+ 1 IdentityOIDCHandler.kt\ncom/disney/id/android/core/oidc/IdentityOIDCHandler$AuthorizeStep\n*L\n1133#1:1656,9\n1133#1:1665,3\n1133#1:1669,6\n1133#1:1668\n*E\n"})
    public final class AuthorizeStep implements OIDCStep {
        private final String stepName = "AuthorizeStep";

        public AuthorizeStep() {
        }

        /* JADX WARN: Code duplicated, block: B:34:0x0173  */
        /* JADX WARN: Code duplicated, block: B:36:0x01de  */
        /* JADX WARN: Code duplicated, block: B:37:0x01e1  */
        /* JADX WARN: Code duplicated, block: B:40:0x0207  */
        /* JADX WARN: Code duplicated, block: B:42:0x021a  */
        /* JADX WARN: Code duplicated, block: B:45:0x0279  */
        /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0017  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0279 -> B:17:0x00a6). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.disney.id.android.core.oidc.OIDCStep
        public java.lang.Object execute(com.disney.id.android.core.oidc.OIDCContext r35, com.disney.id.android.telemetry.TelemetryEventKey r36, kotlin.coroutines.Continuation<? super com.disney.id.android.core.oidc.OIDCStepResult> r37) {
            /*
                Method dump skipped, instruction units count: 1054
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.core.oidc.IdentityOIDCHandler.AuthorizeStep.execute(com.disney.id.android.core.oidc.OIDCContext, com.disney.id.android.telemetry.TelemetryEventKey, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // com.disney.id.android.core.oidc.OIDCStep
        public String getStepName() {
            return this.stepName;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0002\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/core/oidc/IdentityOIDCHandler$FinishAuthorizeStep;", "Lcom/disney/id/android/core/oidc/OIDCStep;", "<init>", "(Lcom/disney/id/android/core/oidc/IdentityOIDCHandler;)V", "stepName", "", "getStepName", "()Ljava/lang/String;", "execute", "Lcom/disney/id/android/core/oidc/OIDCStepResult;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/id/android/core/oidc/OIDCContext;", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "(Lcom/disney/id/android/core/oidc/OIDCContext;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nIdentityOIDCHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityOIDCHandler.kt\ncom/disney/id/android/core/oidc/IdentityOIDCHandler$FinishAuthorizeStep\n+ 2 IdentityOIDCHandler.kt\ncom/disney/id/android/core/oidc/IdentityOIDCHandler\n+ 3 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt\n+ 4 Coroutines.kt\ncom/disney/id/android/core/utilities/CoroutinesKt\n+ 5 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt$withNetworkRetry$2\n*L\n1#1,1655:1\n1640#2,13:1656\n220#3,9:1669\n15#4,3:1678\n18#4,6:1682\n225#5:1681\n*S KotlinDebug\n*F\n+ 1 IdentityOIDCHandler.kt\ncom/disney/id/android/core/oidc/IdentityOIDCHandler$FinishAuthorizeStep\n*L\n1392#1:1656,13\n1395#1:1669,9\n1395#1:1678,3\n1395#1:1682,6\n1395#1:1681\n*E\n"})
    public final class FinishAuthorizeStep implements OIDCStep {
        private final String stepName = "FinishAuthorizeStep";

        public FinishAuthorizeStep() {
        }

        /* JADX WARN: Code duplicated, block: B:36:0x0192  */
        /* JADX WARN: Code duplicated, block: B:38:0x0214  */
        /* JADX WARN: Code duplicated, block: B:39:0x0217  */
        /* JADX WARN: Code duplicated, block: B:42:0x0242  */
        /* JADX WARN: Code duplicated, block: B:44:0x0255  */
        /* JADX WARN: Code duplicated, block: B:46:0x02b2  */
        /* JADX WARN: Code duplicated, block: B:47:0x02b5  */
        /* JADX WARN: Code duplicated, block: B:7:0x0017  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x02b5 -> B:17:0x009a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.disney.id.android.core.oidc.OIDCStep
        public java.lang.Object execute(com.disney.id.android.core.oidc.OIDCContext r31, com.disney.id.android.telemetry.TelemetryEventKey r32, kotlin.coroutines.Continuation<? super com.disney.id.android.core.oidc.OIDCStepResult> r33) {
            /*
                Method dump skipped, instruction units count: 1058
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.core.oidc.IdentityOIDCHandler.FinishAuthorizeStep.execute(com.disney.id.android.core.oidc.OIDCContext, com.disney.id.android.telemetry.TelemetryEventKey, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // com.disney.id.android.core.oidc.OIDCStep
        public String getStepName() {
            return this.stepName;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0002\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/core/oidc/IdentityOIDCHandler$LoginStep;", "Lcom/disney/id/android/core/oidc/OIDCStep;", "<init>", "(Lcom/disney/id/android/core/oidc/IdentityOIDCHandler;)V", "stepName", "", "getStepName", "()Ljava/lang/String;", "execute", "Lcom/disney/id/android/core/oidc/OIDCStepResult;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/id/android/core/oidc/OIDCContext;", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "(Lcom/disney/id/android/core/oidc/OIDCContext;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nIdentityOIDCHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityOIDCHandler.kt\ncom/disney/id/android/core/oidc/IdentityOIDCHandler$LoginStep\n+ 2 IdentityOIDCHandler.kt\ncom/disney/id/android/core/oidc/IdentityOIDCHandler\n+ 3 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt\n+ 4 Coroutines.kt\ncom/disney/id/android/core/utilities/CoroutinesKt\n+ 5 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt$withNetworkRetry$2\n*L\n1#1,1655:1\n1640#2,13:1656\n1640#2,13:1688\n220#3,9:1669\n15#4,3:1678\n18#4,6:1682\n225#5:1681\n*S KotlinDebug\n*F\n+ 1 IdentityOIDCHandler.kt\ncom/disney/id/android/core/oidc/IdentityOIDCHandler$LoginStep\n*L\n1209#1:1656,13\n1262#1:1688,13\n1212#1:1669,9\n1212#1:1678,3\n1212#1:1682,6\n1212#1:1681\n*E\n"})
    public final class LoginStep implements OIDCStep {
        private final String stepName = "LoginStep";

        public LoginStep() {
        }

        /* JADX WARN: Code duplicated, block: B:37:0x019e  */
        /* JADX WARN: Code duplicated, block: B:39:0x01cc  */
        /* JADX WARN: Code duplicated, block: B:42:0x0252  */
        /* JADX WARN: Code duplicated, block: B:43:0x0255  */
        /* JADX WARN: Code duplicated, block: B:46:0x027e  */
        /* JADX WARN: Code duplicated, block: B:48:0x0291  */
        /* JADX WARN: Code duplicated, block: B:50:0x02e8  */
        /* JADX WARN: Code duplicated, block: B:51:0x02eb  */
        /* JADX WARN: Code duplicated, block: B:7:0x0017  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x02eb -> B:17:0x00a0). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.disney.id.android.core.oidc.OIDCStep
        public java.lang.Object execute(com.disney.id.android.core.oidc.OIDCContext r35, com.disney.id.android.telemetry.TelemetryEventKey r36, kotlin.coroutines.Continuation<? super com.disney.id.android.core.oidc.OIDCStepResult> r37) {
            /*
                Method dump skipped, instruction units count: 1364
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.core.oidc.IdentityOIDCHandler.LoginStep.execute(com.disney.id.android.core.oidc.OIDCContext, com.disney.id.android.telemetry.TelemetryEventKey, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // com.disney.id.android.core.oidc.OIDCStep
        public String getStepName() {
            return this.stepName;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0002\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/core/oidc/IdentityOIDCHandler$MigrateTokenStep;", "Lcom/disney/id/android/core/oidc/OIDCStep;", "<init>", "(Lcom/disney/id/android/core/oidc/IdentityOIDCHandler;)V", "stepName", "", "getStepName", "()Ljava/lang/String;", "execute", "Lcom/disney/id/android/core/oidc/OIDCStepResult;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/id/android/core/oidc/OIDCContext;", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "(Lcom/disney/id/android/core/oidc/OIDCContext;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nIdentityOIDCHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityOIDCHandler.kt\ncom/disney/id/android/core/oidc/IdentityOIDCHandler$MigrateTokenStep\n+ 2 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt\n+ 3 Coroutines.kt\ncom/disney/id/android/core/utilities/CoroutinesKt\n*L\n1#1,1655:1\n220#2,9:1656\n15#3,9:1665\n*S KotlinDebug\n*F\n+ 1 IdentityOIDCHandler.kt\ncom/disney/id/android/core/oidc/IdentityOIDCHandler$MigrateTokenStep\n*L\n1328#1:1656,9\n1328#1:1665,9\n*E\n"})
    public final class MigrateTokenStep implements OIDCStep {
        private final String stepName = "MigrateTokenStep";

        public MigrateTokenStep() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:34:0x01fa  */
        /* JADX WARN: Code duplicated, block: B:36:0x0208  */
        /* JADX WARN: Code duplicated, block: B:37:0x020d  */
        /* JADX WARN: Code duplicated, block: B:40:0x0280  */
        /* JADX WARN: Code duplicated, block: B:41:0x0283  */
        /* JADX WARN: Code duplicated, block: B:44:0x02ae  */
        /* JADX WARN: Code duplicated, block: B:54:0x036b  */
        /* JADX WARN: Code duplicated, block: B:56:0x0388  */
        /* JADX WARN: Code duplicated, block: B:58:0x0390  */
        /* JADX WARN: Code duplicated, block: B:62:0x03e6  */
        /* JADX WARN: Code duplicated, block: B:66:0x03f5  */
        /* JADX WARN: Code duplicated, block: B:68:0x0448  */
        /* JADX WARN: Code duplicated, block: B:70:0x044e  */
        /* JADX WARN: Code duplicated, block: B:72:0x049b  */
        /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0017  */
        /* JADX WARN: Instruction removed from duplicated block: B:70:0x044e, please report this as an issue */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0338 -> B:17:0x00c3). Please report as a decompilation issue!!! */
        @Override // com.disney.id.android.core.oidc.OIDCStep
        public Object execute(OIDCContext oIDCContext, TelemetryEventKey telemetryEventKey, Continuation<? super OIDCStepResult> continuation) throws NoWhenBranchMatchedException {
            IdentityOIDCHandler$MigrateTokenStep$execute$1 identityOIDCHandler$MigrateTokenStep$execute$1;
            Triple triple;
            IdentityOIDCHandler$MigrateTokenStep$execute$1 identityOIDCHandler$MigrateTokenStep$execute$2;
            Object obj;
            GuestWrapper guestWrapper;
            DeviceRegistrationStrategy deviceRegistrationStrategy;
            Grant grantForStrategy;
            ConnectivityMonitor connectivityMonitor$IdentitySDK_release;
            IdentityOIDCHandler identityOIDCHandler;
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            String str;
            String str2;
            IdentityOIDCHandler identityOIDCHandler2;
            int i8;
            TelemetryEventKey telemetryEventKey2;
            OIDCContext oIDCContext2;
            TelemetryEventKey telemetryEventKey3;
            ConnectivityMonitor connectivityMonitor;
            Object obj2;
            TelemetryEventKey telemetryEventKey4;
            int i9;
            int i10;
            int i11;
            Object obj3;
            int i12;
            int i13;
            IdentityOIDCHandler identityOIDCHandler3;
            Grant grant;
            int i14;
            int i15;
            int i16;
            int i17;
            TelemetryEventKey telemetryEventKey5;
            OIDCContext oIDCContext3;
            NetworkResponse networkResponse;
            NetworkResponse networkResponse2;
            TelemetryEventKey telemetryEventKey6;
            OIDCContext oIDCContext4;
            OIDCContext oIDCContext5;
            Grant grant2;
            TelemetryEventKey telemetryEventKey7;
            String assertion;
            Object obj4;
            Object objMigrateToken$default;
            OIDCContext oIDCContext6;
            GuestWrapper guestWrapper2;
            TelemetryEventKey telemetryEventKey8;
            String assertion2;
            OIDCContext oIDCContext7;
            int i18;
            TelemetryEventKey telemetryEventKey9;
            IdentityOIDCHandler identityOIDCHandler4;
            int i19;
            int i20;
            int i21;
            int i22;
            Grant grant3;
            IdentityOIDCHandler identityOIDCHandler5;
            Object objMigrateToken$default2;
            Object obj5;
            if (continuation instanceof IdentityOIDCHandler$MigrateTokenStep$execute$1) {
                identityOIDCHandler$MigrateTokenStep$execute$1 = (IdentityOIDCHandler$MigrateTokenStep$execute$1) continuation;
                int i23 = identityOIDCHandler$MigrateTokenStep$execute$1.label;
                if ((i23 & Integer.MIN_VALUE) != 0) {
                    identityOIDCHandler$MigrateTokenStep$execute$1.label = i23 - Integer.MIN_VALUE;
                } else {
                    identityOIDCHandler$MigrateTokenStep$execute$1 = new IdentityOIDCHandler$MigrateTokenStep$execute$1(this, continuation);
                }
            } else {
                identityOIDCHandler$MigrateTokenStep$execute$1 = new IdentityOIDCHandler$MigrateTokenStep$execute$1(this, continuation);
            }
            Object obj6 = identityOIDCHandler$MigrateTokenStep$execute$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i24 = identityOIDCHandler$MigrateTokenStep$execute$1.label;
            if (i24 == 0) {
                ResultKt.throwOnFailure(obj6);
                TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(IdentityOIDCHandler.this.getTelemetry$IdentitySDK_release(), telemetryEventKey != null ? telemetryEventKey.getConversationId() : null, EventAction.SERVICE_MIGRATE_TOKEN, null, null, null, false, null, null, 252, null);
                OIDCState state = oIDCContext.getState();
                if (state instanceof OIDCState.LoginPerformed) {
                    OIDCState.LoginPerformed loginPerformed = (OIDCState.LoginPerformed) state;
                    triple = new Triple(loginPerformed.getIdToken(), loginPerformed.getInteractionToken(), loginPerformed.getGuest());
                } else if (state instanceof OIDCState.RegisterPerformed) {
                    OIDCState.RegisterPerformed registerPerformed = (OIDCState.RegisterPerformed) state;
                    triple = new Triple(registerPerformed.getIdToken(), registerPerformed.getInteractionToken(), registerPerformed.getGuest());
                } else {
                    if (!(state instanceof OIDCState.OtpAuthorized)) {
                        return new OIDCStepResult.Failure(new InternalSDKError.Invalid("Invalid state for " + getStepName()));
                    }
                    OIDCState.OtpAuthorized otpAuthorized = (OIDCState.OtpAuthorized) state;
                    triple = new Triple(otpAuthorized.getIdpIdToken(), otpAuthorized.getInteractionToken(), (Object) null);
                }
                String str3 = (String) triple.component1();
                String str4 = (String) triple.component2();
                GuestWrapper guestWrapper3 = (GuestWrapper) triple.component3();
                DeviceRegistrationStrategy deviceRegistrationStrategy2 = SiteConfigExtensionsKt.getDeviceRegistrationStrategy(IdentityOIDCHandler.this.getSiteConfigHolder$IdentitySDK_release().getSiteConfig());
                identityOIDCHandler$MigrateTokenStep$execute$2 = identityOIDCHandler$MigrateTokenStep$execute$1;
                obj = coroutine_suspended;
                guestWrapper = guestWrapper3;
                deviceRegistrationStrategy = deviceRegistrationStrategy2;
                grantForStrategy = RegisteredDeviceHolderExtensionsKt.getGrantForStrategy(IdentityOIDCHandler.this.getDeviceHolder$IdentitySDK_release(), deviceRegistrationStrategy2);
                connectivityMonitor$IdentitySDK_release = IdentityOIDCHandler.this.getConnectivityMonitor$IdentitySDK_release();
                identityOIDCHandler = IdentityOIDCHandler.this;
                i = 3;
                i2 = 0;
                i3 = 2;
                i4 = 3;
                i5 = 2;
                i6 = 0;
                i7 = 0;
                str = str3;
                str2 = str4;
                identityOIDCHandler2 = identityOIDCHandler;
                i8 = 2;
                telemetryEventKey2 = telemetryEventKeyStartEvent$default;
                oIDCContext2 = oIDCContext;
                telemetryEventKey3 = telemetryEventKey;
                if (i6 < i8) {
                    IdentityProviderService identityProviderService$IdentitySDK_release = identityOIDCHandler2.getIdentityProviderService$IdentitySDK_release();
                    String transactionId = telemetryEventKey2.getTransactionId();
                    String conversationId = telemetryEventKey2.getConversationId();
                    if (grantForStrategy != null) {
                        assertion2 = grantForStrategy.getAssertion();
                    } else {
                        assertion2 = null;
                    }
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$0 = oIDCContext2;
                    oIDCContext7 = oIDCContext2;
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEventKey3);
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$2 = telemetryEventKey2;
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$3 = str;
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$4 = str2;
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$5 = guestWrapper;
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$6 = SpillingKt.nullOutSpilledVariable(deviceRegistrationStrategy);
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$7 = grantForStrategy;
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$8 = SpillingKt.nullOutSpilledVariable(connectivityMonitor$IdentitySDK_release);
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$9 = identityOIDCHandler;
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$10 = identityOIDCHandler2;
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$11 = null;
                    identityOIDCHandler$MigrateTokenStep$execute$2.I$0 = i4;
                    identityOIDCHandler$MigrateTokenStep$execute$2.I$1 = i5;
                    identityOIDCHandler$MigrateTokenStep$execute$2.I$2 = i2;
                    identityOIDCHandler$MigrateTokenStep$execute$2.I$3 = i;
                    identityOIDCHandler$MigrateTokenStep$execute$2.I$4 = i3;
                    i18 = i7;
                    identityOIDCHandler$MigrateTokenStep$execute$2.I$5 = i18;
                    identityOIDCHandler$MigrateTokenStep$execute$2.I$6 = i8;
                    identityOIDCHandler$MigrateTokenStep$execute$2.I$7 = i6;
                    identityOIDCHandler$MigrateTokenStep$execute$2.I$8 = i6;
                    telemetryEventKey9 = telemetryEventKey2;
                    identityOIDCHandler$MigrateTokenStep$execute$2.I$9 = 0;
                    identityOIDCHandler$MigrateTokenStep$execute$2.I$10 = 0;
                    identityOIDCHandler$MigrateTokenStep$execute$2.label = 1;
                    identityOIDCHandler4 = identityOIDCHandler;
                    i19 = i4;
                    i20 = i5;
                    i21 = i8;
                    String str5 = assertion2;
                    i22 = i6;
                    grant3 = grantForStrategy;
                    identityOIDCHandler5 = identityOIDCHandler2;
                    objMigrateToken$default2 = IdentityProviderService.migrateToken$default(identityProviderService$IdentitySDK_release, transactionId, conversationId, null, str, str2, str5, identityOIDCHandler$MigrateTokenStep$execute$2, 4, null);
                    obj5 = obj;
                    if (objMigrateToken$default2 == obj5) {
                        return obj5;
                    }
                    i14 = i2;
                    obj3 = obj5;
                    i4 = i19;
                    identityOIDCHandler3 = identityOIDCHandler5;
                    grant = grant3;
                    i10 = i22;
                    telemetryEventKey5 = telemetryEventKey9;
                    i13 = i18;
                    identityOIDCHandler = identityOIDCHandler4;
                    telemetryEventKey4 = telemetryEventKey3;
                    i15 = i3;
                    obj2 = objMigrateToken$default2;
                    i9 = i21;
                    i11 = i10;
                    i17 = i;
                    i16 = i20;
                    oIDCContext3 = oIDCContext7;
                    connectivityMonitor = connectivityMonitor$IdentitySDK_release;
                    i12 = 0;
                    networkResponse = (NetworkResponse) obj2;
                    i7 = i13;
                    if (!(networkResponse instanceof NetworkResponse.Failure)) {
                    }
                    networkResponse2 = networkResponse;
                    telemetryEventKey6 = telemetryEventKey5;
                    oIDCContext4 = oIDCContext3;
                    if (networkResponse2 instanceof NetworkResponse.Success) {
                        Telemetry.finishEvent$default(IdentityOIDCHandler.this.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, null, false, null, 62, null);
                        NetworkResponse.Success success = (NetworkResponse.Success) networkResponse2;
                        ((Session) IdentityOIDCHandler.this.getSession$IdentitySDK_release().get()).setSSOIdToken(((MigrateTokenResponse) success.getBody()).getIdToken());
                        return new OIDCStepResult.Continue(OIDCContext.copy$default(oIDCContext4, null, new OIDCState.MigratedToken(guestWrapper, ((MigrateTokenResponse) success.getBody()).getIdToken(), ((MigrateTokenResponse) success.getBody()).getInteractionToken()), 1, null));
                    }
                    if (networkResponse2 instanceof NetworkResponse.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    NetworkResponse.Failure failure = (NetworkResponse.Failure) networkResponse2;
                    Stumper.e$default(IdentityOIDCHandler.this.getStumper$IdentitySDK_release(), IdentityOIDCHandler.TAG, getStepName() + " failed: " + failure.getError(), null, null, 12, null);
                    InternalSDKError networkFailure = NetworkResponseKt.parseNetworkFailure(failure, telemetryEventKey6, IdentityOIDCHandler.this.getTelemetry$IdentitySDK_release());
                    Telemetry.finishEvent$default(IdentityOIDCHandler.this.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, null, false, null, 62, null);
                    return new OIDCStepResult.Failure(networkFailure);
                }
                oIDCContext5 = oIDCContext2;
                grant2 = grantForStrategy;
                int i25 = i4;
                int i26 = i5;
                int i27 = i7;
                telemetryEventKey7 = telemetryEventKey2;
                IdentityProviderService identityProviderService$IdentitySDK_release2 = identityOIDCHandler2.getIdentityProviderService$IdentitySDK_release();
                String transactionId2 = telemetryEventKey7.getTransactionId();
                String conversationId2 = telemetryEventKey7.getConversationId();
                if (grant2 != null) {
                    assertion = grant2.getAssertion();
                } else {
                    assertion = null;
                }
                identityOIDCHandler$MigrateTokenStep$execute$2.L$0 = oIDCContext5;
                identityOIDCHandler$MigrateTokenStep$execute$2.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEventKey3);
                identityOIDCHandler$MigrateTokenStep$execute$2.L$2 = telemetryEventKey7;
                identityOIDCHandler$MigrateTokenStep$execute$2.L$3 = SpillingKt.nullOutSpilledVariable(str);
                identityOIDCHandler$MigrateTokenStep$execute$2.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                identityOIDCHandler$MigrateTokenStep$execute$2.L$5 = guestWrapper;
                identityOIDCHandler$MigrateTokenStep$execute$2.L$6 = SpillingKt.nullOutSpilledVariable(deviceRegistrationStrategy);
                identityOIDCHandler$MigrateTokenStep$execute$2.L$7 = SpillingKt.nullOutSpilledVariable(grant2);
                identityOIDCHandler$MigrateTokenStep$execute$2.L$8 = SpillingKt.nullOutSpilledVariable(connectivityMonitor$IdentitySDK_release);
                identityOIDCHandler$MigrateTokenStep$execute$2.L$9 = null;
                identityOIDCHandler$MigrateTokenStep$execute$2.L$10 = null;
                identityOIDCHandler$MigrateTokenStep$execute$2.L$11 = null;
                identityOIDCHandler$MigrateTokenStep$execute$2.I$0 = i25;
                identityOIDCHandler$MigrateTokenStep$execute$2.I$1 = i26;
                identityOIDCHandler$MigrateTokenStep$execute$2.I$2 = i2;
                identityOIDCHandler$MigrateTokenStep$execute$2.I$3 = i;
                identityOIDCHandler$MigrateTokenStep$execute$2.I$4 = i3;
                identityOIDCHandler$MigrateTokenStep$execute$2.I$5 = i27;
                identityOIDCHandler$MigrateTokenStep$execute$2.I$6 = 0;
                identityOIDCHandler$MigrateTokenStep$execute$2.label = 3;
                obj4 = obj;
                objMigrateToken$default = IdentityProviderService.migrateToken$default(identityProviderService$IdentitySDK_release2, transactionId2, conversationId2, null, str, str2, assertion, identityOIDCHandler$MigrateTokenStep$execute$2, 4, null);
                if (objMigrateToken$default == obj4) {
                    return obj4;
                }
                oIDCContext6 = oIDCContext5;
                obj6 = objMigrateToken$default;
                guestWrapper2 = guestWrapper;
                telemetryEventKey8 = telemetryEventKey7;
            } else {
                if (i24 == 1) {
                    int i28 = identityOIDCHandler$MigrateTokenStep$execute$1.I$9;
                    int i29 = identityOIDCHandler$MigrateTokenStep$execute$1.I$8;
                    int i30 = identityOIDCHandler$MigrateTokenStep$execute$1.I$7;
                    int i31 = identityOIDCHandler$MigrateTokenStep$execute$1.I$6;
                    int i32 = identityOIDCHandler$MigrateTokenStep$execute$1.I$5;
                    int i33 = identityOIDCHandler$MigrateTokenStep$execute$1.I$4;
                    int i34 = identityOIDCHandler$MigrateTokenStep$execute$1.I$3;
                    int i35 = identityOIDCHandler$MigrateTokenStep$execute$1.I$2;
                    int i36 = identityOIDCHandler$MigrateTokenStep$execute$1.I$1;
                    i4 = identityOIDCHandler$MigrateTokenStep$execute$1.I$0;
                    identityOIDCHandler3 = (IdentityOIDCHandler) identityOIDCHandler$MigrateTokenStep$execute$1.L$10;
                    IdentityOIDCHandler identityOIDCHandler6 = (IdentityOIDCHandler) identityOIDCHandler$MigrateTokenStep$execute$1.L$9;
                    ConnectivityMonitor connectivityMonitor2 = (ConnectivityMonitor) identityOIDCHandler$MigrateTokenStep$execute$1.L$8;
                    i12 = i28;
                    Grant grant4 = (Grant) identityOIDCHandler$MigrateTokenStep$execute$1.L$7;
                    DeviceRegistrationStrategy deviceRegistrationStrategy3 = (DeviceRegistrationStrategy) identityOIDCHandler$MigrateTokenStep$execute$1.L$6;
                    GuestWrapper guestWrapper4 = (GuestWrapper) identityOIDCHandler$MigrateTokenStep$execute$1.L$5;
                    String str6 = (String) identityOIDCHandler$MigrateTokenStep$execute$1.L$4;
                    String str7 = (String) identityOIDCHandler$MigrateTokenStep$execute$1.L$3;
                    TelemetryEventKey telemetryEventKey10 = (TelemetryEventKey) identityOIDCHandler$MigrateTokenStep$execute$1.L$2;
                    telemetryEventKey4 = (TelemetryEventKey) identityOIDCHandler$MigrateTokenStep$execute$1.L$1;
                    OIDCContext oIDCContext8 = (OIDCContext) identityOIDCHandler$MigrateTokenStep$execute$1.L$0;
                    ResultKt.throwOnFailure(obj6);
                    grant = grant4;
                    obj2 = obj6;
                    deviceRegistrationStrategy = deviceRegistrationStrategy3;
                    connectivityMonitor = connectivityMonitor2;
                    i13 = i32;
                    identityOIDCHandler = identityOIDCHandler6;
                    guestWrapper = guestWrapper4;
                    obj3 = coroutine_suspended;
                    i17 = i34;
                    str2 = str6;
                    i11 = i29;
                    i16 = i36;
                    identityOIDCHandler$MigrateTokenStep$execute$2 = identityOIDCHandler$MigrateTokenStep$execute$1;
                    telemetryEventKey5 = telemetryEventKey10;
                    i9 = i31;
                    i14 = i35;
                    i10 = i30;
                    i15 = i33;
                    str = str7;
                    oIDCContext3 = oIDCContext8;
                    networkResponse = (NetworkResponse) obj2;
                    i7 = i13;
                    if (!(networkResponse instanceof NetworkResponse.Failure)) {
                    }
                    networkResponse2 = networkResponse;
                    telemetryEventKey6 = telemetryEventKey5;
                    oIDCContext4 = oIDCContext3;
                    if (networkResponse2 instanceof NetworkResponse.Success) {
                        Telemetry.finishEvent$default(IdentityOIDCHandler.this.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, null, false, null, 62, null);
                        NetworkResponse.Success success2 = (NetworkResponse.Success) networkResponse2;
                        ((Session) IdentityOIDCHandler.this.getSession$IdentitySDK_release().get()).setSSOIdToken(((MigrateTokenResponse) success2.getBody()).getIdToken());
                        return new OIDCStepResult.Continue(OIDCContext.copy$default(oIDCContext4, null, new OIDCState.MigratedToken(guestWrapper, ((MigrateTokenResponse) success2.getBody()).getIdToken(), ((MigrateTokenResponse) success2.getBody()).getInteractionToken()), 1, null));
                    }
                    if (networkResponse2 instanceof NetworkResponse.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    NetworkResponse.Failure failure2 = (NetworkResponse.Failure) networkResponse2;
                    Stumper.e$default(IdentityOIDCHandler.this.getStumper$IdentitySDK_release(), IdentityOIDCHandler.TAG, getStepName() + " failed: " + failure2.getError(), null, null, 12, null);
                    InternalSDKError networkFailure2 = NetworkResponseKt.parseNetworkFailure(failure2, telemetryEventKey6, IdentityOIDCHandler.this.getTelemetry$IdentitySDK_release());
                    Telemetry.finishEvent$default(IdentityOIDCHandler.this.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, null, false, null, 62, null);
                    return new OIDCStepResult.Failure(networkFailure2);
                }
                if (i24 == 2) {
                    int i37 = identityOIDCHandler$MigrateTokenStep$execute$1.I$7;
                    i8 = identityOIDCHandler$MigrateTokenStep$execute$1.I$6;
                    int i38 = identityOIDCHandler$MigrateTokenStep$execute$1.I$5;
                    int i39 = identityOIDCHandler$MigrateTokenStep$execute$1.I$4;
                    int i40 = identityOIDCHandler$MigrateTokenStep$execute$1.I$3;
                    int i41 = identityOIDCHandler$MigrateTokenStep$execute$1.I$2;
                    int i42 = identityOIDCHandler$MigrateTokenStep$execute$1.I$1;
                    int i43 = identityOIDCHandler$MigrateTokenStep$execute$1.I$0;
                    identityOIDCHandler2 = (IdentityOIDCHandler) identityOIDCHandler$MigrateTokenStep$execute$1.L$10;
                    identityOIDCHandler = (IdentityOIDCHandler) identityOIDCHandler$MigrateTokenStep$execute$1.L$9;
                    ConnectivityMonitor connectivityMonitor3 = (ConnectivityMonitor) identityOIDCHandler$MigrateTokenStep$execute$1.L$8;
                    Grant grant5 = (Grant) identityOIDCHandler$MigrateTokenStep$execute$1.L$7;
                    DeviceRegistrationStrategy deviceRegistrationStrategy4 = (DeviceRegistrationStrategy) identityOIDCHandler$MigrateTokenStep$execute$1.L$6;
                    GuestWrapper guestWrapper5 = (GuestWrapper) identityOIDCHandler$MigrateTokenStep$execute$1.L$5;
                    String str8 = (String) identityOIDCHandler$MigrateTokenStep$execute$1.L$4;
                    String str9 = (String) identityOIDCHandler$MigrateTokenStep$execute$1.L$3;
                    TelemetryEventKey telemetryEventKey11 = (TelemetryEventKey) identityOIDCHandler$MigrateTokenStep$execute$1.L$2;
                    TelemetryEventKey telemetryEventKey12 = (TelemetryEventKey) identityOIDCHandler$MigrateTokenStep$execute$1.L$1;
                    oIDCContext2 = (OIDCContext) identityOIDCHandler$MigrateTokenStep$execute$1.L$0;
                    ResultKt.throwOnFailure(obj6);
                    Object obj7 = coroutine_suspended;
                    i3 = i39;
                    i4 = i43;
                    int i44 = i37;
                    deviceRegistrationStrategy = deviceRegistrationStrategy4;
                    ConnectivityMonitor connectivityMonitor4 = connectivityMonitor3;
                    i7 = i38;
                    str = str9;
                    identityOIDCHandler$MigrateTokenStep$execute$2 = identityOIDCHandler$MigrateTokenStep$execute$1;
                    i2 = i41;
                    guestWrapper = guestWrapper5;
                    obj = obj7;
                    i = i40;
                    i5 = i42;
                    telemetryEventKey2 = telemetryEventKey11;
                    telemetryEventKey3 = telemetryEventKey12;
                    i6 = i44 + 1;
                    grantForStrategy = grant5;
                    str2 = str8;
                    connectivityMonitor$IdentitySDK_release = connectivityMonitor4;
                    if (i6 < i8) {
                        IdentityProviderService identityProviderService$IdentitySDK_release3 = identityOIDCHandler2.getIdentityProviderService$IdentitySDK_release();
                        String transactionId3 = telemetryEventKey2.getTransactionId();
                        String conversationId3 = telemetryEventKey2.getConversationId();
                        if (grantForStrategy != null) {
                            assertion2 = grantForStrategy.getAssertion();
                        } else {
                            assertion2 = null;
                        }
                        identityOIDCHandler$MigrateTokenStep$execute$2.L$0 = oIDCContext2;
                        oIDCContext7 = oIDCContext2;
                        identityOIDCHandler$MigrateTokenStep$execute$2.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEventKey3);
                        identityOIDCHandler$MigrateTokenStep$execute$2.L$2 = telemetryEventKey2;
                        identityOIDCHandler$MigrateTokenStep$execute$2.L$3 = str;
                        identityOIDCHandler$MigrateTokenStep$execute$2.L$4 = str2;
                        identityOIDCHandler$MigrateTokenStep$execute$2.L$5 = guestWrapper;
                        identityOIDCHandler$MigrateTokenStep$execute$2.L$6 = SpillingKt.nullOutSpilledVariable(deviceRegistrationStrategy);
                        identityOIDCHandler$MigrateTokenStep$execute$2.L$7 = grantForStrategy;
                        identityOIDCHandler$MigrateTokenStep$execute$2.L$8 = SpillingKt.nullOutSpilledVariable(connectivityMonitor$IdentitySDK_release);
                        identityOIDCHandler$MigrateTokenStep$execute$2.L$9 = identityOIDCHandler;
                        identityOIDCHandler$MigrateTokenStep$execute$2.L$10 = identityOIDCHandler2;
                        identityOIDCHandler$MigrateTokenStep$execute$2.L$11 = null;
                        identityOIDCHandler$MigrateTokenStep$execute$2.I$0 = i4;
                        identityOIDCHandler$MigrateTokenStep$execute$2.I$1 = i5;
                        identityOIDCHandler$MigrateTokenStep$execute$2.I$2 = i2;
                        identityOIDCHandler$MigrateTokenStep$execute$2.I$3 = i;
                        identityOIDCHandler$MigrateTokenStep$execute$2.I$4 = i3;
                        i18 = i7;
                        identityOIDCHandler$MigrateTokenStep$execute$2.I$5 = i18;
                        identityOIDCHandler$MigrateTokenStep$execute$2.I$6 = i8;
                        identityOIDCHandler$MigrateTokenStep$execute$2.I$7 = i6;
                        identityOIDCHandler$MigrateTokenStep$execute$2.I$8 = i6;
                        telemetryEventKey9 = telemetryEventKey2;
                        identityOIDCHandler$MigrateTokenStep$execute$2.I$9 = 0;
                        identityOIDCHandler$MigrateTokenStep$execute$2.I$10 = 0;
                        identityOIDCHandler$MigrateTokenStep$execute$2.label = 1;
                        identityOIDCHandler4 = identityOIDCHandler;
                        i19 = i4;
                        i20 = i5;
                        i21 = i8;
                        String str10 = assertion2;
                        i22 = i6;
                        grant3 = grantForStrategy;
                        identityOIDCHandler5 = identityOIDCHandler2;
                        objMigrateToken$default2 = IdentityProviderService.migrateToken$default(identityProviderService$IdentitySDK_release3, transactionId3, conversationId3, null, str, str2, str10, identityOIDCHandler$MigrateTokenStep$execute$2, 4, null);
                        obj5 = obj;
                        if (objMigrateToken$default2 == obj5) {
                            return obj5;
                        }
                        i14 = i2;
                        obj3 = obj5;
                        i4 = i19;
                        identityOIDCHandler3 = identityOIDCHandler5;
                        grant = grant3;
                        i10 = i22;
                        telemetryEventKey5 = telemetryEventKey9;
                        i13 = i18;
                        identityOIDCHandler = identityOIDCHandler4;
                        telemetryEventKey4 = telemetryEventKey3;
                        i15 = i3;
                        obj2 = objMigrateToken$default2;
                        i9 = i21;
                        i11 = i10;
                        i17 = i;
                        i16 = i20;
                        oIDCContext3 = oIDCContext7;
                        connectivityMonitor = connectivityMonitor$IdentitySDK_release;
                        i12 = 0;
                        networkResponse = (NetworkResponse) obj2;
                        i7 = i13;
                        if (!(networkResponse instanceof NetworkResponse.Failure) && (((NetworkResponse.Failure) networkResponse).getError() instanceof InternalSDKError.NoConnectivity) && identityOIDCHandler.getConnectivityMonitor$IdentitySDK_release().hasConnectivity()) {
                            Duration.Companion companion = Duration.Companion;
                            int i45 = i17;
                            int i46 = i16;
                            int i47 = i15;
                            int i48 = i14;
                            long duration = DurationKt.toDuration(Math.pow(i15, i11 + 1), DurationUnit.SECONDS);
                            identityOIDCHandler$MigrateTokenStep$execute$2.L$0 = oIDCContext3;
                            identityOIDCHandler$MigrateTokenStep$execute$2.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEventKey4);
                            identityOIDCHandler$MigrateTokenStep$execute$2.L$2 = telemetryEventKey5;
                            identityOIDCHandler$MigrateTokenStep$execute$2.L$3 = str;
                            identityOIDCHandler$MigrateTokenStep$execute$2.L$4 = str2;
                            identityOIDCHandler$MigrateTokenStep$execute$2.L$5 = guestWrapper;
                            identityOIDCHandler$MigrateTokenStep$execute$2.L$6 = SpillingKt.nullOutSpilledVariable(deviceRegistrationStrategy);
                            identityOIDCHandler$MigrateTokenStep$execute$2.L$7 = grant;
                            identityOIDCHandler$MigrateTokenStep$execute$2.L$8 = SpillingKt.nullOutSpilledVariable(connectivityMonitor);
                            identityOIDCHandler$MigrateTokenStep$execute$2.L$9 = identityOIDCHandler;
                            identityOIDCHandler$MigrateTokenStep$execute$2.L$10 = identityOIDCHandler3;
                            identityOIDCHandler$MigrateTokenStep$execute$2.L$11 = SpillingKt.nullOutSpilledVariable(networkResponse);
                            identityOIDCHandler$MigrateTokenStep$execute$2.I$0 = i4;
                            identityOIDCHandler$MigrateTokenStep$execute$2.I$1 = i46;
                            identityOIDCHandler$MigrateTokenStep$execute$2.I$2 = i48;
                            identityOIDCHandler$MigrateTokenStep$execute$2.I$3 = i45;
                            identityOIDCHandler$MigrateTokenStep$execute$2.I$4 = i47;
                            OIDCContext oIDCContext9 = oIDCContext3;
                            identityOIDCHandler$MigrateTokenStep$execute$2.I$5 = i7;
                            identityOIDCHandler$MigrateTokenStep$execute$2.I$6 = i9;
                            identityOIDCHandler$MigrateTokenStep$execute$2.I$7 = i10;
                            identityOIDCHandler$MigrateTokenStep$execute$2.I$8 = i11;
                            identityOIDCHandler$MigrateTokenStep$execute$2.I$9 = i12;
                            identityOIDCHandler$MigrateTokenStep$execute$2.label = 2;
                            obj7 = obj3;
                            if (z0.c(duration, identityOIDCHandler$MigrateTokenStep$execute$2) == obj7) {
                                return obj7;
                            }
                            connectivityMonitor4 = connectivityMonitor;
                            telemetryEventKey11 = telemetryEventKey5;
                            i2 = i48;
                            i3 = i47;
                            str8 = str2;
                            grant5 = grant;
                            identityOIDCHandler2 = identityOIDCHandler3;
                            i40 = i45;
                            i44 = i10;
                            i8 = i9;
                            telemetryEventKey12 = telemetryEventKey4;
                            i42 = i46;
                            oIDCContext2 = oIDCContext9;
                            obj = obj7;
                            i = i40;
                            i5 = i42;
                            telemetryEventKey2 = telemetryEventKey11;
                            telemetryEventKey3 = telemetryEventKey12;
                            i6 = i44 + 1;
                            grantForStrategy = grant5;
                            str2 = str8;
                            connectivityMonitor$IdentitySDK_release = connectivityMonitor4;
                            if (i6 < i8) {
                                IdentityProviderService identityProviderService$IdentitySDK_release4 = identityOIDCHandler2.getIdentityProviderService$IdentitySDK_release();
                                String transactionId4 = telemetryEventKey2.getTransactionId();
                                String conversationId4 = telemetryEventKey2.getConversationId();
                                if (grantForStrategy != null) {
                                    assertion2 = grantForStrategy.getAssertion();
                                } else {
                                    assertion2 = null;
                                }
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$0 = oIDCContext2;
                                oIDCContext7 = oIDCContext2;
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEventKey3);
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$2 = telemetryEventKey2;
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$3 = str;
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$4 = str2;
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$5 = guestWrapper;
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$6 = SpillingKt.nullOutSpilledVariable(deviceRegistrationStrategy);
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$7 = grantForStrategy;
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$8 = SpillingKt.nullOutSpilledVariable(connectivityMonitor$IdentitySDK_release);
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$9 = identityOIDCHandler;
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$10 = identityOIDCHandler2;
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$11 = null;
                                identityOIDCHandler$MigrateTokenStep$execute$2.I$0 = i4;
                                identityOIDCHandler$MigrateTokenStep$execute$2.I$1 = i5;
                                identityOIDCHandler$MigrateTokenStep$execute$2.I$2 = i2;
                                identityOIDCHandler$MigrateTokenStep$execute$2.I$3 = i;
                                identityOIDCHandler$MigrateTokenStep$execute$2.I$4 = i3;
                                i18 = i7;
                                identityOIDCHandler$MigrateTokenStep$execute$2.I$5 = i18;
                                identityOIDCHandler$MigrateTokenStep$execute$2.I$6 = i8;
                                identityOIDCHandler$MigrateTokenStep$execute$2.I$7 = i6;
                                identityOIDCHandler$MigrateTokenStep$execute$2.I$8 = i6;
                                telemetryEventKey9 = telemetryEventKey2;
                                identityOIDCHandler$MigrateTokenStep$execute$2.I$9 = 0;
                                identityOIDCHandler$MigrateTokenStep$execute$2.I$10 = 0;
                                identityOIDCHandler$MigrateTokenStep$execute$2.label = 1;
                                identityOIDCHandler4 = identityOIDCHandler;
                                i19 = i4;
                                i20 = i5;
                                i21 = i8;
                                String str11 = assertion2;
                                i22 = i6;
                                grant3 = grantForStrategy;
                                identityOIDCHandler5 = identityOIDCHandler2;
                                objMigrateToken$default2 = IdentityProviderService.migrateToken$default(identityProviderService$IdentitySDK_release4, transactionId4, conversationId4, null, str, str2, str11, identityOIDCHandler$MigrateTokenStep$execute$2, 4, null);
                                obj5 = obj;
                                if (objMigrateToken$default2 == obj5) {
                                    return obj5;
                                }
                                i14 = i2;
                                obj3 = obj5;
                                i4 = i19;
                                identityOIDCHandler3 = identityOIDCHandler5;
                                grant = grant3;
                                i10 = i22;
                                telemetryEventKey5 = telemetryEventKey9;
                                i13 = i18;
                                identityOIDCHandler = identityOIDCHandler4;
                                telemetryEventKey4 = telemetryEventKey3;
                                i15 = i3;
                                obj2 = objMigrateToken$default2;
                                i9 = i21;
                                i11 = i10;
                                i17 = i;
                                i16 = i20;
                                oIDCContext3 = oIDCContext7;
                                connectivityMonitor = connectivityMonitor$IdentitySDK_release;
                                i12 = 0;
                                networkResponse = (NetworkResponse) obj2;
                                i7 = i13;
                                if (!(networkResponse instanceof NetworkResponse.Failure)) {
                                }
                                networkResponse2 = networkResponse;
                                telemetryEventKey6 = telemetryEventKey5;
                                oIDCContext4 = oIDCContext3;
                            } else {
                                oIDCContext5 = oIDCContext2;
                                grant2 = grantForStrategy;
                                int i210 = i4;
                                int i211 = i5;
                                int i212 = i7;
                                telemetryEventKey7 = telemetryEventKey2;
                                IdentityProviderService identityProviderService$IdentitySDK_release5 = identityOIDCHandler2.getIdentityProviderService$IdentitySDK_release();
                                String transactionId5 = telemetryEventKey7.getTransactionId();
                                String conversationId5 = telemetryEventKey7.getConversationId();
                                if (grant2 != null) {
                                    assertion = grant2.getAssertion();
                                } else {
                                    assertion = null;
                                }
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$0 = oIDCContext5;
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEventKey3);
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$2 = telemetryEventKey7;
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$3 = SpillingKt.nullOutSpilledVariable(str);
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$5 = guestWrapper;
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$6 = SpillingKt.nullOutSpilledVariable(deviceRegistrationStrategy);
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$7 = SpillingKt.nullOutSpilledVariable(grant2);
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$8 = SpillingKt.nullOutSpilledVariable(connectivityMonitor$IdentitySDK_release);
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$9 = null;
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$10 = null;
                                identityOIDCHandler$MigrateTokenStep$execute$2.L$11 = null;
                                identityOIDCHandler$MigrateTokenStep$execute$2.I$0 = i210;
                                identityOIDCHandler$MigrateTokenStep$execute$2.I$1 = i211;
                                identityOIDCHandler$MigrateTokenStep$execute$2.I$2 = i2;
                                identityOIDCHandler$MigrateTokenStep$execute$2.I$3 = i;
                                identityOIDCHandler$MigrateTokenStep$execute$2.I$4 = i3;
                                identityOIDCHandler$MigrateTokenStep$execute$2.I$5 = i212;
                                identityOIDCHandler$MigrateTokenStep$execute$2.I$6 = 0;
                                identityOIDCHandler$MigrateTokenStep$execute$2.label = 3;
                                obj4 = obj;
                                objMigrateToken$default = IdentityProviderService.migrateToken$default(identityProviderService$IdentitySDK_release5, transactionId5, conversationId5, null, str, str2, assertion, identityOIDCHandler$MigrateTokenStep$execute$2, 4, null);
                                if (objMigrateToken$default == obj4) {
                                    return obj4;
                                }
                                oIDCContext6 = oIDCContext5;
                                obj6 = objMigrateToken$default;
                                guestWrapper2 = guestWrapper;
                                telemetryEventKey8 = telemetryEventKey7;
                            }
                        } else {
                            networkResponse2 = networkResponse;
                            telemetryEventKey6 = telemetryEventKey5;
                            oIDCContext4 = oIDCContext3;
                        }
                        if (networkResponse2 instanceof NetworkResponse.Success) {
                            Telemetry.finishEvent$default(IdentityOIDCHandler.this.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, null, false, null, 62, null);
                            NetworkResponse.Success success3 = (NetworkResponse.Success) networkResponse2;
                            ((Session) IdentityOIDCHandler.this.getSession$IdentitySDK_release().get()).setSSOIdToken(((MigrateTokenResponse) success3.getBody()).getIdToken());
                            return new OIDCStepResult.Continue(OIDCContext.copy$default(oIDCContext4, null, new OIDCState.MigratedToken(guestWrapper, ((MigrateTokenResponse) success3.getBody()).getIdToken(), ((MigrateTokenResponse) success3.getBody()).getInteractionToken()), 1, null));
                        }
                        if (networkResponse2 instanceof NetworkResponse.Failure) {
                            throw new NoWhenBranchMatchedException();
                        }
                        NetworkResponse.Failure failure3 = (NetworkResponse.Failure) networkResponse2;
                        Stumper.e$default(IdentityOIDCHandler.this.getStumper$IdentitySDK_release(), IdentityOIDCHandler.TAG, getStepName() + " failed: " + failure3.getError(), null, null, 12, null);
                        InternalSDKError networkFailure3 = NetworkResponseKt.parseNetworkFailure(failure3, telemetryEventKey6, IdentityOIDCHandler.this.getTelemetry$IdentitySDK_release());
                        Telemetry.finishEvent$default(IdentityOIDCHandler.this.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, null, false, null, 62, null);
                        return new OIDCStepResult.Failure(networkFailure3);
                    }
                    oIDCContext5 = oIDCContext2;
                    grant2 = grantForStrategy;
                    int i213 = i4;
                    int i214 = i5;
                    int i215 = i7;
                    telemetryEventKey7 = telemetryEventKey2;
                    IdentityProviderService identityProviderService$IdentitySDK_release6 = identityOIDCHandler2.getIdentityProviderService$IdentitySDK_release();
                    String transactionId6 = telemetryEventKey7.getTransactionId();
                    String conversationId6 = telemetryEventKey7.getConversationId();
                    if (grant2 != null) {
                        assertion = grant2.getAssertion();
                    } else {
                        assertion = null;
                    }
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$0 = oIDCContext5;
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEventKey3);
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$2 = telemetryEventKey7;
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$3 = SpillingKt.nullOutSpilledVariable(str);
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$5 = guestWrapper;
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$6 = SpillingKt.nullOutSpilledVariable(deviceRegistrationStrategy);
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$7 = SpillingKt.nullOutSpilledVariable(grant2);
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$8 = SpillingKt.nullOutSpilledVariable(connectivityMonitor$IdentitySDK_release);
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$9 = null;
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$10 = null;
                    identityOIDCHandler$MigrateTokenStep$execute$2.L$11 = null;
                    identityOIDCHandler$MigrateTokenStep$execute$2.I$0 = i213;
                    identityOIDCHandler$MigrateTokenStep$execute$2.I$1 = i214;
                    identityOIDCHandler$MigrateTokenStep$execute$2.I$2 = i2;
                    identityOIDCHandler$MigrateTokenStep$execute$2.I$3 = i;
                    identityOIDCHandler$MigrateTokenStep$execute$2.I$4 = i3;
                    identityOIDCHandler$MigrateTokenStep$execute$2.I$5 = i215;
                    identityOIDCHandler$MigrateTokenStep$execute$2.I$6 = 0;
                    identityOIDCHandler$MigrateTokenStep$execute$2.label = 3;
                    obj4 = obj;
                    objMigrateToken$default = IdentityProviderService.migrateToken$default(identityProviderService$IdentitySDK_release6, transactionId6, conversationId6, null, str, str2, assertion, identityOIDCHandler$MigrateTokenStep$execute$2, 4, null);
                    if (objMigrateToken$default == obj4) {
                        return obj4;
                    }
                    oIDCContext6 = oIDCContext5;
                    obj6 = objMigrateToken$default;
                    guestWrapper2 = guestWrapper;
                    telemetryEventKey8 = telemetryEventKey7;
                } else {
                    if (i24 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    guestWrapper2 = (GuestWrapper) identityOIDCHandler$MigrateTokenStep$execute$1.L$5;
                    telemetryEventKey8 = (TelemetryEventKey) identityOIDCHandler$MigrateTokenStep$execute$1.L$2;
                    oIDCContext6 = (OIDCContext) identityOIDCHandler$MigrateTokenStep$execute$1.L$0;
                    ResultKt.throwOnFailure(obj6);
                }
            }
            networkResponse2 = (NetworkResponse) obj6;
            oIDCContext4 = oIDCContext6;
            guestWrapper = guestWrapper2;
            telemetryEventKey6 = telemetryEventKey8;
            if (networkResponse2 instanceof NetworkResponse.Success) {
                Telemetry.finishEvent$default(IdentityOIDCHandler.this.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, null, false, null, 62, null);
                NetworkResponse.Success success4 = (NetworkResponse.Success) networkResponse2;
                ((Session) IdentityOIDCHandler.this.getSession$IdentitySDK_release().get()).setSSOIdToken(((MigrateTokenResponse) success4.getBody()).getIdToken());
                return new OIDCStepResult.Continue(OIDCContext.copy$default(oIDCContext4, null, new OIDCState.MigratedToken(guestWrapper, ((MigrateTokenResponse) success4.getBody()).getIdToken(), ((MigrateTokenResponse) success4.getBody()).getInteractionToken()), 1, null));
            }
            if (networkResponse2 instanceof NetworkResponse.Failure) {
                throw new NoWhenBranchMatchedException();
            }
            NetworkResponse.Failure failure4 = (NetworkResponse.Failure) networkResponse2;
            Stumper.e$default(IdentityOIDCHandler.this.getStumper$IdentitySDK_release(), IdentityOIDCHandler.TAG, getStepName() + " failed: " + failure4.getError(), null, null, 12, null);
            InternalSDKError networkFailure4 = NetworkResponseKt.parseNetworkFailure(failure4, telemetryEventKey6, IdentityOIDCHandler.this.getTelemetry$IdentitySDK_release());
            Telemetry.finishEvent$default(IdentityOIDCHandler.this.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, null, false, null, 62, null);
            return new OIDCStepResult.Failure(networkFailure4);
        }

        @Override // com.disney.id.android.core.oidc.OIDCStep
        public String getStepName() {
            return this.stepName;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/id/android/core/oidc/IdentityOIDCHandler$OIDCPartialEngineResult;", "", "<init>", "()V", "Success", "Failure", "Lcom/disney/id/android/core/oidc/IdentityOIDCHandler$OIDCPartialEngineResult$Failure;", "Lcom/disney/id/android/core/oidc/IdentityOIDCHandler$OIDCPartialEngineResult$Success;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static abstract class OIDCPartialEngineResult {

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/core/oidc/IdentityOIDCHandler$OIDCPartialEngineResult$Failure;", "Lcom/disney/id/android/core/oidc/IdentityOIDCHandler$OIDCPartialEngineResult;", "error", "Lcom/disney/id/android/error/InternalSDKError;", "<init>", "(Lcom/disney/id/android/error/InternalSDKError;)V", "getError", "()Lcom/disney/id/android/error/InternalSDKError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Failure extends OIDCPartialEngineResult {
            public static final int $stable = 0;
            private final InternalSDKError error;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(InternalSDKError internalSDKError) {
                super(null);
                Intrinsics.checkNotNullParameter(internalSDKError, "error");
                this.error = internalSDKError;
            }

            public static /* synthetic */ Failure copy$default(Failure failure, InternalSDKError internalSDKError, int i, Object obj) {
                if ((i & 1) != 0) {
                    internalSDKError = failure.error;
                }
                return failure.copy(internalSDKError);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final InternalSDKError getError() {
                return this.error;
            }

            public final Failure copy(InternalSDKError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new Failure(error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failure) && Intrinsics.areEqual(this.error, ((Failure) other).error);
            }

            public final InternalSDKError getError() {
                return this.error;
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            public String toString() {
                return "Failure(error=" + this.error + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/core/oidc/IdentityOIDCHandler$OIDCPartialEngineResult$Success;", "Lcom/disney/id/android/core/oidc/IdentityOIDCHandler$OIDCPartialEngineResult;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/id/android/core/oidc/OIDCContext;", "<init>", "(Lcom/disney/id/android/core/oidc/OIDCContext;)V", "getContext", "()Lcom/disney/id/android/core/oidc/OIDCContext;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Success extends OIDCPartialEngineResult {
            public static final int $stable = 0;
            private final OIDCContext context;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(OIDCContext oIDCContext) {
                super(null);
                Intrinsics.checkNotNullParameter(oIDCContext, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
                this.context = oIDCContext;
            }

            public static /* synthetic */ Success copy$default(Success success, OIDCContext oIDCContext, int i, Object obj) {
                if ((i & 1) != 0) {
                    oIDCContext = success.context;
                }
                return success.copy(oIDCContext);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OIDCContext getContext() {
                return this.context;
            }

            public final Success copy(OIDCContext context) {
                Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
                return new Success(context);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.context, ((Success) other).context);
            }

            public final OIDCContext getContext() {
                return this.context;
            }

            public int hashCode() {
                return this.context.hashCode();
            }

            public String toString() {
                return "Success(context=" + this.context + ")";
            }
        }

        public /* synthetic */ OIDCPartialEngineResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private OIDCPartialEngineResult() {
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0002\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/core/oidc/IdentityOIDCHandler$RegisterStep;", "Lcom/disney/id/android/core/oidc/OIDCStep;", "<init>", "(Lcom/disney/id/android/core/oidc/IdentityOIDCHandler;)V", "stepName", "", "getStepName", "()Ljava/lang/String;", "execute", "Lcom/disney/id/android/core/oidc/OIDCStepResult;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/id/android/core/oidc/OIDCContext;", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "(Lcom/disney/id/android/core/oidc/OIDCContext;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nIdentityOIDCHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityOIDCHandler.kt\ncom/disney/id/android/core/oidc/IdentityOIDCHandler$RegisterStep\n+ 2 IdentityOIDCHandler.kt\ncom/disney/id/android/core/oidc/IdentityOIDCHandler\n+ 3 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt\n+ 4 Coroutines.kt\ncom/disney/id/android/core/utilities/CoroutinesKt\n+ 5 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt$withNetworkRetry$2\n*L\n1#1,1655:1\n1640#2,13:1656\n1640#2,13:1688\n220#3,9:1669\n15#4,3:1678\n18#4,6:1682\n225#5:1681\n*S KotlinDebug\n*F\n+ 1 IdentityOIDCHandler.kt\ncom/disney/id/android/core/oidc/IdentityOIDCHandler$RegisterStep\n*L\n1528#1:1656,13\n1556#1:1688,13\n1534#1:1669,9\n1534#1:1678,3\n1534#1:1682,6\n1534#1:1681\n*E\n"})
    public final class RegisterStep implements OIDCStep {
        private final String stepName = "RegisterStep";

        public RegisterStep() {
        }

        /* JADX WARN: Code duplicated, block: B:36:0x01cf  */
        /* JADX WARN: Code duplicated, block: B:38:0x0203  */
        /* JADX WARN: Code duplicated, block: B:39:0x020c  */
        /* JADX WARN: Code duplicated, block: B:42:0x0215  */
        /* JADX WARN: Code duplicated, block: B:43:0x021e  */
        /* JADX WARN: Code duplicated, block: B:47:0x02b2  */
        /* JADX WARN: Code duplicated, block: B:50:0x02da  */
        /* JADX WARN: Code duplicated, block: B:52:0x02ed  */
        /* JADX WARN: Code duplicated, block: B:55:0x0348  */
        /* JADX WARN: Code duplicated, block: B:7:0x0017  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0348 -> B:17:0x009c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.disney.id.android.core.oidc.OIDCStep
        public java.lang.Object execute(com.disney.id.android.core.oidc.OIDCContext r38, com.disney.id.android.telemetry.TelemetryEventKey r39, kotlin.coroutines.Continuation<? super com.disney.id.android.core.oidc.OIDCStepResult> r40) {
            /*
                Method dump skipped, instruction units count: 1559
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.core.oidc.IdentityOIDCHandler.RegisterStep.execute(com.disney.id.android.core.oidc.OIDCContext, com.disney.id.android.telemetry.TelemetryEventKey, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // com.disney.id.android.core.oidc.OIDCStep
        public String getStepName() {
            return this.stepName;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0002\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/core/oidc/IdentityOIDCHandler$TokenAuthCodeStep;", "Lcom/disney/id/android/core/oidc/OIDCStep;", "<init>", "(Lcom/disney/id/android/core/oidc/IdentityOIDCHandler;)V", "stepName", "", "getStepName", "()Ljava/lang/String;", "execute", "Lcom/disney/id/android/core/oidc/OIDCStepResult;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/id/android/core/oidc/OIDCContext;", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "(Lcom/disney/id/android/core/oidc/OIDCContext;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nIdentityOIDCHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityOIDCHandler.kt\ncom/disney/id/android/core/oidc/IdentityOIDCHandler$TokenAuthCodeStep\n+ 2 IdentityOIDCHandler.kt\ncom/disney/id/android/core/oidc/IdentityOIDCHandler\n+ 3 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt\n+ 4 Coroutines.kt\ncom/disney/id/android/core/utilities/CoroutinesKt\n+ 5 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt$withNetworkRetry$2\n*L\n1#1,1655:1\n1640#2,13:1656\n220#3,9:1669\n15#4,3:1678\n18#4,6:1682\n225#5:1681\n*S KotlinDebug\n*F\n+ 1 IdentityOIDCHandler.kt\ncom/disney/id/android/core/oidc/IdentityOIDCHandler$TokenAuthCodeStep\n*L\n1458#1:1656,13\n1472#1:1669,9\n1472#1:1678,3\n1472#1:1682,6\n1472#1:1681\n*E\n"})
    public final class TokenAuthCodeStep implements OIDCStep {
        private final String stepName = "TokenAuthCodeStep";

        public TokenAuthCodeStep() {
        }

        /* JADX WARN: Code duplicated, block: B:54:0x0262  */
        /* JADX WARN: Code duplicated, block: B:56:0x02f2  */
        /* JADX WARN: Code duplicated, block: B:57:0x02f5  */
        /* JADX WARN: Code duplicated, block: B:60:0x0322  */
        /* JADX WARN: Code duplicated, block: B:62:0x0335  */
        /* JADX WARN: Code duplicated, block: B:64:0x039e  */
        /* JADX WARN: Code duplicated, block: B:65:0x03a1  */
        /* JADX WARN: Code duplicated, block: B:7:0x0017  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x03a1 -> B:17:0x00bf). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.disney.id.android.core.oidc.OIDCStep
        public java.lang.Object execute(com.disney.id.android.core.oidc.OIDCContext r35, com.disney.id.android.telemetry.TelemetryEventKey r36, kotlin.coroutines.Continuation<? super com.disney.id.android.core.oidc.OIDCStepResult> r37) {
            /*
                Method dump skipped, instruction units count: 1387
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.core.oidc.IdentityOIDCHandler.TokenAuthCodeStep.execute(com.disney.id.android.core.oidc.OIDCContext, com.disney.id.android.telemetry.TelemetryEventKey, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // com.disney.id.android.core.oidc.OIDCStep
        public String getStepName() {
            return this.stepName;
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.oidc.IdentityOIDCHandler$login$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.core.oidc.IdentityOIDCHandler", f = "IdentityOIDCHandler.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {259}, m = "login", n = {IdentityBiometricSupport.LOGIN_VALUE, "password", "telemetryEventKey", "recaptchaToken", "metadata", "eventKey", "codeVerifier", "codeChallenge", "initialContext"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityOIDCHandler.this.login(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.oidc.IdentityOIDCHandler$loginPartial$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.core.oidc.IdentityOIDCHandler", f = "IdentityOIDCHandler.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {725}, m = "loginPartial", n = {IdentityBiometricSupport.LOGIN_VALUE, "password", "telemetryEventKey", "recaptchaToken", "metadata", "eventKey", "codeVerifier", "codeChallenge", "initialContext"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"})
    static final class C02171 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        C02171(Continuation<? super C02171> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityOIDCHandler.this.loginPartial(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.oidc.IdentityOIDCHandler$oidcEngine$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.core.oidc.IdentityOIDCHandler", f = "IdentityOIDCHandler.kt", i = {0, 0, 0, 0, 0}, l = {1070}, m = "oidcEngine", n = {"initialContext", "steps", "telemetryEventKey", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "step"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5"})
    static final class C02181 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C02181(Continuation<? super C02181> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityOIDCHandler.this.oidcEngine(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.oidc.IdentityOIDCHandler$oidcPartialEngine$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.core.oidc.IdentityOIDCHandler", f = "IdentityOIDCHandler.kt", i = {0, 0, 0, 0, 0}, l = {1022}, m = "oidcPartialEngine", n = {"initialContext", "steps", "telemetryEventKey", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "step"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5"})
    static final class C02191 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C02191(Continuation<? super C02191> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityOIDCHandler.this.oidcPartialEngine(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.oidc.IdentityOIDCHandler$performFinishAuthRequest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.core.oidc.IdentityOIDCHandler", f = "IdentityOIDCHandler.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {927, 1669, 927}, m = "performFinishAuthRequest", n = {"pending", "telemetryEventKey", "eventKey", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentityOIDCHandler$performFinishAuthRequest$response$1", "pending", "telemetryEventKey", "eventKey", "connectivityMonitor$iv", "result$iv$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "pending", "telemetryEventKey", "eventKey", "connectivityMonitor$iv", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentityOIDCHandler$performFinishAuthRequest$response$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$5", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$8", "I$9", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"})
    static final class C02201 extends ContinuationImpl {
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

        C02201(Continuation<? super C02201> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityOIDCHandler.this.performFinishAuthRequest(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.oidc.IdentityOIDCHandler$performTokenExchange$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.core.oidc.IdentityOIDCHandler", f = "IdentityOIDCHandler.kt", i = {0, 0, 0, 0}, l = {976}, m = "performTokenExchange", n = {"authCode", "pending", "telemetryEventKey", "eventKey"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C02211 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C02211(Continuation<? super C02211> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityOIDCHandler.this.performTokenExchange(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.oidc.IdentityOIDCHandler$redeemAuthenticatedOtp$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.core.oidc.IdentityOIDCHandler", f = "IdentityOIDCHandler.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {359, 1669, 359}, m = UXProxyConstants.SemanticAction.REDEEM_AUTHENTICATED_OTP, n = {"otpCode", "deliveryMethod", "reason", "identityOptions", "telemetryEventKey", "eventKey", "guest", "accessToken", "connectivityMonitor$iv", "passwordlessSupport", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentityOIDCHandler$redeemAuthenticatedOtp$response$1", "otpCode", "deliveryMethod", "reason", "identityOptions", "telemetryEventKey", "eventKey", "guest", "accessToken", "connectivityMonitor$iv", "result$iv$iv", "passwordlessSupport", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "otpCode", "deliveryMethod", "reason", "identityOptions", "telemetryEventKey", "eventKey", "guest", "accessToken", "connectivityMonitor$iv", "passwordlessSupport", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentityOIDCHandler$redeemAuthenticatedOtp$response$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$9", "I$10", "I$11", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$10", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7"})
    static final class C02221 extends ContinuationImpl {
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
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C02221(Continuation<? super C02221> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityOIDCHandler.this.redeemAuthenticatedOtp(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.oidc.IdentityOIDCHandler$redeemSmsOtpForVerifyMobile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.core.oidc.IdentityOIDCHandler", f = "IdentityOIDCHandler.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {531, 1669, 531}, m = UXProxyConstants.SemanticAction.REDEEM_SMS_OTP_FOR_VERIFY_MOBILE, n = {"mobileNumber", "countryCode", "passcode", "identityOptions", "telemetryEventKey", "eventKey", "guest", "accessToken", "connectivityMonitor$iv", "internationalPrefix", "passwordlessSupport", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentityOIDCHandler$redeemSmsOtpForVerifyMobile$response$1", "mobileNumber", "countryCode", "passcode", "identityOptions", "telemetryEventKey", "eventKey", "guest", "accessToken", "connectivityMonitor$iv", "result$iv$iv", "internationalPrefix", "passwordlessSupport", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "mobileNumber", "countryCode", "passcode", "identityOptions", "telemetryEventKey", "eventKey", "guest", "accessToken", "connectivityMonitor$iv", "internationalPrefix", "passwordlessSupport", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentityOIDCHandler$redeemSmsOtpForVerifyMobile$response$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7", "I$10", "I$11", "I$12", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$10", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7", "I$10", "I$11", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7", "I$8"})
    static final class C02231 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$10;
        int I$11;
        int I$12;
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
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C02231(Continuation<? super C02231> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityOIDCHandler.this.redeemSmsOtpForVerifyMobile(null, null, 0, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.oidc.IdentityOIDCHandler$redeemUnauthenticatedOtp$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.core.oidc.IdentityOIDCHandler", f = "IdentityOIDCHandler.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {439, 1669, 439, 484}, m = UXProxyConstants.SemanticAction.REDEEM_UNAUTHENTICATED_OTP, n = {SensitiveDataObfuscator.SharedKeys.EMAIL, "phone", "mobileE164", "otpCode", "deliveryMethod", "reason", "identityOptions", "telemetryEventKey", "eventKey", "codeVerifier", "codeChallenge", "phoneInput", "connectivityMonitor$iv", "passwordlessSupport", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentityOIDCHandler$redeemUnauthenticatedOtp$otpResponse$1", SensitiveDataObfuscator.SharedKeys.EMAIL, "phone", "mobileE164", "otpCode", "deliveryMethod", "reason", "identityOptions", "telemetryEventKey", "eventKey", "codeVerifier", "codeChallenge", "phoneInput", "connectivityMonitor$iv", "result$iv$iv", "passwordlessSupport", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", SensitiveDataObfuscator.SharedKeys.EMAIL, "phone", "mobileE164", "otpCode", "deliveryMethod", "reason", "identityOptions", "telemetryEventKey", "eventKey", "codeVerifier", "codeChallenge", "phoneInput", "connectivityMonitor$iv", "passwordlessSupport", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentityOIDCHandler$redeemUnauthenticatedOtp$otpResponse$1", SensitiveDataObfuscator.SharedKeys.EMAIL, "phone", "mobileE164", "otpCode", "deliveryMethod", "reason", "identityOptions", "telemetryEventKey", "eventKey", "codeVerifier", "codeChallenge", "phoneInput", "otpResponse", "idpIdToken", "initialContext", "passwordlessSupport"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$9", "I$10", "I$11", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$14", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "I$0"})
    static final class C02241 extends ContinuationImpl {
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
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C02241(Continuation<? super C02241> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityOIDCHandler.this.redeemUnauthenticatedOtp(null, null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.oidc.IdentityOIDCHandler$redeemUnauthenticatedOtpPartial$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.core.oidc.IdentityOIDCHandler", f = "IdentityOIDCHandler.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {842, 1669, 842, 887}, m = "redeemUnauthenticatedOtpPartial", n = {SensitiveDataObfuscator.SharedKeys.EMAIL, "phone", "mobileE164", "otpCode", "deliveryMethod", "reason", "identityOptions", "telemetryEventKey", "eventKey", "codeVerifier", "codeChallenge", "phoneInput", "connectivityMonitor$iv", "passwordlessSupport", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentityOIDCHandler$redeemUnauthenticatedOtpPartial$otpResponse$1", SensitiveDataObfuscator.SharedKeys.EMAIL, "phone", "mobileE164", "otpCode", "deliveryMethod", "reason", "identityOptions", "telemetryEventKey", "eventKey", "codeVerifier", "codeChallenge", "phoneInput", "connectivityMonitor$iv", "result$iv$iv", "passwordlessSupport", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", SensitiveDataObfuscator.SharedKeys.EMAIL, "phone", "mobileE164", "otpCode", "deliveryMethod", "reason", "identityOptions", "telemetryEventKey", "eventKey", "codeVerifier", "codeChallenge", "phoneInput", "connectivityMonitor$iv", "passwordlessSupport", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentityOIDCHandler$redeemUnauthenticatedOtpPartial$otpResponse$1", SensitiveDataObfuscator.SharedKeys.EMAIL, "phone", "mobileE164", "otpCode", "deliveryMethod", "reason", "identityOptions", "telemetryEventKey", "eventKey", "codeVerifier", "codeChallenge", "phoneInput", "otpResponse", "idpIdToken", "initialContext", "passwordlessSupport"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$9", "I$10", "I$11", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$14", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "I$0"})
    static final class C02251 extends ContinuationImpl {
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
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C02251(Continuation<? super C02251> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityOIDCHandler.this.redeemUnauthenticatedOtpPartial(null, null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.oidc.IdentityOIDCHandler$register$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.core.oidc.IdentityOIDCHandler", f = "IdentityOIDCHandler.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {312}, m = "register", n = {SensitiveDataObfuscator.SharedKeys.EMAIL, "password", "telemetryEventKey", "legalAssertions", "marketing", "recaptchaToken", "profile", "metadata", "eventKey", "codeVerifier", "codeChallenge", "initialContext", "autogenerateUsername"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "Z$0"})
    static final class C02261 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C02261(Continuation<? super C02261> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityOIDCHandler.this.register(null, null, null, null, null, null, null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.oidc.IdentityOIDCHandler$registerPartial$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.core.oidc.IdentityOIDCHandler", f = "IdentityOIDCHandler.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {784}, m = "registerPartial", n = {SensitiveDataObfuscator.SharedKeys.EMAIL, "password", "telemetryEventKey", "legalAssertions", "marketing", "recaptchaToken", "eventKey", "codeVerifier", "codeChallenge", "initialContext"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9"})
    static final class C02271 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C02271(Continuation<? super C02271> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityOIDCHandler.this.registerPartial(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.oidc.IdentityOIDCHandler$updatePassword$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.core.oidc.IdentityOIDCHandler", f = "IdentityOIDCHandler.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {652, 1669, 652}, m = UXProxyConstants.SemanticAction.UPDATE_PASSWORD, n = {"newPassword", "ssoIdToken", "identityOptions", "telemetryEventKey", "eventKey", "authToken", "resolvedSsoIdToken", "connectivityMonitor$iv", "passwordlessSupport", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentityOIDCHandler$updatePassword$response$1", "newPassword", "ssoIdToken", "identityOptions", "telemetryEventKey", "eventKey", "authToken", "resolvedSsoIdToken", "connectivityMonitor$iv", "result$iv$iv", "passwordlessSupport", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "newPassword", "ssoIdToken", "identityOptions", "telemetryEventKey", "eventKey", "authToken", "resolvedSsoIdToken", "connectivityMonitor$iv", "passwordlessSupport", "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentityOIDCHandler$updatePassword$response$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$9", "I$10", "I$11", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7"})
    static final class C02281 extends ContinuationImpl {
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
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C02281(Continuation<? super C02281> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityOIDCHandler.this.updatePassword(null, null, null, null, this);
        }
    }

    public IdentityOIDCHandler() {
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String buildAuthOptions(TelemetryEventKey telemetryEventKey) {
        SortedMap sortedMapSortedMapOf = MapsKt.sortedMapOf(new Pair[0]);
        String conversationId = telemetryEventKey.getConversationId();
        if (conversationId != null) {
            sortedMapSortedMapOf.put("conversationId", conversationId);
        }
        String str = getTelemetry$IdentitySDK_release().getSdkInstallId().get();
        if (str != null) {
            sortedMapSortedMapOf.put(AUTH_KEY_SDK_INSTALL_ID, str);
        }
        sortedMapSortedMapOf.put(AUTH_KEY_SDK_SWID, getSwid$IdentitySDK_release().get());
        sortedMapSortedMapOf.put(AUTH_KEY_PLATFORM, "android");
        sortedMapSortedMapOf.put(AUTH_KEY_SDK_VERSION, Identity.SDK_VERSION);
        sortedMapSortedMapOf.put(AUTH_KEY_TIMESTAMP, String.valueOf(System.currentTimeMillis()));
        Grant grantForStrategy = RegisteredDeviceHolderExtensionsKt.getGrantForStrategy(getDeviceHolder$IdentitySDK_release(), SiteConfigExtensionsKt.getDeviceRegistrationStrategy(getSiteConfigHolder$IdentitySDK_release().getSiteConfig()));
        if (grantForStrategy != null) {
            sortedMapSortedMapOf.put(AUTH_KEY_DEVICE_GRANT_ASSERTION, grantForStrategy.getAssertion());
            String deviceID = GrantExtensionsKt.getDeviceID(grantForStrategy);
            if (deviceID != null) {
                sortedMapSortedMapOf.put(AUTH_KEY_DEVICE_ID, deviceID);
            }
        }
        Gson gson$IdentitySDK_release = getGson$IdentitySDK_release();
        String json = gson$IdentitySDK_release == null ? gson$IdentitySDK_release.toJson(sortedMapSortedMapOf) : GsonInstrumentation.toJson(gson$IdentitySDK_release, sortedMapSortedMapOf);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String extractParameterFromLocationHeader(Map<String, String> headers, HeaderParametersKeys parameterName) {
        String str = headers.get(LOCATION_HEADER);
        if (str != null) {
            return extractParameterFromUrl(str, parameterName.getKey());
        }
        return null;
    }

    private final String extractParameterFromUrl(String url, String parameterName) {
        Object next;
        String strSubstringAfter$default;
        try {
            if (StringsKt.contains$default(url, URL_QUERY_DELIMITER, false, 2, (Object) null)) {
                Iterator it = StringsKt.split$default(StringsKt.substringAfter$default(url, URL_QUERY_DELIMITER, (String) null, 2, (Object) null), new String[]{URL_PARAM_DELIMITER}, false, 0, 6, (Object) null).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!StringsKt.startsWith$default((String) next, parameterName + URL_PARAM_SEPARATOR, false, 2, (Object) null));
                String str = (String) next;
                if (str != null && (strSubstringAfter$default = StringsKt.substringAfter$default(str, URL_PARAM_SEPARATOR, (String) null, 2, (Object) null)) != null) {
                    return URLDecoder.decode(strSubstringAfter$default, URL_ENCODING_UTF8);
                }
            }
            return null;
        } catch (Exception e) {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Failed to extract " + parameterName + " from URL: " + e.getMessage(), null, null, 12, null);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:17:0x0069  */
    /* JADX WARN: Code duplicated, block: B:19:0x0092 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0093  */
    /* JADX WARN: Code duplicated, block: B:23:0x009e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0093 -> B:21:0x0098). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object oidcEngine(com.disney.id.android.core.oidc.OIDCContext r20, java.util.List<? extends com.disney.id.android.core.oidc.OIDCStep> r21, com.disney.id.android.telemetry.TelemetryEventKey r22, kotlin.coroutines.Continuation<? super com.disney.id.android.core.oidc.OIDCResult> r23) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.core.oidc.IdentityOIDCHandler.oidcEngine(com.disney.id.android.core.oidc.OIDCContext, java.util.List, com.disney.id.android.telemetry.TelemetryEventKey, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:17:0x006b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0091 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0092  */
    /* JADX WARN: Code duplicated, block: B:23:0x0099  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0092 -> B:21:0x0093). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object oidcPartialEngine(com.disney.id.android.core.oidc.OIDCContext r20, java.util.List<? extends com.disney.id.android.core.oidc.OIDCStep> r21, com.disney.id.android.telemetry.TelemetryEventKey r22, kotlin.coroutines.Continuation<? super com.disney.id.android.core.oidc.IdentityOIDCHandler.OIDCPartialEngineResult> r23) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.core.oidc.IdentityOIDCHandler.oidcPartialEngine(com.disney.id.android.core.oidc.OIDCContext, java.util.List, com.disney.id.android.telemetry.TelemetryEventKey, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ConnectivityMonitor getConnectivityMonitor$IdentitySDK_release() {
        ConnectivityMonitor connectivityMonitor = this.connectivityMonitor;
        if (connectivityMonitor != null) {
            return connectivityMonitor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("connectivityMonitor");
        return null;
    }

    public final RegisteredDeviceHolder getDeviceHolder$IdentitySDK_release() {
        RegisteredDeviceHolder registeredDeviceHolder = this.deviceHolder;
        if (registeredDeviceHolder != null) {
            return registeredDeviceHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deviceHolder");
        return null;
    }

    public final OrchestrationGraphService getGraphService$IdentitySDK_release() {
        OrchestrationGraphService orchestrationGraphService = this.graphService;
        if (orchestrationGraphService != null) {
            return orchestrationGraphService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("graphService");
        return null;
    }

    public final Gson getGson$IdentitySDK_release() {
        Gson gson = this.gson;
        if (gson != null) {
            return gson;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gson");
        return null;
    }

    public final IdentityConfig getIdentityConfig$IdentitySDK_release() {
        IdentityConfig identityConfig = this.identityConfig;
        if (identityConfig != null) {
            return identityConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identityConfig");
        return null;
    }

    public final IdentityProviderService getIdentityProviderService$IdentitySDK_release() {
        IdentityProviderService identityProviderService = this.identityProviderService;
        if (identityProviderService != null) {
            return identityProviderService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identityProviderService");
        return null;
    }

    public final Provider<Session> getSession$IdentitySDK_release() {
        Provider<Session> provider = this.session;
        if (provider != null) {
            return provider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("session");
        return null;
    }

    public final SiteConfigHolder getSiteConfigHolder$IdentitySDK_release() {
        SiteConfigHolder siteConfigHolder = this.siteConfigHolder;
        if (siteConfigHolder != null) {
            return siteConfigHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("siteConfigHolder");
        return null;
    }

    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    public final SWID getSwid$IdentitySDK_release() {
        SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    public final Telemetry getTelemetry$IdentitySDK_release() {
        Telemetry telemetry = this.telemetry;
        if (telemetry != null) {
            return telemetry;
        }
        Intrinsics.throwUninitializedPropertyAccessException("telemetry");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.disney.id.android.core.oidc.OIDCHandler
    public Object login(String str, String str2, TelemetryEventKey telemetryEventKey, String str3, Map<String, Boolean> map, Continuation<? super OIDCResult> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        TelemetryEventKey telemetryEventKey2;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Starting simplified OIDC login flow", null, null, 12, null);
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey.getConversationId(), EventAction.LOG_OIDC_LOGIN, null, null, null, false, null, null, 252, null);
            Pair<String, String> pairGeneratePKCEPair = PKCEHelper.INSTANCE.generatePKCEPair();
            String str4 = (String) pairGeneratePKCEPair.component1();
            String str5 = (String) pairGeneratePKCEPair.component2();
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Generated PKCE parameters", null, null, 12, null);
            OIDCContext oIDCContext = new OIDCContext(new OIDCState.InitialLoginContext(str, str2, map, str4, str5, str3), OIDCState.Initial.INSTANCE);
            List<? extends OIDCStep> listListOf = CollectionsKt.listOf(new OIDCStep[]{new AuthorizeStep(), new LoginStep(), new MigrateTokenStep(), new FinishAuthorizeStep(), new TokenAuthCodeStep()});
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(telemetryEventKey);
            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(str3);
            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(map);
            anonymousClass1.L$5 = telemetryEventKeyStartEvent$default;
            anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(str4);
            anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(str5);
            anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(oIDCContext);
            anonymousClass1.label = 1;
            Object objOidcEngine = oidcEngine(oIDCContext, listListOf, telemetryEventKeyStartEvent$default, anonymousClass1);
            if (objOidcEngine == coroutine_suspended) {
                return coroutine_suspended;
            }
            telemetryEventKey2 = telemetryEventKeyStartEvent$default;
            obj = objOidcEngine;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            telemetryEventKey2 = (TelemetryEventKey) anonymousClass1.L$5;
            ResultKt.throwOnFailure(obj);
        }
        OIDCResult oIDCResult = (OIDCResult) obj;
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
        return oIDCResult;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.disney.id.android.core.oidc.OIDCHandler
    public Object loginPartial(String str, String str2, TelemetryEventKey telemetryEventKey, String str3, Map<String, Boolean> map, Continuation<? super OIDCPartialResult> continuation) throws NoWhenBranchMatchedException {
        C02171 c02171;
        TelemetryEventKey telemetryEventKeyStartEvent$default;
        String str4;
        if (continuation instanceof C02171) {
            c02171 = (C02171) continuation;
            int i = c02171.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02171.label = i - Integer.MIN_VALUE;
            } else {
                c02171 = new C02171(continuation);
            }
        } else {
            c02171 = new C02171(continuation);
        }
        Object objOidcPartialEngine = c02171.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02171.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objOidcPartialEngine);
            Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Starting partial OIDC login flow (steps 1-3)", null, null, 12, null);
            telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey.getConversationId(), EventAction.LOG_OIDC_LOGIN, null, null, null, false, null, null, 252, null);
            Pair<String, String> pairGeneratePKCEPair = PKCEHelper.INSTANCE.generatePKCEPair();
            String str5 = (String) pairGeneratePKCEPair.component1();
            String str6 = (String) pairGeneratePKCEPair.component2();
            OIDCContext oIDCContext = new OIDCContext(new OIDCState.InitialLoginContext(str, str2, map, str5, str6, str3), OIDCState.Initial.INSTANCE);
            List<? extends OIDCStep> listListOf = CollectionsKt.listOf(new OIDCStep[]{new AuthorizeStep(), new LoginStep(), new MigrateTokenStep()});
            c02171.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c02171.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            c02171.L$2 = SpillingKt.nullOutSpilledVariable(telemetryEventKey);
            c02171.L$3 = SpillingKt.nullOutSpilledVariable(str3);
            c02171.L$4 = SpillingKt.nullOutSpilledVariable(map);
            c02171.L$5 = telemetryEventKeyStartEvent$default;
            c02171.L$6 = str5;
            c02171.L$7 = SpillingKt.nullOutSpilledVariable(str6);
            c02171.L$8 = SpillingKt.nullOutSpilledVariable(oIDCContext);
            c02171.label = 1;
            objOidcPartialEngine = oidcPartialEngine(oIDCContext, listListOf, telemetryEventKeyStartEvent$default, c02171);
            if (objOidcPartialEngine == coroutine_suspended) {
                return coroutine_suspended;
            }
            str4 = str5;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str4 = (String) c02171.L$6;
            telemetryEventKeyStartEvent$default = (TelemetryEventKey) c02171.L$5;
            ResultKt.throwOnFailure(objOidcPartialEngine);
        }
        OIDCPartialEngineResult oIDCPartialEngineResult = (OIDCPartialEngineResult) objOidcPartialEngine;
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, null, false, null, 62, null);
        if (oIDCPartialEngineResult instanceof OIDCPartialEngineResult.Success) {
            OIDCState state = ((OIDCPartialEngineResult.Success) oIDCPartialEngineResult).getContext().getState();
            OIDCState.MigratedToken migratedToken = state instanceof OIDCState.MigratedToken ? (OIDCState.MigratedToken) state : null;
            return migratedToken == null ? new OIDCPartialResult(null, new InternalSDKError.Invalid("Unexpected state after MigrateTokenStep"), 1, null) : new OIDCPartialResult(new PendingOIDCCompletion(migratedToken.getInteractionToken(), migratedToken.getSsoIdToken(), str4, DEFAULT_REDIRECT_URI, migratedToken.getGuest()), null, 2, null);
        }
        if (oIDCPartialEngineResult instanceof OIDCPartialEngineResult.Failure) {
            return new OIDCPartialResult(null, ((OIDCPartialEngineResult.Failure) oIDCPartialEngineResult).getError(), 1, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x011a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0194  */
    /* JADX WARN: Code duplicated, block: B:31:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:33:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:36:0x021f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x021f -> B:17:0x0086). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.id.android.core.oidc.OIDCHandler
    public java.lang.Object performFinishAuthRequest(com.disney.id.android.core.oidc.PendingOIDCCompletion r30, com.disney.id.android.telemetry.TelemetryEventKey r31, kotlin.coroutines.Continuation<? super com.disney.id.android.core.oidc.FinishAuthRequestResult> r32) {
        /*
            Method dump skipped, instruction units count: 879
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.core.oidc.IdentityOIDCHandler.performFinishAuthRequest(com.disney.id.android.core.oidc.PendingOIDCCompletion, com.disney.id.android.telemetry.TelemetryEventKey, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // com.disney.id.android.core.oidc.OIDCHandler
    public Object performTokenExchange(String str, PendingOIDCCompletion pendingOIDCCompletion, TelemetryEventKey telemetryEventKey, Continuation<? super OIDCResult> continuation) throws NoWhenBranchMatchedException {
        C02211 c02211;
        IdentityOIDCHandler identityOIDCHandler;
        int i;
        TelemetryEventKey telemetryEventKey2;
        Object obj;
        PendingOIDCCompletion pendingOIDCCompletion2;
        if (continuation instanceof C02211) {
            c02211 = (C02211) continuation;
            int i2 = c02211.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02211.label = i2 - Integer.MIN_VALUE;
                identityOIDCHandler = this;
            } else {
                identityOIDCHandler = this;
                c02211 = identityOIDCHandler.new C02211(continuation);
            }
        } else {
            identityOIDCHandler = this;
            c02211 = identityOIDCHandler.new C02211(continuation);
        }
        C02211 c02212 = c02211;
        Object obj2 = c02212.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c02212.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            Stumper.i$default(identityOIDCHandler.getStumper$IdentitySDK_release(), TAG, "Performing /token exchange (step 5)", null, null, 12, null);
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identityOIDCHandler.getTelemetry$IdentitySDK_release(), telemetryEventKey != null ? telemetryEventKey.getConversationId() : null, EventAction.SERVICE_EXCHANGE_TOKEN, null, null, null, false, null, null, 252, null);
            IdentityProviderService identityProviderService$IdentitySDK_release = identityOIDCHandler.getIdentityProviderService$IdentitySDK_release();
            String transactionId = telemetryEventKeyStartEvent$default.getTransactionId();
            String conversationId = telemetryEventKeyStartEvent$default.getConversationId();
            String clientId = identityOIDCHandler.getIdentityConfig$IdentitySDK_release().getClientId();
            String codeVerifier = pendingOIDCCompletion.getCodeVerifier();
            String redirectUri = pendingOIDCCompletion.getRedirectUri();
            c02212.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c02212.L$1 = pendingOIDCCompletion;
            c02212.L$2 = SpillingKt.nullOutSpilledVariable(telemetryEventKey);
            c02212.L$3 = telemetryEventKeyStartEvent$default;
            c02212.label = 1;
            i = 1;
            Object tokenWithAuthCode$default = IdentityProviderService.getTokenWithAuthCode$default(identityProviderService$IdentitySDK_release, transactionId, conversationId, null, clientId, codeVerifier, GRANT_TYPE_AUTH_CODE, str, redirectUri, c02212, 4, null);
            if (tokenWithAuthCode$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            telemetryEventKey2 = telemetryEventKeyStartEvent$default;
            obj = tokenWithAuthCode$default;
            pendingOIDCCompletion2 = pendingOIDCCompletion;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TelemetryEventKey telemetryEventKey3 = (TelemetryEventKey) c02212.L$3;
            pendingOIDCCompletion2 = (PendingOIDCCompletion) c02212.L$1;
            ResultKt.throwOnFailure(obj2);
            telemetryEventKey2 = telemetryEventKey3;
            obj = obj2;
            i = 1;
        }
        NetworkResponse networkResponse = (NetworkResponse) obj;
        if (networkResponse instanceof NetworkResponse.Success) {
            NetworkResponse.Success success = (NetworkResponse.Success) networkResponse;
            String sessionData = TokenResponseExtensionsKt.getSessionData((TokenResponse) success.getBody(), identityOIDCHandler.getStumper$IdentitySDK_release(), identityOIDCHandler.getTelemetry$IdentitySDK_release(), telemetryEventKey2, TAG);
            Token token$default = TokenResponse.toToken$default((TokenResponse) success.getBody(), 0L, i, null);
            Stumper.d$default(identityOIDCHandler.getStumper$IdentitySDK_release(), TAG, "Successfully obtained token from /token exchange", null, null, 12, null);
            Telemetry.finishEvent$default(identityOIDCHandler.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
            return new OIDCResult(pendingOIDCCompletion2.getGuest(), token$default, sessionData, null, null, 24, null);
        }
        if (!(networkResponse instanceof NetworkResponse.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        InternalSDKError networkFailure = NetworkResponseKt.parseNetworkFailure((NetworkResponse.Failure) networkResponse, telemetryEventKey2, identityOIDCHandler.getTelemetry$IdentitySDK_release());
        Telemetry.finishEvent$default(identityOIDCHandler.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
        Stumper.e$default(identityOIDCHandler.getStumper$IdentitySDK_release(), TAG, "/token exchange failed: " + networkFailure.getCode(), null, null, 12, null);
        return new OIDCResult(null, null, null, null, networkFailure, 15, null);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:40:0x020a  */
    /* JADX WARN: Code duplicated, block: B:42:0x020f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0288  */
    /* JADX WARN: Code duplicated, block: B:49:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:51:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:53:0x0334  */
    /* JADX WARN: Code duplicated, block: B:54:0x0337  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v5, types: [int] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v2, types: [int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r36v6, types: [java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0337 -> B:17:0x00cb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.id.android.core.oidc.OIDCHandler
    public java.lang.Object redeemAuthenticatedOtp(java.lang.String r33, java.lang.String r34, java.lang.String r35, com.disney.id.android.core.configuration.IdentityOptions r36, com.disney.id.android.telemetry.TelemetryEventKey r37, kotlin.coroutines.Continuation<? super com.disney.id.android.core.oidc.OIDCResult> r38) {
        /*
            Method dump skipped, instruction units count: 1322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.core.oidc.IdentityOIDCHandler.redeemAuthenticatedOtp(java.lang.String, java.lang.String, java.lang.String, com.disney.id.android.core.configuration.IdentityOptions, com.disney.id.android.telemetry.TelemetryEventKey, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0224  */
    /* JADX WARN: Code duplicated, block: B:39:0x0232  */
    /* JADX WARN: Code duplicated, block: B:41:0x0237  */
    /* JADX WARN: Code duplicated, block: B:45:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:48:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:50:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:52:0x036f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0372  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v3, types: [int] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r38v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0372 -> B:54:0x038c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.id.android.core.oidc.OIDCHandler
    public java.lang.Object redeemSmsOtpForVerifyMobile(java.lang.String r34, java.lang.String r35, int r36, java.lang.String r37, com.disney.id.android.core.configuration.IdentityOptions r38, com.disney.id.android.telemetry.TelemetryEventKey r39, kotlin.coroutines.Continuation<? super com.disney.id.android.core.oidc.OIDCResult> r40) {
        /*
            Method dump skipped, instruction units count: 1507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.core.oidc.IdentityOIDCHandler.redeemSmsOtpForVerifyMobile(java.lang.String, java.lang.String, int, java.lang.String, com.disney.id.android.core.configuration.IdentityOptions, com.disney.id.android.telemetry.TelemetryEventKey, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0286  */
    /* JADX WARN: Code duplicated, block: B:38:0x0294  */
    /* JADX WARN: Code duplicated, block: B:39:0x0297  */
    /* JADX WARN: Code duplicated, block: B:43:0x0326  */
    /* JADX WARN: Code duplicated, block: B:46:0x0353  */
    /* JADX WARN: Code duplicated, block: B:48:0x0366  */
    /* JADX WARN: Code duplicated, block: B:50:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:51:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v9, types: [int] */
    /* JADX WARN: Type inference failed for: r12v11, types: [int] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x03ec -> B:19:0x014a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.id.android.core.oidc.OIDCHandler
    public java.lang.Object redeemUnauthenticatedOtp(java.lang.String r39, com.disney.id.android.uxproxy.PhoneInput r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, java.lang.String r44, com.disney.id.android.core.configuration.IdentityOptions r45, com.disney.id.android.telemetry.TelemetryEventKey r46, kotlin.coroutines.Continuation<? super com.disney.id.android.core.oidc.OIDCResult> r47) {
        /*
            Method dump skipped, instruction units count: 1773
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.core.oidc.IdentityOIDCHandler.redeemUnauthenticatedOtp(java.lang.String, com.disney.id.android.uxproxy.PhoneInput, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.disney.id.android.core.configuration.IdentityOptions, com.disney.id.android.telemetry.TelemetryEventKey, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x026f  */
    /* JADX WARN: Code duplicated, block: B:38:0x027d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0280  */
    /* JADX WARN: Code duplicated, block: B:43:0x030f  */
    /* JADX WARN: Code duplicated, block: B:46:0x033a  */
    /* JADX WARN: Code duplicated, block: B:48:0x034d  */
    /* JADX WARN: Code duplicated, block: B:50:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:51:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x03d3 -> B:19:0x0144). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.id.android.core.oidc.OIDCHandler
    public java.lang.Object redeemUnauthenticatedOtpPartial(java.lang.String r37, com.disney.id.android.uxproxy.PhoneInput r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, java.lang.String r42, com.disney.id.android.core.configuration.IdentityOptions r43, com.disney.id.android.telemetry.TelemetryEventKey r44, kotlin.coroutines.Continuation<? super com.disney.id.android.core.oidc.OIDCPartialResult> r45) {
        /*
            Method dump skipped, instruction units count: 1796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.core.oidc.IdentityOIDCHandler.redeemUnauthenticatedOtpPartial(java.lang.String, com.disney.id.android.uxproxy.PhoneInput, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.disney.id.android.core.configuration.IdentityOptions, com.disney.id.android.telemetry.TelemetryEventKey, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.disney.id.android.core.oidc.OIDCHandler
    public Object register(String str, String str2, TelemetryEventKey telemetryEventKey, List<String> list, List<RegisterMarketingInput> list2, String str3, RegisterProfileInput registerProfileInput, boolean z, RegisterMetadataInput registerMetadataInput, Continuation<? super OIDCResult> continuation) throws NoWhenBranchMatchedException {
        C02261 c02261;
        TelemetryEventKey telemetryEventKey2;
        if (continuation instanceof C02261) {
            c02261 = (C02261) continuation;
            int i = c02261.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02261.label = i - Integer.MIN_VALUE;
            } else {
                c02261 = new C02261(continuation);
            }
        } else {
            c02261 = new C02261(continuation);
        }
        Object obj = c02261.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02261.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Starting simplified OIDC register flow", null, null, 12, null);
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey.getConversationId(), EventAction.LOG_OIDC_REGISTER, null, null, null, false, null, null, 252, null);
            Pair<String, String> pairGeneratePKCEPair = PKCEHelper.INSTANCE.generatePKCEPair();
            String str4 = (String) pairGeneratePKCEPair.component1();
            String str5 = (String) pairGeneratePKCEPair.component2();
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Generated PKCE parameters", null, null, 12, null);
            OIDCContext oIDCContext = new OIDCContext(new OIDCState.InitialRegisterContext(str, str2, str4, str5, list, list2, str3, registerProfileInput, z, registerMetadataInput), OIDCState.Initial.INSTANCE);
            List<? extends OIDCStep> listListOf = CollectionsKt.listOf(new OIDCStep[]{new AuthorizeStep(), new RegisterStep(), new MigrateTokenStep(), new FinishAuthorizeStep(), new TokenAuthCodeStep()});
            c02261.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c02261.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            c02261.L$2 = SpillingKt.nullOutSpilledVariable(telemetryEventKey);
            c02261.L$3 = SpillingKt.nullOutSpilledVariable(list);
            c02261.L$4 = SpillingKt.nullOutSpilledVariable(list2);
            c02261.L$5 = SpillingKt.nullOutSpilledVariable(str3);
            c02261.L$6 = SpillingKt.nullOutSpilledVariable(registerProfileInput);
            c02261.L$7 = SpillingKt.nullOutSpilledVariable(registerMetadataInput);
            c02261.L$8 = telemetryEventKeyStartEvent$default;
            c02261.L$9 = SpillingKt.nullOutSpilledVariable(str4);
            c02261.L$10 = SpillingKt.nullOutSpilledVariable(str5);
            c02261.L$11 = SpillingKt.nullOutSpilledVariable(oIDCContext);
            c02261.Z$0 = z;
            c02261.label = 1;
            Object objOidcEngine = oidcEngine(oIDCContext, listListOf, telemetryEventKeyStartEvent$default, c02261);
            if (objOidcEngine == coroutine_suspended) {
                return coroutine_suspended;
            }
            telemetryEventKey2 = telemetryEventKeyStartEvent$default;
            obj = objOidcEngine;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            telemetryEventKey2 = (TelemetryEventKey) c02261.L$8;
            ResultKt.throwOnFailure(obj);
        }
        OIDCResult oIDCResult = (OIDCResult) obj;
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
        return oIDCResult;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.disney.id.android.core.oidc.OIDCHandler
    public Object registerPartial(String str, String str2, TelemetryEventKey telemetryEventKey, List<String> list, List<RegisterMarketingInput> list2, String str3, Continuation<? super OIDCPartialResult> continuation) throws NoWhenBranchMatchedException {
        C02271 c02271;
        TelemetryEventKey telemetryEventKeyStartEvent$default;
        String str4;
        if (continuation instanceof C02271) {
            c02271 = (C02271) continuation;
            int i = c02271.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02271.label = i - Integer.MIN_VALUE;
            } else {
                c02271 = new C02271(continuation);
            }
        } else {
            c02271 = new C02271(continuation);
        }
        Object objOidcPartialEngine = c02271.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02271.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objOidcPartialEngine);
            Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Starting partial OIDC register flow (steps 1-3)", null, null, 12, null);
            telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey.getConversationId(), EventAction.LOG_OIDC_REGISTER, null, null, null, false, null, null, 252, null);
            Pair<String, String> pairGeneratePKCEPair = PKCEHelper.INSTANCE.generatePKCEPair();
            String str5 = (String) pairGeneratePKCEPair.component1();
            String str6 = (String) pairGeneratePKCEPair.component2();
            OIDCContext oIDCContext = new OIDCContext(new OIDCState.InitialRegisterContext(str, str2, str5, str6, list, list2, str3, null, true, null, 640, null), OIDCState.Initial.INSTANCE);
            List<? extends OIDCStep> listListOf = CollectionsKt.listOf(new OIDCStep[]{new AuthorizeStep(), new RegisterStep(), new MigrateTokenStep()});
            c02271.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c02271.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            c02271.L$2 = SpillingKt.nullOutSpilledVariable(telemetryEventKey);
            c02271.L$3 = SpillingKt.nullOutSpilledVariable(list);
            c02271.L$4 = SpillingKt.nullOutSpilledVariable(list2);
            c02271.L$5 = SpillingKt.nullOutSpilledVariable(str3);
            c02271.L$6 = telemetryEventKeyStartEvent$default;
            c02271.L$7 = str5;
            c02271.L$8 = SpillingKt.nullOutSpilledVariable(str6);
            c02271.L$9 = SpillingKt.nullOutSpilledVariable(oIDCContext);
            c02271.label = 1;
            objOidcPartialEngine = oidcPartialEngine(oIDCContext, listListOf, telemetryEventKeyStartEvent$default, c02271);
            if (objOidcPartialEngine == coroutine_suspended) {
                return coroutine_suspended;
            }
            str4 = str5;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str4 = (String) c02271.L$7;
            telemetryEventKeyStartEvent$default = (TelemetryEventKey) c02271.L$6;
            ResultKt.throwOnFailure(objOidcPartialEngine);
        }
        OIDCPartialEngineResult oIDCPartialEngineResult = (OIDCPartialEngineResult) objOidcPartialEngine;
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, null, false, null, 62, null);
        if (oIDCPartialEngineResult instanceof OIDCPartialEngineResult.Success) {
            OIDCState state = ((OIDCPartialEngineResult.Success) oIDCPartialEngineResult).getContext().getState();
            OIDCState.MigratedToken migratedToken = state instanceof OIDCState.MigratedToken ? (OIDCState.MigratedToken) state : null;
            return migratedToken == null ? new OIDCPartialResult(null, new InternalSDKError.Invalid("Unexpected state after MigrateTokenStep"), 1, null) : new OIDCPartialResult(new PendingOIDCCompletion(migratedToken.getInteractionToken(), migratedToken.getSsoIdToken(), str4, DEFAULT_REDIRECT_URI, migratedToken.getGuest()), null, 2, null);
        }
        if (oIDCPartialEngineResult instanceof OIDCPartialEngineResult.Failure) {
            return new OIDCPartialResult(null, ((OIDCPartialEngineResult.Failure) oIDCPartialEngineResult).getError(), 1, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ <T> T safeCastState(Object state, TelemetryEventKey telemetryEventKey) {
        Intrinsics.reifiedOperationMarker(2, "T");
        if (state == 0) {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "OIDCState casting error", null, null, 12, null);
            if (telemetryEventKey != null) {
                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(castToState)", null, null, 48, null);
            }
        }
        return state;
    }

    public final void setConnectivityMonitor$IdentitySDK_release(ConnectivityMonitor connectivityMonitor) {
        Intrinsics.checkNotNullParameter(connectivityMonitor, "<set-?>");
        this.connectivityMonitor = connectivityMonitor;
    }

    public final void setDeviceHolder$IdentitySDK_release(RegisteredDeviceHolder registeredDeviceHolder) {
        Intrinsics.checkNotNullParameter(registeredDeviceHolder, "<set-?>");
        this.deviceHolder = registeredDeviceHolder;
    }

    public final void setGraphService$IdentitySDK_release(OrchestrationGraphService orchestrationGraphService) {
        Intrinsics.checkNotNullParameter(orchestrationGraphService, "<set-?>");
        this.graphService = orchestrationGraphService;
    }

    public final void setGson$IdentitySDK_release(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "<set-?>");
        this.gson = gson;
    }

    public final void setIdentityConfig$IdentitySDK_release(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<set-?>");
        this.identityConfig = identityConfig;
    }

    public final void setIdentityProviderService$IdentitySDK_release(IdentityProviderService identityProviderService) {
        Intrinsics.checkNotNullParameter(identityProviderService, "<set-?>");
        this.identityProviderService = identityProviderService;
    }

    public final void setSession$IdentitySDK_release(Provider<Session> provider) {
        Intrinsics.checkNotNullParameter(provider, "<set-?>");
        this.session = provider;
    }

    public final void setSiteConfigHolder$IdentitySDK_release(SiteConfigHolder siteConfigHolder) {
        Intrinsics.checkNotNullParameter(siteConfigHolder, "<set-?>");
        this.siteConfigHolder = siteConfigHolder;
    }

    public final void setStumper$IdentitySDK_release(Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    public final void setSwid$IdentitySDK_release(SWID swid) {
        Intrinsics.checkNotNullParameter(swid, "<set-?>");
        this.swid = swid;
    }

    public final void setTelemetry$IdentitySDK_release(Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(telemetry, "<set-?>");
        this.telemetry = telemetry;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x022a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0238  */
    /* JADX WARN: Code duplicated, block: B:54:0x023d  */
    /* JADX WARN: Code duplicated, block: B:57:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:58:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:61:0x02da  */
    /* JADX WARN: Code duplicated, block: B:63:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:65:0x035c  */
    /* JADX WARN: Code duplicated, block: B:66:0x035f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v7, types: [int] */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r6v12, types: [int] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x035f -> B:17:0x00c3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.id.android.core.oidc.OIDCHandler
    public java.lang.Object updatePassword(java.lang.String r34, java.lang.String r35, com.disney.id.android.core.configuration.IdentityOptions r36, com.disney.id.android.telemetry.TelemetryEventKey r37, kotlin.coroutines.Continuation<? super com.disney.id.android.core.oidc.OIDCResult> r38) {
        /*
            Method dump skipped, instruction units count: 1505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.core.oidc.IdentityOIDCHandler.updatePassword(java.lang.String, java.lang.String, com.disney.id.android.core.configuration.IdentityOptions, com.disney.id.android.telemetry.TelemetryEventKey, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
