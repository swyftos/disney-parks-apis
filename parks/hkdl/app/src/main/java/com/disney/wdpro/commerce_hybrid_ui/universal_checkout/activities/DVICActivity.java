package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities;

import android.R;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import bp.a;
import bp.b0;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.DVICActivity;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.dialog.h;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.squareup.otto.Subscribe;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.plugin.print.PrintPlugin;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import in.e;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import qm.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u0090\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0091\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u0005J'\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u0019\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010#\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00112\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\bH\u0014¢\u0006\u0004\b)\u0010\u0005J\u000f\u0010*\u001a\u00020\bH\u0014¢\u0006\u0004\b*\u0010\u0005J\u000f\u0010+\u001a\u00020\bH\u0016¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010,\u001a\u00020\bH\u0016¢\u0006\u0004\b,\u0010\u0005J#\u00100\u001a\u00020\b2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u0010/\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\bH\u0016¢\u0006\u0004\b2\u0010\u0005J\u0017\u00105\u001a\u00020\b2\u0006\u00104\u001a\u000203H\u0007¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\b2\u0006\u00107\u001a\u00020\u0011¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\b¢\u0006\u0004\b:\u0010\u0005J1\u0010=\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u00010\u00062\u0006\u0010;\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u00112\u0006\u0010<\u001a\u00020\u000bH\u0016¢\u0006\u0004\b=\u0010>J\u0019\u0010@\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010?H\u0007¢\u0006\u0004\b@\u0010AR\u0018\u0010B\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010N\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010Q\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010V\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\"\u0010Y\u001a\u00020X8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010`\u001a\u00020_8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010g\u001a\u00020f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010n\u001a\u00020m8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\"\u0010u\u001a\u00020t8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR$\u0010|\u001a\u00020{8\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R*\u0010\u0083\u0001\u001a\u00030\u0082\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R*\u0010\u008a\u0001\u001a\u00030\u0089\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001¨\u0006\u0092\u0001"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/DVICActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f$c;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f$b;", "<init>", "()V", "", "encodedRememberMeCookie", "", "n2", "(Ljava/lang/String;)V", "", "Y1", "()Z", "s2", "Landroid/text/SpannableString;", "spannableString", "", "index", "path", "W1", "(Landroid/text/SpannableString;ILjava/lang/String;)V", "o2", "Landroid/content/Context;", "base", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lgo/a$b;", "event", "onProfileLoaded", "(Lgo/a$b;)V", "onStart", "onResume", "onBackPressed", "K", "", "alertMessage", "url", "a1", "(Ljava/lang/CharSequence;Ljava/lang/String;)V", "onDestroy", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "progressValue", "r2", "(I)V", "hideLoader", "showLoader", "onFinishedCalled", "k2", "(Ljava/lang/String;ZIZ)V", "Lgo/a$a;", "onFetchJwtToken", "(Lgo/a$a;)V", "startUrl", "Ljava/lang/String;", "Landroid/webkit/WebView;", "webView", "Landroid/webkit/WebView;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f;", "universalCheckoutHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f;", "Landroid/view/View;", "loaderContainer", "Landroid/view/View;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Landroid/widget/ProgressBar;", "progressBar", "Landroid/widget/ProgressBar;", "originalContext", "Landroid/content/Context;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "j2", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lbp/a;", "appVersionUtils", "Lbp/a;", "Z1", "()Lbp/a;", "setAppVersionUtils", "(Lbp/a;)V", "Lin/d;", "environment", "Lin/d;", "g2", "()Lin/d;", "setEnvironment", "(Lin/d;)V", "Lgo/a;", "universalCheckoutDataManager", "Lgo/a;", "l2", "()Lgo/a;", "setUniversalCheckoutDataManager", "(Lgo/a;)V", "Lin/c;", "commerceHybridConfiguration", "Lin/c;", "c2", "()Lin/c;", "setCommerceHybridConfiguration", "(Lin/c;)V", "Lin/e;", "commerceHybridSecretConfig", "Lin/e;", "f2", "()Lin/e;", "setCommerceHybridSecretConfig", "(Lin/e;)V", "Lkn/a;", "globalResourceManager", "Lkn/a;", "i2", "()Lkn/a;", "setGlobalResourceManager", "(Lkn/a;)V", "Companion", "a", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DVICActivity extends f implements com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f.c, com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f.b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public a appVersionUtils;
    private HybridCoordinator coordinator;
    private VistaRadialLoader loader;
    private View loaderContainer;
    private Context originalContext;

    @Inject
    public ProfileManager profileManager;
    private ProgressBar progressBar;

    @Inject
    public RemoteConfiguration remoteConfiguration;
    private String startUrl;
    private com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f universalCheckoutHelper;
    private WebView webView;

    /* JADX INFO: renamed from: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.DVICActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/DVICActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "", "url", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "BUNDLE_URL", "Ljava/lang/String;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Intent a(Context context, String url) {
            Intent intent = new Intent(context, (Class<?>) DVICActivity.class);
            intent.putExtra("BUNDLE_URL", url);
            intent.putExtra("aligator_extra_activity_type", d.STACK);
            return intent;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/disney/wdpro/commerce_hybrid_ui/universal_checkout/activities/DVICActivity$b", "Landroidx/fragment/app/FragmentManager$m;", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroidx/fragment/app/Fragment;", "f", "Landroid/view/View;", UXProxyConstants.DeviceCapabilities.VERSION_KEY, "Landroid/os/Bundle;", "savedInstanceState", "", "m", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends FragmentManager.m {
        b() {
        }

        public void m(FragmentManager fm2, Fragment f, View v, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(fm2, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            Intrinsics.checkNotNullParameter(v, UXProxyConstants.DeviceCapabilities.VERSION_KEY);
            super.m(fm2, f, v, savedInstanceState);
            if (f instanceof HybridFragment) {
                com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = DVICActivity.this.universalCheckoutHelper;
                if (fVar != null) {
                    fVar.l0();
                }
                DVICActivity.this.r2(0);
                DVICActivity.this.o2();
            }
        }
    }

    private final void W1(SpannableString spannableString, int index, String path) {
        if (index != -1) {
            spannableString.setSpan(new jo.a(), index, path.length() + index, 33);
        }
    }

    private final boolean Y1() {
        String url;
        WebView webView;
        WebView webView2 = this.webView;
        if (webView2 != null && (url = webView2.getUrl()) != null) {
            String str = this.startUrl;
            Intrinsics.checkNotNull(str);
            if (!StringsKt.contains$default(url, str, false, 2, (Object) null) && (webView = this.webView) != null && webView.canGoBack()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void n2(String encodedRememberMeCookie) {
        g2();
        c cVar = this.navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        j jVar = this.analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(jVar, "analyticsHelper");
        AuthenticationManager authenticationManager = this.authenticationManager;
        Intrinsics.checkNotNullExpressionValue(authenticationManager, "authenticationManager");
        ProfileManager profileManager = getProfileManager();
        l2();
        c2();
        RemoteConfiguration remoteConfigurationJ2 = j2();
        a aVarZ1 = Z1();
        f2();
        i2();
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = new com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f(this, null, cVar, jVar, authenticationManager, true, profileManager, null, null, remoteConfigurationJ2, aVarZ1, null, null, null, 8192, null);
        this.universalCheckoutHelper = fVar;
        Intrinsics.checkNotNull(fVar);
        fVar.h0(this);
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar2 = this.universalCheckoutHelper;
        Intrinsics.checkNotNull(fVar2);
        fVar2.f0(this);
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar3 = this.universalCheckoutHelper;
        Intrinsics.checkNotNull(fVar3);
        fVar3.y("dvic-landing-page", this.startUrl, encodedRememberMeCookie);
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar4 = this.universalCheckoutHelper;
        Intrinsics.checkNotNull(fVar4);
        HybridCoordinator coordinator = fVar4.getCoordinator();
        this.coordinator = coordinator;
        Intrinsics.checkNotNull(coordinator);
        PrintPlugin plugin = coordinator.getPlugin("PrintPlugin");
        if (plugin != null) {
            plugin.setPrintContext(this.originalContext);
        }
        c cVar2 = this.navigator;
        HybridCoordinator hybridCoordinator = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        cVar2.v(hybridCoordinator.getHybridFragment()).o(zm.d.hybridfragment).m().navigate();
        getSupportFragmentManager().t1(new b(), false);
        if (b0.INSTANCE.a()) {
            return;
        }
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar5 = this.universalCheckoutHelper;
        if (fVar5 != null) {
            fVar5.f(null, false);
        }
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar6 = this.universalCheckoutHelper;
        if (fVar6 != null) {
            fVar6.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o2() {
        HybridFragment hybridFragment;
        if (this.webView == null) {
            HybridCoordinator hybridCoordinator = this.coordinator;
            this.webView = (hybridCoordinator == null || (hybridFragment = hybridCoordinator.getHybridFragment()) == null) ? null : hybridFragment.webView;
            com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
            if (fVar != null) {
                fVar.s();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p2(String str, DVICActivity dVICActivity, DialogInterface dialogInterface, int i) {
        if (str != null && StringsKt.contains$default(str, "chase-gateway", false, 2, (Object) null)) {
            com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = dVICActivity.universalCheckoutHelper;
            Intrinsics.checkNotNull(fVar);
            fVar.b0();
        }
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar2 = dVICActivity.universalCheckoutHelper;
        Intrinsics.checkNotNull(fVar2);
        fVar2.c(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q2(DVICActivity dVICActivity, DialogInterface dialogInterface, int i) {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = dVICActivity.universalCheckoutHelper;
        Intrinsics.checkNotNull(fVar);
        fVar.a0();
        Intrinsics.checkNotNull(dialogInterface);
        dialogInterface.dismiss();
    }

    private final void s2() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.goBack();
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f.c
    public void K() {
    }

    public final a Z1() {
        a aVar = this.appVersionUtils;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appVersionUtils");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f.b
    public void a1(CharSequence alertMessage, final String url) {
        SpannableString spannableString = new SpannableString(StringsKt.replace$default(String.valueOf(alertMessage), "®", "®", false, 4, (Object) null));
        String string = spannableString.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        int iIndexOf$default = StringsKt.indexOf$default(string, "®", 0, false, 6, (Object) null);
        String string2 = spannableString.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        int iLastIndexOf$default = StringsKt.lastIndexOf$default(string2, "®", 0, false, 6, (Object) null);
        W1(spannableString, iIndexOf$default, "®");
        W1(spannableString, iLastIndexOf$default, "®");
        new h.a(this).f(spannableString).e(false).i(zm.f.universal_checkout_common_continue, new DialogInterface.OnClickListener() { // from class: ao.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DVICActivity.p2(url, this, dialogInterface, i);
            }
        }).g(getString(R.string.cancel), new DialogInterface.OnClickListener() { // from class: ao.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DVICActivity.q2(this.a, dialogInterface, i);
            }
        }).l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void attachBaseContext(Context base) {
        super/*com.disney.wdpro.commons.d*/.attachBaseContext(base);
        this.originalContext = base;
    }

    public final in.c c2() {
        Intrinsics.throwUninitializedPropertyAccessException("commerceHybridConfiguration");
        return null;
    }

    public final e f2() {
        Intrinsics.throwUninitializedPropertyAccessException("commerceHybridSecretConfig");
        return null;
    }

    public final in.d g2() {
        Intrinsics.throwUninitializedPropertyAccessException("environment");
        return null;
    }

    public final ProfileManager getProfileManager() {
        ProfileManager profileManager = this.profileManager;
        if (profileManager != null) {
            return profileManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileManager");
        return null;
    }

    public final void hideLoader() {
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        View view = this.loaderContainer;
        if (view != null) {
            view.setVisibility(8);
        }
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }

    public final kn.a i2() {
        Intrinsics.throwUninitializedPropertyAccessException("globalResourceManager");
        return null;
    }

    public final RemoteConfiguration j2() {
        RemoteConfiguration remoteConfiguration = this.remoteConfiguration;
        if (remoteConfiguration != null) {
            return remoteConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteConfiguration");
        return null;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f.c
    public void k2(String url, boolean showLoader, int progressValue, boolean onFinishedCalled) {
        View view;
        if (!showLoader || ((view = this.loaderContainer) != null && view.getVisibility() == 8)) {
            hideLoader();
        } else {
            r2(progressValue);
        }
    }

    public final go.a l2() {
        Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutDataManager");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 10000 && resultCode == 20000) {
            finish();
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f.c
    public void onBackPressed() {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar;
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator != null) {
            Intrinsics.checkNotNull(hybridCoordinator);
            if (hybridCoordinator.getHybridFragment() != null && (fVar = this.universalCheckoutHelper) != null && fVar.getIsModalOpened()) {
                HybridCoordinator hybridCoordinator2 = this.coordinator;
                Intrinsics.checkNotNull(hybridCoordinator2);
                hybridCoordinator2.getHybridFragment().sendBackButtonEvent();
                return;
            }
        }
        if (Y1()) {
            s2();
        } else {
            l2();
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((jn.b) application).a();
        throw null;
    }

    public void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        WebView webView = this.webView;
        if (webView != null) {
            Intrinsics.checkNotNull(webView);
            webView.stopLoading();
        }
    }

    @Subscribe
    public final void onFetchJwtToken(go.a.C0078a event) {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        if (fVar != null) {
            fVar.W();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onLoginEvent(ProfileManager.LoginDataEvent loginDataEvent) {
        Intrinsics.checkNotNullParameter(loginDataEvent, "loginDataEvent");
        if (loginDataEvent.isSuccess()) {
            l2();
            throw null;
        }
        hideLoader();
        if (this.universalCheckoutHelper == null) {
            g2();
            c cVar = this.navigator;
            Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
            j jVar = this.analyticsHelper;
            Intrinsics.checkNotNullExpressionValue(jVar, "analyticsHelper");
            AuthenticationManager authenticationManager = this.authenticationManager;
            Intrinsics.checkNotNullExpressionValue(authenticationManager, "authenticationManager");
            ProfileManager profileManager = getProfileManager();
            l2();
            c2();
            RemoteConfiguration remoteConfigurationJ2 = j2();
            a aVarZ1 = Z1();
            f2();
            i2();
            this.universalCheckoutHelper = new com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f(this, null, cVar, jVar, authenticationManager, true, profileManager, null, null, remoteConfigurationJ2, aVarZ1, null, null, null, 8192, null);
        }
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        Intrinsics.checkNotNull(fVar);
        fVar.k0(true);
    }

    @Subscribe
    public final void onProfileLoaded(go.a.b event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        if (fVar != null) {
            fVar.l0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStart() {
        super/*com.disney.wdpro.commons.d*/.onStart();
        if (this.webView == null) {
            if (this.authenticationManager.isUserAuthenticated()) {
                l2();
                throw null;
            }
            n2(null);
        }
    }

    public final void r2(int progressValue) {
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.B();
        }
        View view = this.loaderContainer;
        if (view != null) {
            view.setVisibility(0);
        }
    }
}
