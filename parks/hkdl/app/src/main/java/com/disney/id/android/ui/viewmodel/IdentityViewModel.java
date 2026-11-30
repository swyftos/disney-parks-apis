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
import com.disney.hkdlprofile.analytics.AnalyticsConstants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.bridge.IdentityUiToSDKBridge;
import com.disney.id.android.bridge.JavascriptBridgeListener;
import com.disney.id.android.core.biometrics.IdentityBiometricSupport;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.migration.IdentityMigrationHandler;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.IdentityTelemetry;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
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
import ln0.c0;
import ln0.d0;
import ln0.h0;
import ln0.j0;
import ln0.k;
import ln0.s0;
import rn0.a;
import rn0.g;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 o2\u00020\u00012\u00020\u0002:\u0001oB7\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u0019J \u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\bH\u0096@¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\"\u0010\u0017J\u000f\u0010#\u001a\u00020\rH\u0016¢\u0006\u0004\b#\u0010$R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010+R\u001c\u0010\n\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010-R\u001c\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001f\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\r078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0:8\u0006¢\u0006\f\n\u0004\b\u000e\u0010;\u001a\u0004\b\u000e\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010A\u001a\u00020@8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR$\u0010E\u001a\u0004\u0018\u00010\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bE\u0010%\u001a\u0004\bF\u0010'\"\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010X\u001a\u00020W8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R(\u0010_\u001a\u00020^8\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0004\b_\u0010`\u0012\u0004\be\u0010\u0019\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR(\u0010f\u001a\u00020^8\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0004\bf\u0010`\u0012\u0004\bi\u0010\u0019\u001a\u0004\bg\u0010b\"\u0004\bh\u0010dR\u001a\u0010k\u001a\u00020j8\u0000X\u0081\u0004¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n¨\u0006p"}, d2 = {"Lcom/disney/id/android/ui/viewmodel/IdentityViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/id/android/bridge/JavascriptBridgeListener;", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "apiEventKey", "launchEventKey", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "identityOptions", "", "pageUrl", "ppuDataJSON", "<init>", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Ljava/lang/String;Ljava/lang/String;)V", "", "isLoading", "", "setLoading", "(Z)V", "Landroid/webkit/WebView;", "webView", "injectBridge", "(Landroid/webkit/WebView;)V", "pageReady", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showLoader", "()V", "hideLoader", "showClose", "preventBack", "setCloseBehavior", "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "url", "openUrl", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AnalyticsConstants.action.COMPLETE, "isBiometricsInitialized", "()Z", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "getApiEventKey", "()Lcom/disney/id/android/telemetry/TelemetryEventKey;", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "getIdentityOptions", "()Lcom/disney/id/android/core/configuration/IdentityOptions;", "Ljava/lang/String;", "getPpuDataJSON", "()Ljava/lang/String;", "Lln0/c0;", "Lcom/disney/id/android/ui/viewmodel/WebViewEvent;", "_webViewEventFlow", "Lln0/c0;", "Lln0/h0;", "webViewEventFlow", "Lln0/h0;", "getWebViewEventFlow", "()Lln0/h0;", "Lln0/d0;", "_isLoading", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "Lrn0/a;", "cancelLock", "Lrn0/a;", "Lkotlinx/coroutines/f2;", "launchTimeoutJob", "Lkotlinx/coroutines/f2;", "getLaunchTimeoutJob$IdentitySDK_release", "()Lkotlinx/coroutines/f2;", "pageReadyLaunchEventKey", "getPageReadyLaunchEventKey$IdentitySDK_release", "setPageReadyLaunchEventKey$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;)V", "Lcom/disney/id/android/core/logging/Stumper;", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "Lcom/disney/id/android/telemetry/Telemetry;", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "getTelemetry$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/Telemetry;", "setTelemetry$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/Telemetry;)V", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", IdentityBridge.REGISTERED_DEVICE, "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "getRegisteredDevice$IdentitySDK_release", "()Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "setRegisteredDevice$IdentitySDK_release", "(Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;)V", "Lcom/disney/id/android/storage/LocalStorage;", "unsecureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "getUnsecureStorage$IdentitySDK_release", "()Lcom/disney/id/android/storage/LocalStorage;", "setUnsecureStorage$IdentitySDK_release", "(Lcom/disney/id/android/storage/LocalStorage;)V", "getUnsecureStorage$IdentitySDK_release$annotations", "secureStorage", "getSecureStorage$IdentitySDK_release", "setSecureStorage$IdentitySDK_release", "getSecureStorage$IdentitySDK_release$annotations", "Landroid/webkit/WebViewClient;", "webViewClient", "Landroid/webkit/WebViewClient;", "getWebViewClient$IdentitySDK_release", "()Landroid/webkit/WebViewClient;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIdentityViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityViewModel.kt\ncom/disney/id/android/ui/viewmodel/IdentityViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 LocalStorage.kt\ncom/disney/id/android/storage/LocalStorageKt\n+ 4 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,198:1\n1#2:199\n91#3:200\n111#3:212\n111#3:213\n111#3:214\n116#4,11:201\n*S KotlinDebug\n*F\n+ 1 IdentityViewModel.kt\ncom/disney/id/android/ui/viewmodel/IdentityViewModel\n*L\n111#1:200\n184#1:212\n185#1:213\n186#1:214\n152#1:201,11\n*E\n"})
public final class IdentityViewModel extends r1 implements JavascriptBridgeListener {
    private static final long LAUNCH_TIMEOUT;
    private static final String PASSWORD = "password";
    private static final String TAG = "IdentityViewModel";
    private final d0<Boolean> _isLoading;
    private final c0<WebViewEvent> _webViewEventFlow;
    private final TelemetryEventKey apiEventKey;
    private final a cancelLock;
    private final IdentityOptions identityOptions;
    private final StateFlow<Boolean> isLoading;
    private final f2 launchTimeoutJob;
    private TelemetryEventKey pageReadyLaunchEventKey;
    private final String pageUrl;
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
    private final WebViewClient webViewClient;
    private final h0<WebViewEvent> webViewEventFlow;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.id.android.ui.viewmodel.IdentityViewModel$complete$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.ui.viewmodel.IdentityViewModel", f = "IdentityViewModel.kt", i = {}, l = {179}, m = AnalyticsConstants.action.COMPLETE, n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityViewModel.this.complete(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.ui.viewmodel.IdentityViewModel$pageReady$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.ui.viewmodel.IdentityViewModel", f = "IdentityViewModel.kt", i = {0, 0, 1, 1, 1}, l = {204, 153, 155}, m = "pageReady", n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-IdentityViewModel$pageReady$2"}, s = {"L$0", "I$0", "L$0", "I$0", "I$1"})
    static final class C02781 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C02781(Continuation<? super C02781> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityViewModel.this.pageReady(this);
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        LAUNCH_TIMEOUT = DurationKt.toDuration(60, DurationUnit.SECONDS);
    }

    public IdentityViewModel(TelemetryEventKey telemetryEventKey, TelemetryEventKey telemetryEventKey2, IdentityOptions identityOptions, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "pageUrl");
        this.apiEventKey = telemetryEventKey;
        this.identityOptions = identityOptions;
        this.pageUrl = str;
        this.ppuDataJSON = str2;
        c0<WebViewEvent> c0VarB = j0.b(0, 0, (kn0.a) null, 7, (Object) null);
        this._webViewEventFlow = c0VarB;
        this.webViewEventFlow = k.b(c0VarB);
        d0<Boolean> d0VarA = s0.a(Boolean.TRUE);
        this._isLoading = d0VarA;
        this.isLoading = k.c(d0VarA);
        this.cancelLock = g.b(false, 1, (Object) null);
        this.launchTimeoutJob = i.d(s1.a(this), (CoroutineContext) null, (r0) null, new IdentityViewModel$launchTimeoutJob$1(this, null), 3, (Object) null);
        this.pageReadyLaunchEventKey = telemetryEventKey2;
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
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, "url");
                super.onPageFinished(view, url);
                Stumper.d$default(this.this$0.getStumper$IdentitySDK_release(), this.TAG, "WVC // onPageFinished // " + url, null, null, 12, null);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favIcon) {
                Intrinsics.checkNotNullParameter(view, "view");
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
    public Object complete(Continuation<? super Unit> continuation) {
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
    public TelemetryEventKey getApiEventKey() {
        return this.apiEventKey;
    }

    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    public IdentityOptions getIdentityOptions() {
        return this.identityOptions;
    }

    /* JADX INFO: renamed from: getLaunchTimeoutJob$IdentitySDK_release, reason: from getter */
    public final f2 getLaunchTimeoutJob() {
        return this.launchTimeoutJob;
    }

    /* JADX INFO: renamed from: getPageReadyLaunchEventKey$IdentitySDK_release, reason: from getter */
    public final TelemetryEventKey getPageReadyLaunchEventKey() {
        return this.pageReadyLaunchEventKey;
    }

    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    public String getPpuDataJSON() {
        return this.ppuDataJSON;
    }

    public final RegisteredDeviceHolder getRegisteredDevice$IdentitySDK_release() {
        RegisteredDeviceHolder registeredDeviceHolder = this.registeredDevice;
        if (registeredDeviceHolder != null) {
            return registeredDeviceHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException(IdentityBridge.REGISTERED_DEVICE);
        return null;
    }

    public final LocalStorage getSecureStorage$IdentitySDK_release() {
        LocalStorage localStorage = this.secureStorage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("secureStorage");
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

    public final Telemetry getTelemetry$IdentitySDK_release() {
        Telemetry telemetry = this.telemetry;
        if (telemetry != null) {
            return telemetry;
        }
        Intrinsics.throwUninitializedPropertyAccessException("telemetry");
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

    /* JADX INFO: renamed from: getWebViewClient$IdentitySDK_release, reason: from getter */
    public final WebViewClient getWebViewClient() {
        return this.webViewClient;
    }

    public final h0<WebViewEvent> getWebViewEventFlow() {
        return this.webViewEventFlow;
    }

    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    public void hideLoader() {
        setLoading(false);
    }

    public final void injectBridge(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Injecting Identity Javascript Bridge", null, null, 12, null);
        getUnsecureStorage$IdentitySDK_release().put(IdentityTelemetry.BROWSER_AGENT_KEY, webView.getSettings().getUserAgentString(), String.class, getApiEventKey());
        webView.addJavascriptInterface(new IdentityUiToSDKBridge(webView, this), IdentityBridge.UI_TO_SDK_BRIDGE_NAME);
    }

    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    public boolean isBiometricsInitialized() {
        return (getSecureStorage$IdentitySDK_release().getOptional(IdentityBiometricSupport.LOGIN_VALUE, null, String.class, getApiEventKey()) != null) && ((getSecureStorage$IdentitySDK_release().getOptional("password", null, String.class, getApiEventKey()) != null) || (getSecureStorage$IdentitySDK_release().getOptional(IdentityMigrationHandler.LEGACY_PASSWORD_STAGING_KEY, null, String.class, getApiEventKey()) != null));
    }

    public final StateFlow<Boolean> isLoading() {
        return this.isLoading;
    }

    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    public Object openUrl(String str, Continuation<? super Unit> continuation) {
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
    /* JADX WARN: Type inference failed for: r4v5, types: [rn0.a] */
    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object pageReady(Continuation<? super Unit> continuation) {
        C02781 c02781;
        a aVar;
        int i;
        if (continuation instanceof C02781) {
            c02781 = (C02781) continuation;
            int i2 = c02781.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02781.label = i2 - Integer.MIN_VALUE;
            } else {
                c02781 = new C02781(continuation);
            }
        } else {
            c02781 = new C02781(continuation);
        }
        Object obj = c02781.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        a aVar2 = c02781.label;
        try {
            if (aVar2 == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar3 = this.cancelLock;
                c02781.L$0 = aVar3;
                c02781.I$0 = 0;
                c02781.label = 1;
                if (aVar3.i((Object) null, c02781) != coroutine_suspended) {
                    aVar = aVar3;
                    i = 0;
                }
                return coroutine_suspended;
            }
            if (aVar2 == 1) {
                int i3 = c02781.I$0;
                a aVar4 = (a) c02781.L$0;
                ResultKt.throwOnFailure(obj);
                i = i3;
                aVar = aVar4;
            } else if (aVar2 == 2) {
                a aVar5 = (a) c02781.L$0;
                ResultKt.throwOnFailure(obj);
                aVar2 = aVar5;
                Unit unit = Unit.INSTANCE;
                aVar2.k((Object) null);
                c0<WebViewEvent> c0Var = this._webViewEventFlow;
                WebViewEvent.PageReady pageReady = WebViewEvent.PageReady.INSTANCE;
                c02781.L$0 = null;
                c02781.label = 3;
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
            c02781.L$0 = aVar;
            c02781.I$0 = i;
            c02781.I$1 = 0;
            c02781.label = 2;
            aVar2 = aVar;
            if (i2.g(f2Var, c02781) != coroutine_suspended) {
                Unit unit2 = Unit.INSTANCE;
                aVar2.k((Object) null);
                c0<WebViewEvent> c0Var2 = this._webViewEventFlow;
                WebViewEvent.PageReady pageReady2 = WebViewEvent.PageReady.INSTANCE;
                c02781.L$0 = null;
                c02781.label = 3;
            }
            return coroutine_suspended;
        } catch (Throwable th) {
            aVar2.k((Object) null);
            throw th;
        }
    }

    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    public Object setCloseBehavior(boolean z, boolean z2, Continuation<? super Unit> continuation) {
        Object objEmit = this._webViewEventFlow.emit(new WebViewEvent.SetCloseBehavior(z, z2), continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    public final void setPageReadyLaunchEventKey$IdentitySDK_release(TelemetryEventKey telemetryEventKey) {
        this.pageReadyLaunchEventKey = telemetryEventKey;
    }

    public final void setRegisteredDevice$IdentitySDK_release(RegisteredDeviceHolder registeredDeviceHolder) {
        Intrinsics.checkNotNullParameter(registeredDeviceHolder, "<set-?>");
        this.registeredDevice = registeredDeviceHolder;
    }

    public final void setSecureStorage$IdentitySDK_release(LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.secureStorage = localStorage;
    }

    public final void setStumper$IdentitySDK_release(Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    public final void setTelemetry$IdentitySDK_release(Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(telemetry, "<set-?>");
        this.telemetry = telemetry;
    }

    public final void setUnsecureStorage$IdentitySDK_release(LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.unsecureStorage = localStorage;
    }

    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    public void showLoader() {
        setLoading(true);
    }
}
