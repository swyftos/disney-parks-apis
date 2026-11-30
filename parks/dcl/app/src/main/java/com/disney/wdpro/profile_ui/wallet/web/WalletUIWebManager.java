package com.disney.wdpro.profile_ui.wallet.web;

import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.WebView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.utils.WebViewUtils;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.lightbox.LightBoxSessionManager;
import com.disney.wdpro.profile_ui.wallet.WalletWebAnalytics;
import com.disney.wdpro.profile_ui.wallet.model.WebError;
import com.disney.wdpro.profile_ui.wallet.rest.WalletIdApiClient;
import com.disney.wdpro.support.util.ParksWebViewLifecyclePluginListener;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import com.wdpr.ee.wallet.ui.plugins.SSOTokenUpdateNotifyPlugin;
import com.wdpr.ee.wallet.ui.plugins.WalletModalSendMessagePlugin;
import com.wdpr.ee.wallet.ui.plugins.WalletModalTriggerPlugin;
import com.wdpr.ee.wallet.ui.plugins.WalletTokenUpdateNotifyPlugin;
import java.io.IOException;
import java.net.HttpCookie;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: WalletUIWebManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B7\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u0006\u0010\"\u001a\u00020#J\u0012\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0012\u0010'\u001a\u00020#2\b\u0010(\u001a\u0004\u0018\u00010&H\u0016J\b\u0010)\u001a\u00020*H\u0002J\u000e\u0010+\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020.J \u0010/\u001a\u00020#2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020&H\u0016J\b\u00105\u001a\u00020#H\u0016J0\u00106\u001a\u00020#2\u0006\u00100\u001a\u0002012\u0006\u00107\u001a\u0002032\u0006\u00108\u001a\u0002032\u0006\u00109\u001a\u00020&2\u0006\u00104\u001a\u00020&H\u0016J\u0018\u0010:\u001a\u00020#2\u0006\u00100\u001a\u0002012\u0006\u00104\u001a\u00020&H\u0016J \u0010;\u001a\u00020#2\u0006\u00100\u001a\u0002012\u0006\u0010<\u001a\u0002032\u0006\u00104\u001a\u00020&H\u0016J \u0010=\u001a\u00020#2\u0006\u00100\u001a\u0002012\u0006\u0010>\u001a\u00020&2\u0006\u00104\u001a\u00020&H\u0016J0\u0010?\u001a\u00020#2\u0006\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010&2\u0014\u0010C\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020E\u0018\u00010DH\u0016J0\u0010F\u001a\u00020#2\u0006\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010&2\u0014\u0010C\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020E\u0018\u00010DH\u0016J\u0018\u0010G\u001a\u00020#2\u0006\u00100\u001a\u0002012\u0006\u00104\u001a\u00020&H\u0016J(\u0010H\u001a\u00020#2\u0006\u00100\u001a\u0002012\u0006\u0010I\u001a\u0002032\u0006\u00109\u001a\u00020&2\u0006\u00104\u001a\u00020&H\u0016J\u0010\u0010J\u001a\u00020#2\u0006\u0010K\u001a\u00020\u001cH\u0002J\u0006\u0010L\u001a\u00020#R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00148F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0017R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/web/WalletUIWebManager;", "Lcom/wdpr/ee/ra/rahybrid/plugin/pageEvents/PageEventsPlugin$PageEventsPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "context", "Landroid/content/Context;", "walletIdApiClient", "Lcom/disney/wdpro/profile_ui/wallet/rest/WalletIdApiClient;", "profileConfig", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "lightBoxSessionManager", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSessionManager;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "walletWebAnalytics", "Lcom/disney/wdpro/profile_ui/wallet/WalletWebAnalytics;", "(Landroid/content/Context;Lcom/disney/wdpro/profile_ui/wallet/rest/WalletIdApiClient;Lcom/disney/wdpro/profile_ui/ProfileConfiguration;Lcom/disney/wdpro/profile_ui/lightbox/LightBoxSessionManager;Lcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/wdpro/profile_ui/wallet/WalletWebAnalytics;)V", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "error", "Landroidx/lifecycle/LiveData;", "Lcom/disney/wdpro/profile_ui/wallet/web/WalletUIError;", "getError", "()Landroidx/lifecycle/LiveData;", "fragment", "Lcom/wdpr/ee/ra/rahybrid/ui/hybrid/HybridFragment;", "getFragment", "hybridCoordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "mError", "Landroidx/lifecycle/MutableLiveData;", "mFragment", "webViewLifecyclePluginListener", "Lcom/disney/wdpro/support/util/ParksWebViewLifecyclePluginListener;", "cleanCookies", "", "didReceiveClose", "commandParameters", "", "didReceiveError", "webErrorMessage", "getHybridWebConfig", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "initWebBridge", "loadWebView", "owner", "Landroidx/lifecycle/LifecycleOwner;", "onCancel", "webView", "Landroid/webkit/WebView;", "cancelType", "", "url", "onDisabled", "onError", AnalyticsConstants.WEB_FLOW_ERROR_TYPE, AnalyticsConstants.WEB_FLOW_ERROR_CODE, "description", "onFinish", "onLoading", "progressValue", "onReady", "jsonResponse", "onReceivedTrackActionData", "webAnalyticsPlugin", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "stateTitle", "contextDataMap", "", "", "onReceivedTrackStateData", "onStart", "onTimeout", "timeoutType", "setUpModal", "myHybridCoordinator", "validateWebView", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class WalletUIWebManager implements PageEventsPlugin.PageEventsPluginListener, WebViewLifecyclePluginListener, WebAnalyticsPluginListener {
    private AppCompatActivity activity;
    private final AnalyticsHelper analyticsHelper;
    private final Context context;
    private HybridCoordinator hybridCoordinator;
    private final LightBoxSessionManager lightBoxSessionManager;
    private final MutableLiveData<WalletUIError> mError;
    private final MutableLiveData<HybridFragment> mFragment;
    private final ProfileConfiguration profileConfig;
    private final WalletIdApiClient walletIdApiClient;
    private final WalletWebAnalytics walletWebAnalytics;
    private ParksWebViewLifecyclePluginListener webViewLifecyclePluginListener;

    @Inject
    public WalletUIWebManager(Context context, WalletIdApiClient walletIdApiClient, ProfileConfiguration profileConfig, LightBoxSessionManager lightBoxSessionManager, AnalyticsHelper analyticsHelper, WalletWebAnalytics walletWebAnalytics) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(walletIdApiClient, "walletIdApiClient");
        Intrinsics.checkNotNullParameter(profileConfig, "profileConfig");
        Intrinsics.checkNotNullParameter(lightBoxSessionManager, "lightBoxSessionManager");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(walletWebAnalytics, "walletWebAnalytics");
        this.context = context;
        this.walletIdApiClient = walletIdApiClient;
        this.profileConfig = profileConfig;
        this.lightBoxSessionManager = lightBoxSessionManager;
        this.analyticsHelper = analyticsHelper;
        this.walletWebAnalytics = walletWebAnalytics;
        this.mFragment = new MutableLiveData<>();
        this.mError = new MutableLiveData<>();
    }

    public final LiveData<HybridFragment> getFragment() {
        return this.mFragment;
    }

    public final LiveData<WalletUIError> getError() {
        return this.mError;
    }

    public final void initWebBridge(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        DLog.d("WalletID: web bridge initialization", new Object[0]);
        this.activity = activity;
        this.webViewLifecyclePluginListener = new ParksWebViewLifecyclePluginListener(activity, "", this);
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(this.context, getHybridWebConfig(), CollectionsKt.listOf((Object[]) new Class[]{SSOTokenUpdateNotifyPlugin.class, WalletTokenUpdateNotifyPlugin.class, WalletModalTriggerPlugin.class, WalletModalSendMessagePlugin.class}), CollectionsKt.emptyList());
        WebViewLifecyclePlugin webViewLifecyclePlugin = hybridCoordinatorMakeCoordinator.getWebViewLifecyclePlugin();
        ParksWebViewLifecyclePluginListener parksWebViewLifecyclePluginListener = this.webViewLifecyclePluginListener;
        HybridCoordinator hybridCoordinator = null;
        if (parksWebViewLifecyclePluginListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewLifecyclePluginListener");
            parksWebViewLifecyclePluginListener = null;
        }
        webViewLifecyclePlugin.setWebViewLifecyclePluginListener(parksWebViewLifecyclePluginListener);
        hybridCoordinatorMakeCoordinator.getPageEventsPlugin().setPageEventsPluginListener(this);
        hybridCoordinatorMakeCoordinator.getWebAnalyticsPlugin().setWebAnalyticsPluginListener(this);
        Intrinsics.checkNotNullExpressionValue(hybridCoordinatorMakeCoordinator, "makeCoordinator(\n       …Listener = this\n        }");
        this.hybridCoordinator = hybridCoordinatorMakeCoordinator;
        DLog.d("WalletID: web bridge initialized", new Object[0]);
        MutableLiveData<HybridFragment> mutableLiveData = this.mFragment;
        HybridCoordinator hybridCoordinator2 = this.hybridCoordinator;
        if (hybridCoordinator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hybridCoordinator");
        } else {
            hybridCoordinator = hybridCoordinator2;
        }
        mutableLiveData.postValue(hybridCoordinator.getHybridFragment());
    }

    public final void validateWebView() {
        if (WebViewUtils.INSTANCE.isWebViewSystemEnable()) {
            return;
        }
        DLog.d("WalletID: WebView is disabled, displaying SystemWebViewDisabledDialog", new Object[0]);
        ParksWebViewLifecyclePluginListener parksWebViewLifecyclePluginListener = this.webViewLifecyclePluginListener;
        if (parksWebViewLifecyclePluginListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewLifecyclePluginListener");
            parksWebViewLifecyclePluginListener = null;
        }
        parksWebViewLifecyclePluginListener.onDisabled();
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.wallet.web.WalletUIWebManager$loadWebView$1, reason: invalid class name */
    /* JADX INFO: compiled from: WalletUIWebManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.wallet.web.WalletUIWebManager$loadWebView$1", f = "WalletUIWebManager.kt", i = {0, 0}, l = {WebSocketProtocol.PAYLOAD_SHORT}, m = "invokeSuspend", n = {"accessToken", "walletToken"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WalletUIWebManager.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            HybridCoordinator hybridCoordinator = null;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DLog.d("WalletID: loading web page", new Object[0]);
                    objectRef = new Ref.ObjectRef();
                    Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    WalletUIWebManager$loadWebView$1$cookies$1 walletUIWebManager$loadWebView$1$cookies$1 = new WalletUIWebManager$loadWebView$1$cookies$1(objectRef3, WalletUIWebManager.this, objectRef, null);
                    this.L$0 = objectRef;
                    this.L$1 = objectRef3;
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(io2, walletUIWebManager$loadWebView$1$cookies$1, this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef2 = objectRef3;
                    obj = objWithContext;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    objectRef2 = (Ref.ObjectRef) this.L$1;
                    objectRef = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                List<HttpCookie> list = (List) obj;
                DLog.d("WalletID: setting cookies " + list, new Object[0]);
                HybridCoordinator hybridCoordinator2 = WalletUIWebManager.this.hybridCoordinator;
                if (hybridCoordinator2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hybridCoordinator");
                    hybridCoordinator2 = null;
                }
                hybridCoordinator2.getCookiePlugin().setCookies(list);
                DLog.d("WalletID: loading...", new Object[0]);
                HybridCoordinator hybridCoordinator3 = WalletUIWebManager.this.hybridCoordinator;
                if (hybridCoordinator3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hybridCoordinator");
                    hybridCoordinator3 = null;
                }
                hybridCoordinator3.load("wallet-ui", MapsKt.emptyMap());
                HybridCoordinator hybridCoordinator4 = WalletUIWebManager.this.hybridCoordinator;
                if (hybridCoordinator4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hybridCoordinator");
                    hybridCoordinator4 = null;
                }
                Plugin plugin = hybridCoordinator4.getPlugin("SSOTokenUpdateNotifyPlugin");
                SSOTokenUpdateNotifyPlugin sSOTokenUpdateNotifyPlugin = plugin instanceof SSOTokenUpdateNotifyPlugin ? (SSOTokenUpdateNotifyPlugin) plugin : null;
                if (sSOTokenUpdateNotifyPlugin != null) {
                    T t = objectRef.element;
                    if (t == 0) {
                        Intrinsics.throwUninitializedPropertyAccessException("accessToken");
                        str = null;
                    } else {
                        str = (String) t;
                    }
                    sSOTokenUpdateNotifyPlugin.tokenUpdateNotify(str);
                }
                HybridCoordinator hybridCoordinator5 = WalletUIWebManager.this.hybridCoordinator;
                if (hybridCoordinator5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hybridCoordinator");
                    hybridCoordinator5 = null;
                }
                Plugin plugin2 = hybridCoordinator5.getPlugin("WalletTokenUpdateNotifyPlugin");
                WalletTokenUpdateNotifyPlugin walletTokenUpdateNotifyPlugin = plugin2 instanceof WalletTokenUpdateNotifyPlugin ? (WalletTokenUpdateNotifyPlugin) plugin2 : null;
                if (walletTokenUpdateNotifyPlugin != null) {
                    walletTokenUpdateNotifyPlugin.walletTokenUpdateNotify((String) objectRef2.element);
                }
                WalletUIWebManager walletUIWebManager = WalletUIWebManager.this;
                HybridCoordinator hybridCoordinator6 = walletUIWebManager.hybridCoordinator;
                if (hybridCoordinator6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hybridCoordinator");
                } else {
                    hybridCoordinator = hybridCoordinator6;
                }
                walletUIWebManager.setUpModal(hybridCoordinator);
            } catch (IOException e) {
                DLog.d("WalletID: some network issue " + e.getMessage(), new Object[0]);
                WalletUIWebManager.this.walletWebAnalytics.logError(e.getMessage());
                WalletUIWebManager.this.mError.postValue(WalletUIError.AUTH_ERROR);
            } catch (Exception e2) {
                WalletUIWebManager.this.walletWebAnalytics.logError(e2.getMessage());
                if (e2.getCause() instanceof InterruptedException) {
                    DLog.d("WalledID: cancel singh in. " + e2, new Object[0]);
                    WalletUIWebManager.this.mError.postValue(WalletUIError.CANCEL_SIGNIN);
                } else {
                    DLog.d("WalledID: unknown error " + e2.getMessage(), new Object[0]);
                    WalletUIWebManager.this.mError.postValue(WalletUIError.UNKNOWN_ERROR);
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void loadWebView(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        LifecycleOwnerKt.getLifecycleScope(owner).launchWhenResumed(new AnonymousClass1(null));
    }

    public final void cleanCookies() {
        this.walletWebAnalytics.logDone();
        if (WebViewUtils.INSTANCE.isWebViewSystemEnable()) {
            CookieManager.getInstance().removeAllCookies(null);
        }
    }

    private final HybridWebConfig getHybridWebConfig() {
        HybridWebConfig hybridWebConfig = new HybridWebConfig();
        hybridWebConfig.setId("profile");
        EntryPointsConfig entryPointsConfig = new EntryPointsConfig();
        entryPointsConfig.setId("wallet-ui");
        entryPointsConfig.setStartUrl(this.profileConfig.getWalletIdConfig().getStartUrl());
        entryPointsConfig.setRequiresSSO(true);
        entryPointsConfig.setReloadStartUrlOnTokenUpdate(false);
        hybridWebConfig.setEntryPoints(CollectionsKt.listOf(entryPointsConfig));
        hybridWebConfig.setPlugins(CollectionsKt.listOf((Object[]) new PluginConfig[]{new PluginConfig("SSOTokenUpdateNotifyPlugin", MapsKt.emptyMap()), new PluginConfig("WalletTokenUpdateNotifyPlugin", MapsKt.emptyMap()), new PluginConfig("WalletModalSendMessagePlugin", MapsKt.emptyMap()), new PluginConfig("WalletModalTriggerPlugin", MapsKt.emptyMap())}));
        return hybridWebConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUpModal(HybridCoordinator myHybridCoordinator) {
        Plugin plugin = myHybridCoordinator.getPlugin("WalletModalTriggerPlugin");
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.wdpr.ee.wallet.ui.plugins.WalletModalTriggerPlugin");
        WalletModalTriggerPlugin walletModalTriggerPlugin = (WalletModalTriggerPlugin) plugin;
        AppCompatActivity appCompatActivity = this.activity;
        if (appCompatActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            appCompatActivity = null;
        }
        walletModalTriggerPlugin.activity = appCompatActivity;
        walletModalTriggerPlugin.mHybridCoordinator = myHybridCoordinator;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onStart(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        DLog.d("WalletID: onStart, url " + url, new Object[0]);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onLoading(WebView webView, int progressValue, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        DLog.d("WalletID: onLoading, progressValue " + progressValue + ", url " + url, new Object[0]);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onFinish(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        DLog.d("WalletID: onFinish, url " + url, new Object[0]);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onReady(WebView webView, String jsonResponse, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
        Intrinsics.checkNotNullParameter(url, "url");
        DLog.d("WalletID: onReady, jsonResponse " + jsonResponse + ", url " + url, new Object[0]);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onCancel(WebView webView, int cancelType, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        DLog.d("WalletID: onCancel, cancelType " + cancelType + ", url " + url, new Object[0]);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onError(WebView webView, int errorType, int errorCode, String description, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        DLog.d("WalletID: onError " + errorCode + " " + description, new Object[0]);
        this.mError.postValue(WalletUIError.WEBVIEW_ERROR);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onTimeout(WebView webView, int timeoutType, String description, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        DLog.d("WalletID: onTimeout, timeoutType " + timeoutType + ", description " + description + ", url " + url, new Object[0]);
        this.mError.postValue(WalletUIError.NETWORK_ERROR);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener
    public void onDisabled() {
        DLog.d("WalletID: onDisabled", new Object[0]);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin.PageEventsPluginListener
    public void didReceiveClose(String commandParameters) {
        DLog.d("WalletID: didReceiveClose, commandParameters: " + commandParameters, new Object[0]);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin.PageEventsPluginListener
    public void didReceiveError(String webErrorMessage) {
        DLog.d("WalletID: didReceiveError, commandParameters: " + webErrorMessage, new Object[0]);
        this.walletWebAnalytics.logError(webErrorMessage);
        WebError webError = (WebError) GsonInstrumentation.fromJson(new Gson(), webErrorMessage, WebError.class);
        if ((webErrorMessage != null && StringsKt.contains$default((CharSequence) webErrorMessage, (CharSequence) "auth_cookie_expired", false, 2, (Object) null) && this.lightBoxSessionManager.isLowTrust()) || (webErrorMessage != null && StringsKt.contains$default((CharSequence) webErrorMessage, (CharSequence) "wallet_token_expired", false, 2, (Object) null))) {
            String authCookieExpiredMessage = webError.getAuthCookieExpiredMessage();
            String walletTokenExpiredMessage = webError.getWalletTokenExpiredMessage();
            if ((authCookieExpiredMessage != null && authCookieExpiredMessage.length() != 0) || (walletTokenExpiredMessage != null && walletTokenExpiredMessage.length() != 0)) {
                this.mError.postValue(WalletUIError.AUTH_ERROR);
                return;
            } else {
                this.mError.postValue(WalletUIError.HIGHTRUST_EXPIRED);
                return;
            }
        }
        this.mError.postValue(WalletUIError.UNKNOWN_ERROR);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener
    public void onReceivedTrackStateData(WebAnalyticsPlugin webAnalyticsPlugin, String stateTitle, Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        this.walletWebAnalytics.logEvent(stateTitle, contextDataMap);
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener
    public void onReceivedTrackActionData(WebAnalyticsPlugin webAnalyticsPlugin, String stateTitle, Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        this.walletWebAnalytics.logEvent(stateTitle, contextDataMap);
    }
}
