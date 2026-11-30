package com.disney.wdpro.commerce_hybrid_ui.park_reservations.activities;

import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebView;
import android.widget.Toast;
import bp.b0;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commerce_hybrid_ui.park_reservations.activities.ParkReservationsActivity;
import com.disney.wdpro.commerce_hybrid_ui.park_reservations.plugins.ComHeaderNavigationPlugin;
import com.disney.wdpro.commerce_hybrid_ui.park_reservations.plugins.ParkReservationsUrlManagerPlugin;
import com.disney.wdpro.commons.deeplink.e0;
import com.disney.wdpro.commons.deeplink.u;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.google.common.base.v;
import com.squareup.otto.Subscribe;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import j70.l;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import qm.j;
import un.a;
import v80.x;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u0083\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0002\u0084\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\nJ\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u0019\u0010\u001f\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0004\b!\u0010\nJ\u000f\u0010\"\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\"\u0010\nJ7\u0010(\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010\u00172\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0003\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)J7\u0010+\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#2\b\u0010*\u001a\u0004\u0018\u00010\u00172\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0003\u0018\u00010&H\u0016¢\u0006\u0004\b+\u0010)J\u001f\u0010/\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u0017H\u0016¢\u0006\u0004\b/\u00100J'\u00103\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020,2\u0006\u00102\u001a\u0002012\u0006\u0010.\u001a\u00020\u0017H\u0016¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u0017H\u0016¢\u0006\u0004\b5\u00100J'\u00107\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u00172\u0006\u00106\u001a\u00020\u0017H\u0016¢\u0006\u0004\b7\u00108J'\u00109\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020,2\u0006\u00102\u001a\u0002012\u0006\u0010.\u001a\u00020\u0017H\u0016¢\u0006\u0004\b9\u00104J7\u0010;\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020,2\u0006\u00102\u001a\u0002012\u0006\u0010:\u001a\u0002012\u0006\u0010.\u001a\u00020\u00172\u0006\u00106\u001a\u00020\u0017H\u0016¢\u0006\u0004\b;\u0010<J/\u0010=\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020,2\u0006\u00102\u001a\u0002012\u0006\u0010.\u001a\u00020\u00172\u0006\u00106\u001a\u00020\u0017H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u000bH\u0016¢\u0006\u0004\b?\u0010\nJ\u000f\u0010@\u001a\u00020\u000bH\u0016¢\u0006\u0004\b@\u0010\nJ\u000f\u0010A\u001a\u00020\u000bH\u0016¢\u0006\u0004\bA\u0010\nJ\u0017\u0010D\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020BH\u0007¢\u0006\u0004\bD\u0010EJ\u0019\u0010H\u001a\u00020\u000b2\b\u0010G\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010L\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020JH\u0007¢\u0006\u0004\bL\u0010MJ\u001f\u0010R\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020N2\u0006\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bR\u0010SJ\u001f\u0010T\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020N2\u0006\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bT\u0010SJ\u001f\u0010U\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020N2\u0006\u0010.\u001a\u00020\u0017H\u0016¢\u0006\u0004\bU\u0010VJ\u0017\u0010Y\u001a\u00020\u000b2\u0006\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\bY\u0010ZJ\u0017\u0010[\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b[\u0010\u001aR\u0018\u0010\\\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010_\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010b\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010e\u001a\u00020d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\"\u0010h\u001a\u00020g8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\"\u0010o\u001a\u00020n8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010v\u001a\u00020u8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R%\u0010}\u001a\u00020|8\u0006@\u0006X\u0087.¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0085\u0001"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/activities/ParkReservationsActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "", "Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/plugins/ComHeaderNavigationPlugin$a;", "Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/plugins/ParkReservationsUrlManagerPlugin$b;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenForSSOListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$SSOTokenUpdateListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenForSSOListener;", "<init>", "()V", "", "showLoader", "hideLoader", "i2", "W1", "Ljava/lang/Runnable;", "runnable", "p2", "(Ljava/lang/Runnable;)V", "q2", "g2", "f2", "", "url", "j2", "(Ljava/lang/String;)V", "l2", "c2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "onDestroy", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "trackStateTitle", "", "contextDataMap", "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "trackActionTitle", "onReceivedTrackActionData", "Landroid/webkit/WebView;", "webView", "s", "onStart", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "", "i", "onLoading", "(Landroid/webkit/WebView;ILjava/lang/String;)V", "onFinish", "s1", "onReady", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "onCancel", "i1", "onError", "(Landroid/webkit/WebView;IILjava/lang/String;Ljava/lang/String;)V", "onTimeout", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "onDisabled", "dismiss", "finish", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "requestTokenReadyForSSOListener", "requestTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;)V", "Lun/a$a;", "event", "onFetchJwtToken", "(Lun/a$a;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;", "ssoPlugin", "Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;", "entryPointsConfig", "onTokenUpdateReady", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;)V", "onTokenUpdateSuccess", "onTokenUpdateFailure", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Ljava/lang/String;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;", "getOneIDAccessTokenReadyForSSOListener", "getOneIDAccessTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;)V", "k", "webview", "Landroid/webkit/WebView;", "Landroid/view/View;", "loaderContainer", "Landroid/view/View;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "", "isFirstLoad", "Z", "Lqm/j;", "analyticsHelper", "Lqm/j;", "getAnalyticsHelper", "()Lqm/j;", "setAnalyticsHelper", "(Lqm/j;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Lun/a;", "parkReservationsDataManager", "Lun/a;", "Z1", "()Lun/a;", "setParkReservationsDataManager", "(Lun/a;)V", "Lin/c;", "commerceHybridConfiguration", "Lin/c;", "Y1", "()Lin/c;", "setCommerceHybridConfiguration", "(Lin/c;)V", "Companion", "a", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkReservationsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkReservationsActivity.kt\ncom/disney/wdpro/commerce_hybrid_ui/park_reservations/activities/ParkReservationsActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,695:1\n1#2:696\n29#3:697\n29#3:698\n29#3:699\n29#3:700\n*S KotlinDebug\n*F\n+ 1 ParkReservationsActivity.kt\ncom/disney/wdpro/commerce_hybrid_ui/park_reservations/activities/ParkReservationsActivity\n*L\n267#1:697\n618#1:698\n635#1:699\n649#1:700\n*E\n"})
public final class ParkReservationsActivity extends f implements WebAnalyticsPluginListener, WebViewLifecyclePluginListener, ComHeaderNavigationPlugin.a, ParkReservationsUrlManagerPlugin.b, SSOPlugin.RequestTokenForSSOListener, SSOPlugin.SSOTokenUpdateListener, SSOPlugin.GetOneIDAccessTokenForSSOListener {

    @Inject
    public j analyticsHelper;
    private boolean isFirstLoad = true;
    private VistaRadialLoader loader;
    private View loaderContainer;

    @Inject
    public ProfileConfiguration profileConfiguration;
    private WebView webview;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"com/disney/wdpro/commerce_hybrid_ui/park_reservations/activities/ParkReservationsActivity$b", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;", "", "onSuccess", "()Z", "onError", "onCancel", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements LightBoxCallbacks {
        b() {
        }

        public boolean onCancel() {
            ParkReservationsActivity.this.finish();
            return true;
        }

        public boolean onError() {
            return false;
        }

        public boolean onSuccess() {
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/commerce_hybrid_ui/park_reservations/activities/ParkReservationsActivity$c", "Lv80/x$a;", "", "a", "()V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements x.a {
        c() {
        }

        public void a() {
            ParkReservationsActivity.this.finish();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/disney/wdpro/commerce_hybrid_ui/park_reservations/activities/ParkReservationsActivity$d", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "", "tag", "", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements ErrorBannerFragment.d {
        d() {
        }

        public void onErrorBannerDismiss(String tag) {
            ParkReservationsActivity.this.finish();
        }

        public void onErrorBannerRetry(String tag) {
            if (ParkReservationsActivity.this.authenticationManager.isUserAuthenticated()) {
                ParkReservationsActivity.this.W1();
            } else {
                ParkReservationsActivity.this.i2();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W1() {
        Z1();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c2(String url) {
        try {
            this.navigator.o(new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(url))).build());
        } catch (ActivityNotFoundException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f2() {
        try {
            DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b();
            bVar.j(e0.SUMMARY_LIST.getLink());
            this.navigator.o(bVar.build2());
        } catch (ActivityNotFoundException unused) {
        }
    }

    private final void g2() {
        try {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String link = com.disney.wdpro.commons.deeplink.d.LINKING.getLink();
            StringBuilder sb = new StringBuilder();
            sb.append("%s");
            sb.append(link);
            Y1();
            throw null;
        } catch (ActivityNotFoundException unused) {
        }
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void i2() {
        navigate(null, getProfileConfiguration().getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(this).withCallbacks(new b()).build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void j2(String url) {
        try {
            DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b();
            Bundle bundle = new Bundle();
            bundle.putSerializable("aligator_extra_activity_type", com.disney.wdpro.aligator.d.STACK);
            bVar.j(u.MY_GENIE_DAY.getLink());
            bVar.i("tab", "day");
            String queryParameter = Uri.parse(url).getQueryParameter("startDate");
            if (!v.b(queryParameter)) {
                Intrinsics.checkNotNull(queryParameter);
                bVar.i("displayDate", queryParameter);
            }
            bVar.o(bundle);
            this.navigator.o(bVar.build2());
        } catch (ActivityNotFoundException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void l2(String url) {
        if (getPackageManager() == null || !getPackageManager().hasSystemFeature("android.hardware.telephony")) {
            Toast.makeText((Context) this, (CharSequence) getString(l.common_not_supported), 1).show();
            return;
        }
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(Uri.parse(StringsKt.replace$default(url, "\\\"", "", false, 4, (Object) null)));
        try {
            startActivity(intent);
        } catch (Exception unused) {
            Toast.makeText((Context) this, (CharSequence) getString(l.common_not_supported), 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n2(ParkReservationsActivity parkReservationsActivity) {
        parkReservationsActivity.W1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o2(ParkReservationsActivity parkReservationsActivity) {
        parkReservationsActivity.i2();
    }

    private final void p2(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            new Handler(Looper.getMainLooper()).post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void q2() {
        com.disney.wdpro.support.dialog.c.b bVar = new com.disney.wdpro.support.dialog.c.b(getString(zm.f.commerce_hybrid_common_error_message), ParkReservationsActivity.class.getSimpleName(), this);
        bVar.f().y().t(com.disney.wdpro.support.dialog.c.a.MESSAGE);
        bVar.c(new d());
        com.disney.wdpro.support.dialog.c.m(bVar, getSupportFragmentManager(), ParkReservationsActivity.class.getSimpleName());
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

    public final in.c Y1() {
        Intrinsics.throwUninitializedPropertyAccessException("commerceHybridConfiguration");
        return null;
    }

    public final a Z1() {
        Intrinsics.throwUninitializedPropertyAccessException("parkReservationsDataManager");
        return null;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.park_reservations.plugins.ComHeaderNavigationPlugin.a
    public void dismiss() {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super.finish();
        overridePendingTransition(zm.a.do_nothing, zm.a.pull_down_to_bottom);
    }

    public final j getAnalyticsHelper() {
        j jVar = this.analyticsHelper;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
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

    @Override // com.disney.wdpro.commerce_hybrid_ui.park_reservations.plugins.ParkReservationsUrlManagerPlugin.b
    public void k(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        boolean z = StringsKt.contains$default(url, "/link/tickets-passes", false, 2, (Object) null) || StringsKt.contains$default(url, "/links/tickets-passes", false, 2, (Object) null) || StringsKt.contains$default(url, "/plan/claim/resort", false, 2, (Object) null);
        boolean zContains$default = StringsKt.contains$default(url, "/my-hotel-reservation", false, 2, (Object) null);
        boolean z2 = !StringsKt.contains$default(url, "/dining/plans", false, 2, (Object) null) && StringsKt.endsWith$default(url, "/plan", false, 2, (Object) null);
        boolean zContains$default2 = StringsKt.contains$default(url, "tel:", false, 2, (Object) null);
        if (z) {
            g2();
            return;
        }
        if (zContains$default) {
            f2();
            return;
        }
        if (z2) {
            j2(url);
        } else if (zContains$default2) {
            l2(url);
        } else {
            c2(url);
        }
    }

    public void onBackPressed() {
        WebView webView = this.webview;
        if (webView == null || !webView.canGoBack()) {
            super.onBackPressed();
            return;
        }
        WebView webView2 = this.webview;
        if (webView2 != null) {
            webView2.goBack();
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
            wn.b bVar = wn.b.INSTANCE;
            CookieManager cookieManager = CookieManager.getInstance();
            Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
            bVar.b(cookieManager);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDisabled() {
        hideLoader();
        String string = getString(zm.f.system_web_view_disabled_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        x xVarA = x.Companion.a(string);
        xVarA.p2(new c());
        xVarA.show(getSupportFragmentManager(), (String) null);
    }

    public void onError(WebView webView, int i, int i1, String s, String s1) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(s1, "s1");
        hideLoader();
        q2();
    }

    @Subscribe
    public final void onFetchJwtToken(a.C0136a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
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

    public void onReceivedTrackActionData(WebAnalyticsPlugin webAnalyticsPlugin, String trackActionTitle, Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (contextDataMap == null || trackActionTitle == null || trackActionTitle.length() == 0) {
            return;
        }
        for (Map.Entry<String, Object> entry : contextDataMap.entrySet()) {
            entry.setValue(entry.getValue().toString());
        }
        getAnalyticsHelper().b(trackActionTitle, contextDataMap);
    }

    public void onReceivedTrackStateData(WebAnalyticsPlugin webAnalyticsPlugin, String trackStateTitle, Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (contextDataMap == null || trackStateTitle == null || trackStateTitle.length() == 0) {
            return;
        }
        for (Map.Entry<String, Object> entry : contextDataMap.entrySet()) {
            entry.setValue(entry.getValue().toString());
        }
        getAnalyticsHelper().d(trackStateTitle, Reflection.getOrCreateKotlinClass(ParkReservationsActivity.class).getSimpleName(), contextDataMap);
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
        q2();
    }

    public void onTokenUpdateFailure(SSOPlugin ssoPlugin, String s) {
        Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
        Intrinsics.checkNotNullParameter(s, "s");
    }

    public void onTokenUpdateReady(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
        Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
        Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
    }

    public void onTokenUpdateSuccess(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
        Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
        Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void requestTokenForSSO(SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener) {
        if (isUserLoggedIn()) {
            p2(new Runnable() { // from class: tn.a
                @Override // java.lang.Runnable
                public final void run() {
                    ParkReservationsActivity.n2(this.a);
                }
            });
        } else {
            p2(new Runnable() { // from class: tn.b
                @Override // java.lang.Runnable
                public final void run() {
                    ParkReservationsActivity.o2(this.a);
                }
            });
        }
    }
}
