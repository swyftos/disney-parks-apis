package com.disney.id.android.bridge;

import android.content.Context;
import android.webkit.WebView;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.Identity;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.core.deviceregistration.RegisteredDevice;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.guest.GuestHolder;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.core.token.TokenResponse;
import com.disney.id.android.core.utilities.GsonUtils;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.lightbox.WebToNativeBridgeBase;
import com.disney.id.android.session.Session;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.storage.SharedStorage;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: IdentityBridge.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000¹\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003*\u0001T\b\u0007\u0018\u0000 x2\u00020\u0001:\u0001xB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020YH\u0016J\u0010\u0010Z\u001a\u00020W2\u0006\u0010X\u001a\u00020YH\u0016J\u0010\u0010[\u001a\u00020W2\u0006\u0010X\u001a\u00020YH\u0016J\u0018\u0010\\\u001a\u00020W2\u0006\u0010]\u001a\u00020M2\u0006\u0010^\u001a\u00020MH\u0016J\b\u0010_\u001a\u00020WH\u0016J\u0010\u0010`\u001a\u00020W2\u0006\u0010a\u001a\u00020YH\u0016J\u0010\u0010b\u001a\u00020W2\u0006\u0010X\u001a\u00020YH\u0016J\b\u0010c\u001a\u00020WH\u0016J\b\u0010d\u001a\u00020WH\u0016J\u0010\u0010e\u001a\u00020W2\u0006\u0010X\u001a\u00020YH\u0016J\u0010\u0010f\u001a\u00020g2\u0006\u0010h\u001a\u00020iH\u0002J\u0010\u0010j\u001a\u00020W2\u0006\u0010k\u001a\u00020MH\u0016J\u001c\u0010l\u001a\b\u0012\u0004\u0012\u00020Y0m2\f\u0010n\u001a\b\u0012\u0004\u0012\u00020Y0mH\u0002J\u001e\u0010o\u001a\u00020M2\u0014\u0010p\u001a\u0010\u0012\u0004\u0012\u00020Y\u0012\u0006\u0012\u0004\u0018\u00010Y0qH\u0002J\u001e\u0010r\u001a\u00020M2\u0014\u0010p\u001a\u0010\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020Y\u0018\u00010qH\u0002J\u001a\u0010s\u001a\u00020M2\u0006\u0010t\u001a\u00020Y2\b\u0010u\u001a\u0004\u0018\u00010vH\u0002J\u0014\u0010w\u001a\u000e\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020Y0qH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\b\u001a\u00020\t8\u0000@\u0000X\u0081.¢\u0006\u0014\n\u0000\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020#8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010(\u001a\u00020)8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010.\u001a\u00020/8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001e\u00104\u001a\u0002058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001e\u0010:\u001a\u00020;8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001e\u0010@\u001a\u00020A8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001e\u0010F\u001a\u00020G8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001a\u0010L\u001a\u00020MX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010N\"\u0004\bO\u0010PR\u000e\u0010Q\u001a\u00020RX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010S\u001a\u00020TX\u0082\u0004¢\u0006\u0004\n\u0002\u0010U¨\u0006y"}, d2 = {"Lcom/disney/id/android/bridge/IdentityBridge;", "Lcom/disney/id/android/bridge/BaseBridge;", "webView", "Landroid/webkit/WebView;", "listener", "Lcom/disney/id/android/bridge/JavascriptBridgeListener;", "<init>", "(Landroid/webkit/WebView;Lcom/disney/id/android/bridge/JavascriptBridgeListener;)V", "secureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "getSecureStorage$IdentitySDK_release$annotations", "()V", "getSecureStorage$IdentitySDK_release", "()Lcom/disney/id/android/storage/LocalStorage;", "setSecureStorage$IdentitySDK_release", "(Lcom/disney/id/android/storage/LocalStorage;)V", "context", "Landroid/content/Context;", "getContext$IdentitySDK_release", "()Landroid/content/Context;", "setContext$IdentitySDK_release", "(Landroid/content/Context;)V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "defaultScope", "Lkotlinx/coroutines/CoroutineScope;", "getDefaultScope$IdentitySDK_release", "()Lkotlinx/coroutines/CoroutineScope;", "setDefaultScope$IdentitySDK_release", "(Lkotlinx/coroutines/CoroutineScope;)V", "guestHolder", "Lcom/disney/id/android/core/guest/GuestHolder;", "getGuestHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/guest/GuestHolder;", "setGuestHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/guest/GuestHolder;)V", "registeredDeviceHolder", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "getRegisteredDeviceHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "setRegisteredDeviceHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;)V", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "getIdentityConfig$IdentitySDK_release", "()Lcom/disney/id/android/core/configuration/IdentityConfig;", "setIdentityConfig$IdentitySDK_release", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)V", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "getTelemetry$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/Telemetry;", "setTelemetry$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/Telemetry;)V", "session", "Lcom/disney/id/android/session/Session;", "getSession$IdentitySDK_release", "()Lcom/disney/id/android/session/Session;", "setSession$IdentitySDK_release", "(Lcom/disney/id/android/session/Session;)V", "swid", "Lcom/disney/id/android/core/swid/SWID;", "getSwid$IdentitySDK_release", "()Lcom/disney/id/android/core/swid/SWID;", "setSwid$IdentitySDK_release", "(Lcom/disney/id/android/core/swid/SWID;)V", "sharedStorage", "Lcom/disney/id/android/storage/SharedStorage;", "getSharedStorage$IdentitySDK_release", "()Lcom/disney/id/android/storage/SharedStorage;", "setSharedStorage$IdentitySDK_release", "(Lcom/disney/id/android/storage/SharedStorage;)V", "isPageReady", "", "()Z", "setPageReady", "(Z)V", "gson", "Lcom/google/gson/Gson;", "javascriptExecutor", "com/disney/id/android/bridge/IdentityBridge$javascriptExecutor$1", "Lcom/disney/id/android/bridge/IdentityBridge$javascriptExecutor$1;", "getConfig", "", "jsonBody", "", "getData", "setData", "setCloseBehavior", "shouldShowClose", "shouldPreventBackButtonAction", WebToNativeBridgeBase.LIGHTBOX_EVENT_LOGOUT, "openUrl", "url", "clearData", "pageReady", "close", "flowResult", "setFlowResult", "Lkotlinx/coroutines/Job;", "result", "Lcom/disney/id/android/bridge/FlowResult;", "showLoader", "visible", "buildResponse", "", "keys", "storeSSOTokenDataEntry", "ssoTokenMap", "", "setSSOTokensDataEntry", "storeDataEntry", "key", "value", "", "getSSOTokens", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class IdentityBridge implements BaseBridge {
    public static final String GUEST = "guest";
    public static final String REGISTERED_DEVICE = "registered_device";
    public static final String SDK_TO_UI_BRIDGE_NAME = "identitySDKToUI";
    public static final String SSO_TOKEN = "sso_token";
    public static final String SSO_TOKENS = "sso_tokens";
    public static final String TAG = "IdentityBridge";
    public static final String TOKEN = "token";
    public static final String UI_TO_SDK_BRIDGE_NAME = "identityUIToSDK";

    @Inject
    public Context context;

    @Inject
    public CoroutineScope defaultScope;
    private final Gson gson;

    @Inject
    public GuestHolder guestHolder;

    @Inject
    public IdentityConfig identityConfig;
    private boolean isPageReady;
    private final IdentityBridge$javascriptExecutor$1 javascriptExecutor;
    private final JavascriptBridgeListener listener;

    @Inject
    public RegisteredDeviceHolder registeredDeviceHolder;

    @Inject
    public LocalStorage secureStorage;

    @Inject
    public Session session;

    @Inject
    public SharedStorage sharedStorage;

    @Inject
    public Stumper stumper;

    @Inject
    public SWID swid;

    @Inject
    public Telemetry telemetry;
    private final WebView webView;
    public static final int $stable = 8;

    @Named(DIModule.SECURE_STORAGE)
    public static /* synthetic */ void getSecureStorage$IdentitySDK_release$annotations() {
    }

    public IdentityBridge(WebView webView, JavascriptBridgeListener javascriptBridgeListener) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(javascriptBridgeListener, "listener");
        this.webView = webView;
        this.listener = javascriptBridgeListener;
        this.gson = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
        this.javascriptExecutor = new IdentityBridge$javascriptExecutor$1(this);
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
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

    public final Context getContext$IdentitySDK_release() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final void setContext$IdentitySDK_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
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

    public final Session getSession$IdentitySDK_release() {
        Session session = this.session;
        if (session != null) {
            return session;
        }
        Intrinsics.throwUninitializedPropertyAccessException("session");
        return null;
    }

    public final void setSession$IdentitySDK_release(Session session) {
        Intrinsics.checkNotNullParameter(session, "<set-?>");
        this.session = session;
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

    public final SharedStorage getSharedStorage$IdentitySDK_release() {
        SharedStorage sharedStorage = this.sharedStorage;
        if (sharedStorage != null) {
            return sharedStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedStorage");
        return null;
    }

    public final void setSharedStorage$IdentitySDK_release(SharedStorage sharedStorage) {
        Intrinsics.checkNotNullParameter(sharedStorage, "<set-?>");
        this.sharedStorage = sharedStorage;
    }

    @Override // com.disney.id.android.bridge.BaseBridge
    /* JADX INFO: renamed from: isPageReady, reason: from getter */
    public boolean getIsPageReady() {
        return this.isPageReady;
    }

    @Override // com.disney.id.android.bridge.BaseBridge
    public void setPageReady(boolean z) {
        this.isPageReady = z;
    }

    @Override // com.disney.id.android.bridge.BaseBridge
    public void getConfig(String jsonBody) {
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "JS <- Web // getConfig // " + jsonBody, null, null, 12, null);
        Gson gson = this.gson;
        BridgeMessage bridgeMessage = (BridgeMessage) (!(gson instanceof Gson) ? gson.fromJson(jsonBody, BridgeMessage.class) : GsonInstrumentation.fromJson(gson, jsonBody, BridgeMessage.class));
        Context context$IdentitySDK_release = getContext$IdentitySDK_release();
        TelemetryEventKey apiEventKey = this.listener.getApiEventKey();
        String conversationId = apiEventKey != null ? apiEventKey.getConversationId() : null;
        String str = getTelemetry$IdentitySDK_release().getSdkInstallId().get();
        String str2 = getSwid$IdentitySDK_release().get();
        IdentityOptions identityOptions = this.listener.getIdentityOptions();
        RegisteredDevice registeredDevice = getRegisteredDeviceHolder$IdentitySDK_release().get();
        BridgeConfig bridgeConfig = new BridgeConfig(context$IdentitySDK_release, conversationId, str, str2, identityOptions, registeredDevice != null ? registeredDevice.getDeviceId() : null);
        Gson gsonCreateStandardGson$default = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 3, null);
        BridgeMessage.executeCallback$default(bridgeMessage, this.javascriptExecutor, !(gsonCreateStandardGson$default instanceof Gson) ? gsonCreateStandardGson$default.toJson(bridgeConfig) : GsonInstrumentation.toJson(gsonCreateStandardGson$default, bridgeConfig), null, 4, null);
    }

    @Override // com.disney.id.android.bridge.BaseBridge
    public void getData(String jsonBody) {
        Object objFromJson;
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "JS <- Web // getData // " + jsonBody, null, null, 12, null);
        Object bridgeMessage = new BridgeMessage();
        try {
            Gson gson = this.gson;
            if (gson instanceof Gson) {
                objFromJson = GsonInstrumentation.fromJson(gson, jsonBody, BridgeMessage.class);
            } else {
                objFromJson = gson.fromJson(jsonBody, BridgeMessage.class);
            }
            Object obj = objFromJson;
            Intrinsics.checkNotNullExpressionValue(obj, "fromJson(...)");
            try {
                List<String> keys$IdentitySDK_release = ((BridgeMessage) obj).getKeys$IdentitySDK_release();
                if (keys$IdentitySDK_release == null) {
                    IdentityBridge identityBridge = this;
                    TelemetryEventKey apiEventKey = this.listener.getApiEventKey();
                    if (apiEventKey != null) {
                        getTelemetry$IdentitySDK_release().appendCodes(apiEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(getData(keys(null)))");
                    }
                    BridgeMessage.executeCallback$default((BridgeMessage) obj, this.javascriptExecutor, null, null, 6, null);
                    return;
                }
                List<String> listBuildResponse = buildResponse(keys$IdentitySDK_release);
                if (listBuildResponse.isEmpty()) {
                    BridgeMessage.executeCallback$default((BridgeMessage) obj, this.javascriptExecutor, null, BridgeError.NO_DATA.getDescription(), 2, null);
                } else {
                    BridgeMessage.executeCallback$default((BridgeMessage) obj, this.javascriptExecutor, CollectionsKt.joinToString$default(listBuildResponse, ",", "{", "}", 0, (CharSequence) null, (Function1) null, 56, (Object) null), null, 4, null);
                }
            } catch (Exception e) {
                e = e;
                bridgeMessage = obj;
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, String.valueOf(e.getMessage()), null, null, 12, null);
                if ((e instanceof JsonParseException) || (e instanceof IllegalStateException)) {
                    TelemetryEventKey apiEventKey2 = this.listener.getApiEventKey();
                    if (apiEventKey2 != null) {
                        getTelemetry$IdentitySDK_release().appendCodes(apiEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "error(" + e.getMessage() + ")");
                    }
                } else {
                    TelemetryEventKey apiEventKey3 = this.listener.getApiEventKey();
                    if (apiEventKey3 != null) {
                        getTelemetry$IdentitySDK_release().appendCodes(apiEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(" + e.getMessage() + ")");
                    }
                }
                BridgeMessage.executeCallback$default((BridgeMessage) bridgeMessage, this.javascriptExecutor, null, null, 6, null);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX WARN: Type inference failed for: r5v12, types: [com.disney.id.android.bridge.IdentityBridge$setData$1$type$1] */
    /* JADX WARN: Type inference failed for: r5v19, types: [com.disney.id.android.bridge.IdentityBridge$setData$1$type$2] */
    @Override // com.disney.id.android.bridge.BaseBridge
    public void setData(String jsonBody) {
        Object objFromJson;
        Set<String> setKeySet;
        JsonElement jsonElement;
        Object objFromJson2;
        Object objFromJson3;
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        Stumper.debug$default(getStumper$IdentitySDK_release(), TAG, "JS <- Web // setData // " + jsonBody, null, null, 12, null);
        Object bridgeMessage = new BridgeMessage();
        try {
            Gson gson = this.gson;
            if (gson instanceof Gson) {
                objFromJson = GsonInstrumentation.fromJson(gson, jsonBody, BridgeMessage.class);
            } else {
                objFromJson = gson.fromJson(jsonBody, BridgeMessage.class);
            }
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            try {
                JsonObject data = ((BridgeMessage) objFromJson).getData();
                boolean z = false;
                if (data != null && (setKeySet = data.keySet()) != null) {
                    for (String str : setKeySet) {
                        if (Intrinsics.areEqual(str, "sso_token")) {
                            Type type = new TypeToken<Map<String, ? extends String>>() { // from class: com.disney.id.android.bridge.IdentityBridge$setData$1$type$1
                            }.getType();
                            Gson gson2 = this.gson;
                            JsonObject data2 = ((BridgeMessage) objFromJson).getData();
                            jsonElement = data2 != null ? data2.get("sso_token") : null;
                            if (gson2 instanceof Gson) {
                                objFromJson2 = GsonInstrumentation.fromJson(gson2, jsonElement, type);
                            } else {
                                objFromJson2 = gson2.fromJson(jsonElement, type);
                            }
                            Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
                            if (!storeSSOTokenDataEntry((Map) objFromJson2)) {
                                z = true;
                            }
                        } else if (Intrinsics.areEqual(str, "sso_tokens")) {
                            Type type2 = new TypeToken<Map<String, ? extends String>>() { // from class: com.disney.id.android.bridge.IdentityBridge$setData$1$type$2
                            }.getType();
                            Gson gson3 = this.gson;
                            JsonObject data3 = ((BridgeMessage) objFromJson).getData();
                            jsonElement = data3 != null ? data3.get("sso_tokens") : null;
                            if (gson3 instanceof Gson) {
                                objFromJson3 = GsonInstrumentation.fromJson(gson3, jsonElement, type2);
                            } else {
                                objFromJson3 = gson3.fromJson(jsonElement, type2);
                            }
                            if (!setSSOTokensDataEntry((Map) objFromJson3)) {
                                z = true;
                            }
                        } else {
                            Intrinsics.checkNotNull(str);
                            JsonObject data4 = ((BridgeMessage) objFromJson).getData();
                            if (!storeDataEntry(str, data4 != null ? data4.get(str) : null)) {
                                z = true;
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
                Exception exc = e;
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, String.valueOf(exc.getMessage()), null, null, 12, null);
                if ((exc instanceof JsonParseException) || (exc instanceof IllegalStateException)) {
                    TelemetryEventKey apiEventKey = this.listener.getApiEventKey();
                    if (apiEventKey != null) {
                        getTelemetry$IdentitySDK_release().appendCodes(apiEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "error(" + exc.getMessage() + ")");
                    }
                    BridgeMessage.executeCallback$default((BridgeMessage) bridgeMessage, this.javascriptExecutor, null, BridgeError.JAVASCRIPT.getDescription(), 2, null);
                    return;
                }
                TelemetryEventKey apiEventKey2 = this.listener.getApiEventKey();
                if (apiEventKey2 != null) {
                    getTelemetry$IdentitySDK_release().appendCodes(apiEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(" + exc.getMessage() + ")");
                }
                BridgeMessage.executeCallback$default((BridgeMessage) bridgeMessage, this.javascriptExecutor, null, null, 6, null);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    @Override // com.disney.id.android.bridge.BaseBridge
    public void setCloseBehavior(boolean shouldShowClose, boolean shouldPreventBackButtonAction) {
        Stumper.debug$default(getStumper$IdentitySDK_release(), TAG, "JS <- Web // setCloseBehavior // shouldShowClose: " + shouldShowClose + ", shouldPreventBackButtonAction: " + shouldPreventBackButtonAction, null, null, 12, null);
        BuildersKt.launch$default(getDefaultScope$IdentitySDK_release(), (CoroutineContext) null, (CoroutineStart) null, new C01091(shouldShowClose, shouldPreventBackButtonAction, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.disney.id.android.bridge.IdentityBridge$setCloseBehavior$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: IdentityBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.bridge.IdentityBridge$setCloseBehavior$1", f = "IdentityBridge.kt", i = {}, l = {266}, m = "invokeSuspend", n = {}, s = {})
    static final class C01091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $shouldPreventBackButtonAction;
        final /* synthetic */ boolean $shouldShowClose;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01091(boolean z, boolean z2, Continuation<? super C01091> continuation) {
            super(2, continuation);
            this.$shouldShowClose = z;
            this.$shouldPreventBackButtonAction = z2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IdentityBridge.this.new C01091(this.$shouldShowClose, this.$shouldPreventBackButtonAction, continuation);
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
                if (IdentityBridge.this.listener.setCloseBehavior(this.$shouldShowClose, this.$shouldPreventBackButtonAction, (Continuation) this) == coroutine_suspended) {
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

    @Override // com.disney.id.android.bridge.BaseBridge
    public void logout() {
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "JS <- Web // logout", null, null, 12, null);
        getSession$IdentitySDK_release().logout(this.listener.getApiEventKey(), this.listener.getIdentityOptions());
    }

    @Override // com.disney.id.android.bridge.BaseBridge
    public void openUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "JS <- Web // openUrl // url // " + url, null, null, 12, null);
        BuildersKt.launch$default(getDefaultScope$IdentitySDK_release(), (CoroutineContext) null, (CoroutineStart) null, new C01071(url, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.disney.id.android.bridge.IdentityBridge$openUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: IdentityBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.bridge.IdentityBridge$openUrl$1", f = "IdentityBridge.kt", i = {}, l = {279}, m = "invokeSuspend", n = {}, s = {})
    static final class C01071 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01071(String str, Continuation<? super C01071> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IdentityBridge.this.new C01071(this.$url, continuation);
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
                if (IdentityBridge.this.listener.openUrl(this.$url, (Continuation) this) == coroutine_suspended) {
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

    @Override // com.disney.id.android.bridge.BaseBridge
    public void clearData(String jsonBody) {
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "JS <- Web // clearData // " + jsonBody, null, null, 12, null);
        Gson gson = this.gson;
        BridgeMessage bridgeMessage = (BridgeMessage) (!(gson instanceof Gson) ? gson.fromJson(jsonBody, BridgeMessage.class) : GsonInstrumentation.fromJson(gson, jsonBody, BridgeMessage.class));
        List<String> keys$IdentitySDK_release = bridgeMessage.getKeys$IdentitySDK_release();
        if (keys$IdentitySDK_release != null) {
            Iterator<T> it = keys$IdentitySDK_release.iterator();
            while (it.hasNext()) {
                getSecureStorage$IdentitySDK_release().remove((String) it.next(), this.listener.getApiEventKey());
            }
        }
        BridgeMessage.executeCallback$default(bridgeMessage, this.javascriptExecutor, null, null, 6, null);
    }

    @Override // com.disney.id.android.bridge.BaseBridge
    public void pageReady() {
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "JS <- Web // pageReady", null, null, 12, null);
        setPageReady(true);
        BuildersKt.launch$default(getDefaultScope$IdentitySDK_release(), (CoroutineContext) null, (CoroutineStart) null, new C01081(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.disney.id.android.bridge.IdentityBridge$pageReady$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: IdentityBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.bridge.IdentityBridge$pageReady$1", f = "IdentityBridge.kt", i = {}, l = {300}, m = "invokeSuspend", n = {}, s = {})
    static final class C01081 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C01081(Continuation<? super C01081> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IdentityBridge.this.new C01081(continuation);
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
                if (IdentityBridge.this.listener.pageReady((Continuation) this) == coroutine_suspended) {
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

    @Override // com.disney.id.android.bridge.BaseBridge
    public void close() {
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "JS <- Web // close", null, null, 12, null);
        setPageReady(false);
        this.listener.hideLoader();
        BuildersKt.launch$default(getDefaultScope$IdentitySDK_release(), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.disney.id.android.bridge.IdentityBridge$close$1, reason: invalid class name */
    /* JADX INFO: compiled from: IdentityBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.bridge.IdentityBridge$close$1", f = "IdentityBridge.kt", i = {}, l = {311}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IdentityBridge.this.new AnonymousClass1(continuation);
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
                if (IdentityBridge.this.listener.complete((Continuation) this) == coroutine_suspended) {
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

    @Override // com.disney.id.android.bridge.BaseBridge
    public void flowResult(String jsonBody) {
        BridgeResult bridgeResult;
        Object objFromJson;
        Intrinsics.checkNotNullParameter(jsonBody, "jsonBody");
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "JS <- Web // flowResult // " + jsonBody, null, null, 12, null);
        try {
            Gson gson = this.gson;
            if (gson instanceof Gson) {
                objFromJson = GsonInstrumentation.fromJson(gson, jsonBody, BridgeResult.class);
            } else {
                objFromJson = gson.fromJson(jsonBody, BridgeResult.class);
            }
            bridgeResult = (BridgeResult) objFromJson;
        } catch (Exception e) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("error", String.valueOf(e.getMessage()));
            Unit unit = Unit.INSTANCE;
            bridgeResult = new BridgeResult("error", BridgeResult.JSON_FAILURE, jsonObject);
        }
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "flow result: " + bridgeResult, null, null, 12, null);
        setFlowResult(bridgeResult.toFlowResult$IdentitySDK_release());
    }

    /* JADX INFO: renamed from: com.disney.id.android.bridge.IdentityBridge$setFlowResult$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: IdentityBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.bridge.IdentityBridge$setFlowResult$1", f = "IdentityBridge.kt", i = {}, l = {329}, m = "invokeSuspend", n = {}, s = {})
    static final class C01101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlowResult $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01101(FlowResult flowResult, Continuation<? super C01101> continuation) {
            super(2, continuation);
            this.$result = flowResult;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01101(this.$result, continuation);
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
                if (Identity.INSTANCE.setFlowResult$IdentitySDK_release(this.$result, (Continuation) this) == coroutine_suspended) {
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

    private final Job setFlowResult(FlowResult result) {
        return BuildersKt.launch$default(getDefaultScope$IdentitySDK_release(), (CoroutineContext) null, (CoroutineStart) null, new C01101(result, null), 3, (Object) null);
    }

    @Override // com.disney.id.android.bridge.BaseBridge
    public void showLoader(boolean visible) {
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "JS <- Web // showLoader // " + visible, null, null, 12, null);
        if (visible) {
            this.listener.showLoader();
        } else {
            this.listener.hideLoader();
        }
    }

    private final List<String> buildResponse(List<String> keys) {
        ArrayList arrayList = new ArrayList();
        for (String str : keys) {
            String str2 = null;
            if (Intrinsics.areEqual(str, "sso_tokens")) {
                String str3 = (String) getSharedStorage$IdentitySDK_release().get(str, String.class, this.listener.getApiEventKey());
                if (str3 != null) {
                    str2 = "\"" + str + "\":" + str3;
                }
            } else {
                String str4 = (String) getSecureStorage$IdentitySDK_release().getOptional(str, null, String.class, this.listener.getApiEventKey());
                if (str4 != null) {
                    str2 = "\"" + str + "\":" + str4;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    private final boolean storeSSOTokenDataEntry(Map<String, String> ssoTokenMap) {
        Map mutableMap = MapsKt.toMutableMap(getSSOTokens());
        for (Map.Entry<String, String> entry : ssoTokenMap.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            String str = value;
            if (str == null || str.length() == 0) {
                mutableMap.remove(key);
            } else {
                mutableMap.put(key, value);
            }
        }
        getSecureStorage$IdentitySDK_release().put("sso_tokens", MapsKt.toMap(mutableMap), Map.class, this.listener.getApiEventKey());
        return getSharedStorage$IdentitySDK_release().put("sso_tokens", MapsKt.toMap(mutableMap), Map.class, this.listener.getApiEventKey());
    }

    private final boolean setSSOTokensDataEntry(Map<String, String> ssoTokenMap) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (ssoTokenMap != null) {
            for (Map.Entry<String, String> entry : ssoTokenMap.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (value.length() > 0) {
                    linkedHashMap.put(key, value);
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            getSecureStorage$IdentitySDK_release().remove("sso_tokens", this.listener.getApiEventKey());
            BuildersKt.runBlocking$default((CoroutineContext) null, new AnonymousClass2(null), 1, (Object) null);
            return true;
        }
        getSecureStorage$IdentitySDK_release().put("sso_tokens", linkedHashMap, Map.class, this.listener.getApiEventKey());
        return getSharedStorage$IdentitySDK_release().put("sso_tokens", linkedHashMap, Map.class, this.listener.getApiEventKey());
    }

    /* JADX INFO: renamed from: com.disney.id.android.bridge.IdentityBridge$setSSOTokensDataEntry$2, reason: invalid class name */
    /* JADX INFO: compiled from: IdentityBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.bridge.IdentityBridge$setSSOTokensDataEntry$2", f = "IdentityBridge.kt", i = {}, l = {384}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IdentityBridge.this.new AnonymousClass2(continuation);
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
                if (IdentityBridge.this.getSharedStorage$IdentitySDK_release().remove("sso_tokens", IdentityBridge.this.listener.getApiEventKey(), (Continuation) this) == coroutine_suspended) {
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

    private final boolean storeDataEntry(String key, Object value) {
        String json;
        boolean zPut;
        String json2;
        Object objFromJson;
        String json3;
        String json4;
        String json5;
        Object objFromJson2;
        String json6;
        if (value != null) {
            try {
                if (Intrinsics.areEqual(key, IdentityBridgeKt.tokenKey(getIdentityConfig$IdentitySDK_release()))) {
                    Gson gson = this.gson;
                    if (gson instanceof Gson) {
                        json5 = GsonInstrumentation.toJson(gson, value);
                    } else {
                        json5 = gson.toJson(value);
                    }
                    if (gson instanceof Gson) {
                        objFromJson2 = GsonInstrumentation.fromJson(gson, json5, TokenResponse.class);
                    } else {
                        objFromJson2 = gson.fromJson(json5, TokenResponse.class);
                    }
                    LocalStorage secureStorage$IdentitySDK_release = getSecureStorage$IdentitySDK_release();
                    Gson gson2 = this.gson;
                    Token token$default = TokenResponse.toToken$default((TokenResponse) objFromJson2, 0L, 1, null);
                    if (gson2 instanceof Gson) {
                        json6 = GsonInstrumentation.toJson(gson2, token$default);
                    } else {
                        json6 = gson2.toJson(token$default);
                    }
                    zPut = secureStorage$IdentitySDK_release.put(key, json6, String.class, this.listener.getApiEventKey());
                } else if (Intrinsics.areEqual(key, IdentityBridgeKt.guestKey(getIdentityConfig$IdentitySDK_release()))) {
                    LocalStorage secureStorage$IdentitySDK_release2 = getSecureStorage$IdentitySDK_release();
                    Gson gson3 = this.gson;
                    if (gson3 instanceof Gson) {
                        json4 = GsonInstrumentation.toJson(gson3, value);
                    } else {
                        json4 = gson3.toJson(value);
                    }
                    zPut = secureStorage$IdentitySDK_release2.put(key, json4, String.class, this.listener.getApiEventKey());
                } else if (Intrinsics.areEqual(key, IdentityBridgeKt.registeredDeviceKey(getIdentityConfig$IdentitySDK_release()))) {
                    Gson gson4 = this.gson;
                    if (gson4 instanceof Gson) {
                        json2 = GsonInstrumentation.toJson(gson4, value);
                    } else {
                        json2 = gson4.toJson(value);
                    }
                    if (gson4 instanceof Gson) {
                        objFromJson = GsonInstrumentation.fromJson(gson4, json2, RegisteredDevice.class);
                    } else {
                        objFromJson = gson4.fromJson(json2, RegisteredDevice.class);
                    }
                    getRegisteredDeviceHolder$IdentitySDK_release().set((RegisteredDevice) objFromJson);
                    LocalStorage secureStorage$IdentitySDK_release3 = getSecureStorage$IdentitySDK_release();
                    Gson gson5 = this.gson;
                    if (gson5 instanceof Gson) {
                        json3 = GsonInstrumentation.toJson(gson5, value);
                    } else {
                        json3 = gson5.toJson(value);
                    }
                    zPut = secureStorage$IdentitySDK_release3.put(key, json3, String.class, this.listener.getApiEventKey());
                } else {
                    if (!Intrinsics.areEqual(key, "sso_tokens") && !Intrinsics.areEqual(key, "sso_token")) {
                        LocalStorage secureStorage$IdentitySDK_release4 = getSecureStorage$IdentitySDK_release();
                        Gson gson6 = this.gson;
                        if (gson6 instanceof Gson) {
                            json = GsonInstrumentation.toJson(gson6, value);
                        } else {
                            json = gson6.toJson(value);
                        }
                        zPut = secureStorage$IdentitySDK_release4.put(key, json, String.class, this.listener.getApiEventKey());
                    }
                    return false;
                }
                return zPut;
            } catch (Exception e) {
                TelemetryEventKey apiEventKey = this.listener.getApiEventKey();
                if (apiEventKey != null) {
                    getTelemetry$IdentitySDK_release().appendCodes(apiEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "error(" + e.getMessage() + ")");
                }
                getStumper$IdentitySDK_release().warn(TAG, "Bridge sent us a value that failed to save", LogCategory.BRIDGE, e);
                return false;
            }
        }
        TelemetryEventKey apiEventKey2 = this.listener.getApiEventKey();
        if (apiEventKey2 != null) {
            getTelemetry$IdentitySDK_release().appendCodes(apiEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(" + key + "(null))");
        }
        Stumper.warn$default(getStumper$IdentitySDK_release(), TAG, "Bridge sent us a null value for " + key + ". Dropping.", LogCategory.BRIDGE, null, 8, null);
        return false;
    }

    private final Map<String, String> getSSOTokens() {
        Map mapEmptyMap = (Map) getSharedStorage$IdentitySDK_release().get("sso_tokens", Map.class, this.listener.getApiEventKey());
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        return MapsKt.plus(mapEmptyMap, (Map) getSecureStorage$IdentitySDK_release().get("sso_tokens", MapsKt.emptyMap(), Map.class, this.listener.getApiEventKey()));
    }
}
