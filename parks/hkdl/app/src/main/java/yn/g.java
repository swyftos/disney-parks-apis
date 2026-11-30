package yn;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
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
import com.disney.hkdlreservation.analytics.AnalyticsConstants;
import com.disney.id.android.OneIDSCALPController;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketModsHybridNavigationPlugin;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketSalesHybridNavigationPlugin;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketSalesHybridWebViewLifecyclePlugin;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.widget.AnimatedFloatingButton;
import com.squareup.otto.Subscribe;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import v80.x;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u009a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n*\u0002\u0097\u0001\u0018\u0000 ¯\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0004°\u0001±\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\nJ-\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u0015\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u000b¢\u0006\u0004\b&\u0010\rJ\r\u0010'\u001a\u00020\u000e¢\u0006\u0004\b'\u0010\nJ\r\u0010)\u001a\u00020(¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000eH\u0016¢\u0006\u0004\b+\u0010\nJ\u000f\u0010,\u001a\u00020\u000eH\u0016¢\u0006\u0004\b,\u0010\nJ\u0019\u0010.\u001a\u00020\u000e2\b\u0010-\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\u000e2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u000eH\u0016¢\u0006\u0004\b4\u0010\nJ\u000f\u00105\u001a\u00020\u000eH\u0016¢\u0006\u0004\b5\u0010\nJ)\u0010;\u001a\u00020\u000e2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u0002062\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u000eH\u0016¢\u0006\u0004\b=\u0010\nJ\u000f\u0010>\u001a\u00020\u000eH\u0016¢\u0006\u0004\b>\u0010\nJ\u000f\u0010?\u001a\u00020\u000eH\u0016¢\u0006\u0004\b?\u0010\nJ\u000f\u0010@\u001a\u00020\u000eH\u0016¢\u0006\u0004\b@\u0010\nJ\u001f\u0010D\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020(H\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020(H\u0016¢\u0006\u0004\bF\u0010*J7\u0010M\u001a\u00020\u000e2\u0006\u0010H\u001a\u00020G2\b\u0010I\u001a\u0004\u0018\u00010(2\u0014\u0010L\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020K\u0018\u00010JH\u0016¢\u0006\u0004\bM\u0010NJ7\u0010P\u001a\u00020\u000e2\u0006\u0010H\u001a\u00020G2\b\u0010O\u001a\u0004\u0018\u00010(2\u0014\u0010L\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020K\u0018\u00010JH\u0016¢\u0006\u0004\bP\u0010NJ\u0017\u0010S\u001a\u00020\u000e2\u0006\u0010R\u001a\u00020QH\u0007¢\u0006\u0004\bS\u0010TJ\r\u0010U\u001a\u00020(¢\u0006\u0004\bU\u0010*J\r\u0010V\u001a\u00020\u000b¢\u0006\u0004\bV\u0010\rJ\r\u0010W\u001a\u00020\u000b¢\u0006\u0004\bW\u0010\rJ\r\u0010X\u001a\u00020\u000e¢\u0006\u0004\bX\u0010\nJ\r\u0010Y\u001a\u00020\u000e¢\u0006\u0004\bY\u0010\nJ\u0015\u0010\\\u001a\n\u0018\u00010Zj\u0004\u0018\u0001`[¢\u0006\u0004\b\\\u0010]J\u0017\u0010_\u001a\u00020\u000e2\u0006\u0010^\u001a\u00020\u000bH\u0016¢\u0006\u0004\b_\u0010!J\r\u0010`\u001a\u00020\u000e¢\u0006\u0004\b`\u0010\nJ\u0017\u0010c\u001a\u00020\u000e2\u0006\u0010b\u001a\u00020aH\u0016¢\u0006\u0004\bc\u0010dR\u0018\u0010e\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010h\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\"\u0010k\u001a\u00020j8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\"\u0010r\u001a\u00020q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\u0016\u0010y\u001a\u00020x8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010zR$\u0010|\u001a\u00020{8\u0006@\u0006X\u0086.¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0019\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bB\u0010\u0082\u0001R\u0019\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b#\u0010\u0083\u0001R\u001c\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001b\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R!\u0010\u008c\u0001\u001a\n\u0018\u00010Zj\u0004\u0018\u0001`[8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001a\u0010\u0092\u0001\u001a\u00030\u0091\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0018\u0010\u0094\u0001\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010fR\u0019\u0010\u0095\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u0098\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R*\u0010\u009b\u0001\u001a\u00030\u009a\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R*\u0010¢\u0001\u001a\u00030¡\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R*\u0010©\u0001\u001a\u00030¨\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001¨\u0006²\u0001"}, d2 = {"Lyn/g;", "Lcom/disney/wdpro/commons/f;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenForSSOListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridNavigationPlugin$b;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridWebViewLifecyclePlugin$b;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f$d;", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketModsHybridNavigationPlugin$b;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenForSSOListener;", "<init>", "()V", "", "I2", "()Z", "", "w2", "N2", "T2", "S2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "onActivityCreated", "isLoggedIn", "M2", "(Z)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "requestTokenReadyForSSOListener", "requestTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;)V", OneIDSCALPController.USE_VERSION_2, "V2", "", "F2", "()Ljava/lang/String;", "dismiss", "K2", AnalyticsConstants.tag.PAGE_NAME, "P1", "(Ljava/lang/String;)V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "onAttach", "(Landroid/content/Context;)V", "onDetach", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "k", "j", "m", "Landroid/webkit/WebView;", "webView", "url", "l", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "getAnalyticsPageName", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "trackStateTitle", "", "", "contextDataMap", "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "trackActionTitle", "onReceivedTrackActionData", "Lgo/a$a;", "event", "onFetchJwtToken", "(Lgo/a$a;)V", "x2", "G2", "H2", "sendBackButtonEvent", "R2", "Ljava/lang/Error;", "Lkotlin/Error;", "D2", "()Ljava/lang/Error;", "open", "z0", "J2", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;", "getOneIDAccessTokenReadyForSSOListener", "getOneIDAccessTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;)V", "entryPointId", "Ljava/lang/String;", "Lyn/g$b;", "listener", "Lyn/g$b;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "C2", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lbp/a;", "appVersionUtils", "Lbp/a;", "y2", "()Lbp/a;", "setAppVersionUtils", "(Lbp/a;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f;", "universalCheckoutHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "A2", "()Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "setCoordinator", "(Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;)V", "Landroid/webkit/WebView;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "Ljava/text/SimpleDateFormat;", "dateFormat", "Ljava/text/SimpleDateFormat;", "loaderContainer", "Landroid/view/View;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "salesChatErrorInformation", "Ljava/lang/Error;", "Lcom/disney/wdpro/support/widget/AnimatedFloatingButton;", "chatButton", "Lcom/disney/wdpro/support/widget/AnimatedFloatingButton;", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridNavigationPlugin;", "navigationPlugin", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridNavigationPlugin;", "analyticsPageName", "isFirstLoad", "Z", "yn/g$d", "ssoTokenUpdateListener", "Lyn/g$d;", "Lgo/a;", "universalCheckoutDataManager", "Lgo/a;", "E2", "()Lgo/a;", "setUniversalCheckoutDataManager", "(Lgo/a;)V", "Lin/e;", "commerceHybridSecretConfig", "Lin/e;", "z2", "()Lin/e;", "setCommerceHybridSecretConfig", "(Lin/e;)V", "Lkn/a;", "globalResourceManager", "Lkn/a;", "B2", "()Lkn/a;", "setGlobalResourceManager", "(Lkn/a;)V", "Companion", "a", "b", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTicketSalesHybridFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TicketSalesHybridFragment.kt\ncom/disney/wdpro/commerce_hybrid_ui/ticket_sales/fragment/TicketSalesHybridFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,724:1\n1#2:725\n*E\n"})
public final class g extends com.disney.wdpro.commons.f implements SSOPlugin.RequestTokenForSSOListener, TicketSalesHybridNavigationPlugin.b, WebAnalyticsPluginListener, TicketSalesHybridWebViewLifecyclePlugin.b, com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f.d, TicketModsHybridNavigationPlugin.b, SSOPlugin.GetOneIDAccessTokenForSSOListener {
    private static final String TAG = g.class.getSimpleName();

    @Inject
    public bp.a appVersionUtils;
    private AnimatedFloatingButton chatButton;
    public HybridCoordinator coordinator;
    private SimpleDateFormat dateFormat;
    private String entryPointId;
    private b listener;
    private VistaRadialLoader loader;
    private View loaderContainer;
    private TicketSalesHybridNavigationPlugin navigationPlugin;

    @Inject
    public RemoteConfiguration remoteConfiguration;
    private SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener;
    private Error salesChatErrorInformation;
    private com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f universalCheckoutHelper;
    private WebView webView;
    private String analyticsPageName = "";
    private boolean isFirstLoad = true;
    private final d ssoTokenUpdateListener = new d();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lyn/g$b;", "", "", "l", "()V", "j", "p1", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void j();

        void l();

        void p1();
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"yn/g$c", "Lv80/x$a;", "", "a", "()V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements x.a {
        c() {
        }

        public void a() {
            r activity = g.this.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"yn/g$d", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$SSOTokenUpdateListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;", "ssoPlugin", "Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;", "entryPointsConfig", "", "onTokenUpdateReady", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;)V", "onTokenUpdateSuccess", "", "error", "onTokenUpdateFailure", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Ljava/lang/String;)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements SSOPlugin.SSOTokenUpdateListener {
        d() {
        }

        public void onTokenUpdateFailure(SSOPlugin ssoPlugin, String error) {
            Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
            Intrinsics.checkNotNullParameter(error, "error");
            RAHybridLog.e(g.TAG, "onTokenUpdateFailure(): " + error);
            g.this.j();
        }

        public void onTokenUpdateReady(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
            Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
            Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
            RAHybridLog.d(g.TAG, "onTokenUpdateReady() startUrl : " + entryPointsConfig.getStartUrl());
            RAHybridLog.d(g.TAG, "Called when url redirects to /login/?returnUrl=");
            com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = g.this.universalCheckoutHelper;
            if (fVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
                fVar = null;
            }
            fVar.x();
        }

        public void onTokenUpdateSuccess(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
            Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
            Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
            RAHybridLog.d(g.TAG, "onTokenUpdateSuccess(): Successfully fetched token and request to load : " + entryPointsConfig.getStartUrl());
            com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = g.this.universalCheckoutHelper;
            if (fVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
                fVar = null;
            }
            fVar.x();
        }
    }

    private final boolean I2() {
        return this.authenticationManager.isUserAuthenticated();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L2(g gVar, View view) {
        b bVar = gVar.listener;
        if (bVar != null) {
            bVar.p1();
        }
    }

    private final void N2() {
        if (!this.isFirstLoad) {
            zn.c cVar = zn.c.INSTANCE;
            E2();
            throw null;
        }
        this.isFirstLoad = false;
        if (b0.INSTANCE.a()) {
            CookieManager.getInstance().removeAllCookies(new ValueCallback() { // from class: yn.c
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    g.O2(this.a, (Boolean) obj);
                }
            });
        } else {
            zn.c cVar2 = zn.c.INSTANCE;
            E2();
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O2(g gVar, Boolean bool) {
        zn.c cVar = zn.c.INSTANCE;
        gVar.E2();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P2(g gVar) {
        gVar.w2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q2(g gVar) {
        gVar.K2();
    }

    private final void S2() {
        B2();
        throw null;
    }

    private final void T2() {
        if (this.chatButton == null) {
            return;
        }
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            fVar = null;
        }
        if (fVar.getIsModalOpened()) {
            AnimatedFloatingButton animatedFloatingButton = this.chatButton;
            if (animatedFloatingButton != null) {
                animatedFloatingButton.setVisibility(8);
                return;
            }
            return;
        }
        AnimatedFloatingButton animatedFloatingButton2 = this.chatButton;
        if (animatedFloatingButton2 != null) {
            animatedFloatingButton2.setVisibility(0);
        }
        zn.c.INSTANCE.d(new Runnable() { // from class: yn.b
            @Override // java.lang.Runnable
            public final void run() {
                g.U2(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U2(g gVar) {
        AnimatedFloatingButton animatedFloatingButton = gVar.chatButton;
        if (animatedFloatingButton != null) {
            animatedFloatingButton.p();
        }
        AnimatedFloatingButton animatedFloatingButton2 = gVar.chatButton;
        if (animatedFloatingButton2 != null) {
            animatedFloatingButton2.bringToFront();
        }
    }

    private final void w2() {
        E2();
        throw null;
    }

    public final HybridCoordinator A2() {
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator != null) {
            return hybridCoordinator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("coordinator");
        return null;
    }

    public final kn.a B2() {
        Intrinsics.throwUninitializedPropertyAccessException("globalResourceManager");
        return null;
    }

    public final RemoteConfiguration C2() {
        RemoteConfiguration remoteConfiguration = this.remoteConfiguration;
        if (remoteConfiguration != null) {
            return remoteConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteConfiguration");
        return null;
    }

    /* JADX INFO: renamed from: D2, reason: from getter */
    public final Error getSalesChatErrorInformation() {
        return this.salesChatErrorInformation;
    }

    public final go.a E2() {
        Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutDataManager");
        return null;
    }

    public final String F2() {
        String url;
        String strRemoveSuffix;
        WebView webView = this.webView;
        return (webView == null || (url = webView.getUrl()) == null || (strRemoveSuffix = StringsKt.removeSuffix(url, "/")) == null) ? "" : strRemoveSuffix;
    }

    public final boolean G2() {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            fVar = null;
        }
        return fVar.getIsConfirmationLoaded();
    }

    public final boolean H2() {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            fVar = null;
        }
        return fVar.getIsModalOpened();
    }

    public final void J2() {
        TicketSalesHybridNavigationPlugin ticketSalesHybridNavigationPlugin = this.navigationPlugin;
        if (ticketSalesHybridNavigationPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationPlugin");
            ticketSalesHybridNavigationPlugin = null;
        }
        ticketSalesHybridNavigationPlugin.c();
    }

    public void K2() {
        b bVar = this.listener;
        if (bVar != null) {
            bVar.j();
        }
    }

    public final void M2(boolean isLoggedIn) {
        if (isLoggedIn) {
            w2();
        } else {
            j();
            S2();
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketSalesHybridNavigationPlugin.b
    public void P1(String pageName) {
        if (pageName != null) {
            this.analyticsPageName = pageName;
        }
    }

    public final void R2() {
        TicketSalesHybridNavigationPlugin ticketSalesHybridNavigationPlugin = this.navigationPlugin;
        if (ticketSalesHybridNavigationPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationPlugin");
            ticketSalesHybridNavigationPlugin = null;
        }
        ticketSalesHybridNavigationPlugin.d();
    }

    public final void V2() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.goBack();
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketSalesHybridNavigationPlugin.b, com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketModsHybridNavigationPlugin.b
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
        return this.analyticsPageName;
    }

    public void getOneIDAccessTokenForSSO(SSOPlugin.GetOneIDAccessTokenReadyForSSOListener getOneIDAccessTokenReadyForSSOListener) {
        Intrinsics.checkNotNullParameter(getOneIDAccessTokenReadyForSSOListener, "getOneIDAccessTokenReadyForSSOListener");
        if (this.authenticationManager.isUserAuthenticated()) {
            getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO(this.authenticationManager.getAccessToken(), this.authenticationManager.getGuestData());
        } else {
            getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO((String) null, (String) null);
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketSalesHybridWebViewLifecyclePlugin.b
    public void j() {
        View view = this.loaderContainer;
        if (view != null && view.getVisibility() == 0) {
            VistaRadialLoader vistaRadialLoader = this.loader;
            if (vistaRadialLoader != null) {
                vistaRadialLoader.stop();
            }
            View view2 = this.loaderContainer;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        T2();
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketSalesHybridWebViewLifecyclePlugin.b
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

    @Override // com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketSalesHybridWebViewLifecyclePlugin.b
    public void l(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        mn.a aVar = mn.a.INSTANCE;
        z2();
        throw null;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketSalesHybridWebViewLifecyclePlugin.b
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

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.getDefault());
        B2();
        throw null;
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != -1) {
            return;
        }
        E2();
        throw null;
    }

    @Override // com.disney.wdpro.commons.f
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        super.onAttach(context);
        r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNull(rVarRequireActivity);
        ComponentCallbacks2 application = rVarRequireActivity.getApplication();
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
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(zm.e.fragment_ticket_sales_android_hybrid, container, false);
        this.loaderContainer = viewInflate.findViewById(zm.d.commerce_hybrid_loader_container);
        this.loader = viewInflate.findViewById(zm.d.commerce_hybrid_loader);
        if (StringsKt.equals("ticket-sales-entry-point", this.entryPointId, true) && y2().b(RemoteConfigurationKt.getAsString(C2(), "minAppVersionForTicketSalesMobileSalesChat"), false)) {
            AnimatedFloatingButton animatedFloatingButtonFindViewById = viewInflate.findViewById(zm.d.ticket_sales_chat_button);
            this.chatButton = animatedFloatingButtonFindViewById;
            if (animatedFloatingButtonFindViewById != null) {
                animatedFloatingButtonFindViewById.setVisibility(0);
                animatedFloatingButtonFindViewById.o(getString(zm.f.animated_chat_button_chat_text), new View.OnClickListener() { // from class: yn.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        g.L2(this.a, view);
                    }
                });
                animatedFloatingButtonFindViewById.q();
            }
        }
        return viewInflate;
    }

    public void onDestroy() {
        if (b0.INSTANCE.a()) {
            zn.c cVar = zn.c.INSTANCE;
            CookieManager cookieManager = CookieManager.getInstance();
            Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
            cVar.b(cookieManager);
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
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            fVar = null;
        }
        fVar.x();
        N2();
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
        this.analyticsHelper.d(trackStateTitle, Reflection.getOrCreateKotlinClass(g.class).getSimpleName(), contextDataMap);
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
        T2();
    }

    public void requestTokenForSSO(SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener) {
        RAHybridLog.d(TAG, "Called tokenForSSO");
        this.requestTokenReadyForSSOListener = requestTokenReadyForSSOListener;
        if (I2() && this.authenticationManager.getTrustLevel().isHigh()) {
            zn.c.INSTANCE.d(new Runnable() { // from class: yn.e
                @Override // java.lang.Runnable
                public final void run() {
                    g.P2(this.a);
                }
            });
        } else {
            zn.c.INSTANCE.d(new Runnable() { // from class: yn.f
                @Override // java.lang.Runnable
                public final void run() {
                    g.Q2(this.a);
                }
            });
        }
    }

    public final void sendBackButtonEvent() {
        if (A2() == null || A2().getHybridFragment() == null) {
            return;
        }
        A2().getHybridFragment().sendBackButtonEvent();
    }

    public final boolean v2() {
        WebView webView = this.webView;
        if (webView != null) {
            return webView.canGoBack();
        }
        return false;
    }

    public final String x2() {
        return this.analyticsPageName;
    }

    public final bp.a y2() {
        bp.a aVar = this.appVersionUtils;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appVersionUtils");
        return null;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f.d
    public void z0(boolean open) {
        T2();
    }

    public final in.e z2() {
        Intrinsics.throwUninitializedPropertyAccessException("commerceHybridSecretConfig");
        return null;
    }
}
