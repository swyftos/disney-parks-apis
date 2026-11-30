package com.disney.id.android.ui.viewmodel;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.bridge.IdentityUiToSDKBridge;
import com.disney.id.android.bridge.JavascriptBridgeListener;
import com.disney.id.android.core.biometrics.IdentityBiometricSupport;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.migration.IdentityMigrationHandler;
import com.disney.id.android.core.utilities.GsonUtils;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.session.IdentitySession;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.IdentityTelemetry;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import gn0.a;
import gn0.g;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.c0;
import zm0.d0;
import zm0.h0;
import zm0.j0;
import zm0.k;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 s2\u00020\u00012\u00020\u0002:\u0001sB7\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u0019J \u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\bH\u0096@¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\"\u0010\u0017J\u0017\u0010$\u001a\u00020\r2\u0006\u0010#\u001a\u00020\rH\u0016¢\u0006\u0004\b$\u0010%R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010,R\u001c\u0010\n\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b-\u0010.R\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001f\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u000100038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\r088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0;8\u0006¢\u0006\f\n\u0004\b\u000e\u0010<\u001a\u0004\b\u000e\u0010=R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001a\u0010B\u001a\u00020A8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER$\u0010F\u001a\u0004\u0018\u00010\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bF\u0010&\u001a\u0004\bG\u0010(\"\u0004\bH\u0010IR\"\u0010K\u001a\u00020J8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010R\u001a\u00020Q8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010Y\u001a\u00020X8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R(\u0010`\u001a\u00020_8\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0004\b`\u0010a\u0012\u0004\bf\u0010\u0019\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR(\u0010g\u001a\u00020_8\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0004\bg\u0010a\u0012\u0004\bj\u0010\u0019\u001a\u0004\bh\u0010c\"\u0004\bi\u0010eR\u0014\u0010l\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u001a\u0010o\u001a\u00020n8\u0000X\u0081\u0004¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r¨\u0006t"}, d2 = {"Lcom/disney/id/android/ui/viewmodel/IdentityViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/id/android/bridge/JavascriptBridgeListener;", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "apiEventKey", "launchEventKey", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "identityOptions", "", "pageUrl", "ppuDataJSON", "<init>", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Ljava/lang/String;Ljava/lang/String;)V", "", "isLoading", "", "setLoading", "(Z)V", "Landroid/webkit/WebView;", "webView", "injectBridge", "(Landroid/webkit/WebView;)V", "pageReady", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showLoader", "()V", "hideLoader", "showClose", "preventBack", "setCloseBehavior", "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "url", "openUrl", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "complete", "ssoExchangeEnabled", "isBiometricsInitialized", "(Z)Z", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "getApiEventKey", "()Lcom/disney/id/android/telemetry/TelemetryEventKey;", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "getIdentityOptions", "()Lcom/disney/id/android/core/configuration/IdentityOptions;", "Ljava/lang/String;", "getPpuDataJSON", "()Ljava/lang/String;", "Lzm0/c0;", "Lcom/disney/id/android/ui/viewmodel/WebViewEvent;", "_webViewEventFlow", "Lzm0/c0;", "Lzm0/h0;", "webViewEventFlow", "Lzm0/h0;", "getWebViewEventFlow", "()Lzm0/h0;", "Lzm0/d0;", "_isLoading", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "Lgn0/a;", "cancelLock", "Lgn0/a;", "Lkotlinx/coroutines/f2;", "launchTimeoutJob", "Lkotlinx/coroutines/f2;", "getLaunchTimeoutJob$IdentitySDK_release", "()Lkotlinx/coroutines/f2;", "pageReadyLaunchEventKey", "getPageReadyLaunchEventKey$IdentitySDK_release", "setPageReadyLaunchEventKey$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;)V", "Lcom/disney/id/android/core/logging/Stumper;", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "Lcom/disney/id/android/telemetry/Telemetry;", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "getTelemetry$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/Telemetry;", "setTelemetry$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/Telemetry;)V", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", IdentityBridge.REGISTERED_DEVICE, "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "getRegisteredDevice$IdentitySDK_release", "()Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "setRegisteredDevice$IdentitySDK_release", "(Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;)V", "Lcom/disney/id/android/storage/LocalStorage;", "unsecureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "getUnsecureStorage$IdentitySDK_release", "()Lcom/disney/id/android/storage/LocalStorage;", "setUnsecureStorage$IdentitySDK_release", "(Lcom/disney/id/android/storage/LocalStorage;)V", "getUnsecureStorage$IdentitySDK_release$annotations", "secureStorage", "getSecureStorage$IdentitySDK_release", "setSecureStorage$IdentitySDK_release", "getSecureStorage$IdentitySDK_release$annotations", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "Landroid/webkit/WebViewClient;", "webViewClient", "Landroid/webkit/WebViewClient;", "getWebViewClient$IdentitySDK_release", "()Landroid/webkit/WebViewClient;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nIdentityViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityViewModel.kt\ncom/disney/id/android/ui/viewmodel/IdentityViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 LocalStorage.kt\ncom/disney/id/android/storage/LocalStorageKt\n+ 4 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,215:1\n1#2:216\n91#3:217\n111#3:229\n111#3:230\n111#3:231\n111#3:232\n116#4,11:218\n*S KotlinDebug\n*F\n+ 1 IdentityViewModel.kt\ncom/disney/id/android/ui/viewmodel/IdentityViewModel\n*L\n115#1:217\n189#1:229\n193#1:230\n194#1:231\n204#1:232\n156#1:218,11\n*E\n"})
public final class IdentityViewModel extends r1 implements JavascriptBridgeListener {
    private static final long LAUNCH_TIMEOUT;

    @NotNull
    private static final String PASSWORD = "password";

    @NotNull
    private static final String TAG = "IdentityViewModel";

    @NotNull
    private final d0<Boolean> _isLoading;

    @NotNull
    private final c0<WebViewEvent> _webViewEventFlow;

    @Nullable
    private final TelemetryEventKey apiEventKey;

    @NotNull
    private final a cancelLock;

    @NotNull
    private final Gson gson;

    @Nullable
    private final IdentityOptions identityOptions;

    @NotNull
    private final StateFlow<Boolean> isLoading;

    @NotNull
    private final f2 launchTimeoutJob;

    @Nullable
    private TelemetryEventKey pageReadyLaunchEventKey;

    @NotNull
    private final String pageUrl;

    @Nullable
    private final String ppuDataJSON;

    @Inject
    public RegisteredDeviceHolder registeredDevice;

    @Inject
    public LocalStorage secureStorage;

    @Inject
    public Stumper stumper;

    @Inject
    public Telemetry telemetry;

    @Inject
    public LocalStorage unsecureStorage;

    @SuppressLint({"SetJavaScriptEnabled"})
    @NotNull
    private final WebViewClient webViewClient;

    @NotNull
    private final h0<WebViewEvent> webViewEventFlow;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.id.android.ui.viewmodel.IdentityViewModel$complete$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.ui.viewmodel.IdentityViewModel", f = "IdentityViewModel.kt", i = {}, l = {183}, m = "complete", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityViewModel.this.complete(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.ui.viewmodel.IdentityViewModel$pageReady$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.ui.viewmodel.IdentityViewModel", f = "IdentityViewModel.kt", i = {0, 0, 1, 1, 1}, l = {221, 157, 159}, m = "pageReady", n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-IdentityViewModel$pageReady$2"}, s = {"L$0", "I$0", "L$0", "I$0", "I$1"})
    static final class C01601 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01601(Continuation<? super C01601> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityViewModel.this.pageReady(this);
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        LAUNCH_TIMEOUT = DurationKt.toDuration(60, DurationUnit.SECONDS);
    }

    public IdentityViewModel(@Nullable TelemetryEventKey telemetryEventKey, @Nullable TelemetryEventKey telemetryEventKey2, @Nullable IdentityOptions identityOptions, @NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "pageUrl");
        this.apiEventKey = telemetryEventKey;
        this.identityOptions = identityOptions;
        this.pageUrl = str;
        this.ppuDataJSON = str2;
        c0<WebViewEvent> c0VarB = j0.b(0, 0, (ym0.a) null, 7, (Object) null);
        this._webViewEventFlow = c0VarB;
        this.webViewEventFlow = k.b(c0VarB);
        d0<Boolean> d0VarA = s0.a(Boolean.TRUE);
        this._isLoading = d0VarA;
        this.isLoading = k.c(d0VarA);
        this.cancelLock = g.b(false, 1, (Object) null);
        this.launchTimeoutJob = i.d(s1.a(this), (CoroutineContext) null, (r0) null, new IdentityViewModel$launchTimeoutJob$1(this, null), 3, (Object) null);
        this.pageReadyLaunchEventKey = telemetryEventKey2;
        this.gson = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
        if (telemetryEventKey2 != null) {
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "url(" + str + ")", null, null, 54, null);
        } else {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "IdentityActivity launched without a tracking event active", null, null, 12, null);
        }
        this.webViewClient = new WebViewClient() { // from class: com.disney.id.android.ui.viewmodel.IdentityViewModel$webViewClient$1
            private final String TAG = "WebViewClient";

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                Intrinsics.checkNotNullParameter(view, TicketSalesAnalyticsConstants.TICKET_SALES_KEY_VIEW);
                Intrinsics.checkNotNullParameter(url, "url");
                super.onPageFinished(view, url);
                Stumper.d$default(this.this$0.getStumper$IdentitySDK_release(), this.TAG, "WVC // onPageFinished // " + url, null, null, 12, null);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favIcon) {
                Intrinsics.checkNotNullParameter(view, TicketSalesAnalyticsConstants.TICKET_SALES_KEY_VIEW);
                Intrinsics.checkNotNullParameter(url, "url");
                super.onPageStarted(view, url, favIcon);
                Stumper.d$default(this.this$0.getStumper$IdentitySDK_release(), this.TAG, "WVC // onPageStarted // " + url, null, null, 12, null);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                super.onReceivedError(view, request, error);
                Stumper.w$default(this.this$0.getStumper$IdentitySDK_release(), this.TAG, "WVC // onReceivedError // " + ((Object) (error != null ? error.getDescription() : null)), null, null, 12, null);
            }

            @Override // android.webkit.WebViewClient
            @SuppressLint({"WebViewClientOnReceivedSslError"})
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                super.onReceivedSslError(view, handler, error);
                Stumper.w$default(this.this$0.getStumper$IdentitySDK_release(), this.TAG, "WVC // onReceivedSslError", null, null, 12, null);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Stumper.d$default(this.this$0.getStumper$IdentitySDK_release(), this.TAG, "WVC // shouldOverrideUrlLoading // " + (request != null ? request.getUrl() : null), null, null, 12, null);
                return super.shouldOverrideUrlLoading(view, request);
            }
        };
    }

    @Named(DIModule.SECURE_STORAGE)
    public static /* synthetic */ void getSecureStorage$IdentitySDK_release$annotations() {
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static /* synthetic */ void getUnsecureStorage$IdentitySDK_release$annotations() {
    }

    private final void setLoading(boolean isLoading) {
        this._isLoading.setValue(Boolean.valueOf(isLoading));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    @Nullable
    public Object complete(@NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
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
            c0<WebViewEvent> c0Var = this._webViewEventFlow;
            WebViewEvent.Complete complete = WebViewEvent.Complete.INSTANCE;
            anonymousClass1.label = 1;
            if (c0Var.emit(complete, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        f2.a.b(this.launchTimeoutJob, (CancellationException) null, 1, (Object) null);
        return Unit.INSTANCE;
    }

    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    @Nullable
    public TelemetryEventKey getApiEventKey() {
        return this.apiEventKey;
    }

    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    @Nullable
    public IdentityOptions getIdentityOptions() {
        return this.identityOptions;
    }

    @NotNull
    /* JADX INFO: renamed from: getLaunchTimeoutJob$IdentitySDK_release, reason: from getter */
    public final f2 getLaunchTimeoutJob() {
        return this.launchTimeoutJob;
    }

    @Nullable
    /* JADX INFO: renamed from: getPageReadyLaunchEventKey$IdentitySDK_release, reason: from getter */
    public final TelemetryEventKey getPageReadyLaunchEventKey() {
        return this.pageReadyLaunchEventKey;
    }

    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    @Nullable
    public String getPpuDataJSON() {
        return this.ppuDataJSON;
    }

    @NotNull
    public final RegisteredDeviceHolder getRegisteredDevice$IdentitySDK_release() {
        RegisteredDeviceHolder registeredDeviceHolder = this.registeredDevice;
        if (registeredDeviceHolder != null) {
            return registeredDeviceHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException(IdentityBridge.REGISTERED_DEVICE);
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
    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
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
    public final LocalStorage getUnsecureStorage$IdentitySDK_release() {
        LocalStorage localStorage = this.unsecureStorage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("unsecureStorage");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: getWebViewClient$IdentitySDK_release, reason: from getter */
    public final WebViewClient getWebViewClient() {
        return this.webViewClient;
    }

    @NotNull
    public final h0<WebViewEvent> getWebViewEventFlow() {
        return this.webViewEventFlow;
    }

    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    public void hideLoader() {
        setLoading(false);
    }

    public final void injectBridge(@NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Injecting Identity Javascript Bridge", null, null, 12, null);
        getUnsecureStorage$IdentitySDK_release().put(IdentityTelemetry.BROWSER_AGENT_KEY, webView.getSettings().getUserAgentString(), String.class, getApiEventKey());
        webView.addJavascriptInterface(new IdentityUiToSDKBridge(webView, this), IdentityBridge.UI_TO_SDK_BRIDGE_NAME);
    }

    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    public boolean isBiometricsInitialized(boolean ssoExchangeEnabled) {
        Object obj;
        String str = null;
        String str2 = (String) getSecureStorage$IdentitySDK_release().getOptional(IdentityBiometricSupport.LOGIN_VALUE, null, String.class, getApiEventKey());
        if (str2 != null) {
            try {
                Result.Companion companion = Result.Companion;
                Gson gson = this.gson;
                obj = Result.constructor-impl((String) (gson == null ? gson.fromJson(str2, String.class) : GsonInstrumentation.fromJson(gson, str2, String.class)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            String str3 = (String) obj;
            if (str3 != null) {
                if (getSecureStorage$IdentitySDK_release().getOptional("password", null, String.class, getApiEventKey()) != null || getSecureStorage$IdentitySDK_release().getOptional(IdentityMigrationHandler.LEGACY_PASSWORD_STAGING_KEY, null, String.class, getApiEventKey()) != null) {
                    return true;
                }
                if (!ssoExchangeEnabled) {
                    return false;
                }
                Map map = (Map) getSecureStorage$IdentitySDK_release().getOptional(IdentitySession.KEY_SSO_TOKENS, null, Map.class, getApiEventKey());
                if (map != null) {
                    String lowerCase = str3.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    str = (String) map.get(lowerCase);
                }
                return str != null;
            }
        }
        return false;
    }

    @NotNull
    public final StateFlow<Boolean> isLoading() {
        return this.isLoading;
    }

    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    @Nullable
    public Object openUrl(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        Object objEmit = this._webViewEventFlow.emit(new WebViewEvent.OpenUrl(str), continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0089, code lost:
    
        if (r1.emit(r4, r2) == r3) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v5, types: [gn0.a] */
    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object pageReady(@NotNull Continuation<? super Unit> continuation) {
        C01601 c01601;
        a aVar;
        int i;
        if (continuation instanceof C01601) {
            c01601 = (C01601) continuation;
            int i2 = c01601.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01601.label = i2 - Integer.MIN_VALUE;
            } else {
                c01601 = new C01601(continuation);
            }
        } else {
            c01601 = new C01601(continuation);
        }
        Object obj = c01601.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        a aVar2 = c01601.label;
        try {
            if (aVar2 == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar3 = this.cancelLock;
                c01601.L$0 = aVar3;
                c01601.I$0 = 0;
                c01601.label = 1;
                if (aVar3.q((Object) null, c01601) != coroutine_suspended) {
                    aVar = aVar3;
                    i = 0;
                }
                return coroutine_suspended;
            }
            if (aVar2 == 1) {
                int i3 = c01601.I$0;
                a aVar4 = (a) c01601.L$0;
                ResultKt.throwOnFailure(obj);
                i = i3;
                aVar = aVar4;
            } else if (aVar2 == 2) {
                a aVar5 = (a) c01601.L$0;
                ResultKt.throwOnFailure(obj);
                aVar2 = aVar5;
                Unit unit = Unit.INSTANCE;
                aVar2.u((Object) null);
                c0<WebViewEvent> c0Var = this._webViewEventFlow;
                WebViewEvent.PageReady pageReady = WebViewEvent.PageReady.INSTANCE;
                c01601.L$0 = null;
                c01601.label = 3;
            } else {
                if (aVar2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            TelemetryEventKey telemetryEventKey = this.pageReadyLaunchEventKey;
            if (telemetryEventKey != null) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
                this.pageReadyLaunchEventKey = null;
            }
            return Unit.INSTANCE;
            f2 f2Var = this.launchTimeoutJob;
            c01601.L$0 = aVar;
            c01601.I$0 = i;
            c01601.I$1 = 0;
            c01601.label = 2;
            aVar2 = aVar;
            if (i2.g(f2Var, c01601) != coroutine_suspended) {
                Unit unit2 = Unit.INSTANCE;
                aVar2.u((Object) null);
                c0<WebViewEvent> c0Var2 = this._webViewEventFlow;
                WebViewEvent.PageReady pageReady2 = WebViewEvent.PageReady.INSTANCE;
                c01601.L$0 = null;
                c01601.label = 3;
            }
            return coroutine_suspended;
        } catch (Throwable th) {
            aVar2.u((Object) null);
            throw th;
        }
    }

    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    @Nullable
    public Object setCloseBehavior(boolean z, boolean z2, @NotNull Continuation<? super Unit> continuation) {
        Object objEmit = this._webViewEventFlow.emit(new WebViewEvent.SetCloseBehavior(z, z2), continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    public final void setPageReadyLaunchEventKey$IdentitySDK_release(@Nullable TelemetryEventKey telemetryEventKey) {
        this.pageReadyLaunchEventKey = telemetryEventKey;
    }

    public final void setRegisteredDevice$IdentitySDK_release(@NotNull RegisteredDeviceHolder registeredDeviceHolder) {
        Intrinsics.checkNotNullParameter(registeredDeviceHolder, "<set-?>");
        this.registeredDevice = registeredDeviceHolder;
    }

    public final void setSecureStorage$IdentitySDK_release(@NotNull LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.secureStorage = localStorage;
    }

    public final void setStumper$IdentitySDK_release(@NotNull Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    public final void setTelemetry$IdentitySDK_release(@NotNull Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(telemetry, "<set-?>");
        this.telemetry = telemetry;
    }

    public final void setUnsecureStorage$IdentitySDK_release(@NotNull LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.unsecureStorage = localStorage;
    }

    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    public void showLoader() {
        setLoading(true);
    }
}
