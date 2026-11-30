package com.disney.wdpro.opp.dine.mvvm.web_dining_menu.presentation;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.opp.dine.mvvm.web_dining_menu.presentation.MobileOrderDiningMenuHybridActivity;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import java.util.Map;
import jy.b;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mv.k;
import pu.i;
import rx.h;
import u00.g;
import ux.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 E2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001FB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0015\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u0017\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010\u001cJ'\u0010\"\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\"\u0010#J'\u0010%\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b%\u0010\u001fJ7\u0010)\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b)\u0010*J/\u0010,\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\bH\u0016¢\u0006\u0004\b.\u0010\u0005R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R(\u0010?\u001a\b\u0012\u0004\u0012\u00020/0>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D¨\u0006G"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridActivity;", "Lux/j;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "getLayoutResourceId", "()I", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "", "stateTitle", "", "", "contextDataMap", "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "onReceivedTrackActionData", "Landroid/webkit/WebView;", "webView", "url", "onStart", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "progressValue", "onLoading", "(Landroid/webkit/WebView;ILjava/lang/String;)V", "onFinish", "jsonResponse", "onReady", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "cancelType", "onCancel", "errorType", "errorCode", "description", "onError", "(Landroid/webkit/WebView;IILjava/lang/String;Ljava/lang/String;)V", "timeoutType", "onTimeout", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "onDisabled", "Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/a;", "viewModel$delegate", "Lkotlin/Lazy;", "U1", "()Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/a;", "viewModel", "Landroid/widget/RelativeLayout;", "hybridLoaderContainer", "Landroid/widget/RelativeLayout;", "Landroidx/compose/ui/platform/ComposeView;", "composeViewError", "Landroidx/compose/ui/platform/ComposeView;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "Lpu/i;", "viewModelFactory", "Lpu/i;", "W1", "()Lpu/i;", "setViewModelFactory", "(Lpu/i;)V", "Companion", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderDiningMenuHybridActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderDiningMenuHybridActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridActivity\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$2\n*L\n1#1,197:1\n65#2,2:198\n50#2:200\n67#2:201\n40#2,3:202\n43#2:206\n40#3:205\n*S KotlinDebug\n*F\n+ 1 MobileOrderDiningMenuHybridActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridActivity\n*L\n70#1:198,2\n70#1:200\n70#1:201\n43#1:202,3\n43#1:206\n43#1:205\n*E\n"})
public final class MobileOrderDiningMenuHybridActivity extends j implements WebAnalyticsPluginListener, WebViewLifecyclePluginListener {
    private ComposeView composeViewError;
    private HybridCoordinator coordinator;
    private RelativeLayout hybridLoaderContainer;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = k.a(new Function0() { // from class: g00.a
        public final Object invoke() {
            return MobileOrderDiningMenuHybridActivity.Y1(this.a);
        }
    });
    public static final int $stable = 8;

    private final a U1() {
        return (a) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a Y1(MobileOrderDiningMenuHybridActivity mobileOrderDiningMenuHybridActivity) {
        mobileOrderDiningMenuHybridActivity.W1();
        return (a) v1.d(mobileOrderDiningMenuHybridActivity, (u1.c) null).a(a.class);
    }

    public final i<a> W1() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public int getLayoutResourceId() {
        return h.mobile_order_dining_menu_hybrid_activity;
    }

    public void onCancel(WebView webView, int cancelType, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        g.f(this.hybridLoaderContainer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ux.j
    protected void onCreate(Bundle savedInstanceState) {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.opp.dine.di.OppDineComponentProvider");
        ((b) application).a();
        throw null;
    }

    public void onDisabled() {
        g.f(this.hybridLoaderContainer);
    }

    public void onError(WebView webView, int errorType, int errorCode, String description, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        U1().E();
    }

    public void onFinish(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        g.f(this.hybridLoaderContainer);
    }

    public void onLoading(WebView webView, int progressValue, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        g.h(this.hybridLoaderContainer);
    }

    public void onReady(WebView webView, String jsonResponse, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
        Intrinsics.checkNotNullParameter(url, "url");
        g.f(this.hybridLoaderContainer);
    }

    public void onReceivedTrackActionData(WebAnalyticsPlugin webAnalyticsPlugin, String stateTitle, Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
    }

    public void onReceivedTrackStateData(WebAnalyticsPlugin webAnalyticsPlugin, String stateTitle, Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
    }

    public void onStart(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        ComposeView composeView = this.composeViewError;
        if (composeView != null) {
            g.f(composeView);
        }
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
            hybridCoordinator = null;
        }
        g.h(hybridCoordinator.getHybridFragment().getView());
    }

    public void onTimeout(WebView webView, int timeoutType, String description, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        g.f(this.hybridLoaderContainer);
    }
}
