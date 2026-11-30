package com.disney.wdpro.commerce_hybrid_ui.annual_passes.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import bp.b0;
import bp.m;
import com.disney.wdpro.commerce_hybrid_ui.annual_passes.activities.APHybridActivity;
import com.disney.wdpro.commerce_hybrid_ui.annual_passes.plugins.PassSalesNavigationPlugin;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.squareup.otto.Subscribe;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import java.util.Map;
import javax.inject.Inject;
import k70.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import v80.x;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u0096\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\u00052\u00020\b2\u00020\t:\u0002\u0097\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000bJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000bJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000bJ\u000f\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000bJ\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u000bJ\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u000bJ\u0019\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014¢\u0006\u0004\b\u001f\u0010 J)\u0010&\u001a\u00020\f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\b\u0010%\u001a\u0004\u0018\u00010$H\u0014¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\fH\u0014¢\u0006\u0004\b(\u0010\u000bJ\u000f\u0010)\u001a\u00020\fH\u0014¢\u0006\u0004\b)\u0010\u000bJ\u000f\u0010*\u001a\u00020\fH\u0016¢\u0006\u0004\b*\u0010\u000bJ7\u00101\u001a\u00020\f2\u0006\u0010,\u001a\u00020+2\b\u0010.\u001a\u0004\u0018\u00010-2\u0014\u00100\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u0005\u0018\u00010/H\u0016¢\u0006\u0004\b1\u00102J7\u00104\u001a\u00020\f2\u0006\u0010,\u001a\u00020+2\b\u00103\u001a\u0004\u0018\u00010-2\u0014\u00100\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u0005\u0018\u00010/H\u0016¢\u0006\u0004\b4\u00102J\u000f\u00105\u001a\u00020\fH\u0016¢\u0006\u0004\b5\u0010\u000bJ\u0017\u00108\u001a\u00020\f2\u0006\u00107\u001a\u000206H\u0007¢\u0006\u0004\b8\u00109J\u0019\u0010<\u001a\u00020\f2\b\u0010;\u001a\u0004\u0018\u00010:H\u0007¢\u0006\u0004\b<\u0010=J\u001f\u0010A\u001a\u00020\f2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020-H\u0016¢\u0006\u0004\bA\u0010BJ'\u0010D\u001a\u00020\f2\u0006\u0010?\u001a\u00020>2\u0006\u0010C\u001a\u00020!2\u0006\u0010@\u001a\u00020-H\u0016¢\u0006\u0004\bD\u0010EJ\u001f\u0010F\u001a\u00020\f2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020-H\u0016¢\u0006\u0004\bF\u0010BJ'\u0010H\u001a\u00020\f2\u0006\u0010?\u001a\u00020>2\u0006\u0010@\u001a\u00020-2\u0006\u0010G\u001a\u00020-H\u0016¢\u0006\u0004\bH\u0010IJ'\u0010J\u001a\u00020\f2\u0006\u0010?\u001a\u00020>2\u0006\u0010C\u001a\u00020!2\u0006\u0010@\u001a\u00020-H\u0016¢\u0006\u0004\bJ\u0010EJ7\u0010L\u001a\u00020\f2\u0006\u0010?\u001a\u00020>2\u0006\u0010C\u001a\u00020!2\u0006\u0010K\u001a\u00020!2\u0006\u0010@\u001a\u00020-2\u0006\u0010G\u001a\u00020-H\u0016¢\u0006\u0004\bL\u0010MJ/\u0010N\u001a\u00020\f2\u0006\u0010?\u001a\u00020>2\u0006\u0010C\u001a\u00020!2\u0006\u0010@\u001a\u00020-2\u0006\u0010G\u001a\u00020-H\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\fH\u0016¢\u0006\u0004\bP\u0010\u000bJ\u0017\u0010R\u001a\u00020\f2\u0006\u0010Q\u001a\u00020\u0011H\u0016¢\u0006\u0004\bR\u0010SJ\u0019\u0010U\u001a\u00020\f2\b\u0010T\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bU\u0010VJ\u0019\u0010X\u001a\u00020\f2\b\u0010W\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bX\u0010VJ\u0019\u0010[\u001a\u00020\f2\b\u0010Z\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0004\b[\u0010\\J\u001f\u0010a\u001a\u00020\f2\u0006\u0010^\u001a\u00020]2\u0006\u0010`\u001a\u00020_H\u0016¢\u0006\u0004\ba\u0010bJ\u001f\u0010c\u001a\u00020\f2\u0006\u0010^\u001a\u00020]2\u0006\u0010`\u001a\u00020_H\u0016¢\u0006\u0004\bc\u0010bJ\u001f\u0010e\u001a\u00020\f2\u0006\u0010^\u001a\u00020]2\u0006\u0010d\u001a\u00020-H\u0016¢\u0006\u0004\be\u0010fJ\u0017\u0010i\u001a\u00020\f2\u0006\u0010h\u001a\u00020gH\u0016¢\u0006\u0004\bi\u0010jR\u0018\u0010k\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010n\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010q\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010t\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010vR\u0018\u0010x\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010zR\u0016\u0010{\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R&\u0010~\u001a\u00020}8\u0006@\u0006X\u0087.¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0016\u0010\u0085\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010\u0013R\u0016\u0010\u0087\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010\u0013R*\u0010\u0089\u0001\u001a\u00030\u0088\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R*\u0010\u0090\u0001\u001a\u00030\u008f\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001¨\u0006\u0098\u0001"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/activities/APHybridActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenForSSOListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$SSOTokenUpdateListener;", "", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f$d;", "Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/plugins/PassSalesNavigationPlugin$b;", "Lk70/a;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenForSSOListener;", "<init>", "()V", "", "W1", "showLoader", "hideLoader", "g2", "", "U1", "()Z", "r2", "p2", "o2", "i2", "q2", "Landroid/content/Context;", "base", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", "onDestroy", "finish", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "", "trackStateTitle", "", "contextDataMap", "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "trackActionTitle", "onReceivedTrackActionData", "onBackPressed", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Lgo/a$a;", "event", "onFetchJwtToken", "(Lgo/a$a;)V", "Landroid/webkit/WebView;", "webView", "s", "onStart", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "i", "onLoading", "(Landroid/webkit/WebView;ILjava/lang/String;)V", "onFinish", "s1", "onReady", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "onCancel", "i1", "onError", "(Landroid/webkit/WebView;IILjava/lang/String;Ljava/lang/String;)V", "onTimeout", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "onDisabled", "isOpen", "z0", "(Z)V", "title", "setScreenTitleContentDescription", "(Ljava/lang/String;)V", "msg", "announceScreenName", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "requestTokenReadyForSSOListener", "requestTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;", "ssoPlugin", "Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;", "entryPointsConfig", "onTokenUpdateReady", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;)V", "onTokenUpdateSuccess", "error", "onTokenUpdateFailure", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Ljava/lang/String;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;", "getOneIDAccessTokenReadyForSSOListener", "getOneIDAccessTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;)V", "originalContext", "Landroid/content/Context;", "Landroid/view/View;", "loaderContainer", "Landroid/view/View;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "Landroid/webkit/WebView;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f;", "universalCheckoutHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "isFirstLoad", "Z", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "c2", "isConfirmationLoaded", "f2", "isModalOpened", "Lgo/a;", "universalCheckoutDataManager", "Lgo/a;", "Z1", "()Lgo/a;", "setUniversalCheckoutDataManager", "(Lgo/a;)V", "Lkn/a;", "globalResourceManager", "Lkn/a;", "Y1", "()Lkn/a;", "setGlobalResourceManager", "(Lkn/a;)V", "Companion", "a", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAPHybridActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 APHybridActivity.kt\ncom/disney/wdpro/commerce_hybrid_ui/annual_passes/activities/APHybridActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,714:1\n1#2:715\n*E\n"})
public final class APHybridActivity extends f implements WebAnalyticsPluginListener, SSOPlugin.RequestTokenForSSOListener, SSOPlugin.SSOTokenUpdateListener, WebViewLifecyclePluginListener, com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f.d, PassSalesNavigationPlugin.b, a, SSOPlugin.GetOneIDAccessTokenForSSOListener {
    private HybridCoordinator coordinator;
    private boolean isFirstLoad = true;
    private VistaRadialLoader loader;
    private View loaderContainer;
    private Context originalContext;

    @Inject
    public ProfileConfiguration profileConfiguration;
    private SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener;
    private com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f universalCheckoutHelper;
    private WebView webView;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"com/disney/wdpro/commerce_hybrid_ui/annual_passes/activities/APHybridActivity$b", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;", "", "onSuccess", "()Z", "onError", "onCancel", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements LightBoxCallbacks {
        b() {
        }

        public boolean onCancel() {
            APHybridActivity.this.onBackPressed();
            return false;
        }

        public boolean onError() {
            return false;
        }

        public boolean onSuccess() {
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/commerce_hybrid_ui/annual_passes/activities/APHybridActivity$c", "Lv80/x$a;", "", "a", "()V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements x.a {
        c() {
        }

        public void a() {
            APHybridActivity.this.finish();
        }
    }

    private final boolean U1() {
        WebView webView = this.webView;
        return webView != null && webView.canGoBack();
    }

    private final void W1() {
        Z1();
        throw null;
    }

    private final boolean c2() {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        return fVar != null && fVar.getIsConfirmationLoaded();
    }

    private final boolean f2() {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        return fVar != null && fVar.getIsModalOpened();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void g2() {
        navigate(null, getProfileConfiguration().getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(this).withCallbacks(new b()).build());
    }

    private final void hideLoader() {
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        View view = this.loaderContainer;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    private final void i2() {
        if (!this.isFirstLoad) {
            dn.b bVar = dn.b.INSTANCE;
            Z1();
            throw null;
        }
        this.isFirstLoad = false;
        if (b0.INSTANCE.a()) {
            CookieManager.getInstance().removeAllCookies(new ValueCallback() { // from class: an.c
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    APHybridActivity.j2(this.a, (Boolean) obj);
                }
            });
        } else {
            dn.b bVar2 = dn.b.INSTANCE;
            Z1();
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j2(APHybridActivity aPHybridActivity, Boolean bool) {
        dn.b bVar = dn.b.INSTANCE;
        aPHybridActivity.Z1();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l2(APHybridActivity aPHybridActivity) {
        aPHybridActivity.W1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n2(APHybridActivity aPHybridActivity) {
        aPHybridActivity.g2();
    }

    private final void o2() {
        HybridCoordinator hybridCoordinator;
        HybridFragment hybridFragment;
        HybridCoordinator hybridCoordinator2 = this.coordinator;
        if (hybridCoordinator2 != null) {
            if ((hybridCoordinator2 != null ? hybridCoordinator2.getHybridFragment() : null) == null || (hybridCoordinator = this.coordinator) == null || (hybridFragment = hybridCoordinator.getHybridFragment()) == null) {
                return;
            }
            hybridFragment.sendBackButtonEvent();
        }
    }

    private final boolean p2() {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        return fVar != null && fVar.getShouldShowDismissModal();
    }

    private final void q2() {
        Y1();
        throw null;
    }

    private final void r2() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.goBack();
        }
    }

    private final void showLoader() {
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.B();
        }
        View view = this.loaderContainer;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public final kn.a Y1() {
        Intrinsics.throwUninitializedPropertyAccessException("globalResourceManager");
        return null;
    }

    public final go.a Z1() {
        Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutDataManager");
        return null;
    }

    public void announceScreenName(String msg) {
        getStackComponent().getToolbar().f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void attachBaseContext(Context base) {
        super/*com.disney.wdpro.commons.d*/.attachBaseContext(base);
        this.originalContext = base;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commerce_hybrid_ui.annual_passes.plugins.PassSalesNavigationPlugin.b
    public void finish() {
        super.finish();
        overridePendingTransition(zm.a.do_nothing, zm.a.pull_down_to_bottom);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void getOneIDAccessTokenForSSO(SSOPlugin.GetOneIDAccessTokenReadyForSSOListener getOneIDAccessTokenReadyForSSOListener) {
        Intrinsics.checkNotNullParameter(getOneIDAccessTokenReadyForSSOListener, "getOneIDAccessTokenReadyForSSOListener");
        if (this.authenticationManager.isUserAuthenticated()) {
            getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO(this.authenticationManager.getAccessToken(), this.authenticationManager.getGuestData());
        } else {
            getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO((String) null, (String) null);
        }
    }

    public final ProfileConfiguration getProfileConfiguration() {
        ProfileConfiguration profileConfiguration = this.profileConfiguration;
        if (profileConfiguration != null) {
            return profileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileConfiguration");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        if (resultCode != -1) {
            return;
        }
        Z1();
        throw null;
    }

    public void onBackPressed() {
        if (f2()) {
            o2();
            return;
        }
        if (c2()) {
            com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
            if (fVar != null) {
                fVar.dismiss();
                return;
            }
            return;
        }
        if (p2()) {
            com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar2 = this.universalCheckoutHelper;
            if (fVar2 != null) {
                fVar2.c0();
                return;
            }
            return;
        }
        if (U1()) {
            r2();
        } else {
            super.onBackPressed();
        }
    }

    public void onCancel(WebView webView, int i, String s) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        hideLoader();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((jn.b) application).a();
        throw null;
    }

    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        if (b0.INSTANCE.a()) {
            dn.b bVar = dn.b.INSTANCE;
            CookieManager cookieManager = CookieManager.getInstance();
            Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
            bVar.b(cookieManager);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDisabled() {
        hideLoader();
        String strA = m.a(getString(zm.f.cb_system_web_view_disabled));
        if (strA.length() == 0) {
            strA = getString(zm.f.system_web_view_disabled_message);
            Intrinsics.checkNotNullExpressionValue(strA, "getString(...)");
        }
        x xVarA = x.Companion.a(strA);
        xVarA.p2(new c());
        xVarA.show(getSupportFragmentManager(), (String) null);
    }

    public void onError(WebView webView, int i, int i1, String s, String s1) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(s1, "s1");
        hideLoader();
    }

    @Subscribe
    public final void onFetchJwtToken(go.a.C0078a event) {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        if (fVar != null) {
            fVar.x();
        }
        i2();
    }

    public void onFinish(WebView webView, String s) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        hideLoader();
    }

    public void onLoading(WebView webView, int i, String s) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        showLoader();
    }

    @Subscribe
    public final void onLoginEvent(ProfileManager.LoginDataEvent loginDataEvent) {
        Intrinsics.checkNotNullParameter(loginDataEvent, "loginDataEvent");
        if (loginDataEvent.isSuccess()) {
            W1();
        } else {
            hideLoader();
            q2();
        }
    }

    public void onReady(WebView webView, String s, String s1) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(s1, "s1");
        hideLoader();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onReceivedTrackActionData(WebAnalyticsPlugin webAnalyticsPlugin, String trackActionTitle, Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (contextDataMap == null || trackActionTitle == null || trackActionTitle.length() == 0) {
            return;
        }
        for (Map.Entry<String, Object> entry : contextDataMap.entrySet()) {
            entry.setValue(entry.getValue().toString());
        }
        this.analyticsHelper.b(trackActionTitle, contextDataMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onReceivedTrackStateData(WebAnalyticsPlugin webAnalyticsPlugin, String trackStateTitle, Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (contextDataMap == null || trackStateTitle == null || trackStateTitle.length() == 0) {
            return;
        }
        for (Map.Entry<String, Object> entry : contextDataMap.entrySet()) {
            entry.setValue(entry.getValue().toString());
        }
        this.analyticsHelper.d(trackStateTitle, Reflection.getOrCreateKotlinClass(APHybridActivity.class).getSimpleName(), contextDataMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        if (fVar != null) {
            fVar.l0();
        }
    }

    public void onStart(WebView webView, String s) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        showLoader();
    }

    public void onTimeout(WebView webView, int i, String s, String s1) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(s1, "s1");
        hideLoader();
    }

    public void onTokenUpdateFailure(SSOPlugin ssoPlugin, String error) {
        Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
        Intrinsics.checkNotNullParameter(error, "error");
        hideLoader();
    }

    public void onTokenUpdateReady(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
        Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
        Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
        entryPointsConfig.getStartUrl();
    }

    public void onTokenUpdateSuccess(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
        Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
        Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
        entryPointsConfig.getStartUrl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void requestTokenForSSO(SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener) {
        this.requestTokenReadyForSSOListener = requestTokenReadyForSSOListener;
        if (isUserLoggedIn() && this.authenticationManager.getTrustLevel().isHigh()) {
            dn.b.INSTANCE.d(new Runnable() { // from class: an.a
                @Override // java.lang.Runnable
                public final void run() {
                    APHybridActivity.l2(this.a);
                }
            });
        } else {
            dn.b.INSTANCE.d(new Runnable() { // from class: an.b
                @Override // java.lang.Runnable
                public final void run() {
                    APHybridActivity.n2(this.a);
                }
            });
        }
    }

    public void setScreenTitleContentDescription(String title) {
        getStackComponent().setTitleAndContentDescription(title, title);
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f.d
    public void z0(boolean isOpen) {
    }
}
