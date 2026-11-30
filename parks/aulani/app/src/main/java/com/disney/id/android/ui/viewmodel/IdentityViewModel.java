package com.disney.id.android.ui.viewmodel;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.bridge.IdentityUiToSDKBridge;
import com.disney.id.android.bridge.JavascriptBridgeListener;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.logging.Stumper;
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
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: IdentityViewModel.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 V2\u00020\u00012\u00020\u0002:\u0001VB-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010A\u001a\u00020B2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\u000e\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020EJ\u000e\u0010J\u001a\u00020BH\u0096@¢\u0006\u0002\u0010KJ\b\u0010L\u001a\u00020BH\u0016J\b\u0010M\u001a\u00020BH\u0016J\u001e\u0010N\u001a\u00020B2\u0006\u0010O\u001a\u00020\u00192\u0006\u0010P\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010QJ\u0016\u0010R\u001a\u00020B2\u0006\u0010S\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010TJ\u000e\u0010U\u001a\u00020BH\u0096@¢\u0006\u0002\u0010KR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\u00020 X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010&R\u001e\u0010'\u001a\u00020(8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001e\u0010-\u001a\u00020.8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001e\u00103\u001a\u0002048\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u00109\u001a\u00020:8\u0000@\u0000X\u0081.¢\u0006\u0014\n\u0000\u0012\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0016\u0010F\u001a\u00020G8\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010I¨\u0006W"}, d2 = {"Lcom/disney/id/android/ui/viewmodel/IdentityViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/disney/id/android/bridge/JavascriptBridgeListener;", "apiEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "launchEventKey", "identityOptions", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "pageUrl", "", "<init>", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;Ljava/lang/String;)V", "getApiEventKey", "()Lcom/disney/id/android/telemetry/TelemetryEventKey;", "getIdentityOptions", "()Lcom/disney/id/android/core/configuration/IdentityOptions;", "_webViewEventFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/disney/id/android/ui/viewmodel/WebViewEvent;", "webViewEventFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "getWebViewEventFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", "_isLoading", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isLoading", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "cancelLock", "Lkotlinx/coroutines/sync/Mutex;", "launchTimeoutJob", "Lkotlinx/coroutines/Job;", "getLaunchTimeoutJob$IdentitySDK_release", "()Lkotlinx/coroutines/Job;", "pageReadyLaunchEventKey", "getPageReadyLaunchEventKey$IdentitySDK_release", "setPageReadyLaunchEventKey$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;)V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "getTelemetry$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/Telemetry;", "setTelemetry$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/Telemetry;)V", "registeredDevice", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "getRegisteredDevice$IdentitySDK_release", "()Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "setRegisteredDevice$IdentitySDK_release", "(Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;)V", "unsecureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "getUnsecureStorage$IdentitySDK_release$annotations", "()V", "getUnsecureStorage$IdentitySDK_release", "()Lcom/disney/id/android/storage/LocalStorage;", "setUnsecureStorage$IdentitySDK_release", "(Lcom/disney/id/android/storage/LocalStorage;)V", "setLoading", "", "injectBridge", "webView", "Landroid/webkit/WebView;", "webViewClient", "Landroid/webkit/WebViewClient;", "getWebViewClient$IdentitySDK_release", "()Landroid/webkit/WebViewClient;", "pageReady", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showLoader", "hideLoader", "setCloseBehavior", "showClose", "preventBack", "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openUrl", "url", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "complete", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class IdentityViewModel extends ViewModel implements JavascriptBridgeListener {
    private static final long LAUNCH_TIMEOUT;
    private static final String TAG = "IdentityViewModel";
    private final MutableStateFlow<Boolean> _isLoading;
    private final MutableSharedFlow<WebViewEvent> _webViewEventFlow;
    private final TelemetryEventKey apiEventKey;
    private final Mutex cancelLock;
    private final IdentityOptions identityOptions;
    private final StateFlow<Boolean> isLoading;
    private final Job launchTimeoutJob;
    private TelemetryEventKey pageReadyLaunchEventKey;
    private final String pageUrl;

    @Inject
    public RegisteredDeviceHolder registeredDevice;

    @Inject
    public Stumper stumper;

    @Inject
    public Telemetry telemetry;

    @Inject
    public LocalStorage unsecureStorage;
    private final WebViewClient webViewClient;
    private final SharedFlow<WebViewEvent> webViewEventFlow;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.id.android.ui.viewmodel.IdentityViewModel$complete$1, reason: invalid class name */
    /* JADX INFO: compiled from: IdentityViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.ui.viewmodel.IdentityViewModel", f = "IdentityViewModel.kt", i = {}, l = {171}, m = "complete", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityViewModel.this.complete((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.ui.viewmodel.IdentityViewModel$pageReady$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: IdentityViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.ui.viewmodel.IdentityViewModel", f = "IdentityViewModel.kt", i = {0, 0, 1, 1, 1}, l = {188, 145, 147}, m = "pageReady", n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-IdentityViewModel$pageReady$2"}, s = {"L$0", "I$0", "L$0", "I$0", "I$1"})
    static final class C01291 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01291(Continuation<? super C01291> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityViewModel.this.pageReady((Continuation) this);
        }
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static /* synthetic */ void getUnsecureStorage$IdentitySDK_release$annotations() {
    }

    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    public TelemetryEventKey getApiEventKey() {
        return this.apiEventKey;
    }

    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    public IdentityOptions getIdentityOptions() {
        return this.identityOptions;
    }

    public IdentityViewModel(TelemetryEventKey telemetryEventKey, TelemetryEventKey telemetryEventKey2, IdentityOptions identityOptions, String str) {
        Intrinsics.checkNotNullParameter(str, "pageUrl");
        this.apiEventKey = telemetryEventKey;
        this.identityOptions = identityOptions;
        this.pageUrl = str;
        MutableSharedFlow<WebViewEvent> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, (BufferOverflow) null, 7, (Object) null);
        this._webViewEventFlow = mutableSharedFlowMutableSharedFlow$default;
        this.webViewEventFlow = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(true);
        this._isLoading = MutableStateFlow;
        this.isLoading = FlowKt.asStateFlow(MutableStateFlow);
        this.cancelLock = MutexKt.Mutex$default(false, 1, (Object) null);
        this.launchTimeoutJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new IdentityViewModel$launchTimeoutJob$1(this, null), 3, (Object) null);
        this.pageReadyLaunchEventKey = telemetryEventKey2;
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
        if (telemetryEventKey2 != null) {
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "url(" + str + ")", 6, null);
        } else {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "IdentityActivity launched without a tracking event active", null, null, 12, null);
        }
        this.webViewClient = new WebViewClient() { // from class: com.disney.id.android.ui.viewmodel.IdentityViewModel$webViewClient$1
            private final String TAG = "WebViewClient";

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                super.onReceivedError(view, request, error);
                Stumper.w$default(this.this$0.getStumper$IdentitySDK_release(), this.TAG, "WVC // onReceivedError // " + ((Object) (error != null ? error.getDescription() : null)), null, null, 12, null);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                super.onReceivedSslError(view, handler, error);
                Stumper.w$default(this.this$0.getStumper$IdentitySDK_release(), this.TAG, "WVC // onReceivedSslError", null, null, 12, null);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favIcon) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, "url");
                super.onPageStarted(view, url, favIcon);
                Stumper.d$default(this.this$0.getStumper$IdentitySDK_release(), this.TAG, "WVC // onPageStarted // " + url, null, null, 12, null);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url, "url");
                super.onPageFinished(view, url);
                Stumper.d$default(this.this$0.getStumper$IdentitySDK_release(), this.TAG, "WVC // onPageFinished // " + url, null, null, 12, null);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Stumper.d$default(this.this$0.getStumper$IdentitySDK_release(), this.TAG, "WVC // shouldOverrideUrlLoading // " + (request != null ? request.getUrl() : null), null, null, 12, null);
                return super.shouldOverrideUrlLoading(view, request);
            }
        };
    }

    public final SharedFlow<WebViewEvent> getWebViewEventFlow() {
        return this.webViewEventFlow;
    }

    public final StateFlow<Boolean> isLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: getLaunchTimeoutJob$IdentitySDK_release, reason: from getter */
    public final Job getLaunchTimeoutJob() {
        return this.launchTimeoutJob;
    }

    /* JADX INFO: renamed from: getPageReadyLaunchEventKey$IdentitySDK_release, reason: from getter */
    public final TelemetryEventKey getPageReadyLaunchEventKey() {
        return this.pageReadyLaunchEventKey;
    }

    public final void setPageReadyLaunchEventKey$IdentitySDK_release(TelemetryEventKey telemetryEventKey) {
        this.pageReadyLaunchEventKey = telemetryEventKey;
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

    public final RegisteredDeviceHolder getRegisteredDevice$IdentitySDK_release() {
        RegisteredDeviceHolder registeredDeviceHolder = this.registeredDevice;
        if (registeredDeviceHolder != null) {
            return registeredDeviceHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("registeredDevice");
        return null;
    }

    public final void setRegisteredDevice$IdentitySDK_release(RegisteredDeviceHolder registeredDeviceHolder) {
        Intrinsics.checkNotNullParameter(registeredDeviceHolder, "<set-?>");
        this.registeredDevice = registeredDeviceHolder;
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

    static {
        Duration.Companion companion = Duration.Companion;
        LAUNCH_TIMEOUT = DurationKt.toDuration(60, DurationUnit.SECONDS);
    }

    private final void setLoading(boolean isLoading) {
        this._isLoading.setValue(Boolean.valueOf(isLoading));
    }

    public final void injectBridge(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Stumper.i$default(getStumper$IdentitySDK_release(), TAG, "Injecting Identity Javascript Bridge", null, null, 12, null);
        getUnsecureStorage$IdentitySDK_release().put(IdentityTelemetry.BROWSER_AGENT_KEY, webView.getSettings().getUserAgentString(), String.class, getApiEventKey());
        webView.addJavascriptInterface(new IdentityUiToSDKBridge(webView, this), IdentityBridge.UI_TO_SDK_BRIDGE_NAME);
    }

    /* JADX INFO: renamed from: getWebViewClient$IdentitySDK_release, reason: from getter */
    public final WebViewClient getWebViewClient() {
        return this.webViewClient;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008e, code lost:
    
        if (r1.emit(r4, r2) == r3) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v5, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object pageReady(Continuation<? super Unit> continuation) {
        C01291 c01291;
        Mutex mutex;
        int i;
        if (continuation instanceof C01291) {
            c01291 = (C01291) continuation;
            if ((c01291.label & Integer.MIN_VALUE) != 0) {
                c01291.label -= Integer.MIN_VALUE;
            } else {
                c01291 = new C01291(continuation);
            }
        } else {
            c01291 = new C01291(continuation);
        }
        Object obj = c01291.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Mutex mutex2 = c01291.label;
        try {
            if (mutex2 == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex3 = this.cancelLock;
                c01291.L$0 = mutex3;
                c01291.I$0 = 0;
                c01291.label = 1;
                if (mutex3.lock((Object) null, c01291) != coroutine_suspended) {
                    mutex = mutex3;
                    i = 0;
                }
                return coroutine_suspended;
            }
            if (mutex2 == 1) {
                int i2 = c01291.I$0;
                Mutex mutex4 = (Mutex) c01291.L$0;
                ResultKt.throwOnFailure(obj);
                i = i2;
                mutex = mutex4;
            } else if (mutex2 == 2) {
                int i3 = c01291.I$1;
                int i4 = c01291.I$0;
                Mutex mutex5 = (Mutex) c01291.L$0;
                ResultKt.throwOnFailure(obj);
                mutex2 = mutex5;
                Unit unit = Unit.INSTANCE;
                mutex2.unlock((Object) null);
                MutableSharedFlow<WebViewEvent> mutableSharedFlow = this._webViewEventFlow;
                WebViewEvent.PageReady pageReady = WebViewEvent.PageReady.INSTANCE;
                c01291.L$0 = null;
                c01291.label = 3;
            } else {
                if (mutex2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            TelemetryEventKey telemetryEventKey = this.pageReadyLaunchEventKey;
            if (telemetryEventKey != null) {
                Telemetry.finishEvent$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, 30, null);
                this.pageReadyLaunchEventKey = null;
            }
            return Unit.INSTANCE;
            Job job = this.launchTimeoutJob;
            c01291.L$0 = mutex;
            c01291.I$0 = i;
            c01291.I$1 = 0;
            c01291.label = 2;
            mutex2 = mutex;
            if (JobKt.cancelAndJoin(job, c01291) != coroutine_suspended) {
                Unit unit2 = Unit.INSTANCE;
                mutex2.unlock((Object) null);
                MutableSharedFlow<WebViewEvent> mutableSharedFlow2 = this._webViewEventFlow;
                WebViewEvent.PageReady pageReady2 = WebViewEvent.PageReady.INSTANCE;
                c01291.L$0 = null;
                c01291.label = 3;
            }
            return coroutine_suspended;
        } catch (Throwable th) {
            mutex2.unlock((Object) null);
            throw th;
        }
    }

    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    public void showLoader() {
        setLoading(true);
    }

    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    public void hideLoader() {
        setLoading(false);
    }

    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    public Object setCloseBehavior(boolean z, boolean z2, Continuation<? super Unit> continuation) {
        Object objEmit = this._webViewEventFlow.emit(new WebViewEvent.SetCloseBehavior(z, z2), continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    public Object openUrl(String str, Continuation<? super Unit> continuation) {
        Object objEmit = this._webViewEventFlow.emit(new WebViewEvent.OpenUrl(str), continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.disney.id.android.bridge.JavascriptBridgeListener
    public Object complete(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableSharedFlow<WebViewEvent> mutableSharedFlow = this._webViewEventFlow;
            WebViewEvent.Complete complete = WebViewEvent.Complete.INSTANCE;
            anonymousClass1.label = 1;
            if (mutableSharedFlow.emit(complete, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Job.DefaultImpls.cancel$default(this.launchTimeoutJob, (CancellationException) null, 1, (Object) null);
        return Unit.INSTANCE;
    }
}
