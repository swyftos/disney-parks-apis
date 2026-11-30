package qn;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.r;
import bp.b0;
import bp.m;
import com.disney.id.android.OneIDSCALPController;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECDetailPlugin;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECNavigationPlugin;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECWebViewLifecyclePlugin;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.otto.Subscribe;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import v80.x;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000ñ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n*\u0001~\u0018\u0000 ¤\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0004¥\u0001¦\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u000f\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\tJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\tJ-\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020\n¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\rH\u0016¢\u0006\u0004\b(\u0010\tJ\r\u0010)\u001a\u00020\n¢\u0006\u0004\b)\u0010\fJ\r\u0010*\u001a\u00020\r¢\u0006\u0004\b*\u0010\tJ\r\u0010,\u001a\u00020+¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\rH\u0016¢\u0006\u0004\b.\u0010\tJ\u000f\u0010/\u001a\u00020\rH\u0016¢\u0006\u0004\b/\u0010\tJ'\u00103\u001a\u00020\r2\u0006\u00100\u001a\u00020+2\u0006\u00101\u001a\u00020+2\u0006\u00102\u001a\u00020+H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\r2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\rH\u0016¢\u0006\u0004\b9\u0010\tJ\u000f\u0010:\u001a\u00020\rH\u0016¢\u0006\u0004\b:\u0010\tJ\u000f\u0010;\u001a\u00020\rH\u0016¢\u0006\u0004\b;\u0010\tJ\u000f\u0010<\u001a\u00020\rH\u0016¢\u0006\u0004\b<\u0010\tJ\u000f\u0010=\u001a\u00020\rH\u0016¢\u0006\u0004\b=\u0010\tJ\u000f\u0010>\u001a\u00020\rH\u0016¢\u0006\u0004\b>\u0010\tJ\u001f\u0010B\u001a\u00020\r2\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020+H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020+H\u0016¢\u0006\u0004\bD\u0010-J7\u0010K\u001a\u00020\r2\u0006\u0010F\u001a\u00020E2\b\u0010G\u001a\u0004\u0018\u00010+2\u0014\u0010J\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020I\u0018\u00010HH\u0016¢\u0006\u0004\bK\u0010LJ7\u0010N\u001a\u00020\r2\u0006\u0010F\u001a\u00020E2\b\u0010M\u001a\u0004\u0018\u00010+2\u0014\u0010J\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020I\u0018\u00010HH\u0016¢\u0006\u0004\bN\u0010LJ\u0017\u0010Q\u001a\u00020\r2\u0006\u0010P\u001a\u00020OH\u0007¢\u0006\u0004\bQ\u0010RJ\r\u0010S\u001a\u00020\r¢\u0006\u0004\bS\u0010\tJ\r\u0010T\u001a\u00020\n¢\u0006\u0004\bT\u0010\fJ\r\u0010U\u001a\u00020\n¢\u0006\u0004\bU\u0010\fJ\r\u0010V\u001a\u00020\r¢\u0006\u0004\bV\u0010\tJ\u0017\u0010Y\u001a\u00020\r2\u0006\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\bY\u0010ZR\u0018\u0010[\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010]\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010\\R\u0018\u0010^\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010\\R\u0018\u0010`\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010\\R\u0018\u0010a\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010\\R\u0018\u0010b\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010\\R\u0018\u0010c\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010\\R\u0018\u0010d\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010\\R\u0018\u0010f\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010i\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010jR\"\u0010l\u001a\u00020k8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010rR\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010sR\u0018\u0010u\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010w\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010z\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010|\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0015\u0010\u007f\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R*\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R*\u0010\u0089\u0001\u001a\u00030\u0088\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R*\u0010\u0090\u0001\u001a\u00030\u008f\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R*\u0010\u0097\u0001\u001a\u00030\u0096\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R*\u0010\u009e\u0001\u001a\u00030\u009d\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001¨\u0006§\u0001"}, d2 = {"Lqn/e;", "Lcom/disney/wdpro/commons/f;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenForSSOListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/plugins/EECNavigationPlugin$b;", "Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/plugins/EECDetailPlugin$b;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/plugins/EECWebViewLifecyclePlugin$b;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenForSSOListener;", "<init>", "()V", "", "D2", "()Z", "", "t2", "H2", "Ljava/lang/Runnable;", "runnable", "L2", "(Ljava/lang/Runnable;)V", "M2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "onActivityCreated", "isLoggedIn", "G2", "(Z)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "requestTokenReadyForSSOListener", "requestTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;)V", "navigateBack", "s2", "N2", "", "A2", "()Ljava/lang/String;", "dismiss", "F2", "facilityId", "entityType", "detailFlow", "i2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "onAttach", "(Landroid/content/Context;)V", "onDetach", "onResume", "onDestroy", "k", "j", "m", "Landroid/webkit/WebView;", "webView", "url", "l", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "getAnalyticsPageName", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "trackStateTitle", "", "", "contextDataMap", "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "trackActionTitle", "onReceivedTrackActionData", "Lgo/a$a;", "event", "onFetchJwtToken", "(Lgo/a$a;)V", "E2", "B2", "C2", "sendBackButtonEvent", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;", "getOneIDAccessTokenReadyForSSOListener", "getOneIDAccessTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;)V", "entryPointId", "Ljava/lang/String;", "urlFriendlyId", "presentationType", "ageGroups", "quantities", "startDate", "endDate", "time", "deeplink", "Lqn/e$b;", "listener", "Lqn/e$b;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f;", "universalCheckoutHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "w2", "()Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "setCoordinator", "(Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;)V", "Landroid/webkit/WebView;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "Ljava/text/SimpleDateFormat;", "dateFormat", "Ljava/text/SimpleDateFormat;", "loaderContainer", "Landroid/view/View;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "isFirstLoad", "Z", "qn/e$d", "ssoTokenUpdateListener", "Lqn/e$d;", "Lin/d;", "environment", "Lin/d;", "x2", "()Lin/d;", "setEnvironment", "(Lin/d;)V", "Lin/c;", "configuration", "Lin/c;", OneIDSCALPController.USE_VERSION_2, "()Lin/c;", "setConfiguration", "(Lin/c;)V", "Lgo/a;", "universalCheckoutDataManager", "Lgo/a;", "z2", "()Lgo/a;", "setUniversalCheckoutDataManager", "(Lgo/a;)V", "Lin/e;", "commerceHybridSecretConfig", "Lin/e;", "u2", "()Lin/e;", "setCommerceHybridSecretConfig", "(Lin/e;)V", "Lkn/a;", "globalResourceManager", "Lkn/a;", "y2", "()Lkn/a;", "setGlobalResourceManager", "(Lkn/a;)V", "Companion", "a", "b", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nEnchantingExtrasFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnchantingExtrasFragment.kt\ncom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/fragment/EnchantingExtrasFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,800:1\n1#2:801\n*E\n"})
public final class e extends f implements SSOPlugin.RequestTokenForSSOListener, EECNavigationPlugin.b, EECDetailPlugin.b, WebAnalyticsPluginListener, EECWebViewLifecyclePlugin.b, SSOPlugin.GetOneIDAccessTokenForSSOListener {
    private static final String TAG = e.class.getSimpleName();
    private String ageGroups;
    public HybridCoordinator coordinator;
    private SimpleDateFormat dateFormat;
    private String deeplink;
    private String endDate;
    private String entryPointId;
    private b listener;
    private VistaRadialLoader loader;
    private View loaderContainer;
    private String presentationType;
    private String quantities;
    private SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener;
    private String startDate;
    private String time;
    private com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f universalCheckoutHelper;
    private String urlFriendlyId;
    private WebView webView;
    private boolean isFirstLoad = true;
    private final d ssoTokenUpdateListener = new d();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lqn/e$b;", "", "", "l", "()V", "r", "j", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void j();

        void l();

        void r();
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"qn/e$c", "Lv80/x$a;", "", "a", "()V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements x.a {
        c() {
        }

        public void a() {
            r activity = e.this.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"qn/e$d", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$SSOTokenUpdateListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;", "ssoPlugin", "Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;", "entryPointsConfig", "", "onTokenUpdateReady", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;)V", "onTokenUpdateSuccess", "", "error", "onTokenUpdateFailure", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Ljava/lang/String;)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements SSOPlugin.SSOTokenUpdateListener {
        d() {
        }

        public void onTokenUpdateFailure(SSOPlugin ssoPlugin, String error) {
            Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
            Intrinsics.checkNotNullParameter(error, "error");
            RAHybridLog.e(e.TAG, "onTokenUpdateFailure(): " + error);
        }

        public void onTokenUpdateReady(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
            Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
            Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
            RAHybridLog.d(e.TAG, "onTokenUpdateReady() startUrl : " + entryPointsConfig.getStartUrl());
            RAHybridLog.d(e.TAG, "Called when url redirects to /login/?returnUrl=");
        }

        public void onTokenUpdateSuccess(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
            Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
            Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
            RAHybridLog.d(e.TAG, "onTokenUpdateSuccess(): Successfully fetched token and request to load : " + entryPointsConfig.getStartUrl());
        }
    }

    private final boolean D2() {
        return this.authenticationManager.isUserAuthenticated();
    }

    private final void H2() {
        if (!this.isFirstLoad) {
            z2();
            throw null;
        }
        this.isFirstLoad = false;
        if (b0.INSTANCE.a()) {
            CookieManager.getInstance().removeAllCookies(new ValueCallback() { // from class: qn.b
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    e.I2(this.a, (Boolean) obj);
                }
            });
        } else {
            z2();
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I2(e eVar, Boolean bool) {
        eVar.z2();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J2(e eVar) {
        eVar.t2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K2(e eVar) {
        eVar.F2();
    }

    private final void L2(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            new Handler(Looper.getMainLooper()).post(runnable);
        } else {
            runnable.run();
        }
    }

    private final void M2() {
        y2();
        throw null;
    }

    private final void t2() {
        z2();
        throw null;
    }

    public final String A2() {
        String url;
        String strRemoveSuffix;
        WebView webView = this.webView;
        return (webView == null || (url = webView.getUrl()) == null || (strRemoveSuffix = StringsKt.removeSuffix(url, "/")) == null) ? "" : strRemoveSuffix;
    }

    public final boolean B2() {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            fVar = null;
        }
        return fVar.getIsConfirmationLoaded();
    }

    public final boolean C2() {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            fVar = null;
        }
        return fVar.getIsModalOpened();
    }

    public final void E2() {
        x2();
        throw null;
    }

    public void F2() {
        b bVar = this.listener;
        if (bVar != null) {
            bVar.j();
        }
    }

    public final void G2(boolean isLoggedIn) {
        if (isLoggedIn) {
            t2();
        } else {
            j();
            M2();
        }
    }

    public final void N2() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.goBack();
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECNavigationPlugin.b
    public void dismiss() {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            fVar = null;
        }
        fVar.e0(false);
        b bVar = this.listener;
        if (bVar != null) {
            bVar.l();
        }
    }

    @Override // com.disney.wdpro.commons.f
    public String getAnalyticsPageName() {
        return "";
    }

    public void getOneIDAccessTokenForSSO(SSOPlugin.GetOneIDAccessTokenReadyForSSOListener getOneIDAccessTokenReadyForSSOListener) {
        Intrinsics.checkNotNullParameter(getOneIDAccessTokenReadyForSSOListener, "getOneIDAccessTokenReadyForSSOListener");
        if (this.authenticationManager.isUserAuthenticated()) {
            getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO(this.authenticationManager.getAccessToken(), this.authenticationManager.getGuestData());
        } else {
            getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO((String) null, (String) null);
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECDetailPlugin.b
    public void i2(String facilityId, String entityType, String detailFlow) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(entityType, "entityType");
        Intrinsics.checkNotNullParameter(detailFlow, "detailFlow");
        if (!Intrinsics.areEqual("stack", this.presentationType)) {
            v2();
            throw null;
        }
        b bVar = this.listener;
        if (bVar != null) {
            bVar.r();
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECWebViewLifecyclePlugin.b
    public void j() {
        View view = this.loaderContainer;
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        View view2 = this.loaderContainer;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECWebViewLifecyclePlugin.b
    public void k() {
        View view = this.loaderContainer;
        if (view == null || view.getVisibility() != 8) {
            return;
        }
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.B();
        }
        View view2 = this.loaderContainer;
        if (view2 != null) {
            view2.setVisibility(0);
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECWebViewLifecyclePlugin.b
    public void l(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        mn.a aVar = mn.a.INSTANCE;
        u2();
        throw null;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECWebViewLifecyclePlugin.b
    public void m() {
        FragmentManager supportFragmentManager;
        String strA = m.a(getString(zm.f.cb_system_web_view_disabled));
        if (strA.length() == 0) {
            strA = getString(zm.f.system_web_view_disabled_message);
            Intrinsics.checkNotNullExpressionValue(strA, "getString(...)");
        }
        x xVarA = strA != null ? x.Companion.a(strA) : null;
        if (xVarA != null) {
            xVarA.p2(new c());
        }
        r activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || xVarA == null) {
            return;
        }
        xVarA.show(supportFragmentManager, (String) null);
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECNavigationPlugin.b
    public void navigateBack() {
        b bVar = this.listener;
        if (bVar != null) {
            bVar.r();
        }
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.getDefault());
        y2();
        throw null;
    }

    @Override // com.disney.wdpro.commons.f
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        super.onAttach(context);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((jn.b) application).a();
        throw null;
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.entryPointId = arguments.getString("ARG_ENTRY_POINT_ID");
            this.urlFriendlyId = arguments.getString("ARG_URL_FRIENDLY_ID");
            this.presentationType = arguments.getString("PRESENTATION_TYPE");
            this.ageGroups = arguments.getString("ARG_AGE_GROUPS");
            this.quantities = arguments.getString("ARG_QUANTITIES");
            this.startDate = arguments.getString("ARG_START_DATES");
            this.endDate = arguments.getString("ARG_END_DATES");
            this.time = arguments.getString("ARG_TIME");
            this.deeplink = arguments.getString("ARG_DEEPLINK");
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(zm.e.fragment_common_hybrid_with_loader, container, false);
        this.loaderContainer = viewInflate.findViewById(zm.d.commerce_hybrid_loader_container);
        this.loader = viewInflate.findViewById(zm.d.commerce_hybrid_loader);
        return viewInflate;
    }

    public void onDestroy() {
        if (b0.INSTANCE.a()) {
            sn.b bVar = sn.b.INSTANCE;
            CookieManager cookieManager = CookieManager.getInstance();
            Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
            bVar.b(cookieManager);
        }
        super.onDestroy();
    }

    public void onDetach() {
        super.onDetach();
        this.listener = null;
    }

    @Subscribe
    public final void onFetchJwtToken(go.a.C0078a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        H2();
    }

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

    public void onReceivedTrackStateData(WebAnalyticsPlugin webAnalyticsPlugin, String trackStateTitle, Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (contextDataMap == null || trackStateTitle == null || trackStateTitle.length() == 0) {
            return;
        }
        for (Map.Entry<String, Object> entry : contextDataMap.entrySet()) {
            entry.setValue(entry.getValue().toString());
        }
        this.analyticsHelper.d(trackStateTitle, Reflection.getOrCreateKotlinClass(e.class).getSimpleName(), contextDataMap);
    }

    @Override // com.disney.wdpro.commons.f
    public void onResume() {
        super.onResume();
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            fVar = null;
        }
        fVar.l0();
    }

    public void requestTokenForSSO(SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener) {
        RAHybridLog.d(TAG, "Called tokenForSSO");
        this.requestTokenReadyForSSOListener = requestTokenReadyForSSOListener;
        if (D2() && this.authenticationManager.getTrustLevel().isHigh()) {
            L2(new Runnable() { // from class: qn.c
                @Override // java.lang.Runnable
                public final void run() {
                    e.J2(this.a);
                }
            });
        } else {
            L2(new Runnable() { // from class: qn.d
                @Override // java.lang.Runnable
                public final void run() {
                    e.K2(this.a);
                }
            });
        }
    }

    public final boolean s2() {
        WebView webView = this.webView;
        if (webView != null) {
            return webView.canGoBack();
        }
        return false;
    }

    public final void sendBackButtonEvent() {
        HybridFragment hybridFragment = w2().getHybridFragment();
        if (hybridFragment != null) {
            hybridFragment.sendBackButtonEvent();
        }
    }

    public final in.e u2() {
        Intrinsics.throwUninitializedPropertyAccessException("commerceHybridSecretConfig");
        return null;
    }

    public final in.c v2() {
        Intrinsics.throwUninitializedPropertyAccessException("configuration");
        return null;
    }

    public final HybridCoordinator w2() {
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator != null) {
            return hybridCoordinator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("coordinator");
        return null;
    }

    public final in.d x2() {
        Intrinsics.throwUninitializedPropertyAccessException("environment");
        return null;
    }

    public final kn.a y2() {
        Intrinsics.throwUninitializedPropertyAccessException("globalResourceManager");
        return null;
    }

    public final go.a z2() {
        Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutDataManager");
        return null;
    }
}
