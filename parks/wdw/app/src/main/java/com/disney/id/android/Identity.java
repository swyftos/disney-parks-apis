package com.disney.id.android;

import a0.d1;
import android.content.Context;
import android.content.Intent;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.BridgeResult;
import com.disney.id.android.bridge.FlowResult;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.bridge.IdentityBridgeKt;
import com.disney.id.android.core.biometrics.BiometricBypassResult;
import com.disney.id.android.core.biometrics.BiometricSignInRoute;
import com.disney.id.android.core.biometrics.IdentityBiometricSupport;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.core.configuration.PlatformExperience;
import com.disney.id.android.core.consenttoken.ConsentToken;
import com.disney.id.android.core.deviceregistration.DeviceRegistrationHandler;
import com.disney.id.android.core.deviceregistration.RegisteredDevice;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.LogLevel;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.oidc.OIDCHandler;
import com.disney.id.android.core.recaptcha.RecaptchaProvider;
import com.disney.id.android.core.recovery.RecoveryHandler;
import com.disney.id.android.core.scalp.SiteConfigController;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.scalp.SiteConfigResult;
import com.disney.id.android.core.session.SessionProviderHolder;
import com.disney.id.android.core.state.IdentityEvent;
import com.disney.id.android.core.state.IdentityState;
import com.disney.id.android.core.token.TokenHolder;
import com.disney.id.android.core.user.User;
import com.disney.id.android.core.utilities.GsonUtils;
import com.disney.id.android.core.utilities.IntegerExtensionsKt;
import com.disney.id.android.core.utilities.ServerTimeHolder;
import com.disney.id.android.dependencyinjection.DIComponent;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.error.GraphErrorCodeKt;
import com.disney.id.android.error.IdentitySDKError;
import com.disney.id.android.error.IdentitySDKErrorCode;
import com.disney.id.android.error.IdentitySDKErrorDetails;
import com.disney.id.android.error.InternalSDKError;
import com.disney.id.android.error.InternalSDKErrorKt;
import com.disney.id.android.error.ProfileFieldError;
import com.disney.id.android.error.ProfileFieldErrorKt;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.extensions.EditableProfileFieldExtensionsKt;
import com.disney.id.android.extensions.SetEditableProfileFieldExtensionsKt;
import com.disney.id.android.extensions.SiteConfigExtensionsKt;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.lightbox.WebToNativeBridgeBase;
import com.disney.id.android.model.CheckAuthorizationResponse;
import com.disney.id.android.model.DSLResponse;
import com.disney.id.android.model.Detail;
import com.disney.id.android.model.EditableProfileField;
import com.disney.id.android.model.EditableProfileFieldsResult;
import com.disney.id.android.model.Grant;
import com.disney.id.android.model.GuestResult;
import com.disney.id.android.model.InlineNewsletterDetail;
import com.disney.id.android.model.LegalDisclosure;
import com.disney.id.android.model.MagicLink;
import com.disney.id.android.model.MagicLinkClaim;
import com.disney.id.android.model.MagicLinkReason;
import com.disney.id.android.model.MarketingStatus;
import com.disney.id.android.model.MobilePhoneNumber;
import com.disney.id.android.model.NewsletterCampaign;
import com.disney.id.android.model.SIResult;
import com.disney.id.android.model.SiteConfig;
import com.disney.id.android.model.StreamingTokenKt;
import com.disney.id.android.model.UpdateGuestRequest;
import com.disney.id.android.network.OrchestrationResponse;
import com.disney.id.android.session.ConsentTokenResult;
import com.disney.id.android.session.GenerateMagicLinkResult;
import com.disney.id.android.session.IdentitySession;
import com.disney.id.android.session.MarketingResult;
import com.disney.id.android.session.ServiceGuestResult;
import com.disney.id.android.session.ServiceUserResult;
import com.disney.id.android.session.TokenResult;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.streaminginterface.IdentityTokenProvider;
import com.disney.id.android.streaminginterface.TokenLookupResult;
import com.disney.id.android.telemetry.EventAction;
import com.disney.id.android.telemetry.IdentityTelemetry;
import com.disney.id.android.telemetry.LogoutReason;
import com.disney.id.android.telemetry.LogoutSource;
import com.disney.id.android.telemetry.LogoutTelemetryKt;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.telemetry.TelemetryHolder;
import com.disney.id.android.telemetry.TelemetryTag;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.ui.IdentityActivity;
import com.disney.id.android.uxproxy.DSLProvider;
import com.disney.id.android.uxproxy.LaunchDSLFlow;
import com.disney.id.android.uxproxy.ProxyFlowControl;
import com.disney.id.android.uxproxy.ServiceDSLResult;
import com.disney.id.android.uxproxy.UXProxy;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Type;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.c0;
import po0.d0;
import po0.h0;
import po0.j0;
import po0.k;
import po0.s0;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000ò\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 Ò\u00022\u00020\u0001:\u0002Ò\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ_\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\b2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00152\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aj\u0004\u0018\u0001`\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010 \u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b \u0010!JX\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000(\"\u0006\b\u0000\u0010\"\u0018\u00012\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\b\b\u0002\u0010'\u001a\u00020\u0016H\u0082H¢\u0006\u0004\b)\u0010*J\u001f\u0010.\u001a\u00020\r2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010/J%\u00101\u001a\u0002002\b\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b1\u00102J2\u00105\u001a\u00020+2\u0006\u00104\u001a\u0002032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010&\u001a\u0004\u0018\u00010%H\u0082@¢\u0006\u0004\b5\u00106J#\u00109\u001a\u0002002\u0006\u00108\u001a\u0002072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b9\u0010:J%\u0010=\u001a\u0004\u0018\u00010<2\u0006\u0010;\u001a\u00020\u00122\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b=\u0010>J.\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000(\"\u0006\b\u0000\u0010\"\u0018\u00012\u0006\u0010?\u001a\u00020+2\u0006\u0010-\u001a\u00020\bH\u0082\b¢\u0006\u0004\b@\u0010AJ,\u0010D\u001a\b\u0012\u0004\u0012\u00020C0(2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010B\u001a\u000200H\u0082@¢\u0006\u0004\bD\u0010EJ*\u0010F\u001a\b\u0012\u0004\u0012\u00020C0(2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010B\u001a\u000200H\u0082@¢\u0006\u0004\bF\u0010EJ2\u0010I\u001a\b\u0012\u0004\u0012\u00020H0(2\u0006\u0010G\u001a\u0002002\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0082@¢\u0006\u0004\bI\u0010JJ\u0019\u0010K\u001a\u00020<2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\bK\u0010LJ0\u0010N\u001a\b\u0012\u0004\u0012\u00020M0(2\u0006\u0010G\u001a\u0002002\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\bN\u0010OJ'\u0010R\u001a\u0012\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010Q\u0018\u00010\u00152\u0006\u0010P\u001a\u00020\u0016H\u0002¢\u0006\u0004\bR\u0010SJ>\u0010U\u001a\b\u0012\u0004\u0012\u00020H0(2\u0014\u0010T\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010Q0\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\bU\u0010VJ+\u0010\\\u001a\u0002002\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020X0W2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0WH\u0002¢\u0006\u0004\b\\\u0010]J;\u0010`\u001a\b\u0012\u0004\u0012\u00020_0W2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0W2\u0006\u0010^\u001a\u0002002\u000e\u0010Y\u001a\n\u0012\u0004\u0012\u00020X\u0018\u00010WH\u0002¢\u0006\u0004\b`\u0010aJ'\u0010c\u001a\u0002002\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020X0W2\b\u0010b\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\bc\u0010dJ)\u0010j\u001a\u00020i2\u0006\u0010f\u001a\u00020e2\u0006\u0010g\u001a\u00020\u00162\b\u0010h\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\bj\u0010kJ\u000f\u0010l\u001a\u000200H\u0002¢\u0006\u0004\bl\u0010mJ\r\u0010n\u001a\u00020\u0016¢\u0006\u0004\bn\u0010oJ\r\u0010p\u001a\u000200¢\u0006\u0004\bp\u0010mJ\u001c\u0010q\u001a\u00020\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0004\bq\u0010rJ6\u0010t\u001a\b\u0012\u0004\u0012\u00020s0(2\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%H\u0086@¢\u0006\u0004\bt\u0010uJ6\u0010v\u001a\b\u0012\u0004\u0012\u00020s0(2\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%H\u0086@¢\u0006\u0004\bv\u0010uJ2\u0010y\u001a\b\u0012\u0004\u0012\u00020x0(2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010w\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0004\by\u0010zJ*\u0010{\u001a\b\u0012\u0004\u0012\u00020s0(2\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0004\b{\u0010|J*\u0010}\u001a\b\u0012\u0004\u0012\u00020s0(2\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0004\b}\u0010|J,\u0010~\u001a\b\u0012\u0004\u0012\u00020C0(2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010B\u001a\u000200H\u0087@¢\u0006\u0004\b~\u0010EJ-\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020H0(2\b\b\u0002\u0010G\u001a\u0002002\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0005\b\u007f\u0010\u0080\u0001J0\u0010\u0082\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010(2\b\b\u0002\u0010G\u001a\u0002002\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0006\b\u0082\u0001\u0010\u0080\u0001J/\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020M0(2\b\b\u0002\u0010G\u001a\u0002002\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0006\b\u0083\u0001\u0010\u0080\u0001J4\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020H0(2\r\u0010T\u001a\t\u0012\u0005\u0012\u00030\u0084\u00010W2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J9\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020H0(2\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020Q0\u00152\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0006\b\u0085\u0001\u0010\u0087\u0001J-\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020H0(2\u0006\u0010P\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0006\b\u0085\u0001\u0010\u0088\u0001J%\u0010\u008a\u0001\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010(2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0005\b\u008a\u0001\u0010rJA\u0010\u008f\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010(2\u0007\u0010\u008b\u0001\u001a\u00020\u00162\u0010\b\u0002\u0010\u008d\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010W2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001JB\u0010\u008f\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010(2\b\u0010\u008b\u0001\u001a\u00030\u0091\u00012\u0010\b\u0002\u0010\u008d\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010W2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0006\b\u008f\u0001\u0010\u0092\u0001J.\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020e0(2\u0007\u0010\u0093\u0001\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0006\b\u0094\u0001\u0010\u0088\u0001J.\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020H0(2\u0007\u0010\u0095\u0001\u001a\u00020e2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u001b\u0010\u009a\u0001\u001a\n\u0012\u0005\u0012\u00030\u0099\u00010\u0098\u0001H\u0096@¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001b\u0010\u009d\u0001\u001a\n\u0012\u0005\u0012\u00030\u009c\u00010\u0098\u0001H\u0096@¢\u0006\u0006\b\u009d\u0001\u0010\u009b\u0001J\u001b\u0010\u009e\u0001\u001a\n\u0012\u0005\u0012\u00030\u009c\u00010\u0098\u0001H\u0096@¢\u0006\u0006\b\u009e\u0001\u0010\u009b\u0001J\u001a\u0010\u009f\u0001\u001a\t\u0012\u0004\u0012\u00020\r0\u0098\u0001H\u0096@¢\u0006\u0006\b\u009f\u0001\u0010\u009b\u0001J2\u0010¢\u0001\u001a\t\u0012\u0004\u0012\u00020\r0\u0098\u00012\n\u0010 \u0001\u001a\u0005\u0018\u00010\u0099\u00012\n\u0010¡\u0001\u001a\u0005\u0018\u00010\u009c\u0001H\u0096@¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u001b\u0010¤\u0001\u001a\n\u0012\u0005\u0012\u00030\u009c\u00010\u0098\u0001H\u0096@¢\u0006\u0006\b¤\u0001\u0010\u009b\u0001J&\u0010¥\u0001\u001a\t\u0012\u0004\u0012\u00020\r0\u0098\u00012\n\u0010¡\u0001\u001a\u0005\u0018\u00010\u009c\u0001H\u0096@¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u001f\u0010©\u0001\u001a\u0002002\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\bH\u0080@¢\u0006\u0006\b§\u0001\u0010¨\u0001R*\u0010«\u0001\u001a\u00030ª\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b«\u0001\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001\"\u0006\b¯\u0001\u0010°\u0001R*\u0010²\u0001\u001a\u00030±\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b²\u0001\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R*\u0010¹\u0001\u001a\u00030¸\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0006\b½\u0001\u0010¾\u0001R*\u0010À\u0001\u001a\u00030¿\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÀ\u0001\u0010Á\u0001\u001a\u0006\bÂ\u0001\u0010Ã\u0001\"\u0006\bÄ\u0001\u0010Å\u0001R*\u0010Ç\u0001\u001a\u00030Æ\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÇ\u0001\u0010È\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0006\bË\u0001\u0010Ì\u0001R)\u0010Í\u0001\u001a\u00020\u00068\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÍ\u0001\u0010Î\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001\"\u0006\bÑ\u0001\u0010Ò\u0001R*\u0010Ô\u0001\u001a\u00030Ó\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÔ\u0001\u0010Õ\u0001\u001a\u0006\bÖ\u0001\u0010×\u0001\"\u0006\bØ\u0001\u0010Ù\u0001R*\u0010Û\u0001\u001a\u00030Ú\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÛ\u0001\u0010Ü\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001\"\u0006\bß\u0001\u0010à\u0001R*\u0010â\u0001\u001a\u00030á\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bâ\u0001\u0010ã\u0001\u001a\u0006\bä\u0001\u0010å\u0001\"\u0006\bæ\u0001\u0010ç\u0001R*\u0010é\u0001\u001a\u00030è\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bé\u0001\u0010ê\u0001\u001a\u0006\bë\u0001\u0010ì\u0001\"\u0006\bí\u0001\u0010î\u0001R*\u0010ð\u0001\u001a\u00030ï\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bð\u0001\u0010ñ\u0001\u001a\u0006\bò\u0001\u0010ó\u0001\"\u0006\bô\u0001\u0010õ\u0001R*\u0010÷\u0001\u001a\u00030ö\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b÷\u0001\u0010ø\u0001\u001a\u0006\bù\u0001\u0010ú\u0001\"\u0006\bû\u0001\u0010ü\u0001R1\u0010þ\u0001\u001a\u00030ý\u00018\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\bþ\u0001\u0010ÿ\u0001\u0012\u0005\b\u0084\u0002\u0010\u000f\u001a\u0006\b\u0080\u0002\u0010\u0081\u0002\"\u0006\b\u0082\u0002\u0010\u0083\u0002R1\u0010\u0085\u0002\u001a\u00030ý\u00018\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\b\u0085\u0002\u0010ÿ\u0001\u0012\u0005\b\u0088\u0002\u0010\u000f\u001a\u0006\b\u0086\u0002\u0010\u0081\u0002\"\u0006\b\u0087\u0002\u0010\u0083\u0002R*\u0010\u008a\u0002\u001a\u00030\u0089\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u008a\u0002\u0010\u008b\u0002\u001a\u0006\b\u008c\u0002\u0010\u008d\u0002\"\u0006\b\u008e\u0002\u0010\u008f\u0002R*\u0010\u0091\u0002\u001a\u00030\u0090\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0091\u0002\u0010\u0092\u0002\u001a\u0006\b\u0093\u0002\u0010\u0094\u0002\"\u0006\b\u0095\u0002\u0010\u0096\u0002R*\u0010\u0098\u0002\u001a\u00030\u0097\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0098\u0002\u0010\u0099\u0002\u001a\u0006\b\u009a\u0002\u0010\u009b\u0002\"\u0006\b\u009c\u0002\u0010\u009d\u0002R*\u0010\u009f\u0002\u001a\u00030\u009e\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u009f\u0002\u0010 \u0002\u001a\u0006\b¡\u0002\u0010¢\u0002\"\u0006\b£\u0002\u0010¤\u0002R*\u0010¦\u0002\u001a\u00030¥\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b¦\u0002\u0010§\u0002\u001a\u0006\b¨\u0002\u0010©\u0002\"\u0006\bª\u0002\u0010«\u0002R*\u0010\u00ad\u0002\u001a\u00030¬\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u00ad\u0002\u0010®\u0002\u001a\u0006\b¯\u0002\u0010°\u0002\"\u0006\b±\u0002\u0010²\u0002R*\u0010´\u0002\u001a\u00030³\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b´\u0002\u0010µ\u0002\u001a\u0006\b¶\u0002\u0010·\u0002\"\u0006\b¸\u0002\u0010¹\u0002R \u0010»\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00180º\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0002\u0010¼\u0002R!\u0010¾\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010½\u00020º\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0002\u0010¼\u0002R1\u0010Á\u0002\u001a\n\u0012\u0005\u0012\u00030À\u00020¿\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÁ\u0002\u0010Â\u0002\u001a\u0006\bÃ\u0002\u0010Ä\u0002\"\u0006\bÅ\u0002\u0010Æ\u0002R\u001c\u0010Ë\u0002\u001a\n\u0012\u0005\u0012\u00030È\u00020Ç\u00028F¢\u0006\b\u001a\u0006\bÉ\u0002\u0010Ê\u0002R.\u0010Ñ\u0002\u001a\u0004\u0018\u00010\u00182\t\u0010Ì\u0002\u001a\u0004\u0018\u00010\u00188F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÍ\u0002\u0010Î\u0002\"\u0006\bÏ\u0002\u0010Ð\u0002¨\u0006Ó\u0002"}, d2 = {"Lcom/disney/id/android/Identity;", "Lcom/disney/id/android/TokenProvider;", "Lcom/disney/id/android/dependencyinjection/DIComponent;", "diComponent", "<init>", "(Lcom/disney/id/android/dependencyinjection/DIComponent;)V", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "telemetryEventKey", "Lcom/disney/id/android/InitializationResult;", "getConfigAndLoadGuest", "(Lkotlinx/coroutines/p0;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C4Constants.LogDomain.DEFAULT, "close", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/id/android/IdentityPage;", LightboxActivity.PAGE_EXTRA, "apiEventKey", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "queryParameters", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "identityOptions", "Lcom/disney/id/android/network/OrchestrationResponse;", "Lcom/disney/id/android/model/CheckAuthorizationResponse;", "Lcom/disney/id/android/model/PpuResponseData;", "ppuData", "launchIdentity", "(Landroid/content/Context;Lcom/disney/id/android/IdentityPage;Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/util/Map;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/network/OrchestrationResponse;)V", "buildPageUrl", "(Lcom/disney/id/android/IdentityPage;Ljava/util/Map;)Ljava/lang/String;", "T", "Lcom/disney/id/android/telemetry/EventAction;", "apiActionName", "Lcom/disney/id/android/uxproxy/UXProxy;", "uxProxy", "errorLogMsg", "Lcom/disney/id/android/APIResult;", "launchInnerFlow", "(Landroid/content/Context;Lcom/disney/id/android/IdentityPage;Lcom/disney/id/android/telemetry/EventAction;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/uxproxy/UXProxy;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/bridge/FlowResult;", UXProxyConstants.Telemetry.RESULT_KEY, "eventKey", "recordPageResultAfterBiometricCredentials", "(Lcom/disney/id/android/bridge/FlowResult;Lcom/disney/id/android/telemetry/TelemetryEventKey;)V", C4Constants.LogDomain.DEFAULT, "shouldUseUXProxy", "(Lcom/disney/id/android/uxproxy/UXProxy;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "Lcom/disney/id/android/uxproxy/LaunchDSLFlow;", "dslFlowType", "beginUXProxyFlow", "(Lcom/disney/id/android/uxproxy/LaunchDSLFlow;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/uxproxy/UXProxy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/core/biometrics/BiometricSignInRoute;", "route", "shouldAttemptBypassAuthUI", "(Lcom/disney/id/android/core/biometrics/BiometricSignInRoute;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", UXProxyConstants.Telemetry.FLOW_KEY, "Lcom/disney/id/android/error/IdentitySDKError;", "checkLoginState", "(Lcom/disney/id/android/IdentityPage;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Lcom/disney/id/android/error/IdentitySDKError;", "flowResult", "handleFlowResult", "(Lcom/disney/id/android/bridge/FlowResult;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Lcom/disney/id/android/APIResult;", "serverUpdate", "Lcom/disney/id/android/core/token/Token;", "identityGetToken", "(Lcom/disney/id/android/core/configuration/IdentityOptions;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "streamingInterfaceGetToken", "forceRefresh", "Lcom/disney/id/android/core/guest/Guest;", "getGuestInternal", "(ZLcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createAndLogMissingGuestError", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;)Lcom/disney/id/android/error/IdentitySDKError;", "Lcom/disney/id/android/model/EditableProfileFieldsResult;", "getEditableProfileFieldsInternal", "(ZLcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "json", C4Constants.LogDomain.DEFAULT, "parseEditableProfileFieldsJson", "(Ljava/lang/String;)Ljava/util/Map;", "fields", "setEditableProfileFieldsInternal", "(Ljava/util/Map;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/core/guest/Marketing;", "guestMarketingArray", "Lcom/disney/id/android/model/NewsletterCampaign;", "newslettersList", "isAllOptedIn", "(Ljava/util/List;Ljava/util/List;)Z", UXProxyConstants.Telemetry.LOGGED_IN_KEY, "Lcom/disney/id/android/model/Detail;", "getDetails", "(Ljava/util/List;ZLjava/util/List;)Ljava/util/List;", "newsletterName", "isOptedIn", "(Ljava/util/List;Ljava/lang/String;)Z", "Lcom/disney/id/android/model/InlineNewsletterDetail;", "newsletter", "eTag", "options", "Lcom/disney/id/android/model/UpdateGuestRequest;", "getGuestUpdateBody", "(Lcom/disney/id/android/model/InlineNewsletterDetail;Ljava/lang/String;Lcom/disney/id/android/core/configuration/IdentityOptions;)Lcom/disney/id/android/model/UpdateGuestRequest;", "canDegradeGracefully", "()Z", "getSWID", "()Ljava/lang/String;", "isLoggedIn", WebToNativeBridgeBase.LIGHTBOX_EVENT_LOGOUT, "(Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/model/GuestResult;", "launchIdentityFlow", "(Landroid/content/Context;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/uxproxy/UXProxy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchProfile", "promotionId", "Lcom/disney/id/android/model/NewslettersResult;", "launchNewsletters", "(Landroid/content/Context;Ljava/lang/String;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchReauth", "(Landroid/content/Context;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchEmailVerification", "getToken", "getGuest", "(ZLcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/model/MobilePhoneNumber;", "getMobilePhoneNumber", "getEditableProfileFields", "Lcom/disney/id/android/model/EditableProfileField;", "setEditableProfileFields", "(Ljava/util/List;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/util/Map;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/core/consenttoken/ConsentToken;", "getConsentToken", UXProxyConstants.Telemetry.REASON_KEY, "Lcom/disney/id/android/model/MagicLinkClaim;", "additionalClaims", "Lcom/disney/id/android/model/MagicLink;", "generateMagicLink", "(Ljava/lang/String;Ljava/util/List;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/model/MagicLinkReason;", "(Lcom/disney/id/android/model/MagicLinkReason;Ljava/util/List;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "campaignId", "getInlineNewsletters", "newsletterDetails", "setInlineNewsletters", "(Lcom/disney/id/android/model/InlineNewsletterDetail;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/model/SIResult;", "Lcom/disney/id/android/model/Grant;", "getGrant", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/model/Token;", "getProviderToken", "getProviderTokenWithoutRefresh", "resetGrant", "grant", "token", "setDevice", "(Lcom/disney/id/android/model/Grant;Lcom/disney/id/android/model/Token;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "setAuthenticatedToken", "(Lcom/disney/id/android/model/Token;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "attemptRecovery$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "attemptRecovery", "Lcom/disney/id/android/core/swid/SWID;", "swid", "Lcom/disney/id/android/core/swid/SWID;", "getSwid$IdentitySDK_release", "()Lcom/disney/id/android/core/swid/SWID;", "setSwid$IdentitySDK_release", "(Lcom/disney/id/android/core/swid/SWID;)V", "Lcom/disney/id/android/core/scalp/SiteConfigController;", "siteConfigController", "Lcom/disney/id/android/core/scalp/SiteConfigController;", "getSiteConfigController$IdentitySDK_release", "()Lcom/disney/id/android/core/scalp/SiteConfigController;", "setSiteConfigController$IdentitySDK_release", "(Lcom/disney/id/android/core/scalp/SiteConfigController;)V", "Lcom/disney/id/android/session/Session;", "session", "Lcom/disney/id/android/session/Session;", "getSession$IdentitySDK_release", "()Lcom/disney/id/android/session/Session;", "setSession$IdentitySDK_release", "(Lcom/disney/id/android/session/Session;)V", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "siteConfigHolder", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "getSiteConfigHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "setSiteConfigHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/scalp/SiteConfigHolder;)V", "Lcom/disney/id/android/telemetry/Telemetry;", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "getTelemetry$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/Telemetry;", "setTelemetry$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/Telemetry;)V", "defaultScope", "Lkotlinx/coroutines/p0;", "getDefaultScope$IdentitySDK_release", "()Lkotlinx/coroutines/p0;", "setDefaultScope$IdentitySDK_release", "(Lkotlinx/coroutines/p0;)V", "Lcom/disney/id/android/core/logging/Stumper;", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "getIdentityConfig$IdentitySDK_release", "()Lcom/disney/id/android/core/configuration/IdentityConfig;", "setIdentityConfig$IdentitySDK_release", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)V", "Lcom/disney/id/android/telemetry/TelemetryHolder;", "telemetryHolder", "Lcom/disney/id/android/telemetry/TelemetryHolder;", "getTelemetryHolder$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/TelemetryHolder;", "setTelemetryHolder$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/TelemetryHolder;)V", "Lcom/disney/id/android/core/migration/MigrationHandler;", "migrationHandler", "Lcom/disney/id/android/core/migration/MigrationHandler;", "getMigrationHandler$IdentitySDK_release", "()Lcom/disney/id/android/core/migration/MigrationHandler;", "setMigrationHandler$IdentitySDK_release", "(Lcom/disney/id/android/core/migration/MigrationHandler;)V", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "deviceHolder", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "getDeviceHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "setDeviceHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;)V", "Lcom/disney/id/android/core/session/SessionProviderHolder;", "sessionProviderHolder", "Lcom/disney/id/android/core/session/SessionProviderHolder;", "getSessionProviderHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/session/SessionProviderHolder;", "setSessionProviderHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/session/SessionProviderHolder;)V", "Lcom/disney/id/android/storage/LocalStorage;", "unsecureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "getUnsecureStorage$IdentitySDK_release", "()Lcom/disney/id/android/storage/LocalStorage;", "setUnsecureStorage$IdentitySDK_release", "(Lcom/disney/id/android/storage/LocalStorage;)V", "getUnsecureStorage$IdentitySDK_release$annotations", "secureStorage", "getSecureStorage$IdentitySDK_release", "setSecureStorage$IdentitySDK_release", "getSecureStorage$IdentitySDK_release$annotations", "Lcom/disney/id/android/core/biometrics/BiometricSupport;", "biometrics", "Lcom/disney/id/android/core/biometrics/BiometricSupport;", "getBiometrics$IdentitySDK_release", "()Lcom/disney/id/android/core/biometrics/BiometricSupport;", "setBiometrics$IdentitySDK_release", "(Lcom/disney/id/android/core/biometrics/BiometricSupport;)V", "Lcom/disney/id/android/uxproxy/DSLProvider;", "dslProvider", "Lcom/disney/id/android/uxproxy/DSLProvider;", "getDslProvider$IdentitySDK_release", "()Lcom/disney/id/android/uxproxy/DSLProvider;", "setDslProvider$IdentitySDK_release", "(Lcom/disney/id/android/uxproxy/DSLProvider;)V", "Lcom/disney/id/android/core/oidc/OIDCHandler;", "oidcHandler", "Lcom/disney/id/android/core/oidc/OIDCHandler;", "getOidcHandler$IdentitySDK_release", "()Lcom/disney/id/android/core/oidc/OIDCHandler;", "setOidcHandler$IdentitySDK_release", "(Lcom/disney/id/android/core/oidc/OIDCHandler;)V", "Lcom/disney/id/android/streaminginterface/IdentityTokenProvider;", "tokenProvider", "Lcom/disney/id/android/streaminginterface/IdentityTokenProvider;", "getTokenProvider$IdentitySDK_release", "()Lcom/disney/id/android/streaminginterface/IdentityTokenProvider;", "setTokenProvider$IdentitySDK_release", "(Lcom/disney/id/android/streaminginterface/IdentityTokenProvider;)V", "Lcom/disney/id/android/core/token/TokenHolder;", "tokenHolder", "Lcom/disney/id/android/core/token/TokenHolder;", "getTokenHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/token/TokenHolder;", "setTokenHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/token/TokenHolder;)V", "Lcom/disney/id/android/core/recaptcha/RecaptchaProvider;", "recaptchaProvider", "Lcom/disney/id/android/core/recaptcha/RecaptchaProvider;", "getRecaptchaProvider$IdentitySDK_release", "()Lcom/disney/id/android/core/recaptcha/RecaptchaProvider;", "setRecaptchaProvider$IdentitySDK_release", "(Lcom/disney/id/android/core/recaptcha/RecaptchaProvider;)V", "Lcom/disney/id/android/core/utilities/ServerTimeHolder;", "serverTimeHolder", "Lcom/disney/id/android/core/utilities/ServerTimeHolder;", "getServerTimeHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/utilities/ServerTimeHolder;", "setServerTimeHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/utilities/ServerTimeHolder;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "_defaultOptions", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/disney/id/android/uxproxy/ProxyFlowControl;", "activeFlowControl", "Lim0/a;", "Lcom/disney/id/android/core/recovery/RecoveryHandler;", "recoveryHandlerLazy", "Lim0/a;", "getRecoveryHandlerLazy$IdentitySDK_release", "()Lim0/a;", "setRecoveryHandlerLazy$IdentitySDK_release", "(Lim0/a;)V", "Lpo0/h0;", "Lcom/disney/id/android/core/state/IdentityEvent;", "getEventFlow", "()Lpo0/h0;", "eventFlow", "value", "getDefaultOptions", "()Lcom/disney/id/android/core/configuration/IdentityOptions;", "setDefaultOptions", "(Lcom/disney/id/android/core/configuration/IdentityOptions;)V", "defaultOptions", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nIdentity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Identity.kt\ncom/disney/id/android/Identity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 LocalStorage.kt\ncom/disney/id/android/storage/LocalStorageKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2430:1\n845#1,121:2432\n1268#1,75:2553\n968#1,6:2628\n1268#1,75:2634\n975#1,63:2709\n1268#1,75:2772\n1040#1,5:2847\n1268#1,75:2852\n845#1,121:2927\n1268#1,75:3048\n968#1,6:3123\n1268#1,75:3129\n975#1,63:3204\n1268#1,75:3267\n1040#1,5:3342\n1268#1,75:3347\n837#1,129:3422\n1268#1,75:3551\n968#1,6:3626\n1268#1,75:3632\n975#1,63:3707\n1268#1,75:3770\n1040#1,5:3845\n1268#1,75:3850\n837#1,129:3925\n1268#1,75:4054\n968#1,6:4129\n1268#1,75:4135\n975#1,63:4210\n1268#1,75:4273\n1040#1,5:4348\n1268#1,75:4353\n837#1,129:4428\n1268#1,75:4557\n968#1,6:4632\n1268#1,75:4638\n975#1,63:4713\n1268#1,75:4776\n1040#1,5:4851\n1268#1,75:4856\n1268#1,75:4931\n1268#1,75:5006\n1268#1,75:5081\n1268#1,75:5156\n1268#1,75:5231\n1268#1,75:5306\n1268#1,75:5381\n1268#1,75:5456\n1#2:2431\n111#3:5531\n111#3:5532\n1193#4,2:5533\n1267#4,4:5535\n1563#4:5539\n1634#4,3:5540\n1563#4:5543\n1634#4,3:5544\n1563#4:5547\n1634#4,3:5548\n*S KotlinDebug\n*F\n+ 1 Identity.kt\ncom/disney/id/android/Identity\n*L\n727#1:2432,121\n727#1:2553,75\n727#1:2628,6\n727#1:2634,75\n727#1:2709,63\n727#1:2772,75\n727#1:2847,5\n727#1:2852,75\n748#1:2927,121\n748#1:3048,75\n748#1:3123,6\n748#1:3129,75\n748#1:3204,63\n748#1:3267,75\n748#1:3342,5\n748#1:3347,75\n773#1:3422,129\n773#1:3551,75\n773#1:3626,6\n773#1:3632,75\n773#1:3707,63\n773#1:3770,75\n773#1:3845,5\n773#1:3850,75\n793#1:3925,129\n793#1:4054,75\n793#1:4129,6\n793#1:4135,75\n793#1:4210,63\n793#1:4273,75\n793#1:4348,5\n793#1:4353,75\n813#1:4428,129\n813#1:4557,75\n813#1:4632,6\n813#1:4638,75\n813#1:4713,63\n813#1:4776,75\n813#1:4851,5\n813#1:4856,75\n965#1:4931,75\n973#1:5006,75\n1037#1:5081,75\n1044#1:5156,75\n965#1:5231,75\n973#1:5306,75\n1037#1:5381,75\n1044#1:5456,75\n1171#1:5531\n1172#1:5532\n1801#1:5533,2\n1801#1:5535,4\n2134#1:5539\n2134#1:5540,3\n2309#1:5543\n2309#1:5544,3\n2342#1:5547\n2342#1:5548,3\n*E\n"})
public final class Identity implements TokenProvider {

    @NotNull
    private static final String LOGIN_HINT_KEY = "login_hint";

    @NotNull
    public static final String MAJOR_VERSION = "V5";

    @NotNull
    public static final String SDK_VERSION = "5.5.7";

    @NotNull
    private static final String TAG = "Identity";

    @NotNull
    private static final String TWDC_AUTH_OPTIONS_KEY = "twdc_auth_options";

    @NotNull
    private static final d0<LogLevel> _logLevel;

    @NotNull
    private static final d0<IdentityState> _state;

    @NotNull
    private static final c0<FlowResult> flowResult;

    @Nullable
    private static Identity instance;

    @NotNull
    private static LogLevel logLevel;

    @NotNull
    private static final StateFlow<IdentityState> state;

    @NotNull
    private final AtomicReference<IdentityOptions> _defaultOptions;

    @NotNull
    private final AtomicReference<ProxyFlowControl> activeFlowControl;

    @Inject
    public com.disney.id.android.core.biometrics.BiometricSupport biometrics;

    @Inject
    public p0 defaultScope;

    @Inject
    public RegisteredDeviceHolder deviceHolder;

    @Inject
    public DSLProvider dslProvider;

    @Inject
    public IdentityConfig identityConfig;

    @Inject
    public com.disney.id.android.core.migration.MigrationHandler migrationHandler;

    @Inject
    public OIDCHandler oidcHandler;

    @Inject
    public RecaptchaProvider recaptchaProvider;

    @Inject
    public im0.a<RecoveryHandler> recoveryHandlerLazy;

    @Inject
    public LocalStorage secureStorage;

    @Inject
    public ServerTimeHolder serverTimeHolder;

    @Inject
    public com.disney.id.android.session.Session session;

    @Inject
    public SessionProviderHolder sessionProviderHolder;

    @Inject
    public SiteConfigController siteConfigController;

    @Inject
    public SiteConfigHolder siteConfigHolder;

    @Inject
    public Stumper stumper;

    @Inject
    public com.disney.id.android.core.swid.SWID swid;

    @Inject
    public Telemetry telemetry;

    @Inject
    public TelemetryHolder telemetryHolder;

    @Inject
    public TokenHolder tokenHolder;

    @Inject
    public IdentityTokenProvider tokenProvider;

    @Inject
    public LocalStorage unsecureStorage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0080@¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J6\u0010 \u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0086@¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b#\u0010$R \u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040%8@X\u0081\u0004¢\u0006\f\u0012\u0004\b(\u0010\u0003\u001a\u0004\b&\u0010'R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R*\u00102\u001a\u0002002\u0006\u00101\u001a\u0002008\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001a\u00109\u001a\b\u0012\u0004\u0012\u0002000*8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b8\u0010/R\u0014\u0010:\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b<\u0010;R\u0014\u0010=\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b=\u0010;R\u0014\u0010>\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b>\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020+0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010D\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\bD\u0010;R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u0002000A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010CR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00040F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006I"}, d2 = {"Lcom/disney/id/android/Identity$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/disney/id/android/bridge/FlowResult;", UXProxyConstants.Telemetry.RESULT_KEY, C4Constants.LogDomain.DEFAULT, "setFlowResult$IdentitySDK_release", "(Lcom/disney/id/android/bridge/FlowResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setFlowResult", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "overrides", "formatHeaderOverrideInfo$IdentitySDK_release", "(Ljava/util/Map;)Ljava/lang/String;", "formatHeaderOverrideInfo", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "identityConfig", "formatInitParamsInfo$IdentitySDK_release", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)Ljava/lang/String;", "formatInitParamsInfo", C4Constants.LogDomain.DEFAULT, "sessionProvided", "formatInitInfo$IdentitySDK_release", "(ZLcom/disney/id/android/core/configuration/IdentityConfig;)Ljava/lang/String;", "formatInitInfo", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lkotlinx/coroutines/p0;", "coroutineScope", "Lcom/disney/id/android/SessionProvider;", "sessionProvider", "initialize", "(Landroid/content/Context;Lcom/disney/id/android/core/configuration/IdentityConfig;Lkotlinx/coroutines/p0;Lcom/disney/id/android/SessionProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/Identity;", "shared", "()Lcom/disney/id/android/Identity;", "Lpo0/h0;", "getFlowResults$IdentitySDK_release", "()Lpo0/h0;", "getFlowResults$IdentitySDK_release$annotations", "flowResults", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/id/android/core/state/IdentityState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/id/android/core/logging/LogLevel;", "value", "logLevel", "Lcom/disney/id/android/core/logging/LogLevel;", "getLogLevel", "()Lcom/disney/id/android/core/logging/LogLevel;", "setLogLevel", "(Lcom/disney/id/android/core/logging/LogLevel;)V", "getLogLevelFlow$IdentitySDK_release", "logLevelFlow", "TAG", "Ljava/lang/String;", "LOGIN_HINT_KEY", "TWDC_AUTH_OPTIONS_KEY", "MAJOR_VERSION", "instance", "Lcom/disney/id/android/Identity;", "Lpo0/d0;", "_state", "Lpo0/d0;", "SDK_VERSION", "_logLevel", "Lpo0/c0;", "flowResult", "Lpo0/c0;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nIdentity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Identity.kt\ncom/disney/id/android/Identity$Companion\n+ 2 LocalStorage.kt\ncom/disney/id/android/storage/LocalStorageKt\n*L\n1#1,2430:1\n111#2:2431\n91#2:2432\n*S KotlinDebug\n*F\n+ 1 Identity.kt\ncom/disney/id/android/Identity$Companion\n*L\n381#1:2431\n386#1:2432\n*E\n"})
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[IdentityState.values().length];
                try {
                    iArr[IdentityState.READY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[IdentityState.DEGRADED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence formatHeaderOverrideInfo$lambda$0(Map.Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "<destruct>");
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase + "=" + str2;
        }

        public static /* synthetic */ void getFlowResults$IdentitySDK_release$annotations() {
        }

        public static /* synthetic */ Object initialize$default(Companion companion, Context context, IdentityConfig identityConfig, p0 p0Var, SessionProvider sessionProvider, Continuation continuation, int i, Object obj) {
            if ((i & 4) != 0) {
                p0Var = q0.a(g1.a().plus(i2.b((f2) null, 1, (Object) null)));
            }
            return companion.initialize(context, identityConfig, p0Var, (i & 8) != 0 ? null : sessionProvider, continuation);
        }

        @Nullable
        public final String formatHeaderOverrideInfo$IdentitySDK_release(@Nullable Map<String, String> overrides) {
            if (overrides == null || overrides.isEmpty()) {
                return null;
            }
            return "headerOverrides(" + CollectionsKt.joinToString$default(overrides.entrySet(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.id.android.b
                public final Object invoke(Object obj) {
                    return Identity.Companion.formatHeaderOverrideInfo$lambda$0((Map.Entry) obj);
                }
            }, 30, (Object) null) + ")";
        }

        @NotNull
        public final String formatInitInfo$IdentitySDK_release(boolean sessionProvided, @NotNull IdentityConfig identityConfig) {
            Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
            return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{formatInitParamsInfo$IdentitySDK_release(identityConfig), "sessionProvided(" + sessionProvided + ")", formatHeaderOverrideInfo$IdentitySDK_release(identityConfig.getHeaderOverrides())}), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }

        @NotNull
        public final String formatInitParamsInfo$IdentitySDK_release(@NotNull IdentityConfig identityConfig) {
            Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
            String lowerCase = identityConfig.getEnvironment().getEnv().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return "initparams(" + lowerCase + "," + identityConfig.getClientId() + "," + identityConfig.getLanguage() + ")";
        }

        @NotNull
        public final h0<FlowResult> getFlowResults$IdentitySDK_release() {
            return Identity.flowResult;
        }

        @NotNull
        public final LogLevel getLogLevel() {
            return Identity.logLevel;
        }

        @NotNull
        public final StateFlow<LogLevel> getLogLevelFlow$IdentitySDK_release() {
            return k.c(Identity._logLevel);
        }

        @NotNull
        public final StateFlow<IdentityState> getState() {
            return Identity.state;
        }

        /* JADX WARN: Code duplicated, block: B:51:0x021c A[Catch: Exception -> 0x0074, TryCatch #2 {Exception -> 0x0074, blocks: (B:15:0x006d, B:28:0x00e0, B:49:0x020d, B:51:0x021c, B:53:0x0231, B:55:0x0262, B:56:0x0290, B:31:0x010d, B:45:0x01d5), top: B:85:0x0037 }] */
        /* JADX WARN: Code duplicated, block: B:52:0x022d  */
        /* JADX WARN: Code duplicated, block: B:55:0x0262 A[Catch: Exception -> 0x0074, TryCatch #2 {Exception -> 0x0074, blocks: (B:15:0x006d, B:28:0x00e0, B:49:0x020d, B:51:0x021c, B:53:0x0231, B:55:0x0262, B:56:0x0290, B:31:0x010d, B:45:0x01d5), top: B:85:0x0037 }] */
        /* JADX WARN: Code duplicated, block: B:59:0x02c8  */
        /* JADX WARN: Code duplicated, block: B:63:0x032a  */
        /* JADX WARN: Code duplicated, block: B:66:0x0334 A[Catch: Exception -> 0x0361, TryCatch #4 {Exception -> 0x0361, blocks: (B:64:0x032e, B:66:0x0334, B:69:0x0363, B:71:0x0369, B:72:0x0388), top: B:89:0x032e }] */
        /* JADX WARN: Code duplicated, block: B:69:0x0363 A[Catch: Exception -> 0x0361, TryCatch #4 {Exception -> 0x0361, blocks: (B:64:0x032e, B:66:0x0334, B:69:0x0363, B:71:0x0369, B:72:0x0388), top: B:89:0x032e }] */
        /* JADX WARN: Code duplicated, block: B:71:0x0369 A[Catch: Exception -> 0x0361, TryCatch #4 {Exception -> 0x0361, blocks: (B:64:0x032e, B:66:0x0334, B:69:0x0363, B:71:0x0369, B:72:0x0388), top: B:89:0x032e }] */
        /* JADX WARN: Code duplicated, block: B:72:0x0388 A[Catch: Exception -> 0x0361, TRY_LEAVE, TryCatch #4 {Exception -> 0x0361, blocks: (B:64:0x032e, B:66:0x0334, B:69:0x0363, B:71:0x0369, B:72:0x0388), top: B:89:0x032e }] */
        /* JADX WARN: Code duplicated, block: B:7:0x0020  */
        /* JADX WARN: Instruction removed from duplicated block: B:72:0x0388, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        @Nullable
        public final Object initialize(@NotNull Context context, @NotNull IdentityConfig identityConfig, @NotNull p0 p0Var, @Nullable SessionProvider sessionProvider, @NotNull Continuation<? super Unit> continuation) {
            Identity$Companion$initialize$1 identity$Companion$initialize$1;
            p0 p0Var2;
            Identity identity;
            Context applicationContext;
            Identity identity2;
            Context context2;
            IdentityConfig identityConfig2;
            p0 p0Var3;
            p0 p0Var4;
            int i;
            SessionProvider sessionProvider2;
            Identity identity3;
            IdentityConfig identityConfig3;
            Context context3;
            SessionProvider sessionProvider3;
            Context context4;
            IdentityConfig identityConfig4;
            String str;
            String str2;
            String string;
            Context context5;
            IdentityConfig identityConfig5;
            Identity identity4;
            p0 p0Var5;
            String str3;
            SessionProvider sessionProvider4;
            Context context6;
            InitializationResult initializationResult;
            DeviceRegistrationHandler deviceRegistrationHandler;
            SiteConfig siteConfig;
            InitializationResult initializationResult2;
            Identity identity5;
            p0 p0Var6;
            SessionProvider sessionProvider5 = sessionProvider;
            if (continuation instanceof Identity$Companion$initialize$1) {
                identity$Companion$initialize$1 = (Identity$Companion$initialize$1) continuation;
                int i2 = identity$Companion$initialize$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    identity$Companion$initialize$1.label = i2 - Integer.MIN_VALUE;
                } else {
                    identity$Companion$initialize$1 = new Identity$Companion$initialize$1(this, continuation);
                }
            } else {
                identity$Companion$initialize$1 = new Identity$Companion$initialize$1(this, continuation);
            }
            Object configAndLoadGuest = identity$Companion$initialize$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = identity$Companion$initialize$1.label;
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(configAndLoadGuest);
                    applicationContext = context.getApplicationContext();
                    DIDagger dIDagger = DIDagger.INSTANCE;
                    Intrinsics.checkNotNull(applicationContext);
                    dIDagger.resetComponent$IdentitySDK_release(applicationContext, identityConfig, p0Var);
                    identity2 = new Identity(dIDagger.getComponent$IdentitySDK_release(), null);
                    Identity._state.setValue(IdentityState.NOT_INITIALIZED);
                    Identity identity6 = Identity.instance;
                    if (identity6 != null) {
                        identity6.close();
                    }
                    Identity.instance = null;
                    Identity._state.setValue(IdentityState.INITIALIZING);
                    identity2.getTelemetryHolder$IdentitySDK_release().set(identity2.getTelemetry$IdentitySDK_release());
                    p0 p0VarStartEvent$default = Telemetry.startEvent$default(identity2.getTelemetry$IdentitySDK_release(), null, EventAction.API_INITIALIZE, Identity.INSTANCE.formatInitInfo$IdentitySDK_release(sessionProvider5 != null, identityConfig), null, null, false, null, null, 249, null);
                    try {
                        identity2.getSessionProviderHolder$IdentitySDK_release().set(sessionProvider5);
                        identity2.getSession$IdentitySDK_release().loadRegisteredDeviceFromStorage(p0VarStartEvent$default);
                        identity2.getSession$IdentitySDK_release().loadDeviceTokenFromStorage(p0VarStartEvent$default);
                        identity2.getSession$IdentitySDK_release().loadStreamingGrantFromStorage(p0VarStartEvent$default);
                        identity2.getSession$IdentitySDK_release().loadStreamingTokenFromStorage(p0VarStartEvent$default);
                        com.disney.id.android.session.Session session$IdentitySDK_release = identity2.getSession$IdentitySDK_release();
                        identity$Companion$initialize$1.L$0 = SpillingKt.nullOutSpilledVariable(context);
                        identity$Companion$initialize$1.L$1 = SpillingKt.nullOutSpilledVariable(identityConfig);
                        identity$Companion$initialize$1.L$2 = p0Var;
                        identity$Companion$initialize$1.L$3 = SpillingKt.nullOutSpilledVariable(sessionProvider5);
                        identity$Companion$initialize$1.L$4 = SpillingKt.nullOutSpilledVariable(applicationContext);
                        identity$Companion$initialize$1.L$5 = identity2;
                        identity$Companion$initialize$1.L$6 = identity2;
                        identity$Companion$initialize$1.L$7 = p0VarStartEvent$default;
                        identity$Companion$initialize$1.I$0 = 0;
                        identity$Companion$initialize$1.label = 1;
                        if (session$IdentitySDK_release.upgradeLegacyStreamingTokenIfPresent(p0VarStartEvent$default, identity$Companion$initialize$1) != coroutine_suspended) {
                            context2 = context;
                            identityConfig2 = identityConfig;
                            p0Var3 = p0Var;
                            p0Var4 = p0VarStartEvent$default;
                            i = 0;
                            sessionProvider2 = sessionProvider5;
                            identity3 = identity2;
                        }
                        return coroutine_suspended;
                    } catch (Exception e) {
                        e = e;
                        p0Var2 = p0VarStartEvent$default;
                        identity = identity2;
                        Identity._state.setValue(IdentityState.PERMANENT_FAILURE);
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), p0Var2, TelemetryErrorCategory.ERROR_CATEGORY_UNKNOWN, null, "error(" + e.getMessage() + ")", false, null, 36, null);
                        Identity.instance = null;
                        return Unit.INSTANCE;
                    }
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        i = identity$Companion$initialize$1.I$0;
                        p0Var4 = (TelemetryEventKey) identity$Companion$initialize$1.L$7;
                        identity3 = (Identity) identity$Companion$initialize$1.L$6;
                        identity2 = (Identity) identity$Companion$initialize$1.L$5;
                        Context context7 = (Context) identity$Companion$initialize$1.L$4;
                        SessionProvider sessionProvider6 = (SessionProvider) identity$Companion$initialize$1.L$3;
                        p0Var3 = (p0) identity$Companion$initialize$1.L$2;
                        IdentityConfig identityConfig6 = (IdentityConfig) identity$Companion$initialize$1.L$1;
                        Context context8 = (Context) identity$Companion$initialize$1.L$0;
                        ResultKt.throwOnFailure(configAndLoadGuest);
                        context4 = context7;
                        identityConfig3 = identityConfig6;
                        context3 = context8;
                        sessionProvider3 = sessionProvider6;
                        identityConfig4 = identityConfig3;
                        str = (String) identity3.getUnsecureStorage$IdentitySDK_release().getOptional(IdentityTelemetry.INSTALL_ID_KEY, null, String.class, p0Var4);
                        if (str == null) {
                            string = UUID.randomUUID().toString();
                            str2 = str;
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        } else {
                            str2 = str;
                            string = str2;
                        }
                        identity3.getTelemetry$IdentitySDK_release().getSdkInstallId().set(string);
                        Stumper stumper$IdentitySDK_release = identity3.getStumper$IdentitySDK_release();
                        StringBuilder sb = new StringBuilder();
                        context5 = context4;
                        sb.append("SDK Install ID: ");
                        sb.append(string);
                        Stumper.i$default(stumper$IdentitySDK_release, Identity.TAG, sb.toString(), null, null, 12, null);
                        if (str2 == null) {
                            identity3.getUnsecureStorage$IdentitySDK_release().put(IdentityTelemetry.INSTALL_ID_KEY, identity3.getTelemetry$IdentitySDK_release().getSdkInstallId().get(), String.class, p0Var4);
                            Telemetry.startEvent$default(identity3.getTelemetry$IdentitySDK_release(), null, EventAction.LOG_INSTALL, null, null, null, true, null, null, 221, null);
                        }
                        identity$Companion$initialize$1.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                        identity$Companion$initialize$1.L$1 = SpillingKt.nullOutSpilledVariable(identityConfig4);
                        identity$Companion$initialize$1.L$2 = p0Var3;
                        identity$Companion$initialize$1.L$3 = SpillingKt.nullOutSpilledVariable(sessionProvider3);
                        identity$Companion$initialize$1.L$4 = SpillingKt.nullOutSpilledVariable(context5);
                        identity$Companion$initialize$1.L$5 = identity2;
                        identity$Companion$initialize$1.L$6 = identity3;
                        identity$Companion$initialize$1.L$7 = p0Var4;
                        identity$Companion$initialize$1.L$8 = SpillingKt.nullOutSpilledVariable(string);
                        identity$Companion$initialize$1.L$9 = SpillingKt.nullOutSpilledVariable(str2);
                        identity$Companion$initialize$1.I$0 = i;
                        identity$Companion$initialize$1.label = 3;
                        configAndLoadGuest = identity3.getConfigAndLoadGuest(p0Var3, p0Var4, identity$Companion$initialize$1);
                        if (configAndLoadGuest != coroutine_suspended) {
                            identityConfig5 = identityConfig4;
                            identity4 = identity3;
                            p0Var5 = p0Var3;
                            str3 = str2;
                            sessionProvider4 = sessionProvider3;
                            context6 = context5;
                            initializationResult = (InitializationResult) configAndLoadGuest;
                            String str4 = str3;
                            String str5 = string;
                            deviceRegistrationHandler = new DeviceRegistrationHandler(identity4.getSession$IdentitySDK_release(), identity4.getStumper$IdentitySDK_release(), identity4.getTelemetry$IdentitySDK_release());
                            siteConfig = initializationResult.getSiteConfig();
                            identity$Companion$initialize$1.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                            identity$Companion$initialize$1.L$1 = SpillingKt.nullOutSpilledVariable(identityConfig5);
                            identity$Companion$initialize$1.L$2 = p0Var5;
                            identity$Companion$initialize$1.L$3 = SpillingKt.nullOutSpilledVariable(sessionProvider4);
                            identity$Companion$initialize$1.L$4 = SpillingKt.nullOutSpilledVariable(context6);
                            identity$Companion$initialize$1.L$5 = identity2;
                            identity$Companion$initialize$1.L$6 = identity4;
                            identity$Companion$initialize$1.L$7 = p0Var4;
                            identity$Companion$initialize$1.L$8 = SpillingKt.nullOutSpilledVariable(str5);
                            identity$Companion$initialize$1.L$9 = initializationResult;
                            identity$Companion$initialize$1.L$10 = SpillingKt.nullOutSpilledVariable(str4);
                            identity$Companion$initialize$1.I$0 = i;
                            identity$Companion$initialize$1.label = 4;
                            if (deviceRegistrationHandler.handleRegistration(siteConfig, p0Var4, identity$Companion$initialize$1) != coroutine_suspended) {
                                initializationResult2 = initializationResult;
                                identity5 = identity4;
                                p0Var2 = p0Var4;
                                p0Var6 = p0Var5;
                                if (initializationResult2.getSiteConfig() != null) {
                                    Identity.instance = identity5;
                                    Identity._state.setValue(IdentityState.READY);
                                    i.d(p0Var6, (CoroutineContext) null, (r0) null, new Identity$Companion$initialize$2$1(identity5, initializationResult2, p0Var2, null), 3, (Object) null);
                                    Telemetry.finishEvent$default(identity5.getTelemetry$IdentitySDK_release(), p0Var2, null, null, null, false, null, 62, null);
                                } else if (identity5.canDegradeGracefully()) {
                                    Identity.instance = identity5;
                                    Identity._state.setValue(IdentityState.DEGRADED);
                                    Telemetry.finishEvent$default(identity5.getTelemetry$IdentitySDK_release(), p0Var2, null, null, null, false, null, 62, null);
                                } else {
                                    Identity._state.setValue(IdentityState.PERMANENT_FAILURE);
                                    Telemetry.finishEvent$default(identity5.getTelemetry$IdentitySDK_release(), p0Var2, TelemetryErrorCategory.ERROR_CATEGORY_GC_CODE_OR_CONFIG_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(" + initializationResult2.getError() + ")", false, null, 32, null);
                                    Identity.instance = null;
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (i3 == 3) {
                        i = identity$Companion$initialize$1.I$0;
                        String str6 = (String) identity$Companion$initialize$1.L$9;
                        String str7 = (String) identity$Companion$initialize$1.L$8;
                        p0 p0Var7 = (TelemetryEventKey) identity$Companion$initialize$1.L$7;
                        identity4 = (Identity) identity$Companion$initialize$1.L$6;
                        identity2 = (Identity) identity$Companion$initialize$1.L$5;
                        Context context9 = (Context) identity$Companion$initialize$1.L$4;
                        SessionProvider sessionProvider7 = (SessionProvider) identity$Companion$initialize$1.L$3;
                        p0 p0Var8 = (p0) identity$Companion$initialize$1.L$2;
                        IdentityConfig identityConfig7 = (IdentityConfig) identity$Companion$initialize$1.L$1;
                        context3 = (Context) identity$Companion$initialize$1.L$0;
                        try {
                            ResultKt.throwOnFailure(configAndLoadGuest);
                            str3 = str6;
                            p0Var4 = p0Var7;
                            p0Var5 = p0Var8;
                            sessionProvider4 = sessionProvider7;
                            context6 = context9;
                            identityConfig5 = identityConfig7;
                            string = str7;
                            try {
                                initializationResult = (InitializationResult) configAndLoadGuest;
                                String str8 = str3;
                                String str9 = string;
                                deviceRegistrationHandler = new DeviceRegistrationHandler(identity4.getSession$IdentitySDK_release(), identity4.getStumper$IdentitySDK_release(), identity4.getTelemetry$IdentitySDK_release());
                                siteConfig = initializationResult.getSiteConfig();
                                identity$Companion$initialize$1.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                                identity$Companion$initialize$1.L$1 = SpillingKt.nullOutSpilledVariable(identityConfig5);
                                identity$Companion$initialize$1.L$2 = p0Var5;
                                identity$Companion$initialize$1.L$3 = SpillingKt.nullOutSpilledVariable(sessionProvider4);
                                identity$Companion$initialize$1.L$4 = SpillingKt.nullOutSpilledVariable(context6);
                                identity$Companion$initialize$1.L$5 = identity2;
                                identity$Companion$initialize$1.L$6 = identity4;
                                identity$Companion$initialize$1.L$7 = p0Var4;
                                identity$Companion$initialize$1.L$8 = SpillingKt.nullOutSpilledVariable(str9);
                                identity$Companion$initialize$1.L$9 = initializationResult;
                                identity$Companion$initialize$1.L$10 = SpillingKt.nullOutSpilledVariable(str8);
                                identity$Companion$initialize$1.I$0 = i;
                                identity$Companion$initialize$1.label = 4;
                                if (deviceRegistrationHandler.handleRegistration(siteConfig, p0Var4, identity$Companion$initialize$1) != coroutine_suspended) {
                                    initializationResult2 = initializationResult;
                                    identity5 = identity4;
                                }
                                return coroutine_suspended;
                            } catch (Exception e2) {
                                e = e2;
                                p0Var2 = p0Var4;
                                identity = identity4;
                                Identity._state.setValue(IdentityState.PERMANENT_FAILURE);
                                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), p0Var2, TelemetryErrorCategory.ERROR_CATEGORY_UNKNOWN, null, "error(" + e.getMessage() + ")", false, null, 36, null);
                                Identity.instance = null;
                                return Unit.INSTANCE;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            p0Var2 = p0Var7;
                            identity = identity4;
                            Identity._state.setValue(IdentityState.PERMANENT_FAILURE);
                            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), p0Var2, TelemetryErrorCategory.ERROR_CATEGORY_UNKNOWN, null, "error(" + e.getMessage() + ")", false, null, 36, null);
                            Identity.instance = null;
                            return Unit.INSTANCE;
                        }
                    }
                    if (i3 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    initializationResult2 = (InitializationResult) identity$Companion$initialize$1.L$9;
                    p0Var4 = (TelemetryEventKey) identity$Companion$initialize$1.L$7;
                    Identity identity7 = (Identity) identity$Companion$initialize$1.L$6;
                    p0Var5 = (p0) identity$Companion$initialize$1.L$2;
                    ResultKt.throwOnFailure(configAndLoadGuest);
                    identity5 = identity7;
                    p0Var2 = p0Var4;
                    p0Var6 = p0Var5;
                    try {
                        if (initializationResult2.getSiteConfig() != null) {
                            Identity.instance = identity5;
                            Identity._state.setValue(IdentityState.READY);
                            i.d(p0Var6, (CoroutineContext) null, (r0) null, new Identity$Companion$initialize$2$1(identity5, initializationResult2, p0Var2, null), 3, (Object) null);
                            Telemetry.finishEvent$default(identity5.getTelemetry$IdentitySDK_release(), p0Var2, null, null, null, false, null, 62, null);
                        } else if (identity5.canDegradeGracefully()) {
                            Identity.instance = identity5;
                            Identity._state.setValue(IdentityState.DEGRADED);
                            Telemetry.finishEvent$default(identity5.getTelemetry$IdentitySDK_release(), p0Var2, null, null, null, false, null, 62, null);
                        } else {
                            Identity._state.setValue(IdentityState.PERMANENT_FAILURE);
                            Telemetry.finishEvent$default(identity5.getTelemetry$IdentitySDK_release(), p0Var2, TelemetryErrorCategory.ERROR_CATEGORY_GC_CODE_OR_CONFIG_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(" + initializationResult2.getError() + ")", false, null, 32, null);
                            Identity.instance = null;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        identity = identity5;
                        Identity._state.setValue(IdentityState.PERMANENT_FAILURE);
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), p0Var2, TelemetryErrorCategory.ERROR_CATEGORY_UNKNOWN, null, "error(" + e.getMessage() + ")", false, null, 36, null);
                        Identity.instance = null;
                    }
                    return Unit.INSTANCE;
                }
                i = identity$Companion$initialize$1.I$0;
                p0Var4 = (TelemetryEventKey) identity$Companion$initialize$1.L$7;
                identity3 = (Identity) identity$Companion$initialize$1.L$6;
                identity2 = (Identity) identity$Companion$initialize$1.L$5;
                applicationContext = (Context) identity$Companion$initialize$1.L$4;
                SessionProvider sessionProvider8 = (SessionProvider) identity$Companion$initialize$1.L$3;
                p0Var3 = (p0) identity$Companion$initialize$1.L$2;
                identityConfig2 = (IdentityConfig) identity$Companion$initialize$1.L$1;
                context2 = (Context) identity$Companion$initialize$1.L$0;
                ResultKt.throwOnFailure(configAndLoadGuest);
                sessionProvider2 = sessionProvider8;
                com.disney.id.android.core.migration.MigrationHandler migrationHandler$IdentitySDK_release = identity3.getMigrationHandler$IdentitySDK_release();
                Context context10 = applicationContext;
                identity$Companion$initialize$1.L$0 = SpillingKt.nullOutSpilledVariable(context2);
                identity$Companion$initialize$1.L$1 = SpillingKt.nullOutSpilledVariable(identityConfig2);
                identity$Companion$initialize$1.L$2 = p0Var3;
                identity$Companion$initialize$1.L$3 = SpillingKt.nullOutSpilledVariable(sessionProvider2);
                identity$Companion$initialize$1.L$4 = SpillingKt.nullOutSpilledVariable(context10);
                identity$Companion$initialize$1.L$5 = identity2;
                identity$Companion$initialize$1.L$6 = identity3;
                identity$Companion$initialize$1.L$7 = p0Var4;
                identity$Companion$initialize$1.I$0 = i;
                identity$Companion$initialize$1.label = 2;
                if (migrationHandler$IdentitySDK_release.migrate(identity$Companion$initialize$1) != coroutine_suspended) {
                    identityConfig3 = identityConfig2;
                    context3 = context2;
                    sessionProvider3 = sessionProvider2;
                    context4 = context10;
                    identityConfig4 = identityConfig3;
                    str = (String) identity3.getUnsecureStorage$IdentitySDK_release().getOptional(IdentityTelemetry.INSTALL_ID_KEY, null, String.class, p0Var4);
                    if (str == null) {
                        string = UUID.randomUUID().toString();
                        str2 = str;
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    } else {
                        str2 = str;
                        string = str2;
                    }
                    identity3.getTelemetry$IdentitySDK_release().getSdkInstallId().set(string);
                    Stumper stumper$IdentitySDK_release2 = identity3.getStumper$IdentitySDK_release();
                    StringBuilder sb2 = new StringBuilder();
                    context5 = context4;
                    sb2.append("SDK Install ID: ");
                    sb2.append(string);
                    Stumper.i$default(stumper$IdentitySDK_release2, Identity.TAG, sb2.toString(), null, null, 12, null);
                    if (str2 == null) {
                        identity3.getUnsecureStorage$IdentitySDK_release().put(IdentityTelemetry.INSTALL_ID_KEY, identity3.getTelemetry$IdentitySDK_release().getSdkInstallId().get(), String.class, p0Var4);
                        Telemetry.startEvent$default(identity3.getTelemetry$IdentitySDK_release(), null, EventAction.LOG_INSTALL, null, null, null, true, null, null, 221, null);
                    }
                    identity$Companion$initialize$1.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                    identity$Companion$initialize$1.L$1 = SpillingKt.nullOutSpilledVariable(identityConfig4);
                    identity$Companion$initialize$1.L$2 = p0Var3;
                    identity$Companion$initialize$1.L$3 = SpillingKt.nullOutSpilledVariable(sessionProvider3);
                    identity$Companion$initialize$1.L$4 = SpillingKt.nullOutSpilledVariable(context5);
                    identity$Companion$initialize$1.L$5 = identity2;
                    identity$Companion$initialize$1.L$6 = identity3;
                    identity$Companion$initialize$1.L$7 = p0Var4;
                    identity$Companion$initialize$1.L$8 = SpillingKt.nullOutSpilledVariable(string);
                    identity$Companion$initialize$1.L$9 = SpillingKt.nullOutSpilledVariable(str2);
                    identity$Companion$initialize$1.I$0 = i;
                    identity$Companion$initialize$1.label = 3;
                    configAndLoadGuest = identity3.getConfigAndLoadGuest(p0Var3, p0Var4, identity$Companion$initialize$1);
                    if (configAndLoadGuest != coroutine_suspended) {
                        identityConfig5 = identityConfig4;
                        identity4 = identity3;
                        p0Var5 = p0Var3;
                        str3 = str2;
                        sessionProvider4 = sessionProvider3;
                        context6 = context5;
                        initializationResult = (InitializationResult) configAndLoadGuest;
                        String str10 = str3;
                        String str11 = string;
                        deviceRegistrationHandler = new DeviceRegistrationHandler(identity4.getSession$IdentitySDK_release(), identity4.getStumper$IdentitySDK_release(), identity4.getTelemetry$IdentitySDK_release());
                        siteConfig = initializationResult.getSiteConfig();
                        identity$Companion$initialize$1.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                        identity$Companion$initialize$1.L$1 = SpillingKt.nullOutSpilledVariable(identityConfig5);
                        identity$Companion$initialize$1.L$2 = p0Var5;
                        identity$Companion$initialize$1.L$3 = SpillingKt.nullOutSpilledVariable(sessionProvider4);
                        identity$Companion$initialize$1.L$4 = SpillingKt.nullOutSpilledVariable(context6);
                        identity$Companion$initialize$1.L$5 = identity2;
                        identity$Companion$initialize$1.L$6 = identity4;
                        identity$Companion$initialize$1.L$7 = p0Var4;
                        identity$Companion$initialize$1.L$8 = SpillingKt.nullOutSpilledVariable(str11);
                        identity$Companion$initialize$1.L$9 = initializationResult;
                        identity$Companion$initialize$1.L$10 = SpillingKt.nullOutSpilledVariable(str10);
                        identity$Companion$initialize$1.I$0 = i;
                        identity$Companion$initialize$1.label = 4;
                        if (deviceRegistrationHandler.handleRegistration(siteConfig, p0Var4, identity$Companion$initialize$1) != coroutine_suspended) {
                            initializationResult2 = initializationResult;
                            identity5 = identity4;
                            p0Var2 = p0Var4;
                            p0Var6 = p0Var5;
                            if (initializationResult2.getSiteConfig() != null) {
                                Identity.instance = identity5;
                                Identity._state.setValue(IdentityState.READY);
                                i.d(p0Var6, (CoroutineContext) null, (r0) null, new Identity$Companion$initialize$2$1(identity5, initializationResult2, p0Var2, null), 3, (Object) null);
                                Telemetry.finishEvent$default(identity5.getTelemetry$IdentitySDK_release(), p0Var2, null, null, null, false, null, 62, null);
                            } else if (identity5.canDegradeGracefully()) {
                                Identity.instance = identity5;
                                Identity._state.setValue(IdentityState.DEGRADED);
                                Telemetry.finishEvent$default(identity5.getTelemetry$IdentitySDK_release(), p0Var2, null, null, null, false, null, 62, null);
                            } else {
                                Identity._state.setValue(IdentityState.PERMANENT_FAILURE);
                                Telemetry.finishEvent$default(identity5.getTelemetry$IdentitySDK_release(), p0Var2, TelemetryErrorCategory.ERROR_CATEGORY_GC_CODE_OR_CONFIG_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(" + initializationResult2.getError() + ")", false, null, 32, null);
                                Identity.instance = null;
                            }
                            return Unit.INSTANCE;
                        }
                    }
                }
                return coroutine_suspended;
            } catch (Exception e5) {
                e = e5;
                p0Var2 = p0Var;
                identity = sessionProvider5;
            }
        }

        @Nullable
        public final Object setFlowResult$IdentitySDK_release(@NotNull FlowResult flowResult, @NotNull Continuation<? super Unit> continuation) {
            Object objEmit = Identity.flowResult.emit(flowResult, continuation);
            return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
        }

        public final void setLogLevel(@NotNull LogLevel logLevel) {
            Intrinsics.checkNotNullParameter(logLevel, "value");
            Identity.logLevel = logLevel;
            Identity._logLevel.setValue(logLevel);
        }

        @JvmStatic
        @NotNull
        public final Identity shared() throws com.disney.id.android.model.NotInitialized {
            int i = WhenMappings.$EnumSwitchMapping$0[((IdentityState) getState().getValue()).ordinal()];
            if (i != 1 && i != 2) {
                throw new com.disney.id.android.model.NotInitialized("SDK has not been initialized yet. No Instance");
            }
            Identity identity = Identity.instance;
            if (identity != null) {
                return identity;
            }
            throw new com.disney.id.android.model.NotInitialized("SDK has not been initialized yet. No Instance");
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IdentitySDKErrorCode.values().length];
            try {
                iArr[IdentitySDKErrorCode.NOT_LOGGED_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IdentitySDKErrorCode.GUEST_MISSING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$beginUXProxyFlow$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {1089, 1137, 1147}, m = "beginUXProxyFlow", n = {"dslFlowType", "telemetryEventKey", "identityOptions", "uxProxy", "dslFlowType", "telemetryEventKey", "identityOptions", "uxProxy", "dslResult", "flowControl", "previousFlowControl", "dslFlowType", "telemetryEventKey", "identityOptions", "uxProxy", "dslResult", "flowControl", "previousFlowControl", "flowDsl"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.beginUXProxyFlow(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$generateMagicLink$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0}, l = {2043}, m = "generateMagicLink", n = {UXProxyConstants.Telemetry.REASON_KEY, "additionalClaims", "identityOptions", "mergedIdentityOptions", "eventKey"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C00581 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C00581(Continuation<? super C00581> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.generateMagicLink((String) null, (List<MagicLinkClaim>) null, (IdentityOptions) null, (Continuation<? super APIResult<MagicLink>>) this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$getConfigAndLoadGuest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0}, l = {490}, m = "getConfigAndLoadGuest", n = {"coroutineScope", "telemetryEventKey", "deferredSiteConfigResult", UXProxyConstants.Telemetry.HAS_GUEST_KEY}, s = {"L$0", "L$1", "L$2", "Z$0"})
    static final class C00591 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00591(Continuation<? super C00591> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.getConfigAndLoadGuest(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$getConsentToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0}, l = {1981}, m = "getConsentToken", n = {"identityOptions", "mergedIdentityOptions", "eventKey"}, s = {"L$0", "L$1", "L$2"})
    static final class C00601 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00601(Continuation<? super C00601> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.getConsentToken(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$getEditableProfileFieldsInternal$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0}, l = {1748}, m = "getEditableProfileFieldsInternal", n = {"identityOptions", "telemetryEventKey", "forceRefresh"}, s = {"L$0", "L$1", "Z$0"})
    static final class C00611 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00611(Continuation<? super C00611> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.getEditableProfileFieldsInternal(false, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$getGuestInternal$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0, 0}, l = {1530}, m = "getGuestInternal", n = {"telemetryEventKey", "identityOptions", "serviceError", "$this$getGuestInternal_u24lambda_u2429", "forceRefresh", "$i$a$-run-Identity$getGuestInternal$result$1"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "I$0"})
    static final class C00621 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00621(Continuation<? super C00621> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.getGuestInternal(false, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$getInlineNewsletters$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0}, l = {2097}, m = "getInlineNewsletters", n = {"campaignId", "identityOptions", "mergedIdentityOptions", "apiEventKey"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C00631 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00631(Continuation<? super C00631> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.getInlineNewsletters(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$getMobilePhoneNumber$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {1629}, m = "getMobilePhoneNumber", n = {"identityOptions", "mergedIdentityOptions", "telemetryEventKey", "serviceError", "$this$getMobilePhoneNumber_u24lambda_u2432", "forceRefresh", "$i$a$-run-Identity$getMobilePhoneNumber$result$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "I$0"})
    static final class C00641 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00641(Continuation<? super C00641> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.getMobilePhoneNumber(false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$identityGetToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0}, l = {1428}, m = "identityGetToken", n = {"identityOptions", "mergedIdentityOptions", "eventKey", "serverUpdate"}, s = {"L$0", "L$1", "L$2", "Z$0"})
    static final class C00651 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00651(Continuation<? super C00651> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.identityGetToken(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$launchEmailVerification$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {2551, 2640, 2772, 2856}, m = "launchEmailVerification", n = {OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "biometricSignInRoute$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "biometricSignInRoute$iv", "bypassResult$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "biometricSignInRoute$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "biometricSignInRoute$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1"})
    static final class C00661 extends ContinuationImpl {
        int I$0;
        int I$1;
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

        C00661(Continuation<? super C00661> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.launchEmailVerification(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$launchIdentityFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {2543, 2632, 2764, 2848}, m = "launchIdentityFlow", n = {OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "uxProxy", "this_$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "uxProxy$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "biometricSignInRoute$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "uxProxy", "this_$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "uxProxy$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "biometricSignInRoute$iv", "bypassResult$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "uxProxy", "this_$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "uxProxy$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "biometricSignInRoute$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "uxProxy", "this_$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "uxProxy$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "biometricSignInRoute$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "I$0", "I$1"})
    static final class C00671 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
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

        C00671(Continuation<? super C00671> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.launchIdentityFlow(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$launchNewsletters$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {2551, 2640, 2772, 2856}, m = "launchNewsletters", n = {OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "promotionId", "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "biometricSignInRoute$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "promotionId", "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "biometricSignInRoute$iv", "bypassResult$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "promotionId", "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "biometricSignInRoute$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "promotionId", "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "biometricSignInRoute$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1"})
    static final class C00681 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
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

        C00681(Continuation<? super C00681> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.launchNewsletters(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$launchProfile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {2543, 2632, 2764, 2848}, m = "launchProfile", n = {OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "uxProxy", "this_$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "uxProxy$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "biometricSignInRoute$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "uxProxy", "this_$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "uxProxy$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "biometricSignInRoute$iv", "bypassResult$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "uxProxy", "this_$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "uxProxy$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "biometricSignInRoute$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "uxProxy", "this_$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "uxProxy$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "biometricSignInRoute$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "I$0", "I$1"})
    static final class C00691 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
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

        C00691(Continuation<? super C00691> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.launchProfile(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$launchReauth$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {2551, 2640, 2772, 2856}, m = "launchReauth", n = {OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "biometricSignInRoute$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "biometricSignInRoute$iv", "bypassResult$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "biometricSignInRoute$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "biometricSignInRoute$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1"})
    static final class C00701 extends ContinuationImpl {
        int I$0;
        int I$1;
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

        C00701(Continuation<? super C00701> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.launchReauth(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$refreshToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 1, 1}, l = {2378, 2380}, m = UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, n = {"eventKey", "eventKey", UXProxyConstants.Telemetry.RESULT_KEY}, s = {"L$0", "L$0", "L$1"})
    static final class C00711 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00711(Continuation<? super C00711> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.refreshToken(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$setAuthenticatedToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 1, 1, 1}, l = {2388, 2390}, m = "setAuthenticatedToken", n = {"token", "eventKey", "token", "eventKey", UXProxyConstants.Telemetry.RESULT_KEY}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class C00721 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00721(Continuation<? super C00721> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.setAuthenticatedToken(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$setEditableProfileFieldsInternal$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {1872, 1909}, m = "setEditableProfileFieldsInternal", n = {"fields", "identityOptions", "telemetryEventKey", "fields", "identityOptions", "telemetryEventKey", IdentityBridge.GUEST, Guest.ETAG, "auditedFields", "profile", "requestBody"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"})
    static final class C00731 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C00731(Continuation<? super C00731> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.setEditableProfileFieldsInternal(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$setInlineNewsletters$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {2203, 2224}, m = "setInlineNewsletters", n = {"newsletterDetails", "identityOptions", "mergedIdentityOptions", "apiEventKey", "detectedCountry", "guestEmail", "eTag", "requestBody", "newsletterDetails", "identityOptions", "mergedIdentityOptions", "apiEventKey", "detectedCountry"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C00741 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C00741(Continuation<? super C00741> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.setInlineNewsletters(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$streamingInterfaceGetToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0}, l = {1459}, m = "streamingInterfaceGetToken", n = {"identityOptions", "mergedIdentityOptions", "eventKey", "serverUpdate"}, s = {"L$0", "L$1", "L$2", "Z$0"})
    static final class C00751 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00751(Continuation<? super C00751> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.streamingInterfaceGetToken(null, false, this);
        }
    }

    static {
        d0<IdentityState> d0VarA = s0.a(IdentityState.NOT_INITIALIZED);
        _state = d0VarA;
        state = k.c(d0VarA);
        LogLevel default_log_level = Stumper.INSTANCE.getDEFAULT_LOG_LEVEL();
        logLevel = default_log_level;
        _logLevel = s0.a(default_log_level);
        flowResult = j0.b(0, 0, (oo0.a) null, 7, (Object) null);
    }

    public /* synthetic */ Identity(DIComponent dIComponent, DefaultConstructorMarker defaultConstructorMarker) {
        this(dIComponent);
    }

    public static /* synthetic */ Object attemptRecovery$IdentitySDK_release$default(Identity identity, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        return identity.attemptRecovery$IdentitySDK_release(telemetryEventKey, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:107:0x0255 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x025d A[Catch: all -> 0x02fd, Exception -> 0x0302, TRY_ENTER, TRY_LEAVE, TryCatch #14 {all -> 0x02fd, blocks: (B:67:0x023f, B:76:0x026a, B:73:0x025d, B:63:0x0214), top: B:110:0x0214 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0263 A[Catch: all -> 0x01e8, Exception -> 0x025a, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x01e8, blocks: (B:69:0x0255, B:75:0x0263, B:47:0x01e4), top: B:104:0x01e4 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object beginUXProxyFlow(LaunchDSLFlow launchDSLFlow, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, UXProxy uXProxy, Continuation<? super FlowResult> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        String str;
        Object objPostFlow$default;
        LaunchDSLFlow launchDSLFlow2;
        TelemetryEventKey telemetryEventKey2;
        IdentityOptions identityOptions2;
        UXProxy uXProxy2;
        ProxyFlowControl proxyFlowControl;
        String str2;
        String str3;
        Object obj;
        ProxyFlowControl andSet;
        TelemetryEventKey telemetryEventKey3;
        UXProxy uXProxy3;
        ServiceDSLResult serviceDSLResult;
        IdentityOptions identityOptions3;
        LaunchDSLFlow launchDSLFlow3;
        ProxyFlowControl proxyFlowControl2;
        Gson gsonCreateStandardGson$default;
        DSLResponse dslResponse;
        String json;
        Identity identity = this;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = identity.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = identity.new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objB = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "Beginning UXProxy flow", null, null, 12, null);
            DSLProvider dslProvider$IdentitySDK_release = identity.getDslProvider$IdentitySDK_release();
            anonymousClass2.L$0 = launchDSLFlow;
            anonymousClass2.L$1 = telemetryEventKey;
            anonymousClass2.L$2 = identityOptions;
            anonymousClass2.L$3 = uXProxy;
            anonymousClass2.label = 1;
            str = ")";
            objPostFlow$default = DSLProvider.postFlow$default(dslProvider$IdentitySDK_release, launchDSLFlow, telemetryEventKey, identityOptions, 0, null, null, null, null, null, null, anonymousClass2, 1016, null);
            if (objPostFlow$default != coroutine_suspended) {
                launchDSLFlow2 = launchDSLFlow;
                telemetryEventKey2 = telemetryEventKey;
                identityOptions2 = identityOptions;
                uXProxy2 = uXProxy;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ProxyFlowControl proxyFlowControl3 = (ProxyFlowControl) anonymousClass2.L$6;
                ProxyFlowControl proxyFlowControl4 = (ProxyFlowControl) anonymousClass2.L$5;
                serviceDSLResult = (ServiceDSLResult) anonymousClass2.L$4;
                uXProxy3 = (UXProxy) anonymousClass2.L$3;
                identityOptions3 = (IdentityOptions) anonymousClass2.L$2;
                TelemetryEventKey telemetryEventKey4 = (TelemetryEventKey) anonymousClass2.L$1;
                launchDSLFlow3 = (LaunchDSLFlow) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure(objB);
                    andSet = proxyFlowControl3;
                    str2 = "error(";
                    proxyFlowControl = proxyFlowControl4;
                    str3 = ")";
                    telemetryEventKey3 = telemetryEventKey4;
                    try {
                        gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
                        dslResponse = serviceDSLResult.getDslResponse();
                        if (gsonCreateStandardGson$default == null) {
                            try {
                                json = gsonCreateStandardGson$default.toJson(dslResponse);
                            } catch (Exception e) {
                                e = e;
                                telemetryEventKey2 = telemetryEventKey3;
                                proxyFlowControl2 = proxyFlowControl;
                                obj = null;
                                Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "UXProxy flow encountered exception: " + e.getMessage(), LogCategory.DSL, null, 8, null);
                                Telemetry telemetry$IdentitySDK_release = identity.getTelemetry$IdentitySDK_release();
                                TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                                TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                                String message = e.getMessage();
                                StringBuilder sb = new StringBuilder();
                                sb.append("flowException(");
                                sb.append(message);
                                String str4 = str3;
                                sb.append(str4);
                                Telemetry.appendCodes$default(telemetry$IdentitySDK_release, telemetryEventKey2, telemetryErrorCategory, telemetryErrorCode, sb.toString(), null, null, 48, null);
                                FlowResult.Error error = new FlowResult.Error(telemetryErrorCode, telemetryErrorCategory, str2 + e.getMessage() + str4);
                                d1.a(identity.activeFlowControl, proxyFlowControl2, obj);
                                Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Cleaned up FlowControl reference", null, null, 12, null);
                                return error;
                            }
                        } else {
                            json = GsonInstrumentation.toJson(gsonCreateStandardGson$default, dslResponse);
                        }
                        if (uXProxy3 != null) {
                            uXProxy3.show(proxyFlowControl, launchDSLFlow3.getValue(), json);
                        }
                        Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Waiting for UXProxy flow to complete...", null, null, 12, null);
                        c0<FlowResult> c0Var = flowResult;
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(launchDSLFlow3);
                        anonymousClass2.L$1 = telemetryEventKey3;
                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                        anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(uXProxy3);
                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(serviceDSLResult);
                        anonymousClass2.L$5 = proxyFlowControl;
                        anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(andSet);
                        anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(json);
                        anonymousClass2.label = 3;
                        objB = k.B(c0Var, anonymousClass2);
                        if (objB != coroutine_suspended) {
                            proxyFlowControl2 = proxyFlowControl;
                            FlowResult flowResult2 = (FlowResult) objB;
                            Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "UXProxy flow completed with result: " + Reflection.getOrCreateKotlinClass(flowResult2.getClass()).getSimpleName(), null, null, 12, null);
                            d1.a(identity.activeFlowControl, proxyFlowControl2, (Object) null);
                            Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Cleaned up FlowControl reference", null, null, 12, null);
                            return flowResult2;
                        }
                        return coroutine_suspended;
                    } catch (Exception e2) {
                        e = e2;
                        obj = null;
                        telemetryEventKey2 = telemetryEventKey3;
                        proxyFlowControl2 = proxyFlowControl;
                        Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "UXProxy flow encountered exception: " + e.getMessage(), LogCategory.DSL, null, 8, null);
                        Telemetry telemetry$IdentitySDK_release2 = identity.getTelemetry$IdentitySDK_release();
                        TelemetryErrorCategory telemetryErrorCategory2 = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                        TelemetryErrorCode telemetryErrorCode2 = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                        String message2 = e.getMessage();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("flowException(");
                        sb2.append(message2);
                        String str5 = str3;
                        sb2.append(str5);
                        Telemetry.appendCodes$default(telemetry$IdentitySDK_release2, telemetryEventKey2, telemetryErrorCategory2, telemetryErrorCode2, sb2.toString(), null, null, 48, null);
                        FlowResult.Error error2 = new FlowResult.Error(telemetryErrorCode2, telemetryErrorCategory2, str2 + e.getMessage() + str5);
                        d1.a(identity.activeFlowControl, proxyFlowControl2, obj);
                        Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Cleaned up FlowControl reference", null, null, 12, null);
                        return error2;
                    }
                } catch (Exception e3) {
                    e = e3;
                    str2 = "error(";
                    proxyFlowControl2 = proxyFlowControl4;
                    obj = null;
                    str3 = ")";
                    telemetryEventKey2 = telemetryEventKey4;
                    Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "UXProxy flow encountered exception: " + e.getMessage(), LogCategory.DSL, null, 8, null);
                    Telemetry telemetry$IdentitySDK_release3 = identity.getTelemetry$IdentitySDK_release();
                    TelemetryErrorCategory telemetryErrorCategory3 = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                    TelemetryErrorCode telemetryErrorCode3 = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                    String message3 = e.getMessage();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("flowException(");
                    sb3.append(message3);
                    String str6 = str3;
                    sb3.append(str6);
                    Telemetry.appendCodes$default(telemetry$IdentitySDK_release3, telemetryEventKey2, telemetryErrorCategory3, telemetryErrorCode3, sb3.toString(), null, null, 48, null);
                    FlowResult.Error error3 = new FlowResult.Error(telemetryErrorCode3, telemetryErrorCategory3, str2 + e.getMessage() + str6);
                    d1.a(identity.activeFlowControl, proxyFlowControl2, obj);
                    Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Cleaned up FlowControl reference", null, null, 12, null);
                    return error3;
                } catch (Throwable th) {
                    th = th;
                    proxyFlowControl2 = proxyFlowControl4;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                proxyFlowControl2 = (ProxyFlowControl) anonymousClass2.L$5;
                telemetryEventKey3 = (TelemetryEventKey) anonymousClass2.L$1;
                try {
                    ResultKt.throwOnFailure(objB);
                    str2 = "error(";
                    str3 = ")";
                    try {
                        FlowResult flowResult3 = (FlowResult) objB;
                        Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "UXProxy flow completed with result: " + Reflection.getOrCreateKotlinClass(flowResult3.getClass()).getSimpleName(), null, null, 12, null);
                        d1.a(identity.activeFlowControl, proxyFlowControl2, (Object) null);
                        Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Cleaned up FlowControl reference", null, null, 12, null);
                        return flowResult3;
                    } catch (Exception e4) {
                        e = e4;
                        obj = null;
                        telemetryEventKey2 = telemetryEventKey3;
                        try {
                            Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "UXProxy flow encountered exception: " + e.getMessage(), LogCategory.DSL, null, 8, null);
                            Telemetry telemetry$IdentitySDK_release4 = identity.getTelemetry$IdentitySDK_release();
                            TelemetryErrorCategory telemetryErrorCategory4 = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                            TelemetryErrorCode telemetryErrorCode4 = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                            String message4 = e.getMessage();
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append("flowException(");
                            sb4.append(message4);
                            String str7 = str3;
                            sb4.append(str7);
                            Telemetry.appendCodes$default(telemetry$IdentitySDK_release4, telemetryEventKey2, telemetryErrorCategory4, telemetryErrorCode4, sb4.toString(), null, null, 48, null);
                            FlowResult.Error error4 = new FlowResult.Error(telemetryErrorCode4, telemetryErrorCategory4, str2 + e.getMessage() + str7);
                            d1.a(identity.activeFlowControl, proxyFlowControl2, obj);
                            Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Cleaned up FlowControl reference", null, null, 12, null);
                            return error4;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        obj = null;
                        d1.a(identity.activeFlowControl, proxyFlowControl2, obj);
                        Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Cleaned up FlowControl reference", null, null, 12, null);
                        throw th;
                    }
                } catch (Exception e5) {
                    e = e5;
                    str2 = "error(";
                    obj = null;
                    str3 = ")";
                    telemetryEventKey2 = telemetryEventKey3;
                    Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "UXProxy flow encountered exception: " + e.getMessage(), LogCategory.DSL, null, 8, null);
                    Telemetry telemetry$IdentitySDK_release5 = identity.getTelemetry$IdentitySDK_release();
                    TelemetryErrorCategory telemetryErrorCategory5 = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                    TelemetryErrorCode telemetryErrorCode5 = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                    String message5 = e.getMessage();
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("flowException(");
                    sb5.append(message5);
                    String str8 = str3;
                    sb5.append(str8);
                    Telemetry.appendCodes$default(telemetry$IdentitySDK_release5, telemetryEventKey2, telemetryErrorCategory5, telemetryErrorCode5, sb5.toString(), null, null, 48, null);
                    FlowResult.Error error5 = new FlowResult.Error(telemetryErrorCode5, telemetryErrorCategory5, str2 + e.getMessage() + str8);
                    d1.a(identity.activeFlowControl, proxyFlowControl2, obj);
                    Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Cleaned up FlowControl reference", null, null, 12, null);
                    return error5;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            obj = null;
            d1.a(identity.activeFlowControl, proxyFlowControl2, obj);
            Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Cleaned up FlowControl reference", null, null, 12, null);
            throw th;
        }
        UXProxy uXProxy4 = (UXProxy) anonymousClass2.L$3;
        IdentityOptions identityOptions4 = (IdentityOptions) anonymousClass2.L$2;
        TelemetryEventKey telemetryEventKey5 = (TelemetryEventKey) anonymousClass2.L$1;
        LaunchDSLFlow launchDSLFlow4 = (LaunchDSLFlow) anonymousClass2.L$0;
        ResultKt.throwOnFailure(objB);
        uXProxy2 = uXProxy4;
        identityOptions2 = identityOptions4;
        str = ")";
        telemetryEventKey2 = telemetryEventKey5;
        launchDSLFlow2 = launchDSLFlow4;
        objPostFlow$default = objB;
        ServiceDSLResult serviceDSLResult2 = (ServiceDSLResult) objPostFlow$default;
        if (serviceDSLResult2.getError() != null) {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "DSL flow failed: " + serviceDSLResult2.getError(), null, null, 12, null);
            Telemetry telemetry$IdentitySDK_release6 = getTelemetry$IdentitySDK_release();
            TelemetryErrorCategory telemetryErrorCategory6 = TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR;
            TelemetryErrorCode telemetryErrorCode6 = TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE;
            Telemetry.appendCodes$default(telemetry$IdentitySDK_release6, telemetryEventKey2, telemetryErrorCategory6, telemetryErrorCode6, "error(dslLoad)", null, null, 48, null);
            return new FlowResult.Error(telemetryErrorCode6, telemetryErrorCategory6, "error(" + serviceDSLResult2.getError() + str);
        }
        String str9 = str;
        ProxyFlowControl proxyFlowControl5 = new ProxyFlowControl(getStumper$IdentitySDK_release(), getTelemetry$IdentitySDK_release(), getDslProvider$IdentitySDK_release(), getOidcHandler$IdentitySDK_release(), getSession$IdentitySDK_release(), getDefaultScope$IdentitySDK_release(), launchDSLFlow2, telemetryEventKey2, identityOptions2, getSiteConfigController$IdentitySDK_release(), getRecaptchaProvider$IdentitySDK_release(), getSessionProviderHolder$IdentitySDK_release());
        try {
            andSet = this.activeFlowControl.getAndSet(proxyFlowControl5);
            if (andSet != null) {
                try {
                    Stumper.w$default(getStumper$IdentitySDK_release(), TAG, "Replacing existing active FlowControl - previous flow may not have completed properly", null, null, 12, null);
                    try {
                        str2 = r4;
                        str3 = str9;
                        proxyFlowControl = proxyFlowControl5;
                        identity = this;
                        try {
                            try {
                                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "replace(activeFlowControl)", null, null, 54, null);
                            } catch (Exception e6) {
                                e = e6;
                                proxyFlowControl2 = proxyFlowControl;
                                obj = null;
                                Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "UXProxy flow encountered exception: " + e.getMessage(), LogCategory.DSL, null, 8, null);
                                Telemetry telemetry$IdentitySDK_release7 = identity.getTelemetry$IdentitySDK_release();
                                TelemetryErrorCategory telemetryErrorCategory7 = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                                TelemetryErrorCode telemetryErrorCode7 = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                                String message6 = e.getMessage();
                                StringBuilder sb6 = new StringBuilder();
                                sb6.append("flowException(");
                                sb6.append(message6);
                                String str10 = str3;
                                sb6.append(str10);
                                Telemetry.appendCodes$default(telemetry$IdentitySDK_release7, telemetryEventKey2, telemetryErrorCategory7, telemetryErrorCode7, sb6.toString(), null, null, 48, null);
                                FlowResult.Error error6 = new FlowResult.Error(telemetryErrorCode7, telemetryErrorCategory7, str2 + e.getMessage() + str10);
                                d1.a(identity.activeFlowControl, proxyFlowControl2, obj);
                                Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Cleaned up FlowControl reference", null, null, 12, null);
                                return error6;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            proxyFlowControl2 = proxyFlowControl;
                            obj = null;
                            d1.a(identity.activeFlowControl, proxyFlowControl2, obj);
                            Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Cleaned up FlowControl reference", null, null, 12, null);
                            throw th;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        str2 = r4;
                        identity = this;
                        str3 = str9;
                        proxyFlowControl = proxyFlowControl5;
                    } catch (Throwable th6) {
                        th = th6;
                        identity = this;
                        proxyFlowControl = proxyFlowControl5;
                        proxyFlowControl2 = proxyFlowControl;
                        obj = null;
                        d1.a(identity.activeFlowControl, proxyFlowControl2, obj);
                        Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Cleaned up FlowControl reference", null, null, 12, null);
                        throw th;
                    }
                } catch (Exception e8) {
                    e = e8;
                    str2 = r4;
                    identity = this;
                    str3 = str9;
                    proxyFlowControl = proxyFlowControl5;
                } catch (Throwable th7) {
                    th = th7;
                    proxyFlowControl = proxyFlowControl5;
                    identity = this;
                }
            } else {
                str2 = r4;
                identity = this;
                str3 = str9;
                proxyFlowControl = proxyFlowControl5;
            }
            try {
                try {
                    DSLResponse dslResponse2 = serviceDSLResult2.getDslResponse();
                    anonymousClass2.L$0 = launchDSLFlow2;
                    anonymousClass2.L$1 = telemetryEventKey2;
                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(identityOptions2);
                    anonymousClass2.L$3 = uXProxy2;
                    anonymousClass2.L$4 = serviceDSLResult2;
                    anonymousClass2.L$5 = proxyFlowControl;
                    anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(andSet);
                    anonymousClass2.label = 2;
                    if (proxyFlowControl.initializeWithFirstScreen$IdentitySDK_release(dslResponse2, anonymousClass2) != coroutine_suspended) {
                        telemetryEventKey3 = telemetryEventKey2;
                        uXProxy3 = uXProxy2;
                        serviceDSLResult = serviceDSLResult2;
                        identityOptions3 = identityOptions2;
                        launchDSLFlow3 = launchDSLFlow2;
                        gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
                        dslResponse = serviceDSLResult.getDslResponse();
                        if (gsonCreateStandardGson$default == null) {
                            json = gsonCreateStandardGson$default.toJson(dslResponse);
                        } else {
                            json = GsonInstrumentation.toJson(gsonCreateStandardGson$default, dslResponse);
                        }
                        if (uXProxy3 != null) {
                            uXProxy3.show(proxyFlowControl, launchDSLFlow3.getValue(), json);
                        }
                        Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Waiting for UXProxy flow to complete...", null, null, 12, null);
                        c0<FlowResult> c0Var2 = flowResult;
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(launchDSLFlow3);
                        anonymousClass2.L$1 = telemetryEventKey3;
                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                        anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(uXProxy3);
                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(serviceDSLResult);
                        anonymousClass2.L$5 = proxyFlowControl;
                        anonymousClass2.L$6 = SpillingKt.nullOutSpilledVariable(andSet);
                        anonymousClass2.L$7 = SpillingKt.nullOutSpilledVariable(json);
                        anonymousClass2.label = 3;
                        objB = k.B(c0Var2, anonymousClass2);
                        if (objB != coroutine_suspended) {
                            proxyFlowControl2 = proxyFlowControl;
                            FlowResult flowResult4 = (FlowResult) objB;
                            Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "UXProxy flow completed with result: " + Reflection.getOrCreateKotlinClass(flowResult4.getClass()).getSimpleName(), null, null, 12, null);
                            d1.a(identity.activeFlowControl, proxyFlowControl2, (Object) null);
                            Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Cleaned up FlowControl reference", null, null, 12, null);
                            return flowResult4;
                        }
                    }
                    return coroutine_suspended;
                } catch (Exception e9) {
                    e = e9;
                    obj = null;
                    proxyFlowControl2 = proxyFlowControl;
                    Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "UXProxy flow encountered exception: " + e.getMessage(), LogCategory.DSL, null, 8, null);
                    Telemetry telemetry$IdentitySDK_release8 = identity.getTelemetry$IdentitySDK_release();
                    TelemetryErrorCategory telemetryErrorCategory8 = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                    TelemetryErrorCode telemetryErrorCode8 = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                    String message7 = e.getMessage();
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append("flowException(");
                    sb7.append(message7);
                    String str11 = str3;
                    sb7.append(str11);
                    Telemetry.appendCodes$default(telemetry$IdentitySDK_release8, telemetryEventKey2, telemetryErrorCategory8, telemetryErrorCode8, sb7.toString(), null, null, 48, null);
                    FlowResult.Error error7 = new FlowResult.Error(telemetryErrorCode8, telemetryErrorCategory8, str2 + e.getMessage() + str11);
                    d1.a(identity.activeFlowControl, proxyFlowControl2, obj);
                    Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Cleaned up FlowControl reference", null, null, 12, null);
                    return error7;
                }
            } catch (Throwable th8) {
                th = th8;
                obj = null;
                proxyFlowControl2 = proxyFlowControl;
                d1.a(identity.activeFlowControl, proxyFlowControl2, obj);
                Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Cleaned up FlowControl reference", null, null, 12, null);
                throw th;
            }
        } catch (Exception e10) {
            e = e10;
            str2 = r4;
            identity = this;
            str3 = str9;
            obj = null;
            proxyFlowControl = proxyFlowControl5;
        } catch (Throwable th9) {
            th = th9;
            proxyFlowControl = proxyFlowControl5;
            identity = this;
            obj = null;
            proxyFlowControl2 = proxyFlowControl;
            d1.a(identity.activeFlowControl, proxyFlowControl2, obj);
            Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Cleaned up FlowControl reference", null, null, 12, null);
            throw th;
        }
    }

    private final String buildPageUrl(IdentityPage page, Map<String, String> queryParameters) {
        String detectedCountry = getSiteConfigHolder$IdentitySDK_release().getDetectedCountry();
        if (detectedCountry == null) {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Missing detected country", null, null, 12, null);
            detectedCountry = "US";
        }
        if (page instanceof IdentityPage.IdentityFlow) {
            detectedCountry = detectedCountry.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(detectedCountry, "toLowerCase(...)");
        }
        String strUiURL$default = com.disney.id.android.core.configuration.EnvironmentConfiguration.Companion.uiURL$default(com.disney.id.android.core.configuration.EnvironmentConfiguration.INSTANCE, getIdentityConfig$IdentitySDK_release().getEnvironment(), getIdentityConfig$IdentitySDK_release().getLanguage(), detectedCountry, getIdentityConfig$IdentitySDK_release().getClientId(), null, 16, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(UXProxyConstants.Telemetry.FLOW_KEY, page.getFlow());
        linkedHashMap.putAll(queryParameters);
        String strJoinToString$default = CollectionsKt.joinToString$default(linkedHashMap.entrySet(), "&", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.id.android.a
            public final Object invoke(Object obj) {
                return Identity.buildPageUrl$lambda$8((Map.Entry) obj);
            }
        }, 30, (Object) null);
        if (strJoinToString$default.length() <= 0) {
            return strUiURL$default;
        }
        return strUiURL$default + "?" + strJoinToString$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildPageUrl$lambda$8(Map.Entry entry) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(entry, "it");
        return URLEncoder.encode((String) entry.getKey(), "UTF-8") + "=" + URLEncoder.encode((String) entry.getValue(), "UTF-8");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean canDegradeGracefully() {
        return getSessionProviderHolder$IdentitySDK_release().get() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IdentitySDKError checkLoginState(IdentityPage flow, TelemetryEventKey eventKey) {
        boolean zIsLoggedIn = getSession$IdentitySDK_release().isLoggedIn();
        if (zIsLoggedIn && flow.getLoggedInRequirement() == LoggedInRequirement.NOT_LOGGED_IN) {
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, flow.getFlow() + " already logged in", null, null, 12, null);
            if (eventKey != null) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), eventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_ALREADY_LOGGED_IN, null, false, null, 56, null);
            }
            return new IdentitySDKError(IdentitySDKErrorCode.ALREADY_LOGGED_IN, "Attempted " + flow.getFlow() + " while already logged in.");
        }
        if (zIsLoggedIn || flow.getLoggedInRequirement() != LoggedInRequirement.LOGGED_IN) {
            return null;
        }
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, flow.getFlow() + " not logged in", null, null, 12, null);
        if (eventKey != null) {
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), eventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, null, false, null, 56, null);
        }
        return new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Attempted " + flow.getFlow() + " while not logged in.");
    }

    static /* synthetic */ IdentitySDKError checkLoginState$default(Identity identity, IdentityPage identityPage, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        return identity.checkLoginState(identityPage, telemetryEventKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void close() {
        f2.a.b(getStumper$IdentitySDK_release().getLogObserver(), (CancellationException) null, 1, (Object) null);
        getTelemetry$IdentitySDK_release().close();
        getSession$IdentitySDK_release().close();
    }

    private final IdentitySDKError createAndLogMissingGuestError(TelemetryEventKey telemetryEventKey) {
        getStumper$IdentitySDK_release().e(TAG, "Guest Handler not populated with Guest object", LogCategory.GUEST, new Throwable());
        if (telemetryEventKey != null) {
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(guest)", null, null, 48, null);
        }
        return new IdentitySDKError(IdentitySDKErrorCode.GUEST_MISSING, "GUEST_MISSING");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object generateMagicLink$default(Identity identity, String str, List list, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i & 4) != 0) {
            identityOptions = null;
        }
        return identity.generateMagicLink(str, (List<MagicLinkClaim>) list, identityOptions, (Continuation<? super APIResult<MagicLink>>) continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getConfigAndLoadGuest(p0 p0Var, TelemetryEventKey telemetryEventKey, Continuation<? super InitializationResult> continuation) {
        C00591 c00591;
        p0 p0Var2;
        boolean z;
        com.disney.id.android.core.guest.Guest guest;
        com.disney.id.android.core.token.Token token;
        if (continuation instanceof C00591) {
            c00591 = (C00591) continuation;
            int i = c00591.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00591.label = i - Integer.MIN_VALUE;
            } else {
                c00591 = new C00591(continuation);
            }
        } else {
            c00591 = new C00591(continuation);
        }
        Object obj = c00591.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00591.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            p0Var2 = p0Var;
            w0 w0VarB = i.b(p0Var2, (CoroutineContext) null, (r0) null, new Identity$getConfigAndLoadGuest$deferredSiteConfigResult$1(this, telemetryEventKey, null), 3, (Object) null);
            boolean zLoadGuestFromStorage = getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey);
            c00591.L$0 = p0Var2;
            c00591.L$1 = telemetryEventKey;
            c00591.L$2 = SpillingKt.nullOutSpilledVariable(w0VarB);
            c00591.Z$0 = zLoadGuestFromStorage;
            c00591.label = 1;
            Object objAwait = w0VarB.await(c00591);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objAwait;
            z = zLoadGuestFromStorage;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = c00591.Z$0;
            telemetryEventKey = (TelemetryEventKey) c00591.L$1;
            p0 p0Var3 = (p0) c00591.L$0;
            ResultKt.throwOnFailure(obj);
            p0Var2 = p0Var3;
        }
        SiteConfigResult siteConfigResult = (SiteConfigResult) obj;
        if (z && (guest = getSession$IdentitySDK_release().guest()) != null && (token = guest.getToken()) != null && token.needsRefresh$IdentitySDK_release(getServerTimeHolder$IdentitySDK_release().correctedNowMillis())) {
            i.d(p0Var2, (CoroutineContext) null, (r0) null, new Identity$getConfigAndLoadGuest$2$1(this, telemetryEventKey, null), 3, (Object) null);
        }
        return siteConfigResult.getSiteConfig() != null ? new InitializationResult(siteConfigResult.getSiteConfig(), null) : new InitializationResult(null, siteConfigResult.getError());
    }

    public static /* synthetic */ Object getConsentToken$default(Identity identity, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            identityOptions = null;
        }
        return identity.getConsentToken(identityOptions, continuation);
    }

    private final List<Detail> getDetails(List<NewsletterCampaign> newslettersList, boolean loggedIn, List<com.disney.id.android.core.guest.Marketing> guestMarketingArray) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        for (NewsletterCampaign newsletterCampaign : newslettersList) {
            String name = newsletterCampaign.getName();
            boolean zIsOptedIn = (!loggedIn || guestMarketingArray == null) ? false : isOptedIn(guestMarketingArray, name);
            Boolean bool = Boolean.TRUE;
            Boolean checked = newsletterCampaign.getChecked();
            Boolean boolValueOf = Boolean.valueOf(zIsOptedIn);
            String text = newsletterCampaign.getText();
            String textId = newsletterCampaign.getTextId();
            List<com.disney.id.android.model.PlainTextLink> links = newsletterCampaign.getLinks();
            if (links != null) {
                List<com.disney.id.android.model.PlainTextLink> list = links;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(SiteConfigExtensionsKt.toTextLink((com.disney.id.android.model.PlainTextLink) it.next()));
                }
            } else {
                arrayList = null;
            }
            arrayList2.add(new Detail(name, bool, checked, boolValueOf, text, textId, arrayList));
        }
        return arrayList2;
    }

    public static /* synthetic */ Object getEditableProfileFields$default(Identity identity, boolean z, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        return identity.getEditableProfileFields(z, identityOptions, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00de  */
    /* JADX WARN: Code duplicated, block: B:33:0x010f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object getEditableProfileFieldsInternal(boolean z, IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey, Continuation<? super APIResult<EditableProfileFieldsResult>> continuation) {
        C00611 c00611;
        TelemetryEventKey telemetryEventKey2;
        com.disney.id.android.core.guest.Guest guest;
        TelemetryEventKey telemetryEventKey3;
        SiteConfig siteConfig;
        if (continuation instanceof C00611) {
            c00611 = (C00611) continuation;
            int i = c00611.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00611.label = i - Integer.MIN_VALUE;
            } else {
                c00611 = new C00611(continuation);
            }
        } else {
            c00611 = new C00611(continuation);
        }
        Object obj = c00611.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00611.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!getSession$IdentitySDK_release().isLoggedIn()) {
                Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getEditableProfileFields failed - Not logged in", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, null, false, null, 56, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "NOT_LOGGED_IN"));
            }
            if (z) {
                com.disney.id.android.session.Session session$IdentitySDK_release = getSession$IdentitySDK_release();
                c00611.L$0 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c00611.L$1 = telemetryEventKey;
                c00611.Z$0 = z;
                c00611.label = 1;
                Object objRefreshGuest = session$IdentitySDK_release.refreshGuest(identityOptions, telemetryEventKey, c00611);
                if (objRefreshGuest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objRefreshGuest;
                telemetryEventKey3 = telemetryEventKey;
            } else {
                telemetryEventKey2 = telemetryEventKey;
                guest = getSession$IdentitySDK_release().guest();
            }
            if (guest == null) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(guest)", false, null, 48, null);
                return new APIResult(null, createAndLogMissingGuestError(null));
            }
            siteConfig = getSiteConfigHolder$IdentitySDK_release().getSiteConfig();
            if (siteConfig == null) {
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "getEditableProfileFields failed - Missing site config", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_CONFIG_READ_ERROR, "missing(siteConfig)", false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_CONFIG, "missing(siteConfig)"));
            }
            Map<String, ? extends Object> mapBuildEditableProfileFieldsCanonicalJson = EditableProfileFieldExtensionsKt.buildEditableProfileFieldsCanonicalJson(guest, siteConfig);
            List<EditableProfileField> listFromCanonicalJson$IdentitySDK_release = EditableProfileField.INSTANCE.fromCanonicalJson$IdentitySDK_release(mapBuildEditableProfileFieldsCanonicalJson);
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
            return new APIResult(new EditableProfileFieldsResult(listFromCanonicalJson$IdentitySDK_release, mapBuildEditableProfileFieldsCanonicalJson), null);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        telemetryEventKey3 = (TelemetryEventKey) c00611.L$1;
        ResultKt.throwOnFailure(obj);
        guest = ((ServiceGuestResult) obj).getGuest();
        telemetryEventKey2 = telemetryEventKey3;
        if (guest == null) {
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(guest)", false, null, 48, null);
            return new APIResult(null, createAndLogMissingGuestError(null));
        }
        siteConfig = getSiteConfigHolder$IdentitySDK_release().getSiteConfig();
        if (siteConfig == null) {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "getEditableProfileFields failed - Missing site config", null, null, 12, null);
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_CONFIG_READ_ERROR, "missing(siteConfig)", false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_CONFIG, "missing(siteConfig)"));
        }
        Map<String, ? extends Object> mapBuildEditableProfileFieldsCanonicalJson2 = EditableProfileFieldExtensionsKt.buildEditableProfileFieldsCanonicalJson(guest, siteConfig);
        List<EditableProfileField> listFromCanonicalJson$IdentitySDK_release2 = EditableProfileField.INSTANCE.fromCanonicalJson$IdentitySDK_release(mapBuildEditableProfileFieldsCanonicalJson2);
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
        return new APIResult(new EditableProfileFieldsResult(listFromCanonicalJson$IdentitySDK_release2, mapBuildEditableProfileFieldsCanonicalJson2), null);
    }

    public static /* synthetic */ Object getGuest$default(Identity identity, boolean z, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        return identity.getGuest(z, identityOptions, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:38:0x0132  */
    /* JADX WARN: Code duplicated, block: B:39:0x0137  */
    /* JADX WARN: Code duplicated, block: B:41:0x013a  */
    /* JADX WARN: Code duplicated, block: B:42:0x013c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0146 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0148  */
    /* JADX WARN: Code duplicated, block: B:47:0x0152  */
    /* JADX WARN: Code duplicated, block: B:48:0x015b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0163  */
    /* JADX WARN: Code duplicated, block: B:54:0x016d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0172  */
    /* JADX WARN: Code duplicated, block: B:59:0x017f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0185  */
    /* JADX WARN: Code duplicated, block: B:62:0x0188  */
    /* JADX WARN: Code duplicated, block: B:65:0x018f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0198  */
    /* JADX WARN: Code duplicated, block: B:68:0x019c  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object getGuestInternal(boolean z, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, Continuation<? super APIResult<com.disney.id.android.core.guest.Guest>> continuation) {
        C00621 c00621;
        TelemetryEventKey telemetryEventKey2;
        Ref.ObjectRef objectRef;
        APIResult aPIResult;
        Ref.ObjectRef objectRef2;
        Identity identity;
        boolean z2;
        APIResult aPIResult2;
        TelemetryEventKey telemetryEventKey3;
        IdentitySDKError error;
        IdentitySDKErrorCode code;
        int i;
        Object obj;
        InternalSDKError.ResponseError responseError;
        TelemetryErrorCategory apiTelemetryCategory;
        InternalSDKError internalSDKError;
        TelemetryErrorCategory apiTelemetryCategory2;
        String str;
        APIResult aPIResult3;
        boolean z3 = z;
        if (continuation instanceof C00621) {
            c00621 = (C00621) continuation;
            int i2 = c00621.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00621.label = i2 - Integer.MIN_VALUE;
            } else {
                c00621 = new C00621(continuation);
            }
        } else {
            c00621 = new C00621(continuation);
        }
        C00621 c00622 = c00621;
        Object objRefreshGuest = c00622.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c00622.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objRefreshGuest);
            telemetryEventKey2 = telemetryEventKey;
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "forceRefreshRequested(" + z3 + ")", null, null, 54, null);
            objectRef = new Ref.ObjectRef();
            if (!getSession$IdentitySDK_release().isLoggedIn()) {
                Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getGuest failed - Not logged in", null, null, 12, null);
                aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "NOT_LOGGED_IN"));
            } else if (z3) {
                com.disney.id.android.session.Session session$IdentitySDK_release = getSession$IdentitySDK_release();
                c00622.L$0 = telemetryEventKey2;
                c00622.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c00622.L$2 = objectRef;
                c00622.L$3 = this;
                c00622.Z$0 = z3;
                c00622.I$0 = 0;
                c00622.label = 1;
                objRefreshGuest = session$IdentitySDK_release.refreshGuest(identityOptions, telemetryEventKey2, c00622);
                if (objRefreshGuest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef2 = objectRef;
                identity = this;
            } else {
                com.disney.id.android.core.guest.Guest guest = getSession$IdentitySDK_release().guest();
                aPIResult = guest != null ? new APIResult(guest.exposedCopy$IdentitySDK_release(), null) : new APIResult(null, createAndLogMissingGuestError(telemetryEventKey2));
            }
            z2 = z3;
            aPIResult2 = aPIResult;
            telemetryEventKey3 = telemetryEventKey2;
            error = aPIResult2.getError();
            if (error != null) {
                code = error.getCode();
            } else {
                code = null;
            }
            if (code == null) {
                i = -1;
            } else {
                i = WhenMappings.$EnumSwitchMapping$0[code.ordinal()];
            }
            if (i != 1) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, null, false, null, 56, null);
                return aPIResult2;
            }
            if (i != 2) {
                obj = objectRef.element;
                if (obj instanceof InternalSDKError.ResponseError) {
                    responseError = (InternalSDKError.ResponseError) obj;
                } else {
                    responseError = null;
                }
                Telemetry telemetry$IdentitySDK_release = getTelemetry$IdentitySDK_release();
                if (responseError != null) {
                    apiTelemetryCategory = GraphErrorCodeKt.toApiTelemetryCategory(responseError, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR);
                } else {
                    apiTelemetryCategory = null;
                }
                Telemetry.finishEvent$default(telemetry$IdentitySDK_release, telemetryEventKey3, apiTelemetryCategory, responseError != null ? GraphErrorCodeKt.toApiTelemetryCode(responseError, TelemetryErrorCode.ERROR_CODE_GUEST_MISSING) : null, "localCopyReturned(false)", z2, null, 32, null);
                return aPIResult2;
            }
            Telemetry telemetry$IdentitySDK_release2 = getTelemetry$IdentitySDK_release();
            internalSDKError = (InternalSDKError) objectRef.element;
            if (internalSDKError != null) {
                apiTelemetryCategory2 = GraphErrorCodeKt.toApiTelemetryCategory(internalSDKError, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR);
            } else {
                apiTelemetryCategory2 = null;
            }
            InternalSDKError internalSDKError2 = (InternalSDKError) objectRef.element;
            TelemetryErrorCode apiTelemetryCode = internalSDKError2 != null ? GraphErrorCodeKt.toApiTelemetryCode(internalSDKError2, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE) : null;
            if (z2) {
                str = "localCopyReturned(false)";
            } else {
                str = "localCopyReturned(true)";
            }
            Telemetry.finishEvent$default(telemetry$IdentitySDK_release2, telemetryEventKey3, apiTelemetryCategory2, apiTelemetryCode, str, z2, null, 32, null);
            return aPIResult2;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z3 = c00622.Z$0;
        Identity identity2 = (Identity) c00622.L$3;
        Ref.ObjectRef objectRef3 = (Ref.ObjectRef) c00622.L$2;
        TelemetryEventKey telemetryEventKey4 = (TelemetryEventKey) c00622.L$0;
        ResultKt.throwOnFailure(objRefreshGuest);
        identity = identity2;
        telemetryEventKey2 = telemetryEventKey4;
        objectRef2 = objectRef3;
        ServiceGuestResult serviceGuestResult = (ServiceGuestResult) objRefreshGuest;
        InternalSDKError error2 = serviceGuestResult.getError();
        if (error2 != null) {
            objectRef2.element = error2;
            aPIResult3 = new APIResult(null, InternalSDKErrorKt.toIdentitySDKError(error2));
        } else {
            com.disney.id.android.core.guest.Guest guest2 = serviceGuestResult.getGuest();
            aPIResult3 = guest2 != null ? new APIResult(guest2.exposedCopy$IdentitySDK_release(), null, 2, null) : new APIResult(null, identity.createAndLogMissingGuestError(telemetryEventKey2));
        }
        z2 = z3;
        aPIResult2 = aPIResult3;
        telemetryEventKey3 = telemetryEventKey2;
        objectRef = objectRef2;
        error = aPIResult2.getError();
        if (error != null) {
            code = error.getCode();
        } else {
            code = null;
        }
        if (code == null) {
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[code.ordinal()];
        }
        if (i != 1) {
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, null, false, null, 56, null);
            return aPIResult2;
        }
        if (i != 2) {
            obj = objectRef.element;
            if (obj instanceof InternalSDKError.ResponseError) {
                responseError = (InternalSDKError.ResponseError) obj;
            } else {
                responseError = null;
            }
            Telemetry telemetry$IdentitySDK_release3 = getTelemetry$IdentitySDK_release();
            if (responseError != null) {
                apiTelemetryCategory = GraphErrorCodeKt.toApiTelemetryCategory(responseError, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR);
            } else {
                apiTelemetryCategory = null;
            }
            Telemetry.finishEvent$default(telemetry$IdentitySDK_release3, telemetryEventKey3, apiTelemetryCategory, responseError != null ? GraphErrorCodeKt.toApiTelemetryCode(responseError, TelemetryErrorCode.ERROR_CODE_GUEST_MISSING) : null, "localCopyReturned(false)", z2, null, 32, null);
            return aPIResult2;
        }
        Telemetry telemetry$IdentitySDK_release4 = getTelemetry$IdentitySDK_release();
        internalSDKError = (InternalSDKError) objectRef.element;
        if (internalSDKError != null) {
            apiTelemetryCategory2 = GraphErrorCodeKt.toApiTelemetryCategory(internalSDKError, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR);
        } else {
            apiTelemetryCategory2 = null;
        }
        InternalSDKError internalSDKError3 = (InternalSDKError) objectRef.element;
        TelemetryErrorCode apiTelemetryCode2 = internalSDKError3 != null ? GraphErrorCodeKt.toApiTelemetryCode(internalSDKError3, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE) : null;
        if (z2) {
            str = "localCopyReturned(false)";
        } else {
            str = "localCopyReturned(true)";
        }
        Telemetry.finishEvent$default(telemetry$IdentitySDK_release4, telemetryEventKey3, apiTelemetryCategory2, apiTelemetryCode2, str, z2, null, 32, null);
        return aPIResult2;
    }

    static /* synthetic */ Object getGuestInternal$default(Identity identity, boolean z, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            identityOptions = null;
        }
        return identity.getGuestInternal(z, telemetryEventKey, identityOptions, continuation);
    }

    private final UpdateGuestRequest getGuestUpdateBody(InlineNewsletterDetail newsletter, String eTag, IdentityOptions options) {
        ArrayList arrayList;
        List<Detail> details = newsletter.getDetails();
        if (details != null) {
            List<Detail> list = details;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Detail detail : list) {
                arrayList2.add(new MarketingStatus(detail.getCode(), detail.getChecked()));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return new UpdateGuestRequest(arrayList, eTag, options != null ? options.getReportingSource$IdentitySDK_release() : null, null, 8, null);
    }

    public static /* synthetic */ Object getInlineNewsletters$default(Identity identity, String str, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        return identity.getInlineNewsletters(str, identityOptions, continuation);
    }

    public static /* synthetic */ Object getMobilePhoneNumber$default(Identity identity, boolean z, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        return identity.getMobilePhoneNumber(z, identityOptions, continuation);
    }

    @Named(DIModule.SECURE_STORAGE)
    public static /* synthetic */ void getSecureStorage$IdentitySDK_release$annotations() {
    }

    public static /* synthetic */ Object getToken$default(Identity identity, IdentityOptions identityOptions, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            identityOptions = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return identity.getToken(identityOptions, z, continuation);
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static /* synthetic */ void getUnsecureStorage$IdentitySDK_release$annotations() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final /* synthetic */ <T> APIResult<T> handleFlowResult(FlowResult flowResult2, TelemetryEventKey eventKey) throws NoWhenBranchMatchedException {
        String str;
        Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult2.getFlow() + " *****", null, null, 12, null);
        if (!(flowResult2 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult2, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult2, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult2, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult2, FlowResult.EmailVerificationSuccess.INSTANCE)) {
            if (flowResult2 instanceof FlowResult.NewslettersSuccess) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), eventKey, null, null, null, false, null, 62, null);
                com.disney.id.android.model.NewslettersResult newsletters = ((FlowResult.NewslettersSuccess) flowResult2).getNewsletters();
                Intrinsics.reifiedOperationMarker(1, "T");
                return new APIResult<>(newsletters, null);
            }
            if (flowResult2 instanceof FlowResult.UserCancelled) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), eventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                return new APIResult<>(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
            }
            if (flowResult2 instanceof FlowResult.Timeout) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), eventKey, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                return new APIResult<>(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
            }
            if (!(flowResult2 instanceof FlowResult.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            FlowResult.Error error = (FlowResult.Error) flowResult2;
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), eventKey, error.getCategory(), error.getCode(), error.getData(), false, null, 48, null);
            return new APIResult<>(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error.getCode())));
        }
        getSession$IdentitySDK_release().loadGuestFromStorage(eventKey);
        com.disney.id.android.core.guest.Guest guest = getSession$IdentitySDK_release().guest();
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release = guest != null ? guest.exposedCopy$IdentitySDK_release() : null;
        if (guestExposedCopy$IdentitySDK_release != null) {
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), eventKey, null, null, null, false, null, 62, null);
            GuestResult guestResult = new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess);
            Intrinsics.reifiedOperationMarker(1, "T");
            return new APIResult<>(guestResult, null);
        }
        if (flowResult2 instanceof FlowResult.ProfileSuccess) {
            str = BridgeResult.PROFILE_FAILURE;
        } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
            str = BridgeResult.REAUTH_FAILURE;
        } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
            str = BridgeResult.REGISTER_FAILURE;
        } else {
            str = flowResult2 instanceof FlowResult.EmailVerificationSuccess ? BridgeResult.EMAIL_VERIFICATION_FAILURE : BridgeResult.LOGIN_FAILURE;
        }
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), eventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str + ")", false, null, 48, null);
        return new APIResult<>(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object identityGetToken(IdentityOptions identityOptions, boolean z, Continuation<? super APIResult<com.disney.id.android.core.token.Token>> continuation) {
        C00651 c00651;
        Identity identity;
        boolean z2;
        TelemetryEventKey telemetryEventKey;
        com.disney.id.android.core.token.Token token;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        if (continuation instanceof C00651) {
            c00651 = (C00651) continuation;
            int i = c00651.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00651.label = i - Integer.MIN_VALUE;
                identity = this;
            } else {
                identity = this;
                c00651 = identity.new C00651(continuation);
            }
        } else {
            identity = this;
            c00651 = identity.new C00651(continuation);
        }
        C00651 c00652 = c00651;
        Object objRefreshTokenInStorage$default = c00652.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00652.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRefreshTokenInStorage$default);
            Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "getToken // serverUpdate = " + z, null, null, 12, null);
            IdentityOptions defaultOptions = identity.getDefaultOptions();
            IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identity.getTelemetry$IdentitySDK_release(), null, EventAction.API_GET_TOKEN, null, null, null, false, null, identityOptions2, 125, null);
            Telemetry telemetry$IdentitySDK_release = identity.getTelemetry$IdentitySDK_release();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("serverUpdate(%b)", Arrays.copyOf(new Object[]{Boxing.boxBoolean(z)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            Telemetry.appendCodes$default(telemetry$IdentitySDK_release, telemetryEventKeyStartEvent$default, null, null, str, null, null, 54, null);
            if (!identity.getSession$IdentitySDK_release().isLoggedIn()) {
                Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "getToken failed - Not logged in", null, null, 12, null);
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, null, z, null, 40, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Called getToken while not logged in"));
            }
            if (!z) {
                com.disney.id.android.core.guest.Guest guest = identity.getSession$IdentitySDK_release().guest();
                if (guest == null || (token = guest.getToken()) == null) {
                    Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "error getting token", null, null, 12, null);
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_MISSING_TOKEN, null, true, null, 40, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "Guest was missing token"));
                }
                if (!token.needsRefresh$IdentitySDK_release(identity.getServerTimeHolder$IdentitySDK_release().correctedNowMillis())) {
                    Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "getToken complete with local token", null, null, 12, null);
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, null, false, token.getScope(), 30, null);
                    return new APIResult(token.exposedCopy$IdentitySDK_release(), null, 2, null);
                }
                Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "getToken going to server", null, null, 12, null);
            }
            com.disney.id.android.session.Session session$IdentitySDK_release = identity.getSession$IdentitySDK_release();
            c00652.L$0 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c00652.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions2);
            c00652.L$2 = telemetryEventKeyStartEvent$default;
            c00652.Z$0 = z;
            c00652.label = 1;
            objRefreshTokenInStorage$default = com.disney.id.android.session.Session.refreshTokenInStorage$default(session$IdentitySDK_release, telemetryEventKeyStartEvent$default, "source(getToken)", null, z, c00652, 4, null);
            if (objRefreshTokenInStorage$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            z2 = z;
            telemetryEventKey = telemetryEventKeyStartEvent$default;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z3 = c00652.Z$0;
            TelemetryEventKey telemetryEventKey2 = (TelemetryEventKey) c00652.L$2;
            ResultKt.throwOnFailure(objRefreshTokenInStorage$default);
            z2 = z3;
            telemetryEventKey = telemetryEventKey2;
        }
        com.disney.id.android.core.token.Token token2 = ((TokenResult) objRefreshTokenInStorage$default).getToken();
        if (token2 != null) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, z2, token2.getScope(), 14, null);
            return new APIResult(token2.exposedCopy$IdentitySDK_release(), null, 2, null);
        }
        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_MISSING_TOKEN, "missing(token)", false, null, 48, null);
        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "Refresh Token Result was missing actual token"));
    }

    static /* synthetic */ Object identityGetToken$default(Identity identity, IdentityOptions identityOptions, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            identityOptions = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return identity.identityGetToken(identityOptions, z, continuation);
    }

    private final boolean isAllOptedIn(List<com.disney.id.android.core.guest.Marketing> guestMarketingArray, List<NewsletterCampaign> newslettersList) {
        Iterator<NewsletterCampaign> it = newslettersList.iterator();
        while (it.hasNext()) {
            if (!isOptedIn(guestMarketingArray, it.next().getName())) {
                return false;
            }
        }
        return true;
    }

    private final boolean isOptedIn(List<com.disney.id.android.core.guest.Marketing> guestMarketingArray, String newsletterName) {
        for (com.disney.id.android.core.guest.Marketing marketing : guestMarketingArray) {
            if (Intrinsics.areEqual(marketing.getCode(), newsletterName)) {
                Boolean subscribed = marketing.getSubscribed();
                if (subscribed == null) {
                    break;
                }
                return subscribed.booleanValue();
            }
        }
        return false;
    }

    public static /* synthetic */ Object launchEmailVerification$default(Identity identity, Context context, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        return identity.launchEmailVerification(context, identityOptions, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void launchIdentity(Context context, IdentityPage page, TelemetryEventKey apiEventKey, Map<String, String> queryParameters, IdentityOptions identityOptions, OrchestrationResponse<CheckAuthorizationResponse> ppuData) throws NoWhenBranchMatchedException {
        EventAction eventAction;
        String str;
        String str2;
        int iIntValue;
        GsonUtils.Companion companion;
        Integer overrideActivityFlagValue;
        GsonUtils.Companion companion2 = GsonUtils.INSTANCE;
        Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(companion2, false, false, false, 7, null);
        if (page instanceof IdentityPage.EmailVerification) {
            eventAction = EventAction.EVENT_LAUNCH_EMAIL_VERIFICATION;
            str = "email-verification";
        } else if (page instanceof IdentityPage.IdentityFlow) {
            eventAction = EventAction.EVENT_LAUNCH_IDENTITYFLOW;
            str = BridgeResult.LOGIN;
        } else if (page instanceof IdentityPage.Newsletters) {
            eventAction = EventAction.EVENT_LAUNCH_NEWSLETTERS;
            str = BridgeResult.NEWSLETTERS;
        } else if (page instanceof IdentityPage.Profile) {
            eventAction = EventAction.EVENT_LAUNCH_PROFILE;
            str = "profile";
        } else if (page instanceof IdentityPage.Reauth) {
            eventAction = EventAction.EVENT_LAUNCH_REAUTH;
            str = BridgeResult.REAUTH;
        } else {
            if (!(page instanceof IdentityPage.Ppu)) {
                throw new NoWhenBranchMatchedException();
            }
            eventAction = EventAction.EVENT_LAUNCH_PPU;
            str = BridgeResult.PPU;
        }
        String str3 = str;
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), apiEventKey.getConversationId(), eventAction, null, null, null, false, null, identityOptions, 124, null);
        String json = gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.toJson(apiEventKey) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, apiEventKey);
        String json2 = gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.toJson(telemetryEventKeyStartEvent$default) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, telemetryEventKeyStartEvent$default);
        String strBuildPageUrl = buildPageUrl(page, queryParameters);
        if (identityOptions == null || (overrideActivityFlagValue = identityOptions.getOverrideActivityFlagValue()) == null) {
            str2 = strBuildPageUrl;
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "activity flag new task", null, null, 12, null);
            iIntValue = 268435456;
        } else {
            int iIntValue2 = overrideActivityFlagValue.intValue();
            String activityFlags = IntegerExtensionsKt.toActivityFlags(iIntValue2);
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "added activity flags " + activityFlags, null, null, 12, null);
            str2 = strBuildPageUrl;
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), apiEventKey, null, null, "overrideActivityFlags(" + iIntValue2 + "), flagNames(" + activityFlags + ")", null, null, 54, null);
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, "overrideActivityFlags(" + iIntValue2 + "), flagNames(" + activityFlags + ")", null, null, 54, null);
            iIntValue = overrideActivityFlagValue.intValue();
        }
        Intent intent = new Intent(context, (Class<?>) IdentityActivity.class);
        intent.setFlags(iIntValue);
        intent.setPackage(context.getPackageName());
        if (identityOptions != null) {
            companion = companion2;
            Gson gsonCreateStandardGson$default2 = GsonUtils.Companion.createStandardGson$default(companion, false, false, false, 7, null);
            intent.putExtra(IdentityActivity.OPTIONAL_CONFIGS, gsonCreateStandardGson$default2 == null ? gsonCreateStandardGson$default2.toJson(identityOptions) : GsonInstrumentation.toJson(gsonCreateStandardGson$default2, identityOptions));
        } else {
            companion = companion2;
        }
        if (ppuData != null) {
            Gson gsonCreateStandardGson$default3 = GsonUtils.Companion.createStandardGson$default(companion, false, false, false, 7, null);
            intent.putExtra(IdentityActivity.PPU_DATA_KEY, gsonCreateStandardGson$default3 == null ? gsonCreateStandardGson$default3.toJson(ppuData) : GsonInstrumentation.toJson(gsonCreateStandardGson$default3, ppuData));
        }
        intent.putExtra(IdentityActivity.PAGE_URL, str2);
        intent.putExtra(IdentityActivity.API_EVENT_KEY_EXTRA, json);
        intent.putExtra(IdentityActivity.LAUNCH_EVENT_KEY_EXTRA, json2);
        intent.putExtra(IdentityActivity.FLOW_KEY, str3);
        RegisteredDevice registeredDevice = getDeviceHolder$IdentitySDK_release().get();
        if (registeredDevice != null) {
            intent.putExtra(IdentityActivity.DEVICE_ID_KEY, registeredDevice.getDeviceId());
            intent.putExtra(IdentityActivity.DEVICE_GRANT_KEY, registeredDevice.getAssertion());
        }
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void launchIdentity$default(Identity identity, Context context, IdentityPage identityPage, TelemetryEventKey telemetryEventKey, Map map, IdentityOptions identityOptions, OrchestrationResponse orchestrationResponse, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 16) != 0) {
            identityOptions = null;
        }
        if ((i & 32) != 0) {
            orchestrationResponse = null;
        }
        identity.launchIdentity(context, identityPage, telemetryEventKey, map, identityOptions, orchestrationResponse);
    }

    public static /* synthetic */ Object launchIdentityFlow$default(Identity identity, Context context, IdentityOptions identityOptions, UXProxy uXProxy, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        if ((i & 4) != 0) {
            uXProxy = null;
        }
        return identity.launchIdentityFlow(context, identityOptions, uXProxy, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:162:0x0656  */
    /* JADX WARN: Code duplicated, block: B:165:0x066a  */
    /* JADX WARN: Code duplicated, block: B:166:0x066c  */
    /* JADX WARN: Code duplicated, block: B:169:0x0677  */
    /* JADX WARN: Code duplicated, block: B:171:0x067a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x067c  */
    /* JADX WARN: Code duplicated, block: B:173:0x0681  */
    /* JADX WARN: Code duplicated, block: B:176:0x0686  */
    /* JADX WARN: Code duplicated, block: B:177:0x068a  */
    /* JADX WARN: Code duplicated, block: B:180:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:181:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:183:0x06af  */
    /* JADX WARN: Code duplicated, block: B:186:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:188:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:190:0x070e  */
    /* JADX WARN: Code duplicated, block: B:192:0x075e  */
    /* JADX WARN: Code duplicated, block: B:221:0x0843  */
    /* JADX WARN: Code duplicated, block: B:222:0x0848  */
    /* JADX WARN: Code duplicated, block: B:224:0x084b  */
    /* JADX WARN: Code duplicated, block: B:226:0x0872  */
    /* JADX WARN: Code duplicated, block: B:228:0x0878  */
    /* JADX WARN: Code duplicated, block: B:229:0x087b  */
    /* JADX WARN: Code duplicated, block: B:231:0x087f  */
    /* JADX WARN: Code duplicated, block: B:232:0x0882  */
    /* JADX WARN: Code duplicated, block: B:234:0x0886  */
    /* JADX WARN: Code duplicated, block: B:235:0x0889  */
    /* JADX WARN: Code duplicated, block: B:237:0x088d  */
    /* JADX WARN: Code duplicated, block: B:238:0x0890  */
    /* JADX WARN: Code duplicated, block: B:241:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:243:0x091f  */
    /* JADX WARN: Code duplicated, block: B:272:0x0a0f  */
    /* JADX WARN: Code duplicated, block: B:273:0x0a14  */
    /* JADX WARN: Code duplicated, block: B:275:0x0a17  */
    /* JADX WARN: Code duplicated, block: B:277:0x0a3f  */
    /* JADX WARN: Code duplicated, block: B:279:0x0a45  */
    /* JADX WARN: Code duplicated, block: B:280:0x0a48  */
    /* JADX WARN: Code duplicated, block: B:282:0x0a4c  */
    /* JADX WARN: Code duplicated, block: B:283:0x0a4f  */
    /* JADX WARN: Code duplicated, block: B:285:0x0a53  */
    /* JADX WARN: Code duplicated, block: B:286:0x0a56  */
    /* JADX WARN: Code duplicated, block: B:288:0x0a5a  */
    /* JADX WARN: Code duplicated, block: B:289:0x0a5d  */
    /* JADX WARN: Code duplicated, block: B:81:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:82:0x02bf  */
    /* JADX WARN: Instruction removed from duplicated block: B:190:0x070e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:241:0x08c4, please report this as an issue */
    private final /* synthetic */ <T> Object launchInnerFlow(Context context, IdentityPage identityPage, EventAction eventAction, IdentityOptions identityOptions, UXProxy uXProxy, String str, Continuation<? super APIResult<T>> continuation) throws Throwable {
        TelemetryEventKey telemetryEventKey;
        TelemetryEventKey telemetryEventKey2;
        boolean z;
        Gson gsonCreateStandardGson$default;
        String str2;
        IdentityOptions identityOptions2;
        LinkedHashMap linkedHashMap;
        int i;
        DefaultConstructorMarker defaultConstructorMarker;
        String str3;
        TelemetryEventKey telemetryEventKey3;
        String str4;
        TelemetryEventKey telemetryEventKey4;
        String str5;
        String str6;
        FlowResult flowResult2;
        com.disney.id.android.core.guest.Guest guest;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release;
        String str7;
        DefaultConstructorMarker platform;
        TelemetryEventKey telemetryEventKey5;
        String str8;
        FlowResult flowResult3;
        com.disney.id.android.core.guest.Guest guest2;
        DefaultConstructorMarker defaultConstructorMarkerExposedCopy$IdentitySDK_release;
        String str9;
        DefaultConstructorMarker suppressCreateAccount$IdentitySDK_release;
        String str10;
        String str11;
        DefaultConstructorMarker suppressCreateAccount$IdentitySDK_release2;
        IdentityOptions.DisplayOptions displayOptions;
        String str12;
        TelemetryEventKey telemetryEventKey6;
        APIResult aPIResult;
        String loginValue;
        Map mapMapOf;
        String json;
        IdentityOptions.DisplayOptions displayOptions2;
        Boolean darkTheme;
        com.disney.id.android.model.AgeBand ageBand;
        com.disney.id.android.core.guest.Profile profile;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        Identity identity = this;
        Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str, null, null, 12, null);
        IdentityOptions defaultOptions = identity.getDefaultOptions();
        IdentityOptions identityOptions3 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
        IdentityOptions identityOptions4 = identityOptions3;
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identity.getTelemetry$IdentitySDK_release(), null, eventAction, "loginValueProvided(" + ((identityOptions3 != null ? identityOptions3.getLoginValue() : null) != null) + ")", null, null, false, null, identityOptions4, 121, null);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        identity.getBiometrics$IdentitySDK_release().setBiometricBypassCancelled(false);
        identity.getBiometrics$IdentitySDK_release().setBiometricAuthenticated(false);
        identity.getBiometrics$IdentitySDK_release().setCredentialsSentToPage(false);
        IdentitySDKError identitySDKErrorCheckLoginState = identity.checkLoginState(identityPage, telemetryEventKeyStartEvent$default);
        if (identitySDKErrorCheckLoginState != null) {
            return new APIResult(null, identitySDKErrorCheckLoginState);
        }
        if (!(identityPage instanceof IdentityPage.Newsletters)) {
            telemetryEventKey = telemetryEventKeyStartEvent$default;
            if (identityPage instanceof IdentityPage.EmailVerification) {
                com.disney.id.android.core.guest.Guest guest3 = identity.getSession$IdentitySDK_release().guest();
                if (guest3 == null) {
                    Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "Missing guest", null, null, 12, null);
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(guest)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "missing(guest)"));
                }
                com.disney.id.android.core.guest.Profile profile2 = guest3.getProfile();
                if (profile2 == null) {
                    Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "Missing profile", null, null, 12, null);
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(profile)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "missing(profile)"));
                }
                if (Intrinsics.areEqual(profile2.getEmailVerified(), Boolean.TRUE)) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
                    GuestResult guestResult = new GuestResult(guest3.exposedCopy$IdentitySDK_release(), false);
                    Intrinsics.reifiedOperationMarker(1, "T");
                    return new APIResult(guestResult, null);
                }
                if (profile2.getAgeBand() == com.disney.id.android.model.AgeBand.CHILD) {
                    Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Guest's age band is CHILD, terminating email verification", null, null, 12, null);
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_AGE_GATED, null, false, null, 56, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.AGE_GATED, "ageBand(\"CHILD\")"));
                }
            } else {
                telemetryEventKey2 = telemetryEventKey;
                z = (identityPage instanceof IdentityPage.IdentityFlow) || Intrinsics.areEqual(identityPage, IdentityPage.Reauth.INSTANCE);
            }
            if (identityOptions4 != null && (displayOptions2 = identityOptions4.getDisplayOptions()) != null && (darkTheme = displayOptions2.getDarkTheme()) != null) {
                linkedHashMap2.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
                Unit unit = Unit.INSTANCE;
            }
            gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            if (identityOptions4 != null && (loginValue = identityOptions4.getLoginValue()) != null) {
                mapMapOf = MapsKt.mapOf(TuplesKt.to(LOGIN_HINT_KEY, loginValue));
                if (gsonCreateStandardGson$default == null) {
                    json = gsonCreateStandardGson$default.toJson(mapMapOf);
                } else {
                    json = GsonInstrumentation.toJson(gsonCreateStandardGson$default, mapMapOf);
                }
                linkedHashMap2.put(TWDC_AUTH_OPTIONS_KEY, json);
                Unit unit2 = Unit.INSTANCE;
            }
            BiometricSignInRoute biometricSignInRouteFrom$default = BiometricSignInRoute.Companion.from$default(BiometricSignInRoute.INSTANCE, identityPage instanceof IdentityPage.Reauth, identity.getBiometrics$IdentitySDK_release().hasStoredPassword(telemetryEventKey2), false, 4, null);
            boolean z2 = z;
            if (uXProxy != null && z2 && identity.shouldAttemptBypassAuthUI(biometricSignInRouteFrom$default, telemetryEventKey2)) {
                com.disney.id.android.core.biometrics.BiometricSupport biometrics$IdentitySDK_release = identity.getBiometrics$IdentitySDK_release();
                InlineMarker.mark(0);
                Object objBypassAuthUI = biometrics$IdentitySDK_release.bypassAuthUI(context, biometricSignInRouteFrom$default, telemetryEventKey2, continuation);
                InlineMarker.mark(1);
                BiometricBypassResult biometricBypassResult = (BiometricBypassResult) objBypassAuthUI;
                if (biometricBypassResult instanceof BiometricBypassResult.Authenticated) {
                    Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "bypass(success)", null, null, 54, null);
                    Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Successfully bypassed Auth UI with biometrics", null, null, 12, null);
                    FlowResult.LoginSuccess loginSuccess = FlowResult.LoginSuccess.INSTANCE;
                    Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + loginSuccess.getFlow() + " *****", null, null, 12, null);
                    getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey2);
                    com.disney.id.android.core.guest.Guest guest4 = getSession$IdentitySDK_release().guest();
                    com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release2 = guest4 != null ? guest4.exposedCopy$IdentitySDK_release() : null;
                    if (guestExposedCopy$IdentitySDK_release2 != null) {
                        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
                        GuestResult guestResult2 = new GuestResult(guestExposedCopy$IdentitySDK_release2, false);
                        Intrinsics.reifiedOperationMarker(1, "T");
                        return new APIResult(guestResult2, null);
                    }
                    Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + BridgeResult.LOGIN_FAILURE + ")", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
                }
                TelemetryEventKey telemetryEventKey7 = telemetryEventKey2;
                defaultConstructorMarker = null;
                if (biometricBypassResult instanceof BiometricBypassResult.PromptPpu) {
                    Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey7, null, null, "bypass(prompt_ppu)", null, null, 54, null);
                    Stumper.w$default(getStumper$IdentitySDK_release(), TAG, "Biometric bypass requires PPU, launching Auth UI", null, null, 12, null);
                    launchIdentity(context, IdentityPage.Ppu.INSTANCE, telemetryEventKey7, linkedHashMap2, identityOptions4, ((BiometricBypassResult.PromptPpu) biometricBypassResult).getPpuResponseData());
                    c0 c0Var = flowResult;
                    InlineMarker.mark(0);
                    Object objB = k.B(c0Var, continuation);
                    InlineMarker.mark(1);
                    FlowResult flowResult4 = (FlowResult) objB;
                    Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult4.getFlow() + " *****", null, null, 12, null);
                    if ((flowResult4 instanceof FlowResult.LoginSuccess) || Intrinsics.areEqual(flowResult4, FlowResult.ProfileSuccess.INSTANCE) || Intrinsics.areEqual(flowResult4, FlowResult.ReauthSuccess.INSTANCE) || Intrinsics.areEqual(flowResult4, FlowResult.RegisterSuccess.INSTANCE) || Intrinsics.areEqual(flowResult4, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                        getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey7);
                        com.disney.id.android.core.guest.Guest guest5 = getSession$IdentitySDK_release().guest();
                        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release3 = guest5 != null ? guest5.exposedCopy$IdentitySDK_release() : null;
                        if (guestExposedCopy$IdentitySDK_release3 != null) {
                            telemetryEventKey7 = telemetryEventKey7;
                            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey7, null, null, null, false, null, 62, null);
                            GuestResult guestResult3 = new GuestResult(guestExposedCopy$IdentitySDK_release3, flowResult4 instanceof FlowResult.RegisterSuccess);
                            Intrinsics.reifiedOperationMarker(1, "T");
                            aPIResult = new APIResult(guestResult3, null);
                            telemetryEventKey6 = telemetryEventKey7;
                        } else {
                            if (flowResult4 instanceof FlowResult.ProfileSuccess) {
                                str12 = BridgeResult.PROFILE_FAILURE;
                            } else if (flowResult4 instanceof FlowResult.ReauthSuccess) {
                                str12 = BridgeResult.REAUTH_FAILURE;
                            } else if (flowResult4 instanceof FlowResult.RegisterSuccess) {
                                str12 = BridgeResult.REGISTER_FAILURE;
                            } else {
                                str12 = flowResult4 instanceof FlowResult.EmailVerificationSuccess ? BridgeResult.EMAIL_VERIFICATION_FAILURE : BridgeResult.LOGIN_FAILURE;
                            }
                            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str12 + ")", false, null, 48, null);
                            telemetryEventKey6 = telemetryEventKey7;
                            aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
                        }
                    } else {
                        if (flowResult4 instanceof FlowResult.NewslettersSuccess) {
                            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey7, null, null, null, false, null, 62, null);
                            com.disney.id.android.model.NewslettersResult newsletters = ((FlowResult.NewslettersSuccess) flowResult4).getNewsletters();
                            Intrinsics.reifiedOperationMarker(1, "T");
                            aPIResult = new APIResult(newsletters, null);
                        } else if (flowResult4 instanceof FlowResult.UserCancelled) {
                            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                            aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
                        } else if (flowResult4 instanceof FlowResult.Timeout) {
                            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                            aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
                        } else {
                            if (!(flowResult4 instanceof FlowResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            FlowResult.Error error = (FlowResult.Error) flowResult4;
                            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey7, error.getCategory(), error.getCode(), error.getData(), false, null, 48, null);
                            APIResult aPIResult2 = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error.getCode())));
                            telemetryEventKey6 = telemetryEventKey7;
                            aPIResult = aPIResult2;
                        }
                        telemetryEventKey6 = telemetryEventKey7;
                    }
                    if (aPIResult.getError() != null) {
                        getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.tokenKey(getIdentityConfig$IdentitySDK_release()), telemetryEventKey6);
                    }
                    Unit unit3 = Unit.INSTANCE;
                    return aPIResult;
                }
                str2 = BridgeResult.LOGIN_FAILURE;
                identityOptions2 = identityOptions4;
                identity = this;
                i = 0;
                str4 = "error(";
                linkedHashMap = linkedHashMap2;
                str3 = ")";
                if (biometricBypassResult instanceof BiometricBypassResult.PageSignIn) {
                    Telemetry.appendCodes$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, null, null, "bypass(pageSignIn)", null, null, 54, null);
                    Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "Biometric authentication passed, launching Auth UI to sign in", null, null, 12, null);
                    telemetryEventKey3 = telemetryEventKey7;
                } else {
                    if (!(biometricBypassResult instanceof BiometricBypassResult.PromptStandardUI)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Telemetry.appendCodes$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, null, null, "bypass(failed)", null, null, 54, null);
                    telemetryEventKey3 = telemetryEventKey7;
                    Stumper.w$default(identity.getStumper$IdentitySDK_release(), TAG, "Biometric bypass failed, launching Auth UI", null, null, 12, null);
                }
                if (!identity.shouldUseUXProxy(uXProxy, telemetryEventKey3)) {
                    telemetryEventKey4 = telemetryEventKey3;
                    str5 = str4;
                    str6 = str3;
                    launchIdentity$default(this, context, identityPage, telemetryEventKey4, linkedHashMap, identityOptions2, null, 32, null);
                    c0 c0Var2 = flowResult;
                    InlineMarker.mark(i);
                    Object objB2 = k.B(c0Var2, continuation);
                    InlineMarker.mark(1);
                    flowResult2 = (FlowResult) objB2;
                    recordPageResultAfterBiometricCredentials(flowResult2, telemetryEventKey4);
                    Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult2.getFlow() + " *****", null, null, 12, null);
                    if ((flowResult2 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult2, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult2, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult2, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult2, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                        if (flowResult2 instanceof FlowResult.NewslettersSuccess) {
                            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, null, false, null, 62, null);
                            com.disney.id.android.model.NewslettersResult newsletters2 = ((FlowResult.NewslettersSuccess) flowResult2).getNewsletters();
                            Intrinsics.reifiedOperationMarker(1, "T");
                            return new APIResult(newsletters2, null);
                        }
                        if (flowResult2 instanceof FlowResult.UserCancelled) {
                            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
                        }
                        if (flowResult2 instanceof FlowResult.Timeout) {
                            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
                        }
                        if (!(flowResult2 instanceof FlowResult.Error)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        FlowResult.Error error2 = (FlowResult.Error) flowResult2;
                        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey4, error2.getCategory(), error2.getCode(), error2.getData(), false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error2.getCode())));
                    }
                    getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey4);
                    guest = getSession$IdentitySDK_release().guest();
                    if (guest != null) {
                        guestExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release != null) {
                        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, null, false, null, 62, null);
                        GuestResult guestResult4 = new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess);
                        Intrinsics.reifiedOperationMarker(1, "T");
                        return new APIResult(guestResult4, null);
                    }
                    if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                        str7 = BridgeResult.PROFILE_FAILURE;
                    } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                        str7 = BridgeResult.REAUTH_FAILURE;
                    } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                        str7 = BridgeResult.REGISTER_FAILURE;
                    } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                        str7 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                    } else {
                        str7 = str2;
                    }
                    Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, str5 + str7 + str6, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
                }
                if (identityOptions2 != null || (displayOptions = identityOptions2.getDisplayOptions()) == null) {
                    platform = defaultConstructorMarker;
                } else {
                    platform = displayOptions.getPlatform();
                }
                if (platform == null) {
                    if (identityOptions2 != null) {
                        suppressCreateAccount$IdentitySDK_release = identityOptions2.getSuppressCreateAccount$IdentitySDK_release();
                    } else {
                        suppressCreateAccount$IdentitySDK_release = defaultConstructorMarker;
                    }
                    str10 = C4Constants.LogDomain.DEFAULT;
                    if (suppressCreateAccount$IdentitySDK_release == null) {
                        str11 = "suppressCreateAccount and ";
                    } else {
                        str11 = C4Constants.LogDomain.DEFAULT;
                    }
                    String str13 = str11 + "platform is required in DisplayOptions for launch calls";
                    Telemetry telemetry$IdentitySDK_release = identity.getTelemetry$IdentitySDK_release();
                    TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                    TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                    if (identityOptions2 != null) {
                        suppressCreateAccount$IdentitySDK_release2 = identityOptions2.getSuppressCreateAccount$IdentitySDK_release();
                    } else {
                        suppressCreateAccount$IdentitySDK_release2 = defaultConstructorMarker;
                    }
                    if (suppressCreateAccount$IdentitySDK_release2 == null) {
                        str10 = ",suppressCreateAccount";
                    }
                    Telemetry.finishEvent$default(telemetry$IdentitySDK_release, telemetryEventKey3, telemetryErrorCategory, telemetryErrorCode, "missing(platform" + str10 + str3, false, null, 48, null);
                    return new APIResult(defaultConstructorMarker, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str13), 1, defaultConstructorMarker);
                }
                telemetryEventKey5 = telemetryEventKey3;
                if (identityOptions2.getSuppressCreateAccount$IdentitySDK_release() == null) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                    return new APIResult(defaultConstructorMarker, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, defaultConstructorMarker);
                }
                LaunchDSLFlow dslFlowType = identityPage.getDslFlowType();
                InlineMarker.mark(i);
                str8 = str3;
                Object objBeginUXProxyFlow = identity.beginUXProxyFlow(dslFlowType, telemetryEventKey5, identityOptions2, uXProxy, continuation);
                InlineMarker.mark(1);
                flowResult3 = (FlowResult) objBeginUXProxyFlow;
                Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult3.getFlow() + " *****", null, null, 12, null);
                if ((flowResult3 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult3, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                    if (flowResult3 instanceof FlowResult.NewslettersSuccess) {
                        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, null, null, null, false, null, 62, null);
                        com.disney.id.android.model.NewslettersResult newsletters3 = ((FlowResult.NewslettersSuccess) flowResult3).getNewsletters();
                        Intrinsics.reifiedOperationMarker(1, "T");
                        return new APIResult(newsletters3, defaultConstructorMarker);
                    }
                    if (flowResult3 instanceof FlowResult.UserCancelled) {
                        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                        return new APIResult(defaultConstructorMarker, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
                    }
                    if (flowResult3 instanceof FlowResult.Timeout) {
                        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                        return new APIResult(defaultConstructorMarker, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
                    }
                    if (!(flowResult3 instanceof FlowResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    FlowResult.Error error3 = (FlowResult.Error) flowResult3;
                    Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, error3.getCategory(), error3.getCode(), error3.getData(), false, null, 48, null);
                    return new APIResult(defaultConstructorMarker, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error3.getCode())));
                }
                getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey5);
                guest2 = getSession$IdentitySDK_release().guest();
                if (guest2 != null) {
                    defaultConstructorMarkerExposedCopy$IdentitySDK_release = guest2.exposedCopy$IdentitySDK_release();
                } else {
                    defaultConstructorMarkerExposedCopy$IdentitySDK_release = defaultConstructorMarker;
                }
                if (defaultConstructorMarkerExposedCopy$IdentitySDK_release != null) {
                    Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, null, null, null, false, null, 62, null);
                    GuestResult guestResult5 = new GuestResult(defaultConstructorMarkerExposedCopy$IdentitySDK_release, flowResult3 instanceof FlowResult.RegisterSuccess);
                    Intrinsics.reifiedOperationMarker(1, "T");
                    return new APIResult(guestResult5, defaultConstructorMarker);
                }
                if (flowResult3 instanceof FlowResult.ProfileSuccess) {
                    str9 = BridgeResult.PROFILE_FAILURE;
                } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                    str9 = BridgeResult.REAUTH_FAILURE;
                } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                    str9 = BridgeResult.REGISTER_FAILURE;
                } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                    str9 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                } else {
                    str9 = str2;
                }
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, str4 + str9 + str8, false, null, 48, null);
                return new APIResult(defaultConstructorMarker, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
            }
            str2 = BridgeResult.LOGIN_FAILURE;
            identityOptions2 = identityOptions4;
            linkedHashMap = linkedHashMap2;
            i = 0;
            defaultConstructorMarker = null;
            str3 = ")";
            telemetryEventKey3 = telemetryEventKey2;
            str4 = "error(";
            if (!identity.shouldUseUXProxy(uXProxy, telemetryEventKey3)) {
                telemetryEventKey4 = telemetryEventKey3;
                str5 = str4;
                str6 = str3;
                launchIdentity$default(this, context, identityPage, telemetryEventKey4, linkedHashMap, identityOptions2, null, 32, null);
                c0 c0Var3 = flowResult;
                InlineMarker.mark(i);
                Object objB3 = k.B(c0Var3, continuation);
                InlineMarker.mark(1);
                flowResult2 = (FlowResult) objB3;
                recordPageResultAfterBiometricCredentials(flowResult2, telemetryEventKey4);
                Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult2.getFlow() + " *****", null, null, 12, null);
                if (flowResult2 instanceof FlowResult.LoginSuccess) {
                }
                getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey4);
                guest = getSession$IdentitySDK_release().guest();
                if (guest != null) {
                    guestExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
                } else {
                    guestExposedCopy$IdentitySDK_release = null;
                }
                if (guestExposedCopy$IdentitySDK_release != null) {
                    Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, null, false, null, 62, null);
                    GuestResult guestResult6 = new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess);
                    Intrinsics.reifiedOperationMarker(1, "T");
                    return new APIResult(guestResult6, null);
                }
                if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                    str7 = BridgeResult.PROFILE_FAILURE;
                } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                    str7 = BridgeResult.REAUTH_FAILURE;
                } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                    str7 = BridgeResult.REGISTER_FAILURE;
                } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                    str7 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                } else {
                    str7 = str2;
                }
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, str5 + str7 + str6, false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
            }
            if (identityOptions2 != null) {
                platform = defaultConstructorMarker;
            } else {
                platform = defaultConstructorMarker;
            }
            if (platform == null) {
                if (identityOptions2 != null) {
                    suppressCreateAccount$IdentitySDK_release = identityOptions2.getSuppressCreateAccount$IdentitySDK_release();
                } else {
                    suppressCreateAccount$IdentitySDK_release = defaultConstructorMarker;
                }
                str10 = C4Constants.LogDomain.DEFAULT;
                if (suppressCreateAccount$IdentitySDK_release == null) {
                    str11 = "suppressCreateAccount and ";
                } else {
                    str11 = C4Constants.LogDomain.DEFAULT;
                }
                String str14 = str11 + "platform is required in DisplayOptions for launch calls";
                Telemetry telemetry$IdentitySDK_release2 = identity.getTelemetry$IdentitySDK_release();
                TelemetryErrorCategory telemetryErrorCategory2 = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                TelemetryErrorCode telemetryErrorCode2 = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                if (identityOptions2 != null) {
                    suppressCreateAccount$IdentitySDK_release2 = identityOptions2.getSuppressCreateAccount$IdentitySDK_release();
                } else {
                    suppressCreateAccount$IdentitySDK_release2 = defaultConstructorMarker;
                }
                if (suppressCreateAccount$IdentitySDK_release2 == null) {
                    str10 = ",suppressCreateAccount";
                }
                Telemetry.finishEvent$default(telemetry$IdentitySDK_release2, telemetryEventKey3, telemetryErrorCategory2, telemetryErrorCode2, "missing(platform" + str10 + str3, false, null, 48, null);
                return new APIResult(defaultConstructorMarker, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str14), 1, defaultConstructorMarker);
            }
            telemetryEventKey5 = telemetryEventKey3;
            if (identityOptions2.getSuppressCreateAccount$IdentitySDK_release() == null) {
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                return new APIResult(defaultConstructorMarker, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, defaultConstructorMarker);
            }
            LaunchDSLFlow dslFlowType2 = identityPage.getDslFlowType();
            InlineMarker.mark(i);
            str8 = str3;
            Object objBeginUXProxyFlow2 = identity.beginUXProxyFlow(dslFlowType2, telemetryEventKey5, identityOptions2, uXProxy, continuation);
            InlineMarker.mark(1);
            flowResult3 = (FlowResult) objBeginUXProxyFlow2;
            Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult3.getFlow() + " *****", null, null, 12, null);
            if (flowResult3 instanceof FlowResult.LoginSuccess) {
            }
            getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey5);
            guest2 = getSession$IdentitySDK_release().guest();
            if (guest2 != null) {
                defaultConstructorMarkerExposedCopy$IdentitySDK_release = guest2.exposedCopy$IdentitySDK_release();
            } else {
                defaultConstructorMarkerExposedCopy$IdentitySDK_release = defaultConstructorMarker;
            }
            if (defaultConstructorMarkerExposedCopy$IdentitySDK_release != null) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, null, null, null, false, null, 62, null);
                GuestResult guestResult7 = new GuestResult(defaultConstructorMarkerExposedCopy$IdentitySDK_release, flowResult3 instanceof FlowResult.RegisterSuccess);
                Intrinsics.reifiedOperationMarker(1, "T");
                return new APIResult(guestResult7, defaultConstructorMarker);
            }
            if (flowResult3 instanceof FlowResult.ProfileSuccess) {
                str9 = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                str9 = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                str9 = BridgeResult.REGISTER_FAILURE;
            } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                str9 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
            } else {
                str9 = str2;
            }
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, str4 + str9 + str8, false, null, 48, null);
            return new APIResult(defaultConstructorMarker, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
        }
        com.disney.id.android.core.guest.Guest guest6 = identity.getSession$IdentitySDK_release().guest();
        if (guest6 == null || (profile = guest6.getProfile()) == null || (ageBand = profile.getAgeBand()) == null) {
            ageBand = com.disney.id.android.model.AgeBand.ADULT;
        }
        IdentityPage.Newsletters newsletters4 = (IdentityPage.Newsletters) identityPage;
        if (newsletters4.getPromotionId().length() == 0 || !identity.getSiteConfigHolder$IdentitySDK_release().hasPromotionId(ageBand, newsletters4.getPromotionId())) {
            Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "newsletters: " + ageBand, null, null, 12, null);
            Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "Missing promotion id", null, null, 12, null);
            String str15 = newsletters4.getPromotionId().length() == 0 ? "missing(promotionid)" : "invalid(promotionid)";
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_PROMOTION_ID, str15, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_PROMOTION_ID, str15));
        }
        telemetryEventKey = telemetryEventKeyStartEvent$default;
        linkedHashMap2.put("promotionId", newsletters4.getPromotionId());
        telemetryEventKey2 = telemetryEventKey;
        if (identityOptions4 != null) {
            linkedHashMap2.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
            Unit unit4 = Unit.INSTANCE;
        }
        gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
        if (identityOptions4 != null) {
            mapMapOf = MapsKt.mapOf(TuplesKt.to(LOGIN_HINT_KEY, loginValue));
            if (gsonCreateStandardGson$default == null) {
                json = gsonCreateStandardGson$default.toJson(mapMapOf);
            } else {
                json = GsonInstrumentation.toJson(gsonCreateStandardGson$default, mapMapOf);
            }
            linkedHashMap2.put(TWDC_AUTH_OPTIONS_KEY, json);
            Unit unit5 = Unit.INSTANCE;
        }
        BiometricSignInRoute biometricSignInRouteFrom$default2 = BiometricSignInRoute.Companion.from$default(BiometricSignInRoute.INSTANCE, identityPage instanceof IdentityPage.Reauth, identity.getBiometrics$IdentitySDK_release().hasStoredPassword(telemetryEventKey2), false, 4, null);
        boolean z3 = z;
        if (uXProxy != null) {
            str2 = BridgeResult.LOGIN_FAILURE;
            identityOptions2 = identityOptions4;
            linkedHashMap = linkedHashMap2;
            i = 0;
            defaultConstructorMarker = null;
            str3 = ")";
            telemetryEventKey3 = telemetryEventKey2;
            str4 = "error(";
        } else {
            str2 = BridgeResult.LOGIN_FAILURE;
            identityOptions2 = identityOptions4;
            linkedHashMap = linkedHashMap2;
            i = 0;
            defaultConstructorMarker = null;
            str3 = ")";
            telemetryEventKey3 = telemetryEventKey2;
            str4 = "error(";
        }
        if (!identity.shouldUseUXProxy(uXProxy, telemetryEventKey3)) {
            telemetryEventKey4 = telemetryEventKey3;
            str5 = str4;
            str6 = str3;
            launchIdentity$default(this, context, identityPage, telemetryEventKey4, linkedHashMap, identityOptions2, null, 32, null);
            c0 c0Var4 = flowResult;
            InlineMarker.mark(i);
            Object objB4 = k.B(c0Var4, continuation);
            InlineMarker.mark(1);
            flowResult2 = (FlowResult) objB4;
            recordPageResultAfterBiometricCredentials(flowResult2, telemetryEventKey4);
            Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult2.getFlow() + " *****", null, null, 12, null);
            if (flowResult2 instanceof FlowResult.LoginSuccess) {
            }
            getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey4);
            guest = getSession$IdentitySDK_release().guest();
            if (guest != null) {
                guestExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
            } else {
                guestExposedCopy$IdentitySDK_release = null;
            }
            if (guestExposedCopy$IdentitySDK_release != null) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, null, false, null, 62, null);
                GuestResult guestResult8 = new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess);
                Intrinsics.reifiedOperationMarker(1, "T");
                return new APIResult(guestResult8, null);
            }
            if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                str7 = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                str7 = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                str7 = BridgeResult.REGISTER_FAILURE;
            } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                str7 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
            } else {
                str7 = str2;
            }
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, str5 + str7 + str6, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
        }
        if (identityOptions2 != null) {
            platform = defaultConstructorMarker;
        } else {
            platform = defaultConstructorMarker;
        }
        if (platform == null) {
            if (identityOptions2 != null) {
                suppressCreateAccount$IdentitySDK_release = identityOptions2.getSuppressCreateAccount$IdentitySDK_release();
            } else {
                suppressCreateAccount$IdentitySDK_release = defaultConstructorMarker;
            }
            str10 = C4Constants.LogDomain.DEFAULT;
            if (suppressCreateAccount$IdentitySDK_release == null) {
                str11 = "suppressCreateAccount and ";
            } else {
                str11 = C4Constants.LogDomain.DEFAULT;
            }
            String str16 = str11 + "platform is required in DisplayOptions for launch calls";
            Telemetry telemetry$IdentitySDK_release3 = identity.getTelemetry$IdentitySDK_release();
            TelemetryErrorCategory telemetryErrorCategory3 = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
            TelemetryErrorCode telemetryErrorCode3 = TelemetryErrorCode.ERROR_CODE_UXPROXY;
            if (identityOptions2 != null) {
                suppressCreateAccount$IdentitySDK_release2 = identityOptions2.getSuppressCreateAccount$IdentitySDK_release();
            } else {
                suppressCreateAccount$IdentitySDK_release2 = defaultConstructorMarker;
            }
            if (suppressCreateAccount$IdentitySDK_release2 == null) {
                str10 = ",suppressCreateAccount";
            }
            Telemetry.finishEvent$default(telemetry$IdentitySDK_release3, telemetryEventKey3, telemetryErrorCategory3, telemetryErrorCode3, "missing(platform" + str10 + str3, false, null, 48, null);
            return new APIResult(defaultConstructorMarker, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str16), 1, defaultConstructorMarker);
        }
        telemetryEventKey5 = telemetryEventKey3;
        if (identityOptions2.getSuppressCreateAccount$IdentitySDK_release() == null) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
            return new APIResult(defaultConstructorMarker, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, defaultConstructorMarker);
        }
        LaunchDSLFlow dslFlowType3 = identityPage.getDslFlowType();
        InlineMarker.mark(i);
        str8 = str3;
        Object objBeginUXProxyFlow3 = identity.beginUXProxyFlow(dslFlowType3, telemetryEventKey5, identityOptions2, uXProxy, continuation);
        InlineMarker.mark(1);
        flowResult3 = (FlowResult) objBeginUXProxyFlow3;
        Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult3.getFlow() + " *****", null, null, 12, null);
        if (flowResult3 instanceof FlowResult.LoginSuccess) {
        }
        getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey5);
        guest2 = getSession$IdentitySDK_release().guest();
        if (guest2 != null) {
            defaultConstructorMarkerExposedCopy$IdentitySDK_release = guest2.exposedCopy$IdentitySDK_release();
        } else {
            defaultConstructorMarkerExposedCopy$IdentitySDK_release = defaultConstructorMarker;
        }
        if (defaultConstructorMarkerExposedCopy$IdentitySDK_release != null) {
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, null, null, null, false, null, 62, null);
            GuestResult guestResult9 = new GuestResult(defaultConstructorMarkerExposedCopy$IdentitySDK_release, flowResult3 instanceof FlowResult.RegisterSuccess);
            Intrinsics.reifiedOperationMarker(1, "T");
            return new APIResult(guestResult9, defaultConstructorMarker);
        }
        if (flowResult3 instanceof FlowResult.ProfileSuccess) {
            str9 = BridgeResult.PROFILE_FAILURE;
        } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
            str9 = BridgeResult.REAUTH_FAILURE;
        } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
            str9 = BridgeResult.REGISTER_FAILURE;
        } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
            str9 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
        } else {
            str9 = str2;
        }
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, str4 + str9 + str8, false, null, 48, null);
        return new APIResult(defaultConstructorMarker, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:172:0x0752  */
    /* JADX WARN: Code duplicated, block: B:175:0x075e  */
    /* JADX WARN: Code duplicated, block: B:179:0x076b  */
    /* JADX WARN: Code duplicated, block: B:181:0x076e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x0770  */
    /* JADX WARN: Code duplicated, block: B:183:0x0775  */
    /* JADX WARN: Code duplicated, block: B:185:0x0778  */
    /* JADX WARN: Code duplicated, block: B:186:0x077c  */
    /* JADX WARN: Code duplicated, block: B:189:0x0799  */
    /* JADX WARN: Code duplicated, block: B:190:0x079e  */
    /* JADX WARN: Code duplicated, block: B:192:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:195:0x07e0  */
    /* JADX WARN: Code duplicated, block: B:197:0x07e8  */
    /* JADX WARN: Code duplicated, block: B:199:0x081e  */
    /* JADX WARN: Code duplicated, block: B:230:0x0993  */
    /* JADX WARN: Code duplicated, block: B:231:0x0998  */
    /* JADX WARN: Code duplicated, block: B:233:0x099b  */
    /* JADX WARN: Code duplicated, block: B:235:0x09ce  */
    /* JADX WARN: Code duplicated, block: B:237:0x09d4  */
    /* JADX WARN: Code duplicated, block: B:238:0x09d7  */
    /* JADX WARN: Code duplicated, block: B:240:0x09db  */
    /* JADX WARN: Code duplicated, block: B:241:0x09de  */
    /* JADX WARN: Code duplicated, block: B:243:0x09e2  */
    /* JADX WARN: Code duplicated, block: B:244:0x09e5  */
    /* JADX WARN: Code duplicated, block: B:246:0x09e9  */
    /* JADX WARN: Code duplicated, block: B:247:0x09ec  */
    /* JADX WARN: Code duplicated, block: B:250:0x0a30  */
    /* JADX WARN: Code duplicated, block: B:281:0x0bbe  */
    /* JADX WARN: Code duplicated, block: B:282:0x0bc3  */
    /* JADX WARN: Code duplicated, block: B:284:0x0bc6  */
    /* JADX WARN: Code duplicated, block: B:286:0x0bf8  */
    /* JADX WARN: Code duplicated, block: B:288:0x0bfe  */
    /* JADX WARN: Code duplicated, block: B:289:0x0c01  */
    /* JADX WARN: Code duplicated, block: B:291:0x0c05  */
    /* JADX WARN: Code duplicated, block: B:292:0x0c08  */
    /* JADX WARN: Code duplicated, block: B:294:0x0c0c  */
    /* JADX WARN: Code duplicated, block: B:295:0x0c0f  */
    /* JADX WARN: Code duplicated, block: B:297:0x0c13  */
    /* JADX WARN: Code duplicated, block: B:298:0x0c16  */
    /* JADX WARN: Code duplicated, block: B:92:0x030e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0313  */
    /* JADX WARN: Instruction removed from duplicated block: B:199:0x081e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:250:0x0a30, please report this as an issue */
    static /* synthetic */ Object launchInnerFlow$default(Identity identity, Context context, IdentityPage identityPage, EventAction eventAction, IdentityOptions identityOptions, UXProxy uXProxy, String str, Continuation continuation, int i, Object obj) throws Throwable {
        TelemetryEventKey telemetryEventKey;
        TelemetryEventKey telemetryEventKey2;
        boolean z;
        Gson gsonCreateStandardGson$default;
        LinkedHashMap linkedHashMap;
        String str2;
        String str3;
        Identity identity2;
        TelemetryEventKey telemetryEventKey3;
        String str4;
        FlowResult flowResult2;
        com.disney.id.android.core.guest.Guest guest;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release;
        String str5;
        PlatformExperience platform;
        TelemetryEventKey telemetryEventKey4;
        FlowResult flowResult3;
        com.disney.id.android.core.guest.Guest guest2;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release2;
        String str6;
        Boolean suppressCreateAccount$IdentitySDK_release;
        String str7;
        Boolean suppressCreateAccount$IdentitySDK_release2;
        IdentityOptions.DisplayOptions displayOptions;
        String str8;
        TelemetryEventKey telemetryEventKey5;
        APIResult aPIResult;
        String loginValue;
        Map mapMapOf;
        String json;
        IdentityOptions.DisplayOptions displayOptions2;
        Boolean darkTheme;
        com.disney.id.android.model.AgeBand ageBand;
        com.disney.id.android.core.guest.Profile profile;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        IdentityOptions identityOptions2 = (i & 8) != 0 ? null : identityOptions;
        UXProxy uXProxy2 = (i & 16) != 0 ? null : uXProxy;
        int i2 = i & 32;
        String str9 = C4Constants.LogDomain.DEFAULT;
        Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, i2 != 0 ? C4Constants.LogDomain.DEFAULT : str, null, null, 12, null);
        IdentityOptions defaultOptions = identity.getDefaultOptions();
        IdentityOptions identityOptions3 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions2)) == null) ? identityOptions2 : identityOptionsMerge$IdentitySDK_release;
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identity.getTelemetry$IdentitySDK_release(), null, eventAction, "loginValueProvided(" + ((identityOptions3 != null ? identityOptions3.getLoginValue() : null) != null) + ")", null, null, false, null, identityOptions3, 121, null);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        identity.getBiometrics$IdentitySDK_release().setBiometricBypassCancelled(false);
        identity.getBiometrics$IdentitySDK_release().setBiometricAuthenticated(false);
        identity.getBiometrics$IdentitySDK_release().setCredentialsSentToPage(false);
        IdentitySDKError identitySDKErrorCheckLoginState = identity.checkLoginState(identityPage, telemetryEventKeyStartEvent$default);
        if (identitySDKErrorCheckLoginState != null) {
            return new APIResult(null, identitySDKErrorCheckLoginState);
        }
        if (!(identityPage instanceof IdentityPage.Newsletters)) {
            telemetryEventKey = telemetryEventKeyStartEvent$default;
            if (identityPage instanceof IdentityPage.EmailVerification) {
                com.disney.id.android.core.guest.Guest guest3 = identity.getSession$IdentitySDK_release().guest();
                if (guest3 == null) {
                    Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "Missing guest", null, null, 12, null);
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(guest)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "missing(guest)"));
                }
                com.disney.id.android.core.guest.Profile profile2 = guest3.getProfile();
                if (profile2 == null) {
                    Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "Missing profile", null, null, 12, null);
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(profile)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "missing(profile)"));
                }
                if (Intrinsics.areEqual(profile2.getEmailVerified(), Boolean.TRUE)) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
                    GuestResult guestResult = new GuestResult(guest3.exposedCopy$IdentitySDK_release(), false);
                    Intrinsics.reifiedOperationMarker(1, "T");
                    return new APIResult(guestResult, null);
                }
                if (profile2.getAgeBand() == com.disney.id.android.model.AgeBand.CHILD) {
                    Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Guest's age band is CHILD, terminating email verification", null, null, 12, null);
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_AGE_GATED, null, false, null, 56, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.AGE_GATED, "ageBand(\"CHILD\")"));
                }
            } else {
                telemetryEventKey2 = telemetryEventKey;
                z = (identityPage instanceof IdentityPage.IdentityFlow) || Intrinsics.areEqual(identityPage, IdentityPage.Reauth.INSTANCE);
            }
            if (identityOptions3 != null && (displayOptions2 = identityOptions3.getDisplayOptions()) != null && (darkTheme = displayOptions2.getDarkTheme()) != null) {
                linkedHashMap2.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
                Unit unit = Unit.INSTANCE;
            }
            gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            if (identityOptions3 != null && (loginValue = identityOptions3.getLoginValue()) != null) {
                mapMapOf = MapsKt.mapOf(TuplesKt.to(LOGIN_HINT_KEY, loginValue));
                if (gsonCreateStandardGson$default == null) {
                    json = gsonCreateStandardGson$default.toJson(mapMapOf);
                } else {
                    json = GsonInstrumentation.toJson(gsonCreateStandardGson$default, mapMapOf);
                }
                linkedHashMap2.put(TWDC_AUTH_OPTIONS_KEY, json);
                Unit unit2 = Unit.INSTANCE;
            }
            BiometricSignInRoute biometricSignInRouteFrom$default = BiometricSignInRoute.Companion.from$default(BiometricSignInRoute.INSTANCE, identityPage instanceof IdentityPage.Reauth, identity.getBiometrics$IdentitySDK_release().hasStoredPassword(telemetryEventKey2), false, 4, null);
            boolean z2 = z;
            if (uXProxy2 != null && z2 && identity.shouldAttemptBypassAuthUI(biometricSignInRouteFrom$default, telemetryEventKey2)) {
                com.disney.id.android.core.biometrics.BiometricSupport biometrics$IdentitySDK_release = identity.getBiometrics$IdentitySDK_release();
                InlineMarker.mark(0);
                Object objBypassAuthUI = biometrics$IdentitySDK_release.bypassAuthUI(context, biometricSignInRouteFrom$default, telemetryEventKey2, continuation);
                InlineMarker.mark(1);
                BiometricBypassResult biometricBypassResult = (BiometricBypassResult) objBypassAuthUI;
                if (biometricBypassResult instanceof BiometricBypassResult.Authenticated) {
                    TelemetryEventKey telemetryEventKey6 = telemetryEventKey2;
                    Telemetry.appendCodes$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, "bypass(success)", null, null, 54, null);
                    Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "Successfully bypassed Auth UI with biometrics", null, null, 12, null);
                    FlowResult.LoginSuccess loginSuccess = FlowResult.LoginSuccess.INSTANCE;
                    Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + loginSuccess.getFlow() + " *****", null, null, 12, null);
                    identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey6);
                    com.disney.id.android.core.guest.Guest guest4 = identity.getSession$IdentitySDK_release().guest();
                    com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release3 = guest4 != null ? guest4.exposedCopy$IdentitySDK_release() : null;
                    if (guestExposedCopy$IdentitySDK_release3 != null) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, null, false, null, 62, null);
                        GuestResult guestResult2 = new GuestResult(guestExposedCopy$IdentitySDK_release3, false);
                        Intrinsics.reifiedOperationMarker(1, "T");
                        return new APIResult(guestResult2, null);
                    }
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey6, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + BridgeResult.LOGIN_FAILURE + ")", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
                }
                TelemetryEventKey telemetryEventKey7 = telemetryEventKey2;
                if (biometricBypassResult instanceof BiometricBypassResult.PromptPpu) {
                    Telemetry.appendCodes$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, null, null, "bypass(prompt_ppu)", null, null, 54, null);
                    Stumper.w$default(identity.getStumper$IdentitySDK_release(), TAG, "Biometric bypass requires PPU, launching Auth UI", null, null, 12, null);
                    identity.launchIdentity(context, IdentityPage.Ppu.INSTANCE, telemetryEventKey7, linkedHashMap2, identityOptions3, ((BiometricBypassResult.PromptPpu) biometricBypassResult).getPpuResponseData());
                    c0 c0Var = flowResult;
                    InlineMarker.mark(0);
                    Object objB = k.B(c0Var, continuation);
                    InlineMarker.mark(1);
                    FlowResult flowResult4 = (FlowResult) objB;
                    Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult4.getFlow() + " *****", null, null, 12, null);
                    if ((flowResult4 instanceof FlowResult.LoginSuccess) || Intrinsics.areEqual(flowResult4, FlowResult.ProfileSuccess.INSTANCE) || Intrinsics.areEqual(flowResult4, FlowResult.ReauthSuccess.INSTANCE) || Intrinsics.areEqual(flowResult4, FlowResult.RegisterSuccess.INSTANCE) || Intrinsics.areEqual(flowResult4, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                        identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey7);
                        com.disney.id.android.core.guest.Guest guest5 = identity.getSession$IdentitySDK_release().guest();
                        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release4 = guest5 != null ? guest5.exposedCopy$IdentitySDK_release() : null;
                        if (guestExposedCopy$IdentitySDK_release4 != null) {
                            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, null, null, null, false, null, 62, null);
                            telemetryEventKey7 = telemetryEventKey7;
                            GuestResult guestResult3 = new GuestResult(guestExposedCopy$IdentitySDK_release4, flowResult4 instanceof FlowResult.RegisterSuccess);
                            Intrinsics.reifiedOperationMarker(1, "T");
                            aPIResult = new APIResult(guestResult3, null);
                            telemetryEventKey5 = telemetryEventKey7;
                        } else {
                            if (flowResult4 instanceof FlowResult.ProfileSuccess) {
                                str8 = BridgeResult.PROFILE_FAILURE;
                            } else if (flowResult4 instanceof FlowResult.ReauthSuccess) {
                                str8 = BridgeResult.REAUTH_FAILURE;
                            } else if (flowResult4 instanceof FlowResult.RegisterSuccess) {
                                str8 = BridgeResult.REGISTER_FAILURE;
                            } else {
                                str8 = flowResult4 instanceof FlowResult.EmailVerificationSuccess ? BridgeResult.EMAIL_VERIFICATION_FAILURE : BridgeResult.LOGIN_FAILURE;
                            }
                            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str8 + ")", false, null, 48, null);
                            telemetryEventKey5 = telemetryEventKey7;
                            aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
                        }
                    } else {
                        if (flowResult4 instanceof FlowResult.NewslettersSuccess) {
                            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, null, null, null, false, null, 62, null);
                            com.disney.id.android.model.NewslettersResult newsletters = ((FlowResult.NewslettersSuccess) flowResult4).getNewsletters();
                            Intrinsics.reifiedOperationMarker(1, "T");
                            aPIResult = new APIResult(newsletters, null);
                        } else if (flowResult4 instanceof FlowResult.UserCancelled) {
                            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                            aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
                        } else if (flowResult4 instanceof FlowResult.Timeout) {
                            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                            aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
                        } else {
                            if (!(flowResult4 instanceof FlowResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            FlowResult.Error error = (FlowResult.Error) flowResult4;
                            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, error.getCategory(), error.getCode(), error.getData(), false, null, 48, null);
                            aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error.getCode())));
                            telemetryEventKey5 = telemetryEventKey7;
                        }
                        telemetryEventKey5 = telemetryEventKey7;
                    }
                    if (aPIResult.getError() != null) {
                        identity.getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.tokenKey(identity.getIdentityConfig$IdentitySDK_release()), telemetryEventKey5);
                    }
                    Unit unit3 = Unit.INSTANCE;
                    return aPIResult;
                }
                linkedHashMap = linkedHashMap2;
                str2 = ")";
                str3 = BridgeResult.LOGIN_FAILURE;
                telemetryEventKey2 = telemetryEventKey7;
                identity2 = identity;
                if (biometricBypassResult instanceof BiometricBypassResult.PageSignIn) {
                    Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "bypass(pageSignIn)", null, null, 54, null);
                    Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, "Biometric authentication passed, launching Auth UI to sign in", null, null, 12, null);
                } else {
                    if (!(biometricBypassResult instanceof BiometricBypassResult.PromptStandardUI)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "bypass(failed)", null, null, 54, null);
                    telemetryEventKey2 = telemetryEventKey2;
                    Stumper.w$default(identity2.getStumper$IdentitySDK_release(), TAG, "Biometric bypass failed, launching Auth UI", null, null, 12, null);
                }
            } else {
                linkedHashMap = linkedHashMap2;
                str2 = ")";
                str3 = BridgeResult.LOGIN_FAILURE;
                identity2 = identity;
            }
            if (identity2.shouldUseUXProxy(uXProxy2, telemetryEventKey2)) {
                telemetryEventKey3 = telemetryEventKey2;
                str4 = str2;
                launchIdentity$default(identity, context, identityPage, telemetryEventKey3, linkedHashMap, identityOptions3, null, 32, null);
                c0 c0Var2 = flowResult;
                InlineMarker.mark(0);
                Object objB2 = k.B(c0Var2, continuation);
                InlineMarker.mark(1);
                flowResult2 = (FlowResult) objB2;
                identity.recordPageResultAfterBiometricCredentials(flowResult2, telemetryEventKey3);
                Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult2.getFlow() + " *****", null, null, 12, null);
                if ((flowResult2 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult2, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult2, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult2, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult2, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                    if (flowResult2 instanceof FlowResult.NewslettersSuccess) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, null, null, null, false, null, 62, null);
                        com.disney.id.android.model.NewslettersResult newsletters2 = ((FlowResult.NewslettersSuccess) flowResult2).getNewsletters();
                        Intrinsics.reifiedOperationMarker(1, "T");
                        return new APIResult(newsletters2, null);
                    }
                    if (flowResult2 instanceof FlowResult.UserCancelled) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
                    }
                    if (flowResult2 instanceof FlowResult.Timeout) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
                    }
                    if (!(flowResult2 instanceof FlowResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    FlowResult.Error error2 = (FlowResult.Error) flowResult2;
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, error2.getCategory(), error2.getCode(), error2.getData(), false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error2.getCode())));
                }
                identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey3);
                guest = identity.getSession$IdentitySDK_release().guest();
                if (guest != null) {
                    guestExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
                } else {
                    guestExposedCopy$IdentitySDK_release = null;
                }
                if (guestExposedCopy$IdentitySDK_release != null) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, null, null, null, false, null, 62, null);
                    GuestResult guestResult4 = new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess);
                    Intrinsics.reifiedOperationMarker(1, "T");
                    return new APIResult(guestResult4, null);
                }
                if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                    str5 = BridgeResult.PROFILE_FAILURE;
                } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                    str5 = BridgeResult.REAUTH_FAILURE;
                } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                    str5 = BridgeResult.REGISTER_FAILURE;
                } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                    str5 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                } else {
                    str5 = str3;
                }
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str5 + str4, false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
            }
            if (identityOptions3 != null || (displayOptions = identityOptions3.getDisplayOptions()) == null) {
                platform = null;
            } else {
                platform = displayOptions.getPlatform();
            }
            if (platform == null) {
                if (identityOptions3 != null) {
                    suppressCreateAccount$IdentitySDK_release = identityOptions3.getSuppressCreateAccount$IdentitySDK_release();
                } else {
                    suppressCreateAccount$IdentitySDK_release = null;
                }
                if (suppressCreateAccount$IdentitySDK_release == null) {
                    str7 = "suppressCreateAccount and ";
                } else {
                    str7 = C4Constants.LogDomain.DEFAULT;
                }
                String str10 = str7 + "platform is required in DisplayOptions for launch calls";
                Telemetry telemetry$IdentitySDK_release = identity2.getTelemetry$IdentitySDK_release();
                TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                if (identityOptions3 != null) {
                    suppressCreateAccount$IdentitySDK_release2 = identityOptions3.getSuppressCreateAccount$IdentitySDK_release();
                } else {
                    suppressCreateAccount$IdentitySDK_release2 = null;
                }
                if (suppressCreateAccount$IdentitySDK_release2 == null) {
                    str9 = ",suppressCreateAccount";
                }
                Telemetry.finishEvent$default(telemetry$IdentitySDK_release, telemetryEventKey2, telemetryErrorCategory, telemetryErrorCode, "missing(platform" + str9 + str2, false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str10), 1, null);
            }
            telemetryEventKey4 = telemetryEventKey2;
            if (identityOptions3.getSuppressCreateAccount$IdentitySDK_release() == null) {
                Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, null);
            }
            LaunchDSLFlow dslFlowType = identityPage.getDslFlowType();
            InlineMarker.mark(0);
            Object objBeginUXProxyFlow = identity2.beginUXProxyFlow(dslFlowType, telemetryEventKey4, identityOptions3, uXProxy2, continuation);
            InlineMarker.mark(1);
            flowResult3 = (FlowResult) objBeginUXProxyFlow;
            Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult3.getFlow() + " *****", null, null, 12, null);
            if ((flowResult3 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult3, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                if (flowResult3 instanceof FlowResult.NewslettersSuccess) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, null, false, null, 62, null);
                    com.disney.id.android.model.NewslettersResult newsletters3 = ((FlowResult.NewslettersSuccess) flowResult3).getNewsletters();
                    Intrinsics.reifiedOperationMarker(1, "T");
                    return new APIResult(newsletters3, null);
                }
                if (flowResult3 instanceof FlowResult.UserCancelled) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
                }
                if (flowResult3 instanceof FlowResult.Timeout) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
                }
                if (!(flowResult3 instanceof FlowResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                FlowResult.Error error3 = (FlowResult.Error) flowResult3;
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, error3.getCategory(), error3.getCode(), error3.getData(), false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error3.getCode())));
            }
            identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey4);
            guest2 = identity.getSession$IdentitySDK_release().guest();
            if (guest2 != null) {
                guestExposedCopy$IdentitySDK_release2 = guest2.exposedCopy$IdentitySDK_release();
            } else {
                guestExposedCopy$IdentitySDK_release2 = null;
            }
            if (guestExposedCopy$IdentitySDK_release2 != null) {
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, null, false, null, 62, null);
                GuestResult guestResult5 = new GuestResult(guestExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess);
                Intrinsics.reifiedOperationMarker(1, "T");
                return new APIResult(guestResult5, null);
            }
            if (flowResult3 instanceof FlowResult.ProfileSuccess) {
                str6 = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                str6 = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                str6 = BridgeResult.REGISTER_FAILURE;
            } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                str6 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
            } else {
                str6 = str3;
            }
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str6 + str2, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
        }
        com.disney.id.android.core.guest.Guest guest6 = identity.getSession$IdentitySDK_release().guest();
        if (guest6 == null || (profile = guest6.getProfile()) == null || (ageBand = profile.getAgeBand()) == null) {
            ageBand = com.disney.id.android.model.AgeBand.ADULT;
        }
        IdentityPage.Newsletters newsletters4 = (IdentityPage.Newsletters) identityPage;
        if (newsletters4.getPromotionId().length() == 0 || !identity.getSiteConfigHolder$IdentitySDK_release().hasPromotionId(ageBand, newsletters4.getPromotionId())) {
            Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "newsletters: " + ageBand, null, null, 12, null);
            Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "Missing promotion id", null, null, 12, null);
            String str11 = newsletters4.getPromotionId().length() == 0 ? "missing(promotionid)" : "invalid(promotionid)";
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_PROMOTION_ID, str11, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_PROMOTION_ID, str11));
        }
        telemetryEventKey = telemetryEventKeyStartEvent$default;
        linkedHashMap2.put("promotionId", newsletters4.getPromotionId());
        telemetryEventKey2 = telemetryEventKey;
        if (identityOptions3 != null) {
            linkedHashMap2.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
            Unit unit4 = Unit.INSTANCE;
        }
        gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
        if (identityOptions3 != null) {
            mapMapOf = MapsKt.mapOf(TuplesKt.to(LOGIN_HINT_KEY, loginValue));
            if (gsonCreateStandardGson$default == null) {
                json = gsonCreateStandardGson$default.toJson(mapMapOf);
            } else {
                json = GsonInstrumentation.toJson(gsonCreateStandardGson$default, mapMapOf);
            }
            linkedHashMap2.put(TWDC_AUTH_OPTIONS_KEY, json);
            Unit unit5 = Unit.INSTANCE;
        }
        BiometricSignInRoute biometricSignInRouteFrom$default2 = BiometricSignInRoute.Companion.from$default(BiometricSignInRoute.INSTANCE, identityPage instanceof IdentityPage.Reauth, identity.getBiometrics$IdentitySDK_release().hasStoredPassword(telemetryEventKey2), false, 4, null);
        boolean z3 = z;
        if (uXProxy2 != null) {
            linkedHashMap = linkedHashMap2;
            str2 = ")";
            str3 = BridgeResult.LOGIN_FAILURE;
            identity2 = identity;
        } else {
            linkedHashMap = linkedHashMap2;
            str2 = ")";
            str3 = BridgeResult.LOGIN_FAILURE;
            identity2 = identity;
        }
        if (identity2.shouldUseUXProxy(uXProxy2, telemetryEventKey2)) {
            telemetryEventKey3 = telemetryEventKey2;
            str4 = str2;
            launchIdentity$default(identity, context, identityPage, telemetryEventKey3, linkedHashMap, identityOptions3, null, 32, null);
            c0 c0Var3 = flowResult;
            InlineMarker.mark(0);
            Object objB3 = k.B(c0Var3, continuation);
            InlineMarker.mark(1);
            flowResult2 = (FlowResult) objB3;
            identity.recordPageResultAfterBiometricCredentials(flowResult2, telemetryEventKey3);
            Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult2.getFlow() + " *****", null, null, 12, null);
            if (flowResult2 instanceof FlowResult.LoginSuccess) {
            }
            identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey3);
            guest = identity.getSession$IdentitySDK_release().guest();
            if (guest != null) {
                guestExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
            } else {
                guestExposedCopy$IdentitySDK_release = null;
            }
            if (guestExposedCopy$IdentitySDK_release != null) {
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, null, null, null, false, null, 62, null);
                GuestResult guestResult6 = new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess);
                Intrinsics.reifiedOperationMarker(1, "T");
                return new APIResult(guestResult6, null);
            }
            if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                str5 = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                str5 = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                str5 = BridgeResult.REGISTER_FAILURE;
            } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                str5 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
            } else {
                str5 = str3;
            }
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str5 + str4, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
        }
        if (identityOptions3 != null) {
            platform = null;
        } else {
            platform = null;
        }
        if (platform == null) {
            if (identityOptions3 != null) {
                suppressCreateAccount$IdentitySDK_release = identityOptions3.getSuppressCreateAccount$IdentitySDK_release();
            } else {
                suppressCreateAccount$IdentitySDK_release = null;
            }
            if (suppressCreateAccount$IdentitySDK_release == null) {
                str7 = "suppressCreateAccount and ";
            } else {
                str7 = C4Constants.LogDomain.DEFAULT;
            }
            String str12 = str7 + "platform is required in DisplayOptions for launch calls";
            Telemetry telemetry$IdentitySDK_release2 = identity2.getTelemetry$IdentitySDK_release();
            TelemetryErrorCategory telemetryErrorCategory2 = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
            TelemetryErrorCode telemetryErrorCode2 = TelemetryErrorCode.ERROR_CODE_UXPROXY;
            if (identityOptions3 != null) {
                suppressCreateAccount$IdentitySDK_release2 = identityOptions3.getSuppressCreateAccount$IdentitySDK_release();
            } else {
                suppressCreateAccount$IdentitySDK_release2 = null;
            }
            if (suppressCreateAccount$IdentitySDK_release2 == null) {
                str9 = ",suppressCreateAccount";
            }
            Telemetry.finishEvent$default(telemetry$IdentitySDK_release2, telemetryEventKey2, telemetryErrorCategory2, telemetryErrorCode2, "missing(platform" + str9 + str2, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str12), 1, null);
        }
        telemetryEventKey4 = telemetryEventKey2;
        if (identityOptions3.getSuppressCreateAccount$IdentitySDK_release() == null) {
            Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, null);
        }
        LaunchDSLFlow dslFlowType2 = identityPage.getDslFlowType();
        InlineMarker.mark(0);
        Object objBeginUXProxyFlow2 = identity2.beginUXProxyFlow(dslFlowType2, telemetryEventKey4, identityOptions3, uXProxy2, continuation);
        InlineMarker.mark(1);
        flowResult3 = (FlowResult) objBeginUXProxyFlow2;
        Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult3.getFlow() + " *****", null, null, 12, null);
        if (flowResult3 instanceof FlowResult.LoginSuccess) {
        }
        identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey4);
        guest2 = identity.getSession$IdentitySDK_release().guest();
        if (guest2 != null) {
            guestExposedCopy$IdentitySDK_release2 = guest2.exposedCopy$IdentitySDK_release();
        } else {
            guestExposedCopy$IdentitySDK_release2 = null;
        }
        if (guestExposedCopy$IdentitySDK_release2 != null) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, null, false, null, 62, null);
            GuestResult guestResult7 = new GuestResult(guestExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess);
            Intrinsics.reifiedOperationMarker(1, "T");
            return new APIResult(guestResult7, null);
        }
        if (flowResult3 instanceof FlowResult.ProfileSuccess) {
            str6 = BridgeResult.PROFILE_FAILURE;
        } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
            str6 = BridgeResult.REAUTH_FAILURE;
        } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
            str6 = BridgeResult.REGISTER_FAILURE;
        } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
            str6 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
        } else {
            str6 = str3;
        }
        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str6 + str2, false, null, 48, null);
        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
    }

    public static /* synthetic */ Object launchNewsletters$default(Identity identity, Context context, String str, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            identityOptions = null;
        }
        return identity.launchNewsletters(context, str, identityOptions, continuation);
    }

    public static /* synthetic */ Object launchProfile$default(Identity identity, Context context, IdentityOptions identityOptions, UXProxy uXProxy, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        if ((i & 4) != 0) {
            uXProxy = null;
        }
        return identity.launchProfile(context, identityOptions, uXProxy, continuation);
    }

    public static /* synthetic */ Object launchReauth$default(Identity identity, Context context, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        return identity.launchReauth(context, identityOptions, continuation);
    }

    public static /* synthetic */ Object logout$default(Identity identity, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            identityOptions = null;
        }
        return identity.logout(identityOptions, continuation);
    }

    private final Map<String, Object> parseEditableProfileFieldsJson(String json) {
        try {
            Type type = new TypeToken<Map<String, ? extends Object>>() { // from class: com.disney.id.android.Identity$parseEditableProfileFieldsJson$type$1
            }.getType();
            Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            return (Map) (gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.fromJson(json, type) : GsonInstrumentation.fromJson(gsonCreateStandardGson$default, json, type));
        } catch (JsonSyntaxException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordPageResultAfterBiometricCredentials(FlowResult result, TelemetryEventKey eventKey) {
        String str;
        if (getBiometrics$IdentitySDK_release().getCredentialsSentToPage()) {
            if (result instanceof FlowResult.UserCancelled) {
                str = "closed";
            } else {
                str = ((result instanceof FlowResult.Timeout) || (result instanceof FlowResult.Error)) ? "failed" : "success";
            }
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), eventKey, null, null, "biometricCredentials(result:" + str + ")", null, null, 54, null);
        }
    }

    public static /* synthetic */ Object setEditableProfileFields$default(Identity identity, List list, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        return identity.setEditableProfileFields((List<EditableProfileField>) list, identityOptions, (Continuation<? super APIResult<com.disney.id.android.core.guest.Guest>>) continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:49:0x020d  */
    /* JADX WARN: Code duplicated, block: B:52:0x023e  */
    /* JADX WARN: Code duplicated, block: B:55:0x024c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0252  */
    /* JADX WARN: Code duplicated, block: B:59:0x0271  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x01bc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x01fd, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x020d, please report this as an issue */
    public final Object setEditableProfileFieldsInternal(Map<String, ? extends Object> map, IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey, Continuation<? super APIResult<com.disney.id.android.core.guest.Guest>> continuation) {
        C00731 c00731;
        TelemetryEventKey telemetryEventKey2;
        Map<String, ? extends Object> map2;
        TelemetryEventKey telemetryEventKey3;
        ServiceGuestResult serviceGuestResult;
        InternalSDKError error;
        com.disney.id.android.core.guest.Guest guest;
        List<ProfileFieldError> fieldErrors;
        String str;
        IdentitySDKError identitySDKError;
        IdentityOptions identityOptions2 = identityOptions;
        if (continuation instanceof C00731) {
            c00731 = (C00731) continuation;
            int i = c00731.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00731.label = i - Integer.MIN_VALUE;
            } else {
                c00731 = new C00731(continuation);
            }
        } else {
            c00731 = new C00731(continuation);
        }
        Object objUpdateGuest = c00731.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00731.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objUpdateGuest);
            if (!getSession$IdentitySDK_release().isLoggedIn()) {
                Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "setEditableProfileFields failed - Not logged in", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, null, false, null, 56, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "NOT_LOGGED_IN"));
            }
            com.disney.id.android.session.Session session$IdentitySDK_release = getSession$IdentitySDK_release();
            c00731.L$0 = map;
            c00731.L$1 = identityOptions2;
            c00731.L$2 = telemetryEventKey;
            c00731.label = 1;
            Object objRefreshGuest = session$IdentitySDK_release.refreshGuest(identityOptions2, telemetryEventKey, c00731);
            if (objRefreshGuest != coroutine_suspended) {
                telemetryEventKey2 = telemetryEventKey;
                objUpdateGuest = objRefreshGuest;
                map2 = map;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            TelemetryEventKey telemetryEventKey4 = (TelemetryEventKey) c00731.L$2;
            IdentityOptions identityOptions3 = (IdentityOptions) c00731.L$1;
            map2 = (Map) c00731.L$0;
            ResultKt.throwOnFailure(objUpdateGuest);
            telemetryEventKey2 = telemetryEventKey4;
            identityOptions2 = identityOptions3;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TelemetryEventKey telemetryEventKey5 = (TelemetryEventKey) c00731.L$2;
            ResultKt.throwOnFailure(objUpdateGuest);
            telemetryEventKey3 = telemetryEventKey5;
        }
        serviceGuestResult = (ServiceGuestResult) objUpdateGuest;
        error = serviceGuestResult.getError();
        if (error != null) {
            guest = serviceGuestResult.getGuest();
            if (guest == null) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(guest)", false, null, 48, null);
                return new APIResult(null, createAndLogMissingGuestError(null));
            }
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey3, null, null, null, false, null, 62, null);
            return new APIResult(guest, null, 2, null);
        }
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey3, GraphErrorCodeKt.toApiTelemetryCategory(error, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR), GraphErrorCodeKt.toApiTelemetryCode(error, TelemetryErrorCode.ERROR_CODE_WRITE_ERROR), "error(" + InternalSDKErrorKt.telemetryName(error) + ")", false, null, 48, null);
        fieldErrors = serviceGuestResult.getFieldErrors();
        if (fieldErrors.isEmpty()) {
            str = "An error happened " + error;
        } else {
            str = "An error happened " + error + "; rejected fields: " + ProfileFieldErrorKt.toDeveloperMessageSummary(fieldErrors);
        }
        identitySDKError = new IdentitySDKError(InternalSDKErrorKt.toIdentitySDKError(error).getCode(), str);
        if (!fieldErrors.isEmpty()) {
            identitySDKError.setDetails$IdentitySDK_release(new IdentitySDKErrorDetails.ProfileFieldRejections(fieldErrors));
        }
        return new APIResult(null, identitySDKError);
        com.disney.id.android.core.guest.Guest guest2 = ((ServiceGuestResult) objUpdateGuest).getGuest();
        if (guest2 == null) {
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(guest)", false, null, 48, null);
            return new APIResult(null, createAndLogMissingGuestError(null));
        }
        String etag = guest2.getEtag();
        if (etag == null) {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "setEditableProfileFields failed - Missing etag", null, null, 12, null);
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "error(etagNotFound)", false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_VALUE, "etag not found"));
        }
        Map<String, Object> mapAuditEditableProfileFields = SetEditableProfileFieldExtensionsKt.auditEditableProfileFields(map2, guest2, getSiteConfigHolder$IdentitySDK_release().getSiteConfig());
        Map<String, Object> mapBuildUpdateProfileMap = SetEditableProfileFieldExtensionsKt.buildUpdateProfileMap(mapAuditEditableProfileFields, guest2);
        if (mapBuildUpdateProfileMap == null) {
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "setEditableProfileFields failed - No data", null, null, 12, null);
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_MISSING_VALUE, "error(noData)", false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "No field values provided"));
        }
        UpdateGuestRequest updateGuestRequest = new UpdateGuestRequest(null, etag, identityOptions2 != null ? identityOptions2.getReportingSource$IdentitySDK_release() : null, mapBuildUpdateProfileMap);
        com.disney.id.android.session.Session session$IdentitySDK_release2 = getSession$IdentitySDK_release();
        c00731.L$0 = SpillingKt.nullOutSpilledVariable(map2);
        c00731.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions2);
        c00731.L$2 = telemetryEventKey2;
        c00731.L$3 = SpillingKt.nullOutSpilledVariable(guest2);
        c00731.L$4 = SpillingKt.nullOutSpilledVariable(etag);
        c00731.L$5 = SpillingKt.nullOutSpilledVariable(mapAuditEditableProfileFields);
        c00731.L$6 = SpillingKt.nullOutSpilledVariable(mapBuildUpdateProfileMap);
        c00731.L$7 = SpillingKt.nullOutSpilledVariable(updateGuestRequest);
        c00731.label = 2;
        objUpdateGuest = session$IdentitySDK_release2.updateGuest(updateGuestRequest, identityOptions2, telemetryEventKey2, c00731);
        if (objUpdateGuest != coroutine_suspended) {
            telemetryEventKey3 = telemetryEventKey2;
            serviceGuestResult = (ServiceGuestResult) objUpdateGuest;
            error = serviceGuestResult.getError();
            if (error != null) {
                guest = serviceGuestResult.getGuest();
                if (guest == null) {
                    Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(guest)", false, null, 48, null);
                    return new APIResult(null, createAndLogMissingGuestError(null));
                }
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey3, null, null, null, false, null, 62, null);
                return new APIResult(guest, null, 2, null);
            }
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey3, GraphErrorCodeKt.toApiTelemetryCategory(error, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR), GraphErrorCodeKt.toApiTelemetryCode(error, TelemetryErrorCode.ERROR_CODE_WRITE_ERROR), "error(" + InternalSDKErrorKt.telemetryName(error) + ")", false, null, 48, null);
            fieldErrors = serviceGuestResult.getFieldErrors();
            if (fieldErrors.isEmpty()) {
                str = "An error happened " + error;
            } else {
                str = "An error happened " + error + "; rejected fields: " + ProfileFieldErrorKt.toDeveloperMessageSummary(fieldErrors);
            }
            identitySDKError = new IdentitySDKError(InternalSDKErrorKt.toIdentitySDKError(error).getCode(), str);
            if (!fieldErrors.isEmpty()) {
                identitySDKError.setDetails$IdentitySDK_release(new IdentitySDKErrorDetails.ProfileFieldRejections(fieldErrors));
            }
            return new APIResult(null, identitySDKError);
        }
        return coroutine_suspended;
    }

    public static /* synthetic */ Object setInlineNewsletters$default(Identity identity, InlineNewsletterDetail inlineNewsletterDetail, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        return identity.setInlineNewsletters(inlineNewsletterDetail, identityOptions, continuation);
    }

    @JvmStatic
    @NotNull
    public static final Identity shared() {
        return INSTANCE.shared();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldAttemptBypassAuthUI(BiometricSignInRoute route, TelemetryEventKey telemetryEventKey) {
        String str = null;
        String str2 = (String) getSecureStorage$IdentitySDK_release().getOptional(IdentitySession.KEY_SSO_TOKENS, null, String.class, telemetryEventKey);
        String str3 = (String) getSecureStorage$IdentitySDK_release().getOptional(IdentityBiometricSupport.LOGIN_VALUE, null, String.class, telemetryEventKey);
        if (str3 == null || str3.length() == 0) {
            str = "noLoginValue";
        } else if (route == BiometricSignInRoute.SSO_EXCHANGE && (str2 == null || str2.length() == 0 || !StringsKt.contains(str2, str3, true))) {
            str = "noSSOToken";
        } else if (!getSiteConfigController$IdentitySDK_release().isBiometricEnabledForClient()) {
            str = "notEnabled";
        } else if (getBiometrics$IdentitySDK_release().isOptedOut(telemetryEventKey)) {
            str = "optedOut";
        } else if (route == BiometricSignInRoute.SKIP_PROMPT) {
            str = "noSavedPassword";
        }
        String str4 = str;
        boolean z = str4 == null;
        if (telemetryEventKey != null) {
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, "bypass-auth-ui(" + z + ")", null, null, 54, null);
            if (str4 != null) {
                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, "biometricPrompt(skipped:" + str4 + ")", null, null, 54, null);
            }
        }
        return z;
    }

    static /* synthetic */ boolean shouldAttemptBypassAuthUI$default(Identity identity, BiometricSignInRoute biometricSignInRoute, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        return identity.shouldAttemptBypassAuthUI(biometricSignInRoute, telemetryEventKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldUseUXProxy(UXProxy uxProxy, TelemetryEventKey telemetryEventKey) {
        boolean z = uxProxy != null;
        if (z && telemetryEventKey != null) {
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, null, TelemetryTag.UX_PROXY_FLOW.getValue(), 30, null);
        }
        Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "***** SHOULD USE UX PROXY = " + z + " *****", null, null, 12, null);
        return z;
    }

    static /* synthetic */ boolean shouldUseUXProxy$default(Identity identity, UXProxy uXProxy, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        return identity.shouldUseUXProxy(uXProxy, telemetryEventKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:46:0x0188  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object streamingInterfaceGetToken(IdentityOptions identityOptions, boolean z, Continuation<? super APIResult<com.disney.id.android.core.token.Token>> continuation) throws NoWhenBranchMatchedException {
        C00751 c00751;
        Identity identity;
        APIResult aPIResult;
        TelemetryEventKey telemetryEventKey;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        if (continuation instanceof C00751) {
            c00751 = (C00751) continuation;
            int i = c00751.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00751.label = i - Integer.MIN_VALUE;
                identity = this;
            } else {
                identity = this;
                c00751 = identity.new C00751(continuation);
            }
        } else {
            identity = this;
            c00751 = identity.new C00751(continuation);
        }
        Object obj = c00751.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00751.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "getToken // serverUpdate = " + z, null, null, 12, null);
            IdentityOptions defaultOptions = identity.getDefaultOptions();
            IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identity.getTelemetry$IdentitySDK_release(), null, EventAction.API_GET_TOKEN, null, null, null, false, null, identityOptions2, 125, null);
            Telemetry telemetry$IdentitySDK_release = identity.getTelemetry$IdentitySDK_release();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("serverUpdate(%b)", Arrays.copyOf(new Object[]{Boxing.boxBoolean(z)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            Telemetry.appendCodes$default(telemetry$IdentitySDK_release, telemetryEventKeyStartEvent$default, null, null, str, null, null, 54, null);
            if (z) {
                IdentityTokenProvider tokenProvider$IdentitySDK_release = identity.getTokenProvider$IdentitySDK_release();
                c00751.L$0 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c00751.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions2);
                c00751.L$2 = telemetryEventKeyStartEvent$default;
                c00751.Z$0 = z;
                c00751.label = 1;
                Object tokenWithRefreshIfNeeded$IdentitySDK_release = tokenProvider$IdentitySDK_release.getTokenWithRefreshIfNeeded$IdentitySDK_release(telemetryEventKeyStartEvent$default, c00751);
                if (tokenWithRefreshIfNeeded$IdentitySDK_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                obj = tokenWithRefreshIfNeeded$IdentitySDK_release;
            } else {
                com.disney.id.android.model.Token authenticatedToken = identity.getTokenProvider$IdentitySDK_release().getAuthenticatedToken();
                if (authenticatedToken == null) {
                    authenticatedToken = identity.getTokenProvider$IdentitySDK_release().getDeviceToken();
                }
                if (authenticatedToken != null) {
                    telemetryEventKey = telemetryEventKeyStartEvent$default;
                    aPIResult = new APIResult(StreamingTokenKt.toToken(authenticatedToken).exposedCopy$IdentitySDK_release(), null, 2, null);
                } else {
                    aPIResult = new APIResult(null, IdentityTokenProvider.internalHandleMissingTokenError$default(identity.getTokenProvider$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, null, 14, null), 1, null);
                    telemetryEventKey = telemetryEventKeyStartEvent$default;
                }
            }
            Telemetry telemetry$IdentitySDK_release2 = identity.getTelemetry$IdentitySDK_release();
            com.disney.id.android.core.token.Token token = (com.disney.id.android.core.token.Token) aPIResult.getValue();
            Telemetry.finishEvent$default(telemetry$IdentitySDK_release2, telemetryEventKey, null, null, null, false, token != null ? token.getScope() : null, 30, null);
            return aPIResult;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        TelemetryEventKey telemetryEventKey2 = (TelemetryEventKey) c00751.L$2;
        ResultKt.throwOnFailure(obj);
        telemetryEventKey = telemetryEventKey2;
        TokenLookupResult tokenLookupResult = (TokenLookupResult) obj;
        if (tokenLookupResult instanceof TokenLookupResult.Success) {
            aPIResult = new APIResult(StreamingTokenKt.toToken(((TokenLookupResult.Success) tokenLookupResult).getToken()).exposedCopy$IdentitySDK_release(), null, 2, null);
        } else if (Intrinsics.areEqual(tokenLookupResult, TokenLookupResult.AuthenticationExpired.INSTANCE)) {
            aPIResult = new APIResult(null, IdentityTokenProvider.handleAuthenticationExpiredError$default(identity.getTokenProvider$IdentitySDK_release(), telemetryEventKey, null, null, 6, null), 1, null);
        } else {
            if (!Intrinsics.areEqual(tokenLookupResult, TokenLookupResult.Missing.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            aPIResult = new APIResult(null, IdentityTokenProvider.internalHandleMissingTokenError$default(identity.getTokenProvider$IdentitySDK_release(), telemetryEventKey, null, null, null, 14, null), 1, null);
        }
        Telemetry telemetry$IdentitySDK_release3 = identity.getTelemetry$IdentitySDK_release();
        com.disney.id.android.core.token.Token token2 = (com.disney.id.android.core.token.Token) aPIResult.getValue();
        Telemetry.finishEvent$default(telemetry$IdentitySDK_release3, telemetryEventKey, null, null, null, false, token2 != null ? token2.getScope() : null, 30, null);
        return aPIResult;
    }

    static /* synthetic */ Object streamingInterfaceGetToken$default(Identity identity, IdentityOptions identityOptions, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            identityOptions = null;
        }
        return identity.streamingInterfaceGetToken(identityOptions, z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object attemptRecovery$IdentitySDK_release(@Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super Boolean> continuation) {
        Identity$attemptRecovery$1 identity$attemptRecovery$1;
        if (continuation instanceof Identity$attemptRecovery$1) {
            identity$attemptRecovery$1 = (Identity$attemptRecovery$1) continuation;
            int i = identity$attemptRecovery$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                identity$attemptRecovery$1.label = i - Integer.MIN_VALUE;
            } else {
                identity$attemptRecovery$1 = new Identity$attemptRecovery$1(this, continuation);
            }
        } else {
            identity$attemptRecovery$1 = new Identity$attemptRecovery$1(this, continuation);
        }
        Object objAttemptRecovery = identity$attemptRecovery$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = identity$attemptRecovery$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAttemptRecovery);
            RecoveryHandler recoveryHandler = (RecoveryHandler) getRecoveryHandlerLazy$IdentitySDK_release().get();
            identity$attemptRecovery$1.L$0 = SpillingKt.nullOutSpilledVariable(telemetryEventKey);
            identity$attemptRecovery$1.label = 1;
            objAttemptRecovery = recoveryHandler.attemptRecovery(telemetryEventKey, identity$attemptRecovery$1);
            if (objAttemptRecovery == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAttemptRecovery);
        }
        if (((Boolean) objAttemptRecovery).booleanValue()) {
            _state.setValue(IdentityState.READY);
        }
        return objAttemptRecovery;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    @Nullable
    public final Object generateMagicLink(@NotNull String str, @NotNull List<MagicLinkClaim> list, @Nullable IdentityOptions identityOptions, @NotNull Continuation<? super APIResult<MagicLink>> continuation) {
        C00581 c00581;
        Identity identity;
        TelemetryEventKey telemetryEventKey;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        if (continuation instanceof C00581) {
            c00581 = (C00581) continuation;
            int i = c00581.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00581.label = i - Integer.MIN_VALUE;
                identity = this;
            } else {
                identity = this;
                c00581 = identity.new C00581(continuation);
            }
        } else {
            identity = this;
            c00581 = identity.new C00581(continuation);
        }
        C00581 c00582 = c00581;
        Object objGenerateMagicLink = c00582.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00582.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objGenerateMagicLink);
            Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "generateMagicLink // reason = " + str, null, null, 12, null);
            IdentityOptions defaultOptions = identity.getDefaultOptions();
            IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identity.getTelemetry$IdentitySDK_release(), null, EventAction.API_GENERATE_MAGIC_LINK, "reason(" + str + ")", null, null, false, null, identityOptions2, 121, null);
            if (!identity.getSession$IdentitySDK_release().isLoggedIn()) {
                Stumper.e$default(identity.getStumper$IdentitySDK_release(), TAG, "generateMagicLink failed - Not logged in", null, null, 12, null);
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, null, false, null, 56, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Called generateMagicLink while not logged in"));
            }
            com.disney.id.android.session.Session session$IdentitySDK_release = identity.getSession$IdentitySDK_release();
            c00582.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c00582.L$1 = SpillingKt.nullOutSpilledVariable(list);
            c00582.L$2 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c00582.L$3 = SpillingKt.nullOutSpilledVariable(identityOptions2);
            c00582.L$4 = telemetryEventKeyStartEvent$default;
            c00582.label = 1;
            objGenerateMagicLink = session$IdentitySDK_release.generateMagicLink(str, list, telemetryEventKeyStartEvent$default, identityOptions2, c00582);
            if (objGenerateMagicLink == coroutine_suspended) {
                return coroutine_suspended;
            }
            telemetryEventKey = telemetryEventKeyStartEvent$default;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TelemetryEventKey telemetryEventKey2 = (TelemetryEventKey) c00582.L$4;
            ResultKt.throwOnFailure(objGenerateMagicLink);
            telemetryEventKey = telemetryEventKey2;
        }
        GenerateMagicLinkResult generateMagicLinkResult = (GenerateMagicLinkResult) objGenerateMagicLink;
        MagicLink magicLink = generateMagicLinkResult.getMagicLink();
        if (magicLink != null) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
            return new APIResult(magicLink, null, 2, null);
        }
        InternalSDKError error = generateMagicLinkResult.getError();
        if (error == null) {
            error = new InternalSDKError.Unknown("Unknown error generating magic link");
        }
        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
        return new APIResult(null, InternalSDKErrorKt.toIdentitySDKError(error));
    }

    @NotNull
    public final com.disney.id.android.core.biometrics.BiometricSupport getBiometrics$IdentitySDK_release() {
        com.disney.id.android.core.biometrics.BiometricSupport biometricSupport = this.biometrics;
        if (biometricSupport != null) {
            return biometricSupport;
        }
        Intrinsics.throwUninitializedPropertyAccessException("biometrics");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Nullable
    public final Object getConsentToken(@Nullable IdentityOptions identityOptions, @NotNull Continuation<? super APIResult<ConsentToken>> continuation) {
        C00601 c00601;
        Identity identity;
        TelemetryEventKey telemetryEventKey;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        if (continuation instanceof C00601) {
            c00601 = (C00601) continuation;
            int i = c00601.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00601.label = i - Integer.MIN_VALUE;
                identity = this;
            } else {
                identity = this;
                c00601 = identity.new C00601(continuation);
            }
        } else {
            identity = this;
            c00601 = identity.new C00601(continuation);
        }
        Object obj = c00601.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00601.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "getConsentToken", null, null, 12, null);
            IdentityOptions defaultOptions = identity.getDefaultOptions();
            IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identity.getTelemetry$IdentitySDK_release(), null, EventAction.API_GET_CONSENT_TOKEN, null, null, null, false, null, identityOptions2, 125, null);
            if (!identity.getSession$IdentitySDK_release().isLoggedIn()) {
                Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "getConsentToken failed - Not logged in", null, null, 12, null);
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, null, false, null, 56, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Called getConsentToken while not logged in"));
            }
            com.disney.id.android.session.Session session$IdentitySDK_release = identity.getSession$IdentitySDK_release();
            c00601.L$0 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c00601.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions2);
            c00601.L$2 = telemetryEventKeyStartEvent$default;
            c00601.label = 1;
            Object consentToken = session$IdentitySDK_release.getConsentToken(telemetryEventKeyStartEvent$default, identityOptions2, c00601);
            if (consentToken == coroutine_suspended) {
                return coroutine_suspended;
            }
            telemetryEventKey = telemetryEventKeyStartEvent$default;
            obj = consentToken;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TelemetryEventKey telemetryEventKey2 = (TelemetryEventKey) c00601.L$2;
            ResultKt.throwOnFailure(obj);
            telemetryEventKey = telemetryEventKey2;
        }
        ConsentToken consentToken2 = ((ConsentTokenResult) obj).getConsentToken();
        if (consentToken2 != null) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
            return new APIResult(consentToken2, null, 2, null);
        }
        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "missing(consentToken)", false, null, 48, null);
        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.SERVICE_FAILURE, "Consent Token Result was missing actual token"));
    }

    @Nullable
    public final IdentityOptions getDefaultOptions() {
        return this._defaultOptions.get();
    }

    @NotNull
    public final p0 getDefaultScope$IdentitySDK_release() {
        p0 p0Var = this.defaultScope;
        if (p0Var != null) {
            return p0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("defaultScope");
        return null;
    }

    @NotNull
    public final RegisteredDeviceHolder getDeviceHolder$IdentitySDK_release() {
        RegisteredDeviceHolder registeredDeviceHolder = this.deviceHolder;
        if (registeredDeviceHolder != null) {
            return registeredDeviceHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deviceHolder");
        return null;
    }

    @NotNull
    public final DSLProvider getDslProvider$IdentitySDK_release() {
        DSLProvider dSLProvider = this.dslProvider;
        if (dSLProvider != null) {
            return dSLProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dslProvider");
        return null;
    }

    @Nullable
    public final Object getEditableProfileFields(boolean z, @Nullable IdentityOptions identityOptions, @NotNull Continuation<? super APIResult<EditableProfileFieldsResult>> continuation) {
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getEditableProfileFields // forceRefresh = " + z, LogCategory.GUEST, null, 8, null);
        IdentityOptions defaultOptions = getDefaultOptions();
        IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
        return getEditableProfileFieldsInternal(z, identityOptions2, Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_GET_EDITABLE_PROFILE_FIELDS, null, null, null, false, null, identityOptions2, 125, null), continuation);
    }

    @NotNull
    public final h0<IdentityEvent> getEventFlow() {
        return getSession$IdentitySDK_release().getEventFlow();
    }

    @Override // com.disney.id.android.TokenProvider
    @Nullable
    public Object getGrant(@NotNull Continuation<? super SIResult<Grant>> continuation) {
        return getTokenProvider$IdentitySDK_release().getGrant(continuation);
    }

    @Nullable
    public final Object getGuest(boolean z, @Nullable IdentityOptions identityOptions, @NotNull Continuation<? super APIResult<com.disney.id.android.core.guest.Guest>> continuation) {
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getGuest // forceRefresh = " + z, LogCategory.GUEST, null, 8, null);
        IdentityOptions defaultOptions = getDefaultOptions();
        IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
        return getGuestInternal(z, Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_GET_GUEST, null, null, null, false, null, identityOptions2, 125, null), identityOptions2, continuation);
    }

    @NotNull
    public final IdentityConfig getIdentityConfig$IdentitySDK_release() {
        IdentityConfig identityConfig = this.identityConfig;
        if (identityConfig != null) {
            return identityConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identityConfig");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:40:0x0147  */
    /* JADX WARN: Code duplicated, block: B:42:0x0154  */
    /* JADX WARN: Code duplicated, block: B:44:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x00f2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x0154, please report this as an issue */
    @Nullable
    public final Object getInlineNewsletters(@NotNull String str, @Nullable IdentityOptions identityOptions, @NotNull Continuation<? super APIResult<InlineNewsletterDetail>> continuation) {
        C00631 c00631;
        String str2;
        TelemetryEventKey telemetryEventKey;
        TelemetryEventKey telemetryEventKey2;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        com.disney.id.android.core.guest.Guest guest;
        com.disney.id.android.model.AgeBand ageBand;
        List<NewsletterCampaign> newslettersByCampaignId;
        String detectedCountry;
        ArrayList arrayList;
        com.disney.id.android.core.guest.Profile profile;
        List<LegalDisclosure> legalDisclosures;
        List<com.disney.id.android.core.guest.Marketing> marketing;
        com.disney.id.android.core.guest.Profile profile2;
        if (continuation instanceof C00631) {
            c00631 = (C00631) continuation;
            int i = c00631.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00631.label = i - Integer.MIN_VALUE;
            } else {
                c00631 = new C00631(continuation);
            }
        } else {
            c00631 = new C00631(continuation);
        }
        Object obj = c00631.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00631.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getInlineNewsletters", null, null, 12, null);
            IdentityOptions defaultOptions = getDefaultOptions();
            IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_GET_INLINE_NEWSLETTERS, null, null, null, false, null, identityOptions2, 125, null);
            if (getSession$IdentitySDK_release().isLoggedIn()) {
                com.disney.id.android.session.Session session$IdentitySDK_release = getSession$IdentitySDK_release();
                c00631.L$0 = str;
                c00631.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c00631.L$2 = SpillingKt.nullOutSpilledVariable(identityOptions2);
                c00631.L$3 = telemetryEventKeyStartEvent$default;
                c00631.label = 1;
                Object objRefreshGuest = session$IdentitySDK_release.refreshGuest(identityOptions2, telemetryEventKeyStartEvent$default, c00631);
                if (objRefreshGuest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                telemetryEventKey2 = telemetryEventKeyStartEvent$default;
                obj = objRefreshGuest;
                str2 = str;
            } else {
                str2 = str;
                telemetryEventKey = telemetryEventKeyStartEvent$default;
            }
            guest = getSession$IdentitySDK_release().guest();
            if (guest != null || (profile2 = guest.getProfile()) == null || (ageBand = profile2.getAgeBand()) == null) {
                ageBand = com.disney.id.android.model.AgeBand.ADULT;
            }
            if (ageBand == com.disney.id.android.model.AgeBand.CHILD) {
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Guest was a CHILD in getInlineNewsletters", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_AGE_GATED, "ageband(" + ageBand + ")", false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.AGE_GATED, "ageBand(" + ageBand + ")"));
            }
            newslettersByCampaignId = getSiteConfigHolder$IdentitySDK_release().getNewslettersByCampaignId(str2, ageBand);
            if (newslettersByCampaignId == null) {
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "No campaign found for " + str2, null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NO_VALID_CAMPAIGN, "campaignId(" + str2 + ")", false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NO_VALID_CAMPAIGN, "No campaign found for: " + str2));
            }
            detectedCountry = getSiteConfigHolder$IdentitySDK_release().getDetectedCountry();
            if (detectedCountry != null || !detectedCountry.equals(Locale.US.getCountry())) {
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Country was not US in getInlineNewsletters", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_LOCATION, "country(" + getSiteConfigHolder$IdentitySDK_release().getDetectedCountry() + ")", false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_LOCATION, "country(" + getSiteConfigHolder$IdentitySDK_release().getDetectedCountry() + ")"));
            }
            if (guest == null || (marketing = guest.getMarketing()) == null || !getSession$IdentitySDK_release().isLoggedIn() || !isAllOptedIn(marketing, newslettersByCampaignId)) {
                if (getSession$IdentitySDK_release().isLoggedIn() || (legalDisclosures = getSiteConfigHolder$IdentitySDK_release().getLegalDisclosures(ageBand)) == null) {
                    arrayList = null;
                } else {
                    List<LegalDisclosure> list = legalDisclosures;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(SiteConfigExtensionsKt.toDisclosure((LegalDisclosure) it.next()));
                    }
                }
                InlineNewsletterDetail inlineNewsletterDetail = new InlineNewsletterDetail(str2, (guest == null || (profile = guest.getProfile()) == null) ? null : profile.getEmail(), arrayList, getDetails(newslettersByCampaignId, getSession$IdentitySDK_release().isLoggedIn(), guest != null ? guest.getMarketing() : null));
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
                return new APIResult(inlineNewsletterDetail, null);
            }
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "User was opted in to all in getInlineNewsletters", null, null, 12, null);
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_ALREADY_OPTED_IN, "campaignId(" + str2 + ")", false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.ALREADY_OPTED_IN, "All marketing opted in for campaignId " + str2));
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        telemetryEventKey2 = (TelemetryEventKey) c00631.L$3;
        str2 = (String) c00631.L$0;
        ResultKt.throwOnFailure(obj);
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "refresh guest " + ((ServiceGuestResult) obj), null, null, 12, null);
        telemetryEventKey = telemetryEventKey2;
        guest = getSession$IdentitySDK_release().guest();
        if (guest != null) {
            ageBand = com.disney.id.android.model.AgeBand.ADULT;
        } else {
            ageBand = com.disney.id.android.model.AgeBand.ADULT;
        }
        if (ageBand == com.disney.id.android.model.AgeBand.CHILD) {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Guest was a CHILD in getInlineNewsletters", null, null, 12, null);
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_AGE_GATED, "ageband(" + ageBand + ")", false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.AGE_GATED, "ageBand(" + ageBand + ")"));
        }
        newslettersByCampaignId = getSiteConfigHolder$IdentitySDK_release().getNewslettersByCampaignId(str2, ageBand);
        if (newslettersByCampaignId == null) {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "No campaign found for " + str2, null, null, 12, null);
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NO_VALID_CAMPAIGN, "campaignId(" + str2 + ")", false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NO_VALID_CAMPAIGN, "No campaign found for: " + str2));
        }
        detectedCountry = getSiteConfigHolder$IdentitySDK_release().getDetectedCountry();
        if (detectedCountry != null) {
        }
        Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Country was not US in getInlineNewsletters", null, null, 12, null);
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_LOCATION, "country(" + getSiteConfigHolder$IdentitySDK_release().getDetectedCountry() + ")", false, null, 48, null);
        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_LOCATION, "country(" + getSiteConfigHolder$IdentitySDK_release().getDetectedCountry() + ")"));
    }

    @NotNull
    public final com.disney.id.android.core.migration.MigrationHandler getMigrationHandler$IdentitySDK_release() {
        com.disney.id.android.core.migration.MigrationHandler migrationHandler = this.migrationHandler;
        if (migrationHandler != null) {
            return migrationHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("migrationHandler");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0179  */
    /* JADX WARN: Code duplicated, block: B:46:0x017e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0181  */
    /* JADX WARN: Code duplicated, block: B:49:0x0183  */
    /* JADX WARN: Code duplicated, block: B:51:0x018d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x018f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0199  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:75:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:88:0x0202  */
    @Nullable
    public final Object getMobilePhoneNumber(boolean z, @Nullable IdentityOptions identityOptions, @NotNull Continuation<? super APIResult<MobilePhoneNumber>> continuation) {
        C00641 c00641;
        Ref.ObjectRef objectRef;
        APIResult aPIResult;
        TelemetryEventKey telemetryEventKey;
        Ref.ObjectRef objectRef2;
        boolean z2;
        TelemetryEventKey telemetryEventKey2;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        IdentitySDKError error;
        IdentitySDKErrorCode code;
        int i;
        InternalSDKError.ResponseError responseError;
        TelemetryErrorCategory apiTelemetryCategory;
        TelemetryErrorCode apiTelemetryCode;
        String str;
        InternalSDKError internalSDKError;
        TelemetryErrorCategory apiTelemetryCategory2;
        String str2;
        boolean z3 = z;
        if (continuation instanceof C00641) {
            c00641 = (C00641) continuation;
            int i2 = c00641.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00641.label = i2 - Integer.MIN_VALUE;
            } else {
                c00641 = new C00641(continuation);
            }
        } else {
            c00641 = new C00641(continuation);
        }
        Object objRefreshUser = c00641.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c00641.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objRefreshUser);
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getMobilePhoneNumber // forceRefresh = " + z3, LogCategory.GUEST, null, 8, null);
            IdentityOptions defaultOptions = getDefaultOptions();
            IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_GET_MOBILE_PHONE_NUMBER, null, null, null, false, null, identityOptions2, 125, null);
            IdentityOptions identityOptions3 = identityOptions2;
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, "forceRefreshRequested(" + z3 + ")", null, null, 54, null);
            objectRef = new Ref.ObjectRef();
            if (!getSession$IdentitySDK_release().isLoggedIn()) {
                Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getMobilePhoneNumber failed - Not logged in", null, null, 12, null);
                aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "NOT_LOGGED_IN"));
            } else if (z3) {
                com.disney.id.android.session.Session session$IdentitySDK_release = getSession$IdentitySDK_release();
                c00641.L$0 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c00641.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                c00641.L$2 = telemetryEventKeyStartEvent$default;
                c00641.L$3 = objectRef;
                c00641.L$4 = SpillingKt.nullOutSpilledVariable(this);
                c00641.Z$0 = z3;
                c00641.I$0 = 0;
                c00641.label = 1;
                objRefreshUser = session$IdentitySDK_release.refreshUser(identityOptions3, telemetryEventKeyStartEvent$default, c00641);
                if (objRefreshUser == coroutine_suspended) {
                    return coroutine_suspended;
                }
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                objectRef2 = objectRef;
            } else {
                User user = getSession$IdentitySDK_release().user();
                aPIResult = user != null ? new APIResult(user.getMobilePhoneNumber(), null, 2, null) : new APIResult(null, createAndLogMissingGuestError(telemetryEventKeyStartEvent$default));
            }
            z2 = z3;
            telemetryEventKey2 = telemetryEventKeyStartEvent$default;
            error = aPIResult.getError();
            if (error != null) {
                code = error.getCode();
            } else {
                code = null;
            }
            if (code == null) {
                i = -1;
            } else {
                i = WhenMappings.$EnumSwitchMapping$0[code.ordinal()];
            }
            if (i != 1) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, null, false, null, 56, null);
                return aPIResult;
            }
            if (i != 2) {
                Telemetry telemetry$IdentitySDK_release = getTelemetry$IdentitySDK_release();
                internalSDKError = (InternalSDKError) objectRef.element;
                if (internalSDKError != null) {
                    apiTelemetryCategory2 = GraphErrorCodeKt.toApiTelemetryCategory(internalSDKError, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR);
                } else {
                    apiTelemetryCategory2 = null;
                }
                InternalSDKError internalSDKError2 = (InternalSDKError) objectRef.element;
                TelemetryErrorCode apiTelemetryCode2 = internalSDKError2 != null ? GraphErrorCodeKt.toApiTelemetryCode(internalSDKError2, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE) : null;
                if (z2) {
                    str2 = "localCopyReturned(false)";
                } else {
                    str2 = "localCopyReturned(true)";
                }
                Telemetry.finishEvent$default(telemetry$IdentitySDK_release, telemetryEventKey2, apiTelemetryCategory2, apiTelemetryCode2, str2, z2, null, 32, null);
                return aPIResult;
            }
            Object obj = objectRef.element;
            responseError = obj instanceof InternalSDKError.ResponseError ? (InternalSDKError.ResponseError) obj : null;
            Telemetry telemetry$IdentitySDK_release2 = getTelemetry$IdentitySDK_release();
            if (responseError != null || (apiTelemetryCategory = GraphErrorCodeKt.toApiTelemetryCategory(responseError, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR)) == null) {
                apiTelemetryCategory = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
            }
            TelemetryErrorCategory telemetryErrorCategory = apiTelemetryCategory;
            if (responseError != null || (apiTelemetryCode = GraphErrorCodeKt.toApiTelemetryCode(responseError, TelemetryErrorCode.ERROR_CODE_GUEST_MISSING)) == null) {
                apiTelemetryCode = TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR;
            }
            TelemetryErrorCode telemetryErrorCode = apiTelemetryCode;
            if (z2) {
                str = "missing(user),localCopyReturned(false)";
            } else {
                str = "missing(user)";
            }
            Telemetry.finishEvent$default(telemetry$IdentitySDK_release2, telemetryEventKey2, telemetryErrorCategory, telemetryErrorCode, str, z2, null, 32, null);
            return aPIResult;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z3 = c00641.Z$0;
        objectRef2 = (Ref.ObjectRef) c00641.L$3;
        telemetryEventKey = (TelemetryEventKey) c00641.L$2;
        ResultKt.throwOnFailure(objRefreshUser);
        ServiceUserResult serviceUserResult = (ServiceUserResult) objRefreshUser;
        InternalSDKError error2 = serviceUserResult.getError();
        if (error2 != null) {
            objectRef2.element = error2;
            aPIResult = new APIResult(null, InternalSDKErrorKt.toIdentitySDKError(error2));
        } else {
            User user2 = serviceUserResult.getUser();
            aPIResult = new APIResult(user2 != null ? user2.getMobilePhoneNumber() : null, null, 2, null);
        }
        z2 = z3;
        objectRef = objectRef2;
        telemetryEventKey2 = telemetryEventKey;
        error = aPIResult.getError();
        if (error != null) {
            code = error.getCode();
        } else {
            code = null;
        }
        if (code == null) {
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[code.ordinal()];
        }
        if (i != 1) {
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, null, false, null, 56, null);
            return aPIResult;
        }
        if (i != 2) {
            Telemetry telemetry$IdentitySDK_release3 = getTelemetry$IdentitySDK_release();
            internalSDKError = (InternalSDKError) objectRef.element;
            if (internalSDKError != null) {
                apiTelemetryCategory2 = GraphErrorCodeKt.toApiTelemetryCategory(internalSDKError, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR);
            } else {
                apiTelemetryCategory2 = null;
            }
            InternalSDKError internalSDKError3 = (InternalSDKError) objectRef.element;
            TelemetryErrorCode apiTelemetryCode3 = internalSDKError3 != null ? GraphErrorCodeKt.toApiTelemetryCode(internalSDKError3, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE) : null;
            if (z2) {
                str2 = "localCopyReturned(false)";
            } else {
                str2 = "localCopyReturned(true)";
            }
            Telemetry.finishEvent$default(telemetry$IdentitySDK_release3, telemetryEventKey2, apiTelemetryCategory2, apiTelemetryCode3, str2, z2, null, 32, null);
            return aPIResult;
        }
        Object obj2 = objectRef.element;
        if (obj2 instanceof InternalSDKError.ResponseError) {
        }
        Telemetry telemetry$IdentitySDK_release4 = getTelemetry$IdentitySDK_release();
        if (responseError != null) {
            apiTelemetryCategory = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
        } else {
            apiTelemetryCategory = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
        }
        TelemetryErrorCategory telemetryErrorCategory2 = apiTelemetryCategory;
        if (responseError != null) {
            apiTelemetryCode = TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR;
        } else {
            apiTelemetryCode = TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR;
        }
        TelemetryErrorCode telemetryErrorCode2 = apiTelemetryCode;
        if (z2) {
            str = "missing(user),localCopyReturned(false)";
        } else {
            str = "missing(user)";
        }
        Telemetry.finishEvent$default(telemetry$IdentitySDK_release4, telemetryEventKey2, telemetryErrorCategory2, telemetryErrorCode2, str, z2, null, 32, null);
        return aPIResult;
    }

    @NotNull
    public final OIDCHandler getOidcHandler$IdentitySDK_release() {
        OIDCHandler oIDCHandler = this.oidcHandler;
        if (oIDCHandler != null) {
            return oIDCHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("oidcHandler");
        return null;
    }

    @Override // com.disney.id.android.TokenProvider
    @Nullable
    public Object getProviderToken(@NotNull Continuation<? super SIResult<com.disney.id.android.model.Token>> continuation) {
        return getTokenProvider$IdentitySDK_release().getProviderToken(continuation);
    }

    @Override // com.disney.id.android.TokenProvider
    @Nullable
    public Object getProviderTokenWithoutRefresh(@NotNull Continuation<? super SIResult<com.disney.id.android.model.Token>> continuation) {
        return getTokenProvider$IdentitySDK_release().getProviderTokenWithoutRefresh();
    }

    @NotNull
    public final RecaptchaProvider getRecaptchaProvider$IdentitySDK_release() {
        RecaptchaProvider recaptchaProvider = this.recaptchaProvider;
        if (recaptchaProvider != null) {
            return recaptchaProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recaptchaProvider");
        return null;
    }

    @NotNull
    public final im0.a<RecoveryHandler> getRecoveryHandlerLazy$IdentitySDK_release() {
        im0.a<RecoveryHandler> aVar = this.recoveryHandlerLazy;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recoveryHandlerLazy");
        return null;
    }

    @NotNull
    public final String getSWID() {
        Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_GET_SWID, null, null, null, true, null, null, 221, null);
        String str = getSwid$IdentitySDK_release().get();
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "SWID: " + str, LogCategory.UI, null, 8, null);
        return str;
    }

    @NotNull
    public final LocalStorage getSecureStorage$IdentitySDK_release() {
        LocalStorage localStorage = this.secureStorage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("secureStorage");
        return null;
    }

    @NotNull
    public final ServerTimeHolder getServerTimeHolder$IdentitySDK_release() {
        ServerTimeHolder serverTimeHolder = this.serverTimeHolder;
        if (serverTimeHolder != null) {
            return serverTimeHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("serverTimeHolder");
        return null;
    }

    @NotNull
    public final com.disney.id.android.session.Session getSession$IdentitySDK_release() {
        com.disney.id.android.session.Session session = this.session;
        if (session != null) {
            return session;
        }
        Intrinsics.throwUninitializedPropertyAccessException("session");
        return null;
    }

    @NotNull
    public final SessionProviderHolder getSessionProviderHolder$IdentitySDK_release() {
        SessionProviderHolder sessionProviderHolder = this.sessionProviderHolder;
        if (sessionProviderHolder != null) {
            return sessionProviderHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sessionProviderHolder");
        return null;
    }

    @NotNull
    public final SiteConfigController getSiteConfigController$IdentitySDK_release() {
        SiteConfigController siteConfigController = this.siteConfigController;
        if (siteConfigController != null) {
            return siteConfigController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("siteConfigController");
        return null;
    }

    @NotNull
    public final SiteConfigHolder getSiteConfigHolder$IdentitySDK_release() {
        SiteConfigHolder siteConfigHolder = this.siteConfigHolder;
        if (siteConfigHolder != null) {
            return siteConfigHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("siteConfigHolder");
        return null;
    }

    @NotNull
    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    @NotNull
    public final com.disney.id.android.core.swid.SWID getSwid$IdentitySDK_release() {
        com.disney.id.android.core.swid.SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    @NotNull
    public final Telemetry getTelemetry$IdentitySDK_release() {
        Telemetry telemetry = this.telemetry;
        if (telemetry != null) {
            return telemetry;
        }
        Intrinsics.throwUninitializedPropertyAccessException("telemetry");
        return null;
    }

    @NotNull
    public final TelemetryHolder getTelemetryHolder$IdentitySDK_release() {
        TelemetryHolder telemetryHolder = this.telemetryHolder;
        if (telemetryHolder != null) {
            return telemetryHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("telemetryHolder");
        return null;
    }

    @JvmOverloads
    @Nullable
    public final Object getToken(@Nullable IdentityOptions identityOptions, @NotNull Continuation<? super APIResult<com.disney.id.android.core.token.Token>> continuation) {
        return getToken$default(this, identityOptions, false, continuation, 2, null);
    }

    @NotNull
    public final TokenHolder getTokenHolder$IdentitySDK_release() {
        TokenHolder tokenHolder = this.tokenHolder;
        if (tokenHolder != null) {
            return tokenHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tokenHolder");
        return null;
    }

    @NotNull
    public final IdentityTokenProvider getTokenProvider$IdentitySDK_release() {
        IdentityTokenProvider identityTokenProvider = this.tokenProvider;
        if (identityTokenProvider != null) {
            return identityTokenProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tokenProvider");
        return null;
    }

    @NotNull
    public final LocalStorage getUnsecureStorage$IdentitySDK_release() {
        LocalStorage localStorage = this.unsecureStorage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("unsecureStorage");
        return null;
    }

    public final boolean isLoggedIn() {
        boolean zIsLoggedIn = getSession$IdentitySDK_release().isLoggedIn();
        Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_IS_LOGGED_IN, "loggedin(" + zIsLoggedIn + ")", null, null, true, null, null, 217, null);
        return zIsLoggedIn;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:116:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:138:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:139:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:141:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:142:0x06f2  */
    /* JADX WARN: Code duplicated, block: B:144:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:145:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:147:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:148:0x0702  */
    /* JADX WARN: Code duplicated, block: B:150:0x0706  */
    /* JADX WARN: Code duplicated, block: B:151:0x0709  */
    /* JADX WARN: Code duplicated, block: B:153:0x070d  */
    /* JADX WARN: Code duplicated, block: B:157:0x074a  */
    /* JADX WARN: Code duplicated, block: B:172:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:173:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:176:0x0806  */
    /* JADX WARN: Code duplicated, block: B:178:0x080a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x080c  */
    /* JADX WARN: Code duplicated, block: B:180:0x0811  */
    /* JADX WARN: Code duplicated, block: B:183:0x0816  */
    /* JADX WARN: Code duplicated, block: B:184:0x081a  */
    /* JADX WARN: Code duplicated, block: B:187:0x0839  */
    /* JADX WARN: Code duplicated, block: B:188:0x083e  */
    /* JADX WARN: Code duplicated, block: B:190:0x0841  */
    /* JADX WARN: Code duplicated, block: B:193:0x0873  */
    /* JADX WARN: Code duplicated, block: B:195:0x087b  */
    /* JADX WARN: Code duplicated, block: B:197:0x08a4  */
    /* JADX WARN: Code duplicated, block: B:200:0x0904  */
    /* JADX WARN: Code duplicated, block: B:203:0x0933  */
    /* JADX WARN: Code duplicated, block: B:236:0x0a27  */
    /* JADX WARN: Code duplicated, block: B:237:0x0a2c  */
    /* JADX WARN: Code duplicated, block: B:239:0x0a2f  */
    /* JADX WARN: Code duplicated, block: B:241:0x0a54  */
    /* JADX WARN: Code duplicated, block: B:243:0x0a5a  */
    /* JADX WARN: Code duplicated, block: B:244:0x0a5d  */
    /* JADX WARN: Code duplicated, block: B:246:0x0a61  */
    /* JADX WARN: Code duplicated, block: B:247:0x0a64  */
    /* JADX WARN: Code duplicated, block: B:249:0x0a68  */
    /* JADX WARN: Code duplicated, block: B:250:0x0a6b  */
    /* JADX WARN: Code duplicated, block: B:252:0x0a6f  */
    /* JADX WARN: Code duplicated, block: B:255:0x0aa4  */
    /* JADX WARN: Code duplicated, block: B:70:0x0376  */
    /* JADX WARN: Code duplicated, block: B:80:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0b14, code lost:
    
        if (r2 == r3) goto L257;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object launchEmailVerification(@NotNull Context context, @Nullable IdentityOptions identityOptions, @NotNull Continuation<? super APIResult<GuestResult>> continuation) throws Throwable {
        C00661 c00661;
        IdentityPage identityPage;
        EventAction eventAction;
        String str;
        String str2;
        IdentityOptions identityOptions2;
        Map linkedHashMap;
        String str3;
        String str4;
        int i;
        Gson gsonCreateStandardGson$default;
        BiometricSignInRoute biometricSignInRouteFrom$default;
        Gson gson;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        IdentityOptions identityOptions3;
        Context context2;
        IdentityPage identityPage2;
        BiometricSignInRoute biometricSignInRoute;
        IdentityOptions identityOptions4;
        int i2;
        IdentityOptions identityOptions5;
        TelemetryEventKey telemetryEventKey;
        Identity identity;
        Object objBypassAuthUI;
        Identity identity2;
        Context context3;
        Context context4;
        TelemetryEventKey telemetryEventKey2;
        int i3;
        IdentityOptions identityOptions6;
        String loginValue;
        IdentityOptions.DisplayOptions displayOptions;
        Boolean darkTheme;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        Map map;
        String str10;
        String str11;
        String str12;
        String str13;
        Object objB;
        PlatformExperience platform;
        IdentityOptions identityOptions7;
        String str14;
        String str15;
        Object objBeginUXProxyFlow;
        TelemetryEventKey telemetryEventKey3;
        Boolean suppressCreateAccount$IdentitySDK_release;
        String str16;
        String str17;
        IdentityOptions identityOptions8;
        Boolean suppressCreateAccount$IdentitySDK_release2;
        IdentityOptions.DisplayOptions displayOptions2;
        TelemetryEventKey telemetryEventKey4;
        Identity identity3;
        Object objB2;
        Identity identity4;
        TelemetryEventKey telemetryEventKey5;
        FlowResult flowResult2;
        TelemetryEventKey telemetryEventKey6;
        com.disney.id.android.core.guest.Guest guest;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release;
        APIResult aPIResult;
        FlowResult flowResult3;
        TelemetryEventKey telemetryEventKey7;
        com.disney.id.android.core.guest.Guest guest2;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release2;
        String str18;
        Context context5 = context;
        if (continuation instanceof C00661) {
            c00661 = (C00661) continuation;
            int i4 = c00661.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c00661.label = i4 - Integer.MIN_VALUE;
            } else {
                c00661 = new C00661(continuation);
            }
        } else {
            c00661 = new C00661(continuation);
        }
        C00661 c00662 = c00661;
        Object obj = c00662.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c00662.label;
        String str19 = "Failure loading the Guest";
        String str20 = BridgeResult.LOGIN_FAILURE;
        String str21 = ")";
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            identityPage = IdentityPage.EmailVerification.INSTANCE;
            eventAction = EventAction.API_LAUNCH_EMAIL_VERIFICATION;
            Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Launching Email Verification", null, null, 12, null);
            IdentityOptions defaultOptions = getDefaultOptions();
            str = "Launching Email Verification";
            IdentityOptions identityOptions9 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
            Telemetry telemetry$IdentitySDK_release = getTelemetry$IdentitySDK_release();
            boolean z = (identityOptions9 != null ? identityOptions9.getLoginValue() : null) != null;
            StringBuilder sb = new StringBuilder();
            str2 = "Timed out waiting for web page to be ready";
            sb.append("loginValueProvided(");
            sb.append(z);
            sb.append(")");
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(telemetry$IdentitySDK_release, null, eventAction, sb.toString(), null, null, false, null, identityOptions9, 121, null);
            identityOptions2 = identityOptions9;
            linkedHashMap = new LinkedHashMap();
            str3 = "USER_CANCELLED";
            str4 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
            getBiometrics$IdentitySDK_release().setBiometricBypassCancelled(false);
            getBiometrics$IdentitySDK_release().setBiometricAuthenticated(false);
            getBiometrics$IdentitySDK_release().setCredentialsSentToPage(false);
            IdentitySDKError identitySDKErrorCheckLoginState = checkLoginState(identityPage, telemetryEventKeyStartEvent$default);
            if (identitySDKErrorCheckLoginState != null) {
                return new APIResult(null, identitySDKErrorCheckLoginState);
            }
            if (identityPage == null) {
                i = Intrinsics.areEqual(identityPage, IdentityPage.Reauth.INSTANCE) ? 1 : 0;
                if (identityOptions2 == null && (displayOptions = identityOptions2.getDisplayOptions()) != null && (darkTheme = displayOptions.getDarkTheme()) != null) {
                    linkedHashMap.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
                    Unit unit = Unit.INSTANCE;
                }
                gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
                if (identityOptions2 == null && (loginValue = identityOptions2.getLoginValue()) != null) {
                    Map mapMapOf = MapsKt.mapOf(TuplesKt.to(LOGIN_HINT_KEY, loginValue));
                    linkedHashMap.put(TWDC_AUTH_OPTIONS_KEY, gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.toJson(mapMapOf) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, mapMapOf));
                    Unit unit2 = Unit.INSTANCE;
                }
                biometricSignInRouteFrom$default = BiometricSignInRoute.Companion.from$default(BiometricSignInRoute.INSTANCE, false, getBiometrics$IdentitySDK_release().hasStoredPassword(telemetryEventKeyStartEvent$default), false, 4, null);
                if (i == 0 && shouldAttemptBypassAuthUI(biometricSignInRouteFrom$default, telemetryEventKeyStartEvent$default)) {
                    com.disney.id.android.core.biometrics.BiometricSupport biometrics$IdentitySDK_release = getBiometrics$IdentitySDK_release();
                    gson = gsonCreateStandardGson$default;
                    c00662.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                    c00662.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
                    c00662.L$2 = this;
                    c00662.L$3 = context5;
                    c00662.L$4 = identityPage;
                    c00662.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                    c00662.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions);
                    c00662.L$7 = SpillingKt.nullOutSpilledVariable(str);
                    c00662.L$8 = telemetryEventKeyStartEvent$default;
                    c00662.L$9 = linkedHashMap;
                    c00662.L$10 = identityOptions2;
                    c00662.L$11 = SpillingKt.nullOutSpilledVariable(gson);
                    c00662.L$12 = SpillingKt.nullOutSpilledVariable(biometricSignInRouteFrom$default);
                    c00662.I$0 = 0;
                    c00662.I$1 = i;
                    c00662.label = 1;
                    objBypassAuthUI = biometrics$IdentitySDK_release.bypassAuthUI(context5, biometricSignInRouteFrom$default, telemetryEventKeyStartEvent$default, c00662);
                    if (objBypassAuthUI != coroutine_suspended) {
                        identityOptions3 = identityOptions;
                        identity2 = this;
                        context3 = context5;
                        context4 = context3;
                        telemetryEventKey2 = telemetryEventKeyStartEvent$default;
                        i3 = 0;
                        identityOptions6 = identityOptions3;
                    }
                } else {
                    gson = gsonCreateStandardGson$default;
                    str5 = str3;
                    str6 = str4;
                    str7 = str21;
                    str8 = str19;
                    str9 = str2;
                    identityOptions3 = identityOptions;
                    context2 = context5;
                    identityPage2 = identityPage;
                    biometricSignInRoute = biometricSignInRouteFrom$default;
                    identityOptions4 = identityOptions2;
                    i2 = 0;
                    identityOptions5 = identityOptions3;
                    telemetryEventKey = telemetryEventKeyStartEvent$default;
                    identity = this;
                    map = linkedHashMap;
                    str10 = " *****";
                    if (identity.shouldUseUXProxy(null, telemetryEventKey)) {
                        if (identityOptions4 != null || (displayOptions2 = identityOptions4.getDisplayOptions()) == null) {
                            platform = null;
                        } else {
                            platform = displayOptions2.getPlatform();
                        }
                        if (platform == null) {
                            if (identityOptions4 != null) {
                                suppressCreateAccount$IdentitySDK_release = identityOptions4.getSuppressCreateAccount$IdentitySDK_release();
                            } else {
                                suppressCreateAccount$IdentitySDK_release = null;
                            }
                            str16 = C4Constants.LogDomain.DEFAULT;
                            if (suppressCreateAccount$IdentitySDK_release == null) {
                                str17 = "suppressCreateAccount and ";
                            } else {
                                str17 = C4Constants.LogDomain.DEFAULT;
                            }
                            String str22 = str17 + "platform is required in DisplayOptions for launch calls";
                            Telemetry telemetry$IdentitySDK_release2 = identity.getTelemetry$IdentitySDK_release();
                            identityOptions8 = identityOptions4;
                            TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                            TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                            if (identityOptions8 != null) {
                                suppressCreateAccount$IdentitySDK_release2 = identityOptions8.getSuppressCreateAccount$IdentitySDK_release();
                            } else {
                                suppressCreateAccount$IdentitySDK_release2 = null;
                            }
                            if (suppressCreateAccount$IdentitySDK_release2 == null) {
                                str16 = ",suppressCreateAccount";
                            }
                            Telemetry.finishEvent$default(telemetry$IdentitySDK_release2, telemetryEventKey, telemetryErrorCategory, telemetryErrorCode, "missing(platform" + str16 + str7, false, null, 48, null);
                            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str22), 1, null);
                        }
                        identityOptions7 = identityOptions4;
                        if (identityOptions7.getSuppressCreateAccount$IdentitySDK_release() == null) {
                            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, null);
                        }
                        LaunchDSLFlow dslFlowType = identityPage2.getDslFlowType();
                        c00662.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                        c00662.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                        c00662.L$2 = identity;
                        c00662.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                        c00662.L$4 = SpillingKt.nullOutSpilledVariable(identityPage2);
                        c00662.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                        c00662.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions5);
                        c00662.L$7 = SpillingKt.nullOutSpilledVariable(str);
                        c00662.L$8 = telemetryEventKey;
                        c00662.L$9 = SpillingKt.nullOutSpilledVariable(map);
                        c00662.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions7);
                        c00662.L$11 = SpillingKt.nullOutSpilledVariable(gson);
                        c00662.L$12 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute);
                        c00662.I$0 = i2;
                        c00662.I$1 = i;
                        c00662.label = 3;
                        str14 = str7;
                        str15 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                        objBeginUXProxyFlow = identity.beginUXProxyFlow(dslFlowType, telemetryEventKey, identityOptions7, null, c00662);
                        if (objBeginUXProxyFlow != coroutine_suspended) {
                            telemetryEventKey3 = telemetryEventKey;
                            flowResult3 = (FlowResult) objBeginUXProxyFlow;
                            Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str15 + flowResult3.getFlow() + str10, null, null, 12, null);
                            if (flowResult3 instanceof FlowResult.LoginSuccess) {
                            }
                            telemetryEventKey7 = telemetryEventKey3;
                            identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey7);
                            guest2 = identity.getSession$IdentitySDK_release().guest();
                            if (guest2 != null) {
                                guestExposedCopy$IdentitySDK_release2 = guest2.exposedCopy$IdentitySDK_release();
                            } else {
                                guestExposedCopy$IdentitySDK_release2 = null;
                            }
                            if (guestExposedCopy$IdentitySDK_release2 != null) {
                                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, null, null, null, false, null, 62, null);
                                return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess), null);
                            }
                            if (flowResult3 instanceof FlowResult.ProfileSuccess) {
                                str20 = BridgeResult.PROFILE_FAILURE;
                            } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                                str20 = BridgeResult.REAUTH_FAILURE;
                            } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                                str20 = BridgeResult.REGISTER_FAILURE;
                            } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                                str20 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                            }
                            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str14, false, null, 48, null);
                            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str8));
                        }
                    } else {
                        Context context6 = context5;
                        str11 = str7;
                        str12 = str9;
                        str13 = str6;
                        launchIdentity$default(identity, context2, identityPage2, telemetryEventKey, map, identityOptions4, null, 32, null);
                        IdentityOptions identityOptions10 = identityOptions5;
                        c0 c0Var = flowResult;
                        c00662.L$0 = SpillingKt.nullOutSpilledVariable(context6);
                        c00662.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                        c00662.L$2 = identity;
                        c00662.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                        c00662.L$4 = SpillingKt.nullOutSpilledVariable(identityPage2);
                        c00662.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                        c00662.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions10);
                        c00662.L$7 = SpillingKt.nullOutSpilledVariable(str);
                        c00662.L$8 = telemetryEventKey;
                        c00662.L$9 = SpillingKt.nullOutSpilledVariable(map);
                        c00662.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions4);
                        c00662.L$11 = SpillingKt.nullOutSpilledVariable(gson);
                        c00662.L$12 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute);
                        c00662.I$0 = i2;
                        c00662.I$1 = i;
                        c00662.label = 4;
                        objB = k.B(c0Var, c00662);
                    }
                }
                return coroutine_suspended;
            }
            com.disney.id.android.core.guest.Guest guest3 = getSession$IdentitySDK_release().guest();
            if (guest3 == null) {
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Missing guest", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(guest)", false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "missing(guest)"));
            }
            com.disney.id.android.core.guest.Profile profile = guest3.getProfile();
            if (profile == null) {
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Missing profile", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(profile)", false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "missing(profile)"));
            }
            if (Intrinsics.areEqual(profile.getEmailVerified(), Boxing.boxBoolean(true))) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, null, false, null, 62, null);
                return new APIResult(new GuestResult(guest3.exposedCopy$IdentitySDK_release(), false), null);
            }
            if (profile.getAgeBand() == com.disney.id.android.model.AgeBand.CHILD) {
                Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Guest's age band is CHILD, terminating email verification", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_AGE_GATED, null, false, null, 56, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.AGE_GATED, "ageBand(\"CHILD\")"));
            }
            telemetryEventKeyStartEvent$default = telemetryEventKeyStartEvent$default;
            if (identityOptions2 == null) {
            }
            gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            if (identityOptions2 == null) {
            }
            biometricSignInRouteFrom$default = BiometricSignInRoute.Companion.from$default(BiometricSignInRoute.INSTANCE, false, getBiometrics$IdentitySDK_release().hasStoredPassword(telemetryEventKeyStartEvent$default), false, 4, null);
            if (i == 0) {
            }
            gson = gsonCreateStandardGson$default;
            str5 = str3;
            str6 = str4;
            str7 = str21;
            str8 = str19;
            str9 = str2;
            identityOptions3 = identityOptions;
            context2 = context5;
            identityPage2 = identityPage;
            biometricSignInRoute = biometricSignInRouteFrom$default;
            identityOptions4 = identityOptions2;
            i2 = 0;
            identityOptions5 = identityOptions3;
            telemetryEventKey = telemetryEventKeyStartEvent$default;
            identity = this;
            map = linkedHashMap;
            str10 = " *****";
            if (identity.shouldUseUXProxy(null, telemetryEventKey)) {
                if (identityOptions4 != null) {
                    platform = null;
                } else {
                    platform = null;
                }
                if (platform == null) {
                    if (identityOptions4 != null) {
                        suppressCreateAccount$IdentitySDK_release = identityOptions4.getSuppressCreateAccount$IdentitySDK_release();
                    } else {
                        suppressCreateAccount$IdentitySDK_release = null;
                    }
                    str16 = C4Constants.LogDomain.DEFAULT;
                    if (suppressCreateAccount$IdentitySDK_release == null) {
                        str17 = "suppressCreateAccount and ";
                    } else {
                        str17 = C4Constants.LogDomain.DEFAULT;
                    }
                    String str23 = str17 + "platform is required in DisplayOptions for launch calls";
                    Telemetry telemetry$IdentitySDK_release3 = identity.getTelemetry$IdentitySDK_release();
                    identityOptions8 = identityOptions4;
                    TelemetryErrorCategory telemetryErrorCategory2 = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                    TelemetryErrorCode telemetryErrorCode2 = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                    if (identityOptions8 != null) {
                        suppressCreateAccount$IdentitySDK_release2 = identityOptions8.getSuppressCreateAccount$IdentitySDK_release();
                    } else {
                        suppressCreateAccount$IdentitySDK_release2 = null;
                    }
                    if (suppressCreateAccount$IdentitySDK_release2 == null) {
                        str16 = ",suppressCreateAccount";
                    }
                    Telemetry.finishEvent$default(telemetry$IdentitySDK_release3, telemetryEventKey, telemetryErrorCategory2, telemetryErrorCode2, "missing(platform" + str16 + str7, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str23), 1, null);
                }
                identityOptions7 = identityOptions4;
                if (identityOptions7.getSuppressCreateAccount$IdentitySDK_release() == null) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, null);
                }
                LaunchDSLFlow dslFlowType2 = identityPage2.getDslFlowType();
                c00662.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                c00662.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                c00662.L$2 = identity;
                c00662.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                c00662.L$4 = SpillingKt.nullOutSpilledVariable(identityPage2);
                c00662.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                c00662.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions5);
                c00662.L$7 = SpillingKt.nullOutSpilledVariable(str);
                c00662.L$8 = telemetryEventKey;
                c00662.L$9 = SpillingKt.nullOutSpilledVariable(map);
                c00662.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions7);
                c00662.L$11 = SpillingKt.nullOutSpilledVariable(gson);
                c00662.L$12 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute);
                c00662.I$0 = i2;
                c00662.I$1 = i;
                c00662.label = 3;
                str14 = str7;
                str15 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                objBeginUXProxyFlow = identity.beginUXProxyFlow(dslFlowType2, telemetryEventKey, identityOptions7, null, c00662);
                if (objBeginUXProxyFlow != coroutine_suspended) {
                    telemetryEventKey3 = telemetryEventKey;
                    flowResult3 = (FlowResult) objBeginUXProxyFlow;
                    Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str15 + flowResult3.getFlow() + str10, null, null, 12, null);
                    if (flowResult3 instanceof FlowResult.LoginSuccess) {
                    }
                    telemetryEventKey7 = telemetryEventKey3;
                    identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey7);
                    guest2 = identity.getSession$IdentitySDK_release().guest();
                    if (guest2 != null) {
                        guestExposedCopy$IdentitySDK_release2 = guest2.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release2 = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release2 != null) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, null, null, null, false, null, 62, null);
                        return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess), null);
                    }
                    if (flowResult3 instanceof FlowResult.ProfileSuccess) {
                        str20 = BridgeResult.PROFILE_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                        str20 = BridgeResult.REAUTH_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                        str20 = BridgeResult.REGISTER_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                        str20 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                    }
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str14, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str8));
                }
            } else {
                Context context7 = context5;
                str11 = str7;
                str12 = str9;
                str13 = str6;
                launchIdentity$default(identity, context2, identityPage2, telemetryEventKey, map, identityOptions4, null, 32, null);
                IdentityOptions identityOptions11 = identityOptions5;
                c0 c0Var2 = flowResult;
                c00662.L$0 = SpillingKt.nullOutSpilledVariable(context7);
                c00662.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                c00662.L$2 = identity;
                c00662.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                c00662.L$4 = SpillingKt.nullOutSpilledVariable(identityPage2);
                c00662.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                c00662.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions11);
                c00662.L$7 = SpillingKt.nullOutSpilledVariable(str);
                c00662.L$8 = telemetryEventKey;
                c00662.L$9 = SpillingKt.nullOutSpilledVariable(map);
                c00662.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions4);
                c00662.L$11 = SpillingKt.nullOutSpilledVariable(gson);
                c00662.L$12 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute);
                c00662.I$0 = i2;
                c00662.I$1 = i;
                c00662.label = 4;
                objB = k.B(c0Var2, c00662);
            }
            return coroutine_suspended;
        }
        if (i5 != 1) {
            if (i5 == 2) {
                Identity identity5 = (Identity) c00662.L$14;
                TelemetryEventKey telemetryEventKey8 = (TelemetryEventKey) c00662.L$8;
                identity4 = (Identity) c00662.L$2;
                ResultKt.throwOnFailure(obj);
                telemetryEventKey5 = telemetryEventKey8;
                str2 = "Timed out waiting for web page to be ready";
                str3 = "USER_CANCELLED";
                str4 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
                objB2 = obj;
                identity3 = identity5;
                str8 = "Failure loading the Guest";
                str7 = ")";
                flowResult2 = (FlowResult) objB2;
                Stumper.i$default(identity3.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult2.getFlow() + " *****", null, null, 12, null);
                if (!(flowResult2 instanceof FlowResult.LoginSuccess) || Intrinsics.areEqual(flowResult2, FlowResult.ProfileSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.ReauthSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.RegisterSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                    telemetryEventKey6 = telemetryEventKey5;
                    identity3.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey6);
                    guest = identity3.getSession$IdentitySDK_release().guest();
                    if (guest != null) {
                        guestExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release != null) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, null, false, null, 62, null);
                        aPIResult = new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess), null);
                    } else {
                        if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                            str20 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                            str20 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                            str20 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                            str20 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        }
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey6, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str7, false, null, 48, null);
                        telemetryEventKey6 = telemetryEventKey6;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str8));
                    }
                } else {
                    if (flowResult2 instanceof FlowResult.NewslettersSuccess) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey5, null, null, null, false, null, 62, null);
                        Object newsletters = ((FlowResult.NewslettersSuccess) flowResult2).getNewsletters();
                        if (newsletters == null) {
                            throw new NullPointerException(str4);
                        }
                        aPIResult = new APIResult((GuestResult) newsletters, null);
                    } else if (flowResult2 instanceof FlowResult.UserCancelled) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, str3));
                    } else if (flowResult2 instanceof FlowResult.Timeout) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, str2));
                    } else {
                        if (!(flowResult2 instanceof FlowResult.Error)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        FlowResult.Error error = (FlowResult.Error) flowResult2;
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey5, error.getCategory(), error.getCode(), error.getData(), false, null, 48, null);
                        telemetryEventKey6 = telemetryEventKey5;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error.getCode())));
                    }
                    telemetryEventKey6 = telemetryEventKey5;
                }
                if (aPIResult.getError() != null) {
                    identity4.getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.tokenKey(identity4.getIdentityConfig$IdentitySDK_release()), telemetryEventKey6);
                }
                return aPIResult;
            }
            if (i5 != 3) {
                if (i5 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                TelemetryEventKey telemetryEventKey9 = (TelemetryEventKey) c00662.L$8;
                Identity identity6 = (Identity) c00662.L$2;
                ResultKt.throwOnFailure(obj);
                str10 = " *****";
                str12 = "Timed out waiting for web page to be ready";
                identity = identity6;
                str11 = ")";
                objB = obj;
                telemetryEventKey = telemetryEventKey9;
                str8 = "Failure loading the Guest";
                str13 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
                str5 = "USER_CANCELLED";
                FlowResult flowResult4 = (FlowResult) objB;
                identity.recordPageResultAfterBiometricCredentials(flowResult4, telemetryEventKey);
                Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult4.getFlow() + str10, null, null, 12, null);
                if (!(flowResult4 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult4, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                    if (flowResult4 instanceof FlowResult.NewslettersSuccess) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
                        Object newsletters2 = ((FlowResult.NewslettersSuccess) flowResult4).getNewsletters();
                        if (newsletters2 != null) {
                            return new APIResult((GuestResult) newsletters2, null);
                        }
                        throw new NullPointerException(str13);
                    }
                    TelemetryEventKey telemetryEventKey10 = telemetryEventKey;
                    if (flowResult4 instanceof FlowResult.UserCancelled) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey10, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, str5));
                    }
                    if (flowResult4 instanceof FlowResult.Timeout) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey10, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, str12));
                    }
                    if (!(flowResult4 instanceof FlowResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    FlowResult.Error error2 = (FlowResult.Error) flowResult4;
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey10, error2.getCategory(), error2.getCode(), error2.getData(), false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error2.getCode())));
                }
                identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey);
                com.disney.id.android.core.guest.Guest guest4 = identity.getSession$IdentitySDK_release().guest();
                com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release3 = guest4 != null ? guest4.exposedCopy$IdentitySDK_release() : null;
                if (guestExposedCopy$IdentitySDK_release3 != null) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
                    return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release3, flowResult4 instanceof FlowResult.RegisterSuccess), null);
                }
                TelemetryEventKey telemetryEventKey11 = telemetryEventKey;
                if (flowResult4 instanceof FlowResult.ProfileSuccess) {
                    str18 = BridgeResult.PROFILE_FAILURE;
                } else if (flowResult4 instanceof FlowResult.ReauthSuccess) {
                    str18 = BridgeResult.REAUTH_FAILURE;
                } else if (flowResult4 instanceof FlowResult.RegisterSuccess) {
                    str18 = BridgeResult.REGISTER_FAILURE;
                } else {
                    str18 = flowResult4 instanceof FlowResult.EmailVerificationSuccess ? BridgeResult.EMAIL_VERIFICATION_FAILURE : BridgeResult.LOGIN_FAILURE;
                }
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey11, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str18 + str11, false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str8));
            }
            TelemetryEventKey telemetryEventKey12 = (TelemetryEventKey) c00662.L$8;
            Identity identity7 = (Identity) c00662.L$2;
            ResultKt.throwOnFailure(obj);
            telemetryEventKey3 = telemetryEventKey12;
            identity = identity7;
            str14 = ")";
            str9 = "Timed out waiting for web page to be ready";
            str6 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
            str8 = "Failure loading the Guest";
            objBeginUXProxyFlow = obj;
            str15 = "***** Inside handleFlowResult(). FlowResult.flow = ";
            str10 = " *****";
            str5 = "USER_CANCELLED";
            flowResult3 = (FlowResult) objBeginUXProxyFlow;
            Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str15 + flowResult3.getFlow() + str10, null, null, 12, null);
            if ((flowResult3 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult3, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                if (flowResult3 instanceof FlowResult.NewslettersSuccess) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, null, null, null, false, null, 62, null);
                    Object newsletters3 = ((FlowResult.NewslettersSuccess) flowResult3).getNewsletters();
                    if (newsletters3 != null) {
                        return new APIResult((GuestResult) newsletters3, null);
                    }
                    throw new NullPointerException(str6);
                }
                if (flowResult3 instanceof FlowResult.UserCancelled) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, str5));
                }
                if (flowResult3 instanceof FlowResult.Timeout) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, str9));
                }
                if (!(flowResult3 instanceof FlowResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                FlowResult.Error error3 = (FlowResult.Error) flowResult3;
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, error3.getCategory(), error3.getCode(), error3.getData(), false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error3.getCode())));
            }
            telemetryEventKey7 = telemetryEventKey3;
            identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey7);
            guest2 = identity.getSession$IdentitySDK_release().guest();
            if (guest2 != null) {
                guestExposedCopy$IdentitySDK_release2 = guest2.exposedCopy$IdentitySDK_release();
            } else {
                guestExposedCopy$IdentitySDK_release2 = null;
            }
            if (guestExposedCopy$IdentitySDK_release2 != null) {
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, null, null, null, false, null, 62, null);
                return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess), null);
            }
            if (flowResult3 instanceof FlowResult.ProfileSuccess) {
                str20 = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                str20 = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                str20 = BridgeResult.REGISTER_FAILURE;
            } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                str20 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
            }
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str14, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str8));
        }
        int i6 = c00662.I$1;
        int i7 = c00662.I$0;
        BiometricSignInRoute biometricSignInRoute2 = (BiometricSignInRoute) c00662.L$12;
        Gson gson2 = (Gson) c00662.L$11;
        IdentityOptions identityOptions12 = (IdentityOptions) c00662.L$10;
        Map map2 = (Map) c00662.L$9;
        TelemetryEventKey telemetryEventKey13 = (TelemetryEventKey) c00662.L$8;
        String str24 = (String) c00662.L$7;
        IdentityOptions identityOptions13 = (IdentityOptions) c00662.L$6;
        eventAction = (EventAction) c00662.L$5;
        IdentityPage identityPage3 = (IdentityPage) c00662.L$4;
        Context context8 = (Context) c00662.L$3;
        Identity identity8 = (Identity) c00662.L$2;
        identityOptions3 = (IdentityOptions) c00662.L$1;
        context3 = (Context) c00662.L$0;
        ResultKt.throwOnFailure(obj);
        telemetryEventKey2 = telemetryEventKey13;
        str2 = "Timed out waiting for web page to be ready";
        context4 = context8;
        identity2 = identity8;
        linkedHashMap = map2;
        gson = gson2;
        str19 = "Failure loading the Guest";
        identityOptions2 = identityOptions12;
        identityPage = identityPage3;
        str21 = ")";
        biometricSignInRouteFrom$default = biometricSignInRoute2;
        i3 = i7;
        identityOptions6 = identityOptions13;
        str4 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
        objBypassAuthUI = obj;
        str = str24;
        str3 = "USER_CANCELLED";
        i = i6;
        BiometricBypassResult biometricBypassResult = (BiometricBypassResult) objBypassAuthUI;
        if (biometricBypassResult instanceof BiometricBypassResult.Authenticated) {
            Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "bypass(success)", null, null, 54, null);
            TelemetryEventKey telemetryEventKey14 = telemetryEventKey2;
            Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, "Successfully bypassed Auth UI with biometrics", null, null, 12, null);
            FlowResult.LoginSuccess loginSuccess = FlowResult.LoginSuccess.INSTANCE;
            Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + loginSuccess.getFlow() + " *****", null, null, 12, null);
            identity2.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey14);
            com.disney.id.android.core.guest.Guest guest5 = identity2.getSession$IdentitySDK_release().guest();
            com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release4 = guest5 != null ? guest5.exposedCopy$IdentitySDK_release() : null;
            if (guestExposedCopy$IdentitySDK_release4 != null) {
                Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey14, null, null, null, false, null, 62, null);
                return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release4, false), null);
            }
            Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey14, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + BridgeResult.LOGIN_FAILURE + str21, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str19));
        }
        Context context9 = context3;
        IdentityOptions identityOptions14 = identityOptions6;
        str7 = str21;
        str8 = str19;
        if (biometricBypassResult instanceof BiometricBypassResult.PromptPpu) {
            Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "bypass(prompt_ppu)", null, null, 54, null);
            Stumper.w$default(identity2.getStumper$IdentitySDK_release(), TAG, "Biometric bypass requires PPU, launching Auth UI", null, null, 12, null);
            IdentityOptions identityOptions15 = identityOptions2;
            identity2.launchIdentity(context4, IdentityPage.Ppu.INSTANCE, telemetryEventKey2, linkedHashMap, identityOptions15, ((BiometricBypassResult.PromptPpu) biometricBypassResult).getPpuResponseData());
            IdentityPage identityPage4 = identityPage;
            identity3 = identity2;
            TelemetryEventKey telemetryEventKey15 = telemetryEventKey2;
            c0 c0Var3 = flowResult;
            c00662.L$0 = SpillingKt.nullOutSpilledVariable(context9);
            c00662.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
            c00662.L$2 = identity3;
            c00662.L$3 = SpillingKt.nullOutSpilledVariable(context4);
            c00662.L$4 = SpillingKt.nullOutSpilledVariable(identityPage4);
            c00662.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
            c00662.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions14);
            c00662.L$7 = SpillingKt.nullOutSpilledVariable(str);
            c00662.L$8 = telemetryEventKey15;
            c00662.L$9 = SpillingKt.nullOutSpilledVariable(linkedHashMap);
            c00662.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions15);
            c00662.L$11 = SpillingKt.nullOutSpilledVariable(gson);
            c00662.L$12 = SpillingKt.nullOutSpilledVariable(biometricSignInRouteFrom$default);
            c00662.L$13 = SpillingKt.nullOutSpilledVariable(biometricBypassResult);
            c00662.L$14 = identity3;
            c00662.I$0 = i3;
            c00662.I$1 = i;
            c00662.label = 2;
            objB2 = k.B(c0Var3, c00662);
            if (objB2 != coroutine_suspended) {
                identity4 = identity3;
                telemetryEventKey5 = telemetryEventKey15;
                flowResult2 = (FlowResult) objB2;
                Stumper.i$default(identity3.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult2.getFlow() + " *****", null, null, 12, null);
                if (flowResult2 instanceof FlowResult.LoginSuccess) {
                    telemetryEventKey6 = telemetryEventKey5;
                    identity3.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey6);
                    guest = identity3.getSession$IdentitySDK_release().guest();
                    if (guest != null) {
                        guestExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release != null) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, null, false, null, 62, null);
                        aPIResult = new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess), null);
                    } else {
                        if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                            str20 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                            str20 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                            str20 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                            str20 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        }
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey6, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str7, false, null, 48, null);
                        telemetryEventKey6 = telemetryEventKey6;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str8));
                    }
                } else {
                    telemetryEventKey6 = telemetryEventKey5;
                    identity3.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey6);
                    guest = identity3.getSession$IdentitySDK_release().guest();
                    if (guest != null) {
                        guestExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release != null) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, null, false, null, 62, null);
                        aPIResult = new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess), null);
                    } else {
                        if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                            str20 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                            str20 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                            str20 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                            str20 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        }
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey6, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str7, false, null, 48, null);
                        telemetryEventKey6 = telemetryEventKey6;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str8));
                    }
                }
                if (aPIResult.getError() != null) {
                    identity4.getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.tokenKey(identity4.getIdentityConfig$IdentitySDK_release()), telemetryEventKey6);
                }
                return aPIResult;
            }
        } else {
            IdentityPage identityPage5 = identityPage;
            biometricSignInRoute = biometricSignInRouteFrom$default;
            IdentityOptions identityOptions16 = identityOptions2;
            String str25 = str3;
            String str26 = str4;
            str9 = str2;
            TelemetryEventKey telemetryEventKey16 = telemetryEventKey2;
            if (biometricBypassResult instanceof BiometricBypassResult.PageSignIn) {
                telemetryEventKey4 = telemetryEventKey16;
                Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, "bypass(pageSignIn)", null, null, 54, null);
                Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, "Biometric authentication passed, launching Auth UI to sign in", null, null, 12, null);
            } else {
                telemetryEventKey4 = telemetryEventKey16;
                if (!(biometricBypassResult instanceof BiometricBypassResult.PromptStandardUI)) {
                    throw new NoWhenBranchMatchedException();
                }
                Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, "bypass(failed)", null, null, 54, null);
                Stumper.w$default(identity2.getStumper$IdentitySDK_release(), TAG, "Biometric bypass failed, launching Auth UI", null, null, 12, null);
            }
            context5 = context9;
            str6 = str26;
            i2 = i3;
            str5 = str25;
            identityOptions4 = identityOptions16;
            identity = identity2;
            context2 = context4;
            telemetryEventKey = telemetryEventKey4;
            identityOptions5 = identityOptions14;
            identityPage2 = identityPage5;
            map = linkedHashMap;
            str10 = " *****";
            if (identity.shouldUseUXProxy(null, telemetryEventKey)) {
                if (identityOptions4 != null) {
                    platform = null;
                } else {
                    platform = null;
                }
                if (platform == null) {
                    if (identityOptions4 != null) {
                        suppressCreateAccount$IdentitySDK_release = identityOptions4.getSuppressCreateAccount$IdentitySDK_release();
                    } else {
                        suppressCreateAccount$IdentitySDK_release = null;
                    }
                    str16 = C4Constants.LogDomain.DEFAULT;
                    if (suppressCreateAccount$IdentitySDK_release == null) {
                        str17 = "suppressCreateAccount and ";
                    } else {
                        str17 = C4Constants.LogDomain.DEFAULT;
                    }
                    String str27 = str17 + "platform is required in DisplayOptions for launch calls";
                    Telemetry telemetry$IdentitySDK_release4 = identity.getTelemetry$IdentitySDK_release();
                    identityOptions8 = identityOptions4;
                    TelemetryErrorCategory telemetryErrorCategory3 = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                    TelemetryErrorCode telemetryErrorCode3 = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                    if (identityOptions8 != null) {
                        suppressCreateAccount$IdentitySDK_release2 = identityOptions8.getSuppressCreateAccount$IdentitySDK_release();
                    } else {
                        suppressCreateAccount$IdentitySDK_release2 = null;
                    }
                    if (suppressCreateAccount$IdentitySDK_release2 == null) {
                        str16 = ",suppressCreateAccount";
                    }
                    Telemetry.finishEvent$default(telemetry$IdentitySDK_release4, telemetryEventKey, telemetryErrorCategory3, telemetryErrorCode3, "missing(platform" + str16 + str7, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str27), 1, null);
                }
                identityOptions7 = identityOptions4;
                if (identityOptions7.getSuppressCreateAccount$IdentitySDK_release() == null) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, null);
                }
                LaunchDSLFlow dslFlowType3 = identityPage2.getDslFlowType();
                c00662.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                c00662.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                c00662.L$2 = identity;
                c00662.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                c00662.L$4 = SpillingKt.nullOutSpilledVariable(identityPage2);
                c00662.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                c00662.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions5);
                c00662.L$7 = SpillingKt.nullOutSpilledVariable(str);
                c00662.L$8 = telemetryEventKey;
                c00662.L$9 = SpillingKt.nullOutSpilledVariable(map);
                c00662.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions7);
                c00662.L$11 = SpillingKt.nullOutSpilledVariable(gson);
                c00662.L$12 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute);
                c00662.I$0 = i2;
                c00662.I$1 = i;
                c00662.label = 3;
                str14 = str7;
                str15 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                objBeginUXProxyFlow = identity.beginUXProxyFlow(dslFlowType3, telemetryEventKey, identityOptions7, null, c00662);
                if (objBeginUXProxyFlow != coroutine_suspended) {
                    telemetryEventKey3 = telemetryEventKey;
                    flowResult3 = (FlowResult) objBeginUXProxyFlow;
                    Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str15 + flowResult3.getFlow() + str10, null, null, 12, null);
                    if (flowResult3 instanceof FlowResult.LoginSuccess) {
                    }
                    telemetryEventKey7 = telemetryEventKey3;
                    identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey7);
                    guest2 = identity.getSession$IdentitySDK_release().guest();
                    if (guest2 != null) {
                        guestExposedCopy$IdentitySDK_release2 = guest2.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release2 = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release2 != null) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, null, null, null, false, null, 62, null);
                        return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess), null);
                    }
                    if (flowResult3 instanceof FlowResult.ProfileSuccess) {
                        str20 = BridgeResult.PROFILE_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                        str20 = BridgeResult.REAUTH_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                        str20 = BridgeResult.REGISTER_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                        str20 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                    }
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str14, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str8));
                }
            } else {
                Context context10 = context5;
                str11 = str7;
                str12 = str9;
                str13 = str6;
                launchIdentity$default(identity, context2, identityPage2, telemetryEventKey, map, identityOptions4, null, 32, null);
                IdentityOptions identityOptions17 = identityOptions5;
                c0 c0Var4 = flowResult;
                c00662.L$0 = SpillingKt.nullOutSpilledVariable(context10);
                c00662.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                c00662.L$2 = identity;
                c00662.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                c00662.L$4 = SpillingKt.nullOutSpilledVariable(identityPage2);
                c00662.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                c00662.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions17);
                c00662.L$7 = SpillingKt.nullOutSpilledVariable(str);
                c00662.L$8 = telemetryEventKey;
                c00662.L$9 = SpillingKt.nullOutSpilledVariable(map);
                c00662.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions4);
                c00662.L$11 = SpillingKt.nullOutSpilledVariable(gson);
                c00662.L$12 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute);
                c00662.I$0 = i2;
                c00662.I$1 = i;
                c00662.label = 4;
                objB = k.B(c0Var4, c00662);
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:101:0x052f  */
    /* JADX WARN: Code duplicated, block: B:123:0x060b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0610  */
    /* JADX WARN: Code duplicated, block: B:126:0x0613  */
    /* JADX WARN: Code duplicated, block: B:127:0x0638  */
    /* JADX WARN: Code duplicated, block: B:129:0x063e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0641  */
    /* JADX WARN: Code duplicated, block: B:132:0x0645  */
    /* JADX WARN: Code duplicated, block: B:133:0x0648  */
    /* JADX WARN: Code duplicated, block: B:135:0x064c  */
    /* JADX WARN: Code duplicated, block: B:136:0x064f  */
    /* JADX WARN: Code duplicated, block: B:138:0x0653  */
    /* JADX WARN: Code duplicated, block: B:139:0x0656  */
    /* JADX WARN: Code duplicated, block: B:143:0x0693  */
    /* JADX WARN: Code duplicated, block: B:157:0x074e  */
    /* JADX WARN: Code duplicated, block: B:161:0x075b  */
    /* JADX WARN: Code duplicated, block: B:163:0x075f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x0761  */
    /* JADX WARN: Code duplicated, block: B:165:0x0766  */
    /* JADX WARN: Code duplicated, block: B:168:0x076b  */
    /* JADX WARN: Code duplicated, block: B:169:0x076f  */
    /* JADX WARN: Code duplicated, block: B:172:0x0790  */
    /* JADX WARN: Code duplicated, block: B:173:0x0795  */
    /* JADX WARN: Code duplicated, block: B:175:0x0798  */
    /* JADX WARN: Code duplicated, block: B:178:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:180:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:182:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:185:0x0876  */
    /* JADX WARN: Code duplicated, block: B:188:0x08a9  */
    /* JADX WARN: Code duplicated, block: B:221:0x0999  */
    /* JADX WARN: Code duplicated, block: B:222:0x099e  */
    /* JADX WARN: Code duplicated, block: B:224:0x09a1  */
    /* JADX WARN: Code duplicated, block: B:226:0x09c6  */
    /* JADX WARN: Code duplicated, block: B:228:0x09cc  */
    /* JADX WARN: Code duplicated, block: B:229:0x09cf  */
    /* JADX WARN: Code duplicated, block: B:231:0x09d3  */
    /* JADX WARN: Code duplicated, block: B:232:0x09d6  */
    /* JADX WARN: Code duplicated, block: B:234:0x09da  */
    /* JADX WARN: Code duplicated, block: B:235:0x09dd  */
    /* JADX WARN: Code duplicated, block: B:237:0x09e1  */
    /* JADX WARN: Code duplicated, block: B:238:0x09e4  */
    /* JADX WARN: Code duplicated, block: B:241:0x0a19  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x0aa2, code lost:
    
        if (r2 == r4) goto L243;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object launchIdentityFlow(@NotNull Context context, @Nullable IdentityOptions identityOptions, @Nullable UXProxy uXProxy, @NotNull Continuation<? super APIResult<GuestResult>> continuation) throws Throwable {
        C00671 c00671;
        EventAction eventAction;
        String str;
        String str2;
        IdentityOptions identityOptions2;
        String str3;
        String str4;
        int i;
        BiometricSignInRoute biometricSignInRouteFrom$default;
        String str5;
        String str6;
        Context context2;
        IdentityOptions identityOptions3;
        IdentityPage identityPage;
        TelemetryEventKey telemetryEventKey;
        IdentityOptions identityOptions4;
        Map map;
        Gson gson;
        int i2;
        Identity identity;
        Context context3;
        IdentityOptions identityOptions5;
        UXProxy uXProxy2;
        int i3;
        BiometricSignInRoute biometricSignInRoute;
        UXProxy uXProxy3;
        Object objBypassAuthUI;
        IdentityPage identityPage2;
        EventAction eventAction2;
        Identity identity2;
        Context context4;
        Context context5;
        TelemetryEventKey telemetryEventKey2;
        Map map2;
        int i4;
        IdentityOptions identityOptions6;
        String loginValue;
        IdentityOptions.DisplayOptions displayOptions;
        Boolean darkTheme;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        String str7;
        String str8;
        String str9;
        Identity identity3;
        TelemetryEventKey telemetryEventKey3;
        Object objB;
        PlatformExperience platform;
        TelemetryEventKey telemetryEventKey4;
        IdentityOptions identityOptions7;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        Object objBeginUXProxyFlow;
        TelemetryEventKey telemetryEventKey5;
        Boolean suppressCreateAccount$IdentitySDK_release;
        String str15;
        String str16;
        IdentityOptions identityOptions8;
        Boolean suppressCreateAccount$IdentitySDK_release2;
        IdentityOptions.DisplayOptions displayOptions2;
        String str17;
        TelemetryEventKey telemetryEventKey6;
        Identity identity4;
        TelemetryEventKey telemetryEventKey7;
        Identity identity5;
        FlowResult flowResult2;
        TelemetryEventKey telemetryEventKey8;
        com.disney.id.android.core.guest.Guest guest;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release;
        String str18;
        APIResult aPIResult;
        FlowResult flowResult3;
        TelemetryEventKey telemetryEventKey9;
        com.disney.id.android.core.guest.Guest guest2;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release2;
        String str19;
        String str20;
        UXProxy uXProxy4 = uXProxy;
        if (continuation instanceof C00671) {
            c00671 = (C00671) continuation;
            int i5 = c00671.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c00671.label = i5 - Integer.MIN_VALUE;
            } else {
                c00671 = new C00671(continuation);
            }
        } else {
            c00671 = new C00671(continuation);
        }
        C00671 c00672 = c00671;
        Object obj = c00672.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = c00672.label;
        String str21 = BridgeResult.LOGIN_FAILURE;
        String str22 = ")";
        Object obj2 = obj;
        String str23 = "Timed out waiting for web page to be ready";
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj2);
            IdentityPage.IdentityFlow identityFlow = IdentityPage.IdentityFlow.INSTANCE;
            eventAction = EventAction.API_LAUNCH_IDENTITYFLOW;
            Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Launching Identity Flow", null, null, 12, null);
            IdentityOptions defaultOptions = getDefaultOptions();
            str = "Launching Identity Flow";
            IdentityOptions identityOptions9 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
            Telemetry telemetry$IdentitySDK_release = getTelemetry$IdentitySDK_release();
            boolean z = (identityOptions9 != null ? identityOptions9.getLoginValue() : null) != null;
            StringBuilder sb = new StringBuilder();
            str2 = "USER_CANCELLED";
            sb.append("loginValueProvided(");
            sb.append(z);
            sb.append(")");
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(telemetry$IdentitySDK_release, null, eventAction, sb.toString(), null, null, false, null, identityOptions9, 121, null);
            identityOptions2 = identityOptions9;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            str3 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
            str4 = "Failure loading the Guest";
            getBiometrics$IdentitySDK_release().setBiometricBypassCancelled(false);
            getBiometrics$IdentitySDK_release().setBiometricAuthenticated(false);
            getBiometrics$IdentitySDK_release().setCredentialsSentToPage(false);
            IdentitySDKError identitySDKErrorCheckLoginState = checkLoginState(identityFlow, telemetryEventKeyStartEvent$default);
            if (identitySDKErrorCheckLoginState != null) {
                return new APIResult(null, identitySDKErrorCheckLoginState);
            }
            i = (identityFlow != null || Intrinsics.areEqual(identityFlow, IdentityPage.Reauth.INSTANCE)) ? 1 : 0;
            if (identityOptions2 != null && (displayOptions = identityOptions2.getDisplayOptions()) != null && (darkTheme = displayOptions.getDarkTheme()) != null) {
                linkedHashMap.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
                Unit unit = Unit.INSTANCE;
            }
            Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            if (identityOptions2 != null && (loginValue = identityOptions2.getLoginValue()) != null) {
                Map mapMapOf = MapsKt.mapOf(TuplesKt.to(LOGIN_HINT_KEY, loginValue));
                linkedHashMap.put(TWDC_AUTH_OPTIONS_KEY, gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.toJson(mapMapOf) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, mapMapOf));
                Unit unit2 = Unit.INSTANCE;
            }
            biometricSignInRouteFrom$default = BiometricSignInRoute.Companion.from$default(BiometricSignInRoute.INSTANCE, false, getBiometrics$IdentitySDK_release().hasStoredPassword(telemetryEventKeyStartEvent$default), false, 4, null);
            if (uXProxy4 == null && i != 0 && shouldAttemptBypassAuthUI(biometricSignInRouteFrom$default, telemetryEventKeyStartEvent$default)) {
                com.disney.id.android.core.biometrics.BiometricSupport biometrics$IdentitySDK_release = getBiometrics$IdentitySDK_release();
                c00672.L$0 = SpillingKt.nullOutSpilledVariable(context);
                c00672.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c00672.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy4);
                c00672.L$3 = this;
                c00672.L$4 = context;
                c00672.L$5 = identityFlow;
                c00672.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
                c00672.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c00672.L$8 = uXProxy4;
                c00672.L$9 = SpillingKt.nullOutSpilledVariable(str);
                c00672.L$10 = telemetryEventKeyStartEvent$default;
                c00672.L$11 = linkedHashMap;
                c00672.L$12 = identityOptions2;
                c00672.L$13 = SpillingKt.nullOutSpilledVariable(gsonCreateStandardGson$default);
                c00672.L$14 = SpillingKt.nullOutSpilledVariable(biometricSignInRouteFrom$default);
                c00672.I$0 = 0;
                c00672.I$1 = i;
                c00672.label = 1;
                objBypassAuthUI = biometrics$IdentitySDK_release.bypassAuthUI(context, biometricSignInRouteFrom$default, telemetryEventKeyStartEvent$default, c00672);
                if (objBypassAuthUI != coroutine_suspended) {
                    identityPage2 = identityFlow;
                    eventAction2 = eventAction;
                    identityOptions3 = identityOptions;
                    identity2 = this;
                    context4 = context;
                    context5 = context4;
                    telemetryEventKey2 = telemetryEventKeyStartEvent$default;
                    map2 = linkedHashMap;
                    gson = gsonCreateStandardGson$default;
                    i4 = 0;
                    identityOptions6 = identityOptions3;
                    uXProxy2 = uXProxy4;
                }
            } else {
                str5 = str22;
                str6 = str2;
                context2 = context;
                identityOptions3 = identityOptions;
                identityPage = identityFlow;
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                identityOptions4 = identityOptions2;
                map = linkedHashMap;
                gson = gsonCreateStandardGson$default;
                i2 = 0;
                identity = this;
                context3 = context2;
                identityOptions5 = identityOptions3;
                uXProxy2 = uXProxy4;
                i3 = i;
                biometricSignInRoute = biometricSignInRouteFrom$default;
                uXProxy3 = uXProxy2;
                if (identity.shouldUseUXProxy(uXProxy3, telemetryEventKey)) {
                    if (identityOptions4 != null || (displayOptions2 = identityOptions4.getDisplayOptions()) == null) {
                        platform = null;
                    } else {
                        platform = displayOptions2.getPlatform();
                    }
                    if (platform == null) {
                        if (identityOptions4 != null) {
                            suppressCreateAccount$IdentitySDK_release = identityOptions4.getSuppressCreateAccount$IdentitySDK_release();
                        } else {
                            suppressCreateAccount$IdentitySDK_release = null;
                        }
                        str15 = C4Constants.LogDomain.DEFAULT;
                        if (suppressCreateAccount$IdentitySDK_release == null) {
                            str16 = "suppressCreateAccount and ";
                        } else {
                            str16 = C4Constants.LogDomain.DEFAULT;
                        }
                        String str24 = str16 + "platform is required in DisplayOptions for launch calls";
                        Telemetry telemetry$IdentitySDK_release2 = identity.getTelemetry$IdentitySDK_release();
                        TelemetryEventKey telemetryEventKey10 = telemetryEventKey;
                        identityOptions8 = identityOptions4;
                        TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                        TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                        if (identityOptions8 != null) {
                            suppressCreateAccount$IdentitySDK_release2 = identityOptions8.getSuppressCreateAccount$IdentitySDK_release();
                        } else {
                            suppressCreateAccount$IdentitySDK_release2 = null;
                        }
                        if (suppressCreateAccount$IdentitySDK_release2 == null) {
                            str15 = ",suppressCreateAccount";
                        }
                        Telemetry.finishEvent$default(telemetry$IdentitySDK_release2, telemetryEventKey10, telemetryErrorCategory, telemetryErrorCode, "missing(platform" + str15 + str5, false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str24), 1, null);
                    }
                    telemetryEventKey4 = telemetryEventKey;
                    identityOptions7 = identityOptions4;
                    if (identityOptions7.getSuppressCreateAccount$IdentitySDK_release() == null) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, null);
                    }
                    LaunchDSLFlow dslFlowType = identityPage.getDslFlowType();
                    String str25 = str5;
                    c00672.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                    c00672.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                    c00672.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy2);
                    c00672.L$3 = identity;
                    c00672.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                    c00672.L$5 = SpillingKt.nullOutSpilledVariable(identityPage);
                    c00672.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
                    c00672.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions5);
                    c00672.L$8 = SpillingKt.nullOutSpilledVariable(uXProxy3);
                    c00672.L$9 = SpillingKt.nullOutSpilledVariable(str);
                    c00672.L$10 = telemetryEventKey4;
                    c00672.L$11 = SpillingKt.nullOutSpilledVariable(map);
                    c00672.L$12 = SpillingKt.nullOutSpilledVariable(identityOptions7);
                    c00672.L$13 = SpillingKt.nullOutSpilledVariable(gson);
                    c00672.L$14 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute);
                    c00672.I$0 = i2;
                    c00672.I$1 = i3;
                    c00672.label = 3;
                    str10 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                    str11 = " *****";
                    str12 = str3;
                    str13 = str4;
                    str14 = str25;
                    objBeginUXProxyFlow = identity.beginUXProxyFlow(dslFlowType, telemetryEventKey4, identityOptions7, uXProxy3, c00672);
                    if (objBeginUXProxyFlow != coroutine_suspended) {
                        obj2 = objBeginUXProxyFlow;
                        telemetryEventKey5 = telemetryEventKey4;
                        flowResult3 = (FlowResult) obj2;
                        Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str10 + flowResult3.getFlow() + str11, null, null, 12, null);
                        if (flowResult3 instanceof FlowResult.LoginSuccess) {
                        }
                        telemetryEventKey9 = telemetryEventKey5;
                        identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey9);
                        guest2 = identity.getSession$IdentitySDK_release().guest();
                        if (guest2 != null) {
                            guestExposedCopy$IdentitySDK_release2 = guest2.exposedCopy$IdentitySDK_release();
                        } else {
                            guestExposedCopy$IdentitySDK_release2 = null;
                        }
                        if (guestExposedCopy$IdentitySDK_release2 != null) {
                            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey9, null, null, null, false, null, 62, null);
                            return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess), null);
                        }
                        if (flowResult3 instanceof FlowResult.ProfileSuccess) {
                            str19 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                            str19 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                            str19 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                            str19 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        } else {
                            str19 = str21;
                        }
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey9, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str19 + str14, false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str13));
                    }
                } else {
                    Identity identity6 = identity;
                    Map map3 = map;
                    str7 = str5;
                    TelemetryEventKey telemetryEventKey11 = telemetryEventKey;
                    str8 = str3;
                    str9 = str4;
                    launchIdentity$default(identity6, context2, identityPage, telemetryEventKey11, map3, identityOptions4, null, 32, null);
                    UXProxy uXProxy5 = uXProxy3;
                    Gson gson2 = gson;
                    identity3 = identity6;
                    telemetryEventKey3 = telemetryEventKey11;
                    c0 c0Var = flowResult;
                    c00672.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                    c00672.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                    c00672.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy2);
                    c00672.L$3 = identity3;
                    c00672.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                    c00672.L$5 = SpillingKt.nullOutSpilledVariable(identityPage);
                    c00672.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
                    c00672.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions5);
                    c00672.L$8 = SpillingKt.nullOutSpilledVariable(uXProxy5);
                    c00672.L$9 = SpillingKt.nullOutSpilledVariable(str);
                    c00672.L$10 = telemetryEventKey3;
                    c00672.L$11 = SpillingKt.nullOutSpilledVariable(map3);
                    c00672.L$12 = SpillingKt.nullOutSpilledVariable(identityOptions4);
                    c00672.L$13 = SpillingKt.nullOutSpilledVariable(gson2);
                    c00672.L$14 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute);
                    c00672.I$0 = i2;
                    c00672.I$1 = i3;
                    c00672.label = 4;
                    objB = k.B(c0Var, c00672);
                }
            }
            return coroutine_suspended;
        }
        if (i6 != 1) {
            if (i6 == 2) {
                Identity identity7 = (Identity) c00672.L$16;
                TelemetryEventKey telemetryEventKey12 = (TelemetryEventKey) c00672.L$10;
                Identity identity8 = (Identity) c00672.L$3;
                ResultKt.throwOnFailure(obj2);
                telemetryEventKey7 = telemetryEventKey12;
                identity5 = identity8;
                str5 = ")";
                str21 = BridgeResult.LOGIN_FAILURE;
                str2 = "USER_CANCELLED";
                str3 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
                identity4 = identity7;
                str17 = "Failure loading the Guest";
                flowResult2 = (FlowResult) obj2;
                Stumper.i$default(identity4.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult2.getFlow() + " *****", null, null, 12, null);
                if (!(flowResult2 instanceof FlowResult.LoginSuccess) || Intrinsics.areEqual(flowResult2, FlowResult.ProfileSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.ReauthSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.RegisterSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                    telemetryEventKey8 = telemetryEventKey7;
                    identity4.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey8);
                    guest = identity4.getSession$IdentitySDK_release().guest();
                    if (guest != null) {
                        guestExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release != null) {
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey8, null, null, null, false, null, 62, null);
                        aPIResult = new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess), null);
                    } else {
                        if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                            str18 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                            str18 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                            str18 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                            str18 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        } else {
                            str18 = str21;
                        }
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str18 + str5, false, null, 48, null);
                        telemetryEventKey8 = telemetryEventKey8;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str17));
                    }
                } else {
                    if (flowResult2 instanceof FlowResult.NewslettersSuccess) {
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey7, null, null, null, false, null, 62, null);
                        Object newsletters = ((FlowResult.NewslettersSuccess) flowResult2).getNewsletters();
                        if (newsletters == null) {
                            throw new NullPointerException(str3);
                        }
                        aPIResult = new APIResult((GuestResult) newsletters, null);
                    } else if (flowResult2 instanceof FlowResult.UserCancelled) {
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, str2));
                    } else if (flowResult2 instanceof FlowResult.Timeout) {
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, str23));
                    } else {
                        if (!(flowResult2 instanceof FlowResult.Error)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        FlowResult.Error error = (FlowResult.Error) flowResult2;
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey7, error.getCategory(), error.getCode(), error.getData(), false, null, 48, null);
                        telemetryEventKey8 = telemetryEventKey7;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error.getCode())));
                    }
                    telemetryEventKey8 = telemetryEventKey7;
                }
                if (aPIResult.getError() != null) {
                    identity5.getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.tokenKey(identity5.getIdentityConfig$IdentitySDK_release()), telemetryEventKey8);
                }
                return aPIResult;
            }
            if (i6 != 3) {
                if (i6 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                TelemetryEventKey telemetryEventKey13 = (TelemetryEventKey) c00672.L$10;
                Identity identity9 = (Identity) c00672.L$3;
                ResultKt.throwOnFailure(obj2);
                str7 = ")";
                str21 = BridgeResult.LOGIN_FAILURE;
                objB = obj2;
                telemetryEventKey3 = telemetryEventKey13;
                identity3 = identity9;
                str8 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
                str9 = "Failure loading the Guest";
                str23 = str23;
                str6 = "USER_CANCELLED";
                FlowResult flowResult4 = (FlowResult) objB;
                identity3.recordPageResultAfterBiometricCredentials(flowResult4, telemetryEventKey3);
                Stumper.i$default(identity3.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult4.getFlow() + " *****", null, null, 12, null);
                if (!(flowResult4 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult4, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                    if (flowResult4 instanceof FlowResult.NewslettersSuccess) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey3, null, null, null, false, null, 62, null);
                        Object newsletters2 = ((FlowResult.NewslettersSuccess) flowResult4).getNewsletters();
                        if (newsletters2 != null) {
                            return new APIResult((GuestResult) newsletters2, null);
                        }
                        throw new NullPointerException(str8);
                    }
                    TelemetryEventKey telemetryEventKey14 = telemetryEventKey3;
                    if (flowResult4 instanceof FlowResult.UserCancelled) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey14, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, str6));
                    }
                    if (flowResult4 instanceof FlowResult.Timeout) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey14, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, str23));
                    }
                    if (!(flowResult4 instanceof FlowResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    FlowResult.Error error2 = (FlowResult.Error) flowResult4;
                    Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey14, error2.getCategory(), error2.getCode(), error2.getData(), false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error2.getCode())));
                }
                TelemetryEventKey telemetryEventKey15 = telemetryEventKey3;
                identity3.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey15);
                com.disney.id.android.core.guest.Guest guest3 = identity3.getSession$IdentitySDK_release().guest();
                com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release3 = guest3 != null ? guest3.exposedCopy$IdentitySDK_release() : null;
                if (guestExposedCopy$IdentitySDK_release3 != null) {
                    Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey15, null, null, null, false, null, 62, null);
                    return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release3, flowResult4 instanceof FlowResult.RegisterSuccess), null);
                }
                if (flowResult4 instanceof FlowResult.ProfileSuccess) {
                    str20 = BridgeResult.PROFILE_FAILURE;
                } else if (flowResult4 instanceof FlowResult.ReauthSuccess) {
                    str20 = BridgeResult.REAUTH_FAILURE;
                } else if (flowResult4 instanceof FlowResult.RegisterSuccess) {
                    str20 = BridgeResult.REGISTER_FAILURE;
                } else {
                    str20 = flowResult4 instanceof FlowResult.EmailVerificationSuccess ? BridgeResult.EMAIL_VERIFICATION_FAILURE : str21;
                }
                Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey15, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str7, false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str9));
            }
            TelemetryEventKey telemetryEventKey16 = (TelemetryEventKey) c00672.L$10;
            Identity identity10 = (Identity) c00672.L$3;
            ResultKt.throwOnFailure(obj2);
            telemetryEventKey5 = telemetryEventKey16;
            identity = identity10;
            str11 = " *****";
            str10 = "***** Inside handleFlowResult(). FlowResult.flow = ";
            str21 = BridgeResult.LOGIN_FAILURE;
            str12 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
            str13 = "Failure loading the Guest";
            str23 = str23;
            str6 = "USER_CANCELLED";
            str14 = ")";
            flowResult3 = (FlowResult) obj2;
            Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str10 + flowResult3.getFlow() + str11, null, null, 12, null);
            if ((flowResult3 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult3, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                if (flowResult3 instanceof FlowResult.NewslettersSuccess) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, null, null, null, false, null, 62, null);
                    Object newsletters3 = ((FlowResult.NewslettersSuccess) flowResult3).getNewsletters();
                    if (newsletters3 != null) {
                        return new APIResult((GuestResult) newsletters3, null);
                    }
                    throw new NullPointerException(str12);
                }
                if (flowResult3 instanceof FlowResult.UserCancelled) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, str6));
                }
                if (flowResult3 instanceof FlowResult.Timeout) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, str23));
                }
                if (!(flowResult3 instanceof FlowResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                FlowResult.Error error3 = (FlowResult.Error) flowResult3;
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, error3.getCategory(), error3.getCode(), error3.getData(), false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error3.getCode())));
            }
            telemetryEventKey9 = telemetryEventKey5;
            identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey9);
            guest2 = identity.getSession$IdentitySDK_release().guest();
            if (guest2 != null) {
                guestExposedCopy$IdentitySDK_release2 = guest2.exposedCopy$IdentitySDK_release();
            } else {
                guestExposedCopy$IdentitySDK_release2 = null;
            }
            if (guestExposedCopy$IdentitySDK_release2 != null) {
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey9, null, null, null, false, null, 62, null);
                return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess), null);
            }
            if (flowResult3 instanceof FlowResult.ProfileSuccess) {
                str19 = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                str19 = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                str19 = BridgeResult.REGISTER_FAILURE;
            } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                str19 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
            } else {
                str19 = str21;
            }
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey9, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str19 + str14, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str13));
        }
        int i7 = c00672.I$1;
        int i8 = c00672.I$0;
        BiometricSignInRoute biometricSignInRoute2 = (BiometricSignInRoute) c00672.L$14;
        Gson gson3 = (Gson) c00672.L$13;
        IdentityOptions identityOptions10 = (IdentityOptions) c00672.L$12;
        Map map4 = (Map) c00672.L$11;
        TelemetryEventKey telemetryEventKey17 = (TelemetryEventKey) c00672.L$10;
        String str26 = (String) c00672.L$9;
        UXProxy uXProxy6 = (UXProxy) c00672.L$8;
        IdentityOptions identityOptions11 = (IdentityOptions) c00672.L$7;
        EventAction eventAction3 = (EventAction) c00672.L$6;
        identityPage2 = (IdentityPage) c00672.L$5;
        Context context6 = (Context) c00672.L$4;
        Identity identity11 = (Identity) c00672.L$3;
        uXProxy2 = (UXProxy) c00672.L$2;
        identityOptions3 = (IdentityOptions) c00672.L$1;
        context4 = (Context) c00672.L$0;
        ResultKt.throwOnFailure(obj2);
        identityOptions2 = identityOptions10;
        eventAction2 = eventAction3;
        str4 = "Failure loading the Guest";
        map2 = map4;
        telemetryEventKey2 = telemetryEventKey17;
        str2 = "USER_CANCELLED";
        context5 = context6;
        identity2 = identity11;
        gson = gson3;
        str22 = ")";
        str21 = BridgeResult.LOGIN_FAILURE;
        objBypassAuthUI = obj2;
        str = str26;
        i4 = i8;
        biometricSignInRouteFrom$default = biometricSignInRoute2;
        identityOptions6 = identityOptions11;
        uXProxy4 = uXProxy6;
        str3 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
        i = i7;
        BiometricBypassResult biometricBypassResult = (BiometricBypassResult) objBypassAuthUI;
        context3 = context4;
        if (biometricBypassResult instanceof BiometricBypassResult.Authenticated) {
            Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "bypass(success)", null, null, 54, null);
            TelemetryEventKey telemetryEventKey18 = telemetryEventKey2;
            Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, "Successfully bypassed Auth UI with biometrics", null, null, 12, null);
            FlowResult.LoginSuccess loginSuccess = FlowResult.LoginSuccess.INSTANCE;
            Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + loginSuccess.getFlow() + " *****", null, null, 12, null);
            identity2.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey18);
            com.disney.id.android.core.guest.Guest guest4 = identity2.getSession$IdentitySDK_release().guest();
            com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release4 = guest4 != null ? guest4.exposedCopy$IdentitySDK_release() : null;
            if (guestExposedCopy$IdentitySDK_release4 != null) {
                Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey18, null, null, null, false, null, 62, null);
                return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release4, false), null);
            }
            Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey18, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str21 + str22, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str4));
        }
        IdentityOptions identityOptions12 = identityOptions6;
        UXProxy uXProxy7 = uXProxy4;
        str17 = str4;
        str5 = str22;
        if (biometricBypassResult instanceof BiometricBypassResult.PromptPpu) {
            Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "bypass(prompt_ppu)", null, null, 54, null);
            Stumper.w$default(identity2.getStumper$IdentitySDK_release(), TAG, "Biometric bypass requires PPU, launching Auth UI", null, null, 12, null);
            IdentityOptions identityOptions13 = identityOptions2;
            identity2.launchIdentity(context5, IdentityPage.Ppu.INSTANCE, telemetryEventKey2, map2, identityOptions13, ((BiometricBypassResult.PromptPpu) biometricBypassResult).getPpuResponseData());
            EventAction eventAction4 = eventAction2;
            identity4 = identity2;
            TelemetryEventKey telemetryEventKey19 = telemetryEventKey2;
            c0 c0Var2 = flowResult;
            c00672.L$0 = SpillingKt.nullOutSpilledVariable(context3);
            c00672.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
            c00672.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy2);
            c00672.L$3 = identity4;
            c00672.L$4 = SpillingKt.nullOutSpilledVariable(context5);
            c00672.L$5 = SpillingKt.nullOutSpilledVariable(identityPage2);
            c00672.L$6 = SpillingKt.nullOutSpilledVariable(eventAction4);
            c00672.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions12);
            c00672.L$8 = SpillingKt.nullOutSpilledVariable(uXProxy7);
            c00672.L$9 = SpillingKt.nullOutSpilledVariable(str);
            c00672.L$10 = telemetryEventKey19;
            c00672.L$11 = SpillingKt.nullOutSpilledVariable(map2);
            c00672.L$12 = SpillingKt.nullOutSpilledVariable(identityOptions13);
            c00672.L$13 = SpillingKt.nullOutSpilledVariable(gson);
            c00672.L$14 = SpillingKt.nullOutSpilledVariable(biometricSignInRouteFrom$default);
            c00672.L$15 = SpillingKt.nullOutSpilledVariable(biometricBypassResult);
            c00672.L$16 = identity4;
            c00672.I$0 = i4;
            c00672.I$1 = i;
            c00672.label = 2;
            Object objB2 = k.B(c0Var2, c00672);
            if (objB2 != coroutine_suspended) {
                obj2 = objB2;
                telemetryEventKey7 = telemetryEventKey19;
                identity5 = identity4;
                flowResult2 = (FlowResult) obj2;
                Stumper.i$default(identity4.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult2.getFlow() + " *****", null, null, 12, null);
                if (flowResult2 instanceof FlowResult.LoginSuccess) {
                    telemetryEventKey8 = telemetryEventKey7;
                    identity4.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey8);
                    guest = identity4.getSession$IdentitySDK_release().guest();
                    if (guest != null) {
                        guestExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release != null) {
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey8, null, null, null, false, null, 62, null);
                        aPIResult = new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess), null);
                    } else {
                        if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                            str18 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                            str18 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                            str18 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                            str18 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        } else {
                            str18 = str21;
                        }
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str18 + str5, false, null, 48, null);
                        telemetryEventKey8 = telemetryEventKey8;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str17));
                    }
                } else {
                    telemetryEventKey8 = telemetryEventKey7;
                    identity4.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey8);
                    guest = identity4.getSession$IdentitySDK_release().guest();
                    if (guest != null) {
                        guestExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release != null) {
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey8, null, null, null, false, null, 62, null);
                        aPIResult = new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess), null);
                    } else {
                        if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                            str18 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                            str18 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                            str18 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                            str18 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        } else {
                            str18 = str21;
                        }
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str18 + str5, false, null, 48, null);
                        telemetryEventKey8 = telemetryEventKey8;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str17));
                    }
                }
                if (aPIResult.getError() != null) {
                    identity5.getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.tokenKey(identity5.getIdentityConfig$IdentitySDK_release()), telemetryEventKey8);
                }
                return aPIResult;
            }
        } else {
            EventAction eventAction5 = eventAction2;
            BiometricSignInRoute biometricSignInRoute3 = biometricSignInRouteFrom$default;
            IdentityOptions identityOptions14 = identityOptions2;
            String str27 = str3;
            String str28 = str2;
            TelemetryEventKey telemetryEventKey20 = telemetryEventKey2;
            if (biometricBypassResult instanceof BiometricBypassResult.PageSignIn) {
                telemetryEventKey6 = telemetryEventKey20;
                Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, "bypass(pageSignIn)", null, null, 54, null);
                Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, "Biometric authentication passed, launching Auth UI to sign in", null, null, 12, null);
            } else {
                telemetryEventKey6 = telemetryEventKey20;
                if (!(biometricBypassResult instanceof BiometricBypassResult.PromptStandardUI)) {
                    throw new NoWhenBranchMatchedException();
                }
                Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, "bypass(failed)", null, null, 54, null);
                Stumper.w$default(identity2.getStumper$IdentitySDK_release(), TAG, "Biometric bypass failed, launching Auth UI", null, null, 12, null);
            }
            str3 = str27;
            i2 = i4;
            i3 = i;
            biometricSignInRoute = biometricSignInRoute3;
            identityOptions4 = identityOptions14;
            identity = identity2;
            context2 = context5;
            telemetryEventKey = telemetryEventKey6;
            identityOptions5 = identityOptions12;
            map = map2;
            str4 = str17;
            identityPage = identityPage2;
            eventAction = eventAction5;
            str6 = str28;
            uXProxy3 = uXProxy7;
            if (identity.shouldUseUXProxy(uXProxy3, telemetryEventKey)) {
                if (identityOptions4 != null) {
                    platform = null;
                } else {
                    platform = null;
                }
                if (platform == null) {
                    if (identityOptions4 != null) {
                        suppressCreateAccount$IdentitySDK_release = identityOptions4.getSuppressCreateAccount$IdentitySDK_release();
                    } else {
                        suppressCreateAccount$IdentitySDK_release = null;
                    }
                    str15 = C4Constants.LogDomain.DEFAULT;
                    if (suppressCreateAccount$IdentitySDK_release == null) {
                        str16 = "suppressCreateAccount and ";
                    } else {
                        str16 = C4Constants.LogDomain.DEFAULT;
                    }
                    String str29 = str16 + "platform is required in DisplayOptions for launch calls";
                    Telemetry telemetry$IdentitySDK_release3 = identity.getTelemetry$IdentitySDK_release();
                    TelemetryEventKey telemetryEventKey110 = telemetryEventKey;
                    identityOptions8 = identityOptions4;
                    TelemetryErrorCategory telemetryErrorCategory2 = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                    TelemetryErrorCode telemetryErrorCode2 = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                    if (identityOptions8 != null) {
                        suppressCreateAccount$IdentitySDK_release2 = identityOptions8.getSuppressCreateAccount$IdentitySDK_release();
                    } else {
                        suppressCreateAccount$IdentitySDK_release2 = null;
                    }
                    if (suppressCreateAccount$IdentitySDK_release2 == null) {
                        str15 = ",suppressCreateAccount";
                    }
                    Telemetry.finishEvent$default(telemetry$IdentitySDK_release3, telemetryEventKey110, telemetryErrorCategory2, telemetryErrorCode2, "missing(platform" + str15 + str5, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str29), 1, null);
                }
                telemetryEventKey4 = telemetryEventKey;
                identityOptions7 = identityOptions4;
                if (identityOptions7.getSuppressCreateAccount$IdentitySDK_release() == null) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, null);
                }
                LaunchDSLFlow dslFlowType2 = identityPage.getDslFlowType();
                String str210 = str5;
                c00672.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                c00672.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                c00672.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy2);
                c00672.L$3 = identity;
                c00672.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                c00672.L$5 = SpillingKt.nullOutSpilledVariable(identityPage);
                c00672.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
                c00672.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions5);
                c00672.L$8 = SpillingKt.nullOutSpilledVariable(uXProxy3);
                c00672.L$9 = SpillingKt.nullOutSpilledVariable(str);
                c00672.L$10 = telemetryEventKey4;
                c00672.L$11 = SpillingKt.nullOutSpilledVariable(map);
                c00672.L$12 = SpillingKt.nullOutSpilledVariable(identityOptions7);
                c00672.L$13 = SpillingKt.nullOutSpilledVariable(gson);
                c00672.L$14 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute);
                c00672.I$0 = i2;
                c00672.I$1 = i3;
                c00672.label = 3;
                str10 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                str11 = " *****";
                str12 = str3;
                str13 = str4;
                str14 = str210;
                objBeginUXProxyFlow = identity.beginUXProxyFlow(dslFlowType2, telemetryEventKey4, identityOptions7, uXProxy3, c00672);
                if (objBeginUXProxyFlow != coroutine_suspended) {
                    obj2 = objBeginUXProxyFlow;
                    telemetryEventKey5 = telemetryEventKey4;
                    flowResult3 = (FlowResult) obj2;
                    Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str10 + flowResult3.getFlow() + str11, null, null, 12, null);
                    if (flowResult3 instanceof FlowResult.LoginSuccess) {
                    }
                    telemetryEventKey9 = telemetryEventKey5;
                    identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey9);
                    guest2 = identity.getSession$IdentitySDK_release().guest();
                    if (guest2 != null) {
                        guestExposedCopy$IdentitySDK_release2 = guest2.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release2 = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release2 != null) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey9, null, null, null, false, null, 62, null);
                        return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess), null);
                    }
                    if (flowResult3 instanceof FlowResult.ProfileSuccess) {
                        str19 = BridgeResult.PROFILE_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                        str19 = BridgeResult.REAUTH_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                        str19 = BridgeResult.REGISTER_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                        str19 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                    } else {
                        str19 = str21;
                    }
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey9, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str19 + str14, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str13));
                }
            } else {
                Identity identity12 = identity;
                Map map5 = map;
                str7 = str5;
                TelemetryEventKey telemetryEventKey111 = telemetryEventKey;
                str8 = str3;
                str9 = str4;
                launchIdentity$default(identity12, context2, identityPage, telemetryEventKey111, map5, identityOptions4, null, 32, null);
                UXProxy uXProxy8 = uXProxy3;
                Gson gson4 = gson;
                identity3 = identity12;
                telemetryEventKey3 = telemetryEventKey111;
                c0 c0Var3 = flowResult;
                c00672.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                c00672.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                c00672.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy2);
                c00672.L$3 = identity3;
                c00672.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                c00672.L$5 = SpillingKt.nullOutSpilledVariable(identityPage);
                c00672.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
                c00672.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions5);
                c00672.L$8 = SpillingKt.nullOutSpilledVariable(uXProxy8);
                c00672.L$9 = SpillingKt.nullOutSpilledVariable(str);
                c00672.L$10 = telemetryEventKey3;
                c00672.L$11 = SpillingKt.nullOutSpilledVariable(map5);
                c00672.L$12 = SpillingKt.nullOutSpilledVariable(identityOptions4);
                c00672.L$13 = SpillingKt.nullOutSpilledVariable(gson4);
                c00672.L$14 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute);
                c00672.I$0 = i2;
                c00672.I$1 = i3;
                c00672.label = 4;
                objB = k.B(c0Var3, c00672);
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:224:0x092e  */
    /* JADX WARN: Code duplicated, block: B:225:0x0933  */
    /* JADX WARN: Code duplicated, block: B:227:0x0936  */
    /* JADX WARN: Code duplicated, block: B:229:0x095c  */
    /* JADX WARN: Code duplicated, block: B:231:0x0962  */
    /* JADX WARN: Code duplicated, block: B:232:0x0965  */
    /* JADX WARN: Code duplicated, block: B:234:0x0969  */
    /* JADX WARN: Code duplicated, block: B:235:0x096c  */
    /* JADX WARN: Code duplicated, block: B:237:0x0970  */
    /* JADX WARN: Code duplicated, block: B:238:0x0973  */
    /* JADX WARN: Code duplicated, block: B:240:0x0977  */
    /* JADX WARN: Code duplicated, block: B:241:0x097a  */
    /* JADX WARN: Code duplicated, block: B:283:0x0b4b  */
    /* JADX WARN: Code duplicated, block: B:284:0x0b50  */
    /* JADX WARN: Code duplicated, block: B:286:0x0b53  */
    /* JADX WARN: Code duplicated, block: B:288:0x0b7a  */
    /* JADX WARN: Code duplicated, block: B:290:0x0b80  */
    /* JADX WARN: Code duplicated, block: B:291:0x0b83  */
    /* JADX WARN: Code duplicated, block: B:293:0x0b87  */
    /* JADX WARN: Code duplicated, block: B:294:0x0b8a  */
    /* JADX WARN: Code duplicated, block: B:296:0x0b8e  */
    /* JADX WARN: Code duplicated, block: B:297:0x0b91  */
    /* JADX WARN: Code duplicated, block: B:299:0x0b95  */
    /* JADX WARN: Code duplicated, block: B:300:0x0b98  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final Object launchNewsletters(@NotNull Context context, @NotNull String str, @Nullable IdentityOptions identityOptions, @NotNull Continuation<? super APIResult<com.disney.id.android.model.NewslettersResult>> continuation) throws Throwable {
        C00681 c00681;
        EventAction eventAction;
        IdentityOptions identityOptions2;
        String str2;
        com.disney.id.android.model.AgeBand ageBand;
        Context context2;
        IdentityPage identityPage;
        Map map;
        BiometricSignInRoute biometricSignInRouteFrom$default;
        IdentityOptions identityOptions3;
        int i;
        String str3;
        TelemetryEventKey telemetryEventKey;
        Gson gson;
        IdentityOptions identityOptions4;
        int i2;
        Identity identity;
        Context context3;
        String loginValue;
        IdentityOptions.DisplayOptions displayOptions;
        Boolean darkTheme;
        com.disney.id.android.core.guest.Profile profile;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        String str4;
        TelemetryEventKey telemetryEventKey2;
        Identity identity2;
        String str5;
        IdentitySDKError identitySDKError;
        String str6;
        Object objBeginUXProxyFlow;
        Identity identity3;
        TelemetryEventKey telemetryEventKey3;
        IdentityOptions.DisplayOptions displayOptions2;
        FlowResult flowResult2;
        TelemetryEventKey telemetryEventKey4;
        com.disney.id.android.core.guest.Guest guest;
        com.disney.id.android.core.guest.Guest guest2;
        String str7;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release;
        FlowResult flowResult3;
        com.disney.id.android.core.guest.Guest guest3;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release2;
        String str8;
        TelemetryEventKey telemetryEventKey5;
        Identity identity4;
        Identity identity5;
        TelemetryEventKey telemetryEventKey6;
        TelemetryEventKey telemetryEventKey7;
        String str9;
        APIResult aPIResult;
        if (continuation instanceof C00681) {
            c00681 = (C00681) continuation;
            int i3 = c00681.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c00681.label = i3 - Integer.MIN_VALUE;
            } else {
                c00681 = new C00681(continuation);
            }
        } else {
            c00681 = new C00681(continuation);
        }
        C00681 c00682 = c00681;
        Object objB = c00682.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c00682.label;
        String str10 = BridgeResult.LOGIN_FAILURE;
        String str11 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
        if (i4 != 0) {
            if (i4 == 1) {
                int i5 = c00682.I$1;
                int i6 = c00682.I$0;
                BiometricSignInRoute biometricSignInRoute = (BiometricSignInRoute) c00682.L$13;
                Gson gson2 = (Gson) c00682.L$12;
                IdentityOptions identityOptions5 = (IdentityOptions) c00682.L$11;
                Map map2 = (Map) c00682.L$10;
                TelemetryEventKey telemetryEventKey8 = (TelemetryEventKey) c00682.L$9;
                String str12 = (String) c00682.L$8;
                IdentityOptions identityOptions6 = (IdentityOptions) c00682.L$7;
                EventAction eventAction2 = (EventAction) c00682.L$6;
                identityPage = (IdentityPage) c00682.L$5;
                Context context4 = (Context) c00682.L$4;
                Identity identity6 = (Identity) c00682.L$3;
                IdentityOptions identityOptions7 = (IdentityOptions) c00682.L$2;
                String str13 = (String) c00682.L$1;
                Context context5 = (Context) c00682.L$0;
                ResultKt.throwOnFailure(objB);
                BiometricBypassResult biometricBypassResult = (BiometricBypassResult) objB;
                if (biometricBypassResult instanceof BiometricBypassResult.Authenticated) {
                    Telemetry.appendCodes$default(identity6.getTelemetry$IdentitySDK_release(), telemetryEventKey8, null, null, "bypass(success)", null, null, 54, null);
                    Stumper.i$default(identity6.getStumper$IdentitySDK_release(), TAG, "Successfully bypassed Auth UI with biometrics", null, null, 12, null);
                    FlowResult.LoginSuccess loginSuccess = FlowResult.LoginSuccess.INSTANCE;
                    Stumper.i$default(identity6.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + loginSuccess.getFlow() + " *****", null, null, 12, null);
                    identity6.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey8);
                    com.disney.id.android.core.guest.Guest guest4 = identity6.getSession$IdentitySDK_release().guest();
                    com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release3 = guest4 != null ? guest4.exposedCopy$IdentitySDK_release() : null;
                    if (guestExposedCopy$IdentitySDK_release3 != null) {
                        Telemetry.finishEvent$default(identity6.getTelemetry$IdentitySDK_release(), telemetryEventKey8, null, null, null, false, null, 62, null);
                        return new APIResult((com.disney.id.android.model.NewslettersResult) new GuestResult(guestExposedCopy$IdentitySDK_release3, false), null);
                    }
                    Telemetry.finishEvent$default(identity6.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + BridgeResult.LOGIN_FAILURE + ")", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
                }
                if (biometricBypassResult instanceof BiometricBypassResult.PromptPpu) {
                    Telemetry.appendCodes$default(identity6.getTelemetry$IdentitySDK_release(), telemetryEventKey8, null, null, "bypass(prompt_ppu)", null, null, 54, null);
                    Stumper.w$default(identity6.getStumper$IdentitySDK_release(), TAG, "Biometric bypass requires PPU, launching Auth UI", null, null, 12, null);
                    identity6.launchIdentity(context4, IdentityPage.Ppu.INSTANCE, telemetryEventKey8, map2, identityOptions5, ((BiometricBypassResult.PromptPpu) biometricBypassResult).getPpuResponseData());
                    identity4 = identity6;
                    c0 c0Var = flowResult;
                    c00682.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                    c00682.L$1 = SpillingKt.nullOutSpilledVariable(str13);
                    c00682.L$2 = SpillingKt.nullOutSpilledVariable(identityOptions7);
                    c00682.L$3 = identity4;
                    c00682.L$4 = SpillingKt.nullOutSpilledVariable(context4);
                    c00682.L$5 = SpillingKt.nullOutSpilledVariable(identityPage);
                    c00682.L$6 = SpillingKt.nullOutSpilledVariable(eventAction2);
                    c00682.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions6);
                    c00682.L$8 = SpillingKt.nullOutSpilledVariable(str12);
                    c00682.L$9 = telemetryEventKey8;
                    c00682.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                    c00682.L$11 = SpillingKt.nullOutSpilledVariable(identityOptions5);
                    c00682.L$12 = SpillingKt.nullOutSpilledVariable(gson2);
                    c00682.L$13 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute);
                    c00682.L$14 = SpillingKt.nullOutSpilledVariable(biometricBypassResult);
                    c00682.L$15 = identity4;
                    c00682.I$0 = i6;
                    c00682.I$1 = i5;
                    c00682.label = 2;
                    objB = k.B(c0Var, c00682);
                    if (objB != coroutine_suspended) {
                        identity5 = identity4;
                        telemetryEventKey6 = telemetryEventKey8;
                    }
                } else {
                    if (biometricBypassResult instanceof BiometricBypassResult.PageSignIn) {
                        telemetryEventKey5 = telemetryEventKey8;
                        Telemetry.appendCodes$default(identity6.getTelemetry$IdentitySDK_release(), telemetryEventKey5, null, null, "bypass(pageSignIn)", null, null, 54, null);
                        Stumper.i$default(identity6.getStumper$IdentitySDK_release(), TAG, "Biometric authentication passed, launching Auth UI to sign in", null, null, 12, null);
                    } else {
                        if (!(biometricBypassResult instanceof BiometricBypassResult.PromptStandardUI)) {
                            telemetryEventKey5 = telemetryEventKey8;
                            throw new NoWhenBranchMatchedException();
                        }
                        telemetryEventKey5 = telemetryEventKey8;
                        Telemetry.appendCodes$default(identity6.getTelemetry$IdentitySDK_release(), telemetryEventKey5, null, null, "bypass(failed)", null, null, 54, null);
                        Stumper.w$default(identity6.getStumper$IdentitySDK_release(), TAG, "Biometric bypass failed, launching Auth UI", null, null, 12, null);
                    }
                    identity = identity6;
                    i2 = i5;
                    biometricSignInRouteFrom$default = biometricSignInRoute;
                    str2 = str12;
                    i = i6;
                    telemetryEventKey = telemetryEventKey5;
                    identityOptions2 = identityOptions7;
                    str3 = str13;
                    context3 = context5;
                    gson = gson2;
                    map = map2;
                    identityOptions3 = identityOptions5;
                    identityOptions4 = identityOptions6;
                    eventAction = eventAction2;
                    context2 = context4;
                }
                return coroutine_suspended;
            }
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    telemetryEventKey2 = (TelemetryEventKey) c00682.L$9;
                    identity2 = (Identity) c00682.L$3;
                    ResultKt.throwOnFailure(objB);
                    str4 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                    str10 = BridgeResult.LOGIN_FAILURE;
                    str11 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                    flowResult3 = (FlowResult) objB;
                    identity2.recordPageResultAfterBiometricCredentials(flowResult3, telemetryEventKey2);
                    Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, str4 + flowResult3.getFlow() + " *****", null, null, 12, null);
                    if ((flowResult3 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult3, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                        if (flowResult3 instanceof FlowResult.NewslettersSuccess) {
                            Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
                            com.disney.id.android.model.NewslettersResult newsletters = ((FlowResult.NewslettersSuccess) flowResult3).getNewsletters();
                            if (newsletters != null) {
                                return new APIResult(newsletters, null);
                            }
                            throw new NullPointerException("null cannot be cast to non-null type com.disney.id.android.model.NewslettersResult");
                        }
                        TelemetryEventKey telemetryEventKey9 = telemetryEventKey2;
                        if (flowResult3 instanceof FlowResult.UserCancelled) {
                            Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey9, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
                        }
                        if (flowResult3 instanceof FlowResult.Timeout) {
                            Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey9, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
                        }
                        if (!(flowResult3 instanceof FlowResult.Error)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        FlowResult.Error error = (FlowResult.Error) flowResult3;
                        Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey9, error.getCategory(), error.getCode(), error.getData(), false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error.getCode())));
                    }
                    identity2.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey2);
                    guest3 = identity2.getSession$IdentitySDK_release().guest();
                    if (guest3 != null) {
                        guestExposedCopy$IdentitySDK_release2 = guest3.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release2 = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release2 != null) {
                        Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
                        return new APIResult((com.disney.id.android.model.NewslettersResult) new GuestResult(guestExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess), null);
                    }
                    TelemetryEventKey telemetryEventKey10 = telemetryEventKey2;
                    if (flowResult3 instanceof FlowResult.ProfileSuccess) {
                        str8 = BridgeResult.PROFILE_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                        str8 = BridgeResult.REAUTH_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                        str8 = BridgeResult.REGISTER_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                        str8 = str11;
                    } else {
                        str8 = str10;
                    }
                    Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey10, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str8 + ")", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
                }
                TelemetryEventKey telemetryEventKey11 = (TelemetryEventKey) c00682.L$9;
                identity3 = (Identity) c00682.L$3;
                ResultKt.throwOnFailure(objB);
                telemetryEventKey3 = telemetryEventKey11;
                objBeginUXProxyFlow = objB;
                str10 = BridgeResult.LOGIN_FAILURE;
                str11 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                identitySDKError = null;
                str5 = ")";
                str6 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                flowResult2 = (FlowResult) objBeginUXProxyFlow;
                Stumper.i$default(identity3.getStumper$IdentitySDK_release(), TAG, str6 + flowResult2.getFlow() + " *****", null, null, 12, null);
                if ((flowResult2 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult2, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult2, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult2, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult2, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                    if (flowResult2 instanceof FlowResult.NewslettersSuccess) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey3, null, null, null, false, null, 62, null);
                        com.disney.id.android.model.NewslettersResult newsletters2 = ((FlowResult.NewslettersSuccess) flowResult2).getNewsletters();
                        if (newsletters2 != null) {
                            return new APIResult(newsletters2, identitySDKError);
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.disney.id.android.model.NewslettersResult");
                    }
                    if (flowResult2 instanceof FlowResult.UserCancelled) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                        return new APIResult(identitySDKError, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
                    }
                    if (flowResult2 instanceof FlowResult.Timeout) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                        return new APIResult(identitySDKError, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
                    }
                    if (!(flowResult2 instanceof FlowResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    FlowResult.Error error2 = (FlowResult.Error) flowResult2;
                    Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey3, error2.getCategory(), error2.getCode(), error2.getData(), false, null, 48, null);
                    return new APIResult(identitySDKError, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error2.getCode())));
                }
                telemetryEventKey4 = telemetryEventKey3;
                identity3.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey4);
                guest = identity3.getSession$IdentitySDK_release().guest();
                if (guest != null) {
                    guestExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
                } else {
                    guest2 = identitySDKError;
                }
                if (guest2 != 0) {
                    guest2 = guestExposedCopy$IdentitySDK_release;
                    Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, null, false, null, 62, null);
                    return new APIResult((com.disney.id.android.model.NewslettersResult) new GuestResult(guest2, flowResult2 instanceof FlowResult.RegisterSuccess), identitySDKError);
                }
                if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                    guest2 = guestExposedCopy$IdentitySDK_release;
                    str7 = BridgeResult.PROFILE_FAILURE;
                } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                    guest2 = guestExposedCopy$IdentitySDK_release;
                    str7 = BridgeResult.REAUTH_FAILURE;
                } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                    guest2 = guestExposedCopy$IdentitySDK_release;
                    str7 = BridgeResult.REGISTER_FAILURE;
                } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                    guest2 = guestExposedCopy$IdentitySDK_release;
                    str7 = str11;
                } else {
                    guest2 = guestExposedCopy$IdentitySDK_release;
                    str7 = str10;
                }
                Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str7 + str5, false, null, 48, null);
                return new APIResult(identitySDKError, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
            }
            identity4 = (Identity) c00682.L$15;
            TelemetryEventKey telemetryEventKey12 = (TelemetryEventKey) c00682.L$9;
            identity5 = (Identity) c00682.L$3;
            ResultKt.throwOnFailure(objB);
            telemetryEventKey6 = telemetryEventKey12;
            FlowResult flowResult4 = (FlowResult) objB;
            Stumper.i$default(identity4.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult4.getFlow() + " *****", null, null, 12, null);
            if ((flowResult4 instanceof FlowResult.LoginSuccess) || Intrinsics.areEqual(flowResult4, FlowResult.ProfileSuccess.INSTANCE) || Intrinsics.areEqual(flowResult4, FlowResult.ReauthSuccess.INSTANCE) || Intrinsics.areEqual(flowResult4, FlowResult.RegisterSuccess.INSTANCE) || Intrinsics.areEqual(flowResult4, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                telemetryEventKey7 = telemetryEventKey6;
                identity4.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey7);
                com.disney.id.android.core.guest.Guest guest5 = identity4.getSession$IdentitySDK_release().guest();
                com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release4 = guest5 != null ? guest5.exposedCopy$IdentitySDK_release() : null;
                if (guestExposedCopy$IdentitySDK_release4 != null) {
                    Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey7, null, null, null, false, null, 62, null);
                    aPIResult = new APIResult((com.disney.id.android.model.NewslettersResult) new GuestResult(guestExposedCopy$IdentitySDK_release4, flowResult4 instanceof FlowResult.RegisterSuccess), null);
                } else {
                    if (flowResult4 instanceof FlowResult.ProfileSuccess) {
                        str9 = BridgeResult.PROFILE_FAILURE;
                    } else if (flowResult4 instanceof FlowResult.ReauthSuccess) {
                        str9 = BridgeResult.REAUTH_FAILURE;
                    } else if (flowResult4 instanceof FlowResult.RegisterSuccess) {
                        str9 = BridgeResult.REGISTER_FAILURE;
                    } else {
                        str9 = flowResult4 instanceof FlowResult.EmailVerificationSuccess ? BridgeResult.EMAIL_VERIFICATION_FAILURE : BridgeResult.LOGIN_FAILURE;
                    }
                    Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str9 + ")", false, null, 48, null);
                    telemetryEventKey7 = telemetryEventKey7;
                    aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
                }
            } else {
                if (flowResult4 instanceof FlowResult.NewslettersSuccess) {
                    Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, null, false, null, 62, null);
                    com.disney.id.android.model.NewslettersResult newsletters3 = ((FlowResult.NewslettersSuccess) flowResult4).getNewsletters();
                    if (newsletters3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.disney.id.android.model.NewslettersResult");
                    }
                    aPIResult = new APIResult(newsletters3, null);
                } else if (flowResult4 instanceof FlowResult.UserCancelled) {
                    Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey6, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                    aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
                } else if (flowResult4 instanceof FlowResult.Timeout) {
                    Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey6, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                    aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
                } else {
                    if (!(flowResult4 instanceof FlowResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    FlowResult.Error error3 = (FlowResult.Error) flowResult4;
                    Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey6, error3.getCategory(), error3.getCode(), error3.getData(), false, null, 48, null);
                    telemetryEventKey7 = telemetryEventKey6;
                    aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error3.getCode())));
                }
                telemetryEventKey7 = telemetryEventKey6;
            }
            if (aPIResult.getError() != null) {
                identity5.getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.tokenKey(identity5.getIdentityConfig$IdentitySDK_release()), telemetryEventKey7);
            }
            return aPIResult;
        }
        ResultKt.throwOnFailure(objB);
        IdentityPage.Newsletters newsletters4 = new IdentityPage.Newsletters(str);
        eventAction = EventAction.API_LAUNCH_NEWSLETTERS;
        Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Launching Newsletters", null, null, 12, null);
        IdentityOptions defaultOptions = getDefaultOptions();
        identityOptions2 = identityOptions;
        IdentityOptions identityOptions8 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions2)) == null) ? identityOptions2 : identityOptionsMerge$IdentitySDK_release;
        Telemetry telemetry$IdentitySDK_release = getTelemetry$IdentitySDK_release();
        boolean z = (identityOptions8 != null ? identityOptions8.getLoginValue() : null) != null;
        StringBuilder sb = new StringBuilder();
        str2 = "Launching Newsletters";
        sb.append("loginValueProvided(");
        sb.append(z);
        sb.append(")");
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(telemetry$IdentitySDK_release, null, eventAction, sb.toString(), null, null, false, null, identityOptions8, 121, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        getBiometrics$IdentitySDK_release().setBiometricBypassCancelled(false);
        getBiometrics$IdentitySDK_release().setBiometricAuthenticated(false);
        getBiometrics$IdentitySDK_release().setCredentialsSentToPage(false);
        IdentitySDKError identitySDKErrorCheckLoginState = checkLoginState(newsletters4, telemetryEventKeyStartEvent$default);
        if (identitySDKErrorCheckLoginState != null) {
            return new APIResult(null, identitySDKErrorCheckLoginState);
        }
        com.disney.id.android.core.guest.Guest guest6 = getSession$IdentitySDK_release().guest();
        if (guest6 == null || (profile = guest6.getProfile()) == null || (ageBand = profile.getAgeBand()) == null) {
            ageBand = com.disney.id.android.model.AgeBand.ADULT;
        }
        if (newsletters4.getPromotionId().length() == 0 || !getSiteConfigHolder$IdentitySDK_release().hasPromotionId(ageBand, newsletters4.getPromotionId())) {
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "newsletters: " + ageBand, null, null, 12, null);
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Missing promotion id", null, null, 12, null);
            String str14 = newsletters4.getPromotionId().length() == 0 ? "missing(promotionid)" : "invalid(promotionid)";
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_PROMOTION_ID, str14, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_PROMOTION_ID, str14));
        }
        linkedHashMap.put("promotionId", newsletters4.getPromotionId());
        if (identityOptions8 != null && (displayOptions = identityOptions8.getDisplayOptions()) != null && (darkTheme = displayOptions.getDarkTheme()) != null) {
            linkedHashMap.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
            Unit unit = Unit.INSTANCE;
        }
        Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
        if (identityOptions8 != null && (loginValue = identityOptions8.getLoginValue()) != null) {
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to(LOGIN_HINT_KEY, loginValue));
            linkedHashMap.put(TWDC_AUTH_OPTIONS_KEY, gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.toJson(mapMapOf) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, mapMapOf));
            Unit unit2 = Unit.INSTANCE;
        }
        context2 = context;
        identityPage = newsletters4;
        map = linkedHashMap;
        biometricSignInRouteFrom$default = BiometricSignInRoute.Companion.from$default(BiometricSignInRoute.INSTANCE, false, getBiometrics$IdentitySDK_release().hasStoredPassword(telemetryEventKeyStartEvent$default), false, 4, null);
        identityOptions3 = identityOptions8;
        i = 0;
        str3 = str;
        telemetryEventKey = telemetryEventKeyStartEvent$default;
        gson = gsonCreateStandardGson$default;
        identityOptions4 = identityOptions2;
        i2 = 0;
        identity = this;
        context3 = context2;
        if (identity.shouldUseUXProxy(null, telemetryEventKey)) {
            if (((identityOptions3 == null || (displayOptions2 = identityOptions3.getDisplayOptions()) == null) ? null : displayOptions2.getPlatform()) == null) {
                Boolean suppressCreateAccount$IdentitySDK_release = identityOptions3 != null ? identityOptions3.getSuppressCreateAccount$IdentitySDK_release() : null;
                String str15 = C4Constants.LogDomain.DEFAULT;
                String str16 = (suppressCreateAccount$IdentitySDK_release == null ? "suppressCreateAccount and " : C4Constants.LogDomain.DEFAULT) + "platform is required in DisplayOptions for launch calls";
                Telemetry telemetry$IdentitySDK_release2 = identity.getTelemetry$IdentitySDK_release();
                TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                if ((identityOptions3 != null ? identityOptions3.getSuppressCreateAccount$IdentitySDK_release() : null) == null) {
                    str15 = ",suppressCreateAccount";
                }
                Telemetry.finishEvent$default(telemetry$IdentitySDK_release2, telemetryEventKey, telemetryErrorCategory, telemetryErrorCode, "missing(platform" + str15 + ")", false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str16), 1, null);
            }
            TelemetryEventKey telemetryEventKey13 = telemetryEventKey;
            if (identityOptions3.getSuppressCreateAccount$IdentitySDK_release() == null) {
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey13, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, null);
            }
            LaunchDSLFlow dslFlowType = identityPage.getDslFlowType();
            c00682.L$0 = SpillingKt.nullOutSpilledVariable(context3);
            c00682.L$1 = SpillingKt.nullOutSpilledVariable(str3);
            c00682.L$2 = SpillingKt.nullOutSpilledVariable(identityOptions2);
            c00682.L$3 = identity;
            c00682.L$4 = SpillingKt.nullOutSpilledVariable(context2);
            c00682.L$5 = SpillingKt.nullOutSpilledVariable(identityPage);
            c00682.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
            c00682.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions4);
            c00682.L$8 = SpillingKt.nullOutSpilledVariable(str2);
            c00682.L$9 = telemetryEventKey13;
            c00682.L$10 = SpillingKt.nullOutSpilledVariable(map);
            c00682.L$11 = SpillingKt.nullOutSpilledVariable(identityOptions3);
            c00682.L$12 = SpillingKt.nullOutSpilledVariable(gson);
            c00682.L$13 = SpillingKt.nullOutSpilledVariable(biometricSignInRouteFrom$default);
            c00682.I$0 = i;
            c00682.I$1 = i2;
            c00682.label = 3;
            str5 = ")";
            identitySDKError = null;
            str6 = "***** Inside handleFlowResult(). FlowResult.flow = ";
            objBeginUXProxyFlow = identity.beginUXProxyFlow(dslFlowType, telemetryEventKey13, identityOptions3, null, c00682);
            if (objBeginUXProxyFlow != coroutine_suspended) {
                identity3 = identity;
                telemetryEventKey3 = telemetryEventKey13;
                flowResult2 = (FlowResult) objBeginUXProxyFlow;
                Stumper.i$default(identity3.getStumper$IdentitySDK_release(), TAG, str6 + flowResult2.getFlow() + " *****", null, null, 12, null);
                if (flowResult2 instanceof FlowResult.LoginSuccess) {
                }
                telemetryEventKey4 = telemetryEventKey3;
                identity3.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey4);
                guest = identity3.getSession$IdentitySDK_release().guest();
                if (guest != null) {
                    guestExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
                } else {
                    guest2 = identitySDKError;
                }
                if (guest2 != 0) {
                    guest2 = guestExposedCopy$IdentitySDK_release;
                    Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, null, false, null, 62, null);
                    return new APIResult((com.disney.id.android.model.NewslettersResult) new GuestResult(guest2, flowResult2 instanceof FlowResult.RegisterSuccess), identitySDKError);
                }
                if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                    guest2 = guestExposedCopy$IdentitySDK_release;
                    str7 = BridgeResult.PROFILE_FAILURE;
                } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                    guest2 = guestExposedCopy$IdentitySDK_release;
                    str7 = BridgeResult.REAUTH_FAILURE;
                } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                    guest2 = guestExposedCopy$IdentitySDK_release;
                    str7 = BridgeResult.REGISTER_FAILURE;
                } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                    guest2 = guestExposedCopy$IdentitySDK_release;
                    str7 = str11;
                } else {
                    guest2 = guestExposedCopy$IdentitySDK_release;
                    str7 = str10;
                }
                Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str7 + str5, false, null, 48, null);
                return new APIResult(identitySDKError, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
            }
        } else {
            Identity identity7 = identity;
            TelemetryEventKey telemetryEventKey14 = telemetryEventKey;
            str4 = "***** Inside handleFlowResult(). FlowResult.flow = ";
            launchIdentity$default(identity7, context2, identityPage, telemetryEventKey14, map, identityOptions3, null, 32, null);
            BiometricSignInRoute biometricSignInRoute2 = biometricSignInRouteFrom$default;
            c0 c0Var2 = flowResult;
            c00682.L$0 = SpillingKt.nullOutSpilledVariable(context3);
            c00682.L$1 = SpillingKt.nullOutSpilledVariable(str3);
            c00682.L$2 = SpillingKt.nullOutSpilledVariable(identityOptions2);
            c00682.L$3 = identity7;
            c00682.L$4 = SpillingKt.nullOutSpilledVariable(context2);
            c00682.L$5 = SpillingKt.nullOutSpilledVariable(identityPage);
            c00682.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
            c00682.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions4);
            c00682.L$8 = SpillingKt.nullOutSpilledVariable(str2);
            c00682.L$9 = telemetryEventKey14;
            c00682.L$10 = SpillingKt.nullOutSpilledVariable(map);
            c00682.L$11 = SpillingKt.nullOutSpilledVariable(identityOptions3);
            c00682.L$12 = SpillingKt.nullOutSpilledVariable(gson);
            c00682.L$13 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute2);
            c00682.I$0 = i;
            c00682.I$1 = i2;
            c00682.label = 4;
            objB = k.B(c0Var2, c00682);
            if (objB != coroutine_suspended) {
                telemetryEventKey2 = telemetryEventKey14;
                identity2 = identity7;
                flowResult3 = (FlowResult) objB;
                identity2.recordPageResultAfterBiometricCredentials(flowResult3, telemetryEventKey2);
                Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, str4 + flowResult3.getFlow() + " *****", null, null, 12, null);
                if (flowResult3 instanceof FlowResult.LoginSuccess) {
                }
                identity2.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey2);
                guest3 = identity2.getSession$IdentitySDK_release().guest();
                if (guest3 != null) {
                    guestExposedCopy$IdentitySDK_release2 = guest3.exposedCopy$IdentitySDK_release();
                } else {
                    guestExposedCopy$IdentitySDK_release2 = null;
                }
                if (guestExposedCopy$IdentitySDK_release2 != null) {
                    Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
                    return new APIResult((com.disney.id.android.model.NewslettersResult) new GuestResult(guestExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess), null);
                }
                TelemetryEventKey telemetryEventKey15 = telemetryEventKey2;
                if (flowResult3 instanceof FlowResult.ProfileSuccess) {
                    str8 = BridgeResult.PROFILE_FAILURE;
                } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                    str8 = BridgeResult.REAUTH_FAILURE;
                } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                    str8 = BridgeResult.REGISTER_FAILURE;
                } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                    str8 = str11;
                } else {
                    str8 = str10;
                }
                Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey15, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str8 + ")", false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:118:0x0603  */
    /* JADX WARN: Code duplicated, block: B:119:0x0608  */
    /* JADX WARN: Code duplicated, block: B:121:0x060b  */
    /* JADX WARN: Code duplicated, block: B:122:0x0630  */
    /* JADX WARN: Code duplicated, block: B:124:0x0636  */
    /* JADX WARN: Code duplicated, block: B:125:0x0639  */
    /* JADX WARN: Code duplicated, block: B:127:0x063d  */
    /* JADX WARN: Code duplicated, block: B:128:0x0640  */
    /* JADX WARN: Code duplicated, block: B:130:0x0644  */
    /* JADX WARN: Code duplicated, block: B:131:0x0647  */
    /* JADX WARN: Code duplicated, block: B:133:0x064b  */
    /* JADX WARN: Code duplicated, block: B:134:0x064e  */
    /* JADX WARN: Code duplicated, block: B:138:0x068b  */
    /* JADX WARN: Code duplicated, block: B:152:0x0746  */
    /* JADX WARN: Code duplicated, block: B:156:0x0753  */
    /* JADX WARN: Code duplicated, block: B:158:0x0757 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x0759  */
    /* JADX WARN: Code duplicated, block: B:160:0x075e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0763  */
    /* JADX WARN: Code duplicated, block: B:164:0x0767  */
    /* JADX WARN: Code duplicated, block: B:167:0x0788  */
    /* JADX WARN: Code duplicated, block: B:168:0x078d  */
    /* JADX WARN: Code duplicated, block: B:170:0x0790  */
    /* JADX WARN: Code duplicated, block: B:173:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:175:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:177:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:180:0x086e  */
    /* JADX WARN: Code duplicated, block: B:183:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:216:0x0991  */
    /* JADX WARN: Code duplicated, block: B:217:0x0996  */
    /* JADX WARN: Code duplicated, block: B:219:0x0999  */
    /* JADX WARN: Code duplicated, block: B:221:0x09be  */
    /* JADX WARN: Code duplicated, block: B:223:0x09c4  */
    /* JADX WARN: Code duplicated, block: B:224:0x09c7  */
    /* JADX WARN: Code duplicated, block: B:226:0x09cb  */
    /* JADX WARN: Code duplicated, block: B:227:0x09ce  */
    /* JADX WARN: Code duplicated, block: B:229:0x09d2  */
    /* JADX WARN: Code duplicated, block: B:230:0x09d5  */
    /* JADX WARN: Code duplicated, block: B:232:0x09d9  */
    /* JADX WARN: Code duplicated, block: B:233:0x09dc  */
    /* JADX WARN: Code duplicated, block: B:236:0x0a11  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0527  */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x0a9a, code lost:
    
        if (r2 == r4) goto L238;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v22, types: [int] */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object launchProfile(@NotNull Context context, @Nullable IdentityOptions identityOptions, @Nullable UXProxy uXProxy, @NotNull Continuation<? super APIResult<GuestResult>> continuation) throws Throwable {
        C00691 c00691;
        EventAction eventAction;
        String str;
        String str2;
        IdentityOptions identityOptions2;
        String str3;
        String str4;
        BiometricSignInRoute biometricSignInRouteFrom$default;
        String str5;
        String str6;
        Context context2;
        IdentityOptions identityOptions3;
        IdentityPage identityPage;
        TelemetryEventKey telemetryEventKey;
        IdentityOptions identityOptions4;
        Map map;
        Gson gson;
        int i;
        Identity identity;
        Context context3;
        IdentityOptions identityOptions5;
        UXProxy uXProxy2;
        ?? r2;
        BiometricSignInRoute biometricSignInRoute;
        UXProxy uXProxy3;
        Object objBypassAuthUI;
        IdentityPage identityPage2;
        EventAction eventAction2;
        Identity identity2;
        Context context4;
        Context context5;
        TelemetryEventKey telemetryEventKey2;
        Map map2;
        int i2;
        IdentityOptions identityOptions6;
        String loginValue;
        IdentityOptions.DisplayOptions displayOptions;
        Boolean darkTheme;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        String str7;
        String str8;
        String str9;
        Identity identity3;
        TelemetryEventKey telemetryEventKey3;
        Object objB;
        PlatformExperience platform;
        TelemetryEventKey telemetryEventKey4;
        IdentityOptions identityOptions7;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        Object objBeginUXProxyFlow;
        TelemetryEventKey telemetryEventKey5;
        Boolean suppressCreateAccount$IdentitySDK_release;
        String str15;
        String str16;
        IdentityOptions identityOptions8;
        Boolean suppressCreateAccount$IdentitySDK_release2;
        IdentityOptions.DisplayOptions displayOptions2;
        ?? r13;
        String str17;
        TelemetryEventKey telemetryEventKey6;
        Identity identity4;
        TelemetryEventKey telemetryEventKey7;
        Identity identity5;
        FlowResult flowResult2;
        TelemetryEventKey telemetryEventKey8;
        com.disney.id.android.core.guest.Guest guest;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release;
        String str18;
        APIResult aPIResult;
        FlowResult flowResult3;
        TelemetryEventKey telemetryEventKey9;
        com.disney.id.android.core.guest.Guest guest2;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release2;
        String str19;
        String str20;
        UXProxy uXProxy4 = uXProxy;
        if (continuation instanceof C00691) {
            c00691 = (C00691) continuation;
            int i3 = c00691.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c00691.label = i3 - Integer.MIN_VALUE;
            } else {
                c00691 = new C00691(continuation);
            }
        } else {
            c00691 = new C00691(continuation);
        }
        C00691 c00692 = c00691;
        Object obj = c00692.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c00692.label;
        String str21 = BridgeResult.LOGIN_FAILURE;
        String str22 = ")";
        Object obj2 = obj;
        String str23 = "Timed out waiting for web page to be ready";
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj2);
            IdentityPage.Profile profile = IdentityPage.Profile.INSTANCE;
            eventAction = EventAction.API_LAUNCH_PROFILE;
            Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Launching Profile", null, null, 12, null);
            IdentityOptions defaultOptions = getDefaultOptions();
            str = "Launching Profile";
            IdentityOptions identityOptions9 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
            Telemetry telemetry$IdentitySDK_release = getTelemetry$IdentitySDK_release();
            boolean z = (identityOptions9 != null ? identityOptions9.getLoginValue() : null) != null;
            StringBuilder sb = new StringBuilder();
            str2 = "USER_CANCELLED";
            sb.append("loginValueProvided(");
            sb.append(z);
            sb.append(")");
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(telemetry$IdentitySDK_release, null, eventAction, sb.toString(), null, null, false, null, identityOptions9, 121, null);
            identityOptions2 = identityOptions9;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            str3 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
            str4 = "Failure loading the Guest";
            getBiometrics$IdentitySDK_release().setBiometricBypassCancelled(false);
            getBiometrics$IdentitySDK_release().setBiometricAuthenticated(false);
            getBiometrics$IdentitySDK_release().setCredentialsSentToPage(false);
            IdentitySDKError identitySDKErrorCheckLoginState = checkLoginState(profile, telemetryEventKeyStartEvent$default);
            if (identitySDKErrorCheckLoginState != null) {
                return new APIResult(null, identitySDKErrorCheckLoginState);
            }
            boolean zAreEqual = Intrinsics.areEqual(profile, IdentityPage.Reauth.INSTANCE);
            if (identityOptions2 != null && (displayOptions = identityOptions2.getDisplayOptions()) != null && (darkTheme = displayOptions.getDarkTheme()) != null) {
                linkedHashMap.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
                Unit unit = Unit.INSTANCE;
            }
            Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            if (identityOptions2 != null && (loginValue = identityOptions2.getLoginValue()) != null) {
                Map mapMapOf = MapsKt.mapOf(TuplesKt.to(LOGIN_HINT_KEY, loginValue));
                linkedHashMap.put(TWDC_AUTH_OPTIONS_KEY, gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.toJson(mapMapOf) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, mapMapOf));
                Unit unit2 = Unit.INSTANCE;
            }
            biometricSignInRouteFrom$default = BiometricSignInRoute.Companion.from$default(BiometricSignInRoute.INSTANCE, false, getBiometrics$IdentitySDK_release().hasStoredPassword(telemetryEventKeyStartEvent$default), false, 4, null);
            if (uXProxy4 == null && zAreEqual && shouldAttemptBypassAuthUI(biometricSignInRouteFrom$default, telemetryEventKeyStartEvent$default)) {
                com.disney.id.android.core.biometrics.BiometricSupport biometrics$IdentitySDK_release = getBiometrics$IdentitySDK_release();
                c00692.L$0 = SpillingKt.nullOutSpilledVariable(context);
                c00692.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c00692.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy4);
                c00692.L$3 = this;
                c00692.L$4 = context;
                c00692.L$5 = profile;
                c00692.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
                c00692.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c00692.L$8 = uXProxy4;
                c00692.L$9 = SpillingKt.nullOutSpilledVariable(str);
                c00692.L$10 = telemetryEventKeyStartEvent$default;
                c00692.L$11 = linkedHashMap;
                c00692.L$12 = identityOptions2;
                c00692.L$13 = SpillingKt.nullOutSpilledVariable(gsonCreateStandardGson$default);
                c00692.L$14 = SpillingKt.nullOutSpilledVariable(biometricSignInRouteFrom$default);
                c00692.I$0 = 0;
                c00692.I$1 = zAreEqual ? 1 : 0;
                c00692.label = 1;
                objBypassAuthUI = biometrics$IdentitySDK_release.bypassAuthUI(context, biometricSignInRouteFrom$default, telemetryEventKeyStartEvent$default, c00692);
                if (objBypassAuthUI != coroutine_suspended) {
                    identityPage2 = profile;
                    eventAction2 = eventAction;
                    identityOptions3 = identityOptions;
                    identity2 = this;
                    context4 = context;
                    context5 = context4;
                    telemetryEventKey2 = telemetryEventKeyStartEvent$default;
                    map2 = linkedHashMap;
                    gson = gsonCreateStandardGson$default;
                    i2 = 0;
                    identityOptions6 = identityOptions3;
                    uXProxy2 = uXProxy4;
                    r13 = zAreEqual;
                }
            } else {
                str5 = str22;
                str6 = str2;
                context2 = context;
                identityOptions3 = identityOptions;
                identityPage = profile;
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                identityOptions4 = identityOptions2;
                map = linkedHashMap;
                gson = gsonCreateStandardGson$default;
                i = 0;
                identity = this;
                context3 = context2;
                identityOptions5 = identityOptions3;
                uXProxy2 = uXProxy4;
                r2 = zAreEqual ? 1 : 0;
                biometricSignInRoute = biometricSignInRouteFrom$default;
                uXProxy3 = uXProxy2;
                if (identity.shouldUseUXProxy(uXProxy3, telemetryEventKey)) {
                    if (identityOptions4 != null || (displayOptions2 = identityOptions4.getDisplayOptions()) == null) {
                        platform = null;
                    } else {
                        platform = displayOptions2.getPlatform();
                    }
                    if (platform == null) {
                        if (identityOptions4 != null) {
                            suppressCreateAccount$IdentitySDK_release = identityOptions4.getSuppressCreateAccount$IdentitySDK_release();
                        } else {
                            suppressCreateAccount$IdentitySDK_release = null;
                        }
                        str15 = C4Constants.LogDomain.DEFAULT;
                        if (suppressCreateAccount$IdentitySDK_release == null) {
                            str16 = "suppressCreateAccount and ";
                        } else {
                            str16 = C4Constants.LogDomain.DEFAULT;
                        }
                        String str24 = str16 + "platform is required in DisplayOptions for launch calls";
                        Telemetry telemetry$IdentitySDK_release2 = identity.getTelemetry$IdentitySDK_release();
                        TelemetryEventKey telemetryEventKey10 = telemetryEventKey;
                        identityOptions8 = identityOptions4;
                        TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                        TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                        if (identityOptions8 != null) {
                            suppressCreateAccount$IdentitySDK_release2 = identityOptions8.getSuppressCreateAccount$IdentitySDK_release();
                        } else {
                            suppressCreateAccount$IdentitySDK_release2 = null;
                        }
                        if (suppressCreateAccount$IdentitySDK_release2 == null) {
                            str15 = ",suppressCreateAccount";
                        }
                        Telemetry.finishEvent$default(telemetry$IdentitySDK_release2, telemetryEventKey10, telemetryErrorCategory, telemetryErrorCode, "missing(platform" + str15 + str5, false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str24), 1, null);
                    }
                    telemetryEventKey4 = telemetryEventKey;
                    identityOptions7 = identityOptions4;
                    if (identityOptions7.getSuppressCreateAccount$IdentitySDK_release() == null) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, null);
                    }
                    LaunchDSLFlow dslFlowType = identityPage.getDslFlowType();
                    String str25 = str5;
                    c00692.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                    c00692.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                    c00692.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy2);
                    c00692.L$3 = identity;
                    c00692.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                    c00692.L$5 = SpillingKt.nullOutSpilledVariable(identityPage);
                    c00692.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
                    c00692.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions5);
                    c00692.L$8 = SpillingKt.nullOutSpilledVariable(uXProxy3);
                    c00692.L$9 = SpillingKt.nullOutSpilledVariable(str);
                    c00692.L$10 = telemetryEventKey4;
                    c00692.L$11 = SpillingKt.nullOutSpilledVariable(map);
                    c00692.L$12 = SpillingKt.nullOutSpilledVariable(identityOptions7);
                    c00692.L$13 = SpillingKt.nullOutSpilledVariable(gson);
                    c00692.L$14 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute);
                    c00692.I$0 = i;
                    c00692.I$1 = r2;
                    c00692.label = 3;
                    str10 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                    str11 = " *****";
                    str12 = str3;
                    str13 = str4;
                    str14 = str25;
                    objBeginUXProxyFlow = identity.beginUXProxyFlow(dslFlowType, telemetryEventKey4, identityOptions7, uXProxy3, c00692);
                    if (objBeginUXProxyFlow != coroutine_suspended) {
                        obj2 = objBeginUXProxyFlow;
                        telemetryEventKey5 = telemetryEventKey4;
                        flowResult3 = (FlowResult) obj2;
                        Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str10 + flowResult3.getFlow() + str11, null, null, 12, null);
                        if (flowResult3 instanceof FlowResult.LoginSuccess) {
                        }
                        telemetryEventKey9 = telemetryEventKey5;
                        identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey9);
                        guest2 = identity.getSession$IdentitySDK_release().guest();
                        if (guest2 != null) {
                            guestExposedCopy$IdentitySDK_release2 = guest2.exposedCopy$IdentitySDK_release();
                        } else {
                            guestExposedCopy$IdentitySDK_release2 = null;
                        }
                        if (guestExposedCopy$IdentitySDK_release2 != null) {
                            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey9, null, null, null, false, null, 62, null);
                            return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess), null);
                        }
                        if (flowResult3 instanceof FlowResult.ProfileSuccess) {
                            str19 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                            str19 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                            str19 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                            str19 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        } else {
                            str19 = str21;
                        }
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey9, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str19 + str14, false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str13));
                    }
                } else {
                    Identity identity6 = identity;
                    Map map3 = map;
                    str7 = str5;
                    TelemetryEventKey telemetryEventKey11 = telemetryEventKey;
                    str8 = str3;
                    str9 = str4;
                    launchIdentity$default(identity6, context2, identityPage, telemetryEventKey11, map3, identityOptions4, null, 32, null);
                    UXProxy uXProxy5 = uXProxy3;
                    Gson gson2 = gson;
                    identity3 = identity6;
                    telemetryEventKey3 = telemetryEventKey11;
                    c0 c0Var = flowResult;
                    c00692.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                    c00692.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                    c00692.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy2);
                    c00692.L$3 = identity3;
                    c00692.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                    c00692.L$5 = SpillingKt.nullOutSpilledVariable(identityPage);
                    c00692.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
                    c00692.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions5);
                    c00692.L$8 = SpillingKt.nullOutSpilledVariable(uXProxy5);
                    c00692.L$9 = SpillingKt.nullOutSpilledVariable(str);
                    c00692.L$10 = telemetryEventKey3;
                    c00692.L$11 = SpillingKt.nullOutSpilledVariable(map3);
                    c00692.L$12 = SpillingKt.nullOutSpilledVariable(identityOptions4);
                    c00692.L$13 = SpillingKt.nullOutSpilledVariable(gson2);
                    c00692.L$14 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute);
                    c00692.I$0 = i;
                    c00692.I$1 = r2;
                    c00692.label = 4;
                    objB = k.B(c0Var, c00692);
                }
            }
            return coroutine_suspended;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                Identity identity7 = (Identity) c00692.L$16;
                TelemetryEventKey telemetryEventKey12 = (TelemetryEventKey) c00692.L$10;
                Identity identity8 = (Identity) c00692.L$3;
                ResultKt.throwOnFailure(obj2);
                telemetryEventKey7 = telemetryEventKey12;
                identity5 = identity8;
                str5 = ")";
                str21 = BridgeResult.LOGIN_FAILURE;
                str2 = "USER_CANCELLED";
                str3 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
                identity4 = identity7;
                str17 = "Failure loading the Guest";
                flowResult2 = (FlowResult) obj2;
                Stumper.i$default(identity4.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult2.getFlow() + " *****", null, null, 12, null);
                if (!(flowResult2 instanceof FlowResult.LoginSuccess) || Intrinsics.areEqual(flowResult2, FlowResult.ProfileSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.ReauthSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.RegisterSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                    telemetryEventKey8 = telemetryEventKey7;
                    identity4.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey8);
                    guest = identity4.getSession$IdentitySDK_release().guest();
                    if (guest != null) {
                        guestExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release != null) {
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey8, null, null, null, false, null, 62, null);
                        aPIResult = new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess), null);
                    } else {
                        if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                            str18 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                            str18 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                            str18 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                            str18 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        } else {
                            str18 = str21;
                        }
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str18 + str5, false, null, 48, null);
                        telemetryEventKey8 = telemetryEventKey8;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str17));
                    }
                } else {
                    if (flowResult2 instanceof FlowResult.NewslettersSuccess) {
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey7, null, null, null, false, null, 62, null);
                        Object newsletters = ((FlowResult.NewslettersSuccess) flowResult2).getNewsletters();
                        if (newsletters == null) {
                            throw new NullPointerException(str3);
                        }
                        aPIResult = new APIResult((GuestResult) newsletters, null);
                    } else if (flowResult2 instanceof FlowResult.UserCancelled) {
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, str2));
                    } else if (flowResult2 instanceof FlowResult.Timeout) {
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, str23));
                    } else {
                        if (!(flowResult2 instanceof FlowResult.Error)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        FlowResult.Error error = (FlowResult.Error) flowResult2;
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey7, error.getCategory(), error.getCode(), error.getData(), false, null, 48, null);
                        telemetryEventKey8 = telemetryEventKey7;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error.getCode())));
                    }
                    telemetryEventKey8 = telemetryEventKey7;
                }
                if (aPIResult.getError() != null) {
                    identity5.getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.tokenKey(identity5.getIdentityConfig$IdentitySDK_release()), telemetryEventKey8);
                }
                return aPIResult;
            }
            if (i4 != 3) {
                if (i4 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                TelemetryEventKey telemetryEventKey13 = (TelemetryEventKey) c00692.L$10;
                Identity identity9 = (Identity) c00692.L$3;
                ResultKt.throwOnFailure(obj2);
                str7 = ")";
                str21 = BridgeResult.LOGIN_FAILURE;
                objB = obj2;
                telemetryEventKey3 = telemetryEventKey13;
                identity3 = identity9;
                str8 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
                str9 = "Failure loading the Guest";
                str23 = str23;
                str6 = "USER_CANCELLED";
                FlowResult flowResult4 = (FlowResult) objB;
                identity3.recordPageResultAfterBiometricCredentials(flowResult4, telemetryEventKey3);
                Stumper.i$default(identity3.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult4.getFlow() + " *****", null, null, 12, null);
                if (!(flowResult4 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult4, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                    if (flowResult4 instanceof FlowResult.NewslettersSuccess) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey3, null, null, null, false, null, 62, null);
                        Object newsletters2 = ((FlowResult.NewslettersSuccess) flowResult4).getNewsletters();
                        if (newsletters2 != null) {
                            return new APIResult((GuestResult) newsletters2, null);
                        }
                        throw new NullPointerException(str8);
                    }
                    TelemetryEventKey telemetryEventKey14 = telemetryEventKey3;
                    if (flowResult4 instanceof FlowResult.UserCancelled) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey14, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, str6));
                    }
                    if (flowResult4 instanceof FlowResult.Timeout) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey14, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, str23));
                    }
                    if (!(flowResult4 instanceof FlowResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    FlowResult.Error error2 = (FlowResult.Error) flowResult4;
                    Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey14, error2.getCategory(), error2.getCode(), error2.getData(), false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error2.getCode())));
                }
                TelemetryEventKey telemetryEventKey15 = telemetryEventKey3;
                identity3.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey15);
                com.disney.id.android.core.guest.Guest guest3 = identity3.getSession$IdentitySDK_release().guest();
                com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release3 = guest3 != null ? guest3.exposedCopy$IdentitySDK_release() : null;
                if (guestExposedCopy$IdentitySDK_release3 != null) {
                    Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey15, null, null, null, false, null, 62, null);
                    return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release3, flowResult4 instanceof FlowResult.RegisterSuccess), null);
                }
                if (flowResult4 instanceof FlowResult.ProfileSuccess) {
                    str20 = BridgeResult.PROFILE_FAILURE;
                } else if (flowResult4 instanceof FlowResult.ReauthSuccess) {
                    str20 = BridgeResult.REAUTH_FAILURE;
                } else if (flowResult4 instanceof FlowResult.RegisterSuccess) {
                    str20 = BridgeResult.REGISTER_FAILURE;
                } else {
                    str20 = flowResult4 instanceof FlowResult.EmailVerificationSuccess ? BridgeResult.EMAIL_VERIFICATION_FAILURE : str21;
                }
                Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey15, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str7, false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str9));
            }
            TelemetryEventKey telemetryEventKey16 = (TelemetryEventKey) c00692.L$10;
            Identity identity10 = (Identity) c00692.L$3;
            ResultKt.throwOnFailure(obj2);
            telemetryEventKey5 = telemetryEventKey16;
            identity = identity10;
            str11 = " *****";
            str10 = "***** Inside handleFlowResult(). FlowResult.flow = ";
            str21 = BridgeResult.LOGIN_FAILURE;
            str12 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
            str13 = "Failure loading the Guest";
            str23 = str23;
            str6 = "USER_CANCELLED";
            str14 = ")";
            flowResult3 = (FlowResult) obj2;
            Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str10 + flowResult3.getFlow() + str11, null, null, 12, null);
            if ((flowResult3 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult3, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                if (flowResult3 instanceof FlowResult.NewslettersSuccess) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, null, null, null, false, null, 62, null);
                    Object newsletters3 = ((FlowResult.NewslettersSuccess) flowResult3).getNewsletters();
                    if (newsletters3 != null) {
                        return new APIResult((GuestResult) newsletters3, null);
                    }
                    throw new NullPointerException(str12);
                }
                if (flowResult3 instanceof FlowResult.UserCancelled) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, str6));
                }
                if (flowResult3 instanceof FlowResult.Timeout) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, str23));
                }
                if (!(flowResult3 instanceof FlowResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                FlowResult.Error error3 = (FlowResult.Error) flowResult3;
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, error3.getCategory(), error3.getCode(), error3.getData(), false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error3.getCode())));
            }
            telemetryEventKey9 = telemetryEventKey5;
            identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey9);
            guest2 = identity.getSession$IdentitySDK_release().guest();
            if (guest2 != null) {
                guestExposedCopy$IdentitySDK_release2 = guest2.exposedCopy$IdentitySDK_release();
            } else {
                guestExposedCopy$IdentitySDK_release2 = null;
            }
            if (guestExposedCopy$IdentitySDK_release2 != null) {
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey9, null, null, null, false, null, 62, null);
                return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess), null);
            }
            if (flowResult3 instanceof FlowResult.ProfileSuccess) {
                str19 = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                str19 = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                str19 = BridgeResult.REGISTER_FAILURE;
            } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                str19 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
            } else {
                str19 = str21;
            }
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey9, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str19 + str14, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str13));
        }
        int i5 = c00692.I$1;
        int i6 = c00692.I$0;
        BiometricSignInRoute biometricSignInRoute2 = (BiometricSignInRoute) c00692.L$14;
        Gson gson3 = (Gson) c00692.L$13;
        IdentityOptions identityOptions10 = (IdentityOptions) c00692.L$12;
        Map map4 = (Map) c00692.L$11;
        TelemetryEventKey telemetryEventKey17 = (TelemetryEventKey) c00692.L$10;
        String str26 = (String) c00692.L$9;
        UXProxy uXProxy6 = (UXProxy) c00692.L$8;
        IdentityOptions identityOptions11 = (IdentityOptions) c00692.L$7;
        EventAction eventAction3 = (EventAction) c00692.L$6;
        identityPage2 = (IdentityPage) c00692.L$5;
        Context context6 = (Context) c00692.L$4;
        Identity identity11 = (Identity) c00692.L$3;
        uXProxy2 = (UXProxy) c00692.L$2;
        identityOptions3 = (IdentityOptions) c00692.L$1;
        context4 = (Context) c00692.L$0;
        ResultKt.throwOnFailure(obj2);
        identityOptions2 = identityOptions10;
        eventAction2 = eventAction3;
        str4 = "Failure loading the Guest";
        map2 = map4;
        telemetryEventKey2 = telemetryEventKey17;
        str2 = "USER_CANCELLED";
        context5 = context6;
        identity2 = identity11;
        gson = gson3;
        str22 = ")";
        str21 = BridgeResult.LOGIN_FAILURE;
        objBypassAuthUI = obj2;
        str = str26;
        i2 = i6;
        biometricSignInRouteFrom$default = biometricSignInRoute2;
        identityOptions6 = identityOptions11;
        uXProxy4 = uXProxy6;
        str3 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
        r13 = i5;
        BiometricBypassResult biometricBypassResult = (BiometricBypassResult) objBypassAuthUI;
        context3 = context4;
        if (biometricBypassResult instanceof BiometricBypassResult.Authenticated) {
            Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "bypass(success)", null, null, 54, null);
            TelemetryEventKey telemetryEventKey18 = telemetryEventKey2;
            Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, "Successfully bypassed Auth UI with biometrics", null, null, 12, null);
            FlowResult.LoginSuccess loginSuccess = FlowResult.LoginSuccess.INSTANCE;
            Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + loginSuccess.getFlow() + " *****", null, null, 12, null);
            identity2.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey18);
            com.disney.id.android.core.guest.Guest guest4 = identity2.getSession$IdentitySDK_release().guest();
            com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release4 = guest4 != null ? guest4.exposedCopy$IdentitySDK_release() : null;
            if (guestExposedCopy$IdentitySDK_release4 != null) {
                Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey18, null, null, null, false, null, 62, null);
                return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release4, false), null);
            }
            Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey18, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str21 + str22, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str4));
        }
        IdentityOptions identityOptions12 = identityOptions6;
        UXProxy uXProxy7 = uXProxy4;
        str17 = str4;
        str5 = str22;
        if (biometricBypassResult instanceof BiometricBypassResult.PromptPpu) {
            Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "bypass(prompt_ppu)", null, null, 54, null);
            Stumper.w$default(identity2.getStumper$IdentitySDK_release(), TAG, "Biometric bypass requires PPU, launching Auth UI", null, null, 12, null);
            IdentityOptions identityOptions13 = identityOptions2;
            identity2.launchIdentity(context5, IdentityPage.Ppu.INSTANCE, telemetryEventKey2, map2, identityOptions13, ((BiometricBypassResult.PromptPpu) biometricBypassResult).getPpuResponseData());
            EventAction eventAction4 = eventAction2;
            identity4 = identity2;
            TelemetryEventKey telemetryEventKey19 = telemetryEventKey2;
            c0 c0Var2 = flowResult;
            c00692.L$0 = SpillingKt.nullOutSpilledVariable(context3);
            c00692.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
            c00692.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy2);
            c00692.L$3 = identity4;
            c00692.L$4 = SpillingKt.nullOutSpilledVariable(context5);
            c00692.L$5 = SpillingKt.nullOutSpilledVariable(identityPage2);
            c00692.L$6 = SpillingKt.nullOutSpilledVariable(eventAction4);
            c00692.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions12);
            c00692.L$8 = SpillingKt.nullOutSpilledVariable(uXProxy7);
            c00692.L$9 = SpillingKt.nullOutSpilledVariable(str);
            c00692.L$10 = telemetryEventKey19;
            c00692.L$11 = SpillingKt.nullOutSpilledVariable(map2);
            c00692.L$12 = SpillingKt.nullOutSpilledVariable(identityOptions13);
            c00692.L$13 = SpillingKt.nullOutSpilledVariable(gson);
            c00692.L$14 = SpillingKt.nullOutSpilledVariable(biometricSignInRouteFrom$default);
            c00692.L$15 = SpillingKt.nullOutSpilledVariable(biometricBypassResult);
            c00692.L$16 = identity4;
            c00692.I$0 = i2;
            c00692.I$1 = r13;
            c00692.label = 2;
            Object objB2 = k.B(c0Var2, c00692);
            if (objB2 != coroutine_suspended) {
                obj2 = objB2;
                telemetryEventKey7 = telemetryEventKey19;
                identity5 = identity4;
                flowResult2 = (FlowResult) obj2;
                Stumper.i$default(identity4.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult2.getFlow() + " *****", null, null, 12, null);
                if (flowResult2 instanceof FlowResult.LoginSuccess) {
                    telemetryEventKey8 = telemetryEventKey7;
                    identity4.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey8);
                    guest = identity4.getSession$IdentitySDK_release().guest();
                    if (guest != null) {
                        guestExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release != null) {
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey8, null, null, null, false, null, 62, null);
                        aPIResult = new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess), null);
                    } else {
                        if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                            str18 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                            str18 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                            str18 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                            str18 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        } else {
                            str18 = str21;
                        }
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str18 + str5, false, null, 48, null);
                        telemetryEventKey8 = telemetryEventKey8;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str17));
                    }
                } else {
                    telemetryEventKey8 = telemetryEventKey7;
                    identity4.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey8);
                    guest = identity4.getSession$IdentitySDK_release().guest();
                    if (guest != null) {
                        guestExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release != null) {
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey8, null, null, null, false, null, 62, null);
                        aPIResult = new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess), null);
                    } else {
                        if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                            str18 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                            str18 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                            str18 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                            str18 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        } else {
                            str18 = str21;
                        }
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str18 + str5, false, null, 48, null);
                        telemetryEventKey8 = telemetryEventKey8;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str17));
                    }
                }
                if (aPIResult.getError() != null) {
                    identity5.getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.tokenKey(identity5.getIdentityConfig$IdentitySDK_release()), telemetryEventKey8);
                }
                return aPIResult;
            }
        } else {
            EventAction eventAction5 = eventAction2;
            BiometricSignInRoute biometricSignInRoute3 = biometricSignInRouteFrom$default;
            IdentityOptions identityOptions14 = identityOptions2;
            String str27 = str3;
            String str28 = str2;
            TelemetryEventKey telemetryEventKey20 = telemetryEventKey2;
            if (biometricBypassResult instanceof BiometricBypassResult.PageSignIn) {
                telemetryEventKey6 = telemetryEventKey20;
                Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, "bypass(pageSignIn)", null, null, 54, null);
                Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, "Biometric authentication passed, launching Auth UI to sign in", null, null, 12, null);
            } else {
                telemetryEventKey6 = telemetryEventKey20;
                if (!(biometricBypassResult instanceof BiometricBypassResult.PromptStandardUI)) {
                    throw new NoWhenBranchMatchedException();
                }
                Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, "bypass(failed)", null, null, 54, null);
                Stumper.w$default(identity2.getStumper$IdentitySDK_release(), TAG, "Biometric bypass failed, launching Auth UI", null, null, 12, null);
            }
            str3 = str27;
            i = i2;
            r2 = r13;
            biometricSignInRoute = biometricSignInRoute3;
            identityOptions4 = identityOptions14;
            identity = identity2;
            context2 = context5;
            telemetryEventKey = telemetryEventKey6;
            identityOptions5 = identityOptions12;
            map = map2;
            str4 = str17;
            identityPage = identityPage2;
            eventAction = eventAction5;
            str6 = str28;
            uXProxy3 = uXProxy7;
            if (identity.shouldUseUXProxy(uXProxy3, telemetryEventKey)) {
                if (identityOptions4 != null) {
                    platform = null;
                } else {
                    platform = null;
                }
                if (platform == null) {
                    if (identityOptions4 != null) {
                        suppressCreateAccount$IdentitySDK_release = identityOptions4.getSuppressCreateAccount$IdentitySDK_release();
                    } else {
                        suppressCreateAccount$IdentitySDK_release = null;
                    }
                    str15 = C4Constants.LogDomain.DEFAULT;
                    if (suppressCreateAccount$IdentitySDK_release == null) {
                        str16 = "suppressCreateAccount and ";
                    } else {
                        str16 = C4Constants.LogDomain.DEFAULT;
                    }
                    String str29 = str16 + "platform is required in DisplayOptions for launch calls";
                    Telemetry telemetry$IdentitySDK_release3 = identity.getTelemetry$IdentitySDK_release();
                    TelemetryEventKey telemetryEventKey110 = telemetryEventKey;
                    identityOptions8 = identityOptions4;
                    TelemetryErrorCategory telemetryErrorCategory2 = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                    TelemetryErrorCode telemetryErrorCode2 = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                    if (identityOptions8 != null) {
                        suppressCreateAccount$IdentitySDK_release2 = identityOptions8.getSuppressCreateAccount$IdentitySDK_release();
                    } else {
                        suppressCreateAccount$IdentitySDK_release2 = null;
                    }
                    if (suppressCreateAccount$IdentitySDK_release2 == null) {
                        str15 = ",suppressCreateAccount";
                    }
                    Telemetry.finishEvent$default(telemetry$IdentitySDK_release3, telemetryEventKey110, telemetryErrorCategory2, telemetryErrorCode2, "missing(platform" + str15 + str5, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str29), 1, null);
                }
                telemetryEventKey4 = telemetryEventKey;
                identityOptions7 = identityOptions4;
                if (identityOptions7.getSuppressCreateAccount$IdentitySDK_release() == null) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, null);
                }
                LaunchDSLFlow dslFlowType2 = identityPage.getDslFlowType();
                String str210 = str5;
                c00692.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                c00692.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                c00692.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy2);
                c00692.L$3 = identity;
                c00692.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                c00692.L$5 = SpillingKt.nullOutSpilledVariable(identityPage);
                c00692.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
                c00692.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions5);
                c00692.L$8 = SpillingKt.nullOutSpilledVariable(uXProxy3);
                c00692.L$9 = SpillingKt.nullOutSpilledVariable(str);
                c00692.L$10 = telemetryEventKey4;
                c00692.L$11 = SpillingKt.nullOutSpilledVariable(map);
                c00692.L$12 = SpillingKt.nullOutSpilledVariable(identityOptions7);
                c00692.L$13 = SpillingKt.nullOutSpilledVariable(gson);
                c00692.L$14 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute);
                c00692.I$0 = i;
                c00692.I$1 = r2;
                c00692.label = 3;
                str10 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                str11 = " *****";
                str12 = str3;
                str13 = str4;
                str14 = str210;
                objBeginUXProxyFlow = identity.beginUXProxyFlow(dslFlowType2, telemetryEventKey4, identityOptions7, uXProxy3, c00692);
                if (objBeginUXProxyFlow != coroutine_suspended) {
                    obj2 = objBeginUXProxyFlow;
                    telemetryEventKey5 = telemetryEventKey4;
                    flowResult3 = (FlowResult) obj2;
                    Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str10 + flowResult3.getFlow() + str11, null, null, 12, null);
                    if (flowResult3 instanceof FlowResult.LoginSuccess) {
                    }
                    telemetryEventKey9 = telemetryEventKey5;
                    identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey9);
                    guest2 = identity.getSession$IdentitySDK_release().guest();
                    if (guest2 != null) {
                        guestExposedCopy$IdentitySDK_release2 = guest2.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release2 = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release2 != null) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey9, null, null, null, false, null, 62, null);
                        return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess), null);
                    }
                    if (flowResult3 instanceof FlowResult.ProfileSuccess) {
                        str19 = BridgeResult.PROFILE_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                        str19 = BridgeResult.REAUTH_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                        str19 = BridgeResult.REGISTER_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                        str19 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                    } else {
                        str19 = str21;
                    }
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey9, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str19 + str14, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str13));
                }
            } else {
                Identity identity12 = identity;
                Map map5 = map;
                str7 = str5;
                TelemetryEventKey telemetryEventKey111 = telemetryEventKey;
                str8 = str3;
                str9 = str4;
                launchIdentity$default(identity12, context2, identityPage, telemetryEventKey111, map5, identityOptions4, null, 32, null);
                UXProxy uXProxy8 = uXProxy3;
                Gson gson4 = gson;
                identity3 = identity12;
                telemetryEventKey3 = telemetryEventKey111;
                c0 c0Var3 = flowResult;
                c00692.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                c00692.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                c00692.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy2);
                c00692.L$3 = identity3;
                c00692.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                c00692.L$5 = SpillingKt.nullOutSpilledVariable(identityPage);
                c00692.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
                c00692.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions5);
                c00692.L$8 = SpillingKt.nullOutSpilledVariable(uXProxy8);
                c00692.L$9 = SpillingKt.nullOutSpilledVariable(str);
                c00692.L$10 = telemetryEventKey3;
                c00692.L$11 = SpillingKt.nullOutSpilledVariable(map5);
                c00692.L$12 = SpillingKt.nullOutSpilledVariable(identityOptions4);
                c00692.L$13 = SpillingKt.nullOutSpilledVariable(gson4);
                c00692.L$14 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute);
                c00692.I$0 = i;
                c00692.I$1 = r2;
                c00692.label = 4;
                objB = k.B(c0Var3, c00692);
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:117:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:118:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:120:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:121:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:123:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:124:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:126:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:127:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:129:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:130:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:132:0x0602  */
    /* JADX WARN: Code duplicated, block: B:136:0x063f  */
    /* JADX WARN: Code duplicated, block: B:151:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:155:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:157:0x06ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x0701  */
    /* JADX WARN: Code duplicated, block: B:159:0x0706  */
    /* JADX WARN: Code duplicated, block: B:162:0x070b  */
    /* JADX WARN: Code duplicated, block: B:163:0x070f  */
    /* JADX WARN: Code duplicated, block: B:166:0x072e  */
    /* JADX WARN: Code duplicated, block: B:167:0x0733  */
    /* JADX WARN: Code duplicated, block: B:169:0x0736  */
    /* JADX WARN: Code duplicated, block: B:172:0x0768  */
    /* JADX WARN: Code duplicated, block: B:174:0x0770  */
    /* JADX WARN: Code duplicated, block: B:176:0x0799  */
    /* JADX WARN: Code duplicated, block: B:179:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:182:0x0828  */
    /* JADX WARN: Code duplicated, block: B:215:0x091c  */
    /* JADX WARN: Code duplicated, block: B:216:0x0921  */
    /* JADX WARN: Code duplicated, block: B:218:0x0924  */
    /* JADX WARN: Code duplicated, block: B:220:0x0949  */
    /* JADX WARN: Code duplicated, block: B:222:0x094f  */
    /* JADX WARN: Code duplicated, block: B:223:0x0952  */
    /* JADX WARN: Code duplicated, block: B:225:0x0956  */
    /* JADX WARN: Code duplicated, block: B:226:0x0959  */
    /* JADX WARN: Code duplicated, block: B:228:0x095d  */
    /* JADX WARN: Code duplicated, block: B:229:0x0960  */
    /* JADX WARN: Code duplicated, block: B:231:0x0964  */
    /* JADX WARN: Code duplicated, block: B:234:0x0999  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:95:0x04de  */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0a09, code lost:
    
        if (r2 == r3) goto L236;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v6, types: [int] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object launchReauth(@NotNull Context context, @Nullable IdentityOptions identityOptions, @NotNull Continuation<? super APIResult<GuestResult>> continuation) throws Throwable {
        C00701 c00701;
        IdentityPage identityPage;
        EventAction eventAction;
        String str;
        String str2;
        IdentityOptions identityOptions2;
        Map linkedHashMap;
        String str3;
        String str4;
        BiometricSignInRoute biometricSignInRouteFrom$default;
        Gson gson;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        IdentityOptions identityOptions3;
        Context context2;
        IdentityPage identityPage2;
        BiometricSignInRoute biometricSignInRoute;
        IdentityOptions identityOptions4;
        int i;
        IdentityOptions identityOptions5;
        TelemetryEventKey telemetryEventKey;
        Identity identity;
        Object objBypassAuthUI;
        Identity identity2;
        Context context3;
        Context context4;
        TelemetryEventKey telemetryEventKey2;
        int i2;
        IdentityOptions identityOptions6;
        String loginValue;
        IdentityOptions.DisplayOptions displayOptions;
        Boolean darkTheme;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        ?? r11;
        Map map;
        String str10;
        String str11;
        String str12;
        String str13;
        Object objB;
        PlatformExperience platform;
        IdentityOptions identityOptions7;
        String str14;
        String str15;
        Object objBeginUXProxyFlow;
        TelemetryEventKey telemetryEventKey3;
        Boolean suppressCreateAccount$IdentitySDK_release;
        String str16;
        String str17;
        IdentityOptions identityOptions8;
        Boolean suppressCreateAccount$IdentitySDK_release2;
        IdentityOptions.DisplayOptions displayOptions2;
        ?? r12;
        TelemetryEventKey telemetryEventKey4;
        Identity identity3;
        Object objB2;
        Identity identity4;
        TelemetryEventKey telemetryEventKey5;
        FlowResult flowResult2;
        TelemetryEventKey telemetryEventKey6;
        com.disney.id.android.core.guest.Guest guest;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release;
        APIResult aPIResult;
        FlowResult flowResult3;
        TelemetryEventKey telemetryEventKey7;
        com.disney.id.android.core.guest.Guest guest2;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release2;
        String str18;
        Context context5 = context;
        if (continuation instanceof C00701) {
            c00701 = (C00701) continuation;
            int i3 = c00701.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c00701.label = i3 - Integer.MIN_VALUE;
            } else {
                c00701 = new C00701(continuation);
            }
        } else {
            c00701 = new C00701(continuation);
        }
        C00701 c00702 = c00701;
        Object obj = c00702.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c00702.label;
        String str19 = "Failure loading the Guest";
        String str20 = BridgeResult.LOGIN_FAILURE;
        String str21 = ")";
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            identityPage = IdentityPage.Reauth.INSTANCE;
            eventAction = EventAction.API_LAUNCH_REAUTH;
            Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Launching Reauth", null, null, 12, null);
            IdentityOptions defaultOptions = getDefaultOptions();
            str = "Launching Reauth";
            IdentityOptions identityOptions9 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
            Telemetry telemetry$IdentitySDK_release = getTelemetry$IdentitySDK_release();
            boolean z = (identityOptions9 != null ? identityOptions9.getLoginValue() : null) != null;
            StringBuilder sb = new StringBuilder();
            str2 = "Timed out waiting for web page to be ready";
            sb.append("loginValueProvided(");
            sb.append(z);
            sb.append(")");
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(telemetry$IdentitySDK_release, null, eventAction, sb.toString(), null, null, false, null, identityOptions9, 121, null);
            identityOptions2 = identityOptions9;
            linkedHashMap = new LinkedHashMap();
            str3 = "USER_CANCELLED";
            str4 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
            getBiometrics$IdentitySDK_release().setBiometricBypassCancelled(false);
            getBiometrics$IdentitySDK_release().setBiometricAuthenticated(false);
            getBiometrics$IdentitySDK_release().setCredentialsSentToPage(false);
            IdentitySDKError identitySDKErrorCheckLoginState = checkLoginState(identityPage, telemetryEventKeyStartEvent$default);
            if (identitySDKErrorCheckLoginState != null) {
                return new APIResult(null, identitySDKErrorCheckLoginState);
            }
            boolean zAreEqual = Intrinsics.areEqual(identityPage, identityPage);
            if (identityOptions2 != null && (displayOptions = identityOptions2.getDisplayOptions()) != null && (darkTheme = displayOptions.getDarkTheme()) != null) {
                linkedHashMap.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
                Unit unit = Unit.INSTANCE;
            }
            Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            if (identityOptions2 != null && (loginValue = identityOptions2.getLoginValue()) != null) {
                Map mapMapOf = MapsKt.mapOf(TuplesKt.to(LOGIN_HINT_KEY, loginValue));
                linkedHashMap.put(TWDC_AUTH_OPTIONS_KEY, gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.toJson(mapMapOf) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, mapMapOf));
                Unit unit2 = Unit.INSTANCE;
            }
            biometricSignInRouteFrom$default = BiometricSignInRoute.Companion.from$default(BiometricSignInRoute.INSTANCE, Objects.nonNull(identityPage), getBiometrics$IdentitySDK_release().hasStoredPassword(telemetryEventKeyStartEvent$default), false, 4, null);
            if (zAreEqual && shouldAttemptBypassAuthUI(biometricSignInRouteFrom$default, telemetryEventKeyStartEvent$default)) {
                com.disney.id.android.core.biometrics.BiometricSupport biometrics$IdentitySDK_release = getBiometrics$IdentitySDK_release();
                gson = gsonCreateStandardGson$default;
                c00702.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                c00702.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c00702.L$2 = this;
                c00702.L$3 = context5;
                c00702.L$4 = identityPage;
                c00702.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                c00702.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c00702.L$7 = SpillingKt.nullOutSpilledVariable(str);
                c00702.L$8 = telemetryEventKeyStartEvent$default;
                c00702.L$9 = linkedHashMap;
                c00702.L$10 = identityOptions2;
                c00702.L$11 = SpillingKt.nullOutSpilledVariable(gson);
                c00702.L$12 = SpillingKt.nullOutSpilledVariable(biometricSignInRouteFrom$default);
                c00702.I$0 = 0;
                c00702.I$1 = zAreEqual ? 1 : 0;
                c00702.label = 1;
                objBypassAuthUI = biometrics$IdentitySDK_release.bypassAuthUI(context5, biometricSignInRouteFrom$default, telemetryEventKeyStartEvent$default, c00702);
                if (objBypassAuthUI != coroutine_suspended) {
                    identityOptions3 = identityOptions;
                    identity2 = this;
                    context3 = context5;
                    context4 = context3;
                    telemetryEventKey2 = telemetryEventKeyStartEvent$default;
                    i2 = 0;
                    identityOptions6 = identityOptions3;
                    r12 = zAreEqual;
                }
            } else {
                gson = gsonCreateStandardGson$default;
                str5 = str3;
                str6 = str4;
                str7 = str21;
                str8 = str19;
                str9 = str2;
                identityOptions3 = identityOptions;
                context2 = context5;
                identityPage2 = identityPage;
                biometricSignInRoute = biometricSignInRouteFrom$default;
                identityOptions4 = identityOptions2;
                i = 0;
                identityOptions5 = identityOptions3;
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                identity = this;
                r11 = zAreEqual;
                map = linkedHashMap;
                str10 = " *****";
                if (identity.shouldUseUXProxy(null, telemetryEventKey)) {
                    if (identityOptions4 != null || (displayOptions2 = identityOptions4.getDisplayOptions()) == null) {
                        platform = null;
                    } else {
                        platform = displayOptions2.getPlatform();
                    }
                    if (platform == null) {
                        if (identityOptions4 != null) {
                            suppressCreateAccount$IdentitySDK_release = identityOptions4.getSuppressCreateAccount$IdentitySDK_release();
                        } else {
                            suppressCreateAccount$IdentitySDK_release = null;
                        }
                        str16 = C4Constants.LogDomain.DEFAULT;
                        if (suppressCreateAccount$IdentitySDK_release == null) {
                            str17 = "suppressCreateAccount and ";
                        } else {
                            str17 = C4Constants.LogDomain.DEFAULT;
                        }
                        String str22 = str17 + "platform is required in DisplayOptions for launch calls";
                        Telemetry telemetry$IdentitySDK_release2 = identity.getTelemetry$IdentitySDK_release();
                        identityOptions8 = identityOptions4;
                        TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                        TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                        if (identityOptions8 != null) {
                            suppressCreateAccount$IdentitySDK_release2 = identityOptions8.getSuppressCreateAccount$IdentitySDK_release();
                        } else {
                            suppressCreateAccount$IdentitySDK_release2 = null;
                        }
                        if (suppressCreateAccount$IdentitySDK_release2 == null) {
                            str16 = ",suppressCreateAccount";
                        }
                        Telemetry.finishEvent$default(telemetry$IdentitySDK_release2, telemetryEventKey, telemetryErrorCategory, telemetryErrorCode, "missing(platform" + str16 + str7, false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str22), 1, null);
                    }
                    identityOptions7 = identityOptions4;
                    if (identityOptions7.getSuppressCreateAccount$IdentitySDK_release() == null) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, null);
                    }
                    LaunchDSLFlow dslFlowType = identityPage2.getDslFlowType();
                    c00702.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                    c00702.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                    c00702.L$2 = identity;
                    c00702.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                    c00702.L$4 = SpillingKt.nullOutSpilledVariable(identityPage2);
                    c00702.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                    c00702.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions5);
                    c00702.L$7 = SpillingKt.nullOutSpilledVariable(str);
                    c00702.L$8 = telemetryEventKey;
                    c00702.L$9 = SpillingKt.nullOutSpilledVariable(map);
                    c00702.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions7);
                    c00702.L$11 = SpillingKt.nullOutSpilledVariable(gson);
                    c00702.L$12 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute);
                    c00702.I$0 = i;
                    c00702.I$1 = r11;
                    c00702.label = 3;
                    str14 = str7;
                    str15 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                    objBeginUXProxyFlow = identity.beginUXProxyFlow(dslFlowType, telemetryEventKey, identityOptions7, null, c00702);
                    if (objBeginUXProxyFlow != coroutine_suspended) {
                        telemetryEventKey3 = telemetryEventKey;
                        flowResult3 = (FlowResult) objBeginUXProxyFlow;
                        Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str15 + flowResult3.getFlow() + str10, null, null, 12, null);
                        if (flowResult3 instanceof FlowResult.LoginSuccess) {
                        }
                        telemetryEventKey7 = telemetryEventKey3;
                        identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey7);
                        guest2 = identity.getSession$IdentitySDK_release().guest();
                        if (guest2 != null) {
                            guestExposedCopy$IdentitySDK_release2 = guest2.exposedCopy$IdentitySDK_release();
                        } else {
                            guestExposedCopy$IdentitySDK_release2 = null;
                        }
                        if (guestExposedCopy$IdentitySDK_release2 != null) {
                            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, null, null, null, false, null, 62, null);
                            return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess), null);
                        }
                        if (flowResult3 instanceof FlowResult.ProfileSuccess) {
                            str20 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                            str20 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                            str20 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                            str20 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        }
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str14, false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str8));
                    }
                } else {
                    Context context6 = context5;
                    str11 = str7;
                    str12 = str9;
                    str13 = str6;
                    launchIdentity$default(identity, context2, identityPage2, telemetryEventKey, map, identityOptions4, null, 32, null);
                    IdentityOptions identityOptions10 = identityOptions5;
                    c0 c0Var = flowResult;
                    c00702.L$0 = SpillingKt.nullOutSpilledVariable(context6);
                    c00702.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                    c00702.L$2 = identity;
                    c00702.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                    c00702.L$4 = SpillingKt.nullOutSpilledVariable(identityPage2);
                    c00702.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                    c00702.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions10);
                    c00702.L$7 = SpillingKt.nullOutSpilledVariable(str);
                    c00702.L$8 = telemetryEventKey;
                    c00702.L$9 = SpillingKt.nullOutSpilledVariable(map);
                    c00702.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions4);
                    c00702.L$11 = SpillingKt.nullOutSpilledVariable(gson);
                    c00702.L$12 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute);
                    c00702.I$0 = i;
                    c00702.I$1 = r11;
                    c00702.label = 4;
                    objB = k.B(c0Var, c00702);
                }
            }
            return coroutine_suspended;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                Identity identity5 = (Identity) c00702.L$14;
                TelemetryEventKey telemetryEventKey8 = (TelemetryEventKey) c00702.L$8;
                identity4 = (Identity) c00702.L$2;
                ResultKt.throwOnFailure(obj);
                telemetryEventKey5 = telemetryEventKey8;
                str2 = "Timed out waiting for web page to be ready";
                str3 = "USER_CANCELLED";
                str4 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
                objB2 = obj;
                identity3 = identity5;
                str8 = "Failure loading the Guest";
                str7 = ")";
                flowResult2 = (FlowResult) objB2;
                Stumper.i$default(identity3.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult2.getFlow() + " *****", null, null, 12, null);
                if (!(flowResult2 instanceof FlowResult.LoginSuccess) || Intrinsics.areEqual(flowResult2, FlowResult.ProfileSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.ReauthSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.RegisterSuccess.INSTANCE) || Intrinsics.areEqual(flowResult2, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                    telemetryEventKey6 = telemetryEventKey5;
                    identity3.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey6);
                    guest = identity3.getSession$IdentitySDK_release().guest();
                    if (guest != null) {
                        guestExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release != null) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, null, false, null, 62, null);
                        aPIResult = new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess), null);
                    } else {
                        if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                            str20 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                            str20 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                            str20 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                            str20 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        }
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey6, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str7, false, null, 48, null);
                        telemetryEventKey6 = telemetryEventKey6;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str8));
                    }
                } else {
                    if (flowResult2 instanceof FlowResult.NewslettersSuccess) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey5, null, null, null, false, null, 62, null);
                        Object newsletters = ((FlowResult.NewslettersSuccess) flowResult2).getNewsletters();
                        if (newsletters == null) {
                            throw new NullPointerException(str4);
                        }
                        aPIResult = new APIResult((GuestResult) newsletters, null);
                    } else if (flowResult2 instanceof FlowResult.UserCancelled) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, str3));
                    } else if (flowResult2 instanceof FlowResult.Timeout) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, str2));
                    } else {
                        if (!(flowResult2 instanceof FlowResult.Error)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        FlowResult.Error error = (FlowResult.Error) flowResult2;
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey5, error.getCategory(), error.getCode(), error.getData(), false, null, 48, null);
                        telemetryEventKey6 = telemetryEventKey5;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error.getCode())));
                    }
                    telemetryEventKey6 = telemetryEventKey5;
                }
                if (aPIResult.getError() != null) {
                    identity4.getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.tokenKey(identity4.getIdentityConfig$IdentitySDK_release()), telemetryEventKey6);
                }
                return aPIResult;
            }
            if (i4 != 3) {
                if (i4 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                TelemetryEventKey telemetryEventKey9 = (TelemetryEventKey) c00702.L$8;
                Identity identity6 = (Identity) c00702.L$2;
                ResultKt.throwOnFailure(obj);
                str10 = " *****";
                str12 = "Timed out waiting for web page to be ready";
                identity = identity6;
                str11 = ")";
                objB = obj;
                telemetryEventKey = telemetryEventKey9;
                str8 = "Failure loading the Guest";
                str13 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
                str5 = "USER_CANCELLED";
                FlowResult flowResult4 = (FlowResult) objB;
                identity.recordPageResultAfterBiometricCredentials(flowResult4, telemetryEventKey);
                Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult4.getFlow() + str10, null, null, 12, null);
                if (!(flowResult4 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult4, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                    if (flowResult4 instanceof FlowResult.NewslettersSuccess) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
                        Object newsletters2 = ((FlowResult.NewslettersSuccess) flowResult4).getNewsletters();
                        if (newsletters2 != null) {
                            return new APIResult((GuestResult) newsletters2, null);
                        }
                        throw new NullPointerException(str13);
                    }
                    TelemetryEventKey telemetryEventKey10 = telemetryEventKey;
                    if (flowResult4 instanceof FlowResult.UserCancelled) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey10, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, str5));
                    }
                    if (flowResult4 instanceof FlowResult.Timeout) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey10, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, str12));
                    }
                    if (!(flowResult4 instanceof FlowResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    FlowResult.Error error2 = (FlowResult.Error) flowResult4;
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey10, error2.getCategory(), error2.getCode(), error2.getData(), false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error2.getCode())));
                }
                identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey);
                com.disney.id.android.core.guest.Guest guest3 = identity.getSession$IdentitySDK_release().guest();
                com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release3 = guest3 != null ? guest3.exposedCopy$IdentitySDK_release() : null;
                if (guestExposedCopy$IdentitySDK_release3 != null) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
                    return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release3, flowResult4 instanceof FlowResult.RegisterSuccess), null);
                }
                TelemetryEventKey telemetryEventKey11 = telemetryEventKey;
                if (flowResult4 instanceof FlowResult.ProfileSuccess) {
                    str18 = BridgeResult.PROFILE_FAILURE;
                } else if (flowResult4 instanceof FlowResult.ReauthSuccess) {
                    str18 = BridgeResult.REAUTH_FAILURE;
                } else if (flowResult4 instanceof FlowResult.RegisterSuccess) {
                    str18 = BridgeResult.REGISTER_FAILURE;
                } else {
                    str18 = flowResult4 instanceof FlowResult.EmailVerificationSuccess ? BridgeResult.EMAIL_VERIFICATION_FAILURE : BridgeResult.LOGIN_FAILURE;
                }
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey11, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str18 + str11, false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str8));
            }
            TelemetryEventKey telemetryEventKey12 = (TelemetryEventKey) c00702.L$8;
            Identity identity7 = (Identity) c00702.L$2;
            ResultKt.throwOnFailure(obj);
            telemetryEventKey3 = telemetryEventKey12;
            identity = identity7;
            str14 = ")";
            str9 = "Timed out waiting for web page to be ready";
            str6 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
            str8 = "Failure loading the Guest";
            objBeginUXProxyFlow = obj;
            str15 = "***** Inside handleFlowResult(). FlowResult.flow = ";
            str10 = " *****";
            str5 = "USER_CANCELLED";
            flowResult3 = (FlowResult) objBeginUXProxyFlow;
            Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str15 + flowResult3.getFlow() + str10, null, null, 12, null);
            if ((flowResult3 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult3, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                if (flowResult3 instanceof FlowResult.NewslettersSuccess) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, null, null, null, false, null, 62, null);
                    Object newsletters3 = ((FlowResult.NewslettersSuccess) flowResult3).getNewsletters();
                    if (newsletters3 != null) {
                        return new APIResult((GuestResult) newsletters3, null);
                    }
                    throw new NullPointerException(str6);
                }
                if (flowResult3 instanceof FlowResult.UserCancelled) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, str5));
                }
                if (flowResult3 instanceof FlowResult.Timeout) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, str9));
                }
                if (!(flowResult3 instanceof FlowResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                FlowResult.Error error3 = (FlowResult.Error) flowResult3;
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, error3.getCategory(), error3.getCode(), error3.getData(), false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error3.getCode())));
            }
            telemetryEventKey7 = telemetryEventKey3;
            identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey7);
            guest2 = identity.getSession$IdentitySDK_release().guest();
            if (guest2 != null) {
                guestExposedCopy$IdentitySDK_release2 = guest2.exposedCopy$IdentitySDK_release();
            } else {
                guestExposedCopy$IdentitySDK_release2 = null;
            }
            if (guestExposedCopy$IdentitySDK_release2 != null) {
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, null, null, null, false, null, 62, null);
                return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess), null);
            }
            if (flowResult3 instanceof FlowResult.ProfileSuccess) {
                str20 = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                str20 = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                str20 = BridgeResult.REGISTER_FAILURE;
            } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                str20 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
            }
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str14, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str8));
        }
        int i5 = c00702.I$1;
        int i6 = c00702.I$0;
        BiometricSignInRoute biometricSignInRoute2 = (BiometricSignInRoute) c00702.L$12;
        Gson gson2 = (Gson) c00702.L$11;
        IdentityOptions identityOptions11 = (IdentityOptions) c00702.L$10;
        Map map2 = (Map) c00702.L$9;
        TelemetryEventKey telemetryEventKey13 = (TelemetryEventKey) c00702.L$8;
        String str23 = (String) c00702.L$7;
        IdentityOptions identityOptions12 = (IdentityOptions) c00702.L$6;
        eventAction = (EventAction) c00702.L$5;
        IdentityPage identityPage3 = (IdentityPage) c00702.L$4;
        Context context7 = (Context) c00702.L$3;
        Identity identity8 = (Identity) c00702.L$2;
        identityOptions3 = (IdentityOptions) c00702.L$1;
        context3 = (Context) c00702.L$0;
        ResultKt.throwOnFailure(obj);
        telemetryEventKey2 = telemetryEventKey13;
        str2 = "Timed out waiting for web page to be ready";
        context4 = context7;
        identity2 = identity8;
        linkedHashMap = map2;
        gson = gson2;
        str19 = "Failure loading the Guest";
        identityOptions2 = identityOptions11;
        identityPage = identityPage3;
        str21 = ")";
        biometricSignInRouteFrom$default = biometricSignInRoute2;
        i2 = i6;
        identityOptions6 = identityOptions12;
        str4 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
        objBypassAuthUI = obj;
        str = str23;
        str3 = "USER_CANCELLED";
        r12 = i5;
        BiometricBypassResult biometricBypassResult = (BiometricBypassResult) objBypassAuthUI;
        if (biometricBypassResult instanceof BiometricBypassResult.Authenticated) {
            Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "bypass(success)", null, null, 54, null);
            TelemetryEventKey telemetryEventKey14 = telemetryEventKey2;
            Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, "Successfully bypassed Auth UI with biometrics", null, null, 12, null);
            FlowResult.LoginSuccess loginSuccess = FlowResult.LoginSuccess.INSTANCE;
            Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + loginSuccess.getFlow() + " *****", null, null, 12, null);
            identity2.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey14);
            com.disney.id.android.core.guest.Guest guest4 = identity2.getSession$IdentitySDK_release().guest();
            com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release4 = guest4 != null ? guest4.exposedCopy$IdentitySDK_release() : null;
            if (guestExposedCopy$IdentitySDK_release4 != null) {
                Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey14, null, null, null, false, null, 62, null);
                return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release4, false), null);
            }
            Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey14, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + BridgeResult.LOGIN_FAILURE + str21, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str19));
        }
        Context context8 = context3;
        IdentityOptions identityOptions13 = identityOptions6;
        str7 = str21;
        str8 = str19;
        if (biometricBypassResult instanceof BiometricBypassResult.PromptPpu) {
            Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "bypass(prompt_ppu)", null, null, 54, null);
            Stumper.w$default(identity2.getStumper$IdentitySDK_release(), TAG, "Biometric bypass requires PPU, launching Auth UI", null, null, 12, null);
            IdentityOptions identityOptions14 = identityOptions2;
            identity2.launchIdentity(context4, IdentityPage.Ppu.INSTANCE, telemetryEventKey2, linkedHashMap, identityOptions14, ((BiometricBypassResult.PromptPpu) biometricBypassResult).getPpuResponseData());
            IdentityPage identityPage4 = identityPage;
            identity3 = identity2;
            TelemetryEventKey telemetryEventKey15 = telemetryEventKey2;
            c0 c0Var2 = flowResult;
            c00702.L$0 = SpillingKt.nullOutSpilledVariable(context8);
            c00702.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
            c00702.L$2 = identity3;
            c00702.L$3 = SpillingKt.nullOutSpilledVariable(context4);
            c00702.L$4 = SpillingKt.nullOutSpilledVariable(identityPage4);
            c00702.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
            c00702.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions13);
            c00702.L$7 = SpillingKt.nullOutSpilledVariable(str);
            c00702.L$8 = telemetryEventKey15;
            c00702.L$9 = SpillingKt.nullOutSpilledVariable(linkedHashMap);
            c00702.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions14);
            c00702.L$11 = SpillingKt.nullOutSpilledVariable(gson);
            c00702.L$12 = SpillingKt.nullOutSpilledVariable(biometricSignInRouteFrom$default);
            c00702.L$13 = SpillingKt.nullOutSpilledVariable(biometricBypassResult);
            c00702.L$14 = identity3;
            c00702.I$0 = i2;
            c00702.I$1 = r12 == true ? 1 : 0;
            c00702.label = 2;
            objB2 = k.B(c0Var2, c00702);
            if (objB2 != coroutine_suspended) {
                identity4 = identity3;
                telemetryEventKey5 = telemetryEventKey15;
                flowResult2 = (FlowResult) objB2;
                Stumper.i$default(identity3.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult2.getFlow() + " *****", null, null, 12, null);
                if (flowResult2 instanceof FlowResult.LoginSuccess) {
                    telemetryEventKey6 = telemetryEventKey5;
                    identity3.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey6);
                    guest = identity3.getSession$IdentitySDK_release().guest();
                    if (guest != null) {
                        guestExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release != null) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, null, false, null, 62, null);
                        aPIResult = new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess), null);
                    } else {
                        if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                            str20 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                            str20 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                            str20 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                            str20 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        }
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey6, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str7, false, null, 48, null);
                        telemetryEventKey6 = telemetryEventKey6;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str8));
                    }
                } else {
                    telemetryEventKey6 = telemetryEventKey5;
                    identity3.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey6);
                    guest = identity3.getSession$IdentitySDK_release().guest();
                    if (guest != null) {
                        guestExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release != null) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, null, false, null, 62, null);
                        aPIResult = new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess), null);
                    } else {
                        if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                            str20 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                            str20 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                            str20 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                            str20 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        }
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey6, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str7, false, null, 48, null);
                        telemetryEventKey6 = telemetryEventKey6;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str8));
                    }
                }
                if (aPIResult.getError() != null) {
                    identity4.getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.tokenKey(identity4.getIdentityConfig$IdentitySDK_release()), telemetryEventKey6);
                }
                return aPIResult;
            }
        } else {
            IdentityPage identityPage5 = identityPage;
            biometricSignInRoute = biometricSignInRouteFrom$default;
            IdentityOptions identityOptions15 = identityOptions2;
            String str24 = str3;
            String str25 = str4;
            str9 = str2;
            TelemetryEventKey telemetryEventKey16 = telemetryEventKey2;
            if (biometricBypassResult instanceof BiometricBypassResult.PageSignIn) {
                telemetryEventKey4 = telemetryEventKey16;
                Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, "bypass(pageSignIn)", null, null, 54, null);
                Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, "Biometric authentication passed, launching Auth UI to sign in", null, null, 12, null);
            } else {
                telemetryEventKey4 = telemetryEventKey16;
                if (!(biometricBypassResult instanceof BiometricBypassResult.PromptStandardUI)) {
                    throw new NoWhenBranchMatchedException();
                }
                Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, "bypass(failed)", null, null, 54, null);
                Stumper.w$default(identity2.getStumper$IdentitySDK_release(), TAG, "Biometric bypass failed, launching Auth UI", null, null, 12, null);
            }
            context5 = context8;
            str6 = str25;
            i = i2;
            str5 = str24;
            identityOptions4 = identityOptions15;
            identity = identity2;
            context2 = context4;
            telemetryEventKey = telemetryEventKey4;
            identityOptions5 = identityOptions13;
            identityPage2 = identityPage5;
            r11 = r12;
            map = linkedHashMap;
            str10 = " *****";
            if (identity.shouldUseUXProxy(null, telemetryEventKey)) {
                if (identityOptions4 != null) {
                    platform = null;
                } else {
                    platform = null;
                }
                if (platform == null) {
                    if (identityOptions4 != null) {
                        suppressCreateAccount$IdentitySDK_release = identityOptions4.getSuppressCreateAccount$IdentitySDK_release();
                    } else {
                        suppressCreateAccount$IdentitySDK_release = null;
                    }
                    str16 = C4Constants.LogDomain.DEFAULT;
                    if (suppressCreateAccount$IdentitySDK_release == null) {
                        str17 = "suppressCreateAccount and ";
                    } else {
                        str17 = C4Constants.LogDomain.DEFAULT;
                    }
                    String str26 = str17 + "platform is required in DisplayOptions for launch calls";
                    Telemetry telemetry$IdentitySDK_release3 = identity.getTelemetry$IdentitySDK_release();
                    identityOptions8 = identityOptions4;
                    TelemetryErrorCategory telemetryErrorCategory2 = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                    TelemetryErrorCode telemetryErrorCode2 = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                    if (identityOptions8 != null) {
                        suppressCreateAccount$IdentitySDK_release2 = identityOptions8.getSuppressCreateAccount$IdentitySDK_release();
                    } else {
                        suppressCreateAccount$IdentitySDK_release2 = null;
                    }
                    if (suppressCreateAccount$IdentitySDK_release2 == null) {
                        str16 = ",suppressCreateAccount";
                    }
                    Telemetry.finishEvent$default(telemetry$IdentitySDK_release3, telemetryEventKey, telemetryErrorCategory2, telemetryErrorCode2, "missing(platform" + str16 + str7, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str26), 1, null);
                }
                identityOptions7 = identityOptions4;
                if (identityOptions7.getSuppressCreateAccount$IdentitySDK_release() == null) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, null);
                }
                LaunchDSLFlow dslFlowType2 = identityPage2.getDslFlowType();
                c00702.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                c00702.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                c00702.L$2 = identity;
                c00702.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                c00702.L$4 = SpillingKt.nullOutSpilledVariable(identityPage2);
                c00702.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                c00702.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions5);
                c00702.L$7 = SpillingKt.nullOutSpilledVariable(str);
                c00702.L$8 = telemetryEventKey;
                c00702.L$9 = SpillingKt.nullOutSpilledVariable(map);
                c00702.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions7);
                c00702.L$11 = SpillingKt.nullOutSpilledVariable(gson);
                c00702.L$12 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute);
                c00702.I$0 = i;
                c00702.I$1 = r11;
                c00702.label = 3;
                str14 = str7;
                str15 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                objBeginUXProxyFlow = identity.beginUXProxyFlow(dslFlowType2, telemetryEventKey, identityOptions7, null, c00702);
                if (objBeginUXProxyFlow != coroutine_suspended) {
                    telemetryEventKey3 = telemetryEventKey;
                    flowResult3 = (FlowResult) objBeginUXProxyFlow;
                    Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str15 + flowResult3.getFlow() + str10, null, null, 12, null);
                    if (flowResult3 instanceof FlowResult.LoginSuccess) {
                    }
                    telemetryEventKey7 = telemetryEventKey3;
                    identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey7);
                    guest2 = identity.getSession$IdentitySDK_release().guest();
                    if (guest2 != null) {
                        guestExposedCopy$IdentitySDK_release2 = guest2.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release2 = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release2 != null) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, null, null, null, false, null, 62, null);
                        return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess), null);
                    }
                    if (flowResult3 instanceof FlowResult.ProfileSuccess) {
                        str20 = BridgeResult.PROFILE_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                        str20 = BridgeResult.REAUTH_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                        str20 = BridgeResult.REGISTER_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                        str20 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                    }
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str14, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str8));
                }
            } else {
                Context context9 = context5;
                str11 = str7;
                str12 = str9;
                str13 = str6;
                launchIdentity$default(identity, context2, identityPage2, telemetryEventKey, map, identityOptions4, null, 32, null);
                IdentityOptions identityOptions16 = identityOptions5;
                c0 c0Var3 = flowResult;
                c00702.L$0 = SpillingKt.nullOutSpilledVariable(context9);
                c00702.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                c00702.L$2 = identity;
                c00702.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                c00702.L$4 = SpillingKt.nullOutSpilledVariable(identityPage2);
                c00702.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                c00702.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions16);
                c00702.L$7 = SpillingKt.nullOutSpilledVariable(str);
                c00702.L$8 = telemetryEventKey;
                c00702.L$9 = SpillingKt.nullOutSpilledVariable(map);
                c00702.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions4);
                c00702.L$11 = SpillingKt.nullOutSpilledVariable(gson);
                c00702.L$12 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute);
                c00702.I$0 = i;
                c00702.I$1 = r11;
                c00702.label = 4;
                objB = k.B(c0Var3, c00702);
            }
        }
        return coroutine_suspended;
    }

    @Nullable
    public final Object logout(@Nullable IdentityOptions identityOptions, @NotNull Continuation<? super Unit> continuation) {
        IdentityOptions defaultOptions = getDefaultOptions();
        IdentityOptions identityOptionsMerge$IdentitySDK_release = defaultOptions != null ? defaultOptions.merge$IdentitySDK_release(identityOptions) : null;
        IdentityOptions identityOptions2 = identityOptionsMerge$IdentitySDK_release == null ? identityOptions : identityOptionsMerge$IdentitySDK_release;
        LogoutReason logoutReason = LogoutReason.USER_INITIATED;
        LogoutSource logoutSource = LogoutSource.PUBLIC_API;
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_LOGOUT, LogoutTelemetryKt.logoutInfo(logoutReason, logoutSource), null, null, false, null, identityOptions2, 121, null);
        com.disney.id.android.session.Session.logout$default(getSession$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, logoutReason, logoutSource, 2, null);
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, null, false, null, 62, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.disney.id.android.TokenProvider
    @Nullable
    public Object refreshToken(@NotNull Continuation<? super SIResult<com.disney.id.android.model.Token>> continuation) throws NoWhenBranchMatchedException {
        C00711 c00711;
        TelemetryEventKey telemetryEventKey;
        SIResult sIResult;
        TelemetryEventKey telemetryEventKey2;
        SIResult sIResult2;
        TelemetryEventKey telemetryEventKey3;
        if (continuation instanceof C00711) {
            c00711 = (C00711) continuation;
            int i = c00711.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00711.label = i - Integer.MIN_VALUE;
            } else {
                c00711 = new C00711(continuation);
            }
        } else {
            c00711 = new C00711(continuation);
        }
        Object obj = c00711.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00711.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.TOKEN_PROVIDER_REFRESH_TOKEN, null, null, null, false, null, null, 253, null);
            IdentityTokenProvider tokenProvider$IdentitySDK_release = getTokenProvider$IdentitySDK_release();
            c00711.L$0 = telemetryEventKeyStartEvent$default;
            c00711.label = 1;
            Object objRefreshToken$IdentitySDK_release = tokenProvider$IdentitySDK_release.refreshToken$IdentitySDK_release(telemetryEventKeyStartEvent$default, c00711);
            if (objRefreshToken$IdentitySDK_release != coroutine_suspended) {
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                obj = objRefreshToken$IdentitySDK_release;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            telemetryEventKey = (TelemetryEventKey) c00711.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sIResult2 = (SIResult) c00711.L$1;
            telemetryEventKey3 = (TelemetryEventKey) c00711.L$0;
            ResultKt.throwOnFailure(obj);
        }
        sIResult = sIResult2;
        telemetryEventKey2 = telemetryEventKey3;
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
        return sIResult;
        sIResult = (SIResult) obj;
        if ((sIResult instanceof SIResult.Success) && _state.getValue() == IdentityState.DEGRADED) {
            c00711.L$0 = telemetryEventKey;
            c00711.L$1 = sIResult;
            c00711.label = 2;
            if (attemptRecovery$IdentitySDK_release(telemetryEventKey, c00711) != coroutine_suspended) {
                sIResult2 = sIResult;
                telemetryEventKey3 = telemetryEventKey;
                sIResult = sIResult2;
                telemetryEventKey2 = telemetryEventKey3;
            }
            return coroutine_suspended;
        }
        telemetryEventKey2 = telemetryEventKey;
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
        return sIResult;
    }

    @Override // com.disney.id.android.TokenProvider
    @Nullable
    public Object resetGrant(@NotNull Continuation<? super SIResult<Unit>> continuation) {
        return getTokenProvider$IdentitySDK_release().resetGrant(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.disney.id.android.TokenProvider
    @Nullable
    public Object setAuthenticatedToken(@Nullable com.disney.id.android.model.Token token, @NotNull Continuation<? super SIResult<Unit>> continuation) {
        C00721 c00721;
        com.disney.id.android.model.Token token2;
        TelemetryEventKey telemetryEventKey;
        SIResult sIResult;
        SIResult sIResult2;
        if (continuation instanceof C00721) {
            c00721 = (C00721) continuation;
            int i = c00721.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00721.label = i - Integer.MIN_VALUE;
            } else {
                c00721 = new C00721(continuation);
            }
        } else {
            c00721 = new C00721(continuation);
        }
        Object obj = c00721.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00721.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.TOKEN_PROVIDER_SET_AUTHENTICATED_TOKEN, null, null, null, false, null, null, 253, null);
            IdentityTokenProvider tokenProvider$IdentitySDK_release = getTokenProvider$IdentitySDK_release();
            c00721.L$0 = SpillingKt.nullOutSpilledVariable(token);
            c00721.L$1 = telemetryEventKeyStartEvent$default;
            c00721.label = 1;
            token2 = token;
            Object authenticatedToken$IdentitySDK_release = tokenProvider$IdentitySDK_release.setAuthenticatedToken$IdentitySDK_release(token2, telemetryEventKeyStartEvent$default, c00721);
            if (authenticatedToken$IdentitySDK_release != coroutine_suspended) {
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                obj = authenticatedToken$IdentitySDK_release;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            telemetryEventKey = (TelemetryEventKey) c00721.L$1;
            token2 = (com.disney.id.android.model.Token) c00721.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sIResult2 = (SIResult) c00721.L$2;
            telemetryEventKey = (TelemetryEventKey) c00721.L$1;
            ResultKt.throwOnFailure(obj);
        }
        sIResult = sIResult2;
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
        return sIResult;
        sIResult = (SIResult) obj;
        if ((sIResult instanceof SIResult.Success) && _state.getValue() == IdentityState.DEGRADED) {
            c00721.L$0 = SpillingKt.nullOutSpilledVariable(token2);
            c00721.L$1 = telemetryEventKey;
            c00721.L$2 = sIResult;
            c00721.label = 2;
            if (attemptRecovery$IdentitySDK_release(telemetryEventKey, c00721) != coroutine_suspended) {
                sIResult2 = sIResult;
                sIResult = sIResult2;
            }
            return coroutine_suspended;
        }
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
        return sIResult;
    }

    public final void setBiometrics$IdentitySDK_release(@NotNull com.disney.id.android.core.biometrics.BiometricSupport biometricSupport) {
        Intrinsics.checkNotNullParameter(biometricSupport, "<set-?>");
        this.biometrics = biometricSupport;
    }

    public final void setDefaultOptions(@Nullable IdentityOptions identityOptions) {
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "defaultOptions: " + identityOptions, LogCategory.DEFAULT, null, 8, null);
        Telemetry telemetry$IdentitySDK_release = getTelemetry$IdentitySDK_release();
        EventAction eventAction = EventAction.API_SET_DEFAULT_OPTIONS;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("isNull(%s)", Arrays.copyOf(new Object[]{identityOptions != null ? UXProxyConstants.FlowControl.FALSE_VALUE : UXProxyConstants.FlowControl.TRUE_VALUE}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Telemetry.startEvent$default(telemetry$IdentitySDK_release, null, eventAction, str, null, null, true, null, null, 217, null);
        this._defaultOptions.set(identityOptions);
    }

    public final void setDefaultScope$IdentitySDK_release(@NotNull p0 p0Var) {
        Intrinsics.checkNotNullParameter(p0Var, "<set-?>");
        this.defaultScope = p0Var;
    }

    @Override // com.disney.id.android.TokenProvider
    @Nullable
    public Object setDevice(@Nullable Grant grant, @Nullable com.disney.id.android.model.Token token, @NotNull Continuation<? super SIResult<Unit>> continuation) {
        return getTokenProvider$IdentitySDK_release().setDevice(grant, token);
    }

    public final void setDeviceHolder$IdentitySDK_release(@NotNull RegisteredDeviceHolder registeredDeviceHolder) {
        Intrinsics.checkNotNullParameter(registeredDeviceHolder, "<set-?>");
        this.deviceHolder = registeredDeviceHolder;
    }

    public final void setDslProvider$IdentitySDK_release(@NotNull DSLProvider dSLProvider) {
        Intrinsics.checkNotNullParameter(dSLProvider, "<set-?>");
        this.dslProvider = dSLProvider;
    }

    @Nullable
    public final Object setEditableProfileFields(@NotNull List<EditableProfileField> list, @Nullable IdentityOptions identityOptions, @NotNull Continuation<? super APIResult<com.disney.id.android.core.guest.Guest>> continuation) {
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "setEditableProfileFields", LogCategory.GUEST, null, 8, null);
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_SET_EDITABLE_PROFILE_FIELDS, null, null, null, false, null, identityOptions, 125, null);
        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, "inputform(fields)", null, null, 54, null);
        List<EditableProfileField> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (EditableProfileField editableProfileField : list2) {
            Pair pair = TuplesKt.to(editableProfileField.getKey(), editableProfileField.getValue());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return setEditableProfileFieldsInternal(linkedHashMap, identityOptions, telemetryEventKeyStartEvent$default, continuation);
    }

    public final void setIdentityConfig$IdentitySDK_release(@NotNull IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<set-?>");
        this.identityConfig = identityConfig;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0221  */
    /* JADX WARN: Code duplicated, block: B:60:0x0248  */
    /* JADX WARN: Code duplicated, block: B:62:0x024e  */
    /* JADX WARN: Code duplicated, block: B:64:0x026c  */
    /* JADX WARN: Code duplicated, block: B:74:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:76:0x0309  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Nullable
    public final Object setInlineNewsletters(@NotNull InlineNewsletterDetail inlineNewsletterDetail, @Nullable IdentityOptions identityOptions, @NotNull Continuation<? super APIResult<com.disney.id.android.core.guest.Guest>> continuation) {
        C00741 c00741;
        TelemetryEventKey telemetryEventKey;
        String etag;
        TelemetryEventKey telemetryEventKey2;
        com.disney.id.android.core.guest.Profile profile;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        ServiceGuestResult serviceGuestResult;
        InternalSDKError error;
        com.disney.id.android.core.guest.Guest guest;
        InternalSDKError error2;
        if (continuation instanceof C00741) {
            c00741 = (C00741) continuation;
            int i = c00741.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00741.label = i - Integer.MIN_VALUE;
            } else {
                c00741 = new C00741(continuation);
            }
        } else {
            c00741 = new C00741(continuation);
        }
        Object objUpdateMarketing = c00741.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00741.label;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                TelemetryEventKey telemetryEventKey3 = (TelemetryEventKey) c00741.L$3;
                ResultKt.throwOnFailure(objUpdateMarketing);
                telemetryEventKey = telemetryEventKey3;
                error2 = ((MarketingResult) objUpdateMarketing).getError();
                if (error2 != null) {
                    Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, GraphErrorCodeKt.toApiTelemetryCategory(error2, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR), GraphErrorCodeKt.toApiTelemetryCode(error2, TelemetryErrorCode.ERROR_CODE_WRITE_ERROR), null, false, null, 56, null);
                    return new APIResult(null, InternalSDKErrorKt.toIdentitySDKError(error2));
                }
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
                return new APIResult(null, null, 2, null);
            }
            TelemetryEventKey telemetryEventKey4 = (TelemetryEventKey) c00741.L$3;
            ResultKt.throwOnFailure(objUpdateMarketing);
            telemetryEventKey2 = telemetryEventKey4;
            serviceGuestResult = (ServiceGuestResult) objUpdateMarketing;
            error = serviceGuestResult.getError();
            if (error != null) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, GraphErrorCodeKt.toApiTelemetryCategory(error, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR), GraphErrorCodeKt.toApiTelemetryCode(error, TelemetryErrorCode.ERROR_CODE_WRITE_ERROR), null, false, null, 56, null);
                return new APIResult(null, InternalSDKErrorKt.toIdentitySDKError(error));
            }
            guest = serviceGuestResult.getGuest();
            if (guest != null) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
                return new APIResult(guest.exposedCopy$IdentitySDK_release(), null, 2, null);
            }
            IdentitySDKError identitySDKErrorCreateAndLogMissingGuestError = createAndLogMissingGuestError(telemetryEventKey2);
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
            return new APIResult(null, identitySDKErrorCreateAndLogMissingGuestError);
        }
        ResultKt.throwOnFailure(objUpdateMarketing);
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "setInlineNewsletters", null, null, 12, null);
        IdentityOptions defaultOptions = getDefaultOptions();
        IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_SET_INLINE_NEWSLETTERS, null, null, null, false, null, identityOptions2, 125, null);
        IdentityOptions identityOptions3 = identityOptions2;
        String email = inlineNewsletterDetail.getEmail();
        if (email == null || StringsKt.isBlank(email)) {
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "newsletter details email was missing", null, null, 12, null);
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_EMAIL, "missing(email)", false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_EMAIL, "missing(email)"));
        }
        String detectedCountry = getSiteConfigHolder$IdentitySDK_release().getDetectedCountry();
        if (detectedCountry == null) {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Missing detected country in setInlineNewsletters", null, null, 12, null);
            detectedCountry = "US";
        }
        if (!Intrinsics.areEqual(detectedCountry, Locale.US.getCountry())) {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Country was not US in getInlineNewsletters", null, null, 12, null);
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_LOCATION, "country(" + detectedCountry + ")", false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_LOCATION, "country(" + detectedCountry + ")"));
        }
        if (getSession$IdentitySDK_release().isLoggedIn()) {
            com.disney.id.android.core.guest.Guest guest2 = getSession$IdentitySDK_release().guest();
            String email2 = (guest2 == null || (profile = guest2.getProfile()) == null) ? null : profile.getEmail();
            com.disney.id.android.core.guest.Guest guest3 = getSession$IdentitySDK_release().guest();
            if (guest3 == null || (etag = guest3.getEtag()) == null) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "error(eTagNotFound)", false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_VALUE, "eTag not found"));
            }
            if (!StringsKt.equals(inlineNewsletterDetail.getEmail(), email2, true)) {
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Email mismatch", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_EMAIL_MISMATCH, "email(mismatch)", false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.EMAIL_MISMATCH, "Email: " + inlineNewsletterDetail.getEmail() + " does not match guest email: " + email2));
            }
            UpdateGuestRequest guestUpdateBody = getGuestUpdateBody(inlineNewsletterDetail, etag, identityOptions3);
            com.disney.id.android.session.Session session$IdentitySDK_release = getSession$IdentitySDK_release();
            c00741.L$0 = SpillingKt.nullOutSpilledVariable(inlineNewsletterDetail);
            c00741.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c00741.L$2 = SpillingKt.nullOutSpilledVariable(identityOptions3);
            c00741.L$3 = telemetryEventKeyStartEvent$default;
            c00741.L$4 = SpillingKt.nullOutSpilledVariable(detectedCountry);
            c00741.L$5 = SpillingKt.nullOutSpilledVariable(email2);
            c00741.L$6 = SpillingKt.nullOutSpilledVariable(etag);
            c00741.L$7 = SpillingKt.nullOutSpilledVariable(guestUpdateBody);
            c00741.label = 1;
            objUpdateMarketing = session$IdentitySDK_release.updateGuest(guestUpdateBody, identityOptions3, telemetryEventKeyStartEvent$default, c00741);
            if (objUpdateMarketing != coroutine_suspended) {
                telemetryEventKey2 = telemetryEventKeyStartEvent$default;
                serviceGuestResult = (ServiceGuestResult) objUpdateMarketing;
                error = serviceGuestResult.getError();
                if (error != null) {
                    Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, GraphErrorCodeKt.toApiTelemetryCategory(error, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR), GraphErrorCodeKt.toApiTelemetryCode(error, TelemetryErrorCode.ERROR_CODE_WRITE_ERROR), null, false, null, 56, null);
                    return new APIResult(null, InternalSDKErrorKt.toIdentitySDKError(error));
                }
                guest = serviceGuestResult.getGuest();
                if (guest != null) {
                    Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
                    return new APIResult(guest.exposedCopy$IdentitySDK_release(), null, 2, null);
                }
                IdentitySDKError identitySDKErrorCreateAndLogMissingGuestError2 = createAndLogMissingGuestError(telemetryEventKey2);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
                return new APIResult(null, identitySDKErrorCreateAndLogMissingGuestError2);
            }
        } else {
            com.disney.id.android.session.Session session$IdentitySDK_release2 = getSession$IdentitySDK_release();
            c00741.L$0 = SpillingKt.nullOutSpilledVariable(inlineNewsletterDetail);
            c00741.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c00741.L$2 = SpillingKt.nullOutSpilledVariable(identityOptions3);
            c00741.L$3 = telemetryEventKeyStartEvent$default;
            c00741.L$4 = SpillingKt.nullOutSpilledVariable(detectedCountry);
            c00741.label = 2;
            objUpdateMarketing = session$IdentitySDK_release2.updateMarketing(inlineNewsletterDetail, identityOptions3, telemetryEventKeyStartEvent$default, c00741);
            if (objUpdateMarketing != coroutine_suspended) {
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                error2 = ((MarketingResult) objUpdateMarketing).getError();
                if (error2 != null) {
                    Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, GraphErrorCodeKt.toApiTelemetryCategory(error2, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR), GraphErrorCodeKt.toApiTelemetryCode(error2, TelemetryErrorCode.ERROR_CODE_WRITE_ERROR), null, false, null, 56, null);
                    return new APIResult(null, InternalSDKErrorKt.toIdentitySDKError(error2));
                }
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
                return new APIResult(null, null, 2, null);
            }
        }
        return coroutine_suspended;
    }

    public final void setMigrationHandler$IdentitySDK_release(@NotNull com.disney.id.android.core.migration.MigrationHandler migrationHandler) {
        Intrinsics.checkNotNullParameter(migrationHandler, "<set-?>");
        this.migrationHandler = migrationHandler;
    }

    public final void setOidcHandler$IdentitySDK_release(@NotNull OIDCHandler oIDCHandler) {
        Intrinsics.checkNotNullParameter(oIDCHandler, "<set-?>");
        this.oidcHandler = oIDCHandler;
    }

    public final void setRecaptchaProvider$IdentitySDK_release(@NotNull RecaptchaProvider recaptchaProvider) {
        Intrinsics.checkNotNullParameter(recaptchaProvider, "<set-?>");
        this.recaptchaProvider = recaptchaProvider;
    }

    public final void setRecoveryHandlerLazy$IdentitySDK_release(@NotNull im0.a<RecoveryHandler> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.recoveryHandlerLazy = aVar;
    }

    public final void setSecureStorage$IdentitySDK_release(@NotNull LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.secureStorage = localStorage;
    }

    public final void setServerTimeHolder$IdentitySDK_release(@NotNull ServerTimeHolder serverTimeHolder) {
        Intrinsics.checkNotNullParameter(serverTimeHolder, "<set-?>");
        this.serverTimeHolder = serverTimeHolder;
    }

    public final void setSession$IdentitySDK_release(@NotNull com.disney.id.android.session.Session session) {
        Intrinsics.checkNotNullParameter(session, "<set-?>");
        this.session = session;
    }

    public final void setSessionProviderHolder$IdentitySDK_release(@NotNull SessionProviderHolder sessionProviderHolder) {
        Intrinsics.checkNotNullParameter(sessionProviderHolder, "<set-?>");
        this.sessionProviderHolder = sessionProviderHolder;
    }

    public final void setSiteConfigController$IdentitySDK_release(@NotNull SiteConfigController siteConfigController) {
        Intrinsics.checkNotNullParameter(siteConfigController, "<set-?>");
        this.siteConfigController = siteConfigController;
    }

    public final void setSiteConfigHolder$IdentitySDK_release(@NotNull SiteConfigHolder siteConfigHolder) {
        Intrinsics.checkNotNullParameter(siteConfigHolder, "<set-?>");
        this.siteConfigHolder = siteConfigHolder;
    }

    public final void setStumper$IdentitySDK_release(@NotNull Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    public final void setSwid$IdentitySDK_release(@NotNull com.disney.id.android.core.swid.SWID swid) {
        Intrinsics.checkNotNullParameter(swid, "<set-?>");
        this.swid = swid;
    }

    public final void setTelemetry$IdentitySDK_release(@NotNull Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(telemetry, "<set-?>");
        this.telemetry = telemetry;
    }

    public final void setTelemetryHolder$IdentitySDK_release(@NotNull TelemetryHolder telemetryHolder) {
        Intrinsics.checkNotNullParameter(telemetryHolder, "<set-?>");
        this.telemetryHolder = telemetryHolder;
    }

    public final void setTokenHolder$IdentitySDK_release(@NotNull TokenHolder tokenHolder) {
        Intrinsics.checkNotNullParameter(tokenHolder, "<set-?>");
        this.tokenHolder = tokenHolder;
    }

    public final void setTokenProvider$IdentitySDK_release(@NotNull IdentityTokenProvider identityTokenProvider) {
        Intrinsics.checkNotNullParameter(identityTokenProvider, "<set-?>");
        this.tokenProvider = identityTokenProvider;
    }

    public final void setUnsecureStorage$IdentitySDK_release(@NotNull LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.unsecureStorage = localStorage;
    }

    private Identity(DIComponent dIComponent) {
        dIComponent.inject(this);
        this._defaultOptions = new AtomicReference<>(null);
        this.activeFlowControl = new AtomicReference<>(null);
    }

    public static /* synthetic */ Object setEditableProfileFields$default(Identity identity, Map map, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        return identity.setEditableProfileFields((Map<String, ? extends Object>) map, identityOptions, (Continuation<? super APIResult<com.disney.id.android.core.guest.Guest>>) continuation);
    }

    @JvmOverloads
    @Nullable
    public final Object getToken(@NotNull Continuation<? super APIResult<com.disney.id.android.core.token.Token>> continuation) {
        return getToken$default(this, null, false, continuation, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object generateMagicLink$default(Identity identity, MagicLinkReason magicLinkReason, List list, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i & 4) != 0) {
            identityOptions = null;
        }
        return identity.generateMagicLink(magicLinkReason, (List<MagicLinkClaim>) list, identityOptions, (Continuation<? super APIResult<MagicLink>>) continuation);
    }

    public static /* synthetic */ Object setEditableProfileFields$default(Identity identity, String str, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        return identity.setEditableProfileFields(str, identityOptions, (Continuation<? super APIResult<com.disney.id.android.core.guest.Guest>>) continuation);
    }

    @JvmOverloads
    @Nullable
    public final Object getToken(@Nullable IdentityOptions identityOptions, boolean z, @NotNull Continuation<? super APIResult<com.disney.id.android.core.token.Token>> continuation) {
        if (getSessionProviderHolder$IdentitySDK_release().get() != null) {
            return streamingInterfaceGetToken(identityOptions, z, continuation);
        }
        return identityGetToken(identityOptions, z, continuation);
    }

    @Nullable
    public final Object setEditableProfileFields(@NotNull Map<String, ? extends Object> map, @Nullable IdentityOptions identityOptions, @NotNull Continuation<? super APIResult<com.disney.id.android.core.guest.Guest>> continuation) {
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "setEditableProfileFields", LogCategory.GUEST, null, 8, null);
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_SET_EDITABLE_PROFILE_FIELDS, null, null, null, false, null, identityOptions, 125, null);
        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, "inputform(map)", null, null, 54, null);
        return setEditableProfileFieldsInternal(map, identityOptions, telemetryEventKeyStartEvent$default, continuation);
    }

    @Nullable
    public final Object setEditableProfileFields(@NotNull String str, @Nullable IdentityOptions identityOptions, @NotNull Continuation<? super APIResult<com.disney.id.android.core.guest.Guest>> continuation) {
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "setEditableProfileFields", LogCategory.GUEST, null, 8, null);
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_SET_EDITABLE_PROFILE_FIELDS, null, null, null, false, null, identityOptions, 125, null);
        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, "inputform(json)", null, null, 54, null);
        Map<String, Object> editableProfileFieldsJson = parseEditableProfileFieldsJson(str);
        if (editableProfileFieldsJson == null) {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "setEditableProfileFields failed - Invalid JSON", null, null, 12, null);
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "error(invalidJson)", false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_JSON, "Unable to parse fields JSON"));
        }
        return setEditableProfileFieldsInternal(editableProfileFieldsJson, identityOptions, telemetryEventKeyStartEvent$default, continuation);
    }

    @Nullable
    public final Object generateMagicLink(@NotNull MagicLinkReason magicLinkReason, @NotNull List<MagicLinkClaim> list, @Nullable IdentityOptions identityOptions, @NotNull Continuation<? super APIResult<MagicLink>> continuation) {
        return generateMagicLink(magicLinkReason.getRawValue(), list, identityOptions, continuation);
    }
}
