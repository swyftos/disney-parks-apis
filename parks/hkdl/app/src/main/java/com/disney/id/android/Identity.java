package com.disney.id.android;

import android.content.Context;
import android.content.Intent;
import com.disney.id.android.bridge.BridgeResult;
import com.disney.id.android.bridge.FlowResult;
import com.disney.id.android.bridge.IdentityBridgeKt;
import com.disney.id.android.core.biometrics.BiometricBypassResult;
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
import com.disney.id.android.dependencyinjection.DIComponent;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.error.IdentitySDKError;
import com.disney.id.android.error.IdentitySDKErrorCode;
import com.disney.id.android.error.InternalSDKError;
import com.disney.id.android.error.InternalSDKErrorKt;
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
import ln0.c0;
import ln0.d0;
import ln0.h0;
import ln0.j0;
import ln0.k;
import ln0.s0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000à\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 Æ\u00022\u00020\u0001:\u0002Æ\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ_\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\b2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00152\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aj\u0004\u0018\u0001`\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010 \u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b \u0010!JX\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000(\"\u0006\b\u0000\u0010\"\u0018\u00012\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\b\b\u0002\u0010'\u001a\u00020\u0016H\u0082H¢\u0006\u0004\b)\u0010*J%\u0010,\u001a\u00020+2\b\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b,\u0010-J2\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020.2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010&\u001a\u0004\u0018\u00010%H\u0082@¢\u0006\u0004\b1\u00102J\u001b\u00103\u001a\u00020+2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b3\u00104J%\u00108\u001a\u0004\u0018\u0001072\u0006\u00105\u001a\u00020\u00122\n\b\u0002\u00106\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b8\u00109J.\u0010;\u001a\b\u0012\u0004\u0012\u00028\u00000(\"\u0006\b\u0000\u0010\"\u0018\u00012\u0006\u0010:\u001a\u0002002\u0006\u00106\u001a\u00020\bH\u0082\b¢\u0006\u0004\b;\u0010<J,\u0010?\u001a\b\u0012\u0004\u0012\u00020>0(2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010=\u001a\u00020+H\u0082@¢\u0006\u0004\b?\u0010@J*\u0010A\u001a\b\u0012\u0004\u0012\u00020>0(2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010=\u001a\u00020+H\u0082@¢\u0006\u0004\bA\u0010@J2\u0010D\u001a\b\u0012\u0004\u0012\u00020C0(2\u0006\u0010B\u001a\u00020+2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0082@¢\u0006\u0004\bD\u0010EJ\u0019\u0010F\u001a\u0002072\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\bF\u0010GJ0\u0010I\u001a\b\u0012\u0004\u0012\u00020H0(2\u0006\u0010B\u001a\u00020+2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\bI\u0010JJ'\u0010M\u001a\u0012\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010L\u0018\u00010\u00152\u0006\u0010K\u001a\u00020\u0016H\u0002¢\u0006\u0004\bM\u0010NJ>\u0010P\u001a\b\u0012\u0004\u0012\u00020C0(2\u0014\u0010O\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010L0\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\bP\u0010QJ+\u0010W\u001a\u00020+2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020S0R2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020U0RH\u0002¢\u0006\u0004\bW\u0010XJ;\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0R2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020U0R2\u0006\u0010Y\u001a\u00020+2\u000e\u0010T\u001a\n\u0012\u0004\u0012\u00020S\u0018\u00010RH\u0002¢\u0006\u0004\b[\u0010\\J'\u0010^\u001a\u00020+2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020S0R2\b\u0010]\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b^\u0010_J)\u0010e\u001a\u00020d2\u0006\u0010a\u001a\u00020`2\u0006\u0010b\u001a\u00020\u00162\b\u0010c\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020+H\u0002¢\u0006\u0004\bg\u0010hJ\r\u0010i\u001a\u00020\u0016¢\u0006\u0004\bi\u0010jJ\r\u0010k\u001a\u00020+¢\u0006\u0004\bk\u0010hJ\u001c\u0010l\u001a\u00020\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0004\bl\u0010mJ6\u0010o\u001a\b\u0012\u0004\u0012\u00020n0(2\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%H\u0086@¢\u0006\u0004\bo\u0010pJ6\u0010q\u001a\b\u0012\u0004\u0012\u00020n0(2\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%H\u0086@¢\u0006\u0004\bq\u0010pJ2\u0010t\u001a\b\u0012\u0004\u0012\u00020s0(2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010r\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0004\bt\u0010uJ*\u0010v\u001a\b\u0012\u0004\u0012\u00020n0(2\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0004\bv\u0010wJ*\u0010x\u001a\b\u0012\u0004\u0012\u00020n0(2\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0004\bx\u0010wJ,\u0010y\u001a\b\u0012\u0004\u0012\u00020>0(2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010=\u001a\u00020+H\u0087@¢\u0006\u0004\by\u0010@J,\u0010z\u001a\b\u0012\u0004\u0012\u00020C0(2\b\b\u0002\u0010B\u001a\u00020+2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0004\bz\u0010{J,\u0010}\u001a\b\u0012\u0004\u0012\u00020|0(2\b\b\u0002\u0010B\u001a\u00020+2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0004\b}\u0010{J,\u0010~\u001a\b\u0012\u0004\u0012\u00020H0(2\b\b\u0002\u0010B\u001a\u00020+2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0004\b~\u0010{J3\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020C0(2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u007f0R2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J9\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020C0(2\u0012\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020L0\u00152\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0006\b\u0080\u0001\u0010\u0082\u0001J-\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020C0(2\u0006\u0010K\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0006\b\u0080\u0001\u0010\u0083\u0001J%\u0010\u0085\u0001\u001a\t\u0012\u0005\u0012\u00030\u0084\u00010(2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0005\b\u0085\u0001\u0010mJA\u0010\u008a\u0001\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010(2\u0007\u0010\u0086\u0001\u001a\u00020\u00162\u0010\b\u0002\u0010\u0088\u0001\u001a\t\u0012\u0005\u0012\u00030\u0087\u00010R2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001JB\u0010\u008a\u0001\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010(2\b\u0010\u0086\u0001\u001a\u00030\u008c\u00012\u0010\b\u0002\u0010\u0088\u0001\u001a\t\u0012\u0005\u0012\u00030\u0087\u00010R2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0006\b\u008a\u0001\u0010\u008d\u0001J.\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020`0(2\u0007\u0010\u008e\u0001\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0006\b\u008f\u0001\u0010\u0083\u0001J.\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00020C0(2\u0007\u0010\u0090\u0001\u001a\u00020`2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0086@¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001b\u0010\u0095\u0001\u001a\n\u0012\u0005\u0012\u00030\u0094\u00010\u0093\u0001H\u0096@¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u001b\u0010\u0098\u0001\u001a\n\u0012\u0005\u0012\u00030\u0097\u00010\u0093\u0001H\u0096@¢\u0006\u0006\b\u0098\u0001\u0010\u0096\u0001J\u001b\u0010\u0099\u0001\u001a\n\u0012\u0005\u0012\u00030\u0097\u00010\u0093\u0001H\u0096@¢\u0006\u0006\b\u0099\u0001\u0010\u0096\u0001J\u001a\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020\r0\u0093\u0001H\u0096@¢\u0006\u0006\b\u009a\u0001\u0010\u0096\u0001J2\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u00020\r0\u0093\u00012\n\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0094\u00012\n\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0097\u0001H\u0096@¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u001b\u0010\u009f\u0001\u001a\n\u0012\u0005\u0012\u00030\u0097\u00010\u0093\u0001H\u0096@¢\u0006\u0006\b\u009f\u0001\u0010\u0096\u0001J&\u0010 \u0001\u001a\t\u0012\u0004\u0012\u00020\r0\u0093\u00012\n\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0097\u0001H\u0096@¢\u0006\u0006\b \u0001\u0010¡\u0001J\u001f\u0010¤\u0001\u001a\u00020+2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\bH\u0080@¢\u0006\u0006\b¢\u0001\u0010£\u0001R*\u0010¦\u0001\u001a\u00030¥\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R*\u0010\u00ad\u0001\u001a\u00030¬\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R*\u0010´\u0001\u001a\u00030³\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R*\u0010»\u0001\u001a\u00030º\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b»\u0001\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001\"\u0006\b¿\u0001\u0010À\u0001R*\u0010Â\u0001\u001a\u00030Á\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001R)\u0010È\u0001\u001a\u00020\u00068\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÈ\u0001\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R*\u0010Ï\u0001\u001a\u00030Î\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÏ\u0001\u0010Ð\u0001\u001a\u0006\bÑ\u0001\u0010Ò\u0001\"\u0006\bÓ\u0001\u0010Ô\u0001R*\u0010Ö\u0001\u001a\u00030Õ\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÖ\u0001\u0010×\u0001\u001a\u0006\bØ\u0001\u0010Ù\u0001\"\u0006\bÚ\u0001\u0010Û\u0001R*\u0010Ý\u0001\u001a\u00030Ü\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÝ\u0001\u0010Þ\u0001\u001a\u0006\bß\u0001\u0010à\u0001\"\u0006\bá\u0001\u0010â\u0001R*\u0010ä\u0001\u001a\u00030ã\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bä\u0001\u0010å\u0001\u001a\u0006\bæ\u0001\u0010ç\u0001\"\u0006\bè\u0001\u0010é\u0001R*\u0010ë\u0001\u001a\u00030ê\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bë\u0001\u0010ì\u0001\u001a\u0006\bí\u0001\u0010î\u0001\"\u0006\bï\u0001\u0010ð\u0001R*\u0010ò\u0001\u001a\u00030ñ\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bò\u0001\u0010ó\u0001\u001a\u0006\bô\u0001\u0010õ\u0001\"\u0006\bö\u0001\u0010÷\u0001R1\u0010ù\u0001\u001a\u00030ø\u00018\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\bù\u0001\u0010ú\u0001\u0012\u0005\bÿ\u0001\u0010\u000f\u001a\u0006\bû\u0001\u0010ü\u0001\"\u0006\bý\u0001\u0010þ\u0001R1\u0010\u0080\u0002\u001a\u00030ø\u00018\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\b\u0080\u0002\u0010ú\u0001\u0012\u0005\b\u0083\u0002\u0010\u000f\u001a\u0006\b\u0081\u0002\u0010ü\u0001\"\u0006\b\u0082\u0002\u0010þ\u0001R*\u0010\u0085\u0002\u001a\u00030\u0084\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0085\u0002\u0010\u0086\u0002\u001a\u0006\b\u0087\u0002\u0010\u0088\u0002\"\u0006\b\u0089\u0002\u0010\u008a\u0002R*\u0010\u008c\u0002\u001a\u00030\u008b\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u008c\u0002\u0010\u008d\u0002\u001a\u0006\b\u008e\u0002\u0010\u008f\u0002\"\u0006\b\u0090\u0002\u0010\u0091\u0002R*\u0010\u0093\u0002\u001a\u00030\u0092\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0093\u0002\u0010\u0094\u0002\u001a\u0006\b\u0095\u0002\u0010\u0096\u0002\"\u0006\b\u0097\u0002\u0010\u0098\u0002R*\u0010\u009a\u0002\u001a\u00030\u0099\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u009a\u0002\u0010\u009b\u0002\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002\"\u0006\b\u009e\u0002\u0010\u009f\u0002R*\u0010¡\u0002\u001a\u00030 \u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b¡\u0002\u0010¢\u0002\u001a\u0006\b£\u0002\u0010¤\u0002\"\u0006\b¥\u0002\u0010¦\u0002R*\u0010¨\u0002\u001a\u00030§\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b¨\u0002\u0010©\u0002\u001a\u0006\bª\u0002\u0010«\u0002\"\u0006\b¬\u0002\u0010\u00ad\u0002R \u0010¯\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00180®\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0002\u0010°\u0002R!\u0010²\u0002\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010±\u00020®\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0002\u0010°\u0002R1\u0010µ\u0002\u001a\n\u0012\u0005\u0012\u00030´\u00020³\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bµ\u0002\u0010¶\u0002\u001a\u0006\b·\u0002\u0010¸\u0002\"\u0006\b¹\u0002\u0010º\u0002R\u001c\u0010¿\u0002\u001a\n\u0012\u0005\u0012\u00030¼\u00020»\u00028F¢\u0006\b\u001a\u0006\b½\u0002\u0010¾\u0002R.\u0010Å\u0002\u001a\u0004\u0018\u00010\u00182\t\u0010À\u0002\u001a\u0004\u0018\u00010\u00188F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÁ\u0002\u0010Â\u0002\"\u0006\bÃ\u0002\u0010Ä\u0002¨\u0006Ç\u0002"}, d2 = {"Lcom/disney/id/android/Identity;", "Lcom/disney/id/android/TokenProvider;", "Lcom/disney/id/android/dependencyinjection/DIComponent;", "diComponent", "<init>", "(Lcom/disney/id/android/dependencyinjection/DIComponent;)V", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "telemetryEventKey", "Lcom/disney/id/android/InitializationResult;", "getConfigAndLoadGuest", "(Lkotlinx/coroutines/p0;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "close", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/id/android/IdentityPage;", LightboxActivity.PAGE_EXTRA, "apiEventKey", "", "", "queryParameters", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "identityOptions", "Lcom/disney/id/android/network/OrchestrationResponse;", "Lcom/disney/id/android/model/CheckAuthorizationResponse;", "Lcom/disney/id/android/model/PpuResponseData;", "ppuData", "launchIdentity", "(Landroid/content/Context;Lcom/disney/id/android/IdentityPage;Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/util/Map;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/network/OrchestrationResponse;)V", "buildPageUrl", "(Lcom/disney/id/android/IdentityPage;Ljava/util/Map;)Ljava/lang/String;", "T", "Lcom/disney/id/android/telemetry/EventAction;", "apiActionName", "Lcom/disney/id/android/uxproxy/UXProxy;", "uxProxy", "errorLogMsg", "Lcom/disney/id/android/APIResult;", "launchInnerFlow", "(Landroid/content/Context;Lcom/disney/id/android/IdentityPage;Lcom/disney/id/android/telemetry/EventAction;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/uxproxy/UXProxy;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "shouldUseUXProxy", "(Lcom/disney/id/android/uxproxy/UXProxy;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "Lcom/disney/id/android/uxproxy/LaunchDSLFlow;", "dslFlowType", "Lcom/disney/id/android/bridge/FlowResult;", "beginUXProxyFlow", "(Lcom/disney/id/android/uxproxy/LaunchDSLFlow;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/uxproxy/UXProxy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldAttemptBypassAuthUI", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", UXProxyConstants.Telemetry.FLOW_KEY, "eventKey", "Lcom/disney/id/android/error/IdentitySDKError;", "checkLoginState", "(Lcom/disney/id/android/IdentityPage;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Lcom/disney/id/android/error/IdentitySDKError;", "flowResult", "handleFlowResult", "(Lcom/disney/id/android/bridge/FlowResult;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Lcom/disney/id/android/APIResult;", "serverUpdate", "Lcom/disney/id/android/core/token/Token;", "identityGetToken", "(Lcom/disney/id/android/core/configuration/IdentityOptions;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "streamingInterfaceGetToken", "forceRefresh", "Lcom/disney/id/android/core/guest/Guest;", "getGuestInternal", "(ZLcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createAndLogMissingGuestError", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;)Lcom/disney/id/android/error/IdentitySDKError;", "Lcom/disney/id/android/model/EditableProfileFieldsResult;", "getEditableProfileFieldsInternal", "(ZLcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "json", "", "parseEditableProfileFieldsJson", "(Ljava/lang/String;)Ljava/util/Map;", "fields", "setEditableProfileFieldsInternal", "(Ljava/util/Map;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/disney/id/android/core/guest/Marketing;", "guestMarketingArray", "Lcom/disney/id/android/model/NewsletterCampaign;", "newslettersList", "isAllOptedIn", "(Ljava/util/List;Ljava/util/List;)Z", UXProxyConstants.Telemetry.LOGGED_IN_KEY, "Lcom/disney/id/android/model/Detail;", "getDetails", "(Ljava/util/List;ZLjava/util/List;)Ljava/util/List;", "newsletterName", "isOptedIn", "(Ljava/util/List;Ljava/lang/String;)Z", "Lcom/disney/id/android/model/InlineNewsletterDetail;", "newsletter", "eTag", "options", "Lcom/disney/id/android/model/UpdateGuestRequest;", "getGuestUpdateBody", "(Lcom/disney/id/android/model/InlineNewsletterDetail;Ljava/lang/String;Lcom/disney/id/android/core/configuration/IdentityOptions;)Lcom/disney/id/android/model/UpdateGuestRequest;", "canDegradeGracefully", "()Z", "getSWID", "()Ljava/lang/String;", "isLoggedIn", WebToNativeBridgeBase.LIGHTBOX_EVENT_LOGOUT, "(Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/model/GuestResult;", "launchIdentityFlow", "(Landroid/content/Context;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/uxproxy/UXProxy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchProfile", "promotionId", "Lcom/disney/id/android/model/NewslettersResult;", "launchNewsletters", "(Landroid/content/Context;Ljava/lang/String;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchReauth", "(Landroid/content/Context;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchEmailVerification", "getToken", "getGuest", "(ZLcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/model/MobilePhoneNumber;", "getMobilePhoneNumber", "getEditableProfileFields", "Lcom/disney/id/android/model/EditableProfileField;", "setEditableProfileFields", "(Ljava/util/List;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/util/Map;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/core/consenttoken/ConsentToken;", "getConsentToken", "reason", "Lcom/disney/id/android/model/MagicLinkClaim;", "additionalClaims", "Lcom/disney/id/android/model/MagicLink;", "generateMagicLink", "(Ljava/lang/String;Ljava/util/List;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/model/MagicLinkReason;", "(Lcom/disney/id/android/model/MagicLinkReason;Ljava/util/List;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "campaignId", "getInlineNewsletters", "newsletterDetails", "setInlineNewsletters", "(Lcom/disney/id/android/model/InlineNewsletterDetail;Lcom/disney/id/android/core/configuration/IdentityOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/model/SIResult;", "Lcom/disney/id/android/model/Grant;", "getGrant", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/model/Token;", "getProviderToken", "getProviderTokenWithoutRefresh", "resetGrant", "grant", "token", "setDevice", "(Lcom/disney/id/android/model/Grant;Lcom/disney/id/android/model/Token;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "setAuthenticatedToken", "(Lcom/disney/id/android/model/Token;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "attemptRecovery$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "attemptRecovery", "Lcom/disney/id/android/core/swid/SWID;", "swid", "Lcom/disney/id/android/core/swid/SWID;", "getSwid$IdentitySDK_release", "()Lcom/disney/id/android/core/swid/SWID;", "setSwid$IdentitySDK_release", "(Lcom/disney/id/android/core/swid/SWID;)V", "Lcom/disney/id/android/core/scalp/SiteConfigController;", "siteConfigController", "Lcom/disney/id/android/core/scalp/SiteConfigController;", "getSiteConfigController$IdentitySDK_release", "()Lcom/disney/id/android/core/scalp/SiteConfigController;", "setSiteConfigController$IdentitySDK_release", "(Lcom/disney/id/android/core/scalp/SiteConfigController;)V", "Lcom/disney/id/android/session/Session;", "session", "Lcom/disney/id/android/session/Session;", "getSession$IdentitySDK_release", "()Lcom/disney/id/android/session/Session;", "setSession$IdentitySDK_release", "(Lcom/disney/id/android/session/Session;)V", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "siteConfigHolder", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "getSiteConfigHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "setSiteConfigHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/scalp/SiteConfigHolder;)V", "Lcom/disney/id/android/telemetry/Telemetry;", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "getTelemetry$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/Telemetry;", "setTelemetry$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/Telemetry;)V", "defaultScope", "Lkotlinx/coroutines/p0;", "getDefaultScope$IdentitySDK_release", "()Lkotlinx/coroutines/p0;", "setDefaultScope$IdentitySDK_release", "(Lkotlinx/coroutines/p0;)V", "Lcom/disney/id/android/core/logging/Stumper;", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "getIdentityConfig$IdentitySDK_release", "()Lcom/disney/id/android/core/configuration/IdentityConfig;", "setIdentityConfig$IdentitySDK_release", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)V", "Lcom/disney/id/android/telemetry/TelemetryHolder;", "telemetryHolder", "Lcom/disney/id/android/telemetry/TelemetryHolder;", "getTelemetryHolder$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/TelemetryHolder;", "setTelemetryHolder$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/TelemetryHolder;)V", "Lcom/disney/id/android/core/migration/MigrationHandler;", "migrationHandler", "Lcom/disney/id/android/core/migration/MigrationHandler;", "getMigrationHandler$IdentitySDK_release", "()Lcom/disney/id/android/core/migration/MigrationHandler;", "setMigrationHandler$IdentitySDK_release", "(Lcom/disney/id/android/core/migration/MigrationHandler;)V", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "deviceHolder", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "getDeviceHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "setDeviceHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;)V", "Lcom/disney/id/android/core/session/SessionProviderHolder;", "sessionProviderHolder", "Lcom/disney/id/android/core/session/SessionProviderHolder;", "getSessionProviderHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/session/SessionProviderHolder;", "setSessionProviderHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/session/SessionProviderHolder;)V", "Lcom/disney/id/android/storage/LocalStorage;", "unsecureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "getUnsecureStorage$IdentitySDK_release", "()Lcom/disney/id/android/storage/LocalStorage;", "setUnsecureStorage$IdentitySDK_release", "(Lcom/disney/id/android/storage/LocalStorage;)V", "getUnsecureStorage$IdentitySDK_release$annotations", "secureStorage", "getSecureStorage$IdentitySDK_release", "setSecureStorage$IdentitySDK_release", "getSecureStorage$IdentitySDK_release$annotations", "Lcom/disney/id/android/core/biometrics/BiometricSupport;", "biometrics", "Lcom/disney/id/android/core/biometrics/BiometricSupport;", "getBiometrics$IdentitySDK_release", "()Lcom/disney/id/android/core/biometrics/BiometricSupport;", "setBiometrics$IdentitySDK_release", "(Lcom/disney/id/android/core/biometrics/BiometricSupport;)V", "Lcom/disney/id/android/uxproxy/DSLProvider;", "dslProvider", "Lcom/disney/id/android/uxproxy/DSLProvider;", "getDslProvider$IdentitySDK_release", "()Lcom/disney/id/android/uxproxy/DSLProvider;", "setDslProvider$IdentitySDK_release", "(Lcom/disney/id/android/uxproxy/DSLProvider;)V", "Lcom/disney/id/android/core/oidc/OIDCHandler;", "oidcHandler", "Lcom/disney/id/android/core/oidc/OIDCHandler;", "getOidcHandler$IdentitySDK_release", "()Lcom/disney/id/android/core/oidc/OIDCHandler;", "setOidcHandler$IdentitySDK_release", "(Lcom/disney/id/android/core/oidc/OIDCHandler;)V", "Lcom/disney/id/android/streaminginterface/IdentityTokenProvider;", "tokenProvider", "Lcom/disney/id/android/streaminginterface/IdentityTokenProvider;", "getTokenProvider$IdentitySDK_release", "()Lcom/disney/id/android/streaminginterface/IdentityTokenProvider;", "setTokenProvider$IdentitySDK_release", "(Lcom/disney/id/android/streaminginterface/IdentityTokenProvider;)V", "Lcom/disney/id/android/core/token/TokenHolder;", "tokenHolder", "Lcom/disney/id/android/core/token/TokenHolder;", "getTokenHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/token/TokenHolder;", "setTokenHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/token/TokenHolder;)V", "Lcom/disney/id/android/core/recaptcha/RecaptchaProvider;", "recaptchaProvider", "Lcom/disney/id/android/core/recaptcha/RecaptchaProvider;", "getRecaptchaProvider$IdentitySDK_release", "()Lcom/disney/id/android/core/recaptcha/RecaptchaProvider;", "setRecaptchaProvider$IdentitySDK_release", "(Lcom/disney/id/android/core/recaptcha/RecaptchaProvider;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "_defaultOptions", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/disney/id/android/uxproxy/ProxyFlowControl;", "activeFlowControl", "Lbl0/a;", "Lcom/disney/id/android/core/recovery/RecoveryHandler;", "recoveryHandlerLazy", "Lbl0/a;", "getRecoveryHandlerLazy$IdentitySDK_release", "()Lbl0/a;", "setRecoveryHandlerLazy$IdentitySDK_release", "(Lbl0/a;)V", "Lln0/h0;", "Lcom/disney/id/android/core/state/IdentityEvent;", "getEventFlow", "()Lln0/h0;", "eventFlow", "value", "getDefaultOptions", "()Lcom/disney/id/android/core/configuration/IdentityOptions;", "setDefaultOptions", "(Lcom/disney/id/android/core/configuration/IdentityOptions;)V", "defaultOptions", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nIdentity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Identity.kt\ncom/disney/id/android/Identity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 LocalStorage.kt\ncom/disney/id/android/storage/LocalStorageKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2324:1\n819#1,114:2326\n1208#1,75:2440\n935#1,6:2515\n1208#1,75:2521\n942#1,57:2596\n1208#1,75:2653\n1001#1,3:2728\n1208#1,75:2731\n819#1,114:2806\n1208#1,75:2920\n935#1,6:2995\n1208#1,75:3001\n942#1,57:3076\n1208#1,75:3133\n1001#1,3:3208\n1208#1,75:3211\n811#1,122:3286\n1208#1,75:3408\n935#1,6:3483\n1208#1,75:3489\n942#1,57:3564\n1208#1,75:3621\n1001#1,3:3696\n1208#1,75:3699\n811#1,122:3774\n1208#1,75:3896\n935#1,6:3971\n1208#1,75:3977\n942#1,57:4052\n1208#1,75:4109\n1001#1,3:4184\n1208#1,75:4187\n811#1,122:4262\n1208#1,75:4384\n935#1,6:4459\n1208#1,75:4465\n942#1,57:4540\n1208#1,75:4597\n1001#1,3:4672\n1208#1,75:4675\n1208#1,75:4750\n1208#1,75:4825\n1208#1,75:4900\n1208#1,75:4975\n1208#1,75:5050\n1208#1,75:5125\n1208#1,75:5200\n1208#1,75:5275\n1#2:2325\n111#3:5350\n111#3:5351\n1193#4,2:5352\n1267#4,4:5354\n1563#4:5358\n1634#4,3:5359\n1563#4:5362\n1634#4,3:5363\n1563#4:5366\n1634#4,3:5367\n*S KotlinDebug\n*F\n+ 1 Identity.kt\ncom/disney/id/android/Identity\n*L\n701#1:2326,114\n701#1:2440,75\n701#1:2515,6\n701#1:2521,75\n701#1:2596,57\n701#1:2653,75\n701#1:2728,3\n701#1:2731,75\n722#1:2806,114\n722#1:2920,75\n722#1:2995,6\n722#1:3001,75\n722#1:3076,57\n722#1:3133,75\n722#1:3208,3\n722#1:3211,75\n747#1:3286,122\n747#1:3408,75\n747#1:3483,6\n747#1:3489,75\n747#1:3564,57\n747#1:3621,75\n747#1:3696,3\n747#1:3699,75\n767#1:3774,122\n767#1:3896,75\n767#1:3971,6\n767#1:3977,75\n767#1:4052,57\n767#1:4109,75\n767#1:4184,3\n767#1:4187,75\n787#1:4262,122\n787#1:4384,75\n787#1:4459,6\n787#1:4465,75\n787#1:4540,57\n787#1:4597,75\n787#1:4672,3\n787#1:4675,75\n932#1:4750,75\n940#1:4825,75\n998#1:4900,75\n1003#1:4975,75\n932#1:5050,75\n940#1:5125,75\n998#1:5200,75\n1003#1:5275,75\n1116#1:5350\n1117#1:5351\n1731#1:5352,2\n1731#1:5354,4\n2044#1:5358\n2044#1:5359,3\n2203#1:5362\n2203#1:5363,3\n2236#1:5366\n2236#1:5367,3\n*E\n"})
public final class Identity implements TokenProvider {
    private static final String LOGIN_HINT_KEY = "login_hint";
    public static final String MAJOR_VERSION = "V5";
    public static final String SDK_VERSION = "5.5.4";
    private static final String TAG = "Identity";
    private static final String TWDC_AUTH_OPTIONS_KEY = "twdc_auth_options";
    private static final d0<LogLevel> _logLevel;
    private static final d0<IdentityState> _state;
    private static final c0<FlowResult> flowResult;
    private static Identity instance;
    private static LogLevel logLevel;
    private static final StateFlow<IdentityState> state;
    private final AtomicReference<IdentityOptions> _defaultOptions;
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
    public bl0.a<RecoveryHandler> recoveryHandlerLazy;

    @Inject
    public LocalStorage secureStorage;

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
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0080@¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J6\u0010 \u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0086@¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b#\u0010$R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R*\u0010-\u001a\u00020+2\u0006\u0010,\u001a\u00020+8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020+0%8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b3\u0010*R\u0014\u00105\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00107\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u00106R\u0014\u00108\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u00106R\u0014\u00109\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b9\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020&0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010?\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b?\u00106R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020+0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010>R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00040A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006D"}, d2 = {"Lcom/disney/id/android/Identity$Companion;", "", "<init>", "()V", "Lcom/disney/id/android/bridge/FlowResult;", UXProxyConstants.Telemetry.RESULT_KEY, "", "setFlowResult$IdentitySDK_release", "(Lcom/disney/id/android/bridge/FlowResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setFlowResult", "", "", "overrides", "formatHeaderOverrideInfo$IdentitySDK_release", "(Ljava/util/Map;)Ljava/lang/String;", "formatHeaderOverrideInfo", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "identityConfig", "formatInitParamsInfo$IdentitySDK_release", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)Ljava/lang/String;", "formatInitParamsInfo", "", "sessionProvided", "formatInitInfo$IdentitySDK_release", "(ZLcom/disney/id/android/core/configuration/IdentityConfig;)Ljava/lang/String;", "formatInitInfo", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lkotlinx/coroutines/p0;", "coroutineScope", "Lcom/disney/id/android/SessionProvider;", "sessionProvider", "initialize", "(Landroid/content/Context;Lcom/disney/id/android/core/configuration/IdentityConfig;Lkotlinx/coroutines/p0;Lcom/disney/id/android/SessionProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/Identity;", "shared", "()Lcom/disney/id/android/Identity;", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/id/android/core/state/IdentityState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/id/android/core/logging/LogLevel;", "value", "logLevel", "Lcom/disney/id/android/core/logging/LogLevel;", "getLogLevel", "()Lcom/disney/id/android/core/logging/LogLevel;", "setLogLevel", "(Lcom/disney/id/android/core/logging/LogLevel;)V", "getLogLevelFlow$IdentitySDK_release", "logLevelFlow", "TAG", "Ljava/lang/String;", "LOGIN_HINT_KEY", "TWDC_AUTH_OPTIONS_KEY", "MAJOR_VERSION", "instance", "Lcom/disney/id/android/Identity;", "Lln0/d0;", "_state", "Lln0/d0;", "SDK_VERSION", "_logLevel", "Lln0/c0;", "flowResult", "Lln0/c0;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nIdentity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Identity.kt\ncom/disney/id/android/Identity$Companion\n+ 2 LocalStorage.kt\ncom/disney/id/android/storage/LocalStorageKt\n*L\n1#1,2324:1\n111#2:2325\n91#2:2326\n*S KotlinDebug\n*F\n+ 1 Identity.kt\ncom/disney/id/android/Identity$Companion\n*L\n361#1:2325\n366#1:2326\n*E\n"})
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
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

        public static /* synthetic */ Object initialize$default(Companion companion, Context context, IdentityConfig identityConfig, p0 p0Var, SessionProvider sessionProvider, Continuation continuation, int i, Object obj) {
            if ((i & 4) != 0) {
                p0Var = q0.a(g1.a().plus(i2.b((f2) null, 1, (Object) null)));
            }
            return companion.initialize(context, identityConfig, p0Var, (i & 8) != 0 ? null : sessionProvider, continuation);
        }

        public final String formatHeaderOverrideInfo$IdentitySDK_release(Map<String, String> overrides) {
            if (overrides == null || overrides.isEmpty()) {
                return null;
            }
            return "headerOverrides(" + CollectionsKt.joinToString$default(overrides.entrySet(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.id.android.b
                public final Object invoke(Object obj) {
                    return Identity.Companion.formatHeaderOverrideInfo$lambda$0((Map.Entry) obj);
                }
            }, 30, (Object) null) + ")";
        }

        public final String formatInitInfo$IdentitySDK_release(boolean sessionProvided, IdentityConfig identityConfig) {
            Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
            return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{formatInitParamsInfo$IdentitySDK_release(identityConfig), "sessionProvided(" + sessionProvided + ")", formatHeaderOverrideInfo$IdentitySDK_release(identityConfig.getHeaderOverrides())}), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }

        public final String formatInitParamsInfo$IdentitySDK_release(IdentityConfig identityConfig) {
            Intrinsics.checkNotNullParameter(identityConfig, "identityConfig");
            String lowerCase = identityConfig.getEnvironment().getEnv().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return "initparams(" + lowerCase + "," + identityConfig.getClientId() + "," + identityConfig.getLanguage() + ")";
        }

        public final LogLevel getLogLevel() {
            return Identity.logLevel;
        }

        public final StateFlow<LogLevel> getLogLevelFlow$IdentitySDK_release() {
            return k.c(Identity._logLevel);
        }

        public final StateFlow<IdentityState> getState() {
            return Identity.state;
        }

        /* JADX WARN: Code duplicated, block: B:51:0x021b A[Catch: Exception -> 0x0073, TryCatch #3 {Exception -> 0x0073, blocks: (B:15:0x006c, B:28:0x00df, B:49:0x020c, B:51:0x021b, B:53:0x022f, B:55:0x0260, B:56:0x028e, B:31:0x010c, B:45:0x01d4), top: B:88:0x0036 }] */
        /* JADX WARN: Code duplicated, block: B:52:0x022b  */
        /* JADX WARN: Code duplicated, block: B:55:0x0260 A[Catch: Exception -> 0x0073, TryCatch #3 {Exception -> 0x0073, blocks: (B:15:0x006c, B:28:0x00df, B:49:0x020c, B:51:0x021b, B:53:0x022f, B:55:0x0260, B:56:0x028e, B:31:0x010c, B:45:0x01d4), top: B:88:0x0036 }] */
        /* JADX WARN: Code duplicated, block: B:59:0x02c6  */
        /* JADX WARN: Code duplicated, block: B:63:0x0328  */
        /* JADX WARN: Code duplicated, block: B:66:0x0332 A[Catch: Exception -> 0x035f, TryCatch #0 {Exception -> 0x035f, blocks: (B:64:0x032c, B:66:0x0332, B:69:0x0361, B:71:0x0367, B:72:0x0386), top: B:82:0x032c }] */
        /* JADX WARN: Code duplicated, block: B:69:0x0361 A[Catch: Exception -> 0x035f, TryCatch #0 {Exception -> 0x035f, blocks: (B:64:0x032c, B:66:0x0332, B:69:0x0361, B:71:0x0367, B:72:0x0386), top: B:82:0x032c }] */
        /* JADX WARN: Code duplicated, block: B:71:0x0367 A[Catch: Exception -> 0x035f, TryCatch #0 {Exception -> 0x035f, blocks: (B:64:0x032c, B:66:0x0332, B:69:0x0361, B:71:0x0367, B:72:0x0386), top: B:82:0x032c }] */
        /* JADX WARN: Code duplicated, block: B:72:0x0386 A[Catch: Exception -> 0x035f, TRY_LEAVE, TryCatch #0 {Exception -> 0x035f, blocks: (B:64:0x032c, B:66:0x0332, B:69:0x0361, B:71:0x0367, B:72:0x0386), top: B:82:0x032c }] */
        /* JADX WARN: Code duplicated, block: B:7:0x001f  */
        /* JADX WARN: Instruction removed from duplicated block: B:72:0x0386, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        public final Object initialize(Context context, IdentityConfig identityConfig, p0 p0Var, SessionProvider sessionProvider, Continuation<? super Unit> continuation) {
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

        public final Object setFlowResult$IdentitySDK_release(FlowResult flowResult, Continuation<? super Unit> continuation) {
            Object objEmit = Identity.flowResult.emit(flowResult, continuation);
            return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
        }

        public final void setLogLevel(LogLevel logLevel) {
            Intrinsics.checkNotNullParameter(logLevel, "value");
            Identity.logLevel = logLevel;
            Identity._logLevel.setValue(logLevel);
        }

        @JvmStatic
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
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
            try {
                iArr[IdentitySDKErrorCode.UNKNOWN_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$beginUXProxyFlow$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {1034, 1082, 1092}, m = "beginUXProxyFlow", n = {"dslFlowType", "telemetryEventKey", "identityOptions", "uxProxy", "dslFlowType", "telemetryEventKey", "identityOptions", "uxProxy", "dslResult", "flowControl", "previousFlowControl", "dslFlowType", "telemetryEventKey", "identityOptions", "uxProxy", "dslResult", "flowControl", "previousFlowControl", "flowDsl"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"})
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

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.beginUXProxyFlow(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$generateMagicLink$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0}, l = {1953}, m = "generateMagicLink", n = {"reason", "additionalClaims", "identityOptions", "mergedIdentityOptions", "eventKey"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C01721 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C01721(Continuation<? super C01721> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.generateMagicLink((String) null, (List<MagicLinkClaim>) null, (IdentityOptions) null, (Continuation<? super APIResult<MagicLink>>) this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$getConfigAndLoadGuest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0}, l = {470}, m = "getConfigAndLoadGuest", n = {"coroutineScope", "telemetryEventKey", "deferredSiteConfigResult", UXProxyConstants.Telemetry.HAS_GUEST_KEY}, s = {"L$0", "L$1", "L$2", "Z$0"})
    static final class C01731 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C01731(Continuation<? super C01731> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.getConfigAndLoadGuest(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$getConsentToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0}, l = {1891}, m = "getConsentToken", n = {"identityOptions", "mergedIdentityOptions", "eventKey"}, s = {"L$0", "L$1", "L$2"})
    static final class C01741 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C01741(Continuation<? super C01741> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.getConsentToken(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$getEditableProfileFieldsInternal$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0}, l = {1679}, m = "getEditableProfileFieldsInternal", n = {"identityOptions", "telemetryEventKey", "forceRefresh"}, s = {"L$0", "L$1", "Z$0"})
    static final class C01751 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C01751(Continuation<? super C01751> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.getEditableProfileFieldsInternal(false, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$getGuestInternal$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0}, l = {1466}, m = "getGuestInternal", n = {"telemetryEventKey", "identityOptions", "$this$getGuestInternal_u24lambda_u2428", "forceRefresh", "$i$a$-run-Identity$getGuestInternal$result$1"}, s = {"L$0", "L$1", "L$2", "Z$0", "I$0"})
    static final class C01761 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C01761(Continuation<? super C01761> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.getGuestInternal(false, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$getInlineNewsletters$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0}, l = {2007}, m = "getInlineNewsletters", n = {"campaignId", "identityOptions", "mergedIdentityOptions", "apiEventKey"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C01771 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C01771(Continuation<? super C01771> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.getInlineNewsletters(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$getMobilePhoneNumber$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0, 0}, l = {1560}, m = "getMobilePhoneNumber", n = {"identityOptions", "mergedIdentityOptions", "telemetryEventKey", "$this$getMobilePhoneNumber_u24lambda_u2431", "forceRefresh", "$i$a$-run-Identity$getMobilePhoneNumber$result$1"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "I$0"})
    static final class C01781 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C01781(Continuation<? super C01781> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.getMobilePhoneNumber(false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$identityGetToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0}, l = {1368}, m = "identityGetToken", n = {"identityOptions", "mergedIdentityOptions", "eventKey", "serverUpdate"}, s = {"L$0", "L$1", "L$2", "Z$0"})
    static final class C01791 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C01791(Continuation<? super C01791> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.identityGetToken(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$launchEmailVerification$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {2438, 2527, 2653, 2737}, m = "launchEmailVerification", n = {OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "bypassResult$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1"})
    static final class C01801 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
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

        C01801(Continuation<? super C01801> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.launchEmailVerification(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$launchIdentityFlow$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {2430, 2519, 2645, 2729}, m = "launchIdentityFlow", n = {OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "uxProxy", "this_$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "uxProxy$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "uxProxy", "this_$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "uxProxy$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "bypassResult$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "uxProxy", "this_$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "uxProxy$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "uxProxy", "this_$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "uxProxy$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1"})
    static final class C01811 extends ContinuationImpl {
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

        C01811(Continuation<? super C01811> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.launchIdentityFlow(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$launchNewsletters$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {2438, 2527, 2653, 2737}, m = "launchNewsletters", n = {OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "promotionId", "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "promotionId", "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "bypassResult$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "promotionId", "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "promotionId", "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1"})
    static final class C01821 extends ContinuationImpl {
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

        C01821(Continuation<? super C01821> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.launchNewsletters(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$launchProfile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {2430, 2519, 2645, 2729}, m = "launchProfile", n = {OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "uxProxy", "this_$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "uxProxy$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "uxProxy", "this_$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "uxProxy$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "bypassResult$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "uxProxy", "this_$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "uxProxy$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "uxProxy", "this_$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "uxProxy$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1"})
    static final class C01831 extends ContinuationImpl {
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

        C01831(Continuation<? super C01831> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.launchProfile(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$launchReauth$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {2438, 2527, 2653, 2737}, m = "launchReauth", n = {OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "bypassResult$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "identityOptions", "$this$iv", "context$iv", "page$iv", "apiActionName$iv", "identityOptions$iv", "errorLogMsg$iv", "eventKey$iv", "queryParameters$iv", "mergedIdentityOptions$iv", "gson$iv", "$i$f$launchInnerFlow", "pageEligibleForAuthUIBypass$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1"})
    static final class C01841 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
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

        C01841(Continuation<? super C01841> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.launchReauth(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$refreshToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 1, 1}, l = {2272, 2274}, m = UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, n = {"eventKey", "eventKey", UXProxyConstants.Telemetry.RESULT_KEY}, s = {"L$0", "L$0", "L$1"})
    static final class C01851 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01851(Continuation<? super C01851> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.refreshToken(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$setAuthenticatedToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 1, 1, 1}, l = {2282, 2284}, m = "setAuthenticatedToken", n = {"token", "eventKey", "token", "eventKey", UXProxyConstants.Telemetry.RESULT_KEY}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class C01861 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C01861(Continuation<? super C01861> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.setAuthenticatedToken(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$setEditableProfileFieldsInternal$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {1800, 1837}, m = "setEditableProfileFieldsInternal", n = {"fields", "identityOptions", "telemetryEventKey", "fields", "identityOptions", "telemetryEventKey", "guest", Guest.ETAG, "auditedFields", "profile", "requestBody"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"})
    static final class C01871 extends ContinuationImpl {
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

        C01871(Continuation<? super C01871> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.setEditableProfileFieldsInternal(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$setInlineNewsletters$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {2113, 2127}, m = "setInlineNewsletters", n = {"newsletterDetails", "identityOptions", "mergedIdentityOptions", "apiEventKey", "detectedCountry", "guestEmail", "eTag", "requestBody", "newsletterDetails", "identityOptions", "mergedIdentityOptions", "apiEventKey", "detectedCountry"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C01881 extends ContinuationImpl {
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

        C01881(Continuation<? super C01881> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Identity.this.setInlineNewsletters(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.Identity$streamingInterfaceGetToken$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0, 0, 0, 0}, l = {1399}, m = "streamingInterfaceGetToken", n = {"identityOptions", "mergedIdentityOptions", "eventKey", "serverUpdate"}, s = {"L$0", "L$1", "L$2", "Z$0"})
    static final class C01891 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C01891(Continuation<? super C01891> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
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
        flowResult = j0.b(0, 0, (kn0.a) null, 7, (Object) null);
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
    /* JADX WARN: Code duplicated, block: B:107:0x0254 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x025c A[Catch: all -> 0x02fc, Exception -> 0x0301, TRY_ENTER, TRY_LEAVE, TryCatch #12 {all -> 0x02fc, blocks: (B:67:0x023e, B:76:0x0269, B:73:0x025c, B:63:0x0213), top: B:110:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0262 A[Catch: all -> 0x01e7, Exception -> 0x0259, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x01e7, blocks: (B:69:0x0254, B:75:0x0262, B:47:0x01e3), top: B:104:0x01e3 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x02b0  */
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
                                androidx.camera.view.i.a(identity.activeFlowControl, proxyFlowControl2, obj);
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
                            androidx.camera.view.i.a(identity.activeFlowControl, proxyFlowControl2, (Object) null);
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
                        androidx.camera.view.i.a(identity.activeFlowControl, proxyFlowControl2, obj);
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
                    androidx.camera.view.i.a(identity.activeFlowControl, proxyFlowControl2, obj);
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
                        androidx.camera.view.i.a(identity.activeFlowControl, proxyFlowControl2, (Object) null);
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
                            androidx.camera.view.i.a(identity.activeFlowControl, proxyFlowControl2, obj);
                            Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Cleaned up FlowControl reference", null, null, 12, null);
                            return error4;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        obj = null;
                        androidx.camera.view.i.a(identity.activeFlowControl, proxyFlowControl2, obj);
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
                    androidx.camera.view.i.a(identity.activeFlowControl, proxyFlowControl2, obj);
                    Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Cleaned up FlowControl reference", null, null, 12, null);
                    return error5;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            obj = null;
            androidx.camera.view.i.a(identity.activeFlowControl, proxyFlowControl2, obj);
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
                                androidx.camera.view.i.a(identity.activeFlowControl, proxyFlowControl2, obj);
                                Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Cleaned up FlowControl reference", null, null, 12, null);
                                return error6;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            proxyFlowControl2 = proxyFlowControl;
                            obj = null;
                            androidx.camera.view.i.a(identity.activeFlowControl, proxyFlowControl2, obj);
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
                        androidx.camera.view.i.a(identity.activeFlowControl, proxyFlowControl2, obj);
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
                            androidx.camera.view.i.a(identity.activeFlowControl, proxyFlowControl2, (Object) null);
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
                    androidx.camera.view.i.a(identity.activeFlowControl, proxyFlowControl2, obj);
                    Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "Cleaned up FlowControl reference", null, null, 12, null);
                    return error7;
                }
            } catch (Throwable th8) {
                th = th8;
                obj = null;
                proxyFlowControl2 = proxyFlowControl;
                androidx.camera.view.i.a(identity.activeFlowControl, proxyFlowControl2, obj);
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
            androidx.camera.view.i.a(identity.activeFlowControl, proxyFlowControl2, obj);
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
        C01731 c01731;
        p0 p0Var2;
        boolean z;
        com.disney.id.android.core.guest.Guest guest;
        com.disney.id.android.core.token.Token token;
        if (continuation instanceof C01731) {
            c01731 = (C01731) continuation;
            int i = c01731.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01731.label = i - Integer.MIN_VALUE;
            } else {
                c01731 = new C01731(continuation);
            }
        } else {
            c01731 = new C01731(continuation);
        }
        Object obj = c01731.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01731.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            p0Var2 = p0Var;
            w0 w0VarB = i.b(p0Var2, (CoroutineContext) null, (r0) null, new Identity$getConfigAndLoadGuest$deferredSiteConfigResult$1(this, telemetryEventKey, null), 3, (Object) null);
            boolean zLoadGuestFromStorage = getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey);
            c01731.L$0 = p0Var2;
            c01731.L$1 = telemetryEventKey;
            c01731.L$2 = SpillingKt.nullOutSpilledVariable(w0VarB);
            c01731.Z$0 = zLoadGuestFromStorage;
            c01731.label = 1;
            Object objAwait = w0VarB.await(c01731);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objAwait;
            z = zLoadGuestFromStorage;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = c01731.Z$0;
            telemetryEventKey = (TelemetryEventKey) c01731.L$1;
            p0 p0Var3 = (p0) c01731.L$0;
            ResultKt.throwOnFailure(obj);
            p0Var2 = p0Var3;
        }
        SiteConfigResult siteConfigResult = (SiteConfigResult) obj;
        if (z && (guest = getSession$IdentitySDK_release().guest()) != null && (token = guest.getToken()) != null && token.needsRefresh$IdentitySDK_release()) {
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
        C01751 c01751;
        TelemetryEventKey telemetryEventKey2;
        com.disney.id.android.core.guest.Guest guest;
        TelemetryEventKey telemetryEventKey3;
        SiteConfig siteConfig;
        if (continuation instanceof C01751) {
            c01751 = (C01751) continuation;
            int i = c01751.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01751.label = i - Integer.MIN_VALUE;
            } else {
                c01751 = new C01751(continuation);
            }
        } else {
            c01751 = new C01751(continuation);
        }
        Object obj = c01751.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01751.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!getSession$IdentitySDK_release().isLoggedIn()) {
                Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getEditableProfileFields failed - Not logged in", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, null, false, null, 56, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "NOT_LOGGED_IN"));
            }
            if (z) {
                com.disney.id.android.session.Session session$IdentitySDK_release = getSession$IdentitySDK_release();
                c01751.L$0 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c01751.L$1 = telemetryEventKey;
                c01751.Z$0 = z;
                c01751.label = 1;
                Object objRefreshGuest = session$IdentitySDK_release.refreshGuest(identityOptions, telemetryEventKey, c01751);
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
        telemetryEventKey3 = (TelemetryEventKey) c01751.L$1;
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
    /* JADX WARN: Code duplicated, block: B:38:0x011b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0122  */
    /* JADX WARN: Code duplicated, block: B:42:0x0124  */
    /* JADX WARN: Code duplicated, block: B:45:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0134 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0136  */
    /* JADX WARN: Code duplicated, block: B:49:0x0139  */
    /* JADX WARN: Code duplicated, block: B:51:0x0148  */
    /* JADX WARN: Code duplicated, block: B:53:0x014e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0150  */
    /* JADX WARN: Code duplicated, block: B:57:0x015b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0165  */
    /* JADX WARN: Code duplicated, block: B:61:0x0169  */
    /* JADX WARN: Code duplicated, block: B:64:0x0174  */
    /* JADX WARN: Code duplicated, block: B:66:0x018c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0192  */
    /* JADX WARN: Code duplicated, block: B:69:0x0194  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object getGuestInternal(boolean z, TelemetryEventKey telemetryEventKey, IdentityOptions identityOptions, Continuation<? super APIResult<com.disney.id.android.core.guest.Guest>> continuation) {
        C01761 c01761;
        TelemetryEventKey telemetryEventKey2;
        APIResult aPIResult;
        APIResult aPIResult2;
        Identity identity;
        boolean z2;
        TelemetryEventKey telemetryEventKey3;
        IdentitySDKErrorCode code;
        int i;
        String str;
        String str2;
        String str3;
        boolean z3 = z;
        if (continuation instanceof C01761) {
            c01761 = (C01761) continuation;
            int i2 = c01761.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01761.label = i2 - Integer.MIN_VALUE;
            } else {
                c01761 = new C01761(continuation);
            }
        } else {
            c01761 = new C01761(continuation);
        }
        C01761 c01762 = c01761;
        Object objRefreshGuest = c01762.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c01762.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objRefreshGuest);
            telemetryEventKey2 = telemetryEventKey;
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "forceRefreshRequested(" + z3 + ")", null, null, 54, null);
            if (!getSession$IdentitySDK_release().isLoggedIn()) {
                Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getGuest failed - Not logged in", null, null, 12, null);
                aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "NOT_LOGGED_IN"));
            } else if (z3) {
                com.disney.id.android.session.Session session$IdentitySDK_release = getSession$IdentitySDK_release();
                c01762.L$0 = telemetryEventKey2;
                c01762.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c01762.L$2 = this;
                c01762.Z$0 = z3;
                c01762.I$0 = 0;
                c01762.label = 1;
                objRefreshGuest = session$IdentitySDK_release.refreshGuest(identityOptions, telemetryEventKey2, c01762);
                if (objRefreshGuest == coroutine_suspended) {
                    return coroutine_suspended;
                }
                identity = this;
            } else {
                com.disney.id.android.core.guest.Guest guest = getSession$IdentitySDK_release().guest();
                if (guest != null) {
                    aPIResult2 = new APIResult(guest.exposedCopy$IdentitySDK_release(), null);
                    aPIResult = aPIResult2;
                } else {
                    aPIResult = new APIResult(null, createAndLogMissingGuestError(telemetryEventKey2));
                }
            }
            z2 = z3;
            telemetryEventKey3 = telemetryEventKey2;
            IdentitySDKError error = aPIResult.getError();
            code = error != null ? error.getCode() : null;
            if (code == null) {
                i = -1;
            } else {
                i = WhenMappings.$EnumSwitchMapping$0[code.ordinal()];
            }
            if (i != -1) {
                Telemetry telemetry$IdentitySDK_release = getTelemetry$IdentitySDK_release();
                if (z2) {
                    str = "localCopyReturned(false)";
                } else {
                    str = "localCopyReturned(true)";
                }
                Telemetry.finishEvent$default(telemetry$IdentitySDK_release, telemetryEventKey3, null, null, str, z2, null, 38, null);
                return aPIResult;
            }
            if (i != 1) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, null, false, null, 56, null);
                return aPIResult;
            }
            if (i != 2) {
                Telemetry telemetry$IdentitySDK_release2 = getTelemetry$IdentitySDK_release();
                TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR;
                if (z2) {
                    str2 = "missing(guest),localCopyReturned(false)";
                } else {
                    str2 = "missing(guest)";
                }
                Telemetry.finishEvent$default(telemetry$IdentitySDK_release2, telemetryEventKey3, telemetryErrorCategory, telemetryErrorCode, str2, z2, null, 32, null);
                return aPIResult;
            }
            if (i != 3) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey3, null, null, null, z2, null, 46, null);
                return aPIResult;
            }
            Telemetry telemetry$IdentitySDK_release3 = getTelemetry$IdentitySDK_release();
            if (z2) {
                str3 = "localCopyReturned(false)";
            } else {
                str3 = "localCopyReturned(true)";
            }
            Telemetry.finishEvent$default(telemetry$IdentitySDK_release3, telemetryEventKey3, null, null, str3, z2, null, 38, null);
            return aPIResult;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z3 = c01762.Z$0;
        Identity identity2 = (Identity) c01762.L$2;
        TelemetryEventKey telemetryEventKey4 = (TelemetryEventKey) c01762.L$0;
        ResultKt.throwOnFailure(objRefreshGuest);
        identity = identity2;
        telemetryEventKey2 = telemetryEventKey4;
        ServiceGuestResult serviceGuestResult = (ServiceGuestResult) objRefreshGuest;
        if (serviceGuestResult.getError() != null) {
            aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, "An unknown error happened"));
        } else {
            com.disney.id.android.core.guest.Guest guest2 = serviceGuestResult.getGuest();
            if (guest2 != null) {
                aPIResult2 = new APIResult(guest2.exposedCopy$IdentitySDK_release(), null, 2, null);
                aPIResult = aPIResult2;
            } else {
                aPIResult = new APIResult(null, identity.createAndLogMissingGuestError(telemetryEventKey2));
            }
        }
        z2 = z3;
        telemetryEventKey3 = telemetryEventKey2;
        IdentitySDKError error2 = aPIResult.getError();
        if (error2 != null) {
        }
        if (code == null) {
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[code.ordinal()];
        }
        if (i != -1) {
            Telemetry telemetry$IdentitySDK_release4 = getTelemetry$IdentitySDK_release();
            if (z2) {
                str = "localCopyReturned(false)";
            } else {
                str = "localCopyReturned(true)";
            }
            Telemetry.finishEvent$default(telemetry$IdentitySDK_release4, telemetryEventKey3, null, null, str, z2, null, 38, null);
            return aPIResult;
        }
        if (i != 1) {
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, null, false, null, 56, null);
            return aPIResult;
        }
        if (i != 2) {
            Telemetry telemetry$IdentitySDK_release5 = getTelemetry$IdentitySDK_release();
            TelemetryErrorCategory telemetryErrorCategory2 = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
            TelemetryErrorCode telemetryErrorCode2 = TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR;
            if (z2) {
                str2 = "missing(guest),localCopyReturned(false)";
            } else {
                str2 = "missing(guest)";
            }
            Telemetry.finishEvent$default(telemetry$IdentitySDK_release5, telemetryEventKey3, telemetryErrorCategory2, telemetryErrorCode2, str2, z2, null, 32, null);
            return aPIResult;
        }
        if (i != 3) {
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey3, null, null, null, z2, null, 46, null);
            return aPIResult;
        }
        Telemetry telemetry$IdentitySDK_release6 = getTelemetry$IdentitySDK_release();
        if (z2) {
            str3 = "localCopyReturned(false)";
        } else {
            str3 = "localCopyReturned(true)";
        }
        Telemetry.finishEvent$default(telemetry$IdentitySDK_release6, telemetryEventKey3, null, null, str3, z2, null, 38, null);
        return aPIResult;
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
        C01791 c01791;
        Identity identity;
        boolean z2;
        TelemetryEventKey telemetryEventKey;
        com.disney.id.android.core.token.Token token;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        if (continuation instanceof C01791) {
            c01791 = (C01791) continuation;
            int i = c01791.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01791.label = i - Integer.MIN_VALUE;
                identity = this;
            } else {
                identity = this;
                c01791 = identity.new C01791(continuation);
            }
        } else {
            identity = this;
            c01791 = identity.new C01791(continuation);
        }
        C01791 c01792 = c01791;
        Object obj = c01792.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01792.label;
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
                if (!token.needsRefresh$IdentitySDK_release()) {
                    Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "getToken complete with local token", null, null, 12, null);
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, null, false, token.getScope(), 30, null);
                    return new APIResult(token.exposedCopy$IdentitySDK_release(), null, 2, null);
                }
                Stumper.d$default(identity.getStumper$IdentitySDK_release(), TAG, "getToken going to server", null, null, 12, null);
            }
            com.disney.id.android.session.Session session$IdentitySDK_release = identity.getSession$IdentitySDK_release();
            c01792.L$0 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c01792.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions2);
            c01792.L$2 = telemetryEventKeyStartEvent$default;
            c01792.Z$0 = z;
            c01792.label = 1;
            Object objRefreshTokenInStorage$default = com.disney.id.android.session.Session.refreshTokenInStorage$default(session$IdentitySDK_release, telemetryEventKeyStartEvent$default, "source(getToken)", null, c01792, 4, null);
            if (objRefreshTokenInStorage$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            z2 = z;
            obj = objRefreshTokenInStorage$default;
            telemetryEventKey = telemetryEventKeyStartEvent$default;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z3 = c01792.Z$0;
            TelemetryEventKey telemetryEventKey2 = (TelemetryEventKey) c01792.L$2;
            ResultKt.throwOnFailure(obj);
            z2 = z3;
            telemetryEventKey = telemetryEventKey2;
        }
        com.disney.id.android.core.token.Token token2 = ((TokenResult) obj).getToken();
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
            str = "login";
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
    /* JADX WARN: Code duplicated, block: B:158:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:161:0x0611  */
    /* JADX WARN: Code duplicated, block: B:165:0x061e  */
    /* JADX WARN: Code duplicated, block: B:167:0x0621 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:168:0x0623  */
    /* JADX WARN: Code duplicated, block: B:169:0x0628  */
    /* JADX WARN: Code duplicated, block: B:172:0x062d  */
    /* JADX WARN: Code duplicated, block: B:173:0x0630  */
    /* JADX WARN: Code duplicated, block: B:176:0x064c  */
    /* JADX WARN: Code duplicated, block: B:177:0x0651  */
    /* JADX WARN: Code duplicated, block: B:179:0x0654  */
    /* JADX WARN: Code duplicated, block: B:182:0x0684  */
    /* JADX WARN: Code duplicated, block: B:184:0x068c  */
    /* JADX WARN: Code duplicated, block: B:186:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:217:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:218:0x07eb  */
    /* JADX WARN: Code duplicated, block: B:220:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:222:0x0815  */
    /* JADX WARN: Code duplicated, block: B:224:0x081b  */
    /* JADX WARN: Code duplicated, block: B:225:0x081e  */
    /* JADX WARN: Code duplicated, block: B:227:0x0822  */
    /* JADX WARN: Code duplicated, block: B:228:0x0825  */
    /* JADX WARN: Code duplicated, block: B:230:0x0829  */
    /* JADX WARN: Code duplicated, block: B:231:0x082c  */
    /* JADX WARN: Code duplicated, block: B:233:0x0830  */
    /* JADX WARN: Code duplicated, block: B:234:0x0833  */
    /* JADX WARN: Code duplicated, block: B:237:0x0867  */
    /* JADX WARN: Code duplicated, block: B:268:0x09a7  */
    /* JADX WARN: Code duplicated, block: B:269:0x09ac  */
    /* JADX WARN: Code duplicated, block: B:271:0x09af  */
    /* JADX WARN: Code duplicated, block: B:273:0x09d6  */
    /* JADX WARN: Code duplicated, block: B:275:0x09dc  */
    /* JADX WARN: Code duplicated, block: B:276:0x09df  */
    /* JADX WARN: Code duplicated, block: B:278:0x09e3  */
    /* JADX WARN: Code duplicated, block: B:279:0x09e6  */
    /* JADX WARN: Code duplicated, block: B:281:0x09ea  */
    /* JADX WARN: Code duplicated, block: B:282:0x09ed  */
    /* JADX WARN: Code duplicated, block: B:284:0x09f1  */
    /* JADX WARN: Code duplicated, block: B:285:0x09f4  */
    /* JADX WARN: Code duplicated, block: B:81:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:82:0x02b9  */
    /* JADX WARN: Instruction removed from duplicated block: B:186:0x06b0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:237:0x0867, please report this as an issue */
    private final /* synthetic */ <T> Object launchInnerFlow(Context context, IdentityPage identityPage, EventAction eventAction, IdentityOptions identityOptions, UXProxy uXProxy, String str, Continuation<? super APIResult<T>> continuation) throws Throwable {
        TelemetryEventKey telemetryEventKey;
        TelemetryEventKey telemetryEventKey2;
        boolean z;
        Gson gsonCreateStandardGson$default;
        int i;
        TelemetryEventKey telemetryEventKey3;
        DefaultConstructorMarker defaultConstructorMarker;
        int i2;
        TelemetryEventKey telemetryEventKey4;
        DefaultConstructorMarker defaultConstructorMarker2;
        int i3;
        FlowResult flowResult2;
        com.disney.id.android.core.guest.Guest guest;
        DefaultConstructorMarker defaultConstructorMarkerExposedCopy$IdentitySDK_release;
        String str2;
        DefaultConstructorMarker platform;
        TelemetryEventKey telemetryEventKey5;
        int i4;
        FlowResult flowResult3;
        com.disney.id.android.core.guest.Guest guest2;
        DefaultConstructorMarker defaultConstructorMarkerExposedCopy$IdentitySDK_release2;
        String str3;
        DefaultConstructorMarker suppressCreateAccount$IdentitySDK_release;
        String str4;
        DefaultConstructorMarker suppressCreateAccount$IdentitySDK_release2;
        IdentityOptions.DisplayOptions displayOptions;
        String str5;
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
        IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
        IdentityOptions identityOptions3 = identityOptions2;
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identity.getTelemetry$IdentitySDK_release(), null, eventAction, "loginValueProvided(" + ((identityOptions2 != null ? identityOptions2.getLoginValue() : null) != null) + ")", null, null, false, null, identityOptions3, 121, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        identity.getBiometrics$IdentitySDK_release().setBiometricBypassCancelled(false);
        identity.getBiometrics$IdentitySDK_release().setBiometricAuthenticated(false);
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
                linkedHashMap.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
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
                linkedHashMap.put(TWDC_AUTH_OPTIONS_KEY, json);
                Unit unit2 = Unit.INSTANCE;
            }
            boolean z2 = z;
            if (uXProxy != null && z2 && identity.shouldAttemptBypassAuthUI(telemetryEventKey2)) {
                i = 0;
                com.disney.id.android.core.biometrics.BiometricSupport biometrics$IdentitySDK_release = identity.getBiometrics$IdentitySDK_release();
                InlineMarker.mark(0);
                Object objBypassAuthUI = biometrics$IdentitySDK_release.bypassAuthUI(context, telemetryEventKey2, continuation);
                InlineMarker.mark(1);
                BiometricBypassResult biometricBypassResult = (BiometricBypassResult) objBypassAuthUI;
                if (biometricBypassResult instanceof BiometricBypassResult.Authenticated) {
                    Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "bypass(success)", null, null, 54, null);
                    Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Successfully bypassed Auth UI with biometrics", null, null, 12, null);
                    FlowResult.LoginSuccess loginSuccess = FlowResult.LoginSuccess.INSTANCE;
                    Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + loginSuccess.getFlow() + " *****", null, null, 12, null);
                    getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey2);
                    com.disney.id.android.core.guest.Guest guest4 = getSession$IdentitySDK_release().guest();
                    com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release = guest4 != null ? guest4.exposedCopy$IdentitySDK_release() : null;
                    if (guestExposedCopy$IdentitySDK_release != null) {
                        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
                        GuestResult guestResult2 = new GuestResult(guestExposedCopy$IdentitySDK_release, false);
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
                    launchIdentity(context, IdentityPage.Ppu.INSTANCE, telemetryEventKey7, linkedHashMap, identityOptions3, ((BiometricBypassResult.PromptPpu) biometricBypassResult).getPpuResponseData());
                    c0 c0Var = flowResult;
                    InlineMarker.mark(0);
                    Object objB = k.B(c0Var, continuation);
                    InlineMarker.mark(1);
                    FlowResult flowResult4 = (FlowResult) objB;
                    Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult4.getFlow() + " *****", null, null, 12, null);
                    if ((flowResult4 instanceof FlowResult.LoginSuccess) || Intrinsics.areEqual(flowResult4, FlowResult.ProfileSuccess.INSTANCE) || Intrinsics.areEqual(flowResult4, FlowResult.ReauthSuccess.INSTANCE) || Intrinsics.areEqual(flowResult4, FlowResult.RegisterSuccess.INSTANCE) || Intrinsics.areEqual(flowResult4, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                        getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey7);
                        com.disney.id.android.core.guest.Guest guest5 = getSession$IdentitySDK_release().guest();
                        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release2 = guest5 != null ? guest5.exposedCopy$IdentitySDK_release() : null;
                        if (guestExposedCopy$IdentitySDK_release2 != null) {
                            telemetryEventKey7 = telemetryEventKey7;
                            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey7, null, null, null, false, null, 62, null);
                            GuestResult guestResult3 = new GuestResult(guestExposedCopy$IdentitySDK_release2, flowResult4 instanceof FlowResult.RegisterSuccess);
                            Intrinsics.reifiedOperationMarker(1, "T");
                            aPIResult = new APIResult(guestResult3, null);
                            telemetryEventKey6 = telemetryEventKey7;
                        } else {
                            if (flowResult4 instanceof FlowResult.ProfileSuccess) {
                                str5 = BridgeResult.PROFILE_FAILURE;
                            } else if (flowResult4 instanceof FlowResult.ReauthSuccess) {
                                str5 = BridgeResult.REAUTH_FAILURE;
                            } else if (flowResult4 instanceof FlowResult.RegisterSuccess) {
                                str5 = BridgeResult.REGISTER_FAILURE;
                            } else {
                                str5 = flowResult4 instanceof FlowResult.EmailVerificationSuccess ? BridgeResult.EMAIL_VERIFICATION_FAILURE : BridgeResult.LOGIN_FAILURE;
                            }
                            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str5 + ")", false, null, 48, null);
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
                            telemetryEventKey6 = telemetryEventKey7;
                            aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error.getCode())));
                        }
                        telemetryEventKey6 = telemetryEventKey7;
                    }
                    if (aPIResult.getError() != null) {
                        getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.tokenKey(getIdentityConfig$IdentitySDK_release()), telemetryEventKey6);
                    }
                    Unit unit3 = Unit.INSTANCE;
                    return aPIResult;
                }
                identity = this;
                i2 = 1;
                if (!(biometricBypassResult instanceof BiometricBypassResult.PromptStandardUI)) {
                    throw new NoWhenBranchMatchedException();
                }
                Telemetry.appendCodes$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, null, null, "bypass(failed)", null, null, 54, null);
                telemetryEventKey3 = telemetryEventKey7;
                Stumper.w$default(identity.getStumper$IdentitySDK_release(), TAG, "Biometric bypass failed, launching Auth UI", null, null, 12, null);
            } else {
                i = 0;
                telemetryEventKey3 = telemetryEventKey2;
                defaultConstructorMarker = null;
                i2 = 1;
            }
            if (identity.shouldUseUXProxy(uXProxy, telemetryEventKey3)) {
                telemetryEventKey4 = telemetryEventKey3;
                defaultConstructorMarker2 = defaultConstructorMarker;
                i3 = i2;
                launchIdentity$default(this, context, identityPage, telemetryEventKey4, linkedHashMap, identityOptions3, null, 32, null);
                c0 c0Var2 = flowResult;
                InlineMarker.mark(i);
                Object objB2 = k.B(c0Var2, continuation);
                InlineMarker.mark(i3);
                flowResult2 = (FlowResult) objB2;
                Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult2.getFlow() + " *****", null, null, 12, null);
                if ((flowResult2 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult2, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult2, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult2, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult2, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                    if (flowResult2 instanceof FlowResult.NewslettersSuccess) {
                        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, null, false, null, 62, null);
                        com.disney.id.android.model.NewslettersResult newsletters2 = ((FlowResult.NewslettersSuccess) flowResult2).getNewsletters();
                        Intrinsics.reifiedOperationMarker(i3, "T");
                        return new APIResult(newsletters2, defaultConstructorMarker2);
                    }
                    if (flowResult2 instanceof FlowResult.UserCancelled) {
                        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                        return new APIResult(defaultConstructorMarker2, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
                    }
                    if (flowResult2 instanceof FlowResult.Timeout) {
                        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                        return new APIResult(defaultConstructorMarker2, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
                    }
                    if (!(flowResult2 instanceof FlowResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    FlowResult.Error error2 = (FlowResult.Error) flowResult2;
                    Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey4, error2.getCategory(), error2.getCode(), error2.getData(), false, null, 48, null);
                    return new APIResult(defaultConstructorMarker2, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error2.getCode())));
                }
                getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey4);
                guest = getSession$IdentitySDK_release().guest();
                if (guest != null) {
                    defaultConstructorMarkerExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
                }
                if (defaultConstructorMarkerExposedCopy$IdentitySDK_release != null) {
                    defaultConstructorMarkerExposedCopy$IdentitySDK_release = defaultConstructorMarker2;
                    Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, null, false, null, 62, null);
                    GuestResult guestResult4 = new GuestResult(defaultConstructorMarkerExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess);
                    Intrinsics.reifiedOperationMarker(i3, "T");
                    return new APIResult(guestResult4, defaultConstructorMarker2);
                }
                defaultConstructorMarkerExposedCopy$IdentitySDK_release = defaultConstructorMarker2;
                if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                    str2 = BridgeResult.PROFILE_FAILURE;
                } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                    str2 = BridgeResult.REAUTH_FAILURE;
                } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                    str2 = BridgeResult.REGISTER_FAILURE;
                } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                    str2 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                } else {
                    str2 = r1;
                }
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str2 + ")", false, null, 48, null);
                return new APIResult(defaultConstructorMarker2, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
            }
            if (identityOptions3 != 0 || (displayOptions = identityOptions3.getDisplayOptions()) == null) {
                platform = defaultConstructorMarker;
            } else {
                platform = displayOptions.getPlatform();
            }
            if (platform == null) {
                if (identityOptions3 != 0) {
                    suppressCreateAccount$IdentitySDK_release = identityOptions3.getSuppressCreateAccount$IdentitySDK_release();
                } else {
                    suppressCreateAccount$IdentitySDK_release = defaultConstructorMarker;
                }
                if (suppressCreateAccount$IdentitySDK_release == null) {
                    str4 = "suppressCreateAccount and ";
                } else {
                    str4 = "";
                }
                String str6 = str4 + "platform is required in DisplayOptions for launch calls";
                Telemetry telemetry$IdentitySDK_release = identity.getTelemetry$IdentitySDK_release();
                TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                if (identityOptions3 != 0) {
                    suppressCreateAccount$IdentitySDK_release2 = identityOptions3.getSuppressCreateAccount$IdentitySDK_release();
                } else {
                    suppressCreateAccount$IdentitySDK_release2 = defaultConstructorMarker;
                }
                Telemetry.finishEvent$default(telemetry$IdentitySDK_release, telemetryEventKey3, telemetryErrorCategory, telemetryErrorCode, "missing(platform" + (suppressCreateAccount$IdentitySDK_release2 == null ? ",suppressCreateAccount" : "") + r3, false, null, 48, null);
                return new APIResult(defaultConstructorMarker, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str6), i2, defaultConstructorMarker);
            }
            telemetryEventKey5 = telemetryEventKey3;
            if (identityOptions3.getSuppressCreateAccount$IdentitySDK_release() == null) {
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                return new APIResult(defaultConstructorMarker, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), i2, defaultConstructorMarker);
            }
            LaunchDSLFlow dslFlowType = identityPage.getDslFlowType();
            InlineMarker.mark(i);
            i4 = i2;
            Object objBeginUXProxyFlow = identity.beginUXProxyFlow(dslFlowType, telemetryEventKey5, identityOptions3, uXProxy, continuation);
            InlineMarker.mark(i4);
            flowResult3 = (FlowResult) objBeginUXProxyFlow;
            Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult3.getFlow() + r5, null, null, 12, null);
            if ((flowResult3 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult3, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                if (flowResult3 instanceof FlowResult.NewslettersSuccess) {
                    Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, null, null, null, false, null, 62, null);
                    com.disney.id.android.model.NewslettersResult newsletters3 = ((FlowResult.NewslettersSuccess) flowResult3).getNewsletters();
                    Intrinsics.reifiedOperationMarker(i4, "T");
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
                defaultConstructorMarkerExposedCopy$IdentitySDK_release2 = guest2.exposedCopy$IdentitySDK_release();
            } else {
                defaultConstructorMarkerExposedCopy$IdentitySDK_release2 = defaultConstructorMarker;
            }
            if (defaultConstructorMarkerExposedCopy$IdentitySDK_release2 != null) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, null, null, null, false, null, 62, null);
                GuestResult guestResult5 = new GuestResult(defaultConstructorMarkerExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess);
                Intrinsics.reifiedOperationMarker(i4, "T");
                return new APIResult(guestResult5, defaultConstructorMarker);
            }
            if (flowResult3 instanceof FlowResult.ProfileSuccess) {
                str3 = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                str3 = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                str3 = BridgeResult.REGISTER_FAILURE;
            } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                str3 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
            } else {
                str3 = BridgeResult.LOGIN_FAILURE;
            }
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str3 + ")", false, null, 48, null);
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
            String str7 = newsletters4.getPromotionId().length() == 0 ? "missing(promotionid)" : "invalid(promotionid)";
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_PROMOTION_ID, str7, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_PROMOTION_ID, str7));
        }
        telemetryEventKey = telemetryEventKeyStartEvent$default;
        linkedHashMap.put("promotionId", newsletters4.getPromotionId());
        telemetryEventKey2 = telemetryEventKey;
        if (identityOptions3 != null) {
            linkedHashMap.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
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
            linkedHashMap.put(TWDC_AUTH_OPTIONS_KEY, json);
            Unit unit5 = Unit.INSTANCE;
        }
        boolean z3 = z;
        if (uXProxy != null) {
            i = 0;
            telemetryEventKey3 = telemetryEventKey2;
            defaultConstructorMarker = null;
            i2 = 1;
        } else {
            i = 0;
            telemetryEventKey3 = telemetryEventKey2;
            defaultConstructorMarker = null;
            i2 = 1;
        }
        if (identity.shouldUseUXProxy(uXProxy, telemetryEventKey3)) {
            telemetryEventKey4 = telemetryEventKey3;
            defaultConstructorMarker2 = defaultConstructorMarker;
            i3 = i2;
            launchIdentity$default(this, context, identityPage, telemetryEventKey4, linkedHashMap, identityOptions3, null, 32, null);
            c0 c0Var3 = flowResult;
            InlineMarker.mark(i);
            Object objB3 = k.B(c0Var3, continuation);
            InlineMarker.mark(i3);
            flowResult2 = (FlowResult) objB3;
            Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult2.getFlow() + " *****", null, null, 12, null);
            if (flowResult2 instanceof FlowResult.LoginSuccess) {
            }
            getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey4);
            guest = getSession$IdentitySDK_release().guest();
            if (guest != null) {
                defaultConstructorMarkerExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
            }
            if (defaultConstructorMarkerExposedCopy$IdentitySDK_release != null) {
                defaultConstructorMarkerExposedCopy$IdentitySDK_release = defaultConstructorMarker2;
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, null, false, null, 62, null);
                GuestResult guestResult6 = new GuestResult(defaultConstructorMarkerExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess);
                Intrinsics.reifiedOperationMarker(i3, "T");
                return new APIResult(guestResult6, defaultConstructorMarker2);
            }
            defaultConstructorMarkerExposedCopy$IdentitySDK_release = defaultConstructorMarker2;
            if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                str2 = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                str2 = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                str2 = BridgeResult.REGISTER_FAILURE;
            } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                str2 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
            } else {
                str2 = r1;
            }
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str2 + ")", false, null, 48, null);
            return new APIResult(defaultConstructorMarker2, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
        }
        if (identityOptions3 != 0) {
            platform = defaultConstructorMarker;
        } else {
            platform = defaultConstructorMarker;
        }
        if (platform == null) {
            if (identityOptions3 != 0) {
                suppressCreateAccount$IdentitySDK_release = identityOptions3.getSuppressCreateAccount$IdentitySDK_release();
            } else {
                suppressCreateAccount$IdentitySDK_release = defaultConstructorMarker;
            }
            if (suppressCreateAccount$IdentitySDK_release == null) {
                str4 = "suppressCreateAccount and ";
            } else {
                str4 = "";
            }
            String str8 = str4 + "platform is required in DisplayOptions for launch calls";
            Telemetry telemetry$IdentitySDK_release2 = identity.getTelemetry$IdentitySDK_release();
            TelemetryErrorCategory telemetryErrorCategory2 = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
            TelemetryErrorCode telemetryErrorCode2 = TelemetryErrorCode.ERROR_CODE_UXPROXY;
            if (identityOptions3 != 0) {
                suppressCreateAccount$IdentitySDK_release2 = identityOptions3.getSuppressCreateAccount$IdentitySDK_release();
            } else {
                suppressCreateAccount$IdentitySDK_release2 = defaultConstructorMarker;
            }
            if (suppressCreateAccount$IdentitySDK_release2 == null) {
            }
            Telemetry.finishEvent$default(telemetry$IdentitySDK_release2, telemetryEventKey3, telemetryErrorCategory2, telemetryErrorCode2, "missing(platform" + (suppressCreateAccount$IdentitySDK_release2 == null ? ",suppressCreateAccount" : "") + r3, false, null, 48, null);
            return new APIResult(defaultConstructorMarker, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str8), i2, defaultConstructorMarker);
        }
        telemetryEventKey5 = telemetryEventKey3;
        if (identityOptions3.getSuppressCreateAccount$IdentitySDK_release() == null) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
            return new APIResult(defaultConstructorMarker, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), i2, defaultConstructorMarker);
        }
        LaunchDSLFlow dslFlowType2 = identityPage.getDslFlowType();
        InlineMarker.mark(i);
        i4 = i2;
        Object objBeginUXProxyFlow2 = identity.beginUXProxyFlow(dslFlowType2, telemetryEventKey5, identityOptions3, uXProxy, continuation);
        InlineMarker.mark(i4);
        flowResult3 = (FlowResult) objBeginUXProxyFlow2;
        Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult3.getFlow() + r5, null, null, 12, null);
        if (flowResult3 instanceof FlowResult.LoginSuccess) {
        }
        getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey5);
        guest2 = getSession$IdentitySDK_release().guest();
        if (guest2 != null) {
            defaultConstructorMarkerExposedCopy$IdentitySDK_release2 = guest2.exposedCopy$IdentitySDK_release();
        } else {
            defaultConstructorMarkerExposedCopy$IdentitySDK_release2 = defaultConstructorMarker;
        }
        if (defaultConstructorMarkerExposedCopy$IdentitySDK_release2 != null) {
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, null, null, null, false, null, 62, null);
            GuestResult guestResult7 = new GuestResult(defaultConstructorMarkerExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess);
            Intrinsics.reifiedOperationMarker(i4, "T");
            return new APIResult(guestResult7, defaultConstructorMarker);
        }
        if (flowResult3 instanceof FlowResult.ProfileSuccess) {
            str3 = BridgeResult.PROFILE_FAILURE;
        } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
            str3 = BridgeResult.REAUTH_FAILURE;
        } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
            str3 = BridgeResult.REGISTER_FAILURE;
        } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
            str3 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
        } else {
            str3 = BridgeResult.LOGIN_FAILURE;
        }
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str3 + ")", false, null, 48, null);
        return new APIResult(defaultConstructorMarker, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:169:0x0701  */
    /* JADX WARN: Code duplicated, block: B:172:0x0710  */
    /* JADX WARN: Code duplicated, block: B:176:0x071d  */
    /* JADX WARN: Code duplicated, block: B:178:0x0720 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x0722  */
    /* JADX WARN: Code duplicated, block: B:180:0x0727  */
    /* JADX WARN: Code duplicated, block: B:182:0x072a  */
    /* JADX WARN: Code duplicated, block: B:183:0x072d  */
    /* JADX WARN: Code duplicated, block: B:186:0x0749  */
    /* JADX WARN: Code duplicated, block: B:187:0x074e  */
    /* JADX WARN: Code duplicated, block: B:189:0x0751  */
    /* JADX WARN: Code duplicated, block: B:192:0x078f  */
    /* JADX WARN: Code duplicated, block: B:194:0x0797  */
    /* JADX WARN: Code duplicated, block: B:196:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:227:0x093e  */
    /* JADX WARN: Code duplicated, block: B:228:0x0943  */
    /* JADX WARN: Code duplicated, block: B:230:0x0946  */
    /* JADX WARN: Code duplicated, block: B:232:0x0978  */
    /* JADX WARN: Code duplicated, block: B:234:0x097e  */
    /* JADX WARN: Code duplicated, block: B:235:0x0981  */
    /* JADX WARN: Code duplicated, block: B:237:0x0985  */
    /* JADX WARN: Code duplicated, block: B:238:0x0988  */
    /* JADX WARN: Code duplicated, block: B:240:0x098c  */
    /* JADX WARN: Code duplicated, block: B:241:0x098f  */
    /* JADX WARN: Code duplicated, block: B:243:0x0993  */
    /* JADX WARN: Code duplicated, block: B:244:0x0996  */
    /* JADX WARN: Code duplicated, block: B:247:0x09da  */
    /* JADX WARN: Code duplicated, block: B:278:0x0b63  */
    /* JADX WARN: Code duplicated, block: B:279:0x0b68  */
    /* JADX WARN: Code duplicated, block: B:281:0x0b6b  */
    /* JADX WARN: Code duplicated, block: B:283:0x0b9d  */
    /* JADX WARN: Code duplicated, block: B:285:0x0ba3  */
    /* JADX WARN: Code duplicated, block: B:286:0x0ba6  */
    /* JADX WARN: Code duplicated, block: B:288:0x0baa  */
    /* JADX WARN: Code duplicated, block: B:289:0x0bad  */
    /* JADX WARN: Code duplicated, block: B:291:0x0bb1  */
    /* JADX WARN: Code duplicated, block: B:292:0x0bb4  */
    /* JADX WARN: Code duplicated, block: B:294:0x0bb8  */
    /* JADX WARN: Code duplicated, block: B:295:0x0bbb  */
    /* JADX WARN: Code duplicated, block: B:92:0x0306  */
    /* JADX WARN: Code duplicated, block: B:93:0x030b  */
    /* JADX WARN: Instruction removed from duplicated block: B:196:0x07cb, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:247:0x09da, please report this as an issue */
    static /* synthetic */ Object launchInnerFlow$default(Identity identity, Context context, IdentityPage identityPage, EventAction eventAction, IdentityOptions identityOptions, UXProxy uXProxy, String str, Continuation continuation, int i, Object obj) throws Throwable {
        TelemetryEventKey telemetryEventKey;
        TelemetryEventKey telemetryEventKey2;
        boolean z;
        Gson gsonCreateStandardGson$default;
        TelemetryEventKey telemetryEventKey3;
        int i2;
        TelemetryEventKey telemetryEventKey4;
        int i3;
        FlowResult flowResult2;
        com.disney.id.android.core.guest.Guest guest;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release;
        String str2;
        PlatformExperience platform;
        TelemetryEventKey telemetryEventKey5;
        FlowResult flowResult3;
        com.disney.id.android.core.guest.Guest guest2;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release2;
        String str3;
        Boolean suppressCreateAccount$IdentitySDK_release;
        String str4;
        Boolean suppressCreateAccount$IdentitySDK_release2;
        IdentityOptions.DisplayOptions displayOptions;
        String str5;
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
        Identity identity2 = identity;
        IdentityOptions identityOptions2 = (i & 8) != 0 ? null : identityOptions;
        UXProxy uXProxy2 = (i & 16) != 0 ? null : uXProxy;
        Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, (i & 32) != 0 ? "" : str, null, null, 12, null);
        IdentityOptions defaultOptions = identity2.getDefaultOptions();
        IdentityOptions identityOptions3 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions2)) == null) ? identityOptions2 : identityOptionsMerge$IdentitySDK_release;
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identity2.getTelemetry$IdentitySDK_release(), null, eventAction, "loginValueProvided(" + ((identityOptions3 != null ? identityOptions3.getLoginValue() : null) != null) + ")", null, null, false, null, identityOptions3, 121, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        identity2.getBiometrics$IdentitySDK_release().setBiometricBypassCancelled(false);
        identity2.getBiometrics$IdentitySDK_release().setBiometricAuthenticated(false);
        IdentitySDKError identitySDKErrorCheckLoginState = identity2.checkLoginState(identityPage, telemetryEventKeyStartEvent$default);
        if (identitySDKErrorCheckLoginState != null) {
            return new APIResult(null, identitySDKErrorCheckLoginState);
        }
        if (!(identityPage instanceof IdentityPage.Newsletters)) {
            telemetryEventKey = telemetryEventKeyStartEvent$default;
            if (identityPage instanceof IdentityPage.EmailVerification) {
                com.disney.id.android.core.guest.Guest guest3 = identity2.getSession$IdentitySDK_release().guest();
                if (guest3 == null) {
                    Stumper.e$default(identity2.getStumper$IdentitySDK_release(), TAG, "Missing guest", null, null, 12, null);
                    Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(guest)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "missing(guest)"));
                }
                com.disney.id.android.core.guest.Profile profile2 = guest3.getProfile();
                if (profile2 == null) {
                    Stumper.e$default(identity2.getStumper$IdentitySDK_release(), TAG, "Missing profile", null, null, 12, null);
                    Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(profile)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "missing(profile)"));
                }
                if (Intrinsics.areEqual(profile2.getEmailVerified(), Boolean.TRUE)) {
                    Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
                    GuestResult guestResult = new GuestResult(guest3.exposedCopy$IdentitySDK_release(), false);
                    Intrinsics.reifiedOperationMarker(1, "T");
                    return new APIResult(guestResult, null);
                }
                if (profile2.getAgeBand() == com.disney.id.android.model.AgeBand.CHILD) {
                    Stumper.d$default(identity2.getStumper$IdentitySDK_release(), TAG, "Guest's age band is CHILD, terminating email verification", null, null, 12, null);
                    Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_AGE_GATED, null, false, null, 56, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.AGE_GATED, "ageBand(\"CHILD\")"));
                }
            } else {
                telemetryEventKey2 = telemetryEventKey;
                z = (identityPage instanceof IdentityPage.IdentityFlow) || Intrinsics.areEqual(identityPage, IdentityPage.Reauth.INSTANCE);
            }
            if (identityOptions3 != null && (displayOptions2 = identityOptions3.getDisplayOptions()) != null && (darkTheme = displayOptions2.getDarkTheme()) != null) {
                linkedHashMap.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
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
                linkedHashMap.put(TWDC_AUTH_OPTIONS_KEY, json);
                Unit unit2 = Unit.INSTANCE;
            }
            if (uXProxy2 != null && z && identity2.shouldAttemptBypassAuthUI(telemetryEventKey2)) {
                com.disney.id.android.core.biometrics.BiometricSupport biometrics$IdentitySDK_release = identity2.getBiometrics$IdentitySDK_release();
                InlineMarker.mark(0);
                Object objBypassAuthUI = biometrics$IdentitySDK_release.bypassAuthUI(context, telemetryEventKey2, continuation);
                InlineMarker.mark(1);
                BiometricBypassResult biometricBypassResult = (BiometricBypassResult) objBypassAuthUI;
                if (biometricBypassResult instanceof BiometricBypassResult.Authenticated) {
                    TelemetryEventKey telemetryEventKey7 = telemetryEventKey2;
                    Telemetry.appendCodes$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, null, null, "bypass(success)", null, null, 54, null);
                    Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "Successfully bypassed Auth UI with biometrics", null, null, 12, null);
                    FlowResult.LoginSuccess loginSuccess = FlowResult.LoginSuccess.INSTANCE;
                    Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + loginSuccess.getFlow() + " *****", null, null, 12, null);
                    identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey7);
                    com.disney.id.android.core.guest.Guest guest4 = identity.getSession$IdentitySDK_release().guest();
                    com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release3 = guest4 != null ? guest4.exposedCopy$IdentitySDK_release() : null;
                    if (guestExposedCopy$IdentitySDK_release3 != null) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, null, null, null, false, null, 62, null);
                        GuestResult guestResult2 = new GuestResult(guestExposedCopy$IdentitySDK_release3, false);
                        Intrinsics.reifiedOperationMarker(1, "T");
                        return new APIResult(guestResult2, null);
                    }
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + BridgeResult.LOGIN_FAILURE + ")", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
                }
                TelemetryEventKey telemetryEventKey8 = telemetryEventKey2;
                if (biometricBypassResult instanceof BiometricBypassResult.PromptPpu) {
                    Telemetry.appendCodes$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey8, null, null, "bypass(prompt_ppu)", null, null, 54, null);
                    Stumper.w$default(identity.getStumper$IdentitySDK_release(), TAG, "Biometric bypass requires PPU, launching Auth UI", null, null, 12, null);
                    identity.launchIdentity(context, IdentityPage.Ppu.INSTANCE, telemetryEventKey8, linkedHashMap, identityOptions3, ((BiometricBypassResult.PromptPpu) biometricBypassResult).getPpuResponseData());
                    c0 c0Var = flowResult;
                    InlineMarker.mark(0);
                    Object objB = k.B(c0Var, continuation);
                    InlineMarker.mark(1);
                    FlowResult flowResult4 = (FlowResult) objB;
                    Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult4.getFlow() + " *****", null, null, 12, null);
                    if ((flowResult4 instanceof FlowResult.LoginSuccess) || Intrinsics.areEqual(flowResult4, FlowResult.ProfileSuccess.INSTANCE) || Intrinsics.areEqual(flowResult4, FlowResult.ReauthSuccess.INSTANCE) || Intrinsics.areEqual(flowResult4, FlowResult.RegisterSuccess.INSTANCE) || Intrinsics.areEqual(flowResult4, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                        identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey8);
                        com.disney.id.android.core.guest.Guest guest5 = identity.getSession$IdentitySDK_release().guest();
                        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release4 = guest5 != null ? guest5.exposedCopy$IdentitySDK_release() : null;
                        if (guestExposedCopy$IdentitySDK_release4 != null) {
                            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey8, null, null, null, false, null, 62, null);
                            telemetryEventKey8 = telemetryEventKey8;
                            GuestResult guestResult3 = new GuestResult(guestExposedCopy$IdentitySDK_release4, flowResult4 instanceof FlowResult.RegisterSuccess);
                            Intrinsics.reifiedOperationMarker(1, "T");
                            aPIResult = new APIResult(guestResult3, null);
                            telemetryEventKey6 = telemetryEventKey8;
                        } else {
                            if (flowResult4 instanceof FlowResult.ProfileSuccess) {
                                str5 = BridgeResult.PROFILE_FAILURE;
                            } else if (flowResult4 instanceof FlowResult.ReauthSuccess) {
                                str5 = BridgeResult.REAUTH_FAILURE;
                            } else if (flowResult4 instanceof FlowResult.RegisterSuccess) {
                                str5 = BridgeResult.REGISTER_FAILURE;
                            } else {
                                str5 = flowResult4 instanceof FlowResult.EmailVerificationSuccess ? BridgeResult.EMAIL_VERIFICATION_FAILURE : BridgeResult.LOGIN_FAILURE;
                            }
                            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str5 + ")", false, null, 48, null);
                            telemetryEventKey6 = telemetryEventKey8;
                            aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
                        }
                    } else {
                        if (flowResult4 instanceof FlowResult.NewslettersSuccess) {
                            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey8, null, null, null, false, null, 62, null);
                            com.disney.id.android.model.NewslettersResult newsletters = ((FlowResult.NewslettersSuccess) flowResult4).getNewsletters();
                            Intrinsics.reifiedOperationMarker(1, "T");
                            aPIResult = new APIResult(newsletters, null);
                        } else if (flowResult4 instanceof FlowResult.UserCancelled) {
                            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                            aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
                        } else if (flowResult4 instanceof FlowResult.Timeout) {
                            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                            aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
                        } else {
                            if (!(flowResult4 instanceof FlowResult.Error)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            FlowResult.Error error = (FlowResult.Error) flowResult4;
                            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey8, error.getCategory(), error.getCode(), error.getData(), false, null, 48, null);
                            aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error.getCode())));
                            telemetryEventKey6 = telemetryEventKey8;
                        }
                        telemetryEventKey6 = telemetryEventKey8;
                    }
                    if (aPIResult.getError() != null) {
                        identity.getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.tokenKey(identity.getIdentityConfig$IdentitySDK_release()), telemetryEventKey6);
                    }
                    Unit unit3 = Unit.INSTANCE;
                    return aPIResult;
                }
                i2 = 1;
                identity2 = identity;
                if (!(biometricBypassResult instanceof BiometricBypassResult.PromptStandardUI)) {
                    throw new NoWhenBranchMatchedException();
                }
                Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey8, null, null, "bypass(failed)", null, null, 54, null);
                telemetryEventKey3 = telemetryEventKey8;
                Stumper.w$default(identity2.getStumper$IdentitySDK_release(), TAG, "Biometric bypass failed, launching Auth UI", null, null, 12, null);
            } else {
                telemetryEventKey3 = telemetryEventKey2;
                i2 = 1;
            }
            if (identity2.shouldUseUXProxy(uXProxy2, telemetryEventKey3)) {
                telemetryEventKey4 = telemetryEventKey3;
                i3 = i2;
                launchIdentity$default(identity, context, identityPage, telemetryEventKey4, linkedHashMap, identityOptions3, null, 32, null);
                c0 c0Var2 = flowResult;
                InlineMarker.mark(0);
                Object objB2 = k.B(c0Var2, continuation);
                InlineMarker.mark(i3);
                flowResult2 = (FlowResult) objB2;
                Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult2.getFlow() + " *****", null, null, 12, null);
                if ((flowResult2 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult2, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult2, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult2, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult2, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                    if (flowResult2 instanceof FlowResult.NewslettersSuccess) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, null, false, null, 62, null);
                        com.disney.id.android.model.NewslettersResult newsletters2 = ((FlowResult.NewslettersSuccess) flowResult2).getNewsletters();
                        Intrinsics.reifiedOperationMarker(i3, "T");
                        return new APIResult(newsletters2, null);
                    }
                    if (flowResult2 instanceof FlowResult.UserCancelled) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
                    }
                    if (flowResult2 instanceof FlowResult.Timeout) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
                    }
                    if (!(flowResult2 instanceof FlowResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    FlowResult.Error error2 = (FlowResult.Error) flowResult2;
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, error2.getCategory(), error2.getCode(), error2.getData(), false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error2.getCode())));
                }
                identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey4);
                guest = identity.getSession$IdentitySDK_release().guest();
                if (guest != null) {
                    guestExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
                } else {
                    guestExposedCopy$IdentitySDK_release = null;
                }
                if (guestExposedCopy$IdentitySDK_release != null) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, null, false, null, 62, null);
                    GuestResult guestResult4 = new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess);
                    Intrinsics.reifiedOperationMarker(i3, "T");
                    return new APIResult(guestResult4, null);
                }
                if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                    str2 = BridgeResult.PROFILE_FAILURE;
                } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                    str2 = BridgeResult.REAUTH_FAILURE;
                } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                    str2 = BridgeResult.REGISTER_FAILURE;
                } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                    str2 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                } else {
                    str2 = r9;
                }
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str2 + ")", false, null, 48, null);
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
                    str4 = "suppressCreateAccount and ";
                } else {
                    str4 = "";
                }
                String str6 = str4 + "platform is required in DisplayOptions for launch calls";
                Telemetry telemetry$IdentitySDK_release = identity2.getTelemetry$IdentitySDK_release();
                TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                if (identityOptions3 != null) {
                    suppressCreateAccount$IdentitySDK_release2 = identityOptions3.getSuppressCreateAccount$IdentitySDK_release();
                } else {
                    suppressCreateAccount$IdentitySDK_release2 = null;
                }
                Telemetry.finishEvent$default(telemetry$IdentitySDK_release, telemetryEventKey3, telemetryErrorCategory, telemetryErrorCode, "missing(platform" + (suppressCreateAccount$IdentitySDK_release2 == null ? ",suppressCreateAccount" : "") + r1, false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str6), i2, null);
            }
            telemetryEventKey5 = telemetryEventKey3;
            if (identityOptions3.getSuppressCreateAccount$IdentitySDK_release() == null) {
                Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), i2, null);
            }
            LaunchDSLFlow dslFlowType = identityPage.getDslFlowType();
            InlineMarker.mark(0);
            Object objBeginUXProxyFlow = identity2.beginUXProxyFlow(dslFlowType, telemetryEventKey5, identityOptions3, uXProxy2, continuation);
            InlineMarker.mark(i2);
            flowResult3 = (FlowResult) objBeginUXProxyFlow;
            Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult3.getFlow() + r4, null, null, 12, null);
            if ((flowResult3 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult3, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                if (flowResult3 instanceof FlowResult.NewslettersSuccess) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, null, null, null, false, null, 62, null);
                    com.disney.id.android.model.NewslettersResult newsletters3 = ((FlowResult.NewslettersSuccess) flowResult3).getNewsletters();
                    Intrinsics.reifiedOperationMarker(i2, "T");
                    return new APIResult(newsletters3, null);
                }
                if (flowResult3 instanceof FlowResult.UserCancelled) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
                }
                if (flowResult3 instanceof FlowResult.Timeout) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
                }
                if (!(flowResult3 instanceof FlowResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                FlowResult.Error error3 = (FlowResult.Error) flowResult3;
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, error3.getCategory(), error3.getCode(), error3.getData(), false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error3.getCode())));
            }
            identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey5);
            guest2 = identity.getSession$IdentitySDK_release().guest();
            if (guest2 != null) {
                guestExposedCopy$IdentitySDK_release2 = guest2.exposedCopy$IdentitySDK_release();
            } else {
                guestExposedCopy$IdentitySDK_release2 = null;
            }
            if (guestExposedCopy$IdentitySDK_release2 != null) {
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, null, null, null, false, null, 62, null);
                GuestResult guestResult5 = new GuestResult(guestExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess);
                Intrinsics.reifiedOperationMarker(i2, "T");
                return new APIResult(guestResult5, null);
            }
            if (flowResult3 instanceof FlowResult.ProfileSuccess) {
                str3 = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                str3 = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                str3 = BridgeResult.REGISTER_FAILURE;
            } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                str3 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
            } else {
                str3 = BridgeResult.LOGIN_FAILURE;
            }
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str3 + r1, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
        }
        com.disney.id.android.core.guest.Guest guest6 = identity2.getSession$IdentitySDK_release().guest();
        if (guest6 == null || (profile = guest6.getProfile()) == null || (ageBand = profile.getAgeBand()) == null) {
            ageBand = com.disney.id.android.model.AgeBand.ADULT;
        }
        IdentityPage.Newsletters newsletters4 = (IdentityPage.Newsletters) identityPage;
        if (newsletters4.getPromotionId().length() == 0 || !identity2.getSiteConfigHolder$IdentitySDK_release().hasPromotionId(ageBand, newsletters4.getPromotionId())) {
            Stumper.d$default(identity2.getStumper$IdentitySDK_release(), TAG, "newsletters: " + ageBand, null, null, 12, null);
            Stumper.e$default(identity2.getStumper$IdentitySDK_release(), TAG, "Missing promotion id", null, null, 12, null);
            String str7 = newsletters4.getPromotionId().length() == 0 ? "missing(promotionid)" : "invalid(promotionid)";
            Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_PROMOTION_ID, str7, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.INVALID_PROMOTION_ID, str7));
        }
        telemetryEventKey = telemetryEventKeyStartEvent$default;
        linkedHashMap.put("promotionId", newsletters4.getPromotionId());
        telemetryEventKey2 = telemetryEventKey;
        if (identityOptions3 != null) {
            linkedHashMap.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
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
            linkedHashMap.put(TWDC_AUTH_OPTIONS_KEY, json);
            Unit unit5 = Unit.INSTANCE;
        }
        if (uXProxy2 != null) {
            telemetryEventKey3 = telemetryEventKey2;
            i2 = 1;
        } else {
            telemetryEventKey3 = telemetryEventKey2;
            i2 = 1;
        }
        if (identity2.shouldUseUXProxy(uXProxy2, telemetryEventKey3)) {
            telemetryEventKey4 = telemetryEventKey3;
            i3 = i2;
            launchIdentity$default(identity, context, identityPage, telemetryEventKey4, linkedHashMap, identityOptions3, null, 32, null);
            c0 c0Var3 = flowResult;
            InlineMarker.mark(0);
            Object objB3 = k.B(c0Var3, continuation);
            InlineMarker.mark(i3);
            flowResult2 = (FlowResult) objB3;
            Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult2.getFlow() + " *****", null, null, 12, null);
            if (flowResult2 instanceof FlowResult.LoginSuccess) {
            }
            identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey4);
            guest = identity.getSession$IdentitySDK_release().guest();
            if (guest != null) {
                guestExposedCopy$IdentitySDK_release = guest.exposedCopy$IdentitySDK_release();
            } else {
                guestExposedCopy$IdentitySDK_release = null;
            }
            if (guestExposedCopy$IdentitySDK_release != null) {
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, null, false, null, 62, null);
                GuestResult guestResult6 = new GuestResult(guestExposedCopy$IdentitySDK_release, flowResult2 instanceof FlowResult.RegisterSuccess);
                Intrinsics.reifiedOperationMarker(i3, "T");
                return new APIResult(guestResult6, null);
            }
            if (flowResult2 instanceof FlowResult.ProfileSuccess) {
                str2 = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                str2 = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                str2 = BridgeResult.REGISTER_FAILURE;
            } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                str2 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
            } else {
                str2 = r9;
            }
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str2 + ")", false, null, 48, null);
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
                str4 = "suppressCreateAccount and ";
            } else {
                str4 = "";
            }
            String str8 = str4 + "platform is required in DisplayOptions for launch calls";
            Telemetry telemetry$IdentitySDK_release2 = identity2.getTelemetry$IdentitySDK_release();
            TelemetryErrorCategory telemetryErrorCategory2 = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
            TelemetryErrorCode telemetryErrorCode2 = TelemetryErrorCode.ERROR_CODE_UXPROXY;
            if (identityOptions3 != null) {
                suppressCreateAccount$IdentitySDK_release2 = identityOptions3.getSuppressCreateAccount$IdentitySDK_release();
            } else {
                suppressCreateAccount$IdentitySDK_release2 = null;
            }
            if (suppressCreateAccount$IdentitySDK_release2 == null) {
            }
            Telemetry.finishEvent$default(telemetry$IdentitySDK_release2, telemetryEventKey3, telemetryErrorCategory2, telemetryErrorCode2, "missing(platform" + (suppressCreateAccount$IdentitySDK_release2 == null ? ",suppressCreateAccount" : "") + r1, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str8), i2, null);
        }
        telemetryEventKey5 = telemetryEventKey3;
        if (identityOptions3.getSuppressCreateAccount$IdentitySDK_release() == null) {
            Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), i2, null);
        }
        LaunchDSLFlow dslFlowType2 = identityPage.getDslFlowType();
        InlineMarker.mark(0);
        Object objBeginUXProxyFlow2 = identity2.beginUXProxyFlow(dslFlowType2, telemetryEventKey5, identityOptions3, uXProxy2, continuation);
        InlineMarker.mark(i2);
        flowResult3 = (FlowResult) objBeginUXProxyFlow2;
        Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult3.getFlow() + r4, null, null, 12, null);
        if (flowResult3 instanceof FlowResult.LoginSuccess) {
        }
        identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey5);
        guest2 = identity.getSession$IdentitySDK_release().guest();
        if (guest2 != null) {
            guestExposedCopy$IdentitySDK_release2 = guest2.exposedCopy$IdentitySDK_release();
        } else {
            guestExposedCopy$IdentitySDK_release2 = null;
        }
        if (guestExposedCopy$IdentitySDK_release2 != null) {
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, null, null, null, false, null, 62, null);
            GuestResult guestResult7 = new GuestResult(guestExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess);
            Intrinsics.reifiedOperationMarker(i2, "T");
            return new APIResult(guestResult7, null);
        }
        if (flowResult3 instanceof FlowResult.ProfileSuccess) {
            str3 = BridgeResult.PROFILE_FAILURE;
        } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
            str3 = BridgeResult.REAUTH_FAILURE;
        } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
            str3 = BridgeResult.REGISTER_FAILURE;
        } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
            str3 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
        } else {
            str3 = BridgeResult.LOGIN_FAILURE;
        }
        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str3 + r1, false, null, 48, null);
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

    public static /* synthetic */ Object setEditableProfileFields$default(Identity identity, List list, IdentityOptions identityOptions, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            identityOptions = null;
        }
        return identity.setEditableProfileFields((List<EditableProfileField>) list, identityOptions, (Continuation<? super APIResult<com.disney.id.android.core.guest.Guest>>) continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:48:0x0200  */
    /* JADX WARN: Code duplicated, block: B:50:0x0206  */
    /* JADX WARN: Code duplicated, block: B:52:0x0225  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x01b9, please report this as an issue */
    public final Object setEditableProfileFieldsInternal(Map<String, ? extends Object> map, IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey, Continuation<? super APIResult<com.disney.id.android.core.guest.Guest>> continuation) {
        C01871 c01871;
        TelemetryEventKey telemetryEventKey2;
        Map<String, ? extends Object> map2;
        TelemetryEventKey telemetryEventKey3;
        ServiceGuestResult serviceGuestResult;
        InternalSDKError error;
        com.disney.id.android.core.guest.Guest guest;
        IdentityOptions identityOptions2 = identityOptions;
        if (continuation instanceof C01871) {
            c01871 = (C01871) continuation;
            int i = c01871.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01871.label = i - Integer.MIN_VALUE;
            } else {
                c01871 = new C01871(continuation);
            }
        } else {
            c01871 = new C01871(continuation);
        }
        Object objUpdateGuest = c01871.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01871.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objUpdateGuest);
            if (!getSession$IdentitySDK_release().isLoggedIn()) {
                Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "setEditableProfileFields failed - Not logged in", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, null, false, null, 56, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "NOT_LOGGED_IN"));
            }
            com.disney.id.android.session.Session session$IdentitySDK_release = getSession$IdentitySDK_release();
            c01871.L$0 = map;
            c01871.L$1 = identityOptions2;
            c01871.L$2 = telemetryEventKey;
            c01871.label = 1;
            Object objRefreshGuest = session$IdentitySDK_release.refreshGuest(identityOptions2, telemetryEventKey, c01871);
            if (objRefreshGuest != coroutine_suspended) {
                telemetryEventKey2 = telemetryEventKey;
                objUpdateGuest = objRefreshGuest;
                map2 = map;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            TelemetryEventKey telemetryEventKey4 = (TelemetryEventKey) c01871.L$2;
            IdentityOptions identityOptions3 = (IdentityOptions) c01871.L$1;
            map2 = (Map) c01871.L$0;
            ResultKt.throwOnFailure(objUpdateGuest);
            telemetryEventKey2 = telemetryEventKey4;
            identityOptions2 = identityOptions3;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TelemetryEventKey telemetryEventKey5 = (TelemetryEventKey) c01871.L$2;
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
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_WRITE_ERROR, "error(" + error + ")", false, null, 48, null);
        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.SERVICE_FAILURE, "An error happened " + error));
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
        c01871.L$0 = SpillingKt.nullOutSpilledVariable(map2);
        c01871.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions2);
        c01871.L$2 = telemetryEventKey2;
        c01871.L$3 = SpillingKt.nullOutSpilledVariable(guest2);
        c01871.L$4 = SpillingKt.nullOutSpilledVariable(etag);
        c01871.L$5 = SpillingKt.nullOutSpilledVariable(mapAuditEditableProfileFields);
        c01871.L$6 = SpillingKt.nullOutSpilledVariable(mapBuildUpdateProfileMap);
        c01871.L$7 = SpillingKt.nullOutSpilledVariable(updateGuestRequest);
        c01871.label = 2;
        objUpdateGuest = session$IdentitySDK_release2.updateGuest(updateGuestRequest, identityOptions2, telemetryEventKey2, c01871);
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
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_WRITE_ERROR, "error(" + error + ")", false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.SERVICE_FAILURE, "An error happened " + error));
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
    public static final Identity shared() {
        return INSTANCE.shared();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    public final boolean shouldAttemptBypassAuthUI(TelemetryEventKey telemetryEventKey) {
        boolean z;
        String str = (String) getSecureStorage$IdentitySDK_release().getOptional(IdentitySession.KEY_SSO_TOKENS, null, String.class, telemetryEventKey);
        String str2 = (String) getSecureStorage$IdentitySDK_release().getOptional(IdentityBiometricSupport.LOGIN_VALUE, null, String.class, telemetryEventKey);
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            z = StringsKt.contains(str, str2, true) && getSiteConfigController$IdentitySDK_release().isBiometricEnabledForClient() && !getBiometrics$IdentitySDK_release().isOptedOut(telemetryEventKey);
        }
        if (telemetryEventKey != null) {
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, "bypass-auth-ui(" + z + ")", null, null, 54, null);
        }
        return z;
    }

    static /* synthetic */ boolean shouldAttemptBypassAuthUI$default(Identity identity, TelemetryEventKey telemetryEventKey, int i, Object obj) {
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        return identity.shouldAttemptBypassAuthUI(telemetryEventKey);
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
    /* JADX WARN: Code duplicated, block: B:46:0x0187  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object streamingInterfaceGetToken(IdentityOptions identityOptions, boolean z, Continuation<? super APIResult<com.disney.id.android.core.token.Token>> continuation) throws NoWhenBranchMatchedException {
        C01891 c01891;
        Identity identity;
        APIResult aPIResult;
        TelemetryEventKey telemetryEventKey;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        if (continuation instanceof C01891) {
            c01891 = (C01891) continuation;
            int i = c01891.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01891.label = i - Integer.MIN_VALUE;
                identity = this;
            } else {
                identity = this;
                c01891 = identity.new C01891(continuation);
            }
        } else {
            identity = this;
            c01891 = identity.new C01891(continuation);
        }
        Object obj = c01891.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01891.label;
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
                c01891.L$0 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c01891.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions2);
                c01891.L$2 = telemetryEventKeyStartEvent$default;
                c01891.Z$0 = z;
                c01891.label = 1;
                Object tokenWithRefreshIfNeeded$IdentitySDK_release = tokenProvider$IdentitySDK_release.getTokenWithRefreshIfNeeded$IdentitySDK_release(telemetryEventKeyStartEvent$default, c01891);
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
        TelemetryEventKey telemetryEventKey2 = (TelemetryEventKey) c01891.L$2;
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
    public final Object attemptRecovery$IdentitySDK_release(TelemetryEventKey telemetryEventKey, Continuation<? super Boolean> continuation) {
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
    public final Object generateMagicLink(String str, List<MagicLinkClaim> list, IdentityOptions identityOptions, Continuation<? super APIResult<MagicLink>> continuation) {
        C01721 c01721;
        Identity identity;
        TelemetryEventKey telemetryEventKey;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        if (continuation instanceof C01721) {
            c01721 = (C01721) continuation;
            int i = c01721.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01721.label = i - Integer.MIN_VALUE;
                identity = this;
            } else {
                identity = this;
                c01721 = identity.new C01721(continuation);
            }
        } else {
            identity = this;
            c01721 = identity.new C01721(continuation);
        }
        C01721 c01722 = c01721;
        Object objGenerateMagicLink = c01722.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01722.label;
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
            c01722.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c01722.L$1 = SpillingKt.nullOutSpilledVariable(list);
            c01722.L$2 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c01722.L$3 = SpillingKt.nullOutSpilledVariable(identityOptions2);
            c01722.L$4 = telemetryEventKeyStartEvent$default;
            c01722.label = 1;
            objGenerateMagicLink = session$IdentitySDK_release.generateMagicLink(str, list, telemetryEventKeyStartEvent$default, identityOptions2, c01722);
            if (objGenerateMagicLink == coroutine_suspended) {
                return coroutine_suspended;
            }
            telemetryEventKey = telemetryEventKeyStartEvent$default;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TelemetryEventKey telemetryEventKey2 = (TelemetryEventKey) c01722.L$4;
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

    public final com.disney.id.android.core.biometrics.BiometricSupport getBiometrics$IdentitySDK_release() {
        com.disney.id.android.core.biometrics.BiometricSupport biometricSupport = this.biometrics;
        if (biometricSupport != null) {
            return biometricSupport;
        }
        Intrinsics.throwUninitializedPropertyAccessException("biometrics");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object getConsentToken(IdentityOptions identityOptions, Continuation<? super APIResult<ConsentToken>> continuation) {
        C01741 c01741;
        Identity identity;
        TelemetryEventKey telemetryEventKey;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        if (continuation instanceof C01741) {
            c01741 = (C01741) continuation;
            int i = c01741.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01741.label = i - Integer.MIN_VALUE;
                identity = this;
            } else {
                identity = this;
                c01741 = identity.new C01741(continuation);
            }
        } else {
            identity = this;
            c01741 = identity.new C01741(continuation);
        }
        Object obj = c01741.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01741.label;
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
            c01741.L$0 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c01741.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions2);
            c01741.L$2 = telemetryEventKeyStartEvent$default;
            c01741.label = 1;
            Object consentToken = session$IdentitySDK_release.getConsentToken(telemetryEventKeyStartEvent$default, identityOptions2, c01741);
            if (consentToken == coroutine_suspended) {
                return coroutine_suspended;
            }
            telemetryEventKey = telemetryEventKeyStartEvent$default;
            obj = consentToken;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TelemetryEventKey telemetryEventKey2 = (TelemetryEventKey) c01741.L$2;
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

    public final IdentityOptions getDefaultOptions() {
        return this._defaultOptions.get();
    }

    public final p0 getDefaultScope$IdentitySDK_release() {
        p0 p0Var = this.defaultScope;
        if (p0Var != null) {
            return p0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("defaultScope");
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

    public final DSLProvider getDslProvider$IdentitySDK_release() {
        DSLProvider dSLProvider = this.dslProvider;
        if (dSLProvider != null) {
            return dSLProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dslProvider");
        return null;
    }

    public final Object getEditableProfileFields(boolean z, IdentityOptions identityOptions, Continuation<? super APIResult<EditableProfileFieldsResult>> continuation) {
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getEditableProfileFields // forceRefresh = " + z, LogCategory.GUEST, null, 8, null);
        IdentityOptions defaultOptions = getDefaultOptions();
        IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
        return getEditableProfileFieldsInternal(z, identityOptions2, Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_GET_EDITABLE_PROFILE_FIELDS, null, null, null, false, null, identityOptions2, 125, null), continuation);
    }

    public final h0<IdentityEvent> getEventFlow() {
        return getSession$IdentitySDK_release().getEventFlow();
    }

    @Override // com.disney.id.android.TokenProvider
    public Object getGrant(Continuation<? super SIResult<Grant>> continuation) {
        return getTokenProvider$IdentitySDK_release().getGrant(continuation);
    }

    public final Object getGuest(boolean z, IdentityOptions identityOptions, Continuation<? super APIResult<com.disney.id.android.core.guest.Guest>> continuation) {
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getGuest // forceRefresh = " + z, LogCategory.GUEST, null, 8, null);
        IdentityOptions defaultOptions = getDefaultOptions();
        IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
        return getGuestInternal(z, Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_GET_GUEST, null, null, null, false, null, identityOptions2, 125, null), identityOptions2, continuation);
    }

    public final IdentityConfig getIdentityConfig$IdentitySDK_release() {
        IdentityConfig identityConfig = this.identityConfig;
        if (identityConfig != null) {
            return identityConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identityConfig");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:40:0x0146  */
    /* JADX WARN: Code duplicated, block: B:42:0x0153  */
    /* JADX WARN: Code duplicated, block: B:44:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x00f1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x0153, please report this as an issue */
    public final Object getInlineNewsletters(String str, IdentityOptions identityOptions, Continuation<? super APIResult<InlineNewsletterDetail>> continuation) {
        C01771 c01771;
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
        if (continuation instanceof C01771) {
            c01771 = (C01771) continuation;
            int i = c01771.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01771.label = i - Integer.MIN_VALUE;
            } else {
                c01771 = new C01771(continuation);
            }
        } else {
            c01771 = new C01771(continuation);
        }
        Object obj = c01771.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01771.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getInlineNewsletters", null, null, 12, null);
            IdentityOptions defaultOptions = getDefaultOptions();
            IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_GET_INLINE_NEWSLETTERS, null, null, null, false, null, identityOptions2, 125, null);
            if (getSession$IdentitySDK_release().isLoggedIn()) {
                com.disney.id.android.session.Session session$IdentitySDK_release = getSession$IdentitySDK_release();
                c01771.L$0 = str;
                c01771.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c01771.L$2 = SpillingKt.nullOutSpilledVariable(identityOptions2);
                c01771.L$3 = telemetryEventKeyStartEvent$default;
                c01771.label = 1;
                Object objRefreshGuest = session$IdentitySDK_release.refreshGuest(identityOptions2, telemetryEventKeyStartEvent$default, c01771);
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
        telemetryEventKey2 = (TelemetryEventKey) c01771.L$3;
        str2 = (String) c01771.L$0;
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

    public final com.disney.id.android.core.migration.MigrationHandler getMigrationHandler$IdentitySDK_release() {
        com.disney.id.android.core.migration.MigrationHandler migrationHandler = this.migrationHandler;
        if (migrationHandler != null) {
            return migrationHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("migrationHandler");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x016c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0173  */
    /* JADX WARN: Code duplicated, block: B:49:0x0175  */
    /* JADX WARN: Code duplicated, block: B:52:0x0183 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0185 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0187  */
    /* JADX WARN: Code duplicated, block: B:56:0x018a  */
    /* JADX WARN: Code duplicated, block: B:58:0x019b  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:68:0x01be  */
    /* JADX WARN: Code duplicated, block: B:71:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:76:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object getMobilePhoneNumber(boolean z, IdentityOptions identityOptions, Continuation<? super APIResult<MobilePhoneNumber>> continuation) {
        C01781 c01781;
        APIResult aPIResult;
        TelemetryEventKey telemetryEventKey;
        boolean z2;
        TelemetryEventKey telemetryEventKey2;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        IdentitySDKErrorCode code;
        int i;
        String str;
        String str2;
        String str3;
        boolean z3 = z;
        if (continuation instanceof C01781) {
            c01781 = (C01781) continuation;
            int i2 = c01781.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01781.label = i2 - Integer.MIN_VALUE;
            } else {
                c01781 = new C01781(continuation);
            }
        } else {
            c01781 = new C01781(continuation);
        }
        Object objRefreshUser = c01781.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c01781.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objRefreshUser);
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getMobilePhoneNumber // forceRefresh = " + z3, LogCategory.GUEST, null, 8, null);
            IdentityOptions defaultOptions = getDefaultOptions();
            IdentityOptions identityOptions2 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_GET_MOBILE_PHONE_NUMBER, null, null, null, false, null, identityOptions2, 125, null);
            IdentityOptions identityOptions3 = identityOptions2;
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, "forceRefreshRequested(" + z3 + ")", null, null, 54, null);
            if (!getSession$IdentitySDK_release().isLoggedIn()) {
                Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "getMobilePhoneNumber failed - Not logged in", null, null, 12, null);
                aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "NOT_LOGGED_IN"));
            } else if (z3) {
                com.disney.id.android.session.Session session$IdentitySDK_release = getSession$IdentitySDK_release();
                c01781.L$0 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c01781.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                c01781.L$2 = telemetryEventKeyStartEvent$default;
                c01781.L$3 = SpillingKt.nullOutSpilledVariable(this);
                c01781.Z$0 = z3;
                c01781.I$0 = 0;
                c01781.label = 1;
                objRefreshUser = session$IdentitySDK_release.refreshUser(identityOptions3, telemetryEventKeyStartEvent$default, c01781);
                if (objRefreshUser == coroutine_suspended) {
                    return coroutine_suspended;
                }
                telemetryEventKey = telemetryEventKeyStartEvent$default;
            } else {
                User user = getSession$IdentitySDK_release().user();
                aPIResult = user != null ? new APIResult(user.getMobilePhoneNumber(), null, 2, null) : new APIResult(null, createAndLogMissingGuestError(telemetryEventKeyStartEvent$default));
            }
            z2 = z3;
            telemetryEventKey2 = telemetryEventKeyStartEvent$default;
            IdentitySDKError error = aPIResult.getError();
            code = error != null ? error.getCode() : null;
            if (code == null) {
                i = -1;
            } else {
                i = WhenMappings.$EnumSwitchMapping$0[code.ordinal()];
            }
            if (i != -1) {
                Telemetry telemetry$IdentitySDK_release = getTelemetry$IdentitySDK_release();
                if (z2) {
                    str = "localCopyReturned(false)";
                } else {
                    str = "localCopyReturned(true)";
                }
                Telemetry.finishEvent$default(telemetry$IdentitySDK_release, telemetryEventKey2, null, null, str, z2, null, 38, null);
                return aPIResult;
            }
            if (i != 1) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, null, false, null, 56, null);
                return aPIResult;
            }
            if (i != 2) {
                Telemetry telemetry$IdentitySDK_release2 = getTelemetry$IdentitySDK_release();
                TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR;
                if (z2) {
                    str2 = "missing(user),localCopyReturned(false)";
                } else {
                    str2 = "missing(user)";
                }
                Telemetry.finishEvent$default(telemetry$IdentitySDK_release2, telemetryEventKey2, telemetryErrorCategory, telemetryErrorCode, str2, z2, null, 32, null);
                return aPIResult;
            }
            if (i != 3) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, z2, null, 46, null);
                return aPIResult;
            }
            Telemetry telemetry$IdentitySDK_release3 = getTelemetry$IdentitySDK_release();
            if (z2) {
                str3 = "localCopyReturned(false)";
            } else {
                str3 = "localCopyReturned(true)";
            }
            Telemetry.finishEvent$default(telemetry$IdentitySDK_release3, telemetryEventKey2, null, null, str3, z2, null, 38, null);
            return aPIResult;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z3 = c01781.Z$0;
        telemetryEventKey = (TelemetryEventKey) c01781.L$2;
        ResultKt.throwOnFailure(objRefreshUser);
        ServiceUserResult serviceUserResult = (ServiceUserResult) objRefreshUser;
        if (serviceUserResult.getError() != null) {
            aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, "An unknown error happened"));
        } else {
            User user2 = serviceUserResult.getUser();
            aPIResult = new APIResult(user2 != null ? user2.getMobilePhoneNumber() : null, null, 2, null);
        }
        z2 = z3;
        telemetryEventKey2 = telemetryEventKey;
        IdentitySDKError error2 = aPIResult.getError();
        if (error2 != null) {
        }
        if (code == null) {
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[code.ordinal()];
        }
        if (i != -1) {
            Telemetry telemetry$IdentitySDK_release4 = getTelemetry$IdentitySDK_release();
            if (z2) {
                str = "localCopyReturned(false)";
            } else {
                str = "localCopyReturned(true)";
            }
            Telemetry.finishEvent$default(telemetry$IdentitySDK_release4, telemetryEventKey2, null, null, str, z2, null, 38, null);
            return aPIResult;
        }
        if (i != 1) {
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, null, false, null, 56, null);
            return aPIResult;
        }
        if (i != 2) {
            Telemetry telemetry$IdentitySDK_release5 = getTelemetry$IdentitySDK_release();
            TelemetryErrorCategory telemetryErrorCategory2 = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
            TelemetryErrorCode telemetryErrorCode2 = TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR;
            if (z2) {
                str2 = "missing(user),localCopyReturned(false)";
            } else {
                str2 = "missing(user)";
            }
            Telemetry.finishEvent$default(telemetry$IdentitySDK_release5, telemetryEventKey2, telemetryErrorCategory2, telemetryErrorCode2, str2, z2, null, 32, null);
            return aPIResult;
        }
        if (i != 3) {
            Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, z2, null, 46, null);
            return aPIResult;
        }
        Telemetry telemetry$IdentitySDK_release6 = getTelemetry$IdentitySDK_release();
        if (z2) {
            str3 = "localCopyReturned(false)";
        } else {
            str3 = "localCopyReturned(true)";
        }
        Telemetry.finishEvent$default(telemetry$IdentitySDK_release6, telemetryEventKey2, null, null, str3, z2, null, 38, null);
        return aPIResult;
    }

    public final OIDCHandler getOidcHandler$IdentitySDK_release() {
        OIDCHandler oIDCHandler = this.oidcHandler;
        if (oIDCHandler != null) {
            return oIDCHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("oidcHandler");
        return null;
    }

    @Override // com.disney.id.android.TokenProvider
    public Object getProviderToken(Continuation<? super SIResult<com.disney.id.android.model.Token>> continuation) {
        return getTokenProvider$IdentitySDK_release().getProviderToken(continuation);
    }

    @Override // com.disney.id.android.TokenProvider
    public Object getProviderTokenWithoutRefresh(Continuation<? super SIResult<com.disney.id.android.model.Token>> continuation) {
        return getTokenProvider$IdentitySDK_release().getProviderTokenWithoutRefresh();
    }

    public final RecaptchaProvider getRecaptchaProvider$IdentitySDK_release() {
        RecaptchaProvider recaptchaProvider = this.recaptchaProvider;
        if (recaptchaProvider != null) {
            return recaptchaProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recaptchaProvider");
        return null;
    }

    public final bl0.a<RecoveryHandler> getRecoveryHandlerLazy$IdentitySDK_release() {
        bl0.a<RecoveryHandler> aVar = this.recoveryHandlerLazy;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recoveryHandlerLazy");
        return null;
    }

    public final String getSWID() {
        Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_GET_SWID, null, null, null, true, null, null, 221, null);
        String str = getSwid$IdentitySDK_release().get();
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "SWID: " + str, LogCategory.UI, null, 8, null);
        return str;
    }

    public final LocalStorage getSecureStorage$IdentitySDK_release() {
        LocalStorage localStorage = this.secureStorage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("secureStorage");
        return null;
    }

    public final com.disney.id.android.session.Session getSession$IdentitySDK_release() {
        com.disney.id.android.session.Session session = this.session;
        if (session != null) {
            return session;
        }
        Intrinsics.throwUninitializedPropertyAccessException("session");
        return null;
    }

    public final SessionProviderHolder getSessionProviderHolder$IdentitySDK_release() {
        SessionProviderHolder sessionProviderHolder = this.sessionProviderHolder;
        if (sessionProviderHolder != null) {
            return sessionProviderHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sessionProviderHolder");
        return null;
    }

    public final SiteConfigController getSiteConfigController$IdentitySDK_release() {
        SiteConfigController siteConfigController = this.siteConfigController;
        if (siteConfigController != null) {
            return siteConfigController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("siteConfigController");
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

    public final com.disney.id.android.core.swid.SWID getSwid$IdentitySDK_release() {
        com.disney.id.android.core.swid.SWID swid = this.swid;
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

    public final TelemetryHolder getTelemetryHolder$IdentitySDK_release() {
        TelemetryHolder telemetryHolder = this.telemetryHolder;
        if (telemetryHolder != null) {
            return telemetryHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("telemetryHolder");
        return null;
    }

    @JvmOverloads
    public final Object getToken(IdentityOptions identityOptions, Continuation<? super APIResult<com.disney.id.android.core.token.Token>> continuation) {
        return getToken$default(this, identityOptions, false, continuation, 2, null);
    }

    public final TokenHolder getTokenHolder$IdentitySDK_release() {
        TokenHolder tokenHolder = this.tokenHolder;
        if (tokenHolder != null) {
            return tokenHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tokenHolder");
        return null;
    }

    public final IdentityTokenProvider getTokenProvider$IdentitySDK_release() {
        IdentityTokenProvider identityTokenProvider = this.tokenProvider;
        if (identityTokenProvider != null) {
            return identityTokenProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tokenProvider");
        return null;
    }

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
    /* JADX WARN: Code duplicated, block: B:115:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:137:0x0683  */
    /* JADX WARN: Code duplicated, block: B:138:0x0688  */
    /* JADX WARN: Code duplicated, block: B:140:0x068b  */
    /* JADX WARN: Code duplicated, block: B:141:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:143:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:144:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:146:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:147:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:149:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:150:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:152:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:156:0x0708  */
    /* JADX WARN: Code duplicated, block: B:167:0x078a  */
    /* JADX WARN: Code duplicated, block: B:168:0x078c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0797  */
    /* JADX WARN: Code duplicated, block: B:173:0x079b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:174:0x079d  */
    /* JADX WARN: Code duplicated, block: B:175:0x07a2  */
    /* JADX WARN: Code duplicated, block: B:178:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:179:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:182:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:183:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:185:0x07d0  */
    /* JADX WARN: Code duplicated, block: B:188:0x0802  */
    /* JADX WARN: Code duplicated, block: B:190:0x080a  */
    /* JADX WARN: Code duplicated, block: B:192:0x0832  */
    /* JADX WARN: Code duplicated, block: B:195:0x0891  */
    /* JADX WARN: Code duplicated, block: B:198:0x08c0  */
    /* JADX WARN: Code duplicated, block: B:231:0x09b2  */
    /* JADX WARN: Code duplicated, block: B:232:0x09b7  */
    /* JADX WARN: Code duplicated, block: B:234:0x09ba  */
    /* JADX WARN: Code duplicated, block: B:236:0x09df  */
    /* JADX WARN: Code duplicated, block: B:238:0x09e5  */
    /* JADX WARN: Code duplicated, block: B:239:0x09e8  */
    /* JADX WARN: Code duplicated, block: B:241:0x09ec  */
    /* JADX WARN: Code duplicated, block: B:242:0x09ef  */
    /* JADX WARN: Code duplicated, block: B:244:0x09f3  */
    /* JADX WARN: Code duplicated, block: B:245:0x09f6  */
    /* JADX WARN: Code duplicated, block: B:247:0x09fa  */
    /* JADX WARN: Code duplicated, block: B:250:0x0a2f  */
    /* JADX WARN: Code duplicated, block: B:253:0x0aa7  */
    /* JADX WARN: Code duplicated, block: B:256:0x0ada  */
    /* JADX WARN: Code duplicated, block: B:289:0x0bca  */
    /* JADX WARN: Code duplicated, block: B:290:0x0bcf  */
    /* JADX WARN: Code duplicated, block: B:292:0x0bd2  */
    /* JADX WARN: Code duplicated, block: B:294:0x0bf7  */
    /* JADX WARN: Code duplicated, block: B:296:0x0bfd  */
    /* JADX WARN: Code duplicated, block: B:297:0x0c00  */
    /* JADX WARN: Code duplicated, block: B:299:0x0c04  */
    /* JADX WARN: Code duplicated, block: B:300:0x0c07  */
    /* JADX WARN: Code duplicated, block: B:302:0x0c0b  */
    /* JADX WARN: Code duplicated, block: B:303:0x0c0e  */
    /* JADX WARN: Code duplicated, block: B:305:0x0c12  */
    /* JADX WARN: Code duplicated, block: B:306:0x0c15  */
    /* JADX WARN: Code duplicated, block: B:70:0x0358  */
    /* JADX WARN: Code duplicated, block: B:80:0x0392  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object launchEmailVerification(Context context, IdentityOptions identityOptions, Continuation<? super APIResult<GuestResult>> continuation) throws Throwable {
        C01801 c01801;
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
        String str5;
        String str6;
        String str7;
        IdentityOptions identityOptions3;
        Context context2;
        IdentityPage identityPage2;
        TelemetryEventKey telemetryEventKey;
        IdentityOptions identityOptions4;
        Map map;
        int i2;
        Identity identity;
        IdentityOptions identityOptions5;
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
        String str8;
        String str9;
        String str10;
        String str11;
        Object objB;
        TelemetryEventKey telemetryEventKey3;
        PlatformExperience platform;
        IdentityOptions identityOptions7;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        Object objBeginUXProxyFlow;
        TelemetryEventKey telemetryEventKey4;
        Boolean suppressCreateAccount$IdentitySDK_release;
        String str17;
        IdentityOptions identityOptions8;
        Boolean suppressCreateAccount$IdentitySDK_release2;
        IdentityOptions.DisplayOptions displayOptions2;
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
        FlowResult flowResult4;
        TelemetryEventKey telemetryEventKey8;
        com.disney.id.android.core.guest.Guest guest3;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release3;
        String str18;
        Context context5 = context;
        if (continuation instanceof C01801) {
            c01801 = (C01801) continuation;
            int i4 = c01801.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c01801.label = i4 - Integer.MIN_VALUE;
            } else {
                c01801 = new C01801(continuation);
            }
        } else {
            c01801 = new C01801(continuation);
        }
        C01801 c01802 = c01801;
        Object obj = c01802.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c01802.label;
        String str19 = "Failure loading the Guest";
        String str20 = BridgeResult.LOGIN_FAILURE;
        String str21 = " *****";
        String str22 = ")";
        Object obj2 = obj;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj2);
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
                if (i == 0 && shouldAttemptBypassAuthUI(telemetryEventKeyStartEvent$default)) {
                    com.disney.id.android.core.biometrics.BiometricSupport biometrics$IdentitySDK_release = getBiometrics$IdentitySDK_release();
                    c01802.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                    c01802.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
                    c01802.L$2 = this;
                    c01802.L$3 = context5;
                    c01802.L$4 = identityPage;
                    c01802.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                    c01802.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions);
                    c01802.L$7 = SpillingKt.nullOutSpilledVariable(str);
                    c01802.L$8 = telemetryEventKeyStartEvent$default;
                    c01802.L$9 = linkedHashMap;
                    c01802.L$10 = identityOptions2;
                    c01802.L$11 = SpillingKt.nullOutSpilledVariable(gsonCreateStandardGson$default);
                    c01802.I$0 = 0;
                    c01802.I$1 = i;
                    c01802.label = 1;
                    objBypassAuthUI = biometrics$IdentitySDK_release.bypassAuthUI(context5, telemetryEventKeyStartEvent$default, c01802);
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
                    str5 = str22;
                    str6 = str19;
                    str7 = str2;
                    identityOptions3 = identityOptions;
                    context2 = context5;
                    identityPage2 = identityPage;
                    telemetryEventKey = telemetryEventKeyStartEvent$default;
                    identityOptions4 = identityOptions2;
                    map = linkedHashMap;
                    i2 = 0;
                    identity = this;
                    identityOptions5 = identityOptions3;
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
                            if (suppressCreateAccount$IdentitySDK_release == null) {
                                str17 = "suppressCreateAccount and ";
                            } else {
                                str17 = "";
                            }
                            String str23 = str17 + "platform is required in DisplayOptions for launch calls";
                            Telemetry telemetry$IdentitySDK_release2 = identity.getTelemetry$IdentitySDK_release();
                            identityOptions8 = identityOptions4;
                            TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                            TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                            if (identityOptions8 != null) {
                                suppressCreateAccount$IdentitySDK_release2 = identityOptions8.getSuppressCreateAccount$IdentitySDK_release();
                            } else {
                                suppressCreateAccount$IdentitySDK_release2 = null;
                            }
                            Telemetry.finishEvent$default(telemetry$IdentitySDK_release2, telemetryEventKey, telemetryErrorCategory, telemetryErrorCode, "missing(platform" + (suppressCreateAccount$IdentitySDK_release2 == null ? ",suppressCreateAccount" : "") + str5, false, null, 48, null);
                            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str23), 1, null);
                        }
                        identityOptions7 = identityOptions4;
                        if (identityOptions7.getSuppressCreateAccount$IdentitySDK_release() == null) {
                            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, null);
                        }
                        LaunchDSLFlow dslFlowType = identityPage2.getDslFlowType();
                        c01802.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                        c01802.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                        c01802.L$2 = identity;
                        c01802.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                        c01802.L$4 = SpillingKt.nullOutSpilledVariable(identityPage2);
                        c01802.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                        c01802.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions5);
                        c01802.L$7 = SpillingKt.nullOutSpilledVariable(str);
                        c01802.L$8 = telemetryEventKey;
                        c01802.L$9 = SpillingKt.nullOutSpilledVariable(map);
                        c01802.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions7);
                        c01802.L$11 = SpillingKt.nullOutSpilledVariable(gsonCreateStandardGson$default);
                        c01802.I$0 = i2;
                        c01802.I$1 = i;
                        c01802.label = 3;
                        str12 = " *****";
                        str13 = str5;
                        str14 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                        str15 = str3;
                        str16 = str4;
                        objBeginUXProxyFlow = identity.beginUXProxyFlow(dslFlowType, telemetryEventKey, identityOptions7, null, c01802);
                        if (objBeginUXProxyFlow != coroutine_suspended) {
                            telemetryEventKey4 = telemetryEventKey;
                            flowResult3 = (FlowResult) objBeginUXProxyFlow;
                            Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str14 + flowResult3.getFlow() + str12, null, null, 12, null);
                            if (flowResult3 instanceof FlowResult.LoginSuccess) {
                            }
                            telemetryEventKey7 = telemetryEventKey4;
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
                            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str13, false, null, 48, null);
                            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str6));
                        }
                    } else {
                        IdentityOptions identityOptions10 = identityOptions5;
                        str21 = " *****";
                        str8 = str5;
                        str9 = str3;
                        str10 = str4;
                        str11 = str7;
                        launchIdentity$default(identity, context2, identityPage2, telemetryEventKey, map, identityOptions4, null, 32, null);
                        Gson gson = gsonCreateStandardGson$default;
                        c0 c0Var = flowResult;
                        c01802.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                        c01802.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                        c01802.L$2 = SpillingKt.nullOutSpilledVariable(identity);
                        c01802.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                        c01802.L$4 = SpillingKt.nullOutSpilledVariable(identityPage2);
                        c01802.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                        c01802.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions10);
                        c01802.L$7 = SpillingKt.nullOutSpilledVariable(str);
                        c01802.L$8 = telemetryEventKey;
                        c01802.L$9 = SpillingKt.nullOutSpilledVariable(map);
                        c01802.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions4);
                        c01802.L$11 = SpillingKt.nullOutSpilledVariable(gson);
                        c01802.L$12 = identity;
                        c01802.I$0 = i2;
                        c01802.I$1 = i;
                        c01802.label = 4;
                        objB = k.B(c0Var, c01802);
                        if (objB != coroutine_suspended) {
                            telemetryEventKey3 = telemetryEventKey;
                            obj2 = objB;
                            flowResult4 = (FlowResult) obj2;
                            Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult4.getFlow() + str21, null, null, 12, null);
                            if (flowResult4 instanceof FlowResult.LoginSuccess) {
                            }
                            telemetryEventKey8 = telemetryEventKey3;
                            identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey8);
                            guest3 = identity.getSession$IdentitySDK_release().guest();
                            if (guest3 != null) {
                                guestExposedCopy$IdentitySDK_release3 = guest3.exposedCopy$IdentitySDK_release();
                            } else {
                                guestExposedCopy$IdentitySDK_release3 = null;
                            }
                            if (guestExposedCopy$IdentitySDK_release3 != null) {
                                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey8, null, null, null, false, null, 62, null);
                                return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release3, flowResult4 instanceof FlowResult.RegisterSuccess), null);
                            }
                            if (flowResult4 instanceof FlowResult.ProfileSuccess) {
                                str18 = BridgeResult.PROFILE_FAILURE;
                            } else if (flowResult4 instanceof FlowResult.ReauthSuccess) {
                                str18 = BridgeResult.REAUTH_FAILURE;
                            } else if (flowResult4 instanceof FlowResult.RegisterSuccess) {
                                str18 = BridgeResult.REGISTER_FAILURE;
                            } else if (flowResult4 instanceof FlowResult.EmailVerificationSuccess) {
                                str18 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                            } else {
                                str18 = BridgeResult.LOGIN_FAILURE;
                            }
                            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str18 + str8, false, null, 48, null);
                            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str6));
                        }
                    }
                }
                return coroutine_suspended;
            }
            com.disney.id.android.core.guest.Guest guest4 = getSession$IdentitySDK_release().guest();
            if (guest4 == null) {
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Missing guest", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(guest)", false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "missing(guest)"));
            }
            com.disney.id.android.core.guest.Profile profile = guest4.getProfile();
            if (profile == null) {
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Missing profile", null, null, 12, null);
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, "missing(profile)", false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "missing(profile)"));
            }
            if (Intrinsics.areEqual(profile.getEmailVerified(), Boxing.boxBoolean(true))) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, null, false, null, 62, null);
                return new APIResult(new GuestResult(guest4.exposedCopy$IdentitySDK_release(), false), null);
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
            if (i == 0) {
            }
            str5 = str22;
            str6 = str19;
            str7 = str2;
            identityOptions3 = identityOptions;
            context2 = context5;
            identityPage2 = identityPage;
            telemetryEventKey = telemetryEventKeyStartEvent$default;
            identityOptions4 = identityOptions2;
            map = linkedHashMap;
            i2 = 0;
            identity = this;
            identityOptions5 = identityOptions3;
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
                    if (suppressCreateAccount$IdentitySDK_release == null) {
                        str17 = "suppressCreateAccount and ";
                    } else {
                        str17 = "";
                    }
                    String str24 = str17 + "platform is required in DisplayOptions for launch calls";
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
                    }
                    Telemetry.finishEvent$default(telemetry$IdentitySDK_release3, telemetryEventKey, telemetryErrorCategory2, telemetryErrorCode2, "missing(platform" + (suppressCreateAccount$IdentitySDK_release2 == null ? ",suppressCreateAccount" : "") + str5, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str24), 1, null);
                }
                identityOptions7 = identityOptions4;
                if (identityOptions7.getSuppressCreateAccount$IdentitySDK_release() == null) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, null);
                }
                LaunchDSLFlow dslFlowType2 = identityPage2.getDslFlowType();
                c01802.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                c01802.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                c01802.L$2 = identity;
                c01802.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                c01802.L$4 = SpillingKt.nullOutSpilledVariable(identityPage2);
                c01802.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                c01802.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions5);
                c01802.L$7 = SpillingKt.nullOutSpilledVariable(str);
                c01802.L$8 = telemetryEventKey;
                c01802.L$9 = SpillingKt.nullOutSpilledVariable(map);
                c01802.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions7);
                c01802.L$11 = SpillingKt.nullOutSpilledVariable(gsonCreateStandardGson$default);
                c01802.I$0 = i2;
                c01802.I$1 = i;
                c01802.label = 3;
                str12 = " *****";
                str13 = str5;
                str14 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                str15 = str3;
                str16 = str4;
                objBeginUXProxyFlow = identity.beginUXProxyFlow(dslFlowType2, telemetryEventKey, identityOptions7, null, c01802);
                if (objBeginUXProxyFlow != coroutine_suspended) {
                    telemetryEventKey4 = telemetryEventKey;
                    flowResult3 = (FlowResult) objBeginUXProxyFlow;
                    Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str14 + flowResult3.getFlow() + str12, null, null, 12, null);
                    if (flowResult3 instanceof FlowResult.LoginSuccess) {
                    }
                    telemetryEventKey7 = telemetryEventKey4;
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
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str13, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str6));
                }
            } else {
                IdentityOptions identityOptions11 = identityOptions5;
                str21 = " *****";
                str8 = str5;
                str9 = str3;
                str10 = str4;
                str11 = str7;
                launchIdentity$default(identity, context2, identityPage2, telemetryEventKey, map, identityOptions4, null, 32, null);
                Gson gson2 = gsonCreateStandardGson$default;
                c0 c0Var2 = flowResult;
                c01802.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                c01802.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                c01802.L$2 = SpillingKt.nullOutSpilledVariable(identity);
                c01802.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                c01802.L$4 = SpillingKt.nullOutSpilledVariable(identityPage2);
                c01802.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                c01802.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions11);
                c01802.L$7 = SpillingKt.nullOutSpilledVariable(str);
                c01802.L$8 = telemetryEventKey;
                c01802.L$9 = SpillingKt.nullOutSpilledVariable(map);
                c01802.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions4);
                c01802.L$11 = SpillingKt.nullOutSpilledVariable(gson2);
                c01802.L$12 = identity;
                c01802.I$0 = i2;
                c01802.I$1 = i;
                c01802.label = 4;
                objB = k.B(c0Var2, c01802);
                if (objB != coroutine_suspended) {
                    telemetryEventKey3 = telemetryEventKey;
                    obj2 = objB;
                    flowResult4 = (FlowResult) obj2;
                    Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult4.getFlow() + str21, null, null, 12, null);
                    if (flowResult4 instanceof FlowResult.LoginSuccess) {
                    }
                    telemetryEventKey8 = telemetryEventKey3;
                    identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey8);
                    guest3 = identity.getSession$IdentitySDK_release().guest();
                    if (guest3 != null) {
                        guestExposedCopy$IdentitySDK_release3 = guest3.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release3 = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release3 != null) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey8, null, null, null, false, null, 62, null);
                        return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release3, flowResult4 instanceof FlowResult.RegisterSuccess), null);
                    }
                    if (flowResult4 instanceof FlowResult.ProfileSuccess) {
                        str18 = BridgeResult.PROFILE_FAILURE;
                    } else if (flowResult4 instanceof FlowResult.ReauthSuccess) {
                        str18 = BridgeResult.REAUTH_FAILURE;
                    } else if (flowResult4 instanceof FlowResult.RegisterSuccess) {
                        str18 = BridgeResult.REGISTER_FAILURE;
                    } else if (flowResult4 instanceof FlowResult.EmailVerificationSuccess) {
                        str18 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                    } else {
                        str18 = BridgeResult.LOGIN_FAILURE;
                    }
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str18 + str8, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str6));
                }
            }
            return coroutine_suspended;
        }
        if (i5 != 1) {
            if (i5 == 2) {
                Identity identity5 = (Identity) c01802.L$13;
                TelemetryEventKey telemetryEventKey9 = (TelemetryEventKey) c01802.L$8;
                identity4 = (Identity) c01802.L$2;
                ResultKt.throwOnFailure(obj2);
                telemetryEventKey5 = telemetryEventKey9;
                str2 = "Timed out waiting for web page to be ready";
                str3 = "USER_CANCELLED";
                str4 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
                objB2 = obj2;
                identity3 = identity5;
                str6 = "Failure loading the Guest";
                str5 = ")";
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
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey6, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str5, false, null, 48, null);
                        telemetryEventKey6 = telemetryEventKey6;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str6));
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
            if (i5 == 3) {
                TelemetryEventKey telemetryEventKey10 = (TelemetryEventKey) c01802.L$8;
                Identity identity6 = (Identity) c01802.L$2;
                ResultKt.throwOnFailure(obj2);
                telemetryEventKey4 = telemetryEventKey10;
                identity = identity6;
                str14 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                str12 = " *****";
                str7 = "Timed out waiting for web page to be ready";
                str15 = "USER_CANCELLED";
                str6 = "Failure loading the Guest";
                objBeginUXProxyFlow = obj2;
                str13 = ")";
                str16 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
                flowResult3 = (FlowResult) objBeginUXProxyFlow;
                Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str14 + flowResult3.getFlow() + str12, null, null, 12, null);
                if ((flowResult3 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult3, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                    if (flowResult3 instanceof FlowResult.NewslettersSuccess) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, null, false, null, 62, null);
                        Object newsletters2 = ((FlowResult.NewslettersSuccess) flowResult3).getNewsletters();
                        if (newsletters2 != null) {
                            return new APIResult((GuestResult) newsletters2, null);
                        }
                        throw new NullPointerException(str16);
                    }
                    if (flowResult3 instanceof FlowResult.UserCancelled) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, str15));
                    }
                    if (flowResult3 instanceof FlowResult.Timeout) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, str7));
                    }
                    if (!(flowResult3 instanceof FlowResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    FlowResult.Error error2 = (FlowResult.Error) flowResult3;
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, error2.getCategory(), error2.getCode(), error2.getData(), false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error2.getCode())));
                }
                telemetryEventKey7 = telemetryEventKey4;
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
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str13, false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str6));
            }
            if (i5 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Identity identity7 = (Identity) c01802.L$12;
            TelemetryEventKey telemetryEventKey11 = (TelemetryEventKey) c01802.L$8;
            ResultKt.throwOnFailure(obj2);
            identity = identity7;
            telemetryEventKey3 = telemetryEventKey11;
            str8 = ")";
            str11 = "Timed out waiting for web page to be ready";
            str9 = "USER_CANCELLED";
            str6 = "Failure loading the Guest";
            str10 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
            flowResult4 = (FlowResult) obj2;
            Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult4.getFlow() + str21, null, null, 12, null);
            if ((flowResult4 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult4, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                if (flowResult4 instanceof FlowResult.NewslettersSuccess) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, null, null, null, false, null, 62, null);
                    Object newsletters3 = ((FlowResult.NewslettersSuccess) flowResult4).getNewsletters();
                    if (newsletters3 != null) {
                        return new APIResult((GuestResult) newsletters3, null);
                    }
                    throw new NullPointerException(str10);
                }
                if (flowResult4 instanceof FlowResult.UserCancelled) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, str9));
                }
                if (flowResult4 instanceof FlowResult.Timeout) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, str11));
                }
                if (!(flowResult4 instanceof FlowResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                FlowResult.Error error3 = (FlowResult.Error) flowResult4;
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, error3.getCategory(), error3.getCode(), error3.getData(), false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error3.getCode())));
            }
            telemetryEventKey8 = telemetryEventKey3;
            identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey8);
            guest3 = identity.getSession$IdentitySDK_release().guest();
            if (guest3 != null) {
                guestExposedCopy$IdentitySDK_release3 = guest3.exposedCopy$IdentitySDK_release();
            } else {
                guestExposedCopy$IdentitySDK_release3 = null;
            }
            if (guestExposedCopy$IdentitySDK_release3 != null) {
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey8, null, null, null, false, null, 62, null);
                return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release3, flowResult4 instanceof FlowResult.RegisterSuccess), null);
            }
            if (flowResult4 instanceof FlowResult.ProfileSuccess) {
                str18 = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult4 instanceof FlowResult.ReauthSuccess) {
                str18 = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult4 instanceof FlowResult.RegisterSuccess) {
                str18 = BridgeResult.REGISTER_FAILURE;
            } else if (flowResult4 instanceof FlowResult.EmailVerificationSuccess) {
                str18 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
            } else {
                str18 = BridgeResult.LOGIN_FAILURE;
            }
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str18 + str8, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str6));
        }
        int i6 = c01802.I$1;
        int i7 = c01802.I$0;
        Gson gson3 = (Gson) c01802.L$11;
        identityOptions2 = (IdentityOptions) c01802.L$10;
        Map map2 = (Map) c01802.L$9;
        TelemetryEventKey telemetryEventKey12 = (TelemetryEventKey) c01802.L$8;
        String str25 = (String) c01802.L$7;
        IdentityOptions identityOptions12 = (IdentityOptions) c01802.L$6;
        EventAction eventAction2 = (EventAction) c01802.L$5;
        IdentityPage identityPage3 = (IdentityPage) c01802.L$4;
        Context context6 = (Context) c01802.L$3;
        Identity identity8 = (Identity) c01802.L$2;
        identityOptions3 = (IdentityOptions) c01802.L$1;
        context3 = (Context) c01802.L$0;
        ResultKt.throwOnFailure(obj2);
        telemetryEventKey2 = telemetryEventKey12;
        str2 = "Timed out waiting for web page to be ready";
        context4 = context6;
        identity2 = identity8;
        linkedHashMap = map2;
        str22 = ")";
        str19 = "Failure loading the Guest";
        objBypassAuthUI = obj2;
        identityPage = identityPage3;
        str = str25;
        eventAction = eventAction2;
        str4 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
        gsonCreateStandardGson$default = gson3;
        i3 = i7;
        identityOptions6 = identityOptions12;
        str3 = "USER_CANCELLED";
        i = i6;
        BiometricBypassResult biometricBypassResult = (BiometricBypassResult) objBypassAuthUI;
        if (biometricBypassResult instanceof BiometricBypassResult.Authenticated) {
            Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "bypass(success)", null, null, 54, null);
            TelemetryEventKey telemetryEventKey13 = telemetryEventKey2;
            Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, "Successfully bypassed Auth UI with biometrics", null, null, 12, null);
            FlowResult.LoginSuccess loginSuccess = FlowResult.LoginSuccess.INSTANCE;
            Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + loginSuccess.getFlow() + " *****", null, null, 12, null);
            identity2.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey13);
            com.disney.id.android.core.guest.Guest guest5 = identity2.getSession$IdentitySDK_release().guest();
            com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release4 = guest5 != null ? guest5.exposedCopy$IdentitySDK_release() : null;
            if (guestExposedCopy$IdentitySDK_release4 != null) {
                Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey13, null, null, null, false, null, 62, null);
                return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release4, false), null);
            }
            Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey13, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + BridgeResult.LOGIN_FAILURE + str22, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str19));
        }
        Context context7 = context3;
        IdentityOptions identityOptions13 = identityOptions6;
        str5 = str22;
        str6 = str19;
        if (biometricBypassResult instanceof BiometricBypassResult.PromptPpu) {
            Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "bypass(prompt_ppu)", null, null, 54, null);
            Stumper.w$default(identity2.getStumper$IdentitySDK_release(), TAG, "Biometric bypass requires PPU, launching Auth UI", null, null, 12, null);
            IdentityOptions identityOptions14 = identityOptions2;
            identity2.launchIdentity(context4, IdentityPage.Ppu.INSTANCE, telemetryEventKey2, linkedHashMap, identityOptions14, ((BiometricBypassResult.PromptPpu) biometricBypassResult).getPpuResponseData());
            IdentityPage identityPage4 = identityPage;
            identity3 = identity2;
            TelemetryEventKey telemetryEventKey14 = telemetryEventKey2;
            c0 c0Var3 = flowResult;
            c01802.L$0 = SpillingKt.nullOutSpilledVariable(context7);
            c01802.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
            c01802.L$2 = identity3;
            c01802.L$3 = SpillingKt.nullOutSpilledVariable(context4);
            c01802.L$4 = SpillingKt.nullOutSpilledVariable(identityPage4);
            c01802.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
            c01802.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions13);
            c01802.L$7 = SpillingKt.nullOutSpilledVariable(str);
            c01802.L$8 = telemetryEventKey14;
            c01802.L$9 = SpillingKt.nullOutSpilledVariable(linkedHashMap);
            c01802.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions14);
            c01802.L$11 = SpillingKt.nullOutSpilledVariable(gsonCreateStandardGson$default);
            c01802.L$12 = SpillingKt.nullOutSpilledVariable(biometricBypassResult);
            c01802.L$13 = identity3;
            c01802.I$0 = i3;
            c01802.I$1 = i;
            c01802.label = 2;
            objB2 = k.B(c0Var3, c01802);
            if (objB2 != coroutine_suspended) {
                identity4 = identity3;
                telemetryEventKey5 = telemetryEventKey14;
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
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey6, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str5, false, null, 48, null);
                        telemetryEventKey6 = telemetryEventKey6;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str6));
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
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey6, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str5, false, null, 48, null);
                        telemetryEventKey6 = telemetryEventKey6;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str6));
                    }
                }
                if (aPIResult.getError() != null) {
                    identity4.getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.tokenKey(identity4.getIdentityConfig$IdentitySDK_release()), telemetryEventKey6);
                }
                return aPIResult;
            }
        } else {
            IdentityPage identityPage5 = identityPage;
            IdentityOptions identityOptions15 = identityOptions2;
            Map map3 = linkedHashMap;
            String str26 = str3;
            String str27 = str4;
            str7 = str2;
            Identity identity9 = identity2;
            TelemetryEventKey telemetryEventKey15 = telemetryEventKey2;
            if (!(biometricBypassResult instanceof BiometricBypassResult.PromptStandardUI)) {
                throw new NoWhenBranchMatchedException();
            }
            Telemetry.appendCodes$default(identity9.getTelemetry$IdentitySDK_release(), telemetryEventKey15, null, null, "bypass(failed)", null, null, 54, null);
            Stumper.w$default(identity9.getStumper$IdentitySDK_release(), TAG, "Biometric bypass failed, launching Auth UI", null, null, 12, null);
            str4 = str27;
            i2 = i3;
            str3 = str26;
            identityOptions4 = identityOptions15;
            context2 = context4;
            telemetryEventKey = telemetryEventKey15;
            identityOptions5 = identityOptions13;
            identityPage2 = identityPage5;
            identity = identity9;
            map = map3;
            context5 = context7;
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
                    if (suppressCreateAccount$IdentitySDK_release == null) {
                        str17 = "suppressCreateAccount and ";
                    } else {
                        str17 = "";
                    }
                    String str28 = str17 + "platform is required in DisplayOptions for launch calls";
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
                    }
                    Telemetry.finishEvent$default(telemetry$IdentitySDK_release4, telemetryEventKey, telemetryErrorCategory3, telemetryErrorCode3, "missing(platform" + (suppressCreateAccount$IdentitySDK_release2 == null ? ",suppressCreateAccount" : "") + str5, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str28), 1, null);
                }
                identityOptions7 = identityOptions4;
                if (identityOptions7.getSuppressCreateAccount$IdentitySDK_release() == null) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, null);
                }
                LaunchDSLFlow dslFlowType3 = identityPage2.getDslFlowType();
                c01802.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                c01802.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                c01802.L$2 = identity;
                c01802.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                c01802.L$4 = SpillingKt.nullOutSpilledVariable(identityPage2);
                c01802.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                c01802.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions5);
                c01802.L$7 = SpillingKt.nullOutSpilledVariable(str);
                c01802.L$8 = telemetryEventKey;
                c01802.L$9 = SpillingKt.nullOutSpilledVariable(map);
                c01802.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions7);
                c01802.L$11 = SpillingKt.nullOutSpilledVariable(gsonCreateStandardGson$default);
                c01802.I$0 = i2;
                c01802.I$1 = i;
                c01802.label = 3;
                str12 = " *****";
                str13 = str5;
                str14 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                str15 = str3;
                str16 = str4;
                objBeginUXProxyFlow = identity.beginUXProxyFlow(dslFlowType3, telemetryEventKey, identityOptions7, null, c01802);
                if (objBeginUXProxyFlow != coroutine_suspended) {
                    telemetryEventKey4 = telemetryEventKey;
                    flowResult3 = (FlowResult) objBeginUXProxyFlow;
                    Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str14 + flowResult3.getFlow() + str12, null, null, 12, null);
                    if (flowResult3 instanceof FlowResult.LoginSuccess) {
                    }
                    telemetryEventKey7 = telemetryEventKey4;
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
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str13, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str6));
                }
            } else {
                IdentityOptions identityOptions16 = identityOptions5;
                str21 = " *****";
                str8 = str5;
                str9 = str3;
                str10 = str4;
                str11 = str7;
                launchIdentity$default(identity, context2, identityPage2, telemetryEventKey, map, identityOptions4, null, 32, null);
                Gson gson4 = gsonCreateStandardGson$default;
                c0 c0Var4 = flowResult;
                c01802.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                c01802.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                c01802.L$2 = SpillingKt.nullOutSpilledVariable(identity);
                c01802.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                c01802.L$4 = SpillingKt.nullOutSpilledVariable(identityPage2);
                c01802.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                c01802.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions16);
                c01802.L$7 = SpillingKt.nullOutSpilledVariable(str);
                c01802.L$8 = telemetryEventKey;
                c01802.L$9 = SpillingKt.nullOutSpilledVariable(map);
                c01802.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions4);
                c01802.L$11 = SpillingKt.nullOutSpilledVariable(gson4);
                c01802.L$12 = identity;
                c01802.I$0 = i2;
                c01802.I$1 = i;
                c01802.label = 4;
                objB = k.B(c0Var4, c01802);
                if (objB != coroutine_suspended) {
                    telemetryEventKey3 = telemetryEventKey;
                    obj2 = objB;
                    flowResult4 = (FlowResult) obj2;
                    Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult4.getFlow() + str21, null, null, 12, null);
                    if (flowResult4 instanceof FlowResult.LoginSuccess) {
                    }
                    telemetryEventKey8 = telemetryEventKey3;
                    identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey8);
                    guest3 = identity.getSession$IdentitySDK_release().guest();
                    if (guest3 != null) {
                        guestExposedCopy$IdentitySDK_release3 = guest3.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release3 = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release3 != null) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey8, null, null, null, false, null, 62, null);
                        return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release3, flowResult4 instanceof FlowResult.RegisterSuccess), null);
                    }
                    if (flowResult4 instanceof FlowResult.ProfileSuccess) {
                        str18 = BridgeResult.PROFILE_FAILURE;
                    } else if (flowResult4 instanceof FlowResult.ReauthSuccess) {
                        str18 = BridgeResult.REAUTH_FAILURE;
                    } else if (flowResult4 instanceof FlowResult.RegisterSuccess) {
                        str18 = BridgeResult.REGISTER_FAILURE;
                    } else if (flowResult4 instanceof FlowResult.EmailVerificationSuccess) {
                        str18 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                    } else {
                        str18 = BridgeResult.LOGIN_FAILURE;
                    }
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str18 + str8, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str6));
                }
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:100:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:122:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:123:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:125:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:126:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:128:0x0602  */
    /* JADX WARN: Code duplicated, block: B:129:0x0605  */
    /* JADX WARN: Code duplicated, block: B:131:0x0609  */
    /* JADX WARN: Code duplicated, block: B:132:0x060c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0610  */
    /* JADX WARN: Code duplicated, block: B:135:0x0613  */
    /* JADX WARN: Code duplicated, block: B:137:0x0617  */
    /* JADX WARN: Code duplicated, block: B:138:0x061a  */
    /* JADX WARN: Code duplicated, block: B:142:0x0656  */
    /* JADX WARN: Code duplicated, block: B:152:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:156:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:158:0x06ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x06f0  */
    /* JADX WARN: Code duplicated, block: B:160:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:163:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:164:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:167:0x071b  */
    /* JADX WARN: Code duplicated, block: B:168:0x0720  */
    /* JADX WARN: Code duplicated, block: B:170:0x0723  */
    /* JADX WARN: Code duplicated, block: B:173:0x0755  */
    /* JADX WARN: Code duplicated, block: B:175:0x075f  */
    /* JADX WARN: Code duplicated, block: B:177:0x0787  */
    /* JADX WARN: Code duplicated, block: B:180:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:183:0x082f  */
    /* JADX WARN: Code duplicated, block: B:216:0x091f  */
    /* JADX WARN: Code duplicated, block: B:217:0x0924  */
    /* JADX WARN: Code duplicated, block: B:219:0x0927  */
    /* JADX WARN: Code duplicated, block: B:221:0x094c  */
    /* JADX WARN: Code duplicated, block: B:223:0x0952  */
    /* JADX WARN: Code duplicated, block: B:224:0x0955  */
    /* JADX WARN: Code duplicated, block: B:226:0x0959  */
    /* JADX WARN: Code duplicated, block: B:227:0x095c  */
    /* JADX WARN: Code duplicated, block: B:229:0x0960  */
    /* JADX WARN: Code duplicated, block: B:230:0x0963  */
    /* JADX WARN: Code duplicated, block: B:232:0x0967  */
    /* JADX WARN: Code duplicated, block: B:233:0x096a  */
    /* JADX WARN: Code duplicated, block: B:236:0x099f  */
    /* JADX WARN: Code duplicated, block: B:239:0x0a24  */
    /* JADX WARN: Code duplicated, block: B:242:0x0a53  */
    /* JADX WARN: Code duplicated, block: B:275:0x0b43  */
    /* JADX WARN: Code duplicated, block: B:276:0x0b48  */
    /* JADX WARN: Code duplicated, block: B:278:0x0b4b  */
    /* JADX WARN: Code duplicated, block: B:280:0x0b70  */
    /* JADX WARN: Code duplicated, block: B:282:0x0b76  */
    /* JADX WARN: Code duplicated, block: B:283:0x0b79  */
    /* JADX WARN: Code duplicated, block: B:285:0x0b7d  */
    /* JADX WARN: Code duplicated, block: B:286:0x0b80  */
    /* JADX WARN: Code duplicated, block: B:288:0x0b84  */
    /* JADX WARN: Code duplicated, block: B:289:0x0b87  */
    /* JADX WARN: Code duplicated, block: B:291:0x0b8b  */
    /* JADX WARN: Code duplicated, block: B:292:0x0b8e  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object launchIdentityFlow(Context context, IdentityOptions identityOptions, UXProxy uXProxy, Continuation<? super APIResult<GuestResult>> continuation) throws Throwable {
        C01811 c01811;
        EventAction eventAction;
        String str;
        String str2;
        String str3;
        String str4;
        int i;
        String str5;
        String str6;
        String str7;
        Context context2;
        IdentityOptions identityOptions2;
        IdentityPage identityPage;
        IdentityOptions identityOptions3;
        Map map;
        int i2;
        int i3;
        Identity identity;
        Context context3;
        IdentityOptions identityOptions4;
        Gson gson;
        UXProxy uXProxy2;
        TelemetryEventKey telemetryEventKey;
        UXProxy uXProxy3;
        Identity identity2;
        Context context4;
        TelemetryEventKey telemetryEventKey2;
        IdentityOptions identityOptions5;
        IdentityPage identityPage2;
        Object obj;
        UXProxy uXProxy4;
        Gson gson2;
        int i4;
        String loginValue;
        IdentityOptions.DisplayOptions displayOptions;
        Boolean darkTheme;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        String str8;
        String str9;
        String str10;
        TelemetryEventKey telemetryEventKey3;
        String str11;
        Identity identity3;
        Object objB;
        TelemetryEventKey telemetryEventKey4;
        PlatformExperience platform;
        TelemetryEventKey telemetryEventKey5;
        IdentityOptions identityOptions6;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        Object objBeginUXProxyFlow;
        TelemetryEventKey telemetryEventKey6;
        Boolean suppressCreateAccount$IdentitySDK_release;
        String str18;
        IdentityOptions identityOptions7;
        Boolean suppressCreateAccount$IdentitySDK_release2;
        IdentityOptions.DisplayOptions displayOptions2;
        String str19;
        Identity identity4;
        Object objB2;
        TelemetryEventKey telemetryEventKey7;
        Identity identity5;
        FlowResult flowResult2;
        TelemetryEventKey telemetryEventKey8;
        com.disney.id.android.core.guest.Guest guest;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release;
        String str20;
        APIResult aPIResult;
        FlowResult flowResult3;
        TelemetryEventKey telemetryEventKey9;
        com.disney.id.android.core.guest.Guest guest2;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release2;
        String str21;
        FlowResult flowResult4;
        TelemetryEventKey telemetryEventKey10;
        com.disney.id.android.core.guest.Guest guest3;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release3;
        String str22;
        UXProxy uXProxy5 = uXProxy;
        if (continuation instanceof C01811) {
            c01811 = (C01811) continuation;
            int i5 = c01811.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c01811.label = i5 - Integer.MIN_VALUE;
            } else {
                c01811 = new C01811(continuation);
            }
        } else {
            c01811 = new C01811(continuation);
        }
        C01811 c01812 = c01811;
        Object obj2 = c01812.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = c01812.label;
        String str23 = BridgeResult.LOGIN_FAILURE;
        String str24 = ")";
        Object obj3 = obj2;
        String str25 = "Timed out waiting for web page to be ready";
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj3);
            IdentityPage.IdentityFlow identityFlow = IdentityPage.IdentityFlow.INSTANCE;
            eventAction = EventAction.API_LAUNCH_IDENTITYFLOW;
            Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Launching Identity Flow", null, null, 12, null);
            IdentityOptions defaultOptions = getDefaultOptions();
            str = "Launching Identity Flow";
            IdentityOptions identityOptions8 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
            Telemetry telemetry$IdentitySDK_release = getTelemetry$IdentitySDK_release();
            boolean z = (identityOptions8 != null ? identityOptions8.getLoginValue() : null) != null;
            StringBuilder sb = new StringBuilder();
            str2 = "USER_CANCELLED";
            sb.append("loginValueProvided(");
            sb.append(z);
            sb.append(")");
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(telemetry$IdentitySDK_release, null, eventAction, sb.toString(), null, null, false, null, identityOptions8, 121, null);
            IdentityOptions identityOptions9 = identityOptions8;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            str3 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
            str4 = "Failure loading the Guest";
            getBiometrics$IdentitySDK_release().setBiometricBypassCancelled(false);
            getBiometrics$IdentitySDK_release().setBiometricAuthenticated(false);
            IdentitySDKError identitySDKErrorCheckLoginState = checkLoginState(identityFlow, telemetryEventKeyStartEvent$default);
            if (identitySDKErrorCheckLoginState != null) {
                return new APIResult(null, identitySDKErrorCheckLoginState);
            }
            i = (identityFlow != null || Intrinsics.areEqual(identityFlow, IdentityPage.Reauth.INSTANCE)) ? 1 : 0;
            if (identityOptions9 != null && (displayOptions = identityOptions9.getDisplayOptions()) != null && (darkTheme = displayOptions.getDarkTheme()) != null) {
                linkedHashMap.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
                Unit unit = Unit.INSTANCE;
            }
            Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            if (identityOptions9 != null && (loginValue = identityOptions9.getLoginValue()) != null) {
                Map mapMapOf = MapsKt.mapOf(TuplesKt.to(LOGIN_HINT_KEY, loginValue));
                linkedHashMap.put(TWDC_AUTH_OPTIONS_KEY, gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.toJson(mapMapOf) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, mapMapOf));
                Unit unit2 = Unit.INSTANCE;
            }
            if (uXProxy5 == null && i != 0 && shouldAttemptBypassAuthUI(telemetryEventKeyStartEvent$default)) {
                com.disney.id.android.core.biometrics.BiometricSupport biometrics$IdentitySDK_release = getBiometrics$IdentitySDK_release();
                c01812.L$0 = SpillingKt.nullOutSpilledVariable(context);
                c01812.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c01812.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy5);
                c01812.L$3 = this;
                c01812.L$4 = context;
                c01812.L$5 = identityFlow;
                c01812.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
                c01812.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c01812.L$8 = uXProxy5;
                c01812.L$9 = SpillingKt.nullOutSpilledVariable(str);
                c01812.L$10 = telemetryEventKeyStartEvent$default;
                c01812.L$11 = linkedHashMap;
                c01812.L$12 = identityOptions9;
                c01812.L$13 = SpillingKt.nullOutSpilledVariable(gsonCreateStandardGson$default);
                c01812.I$0 = 0;
                c01812.I$1 = i;
                c01812.label = 1;
                Object objBypassAuthUI = biometrics$IdentitySDK_release.bypassAuthUI(context, telemetryEventKeyStartEvent$default, c01812);
                if (objBypassAuthUI != coroutine_suspended) {
                    identityOptions2 = identityOptions;
                    identity2 = this;
                    context4 = context;
                    context2 = context4;
                    identityOptions3 = identityOptions9;
                    telemetryEventKey2 = telemetryEventKeyStartEvent$default;
                    map = linkedHashMap;
                    identityOptions5 = identityOptions2;
                    identityPage2 = identityFlow;
                    obj = objBypassAuthUI;
                    uXProxy4 = uXProxy5;
                    gson2 = gsonCreateStandardGson$default;
                    i4 = 0;
                }
            } else {
                str5 = str4;
                str6 = str23;
                str7 = str24;
                context2 = context;
                identityOptions2 = identityOptions;
                identityPage = identityFlow;
                identityOptions3 = identityOptions9;
                map = linkedHashMap;
                i2 = i;
                i3 = 0;
                identity = this;
                context3 = context2;
                identityOptions4 = identityOptions2;
                gson = gsonCreateStandardGson$default;
                uXProxy2 = uXProxy5;
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                uXProxy3 = uXProxy2;
                if (identity.shouldUseUXProxy(uXProxy2, telemetryEventKey)) {
                    if (identityOptions3 != null || (displayOptions2 = identityOptions3.getDisplayOptions()) == null) {
                        platform = null;
                    } else {
                        platform = displayOptions2.getPlatform();
                    }
                    if (platform == null) {
                        if (identityOptions3 != null) {
                            suppressCreateAccount$IdentitySDK_release = identityOptions3.getSuppressCreateAccount$IdentitySDK_release();
                        } else {
                            suppressCreateAccount$IdentitySDK_release = null;
                        }
                        if (suppressCreateAccount$IdentitySDK_release == null) {
                            str18 = "suppressCreateAccount and ";
                        } else {
                            str18 = "";
                        }
                        String str26 = str18 + "platform is required in DisplayOptions for launch calls";
                        Telemetry telemetry$IdentitySDK_release2 = identity.getTelemetry$IdentitySDK_release();
                        identityOptions7 = identityOptions3;
                        TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                        TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                        if (identityOptions7 != null) {
                            suppressCreateAccount$IdentitySDK_release2 = identityOptions7.getSuppressCreateAccount$IdentitySDK_release();
                        } else {
                            suppressCreateAccount$IdentitySDK_release2 = null;
                        }
                        Telemetry.finishEvent$default(telemetry$IdentitySDK_release2, telemetryEventKey, telemetryErrorCategory, telemetryErrorCode, "missing(platform" + (suppressCreateAccount$IdentitySDK_release2 == null ? ",suppressCreateAccount" : "") + str7, false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str26), 1, null);
                    }
                    telemetryEventKey5 = telemetryEventKey;
                    identityOptions6 = identityOptions3;
                    if (identityOptions6.getSuppressCreateAccount$IdentitySDK_release() == null) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, null);
                    }
                    LaunchDSLFlow dslFlowType = identityPage.getDslFlowType();
                    c01812.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                    c01812.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions2);
                    c01812.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy3);
                    c01812.L$3 = identity;
                    c01812.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                    c01812.L$5 = SpillingKt.nullOutSpilledVariable(identityPage);
                    c01812.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
                    c01812.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions4);
                    c01812.L$8 = SpillingKt.nullOutSpilledVariable(uXProxy2);
                    c01812.L$9 = SpillingKt.nullOutSpilledVariable(str);
                    c01812.L$10 = telemetryEventKey5;
                    c01812.L$11 = SpillingKt.nullOutSpilledVariable(map);
                    c01812.L$12 = SpillingKt.nullOutSpilledVariable(identityOptions6);
                    c01812.L$13 = SpillingKt.nullOutSpilledVariable(gson);
                    c01812.I$0 = i3;
                    c01812.I$1 = i2;
                    c01812.label = 3;
                    str12 = str7;
                    str13 = str6;
                    str14 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                    str15 = " *****";
                    str16 = str3;
                    str17 = str2;
                    objBeginUXProxyFlow = identity.beginUXProxyFlow(dslFlowType, telemetryEventKey5, identityOptions6, uXProxy2, c01812);
                    if (objBeginUXProxyFlow != coroutine_suspended) {
                        obj3 = objBeginUXProxyFlow;
                        telemetryEventKey6 = telemetryEventKey5;
                        flowResult3 = (FlowResult) obj3;
                        Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str14 + flowResult3.getFlow() + str15, null, null, 12, null);
                        if (flowResult3 instanceof FlowResult.LoginSuccess) {
                        }
                        telemetryEventKey9 = telemetryEventKey6;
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
                            str21 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                            str21 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                            str21 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                            str21 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        } else {
                            str21 = str13;
                        }
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey9, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str21 + str12, false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str5));
                    }
                } else {
                    Identity identity6 = identity;
                    str8 = str7;
                    str9 = str6;
                    str10 = str3;
                    telemetryEventKey3 = telemetryEventKey;
                    str11 = str2;
                    launchIdentity$default(identity6, context2, identityPage, telemetryEventKey3, map, identityOptions3, null, 32, null);
                    UXProxy uXProxy6 = uXProxy3;
                    identity3 = identity6;
                    c0 c0Var = flowResult;
                    c01812.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                    c01812.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions2);
                    c01812.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy6);
                    c01812.L$3 = SpillingKt.nullOutSpilledVariable(identity3);
                    c01812.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                    c01812.L$5 = SpillingKt.nullOutSpilledVariable(identityPage);
                    c01812.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
                    c01812.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions4);
                    c01812.L$8 = SpillingKt.nullOutSpilledVariable(uXProxy2);
                    c01812.L$9 = SpillingKt.nullOutSpilledVariable(str);
                    c01812.L$10 = telemetryEventKey3;
                    c01812.L$11 = SpillingKt.nullOutSpilledVariable(map);
                    c01812.L$12 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                    c01812.L$13 = SpillingKt.nullOutSpilledVariable(gson);
                    c01812.L$14 = identity3;
                    c01812.I$0 = i3;
                    c01812.I$1 = i2;
                    c01812.label = 4;
                    objB = k.B(c0Var, c01812);
                    if (objB != coroutine_suspended) {
                        telemetryEventKey4 = telemetryEventKey3;
                        flowResult4 = (FlowResult) objB;
                        Stumper.i$default(identity3.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult4.getFlow() + " *****", null, null, 12, null);
                        if (flowResult4 instanceof FlowResult.LoginSuccess) {
                        }
                        telemetryEventKey10 = telemetryEventKey4;
                        identity3.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey10);
                        guest3 = identity3.getSession$IdentitySDK_release().guest();
                        if (guest3 != null) {
                            guestExposedCopy$IdentitySDK_release3 = guest3.exposedCopy$IdentitySDK_release();
                        } else {
                            guestExposedCopy$IdentitySDK_release3 = null;
                        }
                        if (guestExposedCopy$IdentitySDK_release3 != null) {
                            Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey10, null, null, null, false, null, 62, null);
                            return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release3, flowResult4 instanceof FlowResult.RegisterSuccess), null);
                        }
                        if (flowResult4 instanceof FlowResult.ProfileSuccess) {
                            str22 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult4 instanceof FlowResult.ReauthSuccess) {
                            str22 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult4 instanceof FlowResult.RegisterSuccess) {
                            str22 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult4 instanceof FlowResult.EmailVerificationSuccess) {
                            str22 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        } else {
                            str22 = str9;
                        }
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey10, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str22 + str8, false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str5));
                    }
                }
            }
            return coroutine_suspended;
        }
        if (i6 != 1) {
            if (i6 == 2) {
                Identity identity7 = (Identity) c01812.L$15;
                TelemetryEventKey telemetryEventKey11 = (TelemetryEventKey) c01812.L$10;
                identity5 = (Identity) c01812.L$3;
                ResultKt.throwOnFailure(obj3);
                telemetryEventKey7 = telemetryEventKey11;
                str2 = "USER_CANCELLED";
                str3 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
                objB2 = obj3;
                identity4 = identity7;
                str19 = ")";
                str5 = "Failure loading the Guest";
                str6 = BridgeResult.LOGIN_FAILURE;
                flowResult2 = (FlowResult) objB2;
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
                            str20 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                            str20 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                            str20 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                            str20 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        } else {
                            str20 = str6;
                        }
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str19, false, null, 48, null);
                        telemetryEventKey8 = telemetryEventKey8;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str5));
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
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, str25));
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
            if (i6 == 3) {
                TelemetryEventKey telemetryEventKey12 = (TelemetryEventKey) c01812.L$10;
                Identity identity8 = (Identity) c01812.L$3;
                ResultKt.throwOnFailure(obj3);
                telemetryEventKey6 = telemetryEventKey12;
                identity = identity8;
                str15 = " *****";
                str14 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                str13 = BridgeResult.LOGIN_FAILURE;
                str17 = "USER_CANCELLED";
                str5 = "Failure loading the Guest";
                str25 = str25;
                str12 = ")";
                str16 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
                flowResult3 = (FlowResult) obj3;
                Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str14 + flowResult3.getFlow() + str15, null, null, 12, null);
                if ((flowResult3 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult3, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                    if (flowResult3 instanceof FlowResult.NewslettersSuccess) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, null, false, null, 62, null);
                        Object newsletters2 = ((FlowResult.NewslettersSuccess) flowResult3).getNewsletters();
                        if (newsletters2 != null) {
                            return new APIResult((GuestResult) newsletters2, null);
                        }
                        throw new NullPointerException(str16);
                    }
                    if (flowResult3 instanceof FlowResult.UserCancelled) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey6, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, str17));
                    }
                    if (flowResult3 instanceof FlowResult.Timeout) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey6, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, str25));
                    }
                    if (!(flowResult3 instanceof FlowResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    FlowResult.Error error2 = (FlowResult.Error) flowResult3;
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey6, error2.getCategory(), error2.getCode(), error2.getData(), false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error2.getCode())));
                }
                telemetryEventKey9 = telemetryEventKey6;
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
                    str21 = BridgeResult.PROFILE_FAILURE;
                } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                    str21 = BridgeResult.REAUTH_FAILURE;
                } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                    str21 = BridgeResult.REGISTER_FAILURE;
                } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                    str21 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                } else {
                    str21 = str13;
                }
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey9, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str21 + str12, false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str5));
            }
            if (i6 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Identity identity9 = (Identity) c01812.L$14;
            TelemetryEventKey telemetryEventKey13 = (TelemetryEventKey) c01812.L$10;
            ResultKt.throwOnFailure(obj3);
            telemetryEventKey4 = telemetryEventKey13;
            str8 = ")";
            str9 = BridgeResult.LOGIN_FAILURE;
            str11 = "USER_CANCELLED";
            objB = obj3;
            str25 = str25;
            identity3 = identity9;
            str5 = "Failure loading the Guest";
            str10 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
            flowResult4 = (FlowResult) objB;
            Stumper.i$default(identity3.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult4.getFlow() + " *****", null, null, 12, null);
            if ((flowResult4 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult4, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                if (flowResult4 instanceof FlowResult.NewslettersSuccess) {
                    Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, null, false, null, 62, null);
                    Object newsletters3 = ((FlowResult.NewslettersSuccess) flowResult4).getNewsletters();
                    if (newsletters3 != null) {
                        return new APIResult((GuestResult) newsletters3, null);
                    }
                    throw new NullPointerException(str10);
                }
                if (flowResult4 instanceof FlowResult.UserCancelled) {
                    Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, str11));
                }
                if (flowResult4 instanceof FlowResult.Timeout) {
                    Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, str25));
                }
                if (!(flowResult4 instanceof FlowResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                FlowResult.Error error3 = (FlowResult.Error) flowResult4;
                Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey4, error3.getCategory(), error3.getCode(), error3.getData(), false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error3.getCode())));
            }
            telemetryEventKey10 = telemetryEventKey4;
            identity3.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey10);
            guest3 = identity3.getSession$IdentitySDK_release().guest();
            if (guest3 != null) {
                guestExposedCopy$IdentitySDK_release3 = guest3.exposedCopy$IdentitySDK_release();
            } else {
                guestExposedCopy$IdentitySDK_release3 = null;
            }
            if (guestExposedCopy$IdentitySDK_release3 != null) {
                Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey10, null, null, null, false, null, 62, null);
                return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release3, flowResult4 instanceof FlowResult.RegisterSuccess), null);
            }
            if (flowResult4 instanceof FlowResult.ProfileSuccess) {
                str22 = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult4 instanceof FlowResult.ReauthSuccess) {
                str22 = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult4 instanceof FlowResult.RegisterSuccess) {
                str22 = BridgeResult.REGISTER_FAILURE;
            } else if (flowResult4 instanceof FlowResult.EmailVerificationSuccess) {
                str22 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
            } else {
                str22 = str9;
            }
            Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey10, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str22 + str8, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str5));
        }
        int i7 = c01812.I$1;
        int i8 = c01812.I$0;
        Gson gson3 = (Gson) c01812.L$13;
        IdentityOptions identityOptions10 = (IdentityOptions) c01812.L$12;
        Map map2 = (Map) c01812.L$11;
        TelemetryEventKey telemetryEventKey14 = (TelemetryEventKey) c01812.L$10;
        String str27 = (String) c01812.L$9;
        UXProxy uXProxy7 = (UXProxy) c01812.L$8;
        IdentityOptions identityOptions11 = (IdentityOptions) c01812.L$7;
        EventAction eventAction2 = (EventAction) c01812.L$6;
        IdentityPage identityPage3 = (IdentityPage) c01812.L$5;
        Context context5 = (Context) c01812.L$4;
        Identity identity10 = (Identity) c01812.L$3;
        UXProxy uXProxy8 = (UXProxy) c01812.L$2;
        identityOptions2 = (IdentityOptions) c01812.L$1;
        context4 = (Context) c01812.L$0;
        ResultKt.throwOnFailure(obj3);
        map = map2;
        identityOptions3 = identityOptions10;
        telemetryEventKey2 = telemetryEventKey14;
        str2 = "USER_CANCELLED";
        obj = obj3;
        identityPage2 = identityPage3;
        context2 = context5;
        identity2 = identity10;
        str = str27;
        uXProxy4 = uXProxy7;
        str23 = BridgeResult.LOGIN_FAILURE;
        str4 = "Failure loading the Guest";
        eventAction = eventAction2;
        gson2 = gson3;
        str3 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
        uXProxy5 = uXProxy8;
        i = i7;
        str24 = ")";
        i4 = i8;
        identityOptions5 = identityOptions11;
        BiometricBypassResult biometricBypassResult = (BiometricBypassResult) obj;
        if (biometricBypassResult instanceof BiometricBypassResult.Authenticated) {
            Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "bypass(success)", null, null, 54, null);
            TelemetryEventKey telemetryEventKey15 = telemetryEventKey2;
            Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, "Successfully bypassed Auth UI with biometrics", null, null, 12, null);
            FlowResult.LoginSuccess loginSuccess = FlowResult.LoginSuccess.INSTANCE;
            Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + loginSuccess.getFlow() + " *****", null, null, 12, null);
            identity2.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey15);
            com.disney.id.android.core.guest.Guest guest4 = identity2.getSession$IdentitySDK_release().guest();
            com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release4 = guest4 != null ? guest4.exposedCopy$IdentitySDK_release() : null;
            if (guestExposedCopy$IdentitySDK_release4 != null) {
                Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey15, null, null, null, false, null, 62, null);
                return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release4, false), null);
            }
            Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey15, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str23 + str24, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str4));
        }
        context3 = context4;
        identityOptions4 = identityOptions5;
        str5 = str4;
        str6 = str23;
        str19 = str24;
        if (biometricBypassResult instanceof BiometricBypassResult.PromptPpu) {
            Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "bypass(prompt_ppu)", null, null, 54, null);
            Stumper.w$default(identity2.getStumper$IdentitySDK_release(), TAG, "Biometric bypass requires PPU, launching Auth UI", null, null, 12, null);
            TelemetryEventKey telemetryEventKey16 = telemetryEventKey2;
            identity2.launchIdentity(context2, IdentityPage.Ppu.INSTANCE, telemetryEventKey16, map, identityOptions3, ((BiometricBypassResult.PromptPpu) biometricBypassResult).getPpuResponseData());
            UXProxy uXProxy9 = uXProxy4;
            identity4 = identity2;
            c0 c0Var2 = flowResult;
            c01812.L$0 = SpillingKt.nullOutSpilledVariable(context3);
            c01812.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions2);
            c01812.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy5);
            c01812.L$3 = identity4;
            c01812.L$4 = SpillingKt.nullOutSpilledVariable(context2);
            c01812.L$5 = SpillingKt.nullOutSpilledVariable(identityPage2);
            c01812.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
            c01812.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions4);
            c01812.L$8 = SpillingKt.nullOutSpilledVariable(uXProxy9);
            c01812.L$9 = SpillingKt.nullOutSpilledVariable(str);
            c01812.L$10 = telemetryEventKey16;
            c01812.L$11 = SpillingKt.nullOutSpilledVariable(map);
            c01812.L$12 = SpillingKt.nullOutSpilledVariable(identityOptions3);
            c01812.L$13 = SpillingKt.nullOutSpilledVariable(gson2);
            c01812.L$14 = SpillingKt.nullOutSpilledVariable(biometricBypassResult);
            c01812.L$15 = identity4;
            c01812.I$0 = i4;
            c01812.I$1 = i;
            c01812.label = 2;
            objB2 = k.B(c0Var2, c01812);
            if (objB2 != coroutine_suspended) {
                telemetryEventKey7 = telemetryEventKey16;
                identity5 = identity4;
                flowResult2 = (FlowResult) objB2;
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
                            str20 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                            str20 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                            str20 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                            str20 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        } else {
                            str20 = str6;
                        }
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str19, false, null, 48, null);
                        telemetryEventKey8 = telemetryEventKey8;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str5));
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
                            str20 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                            str20 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                            str20 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                            str20 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        } else {
                            str20 = str6;
                        }
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str19, false, null, 48, null);
                        telemetryEventKey8 = telemetryEventKey8;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str5));
                    }
                }
                if (aPIResult.getError() != null) {
                    identity5.getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.tokenKey(identity5.getIdentityConfig$IdentitySDK_release()), telemetryEventKey8);
                }
                return aPIResult;
            }
        } else {
            UXProxy uXProxy10 = uXProxy5;
            UXProxy uXProxy11 = uXProxy4;
            IdentityPage identityPage4 = identityPage2;
            String str28 = str3;
            String str29 = str2;
            telemetryEventKey = telemetryEventKey2;
            if (!(biometricBypassResult instanceof BiometricBypassResult.PromptStandardUI)) {
                throw new NoWhenBranchMatchedException();
            }
            Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, "bypass(failed)", null, null, 54, null);
            Stumper.w$default(identity2.getStumper$IdentitySDK_release(), TAG, "Biometric bypass failed, launching Auth UI", null, null, 12, null);
            uXProxy3 = uXProxy10;
            str3 = str28;
            str2 = str29;
            i2 = i;
            identityPage = identityPage4;
            identity = identity2;
            gson = gson2;
            str7 = str19;
            i3 = i4;
            uXProxy2 = uXProxy11;
            if (identity.shouldUseUXProxy(uXProxy2, telemetryEventKey)) {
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
                        str18 = "suppressCreateAccount and ";
                    } else {
                        str18 = "";
                    }
                    String str210 = str18 + "platform is required in DisplayOptions for launch calls";
                    Telemetry telemetry$IdentitySDK_release3 = identity.getTelemetry$IdentitySDK_release();
                    identityOptions7 = identityOptions3;
                    TelemetryErrorCategory telemetryErrorCategory2 = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                    TelemetryErrorCode telemetryErrorCode2 = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                    if (identityOptions7 != null) {
                        suppressCreateAccount$IdentitySDK_release2 = identityOptions7.getSuppressCreateAccount$IdentitySDK_release();
                    } else {
                        suppressCreateAccount$IdentitySDK_release2 = null;
                    }
                    if (suppressCreateAccount$IdentitySDK_release2 == null) {
                    }
                    Telemetry.finishEvent$default(telemetry$IdentitySDK_release3, telemetryEventKey, telemetryErrorCategory2, telemetryErrorCode2, "missing(platform" + (suppressCreateAccount$IdentitySDK_release2 == null ? ",suppressCreateAccount" : "") + str7, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str210), 1, null);
                }
                telemetryEventKey5 = telemetryEventKey;
                identityOptions6 = identityOptions3;
                if (identityOptions6.getSuppressCreateAccount$IdentitySDK_release() == null) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, null);
                }
                LaunchDSLFlow dslFlowType2 = identityPage.getDslFlowType();
                c01812.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                c01812.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions2);
                c01812.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy3);
                c01812.L$3 = identity;
                c01812.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                c01812.L$5 = SpillingKt.nullOutSpilledVariable(identityPage);
                c01812.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
                c01812.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions4);
                c01812.L$8 = SpillingKt.nullOutSpilledVariable(uXProxy2);
                c01812.L$9 = SpillingKt.nullOutSpilledVariable(str);
                c01812.L$10 = telemetryEventKey5;
                c01812.L$11 = SpillingKt.nullOutSpilledVariable(map);
                c01812.L$12 = SpillingKt.nullOutSpilledVariable(identityOptions6);
                c01812.L$13 = SpillingKt.nullOutSpilledVariable(gson);
                c01812.I$0 = i3;
                c01812.I$1 = i2;
                c01812.label = 3;
                str12 = str7;
                str13 = str6;
                str14 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                str15 = " *****";
                str16 = str3;
                str17 = str2;
                objBeginUXProxyFlow = identity.beginUXProxyFlow(dslFlowType2, telemetryEventKey5, identityOptions6, uXProxy2, c01812);
                if (objBeginUXProxyFlow != coroutine_suspended) {
                    obj3 = objBeginUXProxyFlow;
                    telemetryEventKey6 = telemetryEventKey5;
                    flowResult3 = (FlowResult) obj3;
                    Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str14 + flowResult3.getFlow() + str15, null, null, 12, null);
                    if (flowResult3 instanceof FlowResult.LoginSuccess) {
                    }
                    telemetryEventKey9 = telemetryEventKey6;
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
                        str21 = BridgeResult.PROFILE_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                        str21 = BridgeResult.REAUTH_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                        str21 = BridgeResult.REGISTER_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                        str21 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                    } else {
                        str21 = str13;
                    }
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey9, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str21 + str12, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str5));
                }
            } else {
                Identity identity11 = identity;
                str8 = str7;
                str9 = str6;
                str10 = str3;
                telemetryEventKey3 = telemetryEventKey;
                str11 = str2;
                launchIdentity$default(identity11, context2, identityPage, telemetryEventKey3, map, identityOptions3, null, 32, null);
                UXProxy uXProxy12 = uXProxy3;
                identity3 = identity11;
                c0 c0Var3 = flowResult;
                c01812.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                c01812.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions2);
                c01812.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy12);
                c01812.L$3 = SpillingKt.nullOutSpilledVariable(identity3);
                c01812.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                c01812.L$5 = SpillingKt.nullOutSpilledVariable(identityPage);
                c01812.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
                c01812.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions4);
                c01812.L$8 = SpillingKt.nullOutSpilledVariable(uXProxy2);
                c01812.L$9 = SpillingKt.nullOutSpilledVariable(str);
                c01812.L$10 = telemetryEventKey3;
                c01812.L$11 = SpillingKt.nullOutSpilledVariable(map);
                c01812.L$12 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                c01812.L$13 = SpillingKt.nullOutSpilledVariable(gson);
                c01812.L$14 = identity3;
                c01812.I$0 = i3;
                c01812.I$1 = i2;
                c01812.label = 4;
                objB = k.B(c0Var3, c01812);
                if (objB != coroutine_suspended) {
                    telemetryEventKey4 = telemetryEventKey3;
                    flowResult4 = (FlowResult) objB;
                    Stumper.i$default(identity3.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult4.getFlow() + " *****", null, null, 12, null);
                    if (flowResult4 instanceof FlowResult.LoginSuccess) {
                    }
                    telemetryEventKey10 = telemetryEventKey4;
                    identity3.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey10);
                    guest3 = identity3.getSession$IdentitySDK_release().guest();
                    if (guest3 != null) {
                        guestExposedCopy$IdentitySDK_release3 = guest3.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release3 = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release3 != null) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey10, null, null, null, false, null, 62, null);
                        return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release3, flowResult4 instanceof FlowResult.RegisterSuccess), null);
                    }
                    if (flowResult4 instanceof FlowResult.ProfileSuccess) {
                        str22 = BridgeResult.PROFILE_FAILURE;
                    } else if (flowResult4 instanceof FlowResult.ReauthSuccess) {
                        str22 = BridgeResult.REAUTH_FAILURE;
                    } else if (flowResult4 instanceof FlowResult.RegisterSuccess) {
                        str22 = BridgeResult.REGISTER_FAILURE;
                    } else if (flowResult4 instanceof FlowResult.EmailVerificationSuccess) {
                        str22 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                    } else {
                        str22 = str9;
                    }
                    Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey10, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str22 + str8, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str5));
                }
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:220:0x08c6  */
    /* JADX WARN: Code duplicated, block: B:221:0x08cb  */
    /* JADX WARN: Code duplicated, block: B:223:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:225:0x08f4  */
    /* JADX WARN: Code duplicated, block: B:227:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:228:0x08fd  */
    /* JADX WARN: Code duplicated, block: B:230:0x0901  */
    /* JADX WARN: Code duplicated, block: B:231:0x0904  */
    /* JADX WARN: Code duplicated, block: B:233:0x0908  */
    /* JADX WARN: Code duplicated, block: B:234:0x090b  */
    /* JADX WARN: Code duplicated, block: B:236:0x090f  */
    /* JADX WARN: Code duplicated, block: B:237:0x0912  */
    /* JADX WARN: Code duplicated, block: B:279:0x0ade  */
    /* JADX WARN: Code duplicated, block: B:280:0x0ae3  */
    /* JADX WARN: Code duplicated, block: B:282:0x0ae6  */
    /* JADX WARN: Code duplicated, block: B:284:0x0b0d  */
    /* JADX WARN: Code duplicated, block: B:286:0x0b13  */
    /* JADX WARN: Code duplicated, block: B:287:0x0b16  */
    /* JADX WARN: Code duplicated, block: B:289:0x0b1a  */
    /* JADX WARN: Code duplicated, block: B:290:0x0b1d  */
    /* JADX WARN: Code duplicated, block: B:292:0x0b21  */
    /* JADX WARN: Code duplicated, block: B:293:0x0b24  */
    /* JADX WARN: Code duplicated, block: B:295:0x0b28  */
    /* JADX WARN: Code duplicated, block: B:296:0x0b2b  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object launchNewsletters(Context context, String str, IdentityOptions identityOptions, Continuation<? super APIResult<com.disney.id.android.model.NewslettersResult>> continuation) throws Throwable {
        C01821 c01821;
        EventAction eventAction;
        IdentityOptions identityOptions2;
        String str2;
        com.disney.id.android.model.AgeBand ageBand;
        Identity identity;
        Context context2;
        Context context3;
        String str3;
        Gson gson;
        IdentityPage identityPage;
        Map map;
        IdentityOptions identityOptions3;
        IdentityOptions identityOptions4;
        TelemetryEventKey telemetryEventKey;
        int i;
        int i2;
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
        TelemetryEventKey telemetryEventKey5;
        com.disney.id.android.core.guest.Guest guest3;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release2;
        String str8;
        Identity identity4;
        Identity identity5;
        TelemetryEventKey telemetryEventKey6;
        TelemetryEventKey telemetryEventKey7;
        String str9;
        APIResult aPIResult;
        if (continuation instanceof C01821) {
            c01821 = (C01821) continuation;
            int i3 = c01821.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c01821.label = i3 - Integer.MIN_VALUE;
            } else {
                c01821 = new C01821(continuation);
            }
        } else {
            c01821 = new C01821(continuation);
        }
        C01821 c01822 = c01821;
        Object objB = c01822.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c01822.label;
        String str10 = BridgeResult.LOGIN_FAILURE;
        String str11 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
        if (i4 != 0) {
            if (i4 == 1) {
                int i5 = c01822.I$1;
                int i6 = c01822.I$0;
                Gson gson2 = (Gson) c01822.L$12;
                IdentityOptions identityOptions5 = (IdentityOptions) c01822.L$11;
                Map map2 = (Map) c01822.L$10;
                TelemetryEventKey telemetryEventKey8 = (TelemetryEventKey) c01822.L$9;
                String str12 = (String) c01822.L$8;
                IdentityOptions identityOptions6 = (IdentityOptions) c01822.L$7;
                EventAction eventAction2 = (EventAction) c01822.L$6;
                IdentityPage identityPage2 = (IdentityPage) c01822.L$5;
                Context context4 = (Context) c01822.L$4;
                Identity identity6 = (Identity) c01822.L$3;
                IdentityOptions identityOptions7 = (IdentityOptions) c01822.L$2;
                String str13 = (String) c01822.L$1;
                Context context5 = (Context) c01822.L$0;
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
                    c01822.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                    c01822.L$1 = SpillingKt.nullOutSpilledVariable(str13);
                    c01822.L$2 = SpillingKt.nullOutSpilledVariable(identityOptions7);
                    c01822.L$3 = identity4;
                    c01822.L$4 = SpillingKt.nullOutSpilledVariable(context4);
                    c01822.L$5 = SpillingKt.nullOutSpilledVariable(identityPage2);
                    c01822.L$6 = SpillingKt.nullOutSpilledVariable(eventAction2);
                    c01822.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions6);
                    c01822.L$8 = SpillingKt.nullOutSpilledVariable(str12);
                    c01822.L$9 = telemetryEventKey8;
                    c01822.L$10 = SpillingKt.nullOutSpilledVariable(map2);
                    c01822.L$11 = SpillingKt.nullOutSpilledVariable(identityOptions5);
                    c01822.L$12 = SpillingKt.nullOutSpilledVariable(gson2);
                    c01822.L$13 = SpillingKt.nullOutSpilledVariable(biometricBypassResult);
                    c01822.L$14 = identity4;
                    c01822.I$0 = i6;
                    c01822.I$1 = i5;
                    c01822.label = 2;
                    objB = k.B(c0Var, c01822);
                    if (objB != coroutine_suspended) {
                        identity5 = identity4;
                        telemetryEventKey6 = telemetryEventKey8;
                    }
                } else {
                    if (!(biometricBypassResult instanceof BiometricBypassResult.PromptStandardUI)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Telemetry.appendCodes$default(identity6.getTelemetry$IdentitySDK_release(), telemetryEventKey8, null, null, "bypass(failed)", null, null, 54, null);
                    Stumper.w$default(identity6.getStumper$IdentitySDK_release(), TAG, "Biometric bypass failed, launching Auth UI", null, null, 12, null);
                    str2 = str12;
                    i2 = i5;
                    map = map2;
                    identityOptions4 = identityOptions5;
                    telemetryEventKey = telemetryEventKey8;
                    eventAction = eventAction2;
                    identityOptions2 = identityOptions7;
                    context2 = context5;
                    gson = gson2;
                    identity = identity6;
                    i = i6;
                    identityPage = identityPage2;
                    str3 = str13;
                    identityOptions3 = identityOptions6;
                    context3 = context4;
                }
                return coroutine_suspended;
            }
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    identity2 = (Identity) c01822.L$13;
                    TelemetryEventKey telemetryEventKey9 = (TelemetryEventKey) c01822.L$9;
                    ResultKt.throwOnFailure(objB);
                    str4 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                    telemetryEventKey2 = telemetryEventKey9;
                    str10 = BridgeResult.LOGIN_FAILURE;
                    str11 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                    flowResult3 = (FlowResult) objB;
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
                        if (flowResult3 instanceof FlowResult.UserCancelled) {
                            Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, "USER_CANCELLED"));
                        }
                        if (flowResult3 instanceof FlowResult.Timeout) {
                            Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, "Timed out waiting for web page to be ready"));
                        }
                        if (!(flowResult3 instanceof FlowResult.Error)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        FlowResult.Error error = (FlowResult.Error) flowResult3;
                        Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, error.getCategory(), error.getCode(), error.getData(), false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error.getCode())));
                    }
                    telemetryEventKey5 = telemetryEventKey2;
                    identity2.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey5);
                    guest3 = identity2.getSession$IdentitySDK_release().guest();
                    if (guest3 != null) {
                        guestExposedCopy$IdentitySDK_release2 = guest3.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release2 = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release2 != null) {
                        Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey5, null, null, null, false, null, 62, null);
                        return new APIResult((com.disney.id.android.model.NewslettersResult) new GuestResult(guestExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess), null);
                    }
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
                    Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str8 + ")", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
                }
                TelemetryEventKey telemetryEventKey10 = (TelemetryEventKey) c01822.L$9;
                identity3 = (Identity) c01822.L$3;
                ResultKt.throwOnFailure(objB);
                telemetryEventKey3 = telemetryEventKey10;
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
            identity4 = (Identity) c01822.L$14;
            TelemetryEventKey telemetryEventKey11 = (TelemetryEventKey) c01822.L$9;
            identity5 = (Identity) c01822.L$3;
            ResultKt.throwOnFailure(objB);
            telemetryEventKey6 = telemetryEventKey11;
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
        identity = this;
        context2 = context;
        context3 = context2;
        str3 = str;
        gson = gsonCreateStandardGson$default;
        identityPage = newsletters4;
        map = linkedHashMap;
        identityOptions3 = identityOptions2;
        identityOptions4 = identityOptions8;
        telemetryEventKey = telemetryEventKeyStartEvent$default;
        i = 0;
        i2 = 0;
        if (identity.shouldUseUXProxy(null, telemetryEventKey)) {
            if (((identityOptions4 == null || (displayOptions2 = identityOptions4.getDisplayOptions()) == null) ? null : displayOptions2.getPlatform()) == null) {
                String str15 = ((identityOptions4 != null ? identityOptions4.getSuppressCreateAccount$IdentitySDK_release() : null) == null ? "suppressCreateAccount and " : "") + "platform is required in DisplayOptions for launch calls";
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(platform" + ((identityOptions4 != null ? identityOptions4.getSuppressCreateAccount$IdentitySDK_release() : null) == null ? ",suppressCreateAccount" : "") + ")", false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str15), 1, null);
            }
            TelemetryEventKey telemetryEventKey12 = telemetryEventKey;
            if (identityOptions4.getSuppressCreateAccount$IdentitySDK_release() == null) {
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey12, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, null);
            }
            IdentityOptions identityOptions9 = identityOptions3;
            LaunchDSLFlow dslFlowType = identityPage.getDslFlowType();
            c01822.L$0 = SpillingKt.nullOutSpilledVariable(context2);
            c01822.L$1 = SpillingKt.nullOutSpilledVariable(str3);
            c01822.L$2 = SpillingKt.nullOutSpilledVariable(identityOptions2);
            c01822.L$3 = identity;
            c01822.L$4 = SpillingKt.nullOutSpilledVariable(context3);
            c01822.L$5 = SpillingKt.nullOutSpilledVariable(identityPage);
            c01822.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
            c01822.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions9);
            c01822.L$8 = SpillingKt.nullOutSpilledVariable(str2);
            c01822.L$9 = telemetryEventKey12;
            c01822.L$10 = SpillingKt.nullOutSpilledVariable(map);
            c01822.L$11 = SpillingKt.nullOutSpilledVariable(identityOptions4);
            c01822.L$12 = SpillingKt.nullOutSpilledVariable(gson);
            c01822.I$0 = i;
            c01822.I$1 = i2;
            c01822.label = 3;
            str5 = ")";
            identitySDKError = null;
            str6 = "***** Inside handleFlowResult(). FlowResult.flow = ";
            objBeginUXProxyFlow = identity.beginUXProxyFlow(dslFlowType, telemetryEventKey12, identityOptions4, null, c01822);
            if (objBeginUXProxyFlow != coroutine_suspended) {
                identity3 = identity;
                telemetryEventKey3 = telemetryEventKey12;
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
            TelemetryEventKey telemetryEventKey13 = telemetryEventKey;
            str4 = "***** Inside handleFlowResult(). FlowResult.flow = ";
            launchIdentity$default(identity, context3, identityPage, telemetryEventKey13, map, identityOptions4, null, 32, null);
            Gson gson3 = gson;
            c0 c0Var2 = flowResult;
            c01822.L$0 = SpillingKt.nullOutSpilledVariable(context2);
            c01822.L$1 = SpillingKt.nullOutSpilledVariable(str3);
            c01822.L$2 = SpillingKt.nullOutSpilledVariable(identityOptions2);
            c01822.L$3 = SpillingKt.nullOutSpilledVariable(identity);
            c01822.L$4 = SpillingKt.nullOutSpilledVariable(context3);
            c01822.L$5 = SpillingKt.nullOutSpilledVariable(identityPage);
            c01822.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
            c01822.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions3);
            c01822.L$8 = SpillingKt.nullOutSpilledVariable(str2);
            c01822.L$9 = telemetryEventKey13;
            c01822.L$10 = SpillingKt.nullOutSpilledVariable(map);
            c01822.L$11 = SpillingKt.nullOutSpilledVariable(identityOptions4);
            c01822.L$12 = SpillingKt.nullOutSpilledVariable(gson3);
            c01822.L$13 = identity;
            c01822.I$0 = i;
            c01822.I$1 = i2;
            c01822.label = 4;
            Object objB2 = k.B(c0Var2, c01822);
            if (objB2 != coroutine_suspended) {
                telemetryEventKey2 = telemetryEventKey13;
                objB = objB2;
                identity2 = identity;
                flowResult3 = (FlowResult) objB;
                Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, str4 + flowResult3.getFlow() + " *****", null, null, 12, null);
                if (flowResult3 instanceof FlowResult.LoginSuccess) {
                }
                telemetryEventKey5 = telemetryEventKey2;
                identity2.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey5);
                guest3 = identity2.getSession$IdentitySDK_release().guest();
                if (guest3 != null) {
                    guestExposedCopy$IdentitySDK_release2 = guest3.exposedCopy$IdentitySDK_release();
                } else {
                    guestExposedCopy$IdentitySDK_release2 = null;
                }
                if (guestExposedCopy$IdentitySDK_release2 != null) {
                    Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey5, null, null, null, false, null, 62, null);
                    return new APIResult((com.disney.id.android.model.NewslettersResult) new GuestResult(guestExposedCopy$IdentitySDK_release2, flowResult3 instanceof FlowResult.RegisterSuccess), null);
                }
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
                Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str8 + ")", false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, "Failure loading the Guest"));
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:117:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:118:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:120:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:121:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:123:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:124:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:126:0x0601  */
    /* JADX WARN: Code duplicated, block: B:127:0x0604  */
    /* JADX WARN: Code duplicated, block: B:129:0x0608  */
    /* JADX WARN: Code duplicated, block: B:130:0x060b  */
    /* JADX WARN: Code duplicated, block: B:132:0x060f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0612  */
    /* JADX WARN: Code duplicated, block: B:137:0x064e  */
    /* JADX WARN: Code duplicated, block: B:147:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:151:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:153:0x06e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:155:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:158:0x06f2  */
    /* JADX WARN: Code duplicated, block: B:159:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:162:0x0713  */
    /* JADX WARN: Code duplicated, block: B:163:0x0718  */
    /* JADX WARN: Code duplicated, block: B:165:0x071b  */
    /* JADX WARN: Code duplicated, block: B:168:0x074d  */
    /* JADX WARN: Code duplicated, block: B:170:0x0757  */
    /* JADX WARN: Code duplicated, block: B:172:0x077f  */
    /* JADX WARN: Code duplicated, block: B:175:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:178:0x0827  */
    /* JADX WARN: Code duplicated, block: B:211:0x0917  */
    /* JADX WARN: Code duplicated, block: B:212:0x091c  */
    /* JADX WARN: Code duplicated, block: B:214:0x091f  */
    /* JADX WARN: Code duplicated, block: B:216:0x0944  */
    /* JADX WARN: Code duplicated, block: B:218:0x094a  */
    /* JADX WARN: Code duplicated, block: B:219:0x094d  */
    /* JADX WARN: Code duplicated, block: B:221:0x0951  */
    /* JADX WARN: Code duplicated, block: B:222:0x0954  */
    /* JADX WARN: Code duplicated, block: B:224:0x0958  */
    /* JADX WARN: Code duplicated, block: B:225:0x095b  */
    /* JADX WARN: Code duplicated, block: B:227:0x095f  */
    /* JADX WARN: Code duplicated, block: B:228:0x0962  */
    /* JADX WARN: Code duplicated, block: B:231:0x0997  */
    /* JADX WARN: Code duplicated, block: B:234:0x0a1c  */
    /* JADX WARN: Code duplicated, block: B:237:0x0a4b  */
    /* JADX WARN: Code duplicated, block: B:270:0x0b3b  */
    /* JADX WARN: Code duplicated, block: B:271:0x0b40  */
    /* JADX WARN: Code duplicated, block: B:273:0x0b43  */
    /* JADX WARN: Code duplicated, block: B:275:0x0b68  */
    /* JADX WARN: Code duplicated, block: B:277:0x0b6e  */
    /* JADX WARN: Code duplicated, block: B:278:0x0b71  */
    /* JADX WARN: Code duplicated, block: B:280:0x0b75  */
    /* JADX WARN: Code duplicated, block: B:281:0x0b78  */
    /* JADX WARN: Code duplicated, block: B:283:0x0b7c  */
    /* JADX WARN: Code duplicated, block: B:284:0x0b7f  */
    /* JADX WARN: Code duplicated, block: B:286:0x0b83  */
    /* JADX WARN: Code duplicated, block: B:287:0x0b86  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:95:0x04eb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v21, types: [int] */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6, types: [int] */
    public final Object launchProfile(Context context, IdentityOptions identityOptions, UXProxy uXProxy, Continuation<? super APIResult<GuestResult>> continuation) throws Throwable {
        C01831 c01831;
        EventAction eventAction;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Context context2;
        IdentityOptions identityOptions2;
        IdentityPage identityPage;
        IdentityOptions identityOptions3;
        Map map;
        ?? r3;
        int i;
        Identity identity;
        Context context3;
        IdentityOptions identityOptions4;
        Gson gson;
        UXProxy uXProxy2;
        TelemetryEventKey telemetryEventKey;
        UXProxy uXProxy3;
        Identity identity2;
        Context context4;
        TelemetryEventKey telemetryEventKey2;
        IdentityOptions identityOptions5;
        IdentityPage identityPage2;
        Object obj;
        UXProxy uXProxy4;
        Gson gson2;
        int i2;
        String loginValue;
        IdentityOptions.DisplayOptions displayOptions;
        Boolean darkTheme;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        String str8;
        String str9;
        String str10;
        TelemetryEventKey telemetryEventKey3;
        String str11;
        Identity identity3;
        Object objB;
        TelemetryEventKey telemetryEventKey4;
        PlatformExperience platform;
        TelemetryEventKey telemetryEventKey5;
        IdentityOptions identityOptions6;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        Object objBeginUXProxyFlow;
        TelemetryEventKey telemetryEventKey6;
        Boolean suppressCreateAccount$IdentitySDK_release;
        String str18;
        IdentityOptions identityOptions7;
        Boolean suppressCreateAccount$IdentitySDK_release2;
        IdentityOptions.DisplayOptions displayOptions2;
        ?? r13;
        String str19;
        Identity identity4;
        Object objB2;
        TelemetryEventKey telemetryEventKey7;
        Identity identity5;
        FlowResult flowResult2;
        TelemetryEventKey telemetryEventKey8;
        com.disney.id.android.core.guest.Guest guest;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release;
        String str20;
        APIResult aPIResult;
        FlowResult flowResult3;
        TelemetryEventKey telemetryEventKey9;
        com.disney.id.android.core.guest.Guest guest2;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release2;
        String str21;
        FlowResult flowResult4;
        TelemetryEventKey telemetryEventKey10;
        com.disney.id.android.core.guest.Guest guest3;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release3;
        String str22;
        UXProxy uXProxy5 = uXProxy;
        if (continuation instanceof C01831) {
            c01831 = (C01831) continuation;
            int i3 = c01831.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c01831.label = i3 - Integer.MIN_VALUE;
            } else {
                c01831 = new C01831(continuation);
            }
        } else {
            c01831 = new C01831(continuation);
        }
        C01831 c01832 = c01831;
        Object obj2 = c01832.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c01832.label;
        String str23 = BridgeResult.LOGIN_FAILURE;
        String str24 = ")";
        Object obj3 = obj2;
        String str25 = "Timed out waiting for web page to be ready";
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj3);
            IdentityPage.Profile profile = IdentityPage.Profile.INSTANCE;
            eventAction = EventAction.API_LAUNCH_PROFILE;
            Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Launching Profile", null, null, 12, null);
            IdentityOptions defaultOptions = getDefaultOptions();
            str = "Launching Profile";
            IdentityOptions identityOptions8 = (defaultOptions == null || (identityOptionsMerge$IdentitySDK_release = defaultOptions.merge$IdentitySDK_release(identityOptions)) == null) ? identityOptions : identityOptionsMerge$IdentitySDK_release;
            Telemetry telemetry$IdentitySDK_release = getTelemetry$IdentitySDK_release();
            boolean z = (identityOptions8 != null ? identityOptions8.getLoginValue() : null) != null;
            StringBuilder sb = new StringBuilder();
            str2 = "USER_CANCELLED";
            sb.append("loginValueProvided(");
            sb.append(z);
            sb.append(")");
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(telemetry$IdentitySDK_release, null, eventAction, sb.toString(), null, null, false, null, identityOptions8, 121, null);
            IdentityOptions identityOptions9 = identityOptions8;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            str3 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
            str4 = "Failure loading the Guest";
            getBiometrics$IdentitySDK_release().setBiometricBypassCancelled(false);
            getBiometrics$IdentitySDK_release().setBiometricAuthenticated(false);
            IdentitySDKError identitySDKErrorCheckLoginState = checkLoginState(profile, telemetryEventKeyStartEvent$default);
            if (identitySDKErrorCheckLoginState != null) {
                return new APIResult(null, identitySDKErrorCheckLoginState);
            }
            boolean zAreEqual = Intrinsics.areEqual(profile, IdentityPage.Reauth.INSTANCE);
            if (identityOptions9 != null && (displayOptions = identityOptions9.getDisplayOptions()) != null && (darkTheme = displayOptions.getDarkTheme()) != null) {
                linkedHashMap.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
                Unit unit = Unit.INSTANCE;
            }
            Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            if (identityOptions9 != null && (loginValue = identityOptions9.getLoginValue()) != null) {
                Map mapMapOf = MapsKt.mapOf(TuplesKt.to(LOGIN_HINT_KEY, loginValue));
                linkedHashMap.put(TWDC_AUTH_OPTIONS_KEY, gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.toJson(mapMapOf) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, mapMapOf));
                Unit unit2 = Unit.INSTANCE;
            }
            if (uXProxy5 == null && zAreEqual && shouldAttemptBypassAuthUI(telemetryEventKeyStartEvent$default)) {
                com.disney.id.android.core.biometrics.BiometricSupport biometrics$IdentitySDK_release = getBiometrics$IdentitySDK_release();
                c01832.L$0 = SpillingKt.nullOutSpilledVariable(context);
                c01832.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c01832.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy5);
                c01832.L$3 = this;
                c01832.L$4 = context;
                c01832.L$5 = profile;
                c01832.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
                c01832.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c01832.L$8 = uXProxy5;
                c01832.L$9 = SpillingKt.nullOutSpilledVariable(str);
                c01832.L$10 = telemetryEventKeyStartEvent$default;
                c01832.L$11 = linkedHashMap;
                c01832.L$12 = identityOptions9;
                c01832.L$13 = SpillingKt.nullOutSpilledVariable(gsonCreateStandardGson$default);
                c01832.I$0 = 0;
                c01832.I$1 = zAreEqual ? 1 : 0;
                c01832.label = 1;
                Object objBypassAuthUI = biometrics$IdentitySDK_release.bypassAuthUI(context, telemetryEventKeyStartEvent$default, c01832);
                if (objBypassAuthUI != coroutine_suspended) {
                    identityOptions2 = identityOptions;
                    identity2 = this;
                    context4 = context;
                    context2 = context4;
                    identityOptions3 = identityOptions9;
                    telemetryEventKey2 = telemetryEventKeyStartEvent$default;
                    map = linkedHashMap;
                    identityOptions5 = identityOptions2;
                    identityPage2 = profile;
                    obj = objBypassAuthUI;
                    uXProxy4 = uXProxy5;
                    gson2 = gsonCreateStandardGson$default;
                    i2 = 0;
                    r13 = zAreEqual;
                }
            } else {
                str5 = str4;
                str6 = str23;
                str7 = str24;
                context2 = context;
                identityOptions2 = identityOptions;
                identityPage = profile;
                identityOptions3 = identityOptions9;
                map = linkedHashMap;
                r3 = zAreEqual ? 1 : 0;
                i = 0;
                identity = this;
                context3 = context2;
                identityOptions4 = identityOptions2;
                gson = gsonCreateStandardGson$default;
                uXProxy2 = uXProxy5;
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                uXProxy3 = uXProxy2;
                if (identity.shouldUseUXProxy(uXProxy2, telemetryEventKey)) {
                    if (identityOptions3 != null || (displayOptions2 = identityOptions3.getDisplayOptions()) == null) {
                        platform = null;
                    } else {
                        platform = displayOptions2.getPlatform();
                    }
                    if (platform == null) {
                        if (identityOptions3 != null) {
                            suppressCreateAccount$IdentitySDK_release = identityOptions3.getSuppressCreateAccount$IdentitySDK_release();
                        } else {
                            suppressCreateAccount$IdentitySDK_release = null;
                        }
                        if (suppressCreateAccount$IdentitySDK_release == null) {
                            str18 = "suppressCreateAccount and ";
                        } else {
                            str18 = "";
                        }
                        String str26 = str18 + "platform is required in DisplayOptions for launch calls";
                        Telemetry telemetry$IdentitySDK_release2 = identity.getTelemetry$IdentitySDK_release();
                        identityOptions7 = identityOptions3;
                        TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                        TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                        if (identityOptions7 != null) {
                            suppressCreateAccount$IdentitySDK_release2 = identityOptions7.getSuppressCreateAccount$IdentitySDK_release();
                        } else {
                            suppressCreateAccount$IdentitySDK_release2 = null;
                        }
                        Telemetry.finishEvent$default(telemetry$IdentitySDK_release2, telemetryEventKey, telemetryErrorCategory, telemetryErrorCode, "missing(platform" + (suppressCreateAccount$IdentitySDK_release2 == null ? ",suppressCreateAccount" : "") + str7, false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str26), 1, null);
                    }
                    telemetryEventKey5 = telemetryEventKey;
                    identityOptions6 = identityOptions3;
                    if (identityOptions6.getSuppressCreateAccount$IdentitySDK_release() == null) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, null);
                    }
                    LaunchDSLFlow dslFlowType = identityPage.getDslFlowType();
                    c01832.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                    c01832.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions2);
                    c01832.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy3);
                    c01832.L$3 = identity;
                    c01832.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                    c01832.L$5 = SpillingKt.nullOutSpilledVariable(identityPage);
                    c01832.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
                    c01832.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions4);
                    c01832.L$8 = SpillingKt.nullOutSpilledVariable(uXProxy2);
                    c01832.L$9 = SpillingKt.nullOutSpilledVariable(str);
                    c01832.L$10 = telemetryEventKey5;
                    c01832.L$11 = SpillingKt.nullOutSpilledVariable(map);
                    c01832.L$12 = SpillingKt.nullOutSpilledVariable(identityOptions6);
                    c01832.L$13 = SpillingKt.nullOutSpilledVariable(gson);
                    c01832.I$0 = i;
                    c01832.I$1 = r3;
                    c01832.label = 3;
                    str12 = str7;
                    str13 = str6;
                    str14 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                    str15 = " *****";
                    str16 = str3;
                    str17 = str2;
                    objBeginUXProxyFlow = identity.beginUXProxyFlow(dslFlowType, telemetryEventKey5, identityOptions6, uXProxy2, c01832);
                    if (objBeginUXProxyFlow != coroutine_suspended) {
                        obj3 = objBeginUXProxyFlow;
                        telemetryEventKey6 = telemetryEventKey5;
                        flowResult3 = (FlowResult) obj3;
                        Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str14 + flowResult3.getFlow() + str15, null, null, 12, null);
                        if (flowResult3 instanceof FlowResult.LoginSuccess) {
                        }
                        telemetryEventKey9 = telemetryEventKey6;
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
                            str21 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                            str21 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                            str21 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                            str21 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        } else {
                            str21 = str13;
                        }
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey9, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str21 + str12, false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str5));
                    }
                } else {
                    Identity identity6 = identity;
                    str8 = str7;
                    str9 = str6;
                    str10 = str3;
                    telemetryEventKey3 = telemetryEventKey;
                    str11 = str2;
                    launchIdentity$default(identity6, context2, identityPage, telemetryEventKey3, map, identityOptions3, null, 32, null);
                    UXProxy uXProxy6 = uXProxy3;
                    identity3 = identity6;
                    c0 c0Var = flowResult;
                    c01832.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                    c01832.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions2);
                    c01832.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy6);
                    c01832.L$3 = SpillingKt.nullOutSpilledVariable(identity3);
                    c01832.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                    c01832.L$5 = SpillingKt.nullOutSpilledVariable(identityPage);
                    c01832.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
                    c01832.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions4);
                    c01832.L$8 = SpillingKt.nullOutSpilledVariable(uXProxy2);
                    c01832.L$9 = SpillingKt.nullOutSpilledVariable(str);
                    c01832.L$10 = telemetryEventKey3;
                    c01832.L$11 = SpillingKt.nullOutSpilledVariable(map);
                    c01832.L$12 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                    c01832.L$13 = SpillingKt.nullOutSpilledVariable(gson);
                    c01832.L$14 = identity3;
                    c01832.I$0 = i;
                    c01832.I$1 = r3;
                    c01832.label = 4;
                    objB = k.B(c0Var, c01832);
                    if (objB != coroutine_suspended) {
                        telemetryEventKey4 = telemetryEventKey3;
                        flowResult4 = (FlowResult) objB;
                        Stumper.i$default(identity3.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult4.getFlow() + " *****", null, null, 12, null);
                        if (flowResult4 instanceof FlowResult.LoginSuccess) {
                        }
                        telemetryEventKey10 = telemetryEventKey4;
                        identity3.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey10);
                        guest3 = identity3.getSession$IdentitySDK_release().guest();
                        if (guest3 != null) {
                            guestExposedCopy$IdentitySDK_release3 = guest3.exposedCopy$IdentitySDK_release();
                        } else {
                            guestExposedCopy$IdentitySDK_release3 = null;
                        }
                        if (guestExposedCopy$IdentitySDK_release3 != null) {
                            Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey10, null, null, null, false, null, 62, null);
                            return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release3, flowResult4 instanceof FlowResult.RegisterSuccess), null);
                        }
                        if (flowResult4 instanceof FlowResult.ProfileSuccess) {
                            str22 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult4 instanceof FlowResult.ReauthSuccess) {
                            str22 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult4 instanceof FlowResult.RegisterSuccess) {
                            str22 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult4 instanceof FlowResult.EmailVerificationSuccess) {
                            str22 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        } else {
                            str22 = str9;
                        }
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey10, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str22 + str8, false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str5));
                    }
                }
            }
            return coroutine_suspended;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                Identity identity7 = (Identity) c01832.L$15;
                TelemetryEventKey telemetryEventKey11 = (TelemetryEventKey) c01832.L$10;
                identity5 = (Identity) c01832.L$3;
                ResultKt.throwOnFailure(obj3);
                telemetryEventKey7 = telemetryEventKey11;
                str2 = "USER_CANCELLED";
                str3 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
                objB2 = obj3;
                identity4 = identity7;
                str19 = ")";
                str5 = "Failure loading the Guest";
                str6 = BridgeResult.LOGIN_FAILURE;
                flowResult2 = (FlowResult) objB2;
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
                            str20 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                            str20 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                            str20 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                            str20 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        } else {
                            str20 = str6;
                        }
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str19, false, null, 48, null);
                        telemetryEventKey8 = telemetryEventKey8;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str5));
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
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, str25));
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
            if (i4 == 3) {
                TelemetryEventKey telemetryEventKey12 = (TelemetryEventKey) c01832.L$10;
                Identity identity8 = (Identity) c01832.L$3;
                ResultKt.throwOnFailure(obj3);
                telemetryEventKey6 = telemetryEventKey12;
                identity = identity8;
                str15 = " *****";
                str14 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                str13 = BridgeResult.LOGIN_FAILURE;
                str17 = "USER_CANCELLED";
                str5 = "Failure loading the Guest";
                str25 = str25;
                str12 = ")";
                str16 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
                flowResult3 = (FlowResult) obj3;
                Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str14 + flowResult3.getFlow() + str15, null, null, 12, null);
                if ((flowResult3 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult3, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                    if (flowResult3 instanceof FlowResult.NewslettersSuccess) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey6, null, null, null, false, null, 62, null);
                        Object newsletters2 = ((FlowResult.NewslettersSuccess) flowResult3).getNewsletters();
                        if (newsletters2 != null) {
                            return new APIResult((GuestResult) newsletters2, null);
                        }
                        throw new NullPointerException(str16);
                    }
                    if (flowResult3 instanceof FlowResult.UserCancelled) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey6, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, str17));
                    }
                    if (flowResult3 instanceof FlowResult.Timeout) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey6, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, str25));
                    }
                    if (!(flowResult3 instanceof FlowResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    FlowResult.Error error2 = (FlowResult.Error) flowResult3;
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey6, error2.getCategory(), error2.getCode(), error2.getData(), false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error2.getCode())));
                }
                telemetryEventKey9 = telemetryEventKey6;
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
                    str21 = BridgeResult.PROFILE_FAILURE;
                } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                    str21 = BridgeResult.REAUTH_FAILURE;
                } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                    str21 = BridgeResult.REGISTER_FAILURE;
                } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                    str21 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                } else {
                    str21 = str13;
                }
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey9, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str21 + str12, false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str5));
            }
            if (i4 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Identity identity9 = (Identity) c01832.L$14;
            TelemetryEventKey telemetryEventKey13 = (TelemetryEventKey) c01832.L$10;
            ResultKt.throwOnFailure(obj3);
            telemetryEventKey4 = telemetryEventKey13;
            str8 = ")";
            str9 = BridgeResult.LOGIN_FAILURE;
            str11 = "USER_CANCELLED";
            objB = obj3;
            str25 = str25;
            identity3 = identity9;
            str5 = "Failure loading the Guest";
            str10 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
            flowResult4 = (FlowResult) objB;
            Stumper.i$default(identity3.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult4.getFlow() + " *****", null, null, 12, null);
            if ((flowResult4 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult4, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                if (flowResult4 instanceof FlowResult.NewslettersSuccess) {
                    Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, null, false, null, 62, null);
                    Object newsletters3 = ((FlowResult.NewslettersSuccess) flowResult4).getNewsletters();
                    if (newsletters3 != null) {
                        return new APIResult((GuestResult) newsletters3, null);
                    }
                    throw new NullPointerException(str10);
                }
                if (flowResult4 instanceof FlowResult.UserCancelled) {
                    Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, str11));
                }
                if (flowResult4 instanceof FlowResult.Timeout) {
                    Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, str25));
                }
                if (!(flowResult4 instanceof FlowResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                FlowResult.Error error3 = (FlowResult.Error) flowResult4;
                Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey4, error3.getCategory(), error3.getCode(), error3.getData(), false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error3.getCode())));
            }
            telemetryEventKey10 = telemetryEventKey4;
            identity3.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey10);
            guest3 = identity3.getSession$IdentitySDK_release().guest();
            if (guest3 != null) {
                guestExposedCopy$IdentitySDK_release3 = guest3.exposedCopy$IdentitySDK_release();
            } else {
                guestExposedCopy$IdentitySDK_release3 = null;
            }
            if (guestExposedCopy$IdentitySDK_release3 != null) {
                Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey10, null, null, null, false, null, 62, null);
                return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release3, flowResult4 instanceof FlowResult.RegisterSuccess), null);
            }
            if (flowResult4 instanceof FlowResult.ProfileSuccess) {
                str22 = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult4 instanceof FlowResult.ReauthSuccess) {
                str22 = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult4 instanceof FlowResult.RegisterSuccess) {
                str22 = BridgeResult.REGISTER_FAILURE;
            } else if (flowResult4 instanceof FlowResult.EmailVerificationSuccess) {
                str22 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
            } else {
                str22 = str9;
            }
            Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey10, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str22 + str8, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str5));
        }
        int i5 = c01832.I$1;
        int i6 = c01832.I$0;
        Gson gson3 = (Gson) c01832.L$13;
        IdentityOptions identityOptions10 = (IdentityOptions) c01832.L$12;
        Map map2 = (Map) c01832.L$11;
        TelemetryEventKey telemetryEventKey14 = (TelemetryEventKey) c01832.L$10;
        String str27 = (String) c01832.L$9;
        UXProxy uXProxy7 = (UXProxy) c01832.L$8;
        IdentityOptions identityOptions11 = (IdentityOptions) c01832.L$7;
        EventAction eventAction2 = (EventAction) c01832.L$6;
        IdentityPage identityPage3 = (IdentityPage) c01832.L$5;
        Context context5 = (Context) c01832.L$4;
        Identity identity10 = (Identity) c01832.L$3;
        UXProxy uXProxy8 = (UXProxy) c01832.L$2;
        identityOptions2 = (IdentityOptions) c01832.L$1;
        context4 = (Context) c01832.L$0;
        ResultKt.throwOnFailure(obj3);
        map = map2;
        identityOptions3 = identityOptions10;
        telemetryEventKey2 = telemetryEventKey14;
        str2 = "USER_CANCELLED";
        obj = obj3;
        identityPage2 = identityPage3;
        context2 = context5;
        identity2 = identity10;
        str = str27;
        uXProxy4 = uXProxy7;
        str23 = BridgeResult.LOGIN_FAILURE;
        str4 = "Failure loading the Guest";
        eventAction = eventAction2;
        gson2 = gson3;
        str3 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
        uXProxy5 = uXProxy8;
        r13 = i5;
        str24 = ")";
        i2 = i6;
        identityOptions5 = identityOptions11;
        BiometricBypassResult biometricBypassResult = (BiometricBypassResult) obj;
        if (biometricBypassResult instanceof BiometricBypassResult.Authenticated) {
            Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "bypass(success)", null, null, 54, null);
            TelemetryEventKey telemetryEventKey15 = telemetryEventKey2;
            Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, "Successfully bypassed Auth UI with biometrics", null, null, 12, null);
            FlowResult.LoginSuccess loginSuccess = FlowResult.LoginSuccess.INSTANCE;
            Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + loginSuccess.getFlow() + " *****", null, null, 12, null);
            identity2.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey15);
            com.disney.id.android.core.guest.Guest guest4 = identity2.getSession$IdentitySDK_release().guest();
            com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release4 = guest4 != null ? guest4.exposedCopy$IdentitySDK_release() : null;
            if (guestExposedCopy$IdentitySDK_release4 != null) {
                Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey15, null, null, null, false, null, 62, null);
                return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release4, false), null);
            }
            Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey15, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str23 + str24, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str4));
        }
        context3 = context4;
        identityOptions4 = identityOptions5;
        str5 = str4;
        str6 = str23;
        str19 = str24;
        if (biometricBypassResult instanceof BiometricBypassResult.PromptPpu) {
            Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "bypass(prompt_ppu)", null, null, 54, null);
            Stumper.w$default(identity2.getStumper$IdentitySDK_release(), TAG, "Biometric bypass requires PPU, launching Auth UI", null, null, 12, null);
            TelemetryEventKey telemetryEventKey16 = telemetryEventKey2;
            identity2.launchIdentity(context2, IdentityPage.Ppu.INSTANCE, telemetryEventKey16, map, identityOptions3, ((BiometricBypassResult.PromptPpu) biometricBypassResult).getPpuResponseData());
            UXProxy uXProxy9 = uXProxy4;
            identity4 = identity2;
            c0 c0Var2 = flowResult;
            c01832.L$0 = SpillingKt.nullOutSpilledVariable(context3);
            c01832.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions2);
            c01832.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy5);
            c01832.L$3 = identity4;
            c01832.L$4 = SpillingKt.nullOutSpilledVariable(context2);
            c01832.L$5 = SpillingKt.nullOutSpilledVariable(identityPage2);
            c01832.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
            c01832.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions4);
            c01832.L$8 = SpillingKt.nullOutSpilledVariable(uXProxy9);
            c01832.L$9 = SpillingKt.nullOutSpilledVariable(str);
            c01832.L$10 = telemetryEventKey16;
            c01832.L$11 = SpillingKt.nullOutSpilledVariable(map);
            c01832.L$12 = SpillingKt.nullOutSpilledVariable(identityOptions3);
            c01832.L$13 = SpillingKt.nullOutSpilledVariable(gson2);
            c01832.L$14 = SpillingKt.nullOutSpilledVariable(biometricBypassResult);
            c01832.L$15 = identity4;
            c01832.I$0 = i2;
            c01832.I$1 = r13;
            c01832.label = 2;
            objB2 = k.B(c0Var2, c01832);
            if (objB2 != coroutine_suspended) {
                telemetryEventKey7 = telemetryEventKey16;
                identity5 = identity4;
                flowResult2 = (FlowResult) objB2;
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
                            str20 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                            str20 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                            str20 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                            str20 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        } else {
                            str20 = str6;
                        }
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str19, false, null, 48, null);
                        telemetryEventKey8 = telemetryEventKey8;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str5));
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
                            str20 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.ReauthSuccess) {
                            str20 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.RegisterSuccess) {
                            str20 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult2 instanceof FlowResult.EmailVerificationSuccess) {
                            str20 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        } else {
                            str20 = str6;
                        }
                        Telemetry.finishEvent$default(identity4.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str19, false, null, 48, null);
                        telemetryEventKey8 = telemetryEventKey8;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str5));
                    }
                }
                if (aPIResult.getError() != null) {
                    identity5.getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.tokenKey(identity5.getIdentityConfig$IdentitySDK_release()), telemetryEventKey8);
                }
                return aPIResult;
            }
        } else {
            UXProxy uXProxy10 = uXProxy5;
            UXProxy uXProxy11 = uXProxy4;
            IdentityPage identityPage4 = identityPage2;
            String str28 = str3;
            String str29 = str2;
            telemetryEventKey = telemetryEventKey2;
            if (!(biometricBypassResult instanceof BiometricBypassResult.PromptStandardUI)) {
                throw new NoWhenBranchMatchedException();
            }
            Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, "bypass(failed)", null, null, 54, null);
            Stumper.w$default(identity2.getStumper$IdentitySDK_release(), TAG, "Biometric bypass failed, launching Auth UI", null, null, 12, null);
            uXProxy3 = uXProxy10;
            str3 = str28;
            str2 = str29;
            r3 = r13;
            identityPage = identityPage4;
            identity = identity2;
            gson = gson2;
            str7 = str19;
            i = i2;
            uXProxy2 = uXProxy11;
            if (identity.shouldUseUXProxy(uXProxy2, telemetryEventKey)) {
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
                        str18 = "suppressCreateAccount and ";
                    } else {
                        str18 = "";
                    }
                    String str210 = str18 + "platform is required in DisplayOptions for launch calls";
                    Telemetry telemetry$IdentitySDK_release3 = identity.getTelemetry$IdentitySDK_release();
                    identityOptions7 = identityOptions3;
                    TelemetryErrorCategory telemetryErrorCategory2 = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                    TelemetryErrorCode telemetryErrorCode2 = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                    if (identityOptions7 != null) {
                        suppressCreateAccount$IdentitySDK_release2 = identityOptions7.getSuppressCreateAccount$IdentitySDK_release();
                    } else {
                        suppressCreateAccount$IdentitySDK_release2 = null;
                    }
                    if (suppressCreateAccount$IdentitySDK_release2 == null) {
                    }
                    Telemetry.finishEvent$default(telemetry$IdentitySDK_release3, telemetryEventKey, telemetryErrorCategory2, telemetryErrorCode2, "missing(platform" + (suppressCreateAccount$IdentitySDK_release2 == null ? ",suppressCreateAccount" : "") + str7, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str210), 1, null);
                }
                telemetryEventKey5 = telemetryEventKey;
                identityOptions6 = identityOptions3;
                if (identityOptions6.getSuppressCreateAccount$IdentitySDK_release() == null) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, null);
                }
                LaunchDSLFlow dslFlowType2 = identityPage.getDslFlowType();
                c01832.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                c01832.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions2);
                c01832.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy3);
                c01832.L$3 = identity;
                c01832.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                c01832.L$5 = SpillingKt.nullOutSpilledVariable(identityPage);
                c01832.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
                c01832.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions4);
                c01832.L$8 = SpillingKt.nullOutSpilledVariable(uXProxy2);
                c01832.L$9 = SpillingKt.nullOutSpilledVariable(str);
                c01832.L$10 = telemetryEventKey5;
                c01832.L$11 = SpillingKt.nullOutSpilledVariable(map);
                c01832.L$12 = SpillingKt.nullOutSpilledVariable(identityOptions6);
                c01832.L$13 = SpillingKt.nullOutSpilledVariable(gson);
                c01832.I$0 = i;
                c01832.I$1 = r3;
                c01832.label = 3;
                str12 = str7;
                str13 = str6;
                str14 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                str15 = " *****";
                str16 = str3;
                str17 = str2;
                objBeginUXProxyFlow = identity.beginUXProxyFlow(dslFlowType2, telemetryEventKey5, identityOptions6, uXProxy2, c01832);
                if (objBeginUXProxyFlow != coroutine_suspended) {
                    obj3 = objBeginUXProxyFlow;
                    telemetryEventKey6 = telemetryEventKey5;
                    flowResult3 = (FlowResult) obj3;
                    Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str14 + flowResult3.getFlow() + str15, null, null, 12, null);
                    if (flowResult3 instanceof FlowResult.LoginSuccess) {
                    }
                    telemetryEventKey9 = telemetryEventKey6;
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
                        str21 = BridgeResult.PROFILE_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.ReauthSuccess) {
                        str21 = BridgeResult.REAUTH_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.RegisterSuccess) {
                        str21 = BridgeResult.REGISTER_FAILURE;
                    } else if (flowResult3 instanceof FlowResult.EmailVerificationSuccess) {
                        str21 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                    } else {
                        str21 = str13;
                    }
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey9, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str21 + str12, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str5));
                }
            } else {
                Identity identity11 = identity;
                str8 = str7;
                str9 = str6;
                str10 = str3;
                telemetryEventKey3 = telemetryEventKey;
                str11 = str2;
                launchIdentity$default(identity11, context2, identityPage, telemetryEventKey3, map, identityOptions3, null, 32, null);
                UXProxy uXProxy12 = uXProxy3;
                identity3 = identity11;
                c0 c0Var3 = flowResult;
                c01832.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                c01832.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions2);
                c01832.L$2 = SpillingKt.nullOutSpilledVariable(uXProxy12);
                c01832.L$3 = SpillingKt.nullOutSpilledVariable(identity3);
                c01832.L$4 = SpillingKt.nullOutSpilledVariable(context2);
                c01832.L$5 = SpillingKt.nullOutSpilledVariable(identityPage);
                c01832.L$6 = SpillingKt.nullOutSpilledVariable(eventAction);
                c01832.L$7 = SpillingKt.nullOutSpilledVariable(identityOptions4);
                c01832.L$8 = SpillingKt.nullOutSpilledVariable(uXProxy2);
                c01832.L$9 = SpillingKt.nullOutSpilledVariable(str);
                c01832.L$10 = telemetryEventKey3;
                c01832.L$11 = SpillingKt.nullOutSpilledVariable(map);
                c01832.L$12 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                c01832.L$13 = SpillingKt.nullOutSpilledVariable(gson);
                c01832.L$14 = identity3;
                c01832.I$0 = i;
                c01832.I$1 = r3;
                c01832.label = 4;
                objB = k.B(c0Var3, c01832);
                if (objB != coroutine_suspended) {
                    telemetryEventKey4 = telemetryEventKey3;
                    flowResult4 = (FlowResult) objB;
                    Stumper.i$default(identity3.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult4.getFlow() + " *****", null, null, 12, null);
                    if (flowResult4 instanceof FlowResult.LoginSuccess) {
                    }
                    telemetryEventKey10 = telemetryEventKey4;
                    identity3.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey10);
                    guest3 = identity3.getSession$IdentitySDK_release().guest();
                    if (guest3 != null) {
                        guestExposedCopy$IdentitySDK_release3 = guest3.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release3 = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release3 != null) {
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey10, null, null, null, false, null, 62, null);
                        return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release3, flowResult4 instanceof FlowResult.RegisterSuccess), null);
                    }
                    if (flowResult4 instanceof FlowResult.ProfileSuccess) {
                        str22 = BridgeResult.PROFILE_FAILURE;
                    } else if (flowResult4 instanceof FlowResult.ReauthSuccess) {
                        str22 = BridgeResult.REAUTH_FAILURE;
                    } else if (flowResult4 instanceof FlowResult.RegisterSuccess) {
                        str22 = BridgeResult.REGISTER_FAILURE;
                    } else if (flowResult4 instanceof FlowResult.EmailVerificationSuccess) {
                        str22 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                    } else {
                        str22 = str9;
                    }
                    Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey10, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str22 + str8, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str5));
                }
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:116:0x0576  */
    /* JADX WARN: Code duplicated, block: B:117:0x057b  */
    /* JADX WARN: Code duplicated, block: B:119:0x057e  */
    /* JADX WARN: Code duplicated, block: B:120:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:122:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:123:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:125:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:126:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:128:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:129:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:131:0x05be  */
    /* JADX WARN: Code duplicated, block: B:135:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:146:0x067d  */
    /* JADX WARN: Code duplicated, block: B:150:0x068a  */
    /* JADX WARN: Code duplicated, block: B:152:0x068e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x0690  */
    /* JADX WARN: Code duplicated, block: B:154:0x0695  */
    /* JADX WARN: Code duplicated, block: B:157:0x069a  */
    /* JADX WARN: Code duplicated, block: B:158:0x069d  */
    /* JADX WARN: Code duplicated, block: B:161:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:162:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:164:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:167:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:169:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:171:0x0725  */
    /* JADX WARN: Code duplicated, block: B:174:0x0784  */
    /* JADX WARN: Code duplicated, block: B:177:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:210:0x08a5  */
    /* JADX WARN: Code duplicated, block: B:211:0x08aa  */
    /* JADX WARN: Code duplicated, block: B:213:0x08ad  */
    /* JADX WARN: Code duplicated, block: B:215:0x08d2  */
    /* JADX WARN: Code duplicated, block: B:217:0x08d8  */
    /* JADX WARN: Code duplicated, block: B:218:0x08db  */
    /* JADX WARN: Code duplicated, block: B:220:0x08df  */
    /* JADX WARN: Code duplicated, block: B:221:0x08e2  */
    /* JADX WARN: Code duplicated, block: B:223:0x08e6  */
    /* JADX WARN: Code duplicated, block: B:224:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:226:0x08ed  */
    /* JADX WARN: Code duplicated, block: B:229:0x0922  */
    /* JADX WARN: Code duplicated, block: B:232:0x099a  */
    /* JADX WARN: Code duplicated, block: B:235:0x09cd  */
    /* JADX WARN: Code duplicated, block: B:268:0x0abd  */
    /* JADX WARN: Code duplicated, block: B:269:0x0ac2  */
    /* JADX WARN: Code duplicated, block: B:271:0x0ac5  */
    /* JADX WARN: Code duplicated, block: B:273:0x0aea  */
    /* JADX WARN: Code duplicated, block: B:275:0x0af0  */
    /* JADX WARN: Code duplicated, block: B:276:0x0af3  */
    /* JADX WARN: Code duplicated, block: B:278:0x0af7  */
    /* JADX WARN: Code duplicated, block: B:279:0x0afa  */
    /* JADX WARN: Code duplicated, block: B:281:0x0afe  */
    /* JADX WARN: Code duplicated, block: B:282:0x0b01  */
    /* JADX WARN: Code duplicated, block: B:284:0x0b05  */
    /* JADX WARN: Code duplicated, block: B:285:0x0b08  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:94:0x049a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v5, types: [int] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    public final Object launchReauth(Context context, IdentityOptions identityOptions, Continuation<? super APIResult<GuestResult>> continuation) throws Throwable {
        C01841 c01841;
        IdentityPage identityPage;
        EventAction eventAction;
        String str;
        String str2;
        IdentityOptions identityOptions2;
        Map linkedHashMap;
        String str3;
        String str4;
        Gson gsonCreateStandardGson$default;
        String str5;
        String str6;
        String str7;
        IdentityOptions identityOptions3;
        Context context2;
        IdentityPage identityPage2;
        TelemetryEventKey telemetryEventKey;
        IdentityOptions identityOptions4;
        Map map;
        int i;
        Identity identity;
        IdentityOptions identityOptions5;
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
        String str8;
        String str9;
        String str10;
        String str11;
        Object objB;
        TelemetryEventKey telemetryEventKey3;
        PlatformExperience platform;
        IdentityOptions identityOptions7;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        Object objBeginUXProxyFlow;
        TelemetryEventKey telemetryEventKey4;
        Boolean suppressCreateAccount$IdentitySDK_release;
        String str17;
        IdentityOptions identityOptions8;
        Boolean suppressCreateAccount$IdentitySDK_release2;
        IdentityOptions.DisplayOptions displayOptions2;
        ?? r12;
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
        FlowResult flowResult4;
        TelemetryEventKey telemetryEventKey8;
        com.disney.id.android.core.guest.Guest guest3;
        com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release3;
        String str18;
        Context context5 = context;
        if (continuation instanceof C01841) {
            c01841 = (C01841) continuation;
            int i3 = c01841.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c01841.label = i3 - Integer.MIN_VALUE;
            } else {
                c01841 = new C01841(continuation);
            }
        } else {
            c01841 = new C01841(continuation);
        }
        C01841 c01842 = c01841;
        Object obj = c01842.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c01842.label;
        String str19 = "Failure loading the Guest";
        String str20 = BridgeResult.LOGIN_FAILURE;
        String str21 = " *****";
        String str22 = ")";
        Object obj2 = obj;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj2);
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
            IdentitySDKError identitySDKErrorCheckLoginState = checkLoginState(identityPage, telemetryEventKeyStartEvent$default);
            if (identitySDKErrorCheckLoginState != null) {
                return new APIResult(null, identitySDKErrorCheckLoginState);
            }
            boolean zAreEqual = Intrinsics.areEqual(identityPage, identityPage);
            if (identityOptions2 != null && (displayOptions = identityOptions2.getDisplayOptions()) != null && (darkTheme = displayOptions.getDarkTheme()) != null) {
                linkedHashMap.put("darkTheme", String.valueOf(darkTheme.booleanValue()));
                Unit unit = Unit.INSTANCE;
            }
            gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
            if (identityOptions2 != null && (loginValue = identityOptions2.getLoginValue()) != null) {
                Map mapMapOf = MapsKt.mapOf(TuplesKt.to(LOGIN_HINT_KEY, loginValue));
                linkedHashMap.put(TWDC_AUTH_OPTIONS_KEY, gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.toJson(mapMapOf) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, mapMapOf));
                Unit unit2 = Unit.INSTANCE;
            }
            if (zAreEqual && shouldAttemptBypassAuthUI(telemetryEventKeyStartEvent$default)) {
                com.disney.id.android.core.biometrics.BiometricSupport biometrics$IdentitySDK_release = getBiometrics$IdentitySDK_release();
                c01842.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                c01842.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c01842.L$2 = this;
                c01842.L$3 = context5;
                c01842.L$4 = identityPage;
                c01842.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                c01842.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions);
                c01842.L$7 = SpillingKt.nullOutSpilledVariable(str);
                c01842.L$8 = telemetryEventKeyStartEvent$default;
                c01842.L$9 = linkedHashMap;
                c01842.L$10 = identityOptions2;
                c01842.L$11 = SpillingKt.nullOutSpilledVariable(gsonCreateStandardGson$default);
                c01842.I$0 = 0;
                c01842.I$1 = zAreEqual ? 1 : 0;
                c01842.label = 1;
                objBypassAuthUI = biometrics$IdentitySDK_release.bypassAuthUI(context5, telemetryEventKeyStartEvent$default, c01842);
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
                str5 = str22;
                str6 = str19;
                str7 = str2;
                identityOptions3 = identityOptions;
                context2 = context5;
                identityPage2 = identityPage;
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                identityOptions4 = identityOptions2;
                map = linkedHashMap;
                i = 0;
                identity = this;
                identityOptions5 = identityOptions3;
                r11 = zAreEqual;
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
                        if (suppressCreateAccount$IdentitySDK_release == null) {
                            str17 = "suppressCreateAccount and ";
                        } else {
                            str17 = "";
                        }
                        String str23 = str17 + "platform is required in DisplayOptions for launch calls";
                        Telemetry telemetry$IdentitySDK_release2 = identity.getTelemetry$IdentitySDK_release();
                        identityOptions8 = identityOptions4;
                        TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                        TelemetryErrorCode telemetryErrorCode = TelemetryErrorCode.ERROR_CODE_UXPROXY;
                        if (identityOptions8 != null) {
                            suppressCreateAccount$IdentitySDK_release2 = identityOptions8.getSuppressCreateAccount$IdentitySDK_release();
                        } else {
                            suppressCreateAccount$IdentitySDK_release2 = null;
                        }
                        Telemetry.finishEvent$default(telemetry$IdentitySDK_release2, telemetryEventKey, telemetryErrorCategory, telemetryErrorCode, "missing(platform" + (suppressCreateAccount$IdentitySDK_release2 == null ? ",suppressCreateAccount" : "") + str5, false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str23), 1, null);
                    }
                    identityOptions7 = identityOptions4;
                    if (identityOptions7.getSuppressCreateAccount$IdentitySDK_release() == null) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, null);
                    }
                    LaunchDSLFlow dslFlowType = identityPage2.getDslFlowType();
                    c01842.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                    c01842.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                    c01842.L$2 = identity;
                    c01842.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                    c01842.L$4 = SpillingKt.nullOutSpilledVariable(identityPage2);
                    c01842.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                    c01842.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions5);
                    c01842.L$7 = SpillingKt.nullOutSpilledVariable(str);
                    c01842.L$8 = telemetryEventKey;
                    c01842.L$9 = SpillingKt.nullOutSpilledVariable(map);
                    c01842.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions7);
                    c01842.L$11 = SpillingKt.nullOutSpilledVariable(gsonCreateStandardGson$default);
                    c01842.I$0 = i;
                    c01842.I$1 = r11;
                    c01842.label = 3;
                    str12 = " *****";
                    str13 = str5;
                    str14 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                    str15 = str3;
                    str16 = str4;
                    objBeginUXProxyFlow = identity.beginUXProxyFlow(dslFlowType, telemetryEventKey, identityOptions7, null, c01842);
                    if (objBeginUXProxyFlow != coroutine_suspended) {
                        telemetryEventKey4 = telemetryEventKey;
                        flowResult3 = (FlowResult) objBeginUXProxyFlow;
                        Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str14 + flowResult3.getFlow() + str12, null, null, 12, null);
                        if (flowResult3 instanceof FlowResult.LoginSuccess) {
                        }
                        telemetryEventKey7 = telemetryEventKey4;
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
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str13, false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str6));
                    }
                } else {
                    IdentityOptions identityOptions10 = identityOptions5;
                    str21 = " *****";
                    str8 = str5;
                    str9 = str3;
                    str10 = str4;
                    str11 = str7;
                    launchIdentity$default(identity, context2, identityPage2, telemetryEventKey, map, identityOptions4, null, 32, null);
                    Gson gson = gsonCreateStandardGson$default;
                    c0 c0Var = flowResult;
                    c01842.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                    c01842.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                    c01842.L$2 = SpillingKt.nullOutSpilledVariable(identity);
                    c01842.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                    c01842.L$4 = SpillingKt.nullOutSpilledVariable(identityPage2);
                    c01842.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                    c01842.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions10);
                    c01842.L$7 = SpillingKt.nullOutSpilledVariable(str);
                    c01842.L$8 = telemetryEventKey;
                    c01842.L$9 = SpillingKt.nullOutSpilledVariable(map);
                    c01842.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions4);
                    c01842.L$11 = SpillingKt.nullOutSpilledVariable(gson);
                    c01842.L$12 = identity;
                    c01842.I$0 = i;
                    c01842.I$1 = r11;
                    c01842.label = 4;
                    objB = k.B(c0Var, c01842);
                    if (objB != coroutine_suspended) {
                        telemetryEventKey3 = telemetryEventKey;
                        obj2 = objB;
                        flowResult4 = (FlowResult) obj2;
                        Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult4.getFlow() + str21, null, null, 12, null);
                        if (flowResult4 instanceof FlowResult.LoginSuccess) {
                        }
                        telemetryEventKey8 = telemetryEventKey3;
                        identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey8);
                        guest3 = identity.getSession$IdentitySDK_release().guest();
                        if (guest3 != null) {
                            guestExposedCopy$IdentitySDK_release3 = guest3.exposedCopy$IdentitySDK_release();
                        } else {
                            guestExposedCopy$IdentitySDK_release3 = null;
                        }
                        if (guestExposedCopy$IdentitySDK_release3 != null) {
                            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey8, null, null, null, false, null, 62, null);
                            return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release3, flowResult4 instanceof FlowResult.RegisterSuccess), null);
                        }
                        if (flowResult4 instanceof FlowResult.ProfileSuccess) {
                            str18 = BridgeResult.PROFILE_FAILURE;
                        } else if (flowResult4 instanceof FlowResult.ReauthSuccess) {
                            str18 = BridgeResult.REAUTH_FAILURE;
                        } else if (flowResult4 instanceof FlowResult.RegisterSuccess) {
                            str18 = BridgeResult.REGISTER_FAILURE;
                        } else if (flowResult4 instanceof FlowResult.EmailVerificationSuccess) {
                            str18 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                        } else {
                            str18 = BridgeResult.LOGIN_FAILURE;
                        }
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str18 + str8, false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str6));
                    }
                }
            }
            return coroutine_suspended;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                Identity identity5 = (Identity) c01842.L$13;
                TelemetryEventKey telemetryEventKey9 = (TelemetryEventKey) c01842.L$8;
                identity4 = (Identity) c01842.L$2;
                ResultKt.throwOnFailure(obj2);
                telemetryEventKey5 = telemetryEventKey9;
                str2 = "Timed out waiting for web page to be ready";
                str3 = "USER_CANCELLED";
                str4 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
                objB2 = obj2;
                identity3 = identity5;
                str6 = "Failure loading the Guest";
                str5 = ")";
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
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey6, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str5, false, null, 48, null);
                        telemetryEventKey6 = telemetryEventKey6;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str6));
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
            if (i4 == 3) {
                TelemetryEventKey telemetryEventKey10 = (TelemetryEventKey) c01842.L$8;
                Identity identity6 = (Identity) c01842.L$2;
                ResultKt.throwOnFailure(obj2);
                telemetryEventKey4 = telemetryEventKey10;
                identity = identity6;
                str14 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                str12 = " *****";
                str7 = "Timed out waiting for web page to be ready";
                str15 = "USER_CANCELLED";
                str6 = "Failure loading the Guest";
                objBeginUXProxyFlow = obj2;
                str13 = ")";
                str16 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
                flowResult3 = (FlowResult) objBeginUXProxyFlow;
                Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str14 + flowResult3.getFlow() + str12, null, null, 12, null);
                if ((flowResult3 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult3, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult3, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                    if (flowResult3 instanceof FlowResult.NewslettersSuccess) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, null, null, null, false, null, 62, null);
                        Object newsletters2 = ((FlowResult.NewslettersSuccess) flowResult3).getNewsletters();
                        if (newsletters2 != null) {
                            return new APIResult((GuestResult) newsletters2, null);
                        }
                        throw new NullPointerException(str16);
                    }
                    if (flowResult3 instanceof FlowResult.UserCancelled) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, str15));
                    }
                    if (flowResult3 instanceof FlowResult.Timeout) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                        return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, str7));
                    }
                    if (!(flowResult3 instanceof FlowResult.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    FlowResult.Error error2 = (FlowResult.Error) flowResult3;
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey4, error2.getCategory(), error2.getCode(), error2.getData(), false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error2.getCode())));
                }
                telemetryEventKey7 = telemetryEventKey4;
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
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str13, false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str6));
            }
            if (i4 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Identity identity7 = (Identity) c01842.L$12;
            TelemetryEventKey telemetryEventKey11 = (TelemetryEventKey) c01842.L$8;
            ResultKt.throwOnFailure(obj2);
            identity = identity7;
            telemetryEventKey3 = telemetryEventKey11;
            str8 = ")";
            str11 = "Timed out waiting for web page to be ready";
            str9 = "USER_CANCELLED";
            str6 = "Failure loading the Guest";
            str10 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
            flowResult4 = (FlowResult) obj2;
            Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult4.getFlow() + str21, null, null, 12, null);
            if ((flowResult4 instanceof FlowResult.LoginSuccess) && !Intrinsics.areEqual(flowResult4, FlowResult.ProfileSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.ReauthSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.RegisterSuccess.INSTANCE) && !Intrinsics.areEqual(flowResult4, FlowResult.EmailVerificationSuccess.INSTANCE)) {
                if (flowResult4 instanceof FlowResult.NewslettersSuccess) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, null, null, null, false, null, 62, null);
                    Object newsletters3 = ((FlowResult.NewslettersSuccess) flowResult4).getNewsletters();
                    if (newsletters3 != null) {
                        return new APIResult((GuestResult) newsletters3, null);
                    }
                    throw new NullPointerException(str10);
                }
                if (flowResult4 instanceof FlowResult.UserCancelled) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_USER_CANCELLED, "error(user-cancelled)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.USER_CANCELLED, str9));
                }
                if (flowResult4 instanceof FlowResult.Timeout) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT, TelemetryErrorCode.ERROR_CODE_BROWSER_LAUNCH_FAILURE, null, false, null, 56, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.TIMED_OUT, str11));
                }
                if (!(flowResult4 instanceof FlowResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                FlowResult.Error error3 = (FlowResult.Error) flowResult4;
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey3, error3.getCategory(), error3.getCode(), error3.getData(), false, null, 48, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.UNKNOWN_ERROR, String.valueOf(error3.getCode())));
            }
            telemetryEventKey8 = telemetryEventKey3;
            identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey8);
            guest3 = identity.getSession$IdentitySDK_release().guest();
            if (guest3 != null) {
                guestExposedCopy$IdentitySDK_release3 = guest3.exposedCopy$IdentitySDK_release();
            } else {
                guestExposedCopy$IdentitySDK_release3 = null;
            }
            if (guestExposedCopy$IdentitySDK_release3 != null) {
                Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey8, null, null, null, false, null, 62, null);
                return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release3, flowResult4 instanceof FlowResult.RegisterSuccess), null);
            }
            if (flowResult4 instanceof FlowResult.ProfileSuccess) {
                str18 = BridgeResult.PROFILE_FAILURE;
            } else if (flowResult4 instanceof FlowResult.ReauthSuccess) {
                str18 = BridgeResult.REAUTH_FAILURE;
            } else if (flowResult4 instanceof FlowResult.RegisterSuccess) {
                str18 = BridgeResult.REGISTER_FAILURE;
            } else if (flowResult4 instanceof FlowResult.EmailVerificationSuccess) {
                str18 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
            } else {
                str18 = BridgeResult.LOGIN_FAILURE;
            }
            Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str18 + str8, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str6));
        }
        int i5 = c01842.I$1;
        int i6 = c01842.I$0;
        Gson gson2 = (Gson) c01842.L$11;
        identityOptions2 = (IdentityOptions) c01842.L$10;
        Map map2 = (Map) c01842.L$9;
        TelemetryEventKey telemetryEventKey12 = (TelemetryEventKey) c01842.L$8;
        String str24 = (String) c01842.L$7;
        IdentityOptions identityOptions11 = (IdentityOptions) c01842.L$6;
        EventAction eventAction2 = (EventAction) c01842.L$5;
        IdentityPage identityPage3 = (IdentityPage) c01842.L$4;
        Context context6 = (Context) c01842.L$3;
        Identity identity8 = (Identity) c01842.L$2;
        identityOptions3 = (IdentityOptions) c01842.L$1;
        context3 = (Context) c01842.L$0;
        ResultKt.throwOnFailure(obj2);
        telemetryEventKey2 = telemetryEventKey12;
        str2 = "Timed out waiting for web page to be ready";
        context4 = context6;
        identity2 = identity8;
        linkedHashMap = map2;
        str22 = ")";
        str19 = "Failure loading the Guest";
        objBypassAuthUI = obj2;
        identityPage = identityPage3;
        str = str24;
        eventAction = eventAction2;
        str4 = "null cannot be cast to non-null type com.disney.id.android.model.GuestResult";
        gsonCreateStandardGson$default = gson2;
        i2 = i6;
        identityOptions6 = identityOptions11;
        str3 = "USER_CANCELLED";
        r12 = i5;
        BiometricBypassResult biometricBypassResult = (BiometricBypassResult) objBypassAuthUI;
        if (biometricBypassResult instanceof BiometricBypassResult.Authenticated) {
            Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "bypass(success)", null, null, 54, null);
            TelemetryEventKey telemetryEventKey13 = telemetryEventKey2;
            Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, "Successfully bypassed Auth UI with biometrics", null, null, 12, null);
            FlowResult.LoginSuccess loginSuccess = FlowResult.LoginSuccess.INSTANCE;
            Stumper.i$default(identity2.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + loginSuccess.getFlow() + " *****", null, null, 12, null);
            identity2.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey13);
            com.disney.id.android.core.guest.Guest guest4 = identity2.getSession$IdentitySDK_release().guest();
            com.disney.id.android.core.guest.Guest guestExposedCopy$IdentitySDK_release4 = guest4 != null ? guest4.exposedCopy$IdentitySDK_release() : null;
            if (guestExposedCopy$IdentitySDK_release4 != null) {
                Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey13, null, null, null, false, null, 62, null);
                return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release4, false), null);
            }
            Telemetry.finishEvent$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey13, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + BridgeResult.LOGIN_FAILURE + str22, false, null, 48, null);
            return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str19));
        }
        Context context7 = context3;
        IdentityOptions identityOptions12 = identityOptions6;
        str5 = str22;
        str6 = str19;
        if (biometricBypassResult instanceof BiometricBypassResult.PromptPpu) {
            Telemetry.appendCodes$default(identity2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "bypass(prompt_ppu)", null, null, 54, null);
            Stumper.w$default(identity2.getStumper$IdentitySDK_release(), TAG, "Biometric bypass requires PPU, launching Auth UI", null, null, 12, null);
            IdentityOptions identityOptions13 = identityOptions2;
            identity2.launchIdentity(context4, IdentityPage.Ppu.INSTANCE, telemetryEventKey2, linkedHashMap, identityOptions13, ((BiometricBypassResult.PromptPpu) biometricBypassResult).getPpuResponseData());
            IdentityPage identityPage4 = identityPage;
            identity3 = identity2;
            TelemetryEventKey telemetryEventKey14 = telemetryEventKey2;
            c0 c0Var2 = flowResult;
            c01842.L$0 = SpillingKt.nullOutSpilledVariable(context7);
            c01842.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
            c01842.L$2 = identity3;
            c01842.L$3 = SpillingKt.nullOutSpilledVariable(context4);
            c01842.L$4 = SpillingKt.nullOutSpilledVariable(identityPage4);
            c01842.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
            c01842.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions12);
            c01842.L$7 = SpillingKt.nullOutSpilledVariable(str);
            c01842.L$8 = telemetryEventKey14;
            c01842.L$9 = SpillingKt.nullOutSpilledVariable(linkedHashMap);
            c01842.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions13);
            c01842.L$11 = SpillingKt.nullOutSpilledVariable(gsonCreateStandardGson$default);
            c01842.L$12 = SpillingKt.nullOutSpilledVariable(biometricBypassResult);
            c01842.L$13 = identity3;
            c01842.I$0 = i2;
            c01842.I$1 = r12 == true ? 1 : 0;
            c01842.label = 2;
            objB2 = k.B(c0Var2, c01842);
            if (objB2 != coroutine_suspended) {
                identity4 = identity3;
                telemetryEventKey5 = telemetryEventKey14;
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
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey6, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str5, false, null, 48, null);
                        telemetryEventKey6 = telemetryEventKey6;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str6));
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
                        Telemetry.finishEvent$default(identity3.getTelemetry$IdentitySDK_release(), telemetryEventKey6, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str5, false, null, 48, null);
                        telemetryEventKey6 = telemetryEventKey6;
                        aPIResult = new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str6));
                    }
                }
                if (aPIResult.getError() != null) {
                    identity4.getSecureStorage$IdentitySDK_release().remove(IdentityBridgeKt.tokenKey(identity4.getIdentityConfig$IdentitySDK_release()), telemetryEventKey6);
                }
                return aPIResult;
            }
        } else {
            IdentityPage identityPage5 = identityPage;
            IdentityOptions identityOptions14 = identityOptions2;
            Map map3 = linkedHashMap;
            String str25 = str3;
            String str26 = str4;
            str7 = str2;
            Identity identity9 = identity2;
            TelemetryEventKey telemetryEventKey15 = telemetryEventKey2;
            if (!(biometricBypassResult instanceof BiometricBypassResult.PromptStandardUI)) {
                throw new NoWhenBranchMatchedException();
            }
            Telemetry.appendCodes$default(identity9.getTelemetry$IdentitySDK_release(), telemetryEventKey15, null, null, "bypass(failed)", null, null, 54, null);
            Stumper.w$default(identity9.getStumper$IdentitySDK_release(), TAG, "Biometric bypass failed, launching Auth UI", null, null, 12, null);
            str4 = str26;
            i = i2;
            str3 = str25;
            identityOptions4 = identityOptions14;
            context2 = context4;
            telemetryEventKey = telemetryEventKey15;
            identityOptions5 = identityOptions12;
            identityPage2 = identityPage5;
            identity = identity9;
            map = map3;
            context5 = context7;
            r11 = r12;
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
                    if (suppressCreateAccount$IdentitySDK_release == null) {
                        str17 = "suppressCreateAccount and ";
                    } else {
                        str17 = "";
                    }
                    String str27 = str17 + "platform is required in DisplayOptions for launch calls";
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
                    }
                    Telemetry.finishEvent$default(telemetry$IdentitySDK_release3, telemetryEventKey, telemetryErrorCategory2, telemetryErrorCode2, "missing(platform" + (suppressCreateAccount$IdentitySDK_release2 == null ? ",suppressCreateAccount" : "") + str5, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, str27), 1, null);
                }
                identityOptions7 = identityOptions4;
                if (identityOptions7.getSuppressCreateAccount$IdentitySDK_release() == null) {
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "missing(suppressCreateAccount)", false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.MISSING_VALUE, "suppressCreateAccount is required in DisplayOptions for launch calls"), 1, null);
                }
                LaunchDSLFlow dslFlowType2 = identityPage2.getDslFlowType();
                c01842.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                c01842.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                c01842.L$2 = identity;
                c01842.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                c01842.L$4 = SpillingKt.nullOutSpilledVariable(identityPage2);
                c01842.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                c01842.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions5);
                c01842.L$7 = SpillingKt.nullOutSpilledVariable(str);
                c01842.L$8 = telemetryEventKey;
                c01842.L$9 = SpillingKt.nullOutSpilledVariable(map);
                c01842.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions7);
                c01842.L$11 = SpillingKt.nullOutSpilledVariable(gsonCreateStandardGson$default);
                c01842.I$0 = i;
                c01842.I$1 = r11;
                c01842.label = 3;
                str12 = " *****";
                str13 = str5;
                str14 = "***** Inside handleFlowResult(). FlowResult.flow = ";
                str15 = str3;
                str16 = str4;
                objBeginUXProxyFlow = identity.beginUXProxyFlow(dslFlowType2, telemetryEventKey, identityOptions7, null, c01842);
                if (objBeginUXProxyFlow != coroutine_suspended) {
                    telemetryEventKey4 = telemetryEventKey;
                    flowResult3 = (FlowResult) objBeginUXProxyFlow;
                    Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, str14 + flowResult3.getFlow() + str12, null, null, 12, null);
                    if (flowResult3 instanceof FlowResult.LoginSuccess) {
                    }
                    telemetryEventKey7 = telemetryEventKey4;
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
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str20 + str13, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str6));
                }
            } else {
                IdentityOptions identityOptions15 = identityOptions5;
                str21 = " *****";
                str8 = str5;
                str9 = str3;
                str10 = str4;
                str11 = str7;
                launchIdentity$default(identity, context2, identityPage2, telemetryEventKey, map, identityOptions4, null, 32, null);
                Gson gson3 = gsonCreateStandardGson$default;
                c0 c0Var3 = flowResult;
                c01842.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                c01842.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions3);
                c01842.L$2 = SpillingKt.nullOutSpilledVariable(identity);
                c01842.L$3 = SpillingKt.nullOutSpilledVariable(context2);
                c01842.L$4 = SpillingKt.nullOutSpilledVariable(identityPage2);
                c01842.L$5 = SpillingKt.nullOutSpilledVariable(eventAction);
                c01842.L$6 = SpillingKt.nullOutSpilledVariable(identityOptions15);
                c01842.L$7 = SpillingKt.nullOutSpilledVariable(str);
                c01842.L$8 = telemetryEventKey;
                c01842.L$9 = SpillingKt.nullOutSpilledVariable(map);
                c01842.L$10 = SpillingKt.nullOutSpilledVariable(identityOptions4);
                c01842.L$11 = SpillingKt.nullOutSpilledVariable(gson3);
                c01842.L$12 = identity;
                c01842.I$0 = i;
                c01842.I$1 = r11;
                c01842.label = 4;
                objB = k.B(c0Var3, c01842);
                if (objB != coroutine_suspended) {
                    telemetryEventKey3 = telemetryEventKey;
                    obj2 = objB;
                    flowResult4 = (FlowResult) obj2;
                    Stumper.i$default(identity.getStumper$IdentitySDK_release(), TAG, "***** Inside handleFlowResult(). FlowResult.flow = " + flowResult4.getFlow() + str21, null, null, 12, null);
                    if (flowResult4 instanceof FlowResult.LoginSuccess) {
                    }
                    telemetryEventKey8 = telemetryEventKey3;
                    identity.getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey8);
                    guest3 = identity.getSession$IdentitySDK_release().guest();
                    if (guest3 != null) {
                        guestExposedCopy$IdentitySDK_release3 = guest3.exposedCopy$IdentitySDK_release();
                    } else {
                        guestExposedCopy$IdentitySDK_release3 = null;
                    }
                    if (guestExposedCopy$IdentitySDK_release3 != null) {
                        Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey8, null, null, null, false, null, 62, null);
                        return new APIResult(new GuestResult(guestExposedCopy$IdentitySDK_release3, flowResult4 instanceof FlowResult.RegisterSuccess), null);
                    }
                    if (flowResult4 instanceof FlowResult.ProfileSuccess) {
                        str18 = BridgeResult.PROFILE_FAILURE;
                    } else if (flowResult4 instanceof FlowResult.ReauthSuccess) {
                        str18 = BridgeResult.REAUTH_FAILURE;
                    } else if (flowResult4 instanceof FlowResult.RegisterSuccess) {
                        str18 = BridgeResult.REGISTER_FAILURE;
                    } else if (flowResult4 instanceof FlowResult.EmailVerificationSuccess) {
                        str18 = BridgeResult.EMAIL_VERIFICATION_FAILURE;
                    } else {
                        str18 = BridgeResult.LOGIN_FAILURE;
                    }
                    Telemetry.finishEvent$default(identity.getTelemetry$IdentitySDK_release(), telemetryEventKey8, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN, "error(" + str18 + str8, false, null, 48, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.NOT_LOGGED_IN, str6));
                }
            }
        }
        return coroutine_suspended;
    }

    public final Object logout(IdentityOptions identityOptions, Continuation<? super Unit> continuation) {
        IdentityOptions defaultOptions = getDefaultOptions();
        IdentityOptions identityOptionsMerge$IdentitySDK_release = defaultOptions != null ? defaultOptions.merge$IdentitySDK_release(identityOptions) : null;
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_LOGOUT, null, null, null, false, null, identityOptionsMerge$IdentitySDK_release == null ? identityOptions : identityOptionsMerge$IdentitySDK_release, 125, null);
        com.disney.id.android.session.Session.logout$default(getSession$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, 2, null);
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, null, false, null, 62, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.disney.id.android.TokenProvider
    public Object refreshToken(Continuation<? super SIResult<com.disney.id.android.model.Token>> continuation) throws NoWhenBranchMatchedException {
        C01851 c01851;
        TelemetryEventKey telemetryEventKey;
        SIResult sIResult;
        TelemetryEventKey telemetryEventKey2;
        SIResult sIResult2;
        TelemetryEventKey telemetryEventKey3;
        if (continuation instanceof C01851) {
            c01851 = (C01851) continuation;
            int i = c01851.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01851.label = i - Integer.MIN_VALUE;
            } else {
                c01851 = new C01851(continuation);
            }
        } else {
            c01851 = new C01851(continuation);
        }
        Object obj = c01851.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01851.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.TOKEN_PROVIDER_REFRESH_TOKEN, null, null, null, false, null, null, 253, null);
            IdentityTokenProvider tokenProvider$IdentitySDK_release = getTokenProvider$IdentitySDK_release();
            c01851.L$0 = telemetryEventKeyStartEvent$default;
            c01851.label = 1;
            Object objRefreshToken$IdentitySDK_release = tokenProvider$IdentitySDK_release.refreshToken$IdentitySDK_release(telemetryEventKeyStartEvent$default, c01851);
            if (objRefreshToken$IdentitySDK_release != coroutine_suspended) {
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                obj = objRefreshToken$IdentitySDK_release;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            telemetryEventKey = (TelemetryEventKey) c01851.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sIResult2 = (SIResult) c01851.L$1;
            telemetryEventKey3 = (TelemetryEventKey) c01851.L$0;
            ResultKt.throwOnFailure(obj);
        }
        sIResult = sIResult2;
        telemetryEventKey2 = telemetryEventKey3;
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
        return sIResult;
        sIResult = (SIResult) obj;
        if ((sIResult instanceof SIResult.Success) && _state.getValue() == IdentityState.DEGRADED) {
            c01851.L$0 = telemetryEventKey;
            c01851.L$1 = sIResult;
            c01851.label = 2;
            if (attemptRecovery$IdentitySDK_release(telemetryEventKey, c01851) != coroutine_suspended) {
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
    public Object resetGrant(Continuation<? super SIResult<Unit>> continuation) {
        return getTokenProvider$IdentitySDK_release().resetGrant(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.disney.id.android.TokenProvider
    public Object setAuthenticatedToken(com.disney.id.android.model.Token token, Continuation<? super SIResult<Unit>> continuation) {
        C01861 c01861;
        com.disney.id.android.model.Token token2;
        TelemetryEventKey telemetryEventKey;
        SIResult sIResult;
        SIResult sIResult2;
        if (continuation instanceof C01861) {
            c01861 = (C01861) continuation;
            int i = c01861.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01861.label = i - Integer.MIN_VALUE;
            } else {
                c01861 = new C01861(continuation);
            }
        } else {
            c01861 = new C01861(continuation);
        }
        Object obj = c01861.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01861.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.TOKEN_PROVIDER_SET_AUTHENTICATED_TOKEN, null, null, null, false, null, null, 253, null);
            IdentityTokenProvider tokenProvider$IdentitySDK_release = getTokenProvider$IdentitySDK_release();
            c01861.L$0 = SpillingKt.nullOutSpilledVariable(token);
            c01861.L$1 = telemetryEventKeyStartEvent$default;
            c01861.label = 1;
            token2 = token;
            Object authenticatedToken$IdentitySDK_release = tokenProvider$IdentitySDK_release.setAuthenticatedToken$IdentitySDK_release(token2, telemetryEventKeyStartEvent$default, c01861);
            if (authenticatedToken$IdentitySDK_release != coroutine_suspended) {
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                obj = authenticatedToken$IdentitySDK_release;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            telemetryEventKey = (TelemetryEventKey) c01861.L$1;
            token2 = (com.disney.id.android.model.Token) c01861.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sIResult2 = (SIResult) c01861.L$2;
            telemetryEventKey = (TelemetryEventKey) c01861.L$1;
            ResultKt.throwOnFailure(obj);
        }
        sIResult = sIResult2;
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
        return sIResult;
        sIResult = (SIResult) obj;
        if ((sIResult instanceof SIResult.Success) && _state.getValue() == IdentityState.DEGRADED) {
            c01861.L$0 = SpillingKt.nullOutSpilledVariable(token2);
            c01861.L$1 = telemetryEventKey;
            c01861.L$2 = sIResult;
            c01861.label = 2;
            if (attemptRecovery$IdentitySDK_release(telemetryEventKey, c01861) != coroutine_suspended) {
                sIResult2 = sIResult;
                sIResult = sIResult2;
            }
            return coroutine_suspended;
        }
        Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
        return sIResult;
    }

    public final void setBiometrics$IdentitySDK_release(com.disney.id.android.core.biometrics.BiometricSupport biometricSupport) {
        Intrinsics.checkNotNullParameter(biometricSupport, "<set-?>");
        this.biometrics = biometricSupport;
    }

    public final void setDefaultOptions(IdentityOptions identityOptions) {
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "defaultOptions: " + identityOptions, LogCategory.DEFAULT, null, 8, null);
        Telemetry telemetry$IdentitySDK_release = getTelemetry$IdentitySDK_release();
        EventAction eventAction = EventAction.API_SET_DEFAULT_OPTIONS;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("isNull(%s)", Arrays.copyOf(new Object[]{identityOptions != null ? UXProxyConstants.FlowControl.FALSE_VALUE : "true"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Telemetry.startEvent$default(telemetry$IdentitySDK_release, null, eventAction, str, null, null, true, null, null, 217, null);
        this._defaultOptions.set(identityOptions);
    }

    public final void setDefaultScope$IdentitySDK_release(p0 p0Var) {
        Intrinsics.checkNotNullParameter(p0Var, "<set-?>");
        this.defaultScope = p0Var;
    }

    @Override // com.disney.id.android.TokenProvider
    public Object setDevice(Grant grant, com.disney.id.android.model.Token token, Continuation<? super SIResult<Unit>> continuation) {
        return getTokenProvider$IdentitySDK_release().setDevice(grant, token);
    }

    public final void setDeviceHolder$IdentitySDK_release(RegisteredDeviceHolder registeredDeviceHolder) {
        Intrinsics.checkNotNullParameter(registeredDeviceHolder, "<set-?>");
        this.deviceHolder = registeredDeviceHolder;
    }

    public final void setDslProvider$IdentitySDK_release(DSLProvider dSLProvider) {
        Intrinsics.checkNotNullParameter(dSLProvider, "<set-?>");
        this.dslProvider = dSLProvider;
    }

    public final Object setEditableProfileFields(List<EditableProfileField> list, IdentityOptions identityOptions, Continuation<? super APIResult<com.disney.id.android.core.guest.Guest>> continuation) {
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

    public final void setIdentityConfig$IdentitySDK_release(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<set-?>");
        this.identityConfig = identityConfig;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0225  */
    /* JADX WARN: Code duplicated, block: B:60:0x025a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0260  */
    /* JADX WARN: Code duplicated, block: B:64:0x027f  */
    /* JADX WARN: Code duplicated, block: B:74:0x030b  */
    /* JADX WARN: Code duplicated, block: B:76:0x032b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x0225, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:74:0x030b, please report this as an issue */
    public final Object setInlineNewsletters(InlineNewsletterDetail inlineNewsletterDetail, IdentityOptions identityOptions, Continuation<? super APIResult<com.disney.id.android.core.guest.Guest>> continuation) {
        C01881 c01881;
        TelemetryEventKey telemetryEventKey;
        String etag;
        TelemetryEventKey telemetryEventKey2;
        com.disney.id.android.core.guest.Profile profile;
        IdentityOptions identityOptionsMerge$IdentitySDK_release;
        ServiceGuestResult serviceGuestResult;
        com.disney.id.android.core.guest.Guest guest;
        MarketingResult marketingResult;
        if (continuation instanceof C01881) {
            c01881 = (C01881) continuation;
            int i = c01881.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01881.label = i - Integer.MIN_VALUE;
            } else {
                c01881 = new C01881(continuation);
            }
        } else {
            c01881 = new C01881(continuation);
        }
        Object objUpdateMarketing = c01881.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01881.label;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                TelemetryEventKey telemetryEventKey3 = (TelemetryEventKey) c01881.L$3;
                ResultKt.throwOnFailure(objUpdateMarketing);
                telemetryEventKey = telemetryEventKey3;
                marketingResult = (MarketingResult) objUpdateMarketing;
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
                if (marketingResult.getError() != null) {
                    return new APIResult(null, null, 2, null);
                }
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.SERVICE_FAILURE, "An error happened " + marketingResult.getError()));
            }
            TelemetryEventKey telemetryEventKey4 = (TelemetryEventKey) c01881.L$3;
            ResultKt.throwOnFailure(objUpdateMarketing);
            telemetryEventKey2 = telemetryEventKey4;
            serviceGuestResult = (ServiceGuestResult) objUpdateMarketing;
            if (serviceGuestResult.getError() != null) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.GUEST_MISSING, "An error happened " + serviceGuestResult.getError()));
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
            c01881.L$0 = SpillingKt.nullOutSpilledVariable(inlineNewsletterDetail);
            c01881.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c01881.L$2 = SpillingKt.nullOutSpilledVariable(identityOptions3);
            c01881.L$3 = telemetryEventKeyStartEvent$default;
            c01881.L$4 = SpillingKt.nullOutSpilledVariable(detectedCountry);
            c01881.L$5 = SpillingKt.nullOutSpilledVariable(email2);
            c01881.L$6 = SpillingKt.nullOutSpilledVariable(etag);
            c01881.L$7 = SpillingKt.nullOutSpilledVariable(guestUpdateBody);
            c01881.label = 1;
            objUpdateMarketing = session$IdentitySDK_release.updateGuest(guestUpdateBody, identityOptions3, telemetryEventKeyStartEvent$default, c01881);
            if (objUpdateMarketing != coroutine_suspended) {
                telemetryEventKey2 = telemetryEventKeyStartEvent$default;
                serviceGuestResult = (ServiceGuestResult) objUpdateMarketing;
                if (serviceGuestResult.getError() != null) {
                    Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
                    return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.GUEST_MISSING, "An error happened " + serviceGuestResult.getError()));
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
            c01881.L$0 = SpillingKt.nullOutSpilledVariable(inlineNewsletterDetail);
            c01881.L$1 = SpillingKt.nullOutSpilledVariable(identityOptions);
            c01881.L$2 = SpillingKt.nullOutSpilledVariable(identityOptions3);
            c01881.L$3 = telemetryEventKeyStartEvent$default;
            c01881.L$4 = SpillingKt.nullOutSpilledVariable(detectedCountry);
            c01881.label = 2;
            objUpdateMarketing = session$IdentitySDK_release2.updateMarketing(inlineNewsletterDetail, identityOptions3, telemetryEventKeyStartEvent$default, c01881);
            if (objUpdateMarketing != coroutine_suspended) {
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                marketingResult = (MarketingResult) objUpdateMarketing;
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
                if (marketingResult.getError() != null) {
                    return new APIResult(null, null, 2, null);
                }
                return new APIResult(null, new IdentitySDKError(IdentitySDKErrorCode.SERVICE_FAILURE, "An error happened " + marketingResult.getError()));
            }
        }
        return coroutine_suspended;
    }

    public final void setMigrationHandler$IdentitySDK_release(com.disney.id.android.core.migration.MigrationHandler migrationHandler) {
        Intrinsics.checkNotNullParameter(migrationHandler, "<set-?>");
        this.migrationHandler = migrationHandler;
    }

    public final void setOidcHandler$IdentitySDK_release(OIDCHandler oIDCHandler) {
        Intrinsics.checkNotNullParameter(oIDCHandler, "<set-?>");
        this.oidcHandler = oIDCHandler;
    }

    public final void setRecaptchaProvider$IdentitySDK_release(RecaptchaProvider recaptchaProvider) {
        Intrinsics.checkNotNullParameter(recaptchaProvider, "<set-?>");
        this.recaptchaProvider = recaptchaProvider;
    }

    public final void setRecoveryHandlerLazy$IdentitySDK_release(bl0.a<RecoveryHandler> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.recoveryHandlerLazy = aVar;
    }

    public final void setSecureStorage$IdentitySDK_release(LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.secureStorage = localStorage;
    }

    public final void setSession$IdentitySDK_release(com.disney.id.android.session.Session session) {
        Intrinsics.checkNotNullParameter(session, "<set-?>");
        this.session = session;
    }

    public final void setSessionProviderHolder$IdentitySDK_release(SessionProviderHolder sessionProviderHolder) {
        Intrinsics.checkNotNullParameter(sessionProviderHolder, "<set-?>");
        this.sessionProviderHolder = sessionProviderHolder;
    }

    public final void setSiteConfigController$IdentitySDK_release(SiteConfigController siteConfigController) {
        Intrinsics.checkNotNullParameter(siteConfigController, "<set-?>");
        this.siteConfigController = siteConfigController;
    }

    public final void setSiteConfigHolder$IdentitySDK_release(SiteConfigHolder siteConfigHolder) {
        Intrinsics.checkNotNullParameter(siteConfigHolder, "<set-?>");
        this.siteConfigHolder = siteConfigHolder;
    }

    public final void setStumper$IdentitySDK_release(Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    public final void setSwid$IdentitySDK_release(com.disney.id.android.core.swid.SWID swid) {
        Intrinsics.checkNotNullParameter(swid, "<set-?>");
        this.swid = swid;
    }

    public final void setTelemetry$IdentitySDK_release(Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(telemetry, "<set-?>");
        this.telemetry = telemetry;
    }

    public final void setTelemetryHolder$IdentitySDK_release(TelemetryHolder telemetryHolder) {
        Intrinsics.checkNotNullParameter(telemetryHolder, "<set-?>");
        this.telemetryHolder = telemetryHolder;
    }

    public final void setTokenHolder$IdentitySDK_release(TokenHolder tokenHolder) {
        Intrinsics.checkNotNullParameter(tokenHolder, "<set-?>");
        this.tokenHolder = tokenHolder;
    }

    public final void setTokenProvider$IdentitySDK_release(IdentityTokenProvider identityTokenProvider) {
        Intrinsics.checkNotNullParameter(identityTokenProvider, "<set-?>");
        this.tokenProvider = identityTokenProvider;
    }

    public final void setUnsecureStorage$IdentitySDK_release(LocalStorage localStorage) {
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
    public final Object getToken(Continuation<? super APIResult<com.disney.id.android.core.token.Token>> continuation) {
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
    public final Object getToken(IdentityOptions identityOptions, boolean z, Continuation<? super APIResult<com.disney.id.android.core.token.Token>> continuation) {
        if (getSessionProviderHolder$IdentitySDK_release().get() != null) {
            return streamingInterfaceGetToken(identityOptions, z, continuation);
        }
        return identityGetToken(identityOptions, z, continuation);
    }

    public final Object setEditableProfileFields(Map<String, ? extends Object> map, IdentityOptions identityOptions, Continuation<? super APIResult<com.disney.id.android.core.guest.Guest>> continuation) {
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "setEditableProfileFields", LogCategory.GUEST, null, 8, null);
        TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), null, EventAction.API_SET_EDITABLE_PROFILE_FIELDS, null, null, null, false, null, identityOptions, 125, null);
        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, "inputform(map)", null, null, 54, null);
        return setEditableProfileFieldsInternal(map, identityOptions, telemetryEventKeyStartEvent$default, continuation);
    }

    public final Object setEditableProfileFields(String str, IdentityOptions identityOptions, Continuation<? super APIResult<com.disney.id.android.core.guest.Guest>> continuation) {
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

    public final Object generateMagicLink(MagicLinkReason magicLinkReason, List<MagicLinkClaim> list, IdentityOptions identityOptions, Continuation<? super APIResult<MagicLink>> continuation) {
        return generateMagicLink(magicLinkReason.getRawValue(), list, identityOptions, continuation);
    }
}
