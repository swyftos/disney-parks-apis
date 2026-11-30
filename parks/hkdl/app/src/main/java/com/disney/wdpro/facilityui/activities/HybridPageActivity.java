package com.disney.wdpro.facilityui.activities;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import bp.b0;
import bp.l;
import com.disney.id.android.OneIDSCALPController;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.facilityui.activities.HybridPageActivity;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.activities.n;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.accesscontrol.AccessControlPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.cookie.CookiePlugin;
import com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import gu.y;
import java.net.HttpCookie;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ls.f2;
import ls.j2;
import ls.l2;
import ls.n2;
import qm.j;
import qm.r;
import r80.d;
import r80.g;
import r80.h;
import r80.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0016\u0018\u0000 \u008a\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002\u008b\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u0007J\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0007J\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u001a2\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010 H\u0014¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\bH\u0014¢\u0006\u0004\b$\u0010\u0007J\u000f\u0010%\u001a\u00020\bH\u0014¢\u0006\u0004\b%\u0010\u0007J#\u0010)\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010(\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b)\u0010*J#\u0010-\u001a\u00020\b2\b\u0010+\u001a\u0004\u0018\u00010&2\b\u0010,\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b-\u0010*J#\u0010.\u001a\u00020\b2\b\u0010+\u001a\u0004\u0018\u00010&2\b\u0010,\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b.\u0010*J\u001f\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020/2\u0006\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00103\u001a\u00020\b2\u0006\u00100\u001a\u00020/2\u0006\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b3\u00102J'\u00105\u001a\u00020\b2\u0006\u00100\u001a\u00020/2\u0006\u00104\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b5\u00106J'\u00108\u001a\u00020\b2\u0006\u00100\u001a\u00020/2\u0006\u00107\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b8\u00109J'\u0010;\u001a\u00020\b2\u0006\u00100\u001a\u00020/2\u0006\u0010:\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b;\u00106J/\u0010>\u001a\u00020\b2\u0006\u00100\u001a\u00020/2\u0006\u0010<\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\bH\u0016¢\u0006\u0004\b@\u0010\u0007J7\u0010C\u001a\u00020\b2\u0006\u00100\u001a\u00020/2\u0006\u0010A\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\bC\u0010DJ7\u0010H\u001a\u00020\b2\u0006\u0010F\u001a\u00020E2\b\u0010G\u001a\u0004\u0018\u00010\u00132\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0016¢\u0006\u0004\bH\u0010IJ7\u0010K\u001a\u00020\b2\u0006\u0010F\u001a\u00020E2\b\u0010J\u001a\u0004\u0018\u00010\u00132\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0016¢\u0006\u0004\bK\u0010IJ\u0019\u0010M\u001a\u00020\b2\b\u0010L\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\bM\u0010\u0016J\u0019\u0010N\u001a\u00020\b2\b\u0010L\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\bN\u0010\u0016J\u000f\u0010O\u001a\u00020\bH\u0016¢\u0006\u0004\bO\u0010\u0007J\u001d\u0010S\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020R0Q0PH\u0016¢\u0006\u0004\bS\u0010TJ\u0015\u0010V\u001a\b\u0012\u0004\u0012\u00020U0PH\u0016¢\u0006\u0004\bV\u0010TJ\u0017\u0010Y\u001a\u00020\b2\u0006\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\bH\u0016¢\u0006\u0004\b[\u0010\u0007R\"\u0010]\u001a\u00020\\8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010d\u001a\u00020c8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010j\u001a\u00020c8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bj\u0010e\u001a\u0004\bk\u0010g\"\u0004\bl\u0010iR\"\u0010m\u001a\u00020c8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bm\u0010e\u001a\u0004\bn\u0010g\"\u0004\bo\u0010iR\u0016\u0010q\u001a\u00020p8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010rR\u001d\u0010w\u001a\u0004\u0018\u00010\u00138TX\u0094\u0084\u0002¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR\u0016\u0010x\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010z\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010|\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010{R#\u0010}\u001a\u00020\n8\u0004@\u0004X\u0084\u000e¢\u0006\u0013\n\u0004\b}\u0010{\u001a\u0004\b~\u0010\u007f\"\u0005\b\u0080\u0001\u0010\rR&\u0010X\u001a\u00020W8\u0004@\u0004X\u0084.¢\u0006\u0016\n\u0005\bX\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0005\b\u0084\u0001\u0010ZR&\u0010\u0085\u0001\u001a\u00020\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010y\u001a\u0005\b\u0086\u0001\u0010v\"\u0005\b\u0087\u0001\u0010\u0016R\u0016\u0010\u0089\u0001\u001a\u00020\u001d8TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b\u0088\u0001\u0010\u001f¨\u0006\u008c\u0001"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/HybridPageActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/accesscontrol/AccessControlPlugin$AccessControlPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/pageEvents/PageEventsPlugin$PageEventsPluginListener;", "<init>", "()V", "", "o2", "", "isVisible", "C2", "(Z)V", "U1", "x2", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "getHybridWebConfig", "()Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "", FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP, "p2", "(Ljava/lang/String;)V", "", "", "contextData", "", "r2", "(Ljava/util/Map;)Ljava/util/Map;", "", "getLayoutResourceId", "()I", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "Lcom/wdpr/ee/ra/rahybrid/plugin/accesscontrol/AccessControlPlugin;", "accessControlPlugin", "url", "onIntentRequireOpeningForURL", "(Lcom/wdpr/ee/ra/rahybrid/plugin/accesscontrol/AccessControlPlugin;Ljava/lang/String;)V", "p0", "p1", "onFailAccessWhitelistForURL", "onFailIntentWhitelistForURL", "Landroid/webkit/WebView;", "webView", "onStart", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "onFinish", "progressValue", "onLoading", "(Landroid/webkit/WebView;ILjava/lang/String;)V", "jsonResponse", "onReady", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "cancelType", "onCancel", "timeoutType", ResortConfigurationModel.MB_DESC_KEY, "onTimeout", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "onDisabled", "errorType", "errorCode", "onError", "(Landroid/webkit/WebView;IILjava/lang/String;Ljava/lang/String;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "trackState", "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "trackAction", "onReceivedTrackActionData", "commandParameters", "didReceiveClose", "didReceiveError", "B2", "", "Ljava/lang/Class;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "y2", "()Ljava/util/List;", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "z2", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "hybridCoordinator", "A2", "(Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;)V", "n2", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "i2", "()Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", OneIDSCALPController.USE_VERSION_2, "(Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;)V", "Landroid/view/View;", "loaderContainer", "Landroid/view/View;", "j2", "()Landroid/view/View;", "w2", "(Landroid/view/View;)V", "errorView", "f2", "t2", "containerHybridWeb", "c2", "s2", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/commons/monitor/v;", "pageUrl$delegate", "Lkotlin/Lazy;", "getPageUrl", "()Ljava/lang/String;", "pageUrl", "pageTitle", "Ljava/lang/String;", "hidePageTitle", "Z", "isPageLoadError", "isPageReady", "l2", "()Z", "setPageReady", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "g2", "()Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "u2", "analyticsStateName", "getAnalyticsStateName", "setAnalyticsStateName", "getContentContainerId", "contentContainerId", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHybridPageActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HybridPageActivity.kt\ncom/disney/wdpro/facilityui/activities/HybridPageActivity\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,396:1\n466#2:397\n415#2:398\n1266#3,4:399\n*S KotlinDebug\n*F\n+ 1 HybridPageActivity.kt\ncom/disney/wdpro/facilityui/activities/HybridPageActivity\n*L\n363#1:397\n363#1:398\n363#1:399,4\n*E\n"})
public class HybridPageActivity extends f implements WebViewLifecyclePluginListener, AccessControlPlugin.AccessControlPluginListener, WebAnalyticsPluginListener, PageEventsPlugin.PageEventsPluginListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    protected View containerHybridWeb;
    protected View errorView;
    private boolean hidePageTitle;
    protected HybridCoordinator hybridCoordinator;
    private boolean isPageLoadError;
    private boolean isPageReady;
    protected VistaRadialLoader loader;
    protected View loaderContainer;
    private String pageTitle;
    private v reachabilityMonitor;

    /* JADX INFO: renamed from: pageUrl$delegate, reason: from kotlin metadata */
    private final Lazy pageUrl = LazyKt.lazy(new Function0() { // from class: ms.i
        public final Object invoke() {
            return HybridPageActivity.q2(this.a);
        }
    });
    private String analyticsStateName = "content/hybridpage";

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.activities.HybridPageActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/HybridPageActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "", "pageUrl", "pageTitle", "", "hidePageTitle", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Landroid/content/Intent;", "PAGE_URl_PARAM", "Ljava/lang/String;", "TITlE_PARAM", "HIDE_TITLE_PARAM", "ENTRY_ID", "DEFAULT_TITLE", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JvmOverloads
        public final Intent a(Context context, String pageUrl, String pageTitle, Boolean hidePageTitle) {
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
            Intent intent = new Intent(context, (Class<?>) HybridPageActivity.class);
            intent.putExtra("pageUrl", pageUrl);
            if (pageTitle == null) {
                pageTitle = "";
            }
            intent.putExtra("title", pageTitle);
            intent.putExtra("hideTitle", hidePageTitle != null ? hidePageTitle.booleanValue() : false);
            return intent;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/disney/wdpro/facilityui/activities/HybridPageActivity$b", "Landroidx/fragment/app/FragmentManager$m;", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroidx/fragment/app/Fragment;", "f", "Landroid/view/View;", UXProxyConstants.DeviceCapabilities.VERSION_KEY, "Landroid/os/Bundle;", "savedInstanceState", "", "m", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends FragmentManager.m {
        b() {
        }

        public void m(FragmentManager fm2, Fragment f, View v, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(fm2, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            Intrinsics.checkNotNullParameter(v, UXProxyConstants.DeviceCapabilities.VERSION_KEY);
            super.m(fm2, f, v, savedInstanceState);
            if (f instanceof HybridFragment) {
                HybridPageActivity.this.g2().load("access", MapsKt.emptyMap());
            }
        }
    }

    private final void C2(boolean isVisible) {
        if (isVisible) {
            j2().setVisibility(0);
            i2().B();
        } else {
            j2().setVisibility(8);
            i2().stop();
        }
        f2().setVisibility(8);
        c2().setVisibility(0);
    }

    private final void U1() {
        l.Companion companion = l.INSTANCE;
        String string = getResources().getString(n2.hybrid_web_loader);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String strC = companion.c(string);
        i2().q(new g("genie_loader.json", new i(strC, strC, Integer.valueOf(f2.black)), h.LARGE, r80.f.STACKED, d.LOTTIE, new Function0() { // from class: ms.j
            public final Object invoke() {
                return HybridPageActivity.W1();
            }
        }, new Function0() { // from class: ms.k
            public final Object invoke() {
                return HybridPageActivity.Y1();
            }
        }), new r80.a("HybridPageLoad_" + getPageUrl(), getClass().getSimpleName(), r.c.SHIELD, r.b.FULL, MapsKt.emptyMap()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W1() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y1() {
        return Unit.INSTANCE;
    }

    @JvmStatic
    @JvmOverloads
    public static final Intent Z1(Context context, String str, String str2, Boolean bool) {
        return INSTANCE.a(context, str, str2, bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final HybridWebConfig getHybridWebConfig() {
        HybridWebConfig hybridWebConfig = new HybridWebConfig();
        EntryPointsConfig entryPointsConfig = new EntryPointsConfig();
        entryPointsConfig.setId("access");
        entryPointsConfig.setStartUrl(getPageUrl());
        PluginConfig pluginConfig = new PluginConfig();
        pluginConfig.setId("AccessControlPlugin");
        y.Companion companion = y.INSTANCE;
        pluginConfig.setConfig(MapsKt.mapOf(new Pair[]{TuplesKt.to("access", companion.b(this)), TuplesKt.to("intent", companion.c(this))}));
        hybridWebConfig.setId("access-control");
        hybridWebConfig.setEntryPoints(CollectionsKt.listOf(entryPointsConfig));
        List listMutableListOf = CollectionsKt.mutableListOf(new PluginConfig[]{pluginConfig});
        listMutableListOf.addAll(z2());
        hybridWebConfig.setPlugins(CollectionsKt.toList(listMutableListOf));
        return hybridWebConfig;
    }

    private final void o2() {
        this.isPageReady = true;
        C2(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void p2(String deepLink) {
        if (deepLink != null) {
            this.navigator.t(Uri.parse(deepLink)).navigate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String q2(HybridPageActivity hybridPageActivity) {
        return hybridPageActivity.getIntent().getStringExtra("pageUrl");
    }

    private final Map<String, String> r2(Map<String, Object> contextData) {
        if (contextData == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(contextData.size()));
        Iterator<T> it = contextData.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), entry.getValue().toString());
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void x2() {
        List listListOf = CollectionsKt.listOf(new HttpCookie("advancedFinder", "true"));
        List listMutableListOf = CollectionsKt.mutableListOf(new Class[]{CookiePlugin.class, WebAnalyticsPlugin.class});
        listMutableListOf.addAll(y2());
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(this, getHybridWebConfig(), CollectionsKt.toList(listMutableListOf), listListOf);
        Intrinsics.checkNotNullExpressionValue(hybridCoordinatorMakeCoordinator, "makeCoordinator(...)");
        u2(hybridCoordinatorMakeCoordinator);
        g2().getWebViewLifecyclePlugin().setWebViewLifecyclePluginListener(new v80.v(this, (String) null, this, 2, (DefaultConstructorMarker) null));
        g2().getWebAnalyticsPlugin().setWebAnalyticsPluginListener(this);
        g2().getPageEventsPlugin().setPageEventsPluginListener(this);
        A2(g2());
        AccessControlPlugin accessControlPlugin = g2().getAccessControlPlugin();
        Intrinsics.checkNotNullExpressionValue(accessControlPlugin, "getAccessControlPlugin(...)");
        accessControlPlugin.setActivity(this);
        accessControlPlugin.setAccessControlPluginListener(this);
    }

    public void A2(HybridCoordinator hybridCoordinator) {
        Intrinsics.checkNotNullParameter(hybridCoordinator, "hybridCoordinator");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void B2() {
        j jVar = this.analyticsHelper;
        String str = this.analyticsStateName;
        String simpleName = getClass().getSimpleName();
        Map<String, String> mapO = this.analyticsHelper.o();
        Intrinsics.checkNotNull(mapO);
        mapO.put("page.url", getPageUrl());
        String str2 = this.pageTitle;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageTitle");
            str2 = null;
        }
        mapO.put("page.title", str2);
        Unit unit = Unit.INSTANCE;
        jVar.d(str, simpleName, mapO);
    }

    protected final View c2() {
        View view = this.containerHybridWeb;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("containerHybridWeb");
        return null;
    }

    public void didReceiveClose(String commandParameters) {
        finish();
    }

    public void didReceiveError(String commandParameters) {
    }

    protected final View f2() {
        View view = this.errorView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("errorView");
        return null;
    }

    protected final HybridCoordinator g2() {
        HybridCoordinator hybridCoordinator = this.hybridCoordinator;
        if (hybridCoordinator != null) {
            return hybridCoordinator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hybridCoordinator");
        return null;
    }

    protected int getContentContainerId() {
        return j2.container;
    }

    public int getLayoutResourceId() {
        return l2.activity_hybrid_page;
    }

    protected String getPageUrl() {
        return (String) this.pageUrl.getValue();
    }

    protected final VistaRadialLoader i2() {
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader != null) {
            return vistaRadialLoader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loader");
        return null;
    }

    protected final View j2() {
        View view = this.loaderContainer;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loaderContainer");
        return null;
    }

    /* JADX INFO: renamed from: l2, reason: from getter */
    protected final boolean getIsPageReady() {
        return this.isPageReady;
    }

    public void n2() {
        this.isPageLoadError = true;
        j2().setVisibility(8);
        i2().stop();
        f2().setVisibility(0);
        c2().setVisibility(8);
    }

    public void onCancel(WebView webView, int cancelType, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Object applicationContext = getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.facilityui.FacilityUIComponentProvider");
        v vVarB = ((ls.b) applicationContext).k().b();
        Intrinsics.checkNotNullExpressionValue(vVarB, "getReachabilityMonitor(...)");
        this.reachabilityMonitor = vVarB;
        String pageUrl = getPageUrl();
        if (pageUrl == null || pageUrl.length() == 0) {
            this.crashHelper.recordHandledException(new Exception("Unable to load the hybrid page, the activity couldn't get the page url."));
            finish();
        }
        String stringExtra = getIntent().getStringExtra("title");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.pageTitle = stringExtra;
        this.hidePageTitle = getIntent().getBooleanExtra("hideTitle", false);
        x2();
        String str = null;
        if (getType() == com.disney.wdpro.aligator.d.STACK) {
            if (this.hidePageTitle) {
                getStackComponent().hideHeaderNoAnimation();
            } else {
                n stackComponent = getStackComponent();
                String str2 = this.pageTitle;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageTitle");
                } else {
                    str = str2;
                }
                stackComponent.H(str);
            }
            findViewById(j2.tabContainer).setVisibility(8);
        } else {
            SnowballHeader snowballHeaderFindViewById = findViewById(j2.toolbar);
            SnowballHeader snowballHeader = snowballHeaderFindViewById instanceof SnowballHeader ? snowballHeaderFindViewById : null;
            if (snowballHeader != null) {
                if (this.hidePageTitle) {
                    snowballHeader.setVisibility(8);
                } else {
                    String str3 = this.pageTitle;
                    if (str3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pageTitle");
                        str3 = null;
                    }
                    snowballHeader.setHeaderTitle(str3);
                    String str4 = this.pageTitle;
                    if (str4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pageTitle");
                    } else {
                        str = str4;
                    }
                    snowballHeader.setTitleContentDescription(str);
                }
            }
        }
        View viewFindViewById = findViewById(j2.webview_loader_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        w2(viewFindViewById);
        VistaRadialLoader vistaRadialLoaderFindViewById = findViewById(j2.webview_loader);
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoaderFindViewById, "findViewById(...)");
        v2(vistaRadialLoaderFindViewById);
        U1();
        j2().setVisibility(0);
        i2().B();
        View viewFindViewById2 = findViewById(j2.view_hybrid_error);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        t2(viewFindViewById2);
        View viewFindViewById3 = findViewById(j2.fragment_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        s2(viewFindViewById3);
        this.navigator.v(g2().getHybridFragment()).o(j2.fragment_container).m().navigate();
        getSupportFragmentManager().t1(new b(), false);
        if (!b0.INSTANCE.a()) {
            g2().load("access", MapsKt.emptyMap());
        }
        B2();
    }

    public void onDisabled() {
        C2(false);
    }

    public void onError(WebView webView, int errorType, int errorCode, String description, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(url, "url");
        if (errorType == 4002 && errorCode == 403) {
            ((TextView) f2().findViewById(j2.hybrid_error_title)).setText(l.INSTANCE.c(getResources().getText(n2.hybrid_web_access_denied_error).toString()));
            ((TextView) f2().findViewById(j2.hybrid_error_body)).setText("");
        }
        n2();
    }

    public void onFailAccessWhitelistForURL(AccessControlPlugin p0, String p1) {
    }

    public void onFailIntentWhitelistForURL(AccessControlPlugin p0, String p1) {
    }

    public void onFinish(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        o2();
    }

    public void onIntentRequireOpeningForURL(AccessControlPlugin accessControlPlugin, String url) {
        p2(url);
    }

    public void onLoading(WebView webView, int progressValue, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onPause() {
        v vVar = this.reachabilityMonitor;
        if (vVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reachabilityMonitor");
            vVar = null;
        }
        vVar.A();
        super/*com.disney.wdpro.commons.d*/.onPause();
    }

    public void onReady(WebView webView, String jsonResponse, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
        Intrinsics.checkNotNullParameter(url, "url");
        o2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onReceivedTrackActionData(WebAnalyticsPlugin webAnalyticsPlugin, String trackAction, Map<String, Object> contextData) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (trackAction == null || trackAction.length() == 0) {
            return;
        }
        this.analyticsHelper.b(trackAction, r2(contextData));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onReceivedTrackStateData(WebAnalyticsPlugin webAnalyticsPlugin, String trackState, Map<String, Object> contextData) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (trackState == null || trackState.length() == 0) {
            return;
        }
        this.analyticsHelper.d(trackState, getClass().getSimpleName(), r2(contextData));
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        v vVar = this.reachabilityMonitor;
        v vVar2 = null;
        if (vVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reachabilityMonitor");
            vVar = null;
        }
        vVar.z();
        v vVar3 = this.reachabilityMonitor;
        if (vVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reachabilityMonitor");
        } else {
            vVar2 = vVar3;
        }
        vVar2.q();
    }

    public void onStart(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        C2(true);
    }

    public void onTimeout(WebView webView, int timeoutType, String description, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(url, "url");
        n2();
    }

    protected final void s2(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.containerHybridWeb = view;
    }

    protected final void t2(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.errorView = view;
    }

    protected final void u2(HybridCoordinator hybridCoordinator) {
        Intrinsics.checkNotNullParameter(hybridCoordinator, "<set-?>");
        this.hybridCoordinator = hybridCoordinator;
    }

    protected final void v2(VistaRadialLoader vistaRadialLoader) {
        Intrinsics.checkNotNullParameter(vistaRadialLoader, "<set-?>");
        this.loader = vistaRadialLoader;
    }

    protected final void w2(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.loaderContainer = view;
    }

    public List<Class<? extends Plugin>> y2() {
        return CollectionsKt.emptyList();
    }

    public List<PluginConfig> z2() {
        return CollectionsKt.emptyList();
    }
}
