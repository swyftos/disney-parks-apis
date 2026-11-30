package com.disney.id.android.bridge;

import android.content.Context;
import android.webkit.WebView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Identity;
import com.disney.id.android.core.biometrics.BiometricSupport;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.core.deviceregistration.RegisteredDevice;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.migration.IdentityMigrationHandler;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.core.token.TokenResponse;
import com.disney.id.android.core.utilities.GsonUtils;
import com.disney.id.android.core.utilities.ServerTimeHolder;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.extensions.SiteConfigExtensionsKt;
import com.disney.id.android.lightbox.WebToNativeBridgeBase;
import com.disney.id.android.session.Session;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.LogoutReason;
import com.disney.id.android.telemetry.LogoutSource;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005*\u0002\u008e\u0001\b\u0001\u0018\u0000 \u0091\u00012\u00020\u0001:\u0002\u0091\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u001f\u0010\"\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001bH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u000eH\u0016¢\u0006\u0004\b'\u0010\u001dJ\u0017\u0010(\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b(\u0010\u001dJ\u0017\u0010)\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b)\u0010\u001dJ\u000f\u0010*\u001a\u00020\u001bH\u0016¢\u0006\u0004\b*\u0010%J\u000f\u0010+\u001a\u00020\u001bH\u0016¢\u0006\u0004\b+\u0010%J\u0017\u0010,\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b,\u0010\u001dJ\u0017\u0010.\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020\u0017H\u0016¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R(\u00103\u001a\u0002028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0004\b3\u00104\u0012\u0004\b9\u0010%\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010;\u001a\u00020:8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010P\u001a\u00020O8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010W\u001a\u00020V8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010^\u001a\u00020]8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010e\u001a\u00020d8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010l\u001a\u00020k8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010s\u001a\u00020r8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\"\u0010z\u001a\u00020y8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR*\u0010\u0081\u0001\u001a\u00030\u0080\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R(\u0010\u0087\u0001\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0087\u0001\u0010\u0089\u0001\"\u0005\b\u008a\u0001\u0010/R\u0018\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0018\u0010\u008f\u0001\u001a\u00030\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001¨\u0006\u0092\u0001"}, d2 = {"Lcom/disney/id/android/bridge/IdentityBridge;", "Lcom/disney/id/android/bridge/BaseBridge;", "Landroid/webkit/WebView;", "webView", "Lcom/disney/id/android/bridge/JavascriptBridgeListener;", "listener", "<init>", "(Landroid/webkit/WebView;Lcom/disney/id/android/bridge/JavascriptBridgeListener;)V", "Lcom/disney/id/android/bridge/FlowResult;", UXProxyConstants.Telemetry.RESULT_KEY, "Lkotlinx/coroutines/f2;", "setFlowResult", "(Lcom/disney/id/android/bridge/FlowResult;)Lkotlinx/coroutines/f2;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "keys", "buildResponse", "(Ljava/util/List;)Ljava/util/List;", "projectStoredGuest", "()Ljava/lang/String;", "key", "Lcom/google/gson/JsonElement;", "value", C4Constants.LogDomain.DEFAULT, "storeDataEntry", "(Ljava/lang/String;Lcom/google/gson/JsonElement;)Z", "jsonBody", C4Constants.LogDomain.DEFAULT, "getConfig", "(Ljava/lang/String;)V", "getData", "setData", "shouldShowClose", "shouldPreventBackButtonAction", "setCloseBehavior", "(ZZ)V", WebToNativeBridgeBase.LIGHTBOX_EVENT_LOGOUT, "()V", "url", "openUrl", "biometricsCheck", "clearData", "pageReady", "close", "flowResult", "visible", "showLoader", "(Z)V", "Landroid/webkit/WebView;", "Lcom/disney/id/android/bridge/JavascriptBridgeListener;", "Lcom/disney/id/android/storage/LocalStorage;", "secureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "getSecureStorage$IdentitySDK_release", "()Lcom/disney/id/android/storage/LocalStorage;", "setSecureStorage$IdentitySDK_release", "(Lcom/disney/id/android/storage/LocalStorage;)V", "getSecureStorage$IdentitySDK_release$annotations", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "getContext$IdentitySDK_release", "()Landroid/content/Context;", "setContext$IdentitySDK_release", "(Landroid/content/Context;)V", "Lcom/disney/id/android/core/logging/Stumper;", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "Lkotlinx/coroutines/p0;", "defaultScope", "Lkotlinx/coroutines/p0;", "getDefaultScope$IdentitySDK_release", "()Lkotlinx/coroutines/p0;", "setDefaultScope$IdentitySDK_release", "(Lkotlinx/coroutines/p0;)V", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "registeredDeviceHolder", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "getRegisteredDeviceHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "setRegisteredDeviceHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;)V", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "getIdentityConfig$IdentitySDK_release", "()Lcom/disney/id/android/core/configuration/IdentityConfig;", "setIdentityConfig$IdentitySDK_release", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)V", "Lcom/disney/id/android/telemetry/Telemetry;", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "getTelemetry$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/Telemetry;", "setTelemetry$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/Telemetry;)V", "Lcom/disney/id/android/session/Session;", "session", "Lcom/disney/id/android/session/Session;", "getSession$IdentitySDK_release", "()Lcom/disney/id/android/session/Session;", "setSession$IdentitySDK_release", "(Lcom/disney/id/android/session/Session;)V", "Lcom/disney/id/android/core/swid/SWID;", "swid", "Lcom/disney/id/android/core/swid/SWID;", "getSwid$IdentitySDK_release", "()Lcom/disney/id/android/core/swid/SWID;", "setSwid$IdentitySDK_release", "(Lcom/disney/id/android/core/swid/SWID;)V", "Lcom/disney/id/android/core/biometrics/BiometricSupport;", "biometrics", "Lcom/disney/id/android/core/biometrics/BiometricSupport;", "getBiometrics$IdentitySDK_release", "()Lcom/disney/id/android/core/biometrics/BiometricSupport;", "setBiometrics$IdentitySDK_release", "(Lcom/disney/id/android/core/biometrics/BiometricSupport;)V", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "siteConfigHolder", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "getSiteConfigHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "setSiteConfigHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/scalp/SiteConfigHolder;)V", "Lcom/disney/id/android/core/utilities/ServerTimeHolder;", "serverTimeHolder", "Lcom/disney/id/android/core/utilities/ServerTimeHolder;", "getServerTimeHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/utilities/ServerTimeHolder;", "setServerTimeHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/utilities/ServerTimeHolder;)V", "isPageReady", "Z", "()Z", "setPageReady", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "com/disney/id/android/bridge/IdentityBridge$javascriptExecutor$1", "javascriptExecutor", "Lcom/disney/id/android/bridge/IdentityBridge$javascriptExecutor$1;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nIdentityBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityBridge.kt\ncom/disney/id/android/bridge/IdentityBridge\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 LocalStorage.kt\ncom/disney/id/android/storage/LocalStorageKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,772:1\n1869#2:773\n1870#2:779\n1869#2,2:780\n1617#2,9:783\n1869#2:792\n1870#2:796\n1626#2:797\n216#3,2:774\n216#3:776\n217#3:778\n91#4:777\n111#4:793\n111#4:794\n111#4:798\n91#4:799\n91#4:800\n91#4:801\n91#4:802\n1#5:782\n1#5:795\n*S KotlinDebug\n*F\n+ 1 IdentityBridge.kt\ncom/disney/id/android/bridge/IdentityBridge\n*L\n226#1:773\n226#1:779\n419#1:780,2\n503#1:783,9\n503#1:792\n503#1:796\n503#1:797\n235#1:774,2\n257#1:776\n257#1:778\n259#1:777\n512#1:793\n515#1:794\n527#1:798\n569#1:799\n575#1:800\n579#1:801\n585#1:802\n503#1:795\n*E\n"})
public final class IdentityBridge implements BaseBridge {

    @NotNull
    public static final String BIOMETRICS_AUTH_TYPE = "android";

    @NotNull
    public static final String CONVERSATION_ID = "conversationId";

    @NotNull
    public static final String DEVICE_TOKEN = "device_token";

    @NotNull
    public static final String GUEST = "guest";

    @NotNull
    public static final String LAST_ACCOUNT_USED = "lastAccountUsed";

    @NotNull
    public static final String ONE_ID_GUEST = "oneIDGuest";

    @NotNull
    public static final String PASSWORD = "password";

    @NotNull
    public static final String PPU_RESPONSE = "ppu_response";

    @NotNull
    public static final String REGISTERED_DEVICE = "registeredDevice";

    @NotNull
    public static final String SDK_TO_UI_BRIDGE_NAME = "identitySDKToUI";

    @NotNull
    public static final String SSO_TOKEN = "sso_token";

    @NotNull
    public static final String STREAMING_GRANT = "streaming_grant";

    @NotNull
    public static final String STREAMING_TOKEN = "streaming_token";

    @NotNull
    public static final String TAG = "IdentityBridge";

    @NotNull
    public static final String TOKEN = "token";

    @NotNull
    public static final String UI_TO_SDK_BRIDGE_NAME = "identityUIToSDK";

    @NotNull
    public static final String USER = "user";

    @Inject
    public BiometricSupport biometrics;

    @Inject
    public Context context;

    @Inject
    public p0 defaultScope;

    @NotNull
    private final Gson gson;

    @Inject
    public IdentityConfig identityConfig;
    private boolean isPageReady;

    @NotNull
    private final IdentityBridge$javascriptExecutor$1 javascriptExecutor;

    @NotNull
    private final JavascriptBridgeListener listener;

    @Inject
    public RegisteredDeviceHolder registeredDeviceHolder;

    @Inject
    public LocalStorage secureStorage;

    @Inject
    public ServerTimeHolder serverTimeHolder;

    @Inject
    public Session session;

    @Inject
    public SiteConfigHolder siteConfigHolder;

    @Inject
    public Stumper stumper;

    @Inject
    public SWID swid;

    @Inject
    public Telemetry telemetry;

    @NotNull
    private final WebView webView;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.id.android.bridge.IdentityBridge$biometricsCheck$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.bridge.IdentityBridge$biometricsCheck$1", f = "IdentityBridge.kt", i = {}, l = {377}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<BridgeMessage> $bridgeMessage;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $conversationId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, String str, Ref.ObjectRef<BridgeMessage> objectRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$conversationId = str;
            this.$bridgeMessage = objectRef;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IdentityBridge.this.new AnonymousClass1(this.$context, this.$conversationId, this.$bridgeMessage, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BiometricSupport biometrics$IdentitySDK_release = IdentityBridge.this.getBiometrics$IdentitySDK_release();
                Context context = this.$context;
                Intrinsics.checkNotNull(context);
                String str = this.$conversationId;
                TelemetryEventKey apiEventKey = IdentityBridge.this.listener.getApiEventKey();
                this.label = 1;
                obj = biometrics$IdentitySDK_release.getBridgeBiometricResponse(context, str, apiEventKey, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BridgeMessage.executeCallback$default((BridgeMessage) this.$bridgeMessage.element, IdentityBridge.this.javascriptExecutor, (String) obj, null, 4, null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.bridge.IdentityBridge$close$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.bridge.IdentityBridge$close$1", f = "IdentityBridge.kt", i = {}, l = {471}, m = "invokeSuspend", n = {}, s = {})
    static final class C00941 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00941(Continuation<? super C00941> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IdentityBridge.this.new C00941(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                JavascriptBridgeListener javascriptBridgeListener = IdentityBridge.this.listener;
                this.label = 1;
                if (javascriptBridgeListener.complete(this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.bridge.IdentityBridge$logout$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.bridge.IdentityBridge$logout$1", f = "IdentityBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00951 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00951(Continuation<? super C00951> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IdentityBridge.this.new C00951(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            IdentityBridge.this.getSession$IdentitySDK_release().logout(IdentityBridge.this.listener.getApiEventKey(), IdentityBridge.this.listener.getIdentityOptions(), LogoutReason.USER_INITIATED, LogoutSource.WEBVIEW_BRIDGE);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.bridge.IdentityBridge$openUrl$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.bridge.IdentityBridge$openUrl$1", f = "IdentityBridge.kt", i = {}, l = {348}, m = "invokeSuspend", n = {}, s = {})
    static final class C00961 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00961(String str, Continuation<? super C00961> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IdentityBridge.this.new C00961(this.$url, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                JavascriptBridgeListener javascriptBridgeListener = IdentityBridge.this.listener;
                String str = this.$url;
                this.label = 1;
                if (javascriptBridgeListener.openUrl(str, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.bridge.IdentityBridge$pageReady$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.bridge.IdentityBridge$pageReady$1", f = "IdentityBridge.kt", i = {}, l = {460}, m = "invokeSuspend", n = {}, s = {})
    static final class C00971 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00971(Continuation<? super C00971> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IdentityBridge.this.new C00971(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                JavascriptBridgeListener javascriptBridgeListener = IdentityBridge.this.listener;
                this.label = 1;
                if (javascriptBridgeListener.pageReady(this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.bridge.IdentityBridge$setCloseBehavior$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.bridge.IdentityBridge$setCloseBehavior$1", f = "IdentityBridge.kt", i = {}, l = {325}, m = "invokeSuspend", n = {}, s = {})
    static final class C00981 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $shouldPreventBackButtonAction;
        final /* synthetic */ boolean $shouldShowClose;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00981(boolean z, boolean z2, Continuation<? super C00981> continuation) {
            super(2, continuation);
            this.$shouldShowClose = z;
            this.$shouldPreventBackButtonAction = z2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IdentityBridge.this.new C00981(this.$shouldShowClose, this.$shouldPreventBackButtonAction, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                JavascriptBridgeListener javascriptBridgeListener = IdentityBridge.this.listener;
                boolean z = this.$shouldShowClose;
                boolean z2 = this.$shouldPreventBackButtonAction;
                this.label = 1;
                if (javascriptBridgeListener.setCloseBehavior(z, z2, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.bridge.IdentityBridge$setFlowResult$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.bridge.IdentityBridge$setFlowResult$1", f = "IdentityBridge.kt", i = {}, l = {489}, m = "invokeSuspend", n = {}, s = {})
    static final class C00991 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlowResult $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00991(FlowResult flowResult, Continuation<? super C00991> continuation) {
            super(2, continuation);
            this.$result = flowResult;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00991(this.$result, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Identity.Companion companion = Identity.INSTANCE;
                FlowResult flowResult = this.$result;
                this.label = 1;
                if (companion.setFlowResult$IdentitySDK_release(flowResult, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public IdentityBridge(@NotNull WebView webView, @NotNull JavascriptBridgeListener javascriptBridgeListener) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(javascriptBridgeListener, "listener");
        this.webView = webView;
        this.listener = javascriptBridgeListener;
        this.gson = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
        this.javascriptExecutor = new IdentityBridge$javascriptExecutor$1(this);
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
    }

    private final List<String> buildResponse(List<String> keys) {
        ArrayList arrayList = new ArrayList();
        for (String str : keys) {
            String str2 = null;
            if (Intrinsics.areEqual(str, PPU_RESPONSE)) {
                String ppuDataJSON = this.listener.getPpuDataJSON();
                if (ppuDataJSON != null) {
                    str2 = "\"" + str + "\":" + ppuDataJSON;
                }
            } else if (StringsKt.endsWith$default(str, ".guest", false, 2, (Object) null)) {
                String strProjectStoredGuest = projectStoredGuest();
                if (strProjectStoredGuest == null) {
                    strProjectStoredGuest = (String) getSecureStorage$IdentitySDK_release().getOptional(str, null, String.class, this.listener.getApiEventKey());
                }
                if (strProjectStoredGuest != null) {
                    str2 = "\"" + str + "\":" + strProjectStoredGuest;
                }
            } else {
                String str3 = (String) getSecureStorage$IdentitySDK_release().getOptional(str, null, String.class, this.listener.getApiEventKey());
                if (str3 != null) {
                    str2 = "\"" + str + "\":" + str3;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    @Named(DIModule.SECURE_STORAGE)
    public static /* synthetic */ void getSecureStorage$IdentitySDK_release$annotations() {
    }

    private final String projectStoredGuest() {
        JsonElement jsonElement;
        String str = (String) getSecureStorage$IdentitySDK_release().getOptional(IdentityBridgeKt.userKey(getIdentityConfig$IdentitySDK_release()), null, String.class, this.listener.getApiEventKey());
        if (str == null) {
            return null;
        }
        try {
            Gson gson = this.gson;
            JsonObject jsonObject = (JsonObject) (gson == null ? gson.fromJson(str, JsonObject.class) : GsonInstrumentation.fromJson(gson, str, JsonObject.class));
            if (jsonObject != null && (jsonElement = jsonObject.get("oneIDGuest")) != null) {
                if (jsonElement.isJsonNull()) {
                    jsonElement = null;
                }
                if (jsonElement != null) {
                    return jsonElement.toString();
                }
            }
            return null;
        } catch (Exception e) {
            getStumper$IdentitySDK_release().w(TAG, "Failed to project guest from stored user", LogCategory.BRIDGE, e);
            TelemetryEventKey apiEventKey = this.listener.getApiEventKey();
            if (apiEventKey != null) {
                Telemetry telemetry$IdentitySDK_release = getTelemetry$IdentitySDK_release();
                TelemetryErrorCategory telemetryErrorCategory = TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE;
                TelemetryErrorCode telemetryErrorCode = ((e instanceof JsonParseException) || (e instanceof IllegalStateException)) ? TelemetryErrorCode.ERROR_CODE_INVALID_JSON : TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE;
                Telemetry.appendCodes$default(telemetry$IdentitySDK_release, apiEventKey, telemetryErrorCategory, telemetryErrorCode, "error(projectStoredGuest(" + e.getMessage() + "))", null, null, 48, null);
            }
            return null;
        }
    }

    private final f2 setFlowResult(FlowResult result) {
        return i.d(getDefaultScope$IdentitySDK_release(), (CoroutineContext) null, (r0) null, new C00991(result, null), 3, (Object) null);
    }

    private final boolean storeDataEntry(String key, JsonElement value) {
        boolean zPut;
        Token token;
        if (value == null) {
            TelemetryEventKey apiEventKey = this.listener.getApiEventKey();
            if (apiEventKey != null) {
                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), apiEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(" + key + "(null))", null, null, 48, null);
            }
            Stumper.warn$default(getStumper$IdentitySDK_release(), TAG, "Bridge sent us a null value for " + key + ". Dropping.", LogCategory.BRIDGE, null, 8, null);
            return false;
        }
        try {
            if (Intrinsics.areEqual(key, IdentityBridgeKt.tokenKey(getIdentityConfig$IdentitySDK_release()))) {
                Gson gson = this.gson;
                Token token2 = ((TokenResponse) (gson == null ? gson.fromJson(value, TokenResponse.class) : GsonInstrumentation.fromJson(gson, value, TokenResponse.class))).toToken(getServerTimeHolder$IdentitySDK_release().correctedNowSeconds());
                Guest guest = getSession$IdentitySDK_release().guest();
                String region = (guest == null || (token = guest.getToken()) == null) ? null : token.getRegion();
                String region2 = token2.getRegion();
                if ((region2 == null || region2.length() == 0) && region != null && region.length() != 0) {
                    token2 = Token.copy$default(token2, null, null, null, null, null, null, 0L, null, 0L, null, region, 1023, null);
                }
                LocalStorage secureStorage$IdentitySDK_release = getSecureStorage$IdentitySDK_release();
                Gson gson2 = this.gson;
                zPut = secureStorage$IdentitySDK_release.put(key, gson2 == null ? gson2.toJson(token2) : GsonInstrumentation.toJson(gson2, token2), String.class, this.listener.getApiEventKey());
            } else if (Intrinsics.areEqual(key, IdentityBridgeKt.registeredDeviceKey(getIdentityConfig$IdentitySDK_release()))) {
                Gson gson3 = this.gson;
                getRegisteredDeviceHolder$IdentitySDK_release().set((RegisteredDevice) (gson3 == null ? gson3.fromJson(value, RegisteredDevice.class) : GsonInstrumentation.fromJson(gson3, value, RegisteredDevice.class)));
                LocalStorage secureStorage$IdentitySDK_release2 = getSecureStorage$IdentitySDK_release();
                Gson gson4 = this.gson;
                zPut = secureStorage$IdentitySDK_release2.put(key, gson4 == null ? gson4.toJson(value) : GsonInstrumentation.toJson(gson4, value), String.class, this.listener.getApiEventKey());
            } else if (Intrinsics.areEqual(key, "biometricsOptOut")) {
                LocalStorage secureStorage$IdentitySDK_release3 = getSecureStorage$IdentitySDK_release();
                String strBiometricsOptOutKey = getBiometrics$IdentitySDK_release().biometricsOptOutKey();
                Gson gson5 = this.gson;
                zPut = secureStorage$IdentitySDK_release3.put(strBiometricsOptOutKey, gson5 == null ? gson5.toJson(value) : GsonInstrumentation.toJson(gson5, value), String.class, this.listener.getApiEventKey());
            } else if (Intrinsics.areEqual(key, SSO_TOKEN)) {
                zPut = false;
            } else {
                LocalStorage secureStorage$IdentitySDK_release4 = getSecureStorage$IdentitySDK_release();
                Gson gson6 = this.gson;
                zPut = secureStorage$IdentitySDK_release4.put(key, gson6 == null ? gson6.toJson(value) : GsonInstrumentation.toJson(gson6, value), String.class, this.listener.getApiEventKey());
            }
            if (zPut && StringsKt.contains$default(key, ".guest", false, 2, (Object) null)) {
                if (getSession$IdentitySDK_release().loadGuestFromStorage(this.listener.getApiEventKey())) {
                    Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Guest loaded from storage, SWID updated", LogCategory.BRIDGE, null, 8, null);
                } else {
                    Stumper.w$default(getStumper$IdentitySDK_release(), TAG, "Guest saved to storage but failed to load into memory", LogCategory.BRIDGE, null, 8, null);
                }
            }
            return zPut;
        } catch (Exception e) {
            TelemetryEventKey apiEventKey2 = this.listener.getApiEventKey();
            if (apiEventKey2 != null) {
                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), apiEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "error(" + e.getMessage() + ")", null, null, 48, null);
            }
            getStumper$IdentitySDK_release().warn(TAG, "Bridge sent us a value that failed to save", LogCategory.BRIDGE, e);
            return false;
        }
    }

    @Override // com.disney.id.android.bridge.BaseBridge
    public void biometricsCheck(@NotNull String jsonBody) {
        String conversationId;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "SDK <- UI // biometricsCheck // " + jsonBody, null, null, 12, null);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new BridgeMessage();
        try {
            Gson gson = this.gson;
            Object objFromJson = gson == null ? gson.fromJson(jsonBody, BridgeMessage.class) : GsonInstrumentation.fromJson(gson, jsonBody, BridgeMessage.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            objectRef.element = objFromJson;
            JsonObject data = ((BridgeMessage) objFromJson).getData();
            if (data == null || (jsonElement = data.get(CONVERSATION_ID)) == null || (conversationId = jsonElement.getAsString()) == null) {
                TelemetryEventKey apiEventKey = this.listener.getApiEventKey();
                conversationId = apiEventKey != null ? apiEventKey.getConversationId() : null;
            }
            i.d(getDefaultScope$IdentitySDK_release(), (CoroutineContext) null, (r0) null, new AnonymousClass1(this.webView.getContext(), conversationId, objectRef, null), 3, (Object) null);
        } catch (Exception e) {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, String.valueOf(e.getMessage()), null, null, 12, null);
            if ((e instanceof JsonParseException) || (e instanceof IllegalStateException)) {
                TelemetryEventKey apiEventKey2 = this.listener.getApiEventKey();
                if (apiEventKey2 != null) {
                    Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), apiEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "error(" + e.getMessage() + ")", null, null, 48, null);
                }
            } else {
                TelemetryEventKey apiEventKey3 = this.listener.getApiEventKey();
                if (apiEventKey3 != null) {
                    Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), apiEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(" + e.getMessage() + ")", null, null, 48, null);
                }
            }
            BridgeMessage.executeCallback$default((BridgeMessage) objectRef.element, this.javascriptExecutor, null, null, 6, null);
        }
    }

    @Override // com.disney.id.android.bridge.BaseBridge
    public void clearData(@NotNull String jsonBody) {
        Exception exc;
        BridgeMessage bridgeMessage;
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "SDK <- UI // clearData // " + jsonBody, null, null, 12, null);
        BridgeMessage bridgeMessage2 = new BridgeMessage();
        try {
            Gson gson = this.gson;
            Object objFromJson = gson == null ? gson.fromJson(jsonBody, BridgeMessage.class) : GsonInstrumentation.fromJson(gson, jsonBody, BridgeMessage.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            BridgeMessage bridgeMessage3 = (BridgeMessage) objFromJson;
            try {
                List<String> keys$IdentitySDK_release = bridgeMessage3.getKeys$IdentitySDK_release();
                if (keys$IdentitySDK_release != null) {
                    Iterator<T> it = keys$IdentitySDK_release.iterator();
                    while (it.hasNext()) {
                        getSecureStorage$IdentitySDK_release().remove((String) it.next(), this.listener.getApiEventKey());
                    }
                }
                BridgeMessage.executeCallback$default(bridgeMessage3, this.javascriptExecutor, null, null, 6, null);
            } catch (Exception e) {
                exc = e;
                bridgeMessage = bridgeMessage3;
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, String.valueOf(exc.getMessage()), null, null, 12, null);
                if ((exc instanceof JsonParseException) || (exc instanceof IllegalStateException)) {
                    TelemetryEventKey apiEventKey = this.listener.getApiEventKey();
                    if (apiEventKey != null) {
                        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), apiEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "error(" + exc.getMessage() + ")", null, null, 48, null);
                    }
                } else {
                    TelemetryEventKey apiEventKey2 = this.listener.getApiEventKey();
                    if (apiEventKey2 != null) {
                        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), apiEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(" + exc.getMessage() + ")", null, null, 48, null);
                    }
                }
                BridgeMessage.executeCallback$default(bridgeMessage, this.javascriptExecutor, null, null, 6, null);
            }
        } catch (Exception e2) {
            exc = e2;
            bridgeMessage = bridgeMessage2;
        }
    }

    @Override // com.disney.id.android.bridge.BaseBridge
    public void close() {
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "SDK <- UI // close", null, null, 12, null);
        setPageReady(false);
        this.listener.hideLoader();
        i.d(getDefaultScope$IdentitySDK_release(), (CoroutineContext) null, (r0) null, new C00941(null), 3, (Object) null);
    }

    @Override // com.disney.id.android.bridge.BaseBridge
    public void flowResult(@NotNull String jsonBody) {
        BridgeResult bridgeResult;
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "SDK <- UI // flowResult // " + jsonBody, null, null, 12, null);
        try {
            Gson gson = this.gson;
            bridgeResult = (BridgeResult) (gson == null ? gson.fromJson(jsonBody, BridgeResult.class) : GsonInstrumentation.fromJson(gson, jsonBody, BridgeResult.class));
        } catch (Exception e) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("error", String.valueOf(e.getMessage()));
            Unit unit = Unit.INSTANCE;
            bridgeResult = new BridgeResult("error", BridgeResult.JSON_FAILURE, jsonObject);
        }
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "flow result: " + bridgeResult, null, null, 12, null);
        setFlowResult(bridgeResult.toFlowResult$IdentitySDK_release());
    }

    @NotNull
    public final BiometricSupport getBiometrics$IdentitySDK_release() {
        BiometricSupport biometricSupport = this.biometrics;
        if (biometricSupport != null) {
            return biometricSupport;
        }
        Intrinsics.throwUninitializedPropertyAccessException("biometrics");
        return null;
    }

    @Override // com.disney.id.android.bridge.BaseBridge
    public void getConfig(@NotNull String jsonBody) {
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "SDK <- UI // getConfig // " + jsonBody, null, null, 12, null);
        RegisteredDevice registeredDeviceDeviceForBridge = SiteConfigExtensionsKt.deviceForBridge(getSiteConfigHolder$IdentitySDK_release().getSiteConfig(), getRegisteredDeviceHolder$IdentitySDK_release());
        Gson gson = this.gson;
        BridgeMessage bridgeMessage = (BridgeMessage) (gson == null ? gson.fromJson(jsonBody, BridgeMessage.class) : GsonInstrumentation.fromJson(gson, jsonBody, BridgeMessage.class));
        Context context$IdentitySDK_release = getContext$IdentitySDK_release();
        TelemetryEventKey apiEventKey = this.listener.getApiEventKey();
        String conversationId = apiEventKey != null ? apiEventKey.getConversationId() : null;
        String str = getTelemetry$IdentitySDK_release().getSdkInstallId().get();
        String str2 = getSwid$IdentitySDK_release().get();
        IdentityOptions identityOptions = this.listener.getIdentityOptions();
        String deviceId = registeredDeviceDeviceForBridge != null ? registeredDeviceDeviceForBridge.getDeviceId() : null;
        String assertion = registeredDeviceDeviceForBridge != null ? registeredDeviceDeviceForBridge.getAssertion() : null;
        BiometricSupport biometrics$IdentitySDK_release = getBiometrics$IdentitySDK_release();
        TelemetryEventKey apiEventKey2 = this.listener.getApiEventKey();
        BridgeConfig bridgeConfig = new BridgeConfig(context$IdentitySDK_release, conversationId, str, str2, identityOptions, deviceId, assertion, BIOMETRICS_AUTH_TYPE, biometrics$IdentitySDK_release.isBiometricEnabled(apiEventKey2 != null ? apiEventKey2.getConversationId() : null), JavascriptBridgeListener.isBiometricsInitialized$default(this.listener, false, 1, null), getBiometrics$IdentitySDK_release().isOptedOut(this.listener.getApiEventKey()));
        Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 3, null);
        BridgeMessage.executeCallback$default(bridgeMessage, this.javascriptExecutor, gsonCreateStandardGson$default == null ? gsonCreateStandardGson$default.toJson(bridgeConfig) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, bridgeConfig), null, 4, null);
    }

    @NotNull
    public final Context getContext$IdentitySDK_release() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        return null;
    }

    @Override // com.disney.id.android.bridge.BaseBridge
    public void getData(@NotNull String jsonBody) {
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "SDK <- UI // getData // " + jsonBody, null, null, 12, null);
        Object bridgeMessage = new BridgeMessage();
        try {
            Gson gson = this.gson;
            Object objFromJson = gson == null ? gson.fromJson(jsonBody, BridgeMessage.class) : GsonInstrumentation.fromJson(gson, jsonBody, BridgeMessage.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            try {
                List<String> keys$IdentitySDK_release = ((BridgeMessage) objFromJson).getKeys$IdentitySDK_release();
                if (keys$IdentitySDK_release == null) {
                    TelemetryEventKey apiEventKey = this.listener.getApiEventKey();
                    if (apiEventKey != null) {
                        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), apiEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(getData(keys(null)))", null, null, 48, null);
                    }
                    BridgeMessage.executeCallback$default((BridgeMessage) objFromJson, this.javascriptExecutor, null, null, 6, null);
                    return;
                }
                List<String> listBuildResponse = buildResponse(keys$IdentitySDK_release);
                if (listBuildResponse.isEmpty()) {
                    BridgeMessage.executeCallback$default((BridgeMessage) objFromJson, this.javascriptExecutor, null, BridgeError.NO_DATA.getDescription(), 2, null);
                } else {
                    BridgeMessage.executeCallback$default((BridgeMessage) objFromJson, this.javascriptExecutor, CollectionsKt.joinToString$default(listBuildResponse, ",", "{", "}", 0, (CharSequence) null, (Function1) null, 56, (Object) null), null, 4, null);
                }
            } catch (Exception e) {
                e = e;
                bridgeMessage = objFromJson;
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, String.valueOf(e.getMessage()), null, null, 12, null);
                if ((e instanceof JsonParseException) || (e instanceof IllegalStateException)) {
                    TelemetryEventKey apiEventKey2 = this.listener.getApiEventKey();
                    if (apiEventKey2 != null) {
                        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), apiEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "error(" + e.getMessage() + ")", null, null, 48, null);
                    }
                } else {
                    TelemetryEventKey apiEventKey3 = this.listener.getApiEventKey();
                    if (apiEventKey3 != null) {
                        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), apiEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(" + e.getMessage() + ")", null, null, 48, null);
                    }
                }
                BridgeMessage.executeCallback$default((BridgeMessage) bridgeMessage, this.javascriptExecutor, null, null, 6, null);
            }
        } catch (Exception e2) {
            e = e2;
        }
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
    public final IdentityConfig getIdentityConfig$IdentitySDK_release() {
        IdentityConfig identityConfig = this.identityConfig;
        if (identityConfig != null) {
            return identityConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identityConfig");
        return null;
    }

    @NotNull
    public final RegisteredDeviceHolder getRegisteredDeviceHolder$IdentitySDK_release() {
        RegisteredDeviceHolder registeredDeviceHolder = this.registeredDeviceHolder;
        if (registeredDeviceHolder != null) {
            return registeredDeviceHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("registeredDeviceHolder");
        return null;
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
    public final Session getSession$IdentitySDK_release() {
        Session session = this.session;
        if (session != null) {
            return session;
        }
        Intrinsics.throwUninitializedPropertyAccessException("session");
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
    public final SWID getSwid$IdentitySDK_release() {
        SWID swid = this.swid;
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

    @Override // com.disney.id.android.bridge.BaseBridge
    /* JADX INFO: renamed from: isPageReady, reason: from getter */
    public boolean getIsPageReady() {
        return this.isPageReady;
    }

    @Override // com.disney.id.android.bridge.BaseBridge
    public void logout() {
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "SDK <- UI // logout", null, null, 12, null);
        i.d(getDefaultScope$IdentitySDK_release(), (CoroutineContext) null, (r0) null, new C00951(null), 3, (Object) null);
    }

    @Override // com.disney.id.android.bridge.BaseBridge
    public void openUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "SDK <- UI // openUrl // url // " + url, null, null, 12, null);
        i.d(getDefaultScope$IdentitySDK_release(), (CoroutineContext) null, (r0) null, new C00961(url, null), 3, (Object) null);
    }

    @Override // com.disney.id.android.bridge.BaseBridge
    public void pageReady() {
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "SDK <- UI // pageReady", null, null, 12, null);
        setPageReady(true);
        i.d(getDefaultScope$IdentitySDK_release(), (CoroutineContext) null, (r0) null, new C00971(null), 3, (Object) null);
    }

    public final void setBiometrics$IdentitySDK_release(@NotNull BiometricSupport biometricSupport) {
        Intrinsics.checkNotNullParameter(biometricSupport, "<set-?>");
        this.biometrics = biometricSupport;
    }

    @Override // com.disney.id.android.bridge.BaseBridge
    public void setCloseBehavior(boolean shouldShowClose, boolean shouldPreventBackButtonAction) {
        Stumper.debug$default(getStumper$IdentitySDK_release(), TAG, "SDK <- UI // setCloseBehavior // shouldShowClose: " + shouldShowClose + ", shouldPreventBackButtonAction: " + shouldPreventBackButtonAction, null, null, 12, null);
        i.d(getDefaultScope$IdentitySDK_release(), (CoroutineContext) null, (r0) null, new C00981(shouldShowClose, shouldPreventBackButtonAction, null), 3, (Object) null);
    }

    public final void setContext$IdentitySDK_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    @Override // com.disney.id.android.bridge.BaseBridge
    public void setData(@NotNull String jsonBody) {
        Set<String> setKeySet;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        Stumper.debug$default(getStumper$IdentitySDK_release(), TAG, "SDK <- UI // setData // " + jsonBody, null, null, 12, null);
        Object bridgeMessage = new BridgeMessage();
        try {
            Gson gson = this.gson;
            Object objFromJson = gson == null ? gson.fromJson(jsonBody, BridgeMessage.class) : GsonInstrumentation.fromJson(gson, jsonBody, BridgeMessage.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            try {
                JsonObject data = ((BridgeMessage) objFromJson).getData();
                boolean z = false;
                if (data != null && (setKeySet = data.keySet()) != null) {
                    for (String str : setKeySet) {
                        if (Intrinsics.areEqual(str, SSO_TOKEN)) {
                            Type type = new TypeToken<Map<String, ? extends String>>() { // from class: com.disney.id.android.bridge.IdentityBridge$setData$1$type$1
                            }.getType();
                            Gson gson2 = this.gson;
                            JsonObject data2 = ((BridgeMessage) objFromJson).getData();
                            jsonElement = data2 != null ? data2.get(SSO_TOKEN) : null;
                            Object objFromJson2 = gson2 == null ? gson2.fromJson(jsonElement, type) : GsonInstrumentation.fromJson(gson2, jsonElement, type);
                            Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
                            Map map = (Map) objFromJson2;
                            for (Map.Entry entry : map.entrySet()) {
                                String str2 = (String) entry.getKey();
                                String str3 = (String) entry.getValue();
                                if (str3 == null || str3.length() == 0) {
                                    Stumper.w$default(getStumper$IdentitySDK_release(), TAG, "Bridge sent over a null or empty SSO Token", null, null, 12, null);
                                    TelemetryEventKey apiEventKey = this.listener.getApiEventKey();
                                    if (apiEventKey != null) {
                                        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), apiEventKey, TelemetryErrorCategory.ERROR_CATEGORY_INVALID_INPUT, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(null sso token)", null, null, 48, null);
                                    }
                                } else if (!getSession$IdentitySDK_release().persistSSOTokenForBiometrics(str2, str3, this.listener.getApiEventKey())) {
                                }
                                z = true;
                            }
                            if (!z) {
                                for (Map.Entry entry2 : map.entrySet()) {
                                    String str4 = (String) entry2.getKey();
                                    String str5 = (String) entry2.getValue();
                                    if (str5 != null && str5.length() != 0) {
                                        getSecureStorage$IdentitySDK_release().put(LAST_ACCOUNT_USED, str4, String.class, this.listener.getApiEventKey());
                                    }
                                }
                            }
                        } else {
                            JsonObject data3 = ((BridgeMessage) objFromJson).getData();
                            jsonElement = data3 != null ? data3.get(str) : null;
                            Intrinsics.checkNotNull(str);
                            if (!storeDataEntry(str, jsonElement)) {
                                z = true;
                            } else if (Intrinsics.areEqual(str, "password")) {
                                getSecureStorage$IdentitySDK_release().remove(IdentityMigrationHandler.LEGACY_PASSWORD_STAGING_KEY, this.listener.getApiEventKey());
                            }
                        }
                    }
                }
                if (z) {
                    BridgeMessage.executeCallback$default((BridgeMessage) objFromJson, this.javascriptExecutor, null, BridgeError.SETTING_DATA.getDescription(), 2, null);
                } else {
                    BridgeMessage.executeCallback$default((BridgeMessage) objFromJson, this.javascriptExecutor, null, null, 6, null);
                }
            } catch (Exception e) {
                e = e;
                bridgeMessage = objFromJson;
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, String.valueOf(e.getMessage()), null, null, 12, null);
                if ((e instanceof JsonParseException) || (e instanceof IllegalStateException)) {
                    TelemetryEventKey apiEventKey2 = this.listener.getApiEventKey();
                    if (apiEventKey2 != null) {
                        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), apiEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "error(" + e.getMessage() + ")", null, null, 48, null);
                    }
                    BridgeMessage.executeCallback$default((BridgeMessage) bridgeMessage, this.javascriptExecutor, null, BridgeError.JAVASCRIPT.getDescription(), 2, null);
                    return;
                }
                TelemetryEventKey apiEventKey3 = this.listener.getApiEventKey();
                if (apiEventKey3 != null) {
                    Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), apiEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(" + e.getMessage() + ")", null, null, 48, null);
                }
                BridgeMessage.executeCallback$default((BridgeMessage) bridgeMessage, this.javascriptExecutor, null, null, 6, null);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final void setDefaultScope$IdentitySDK_release(@NotNull p0 p0Var) {
        Intrinsics.checkNotNullParameter(p0Var, "<set-?>");
        this.defaultScope = p0Var;
    }

    public final void setIdentityConfig$IdentitySDK_release(@NotNull IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<set-?>");
        this.identityConfig = identityConfig;
    }

    @Override // com.disney.id.android.bridge.BaseBridge
    public void setPageReady(boolean z) {
        this.isPageReady = z;
    }

    public final void setRegisteredDeviceHolder$IdentitySDK_release(@NotNull RegisteredDeviceHolder registeredDeviceHolder) {
        Intrinsics.checkNotNullParameter(registeredDeviceHolder, "<set-?>");
        this.registeredDeviceHolder = registeredDeviceHolder;
    }

    public final void setSecureStorage$IdentitySDK_release(@NotNull LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.secureStorage = localStorage;
    }

    public final void setServerTimeHolder$IdentitySDK_release(@NotNull ServerTimeHolder serverTimeHolder) {
        Intrinsics.checkNotNullParameter(serverTimeHolder, "<set-?>");
        this.serverTimeHolder = serverTimeHolder;
    }

    public final void setSession$IdentitySDK_release(@NotNull Session session) {
        Intrinsics.checkNotNullParameter(session, "<set-?>");
        this.session = session;
    }

    public final void setSiteConfigHolder$IdentitySDK_release(@NotNull SiteConfigHolder siteConfigHolder) {
        Intrinsics.checkNotNullParameter(siteConfigHolder, "<set-?>");
        this.siteConfigHolder = siteConfigHolder;
    }

    public final void setStumper$IdentitySDK_release(@NotNull Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    public final void setSwid$IdentitySDK_release(@NotNull SWID swid) {
        Intrinsics.checkNotNullParameter(swid, "<set-?>");
        this.swid = swid;
    }

    public final void setTelemetry$IdentitySDK_release(@NotNull Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(telemetry, "<set-?>");
        this.telemetry = telemetry;
    }

    @Override // com.disney.id.android.bridge.BaseBridge
    public void showLoader(boolean visible) {
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "SDK <- UI // showLoader // " + visible, null, null, 12, null);
        if (visible) {
            this.listener.showLoader();
        } else {
            this.listener.hideLoader();
        }
    }
}
