package com.disney.wdpro.profile_ui.wallet.web;

import android.app.Activity;
import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.WebView;
import androidx.appcompat.app.d;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.commons.utils.b0;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.profile_ui.ui.activities.ResidencyVerificationHandler;
import com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment;
import com.disney.wdpro.profile_ui.wallet.WalletWebAnalytics;
import com.disney.wdpro.profile_ui.wallet.model.WebError;
import com.disney.wdpro.profile_ui.wallet.rest.WalletIdApiClient;
import com.disney.wdpro.support.util.x;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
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
import java.util.List;
import java.util.Map;
import java.util.Objects;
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
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BA\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0019¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0019¢\u0006\u0004\b&\u0010!J\u001f\u0010+\u001a\u00020\u00192\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J'\u0010/\u001a\u00020\u00192\u0006\u0010(\u001a\u00020'2\u0006\u0010.\u001a\u00020-2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020\u00192\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b1\u0010,J'\u00103\u001a\u00020\u00192\u0006\u0010(\u001a\u00020'2\u0006\u00102\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b3\u00104J'\u00106\u001a\u00020\u00192\u0006\u0010(\u001a\u00020'2\u0006\u00105\u001a\u00020-2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b6\u00100J7\u0010:\u001a\u00020\u00192\u0006\u0010(\u001a\u00020'2\u0006\u00107\u001a\u00020-2\u0006\u00108\u001a\u00020-2\u0006\u00109\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b:\u0010;J/\u0010=\u001a\u00020\u00192\u0006\u0010(\u001a\u00020'2\u0006\u0010<\u001a\u00020-2\u0006\u00109\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0019H\u0016¢\u0006\u0004\b?\u0010!J\u0019\u0010A\u001a\u00020\u00192\b\u0010@\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\bA\u0010BJ\u0019\u0010D\u001a\u00020\u00192\b\u0010C\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\bD\u0010BJ7\u0010K\u001a\u00020\u00192\u0006\u0010F\u001a\u00020E2\b\u0010G\u001a\u0004\u0018\u00010)2\u0014\u0010J\u001a\u0010\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020I\u0018\u00010HH\u0016¢\u0006\u0004\bK\u0010LJ7\u0010M\u001a\u00020\u00192\u0006\u0010F\u001a\u00020E2\b\u0010G\u001a\u0004\u0018\u00010)2\u0014\u0010J\u001a\u0010\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020I\u0018\u00010HH\u0016¢\u0006\u0004\bM\u0010LR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010NR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010OR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010PR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010QR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010RR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010SR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010TR\u0016\u0010U\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020X0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010\\\u001a\u00020[8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010^R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020_0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010ZR\u0017\u0010d\u001a\b\u0012\u0004\u0012\u00020X0a8F¢\u0006\u0006\u001a\u0004\bb\u0010cR\u0017\u0010f\u001a\b\u0012\u0004\u0012\u00020_0a8F¢\u0006\u0006\u001a\u0004\be\u0010c¨\u0006g"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/web/WalletUIWebManager;", "Lcom/wdpr/ee/ra/rahybrid/plugin/pageEvents/PageEventsPlugin$PageEventsPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/profile_ui/wallet/rest/WalletIdApiClient;", "walletIdApiClient", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfig", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "identityManager", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/profile_ui/wallet/WalletWebAnalytics;", "walletWebAnalytics", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/profile_ui/wallet/rest/WalletIdApiClient;Lcom/disney/wdpro/profile_ui/ProfileConfiguration;Lcom/disney/wdpro/profile_ui/identity/IdentityManager;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/profile_ui/wallet/WalletWebAnalytics;Lcom/disney/wdpro/commons/i18n/a;)V", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "getHybridWebConfig", "()Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "myHybridCoordinator", "", "setUpModal", "(Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;)V", "Landroidx/appcompat/app/d;", "activity", "initWebBridge", "(Landroidx/appcompat/app/d;)V", "validateWebView", "()V", "Landroidx/lifecycle/e0;", "owner", "loadWebView", "(Landroidx/lifecycle/e0;)V", "cleanCookies", "Landroid/webkit/WebView;", "webView", "", "url", "onStart", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "", "progressValue", "onLoading", "(Landroid/webkit/WebView;ILjava/lang/String;)V", "onFinish", "jsonResponse", "onReady", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "cancelType", "onCancel", "errorType", ResidencyVerificationHandler.ERROR_CODE, "description", "onError", "(Landroid/webkit/WebView;IILjava/lang/String;Ljava/lang/String;)V", "timeoutType", "onTimeout", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "onDisabled", "commandParameters", "didReceiveClose", "(Ljava/lang/String;)V", "webErrorMessage", "didReceiveError", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "stateTitle", "", "", "contextDataMap", "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "onReceivedTrackActionData", "Landroid/content/Context;", "Lcom/disney/wdpro/profile_ui/wallet/rest/WalletIdApiClient;", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/profile_ui/wallet/WalletWebAnalytics;", "Lcom/disney/wdpro/commons/i18n/a;", "hybridCoordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "Landroidx/lifecycle/r0;", "Lcom/wdpr/ee/ra/rahybrid/ui/hybrid/HybridFragment;", "mFragment", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/support/util/x;", "webViewLifecyclePluginListener", "Lcom/disney/wdpro/support/util/x;", "Landroidx/appcompat/app/d;", "Lcom/disney/wdpro/profile_ui/wallet/web/WalletUIError;", "mError", "Landroidx/lifecycle/m0;", "getFragment", "()Landroidx/lifecycle/m0;", "fragment", "getError", "error", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class WalletUIWebManager implements PageEventsPlugin.PageEventsPluginListener, WebViewLifecyclePluginListener, WebAnalyticsPluginListener {
    private d activity;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final Context context;

    @NotNull
    private final a disneyLocale;
    private HybridCoordinator hybridCoordinator;

    @NotNull
    private final IdentityManager identityManager;

    @NotNull
    private final r0<WalletUIError> mError;

    @NotNull
    private final r0<HybridFragment> mFragment;

    @NotNull
    private final ProfileConfiguration profileConfig;

    @NotNull
    private final WalletIdApiClient walletIdApiClient;

    @NotNull
    private final WalletWebAnalytics walletWebAnalytics;
    private x webViewLifecyclePluginListener;

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.wallet.web.WalletUIWebManager$loadWebView$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.wallet.web.WalletUIWebManager$loadWebView$1", f = "WalletUIWebManager.kt", i = {0, 0}, l = {128}, m = "invokeSuspend", n = {"accessToken", "walletToken"}, s = {"L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WalletUIWebManager.this.new AnonymousClass1(continuation);
        }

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
                    objectRef = new Ref.ObjectRef();
                    Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                    l0 l0VarB = g1.b();
                    WalletUIWebManager$loadWebView$1$cookies$1 walletUIWebManager$loadWebView$1$cookies$1 = new WalletUIWebManager$loadWebView$1$cookies$1(objectRef3, WalletUIWebManager.this, objectRef, null);
                    this.L$0 = objectRef;
                    this.L$1 = objectRef3;
                    this.label = 1;
                    Object objG = i.g(l0VarB, walletUIWebManager$loadWebView$1$cookies$1, this);
                    if (objG == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef2 = objectRef3;
                    obj = objG;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    objectRef2 = (Ref.ObjectRef) this.L$1;
                    objectRef = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                List list = (List) obj;
                Objects.toString(list);
                HybridCoordinator hybridCoordinator2 = WalletUIWebManager.this.hybridCoordinator;
                if (hybridCoordinator2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hybridCoordinator");
                    hybridCoordinator2 = null;
                }
                hybridCoordinator2.getCookiePlugin().setCookies(list);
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
                SSOTokenUpdateNotifyPlugin plugin = hybridCoordinator4.getPlugin("SSOTokenUpdateNotifyPlugin");
                SSOTokenUpdateNotifyPlugin sSOTokenUpdateNotifyPlugin = plugin instanceof SSOTokenUpdateNotifyPlugin ? plugin : null;
                if (sSOTokenUpdateNotifyPlugin != null) {
                    Object obj2 = objectRef.element;
                    if (obj2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("accessToken");
                        str = null;
                    } else {
                        str = (String) obj2;
                    }
                    sSOTokenUpdateNotifyPlugin.a(str);
                }
                HybridCoordinator hybridCoordinator5 = WalletUIWebManager.this.hybridCoordinator;
                if (hybridCoordinator5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hybridCoordinator");
                    hybridCoordinator5 = null;
                }
                WalletTokenUpdateNotifyPlugin plugin2 = hybridCoordinator5.getPlugin("WalletTokenUpdateNotifyPlugin");
                WalletTokenUpdateNotifyPlugin walletTokenUpdateNotifyPlugin = plugin2 instanceof WalletTokenUpdateNotifyPlugin ? plugin2 : null;
                if (walletTokenUpdateNotifyPlugin != null) {
                    walletTokenUpdateNotifyPlugin.a((String) objectRef2.element);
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
                e.getMessage();
                WalletUIWebManager.this.walletWebAnalytics.logError(e.getMessage());
                WalletUIWebManager.this.mError.postValue(WalletUIError.AUTH_ERROR);
            } catch (Exception e2) {
                WalletUIWebManager.this.walletWebAnalytics.logError(e2.getMessage());
                if (e2.getCause() instanceof InterruptedException) {
                    e2.toString();
                    WalletUIWebManager.this.mError.postValue(WalletUIError.CANCEL_SIGNIN);
                } else {
                    e2.getMessage();
                    WalletUIWebManager.this.mError.postValue(WalletUIError.UNKNOWN_ERROR);
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public WalletUIWebManager(@NotNull Context context, @NotNull WalletIdApiClient walletIdApiClient, @NotNull ProfileConfiguration profileConfiguration, @NotNull IdentityManager identityManager, @NotNull k kVar, @NotNull WalletWebAnalytics walletWebAnalytics, @NotNull a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(walletIdApiClient, "walletIdApiClient");
        Intrinsics.checkNotNullParameter(profileConfiguration, "profileConfig");
        Intrinsics.checkNotNullParameter(identityManager, "identityManager");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(walletWebAnalytics, "walletWebAnalytics");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        this.context = context;
        this.walletIdApiClient = walletIdApiClient;
        this.profileConfig = profileConfiguration;
        this.identityManager = identityManager;
        this.analyticsHelper = kVar;
        this.walletWebAnalytics = walletWebAnalytics;
        this.disneyLocale = aVar;
        this.mFragment = new r0<>();
        this.mError = new r0<>();
    }

    private final HybridWebConfig getHybridWebConfig() {
        HybridWebConfig hybridWebConfig = new HybridWebConfig();
        hybridWebConfig.setId(ProfileBaseFragment.PROFILE_ARG);
        EntryPointsConfig entryPointsConfig = new EntryPointsConfig();
        entryPointsConfig.setId("wallet-ui");
        entryPointsConfig.setStartUrl(this.profileConfig.getWalletIdConfig().getStartUrl());
        entryPointsConfig.setRequiresSSO(true);
        entryPointsConfig.setReloadStartUrlOnTokenUpdate(false);
        hybridWebConfig.setEntryPoints(CollectionsKt.listOf(entryPointsConfig));
        hybridWebConfig.setPlugins(CollectionsKt.listOf(new PluginConfig[]{new PluginConfig("SSOTokenUpdateNotifyPlugin", MapsKt.emptyMap()), new PluginConfig("WalletTokenUpdateNotifyPlugin", MapsKt.emptyMap()), new PluginConfig("WalletModalSendMessagePlugin", MapsKt.emptyMap()), new PluginConfig("WalletModalTriggerPlugin", MapsKt.emptyMap())}));
        return hybridWebConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUpModal(HybridCoordinator myHybridCoordinator) {
        WalletModalTriggerPlugin plugin = myHybridCoordinator.getPlugin("WalletModalTriggerPlugin");
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.wdpr.ee.wallet.ui.plugins.WalletModalTriggerPlugin");
        WalletModalTriggerPlugin walletModalTriggerPlugin = plugin;
        Activity activity = this.activity;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            activity = null;
        }
        walletModalTriggerPlugin.c = activity;
        walletModalTriggerPlugin.b = myHybridCoordinator;
    }

    public final void cleanCookies() {
        this.walletWebAnalytics.logDone();
        if (b0.INSTANCE.a()) {
            CookieManager.getInstance().removeAllCookies(null);
        }
    }

    public void didReceiveClose(@Nullable String commandParameters) {
    }

    public void didReceiveError(@Nullable String webErrorMessage) {
        this.walletWebAnalytics.logError(webErrorMessage);
        WebError webError = (WebError) GsonInstrumentation.fromJson(new Gson(), webErrorMessage, WebError.class);
        if (!(webErrorMessage != null && StringsKt.contains$default(webErrorMessage, WalletParams.AUTH_COOKIE_EXPIRED, false, 2, (Object) null) && this.identityManager.getTrustLevel().isNotHigh()) && (webErrorMessage == null || !StringsKt.contains$default(webErrorMessage, WalletParams.WALLET_TOKEN_EXPIRED, false, 2, (Object) null))) {
            this.mError.postValue(WalletUIError.UNKNOWN_ERROR);
            return;
        }
        String authCookieExpiredMessage = webError.getAuthCookieExpiredMessage();
        String walletTokenExpiredMessage = webError.getWalletTokenExpiredMessage();
        if ((authCookieExpiredMessage == null || authCookieExpiredMessage.length() == 0) && (walletTokenExpiredMessage == null || walletTokenExpiredMessage.length() == 0)) {
            this.mError.postValue(WalletUIError.HIGHTRUST_EXPIRED);
        } else {
            this.mError.postValue(WalletUIError.AUTH_ERROR);
        }
    }

    @NotNull
    public final m0<WalletUIError> getError() {
        return this.mError;
    }

    @NotNull
    public final m0<HybridFragment> getFragment() {
        return this.mFragment;
    }

    public final void initWebBridge(@NotNull d activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.webViewLifecyclePluginListener = new x(activity, "", this);
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(this.context, getHybridWebConfig(), CollectionsKt.listOf(new Class[]{SSOTokenUpdateNotifyPlugin.class, WalletTokenUpdateNotifyPlugin.class, WalletModalTriggerPlugin.class, WalletModalSendMessagePlugin.class}), CollectionsKt.emptyList());
        WebViewLifecyclePlugin webViewLifecyclePlugin = hybridCoordinatorMakeCoordinator.getWebViewLifecyclePlugin();
        WebViewLifecyclePluginListener webViewLifecyclePluginListener = this.webViewLifecyclePluginListener;
        if (webViewLifecyclePluginListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewLifecyclePluginListener");
            webViewLifecyclePluginListener = null;
        }
        webViewLifecyclePlugin.setWebViewLifecyclePluginListener(webViewLifecyclePluginListener);
        hybridCoordinatorMakeCoordinator.getPageEventsPlugin().setPageEventsPluginListener(this);
        hybridCoordinatorMakeCoordinator.getWebAnalyticsPlugin().setWebAnalyticsPluginListener(this);
        Intrinsics.checkNotNullExpressionValue(hybridCoordinatorMakeCoordinator, "also(...)");
        this.hybridCoordinator = hybridCoordinatorMakeCoordinator;
        this.mFragment.postValue(hybridCoordinatorMakeCoordinator.getHybridFragment());
    }

    public final void loadWebView(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        f0.a(owner).c(new AnonymousClass1(null));
    }

    public void onCancel(@NotNull WebView webView, int cancelType, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    public void onDisabled() {
    }

    public void onError(@NotNull WebView webView, int errorType, int errorCode, @NotNull String description, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        this.mError.postValue(WalletUIError.WEBVIEW_ERROR);
    }

    public void onFinish(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    public void onLoading(@NotNull WebView webView, int progressValue, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    public void onReady(@NotNull WebView webView, @NotNull String jsonResponse, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    public void onReceivedTrackActionData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String stateTitle, @Nullable Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        this.walletWebAnalytics.logEvent(stateTitle, contextDataMap);
    }

    public void onReceivedTrackStateData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String stateTitle, @Nullable Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        this.walletWebAnalytics.logEvent(stateTitle, contextDataMap);
    }

    public void onStart(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    public void onTimeout(@NotNull WebView webView, int timeoutType, @NotNull String description, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        this.mError.postValue(WalletUIError.NETWORK_ERROR);
    }

    public final void validateWebView() {
        if (b0.INSTANCE.a()) {
            return;
        }
        x xVar = this.webViewLifecyclePluginListener;
        if (xVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewLifecyclePluginListener");
            xVar = null;
        }
        xVar.onDisabled();
    }
}
