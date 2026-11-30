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
import com.disney.wdpro.commons.utils.b0;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.facilityui.g2;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.facilityui.m2;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.facilityui.util.y;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0016\u0018\u0000 \u0087\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002\u0088\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u0007J\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0007J\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u001a2\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010 H\u0014¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\bH\u0014¢\u0006\u0004\b$\u0010\u0007J\u000f\u0010%\u001a\u00020\bH\u0014¢\u0006\u0004\b%\u0010\u0007J#\u0010)\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010(\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b)\u0010*J#\u0010-\u001a\u00020\b2\b\u0010+\u001a\u0004\u0018\u00010&2\b\u0010,\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b-\u0010*J#\u0010.\u001a\u00020\b2\b\u0010+\u001a\u0004\u0018\u00010&2\b\u0010,\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b.\u0010*J\u001f\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020/2\u0006\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00103\u001a\u00020\b2\u0006\u00100\u001a\u00020/2\u0006\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b3\u00102J'\u00105\u001a\u00020\b2\u0006\u00100\u001a\u00020/2\u0006\u00104\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b5\u00106J'\u0010\t\u001a\u00020\b2\u0006\u00100\u001a\u00020/2\u0006\u00107\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\t\u00108J'\u0010:\u001a\u00020\b2\u0006\u00100\u001a\u00020/2\u0006\u00109\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b:\u00106J/\u0010=\u001a\u00020\b2\u0006\u00100\u001a\u00020/2\u0006\u0010;\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\bH\u0016¢\u0006\u0004\b?\u0010\u0007J7\u0010B\u001a\u00020\b2\u0006\u00100\u001a\u00020/2\u0006\u0010@\u001a\u00020\u001d2\u0006\u0010A\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\bB\u0010CJ7\u0010G\u001a\u00020\b2\u0006\u0010E\u001a\u00020D2\b\u0010F\u001a\u0004\u0018\u00010\u00132\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0016¢\u0006\u0004\bG\u0010HJ7\u0010J\u001a\u00020\b2\u0006\u0010E\u001a\u00020D2\b\u0010I\u001a\u0004\u0018\u00010\u00132\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0016¢\u0006\u0004\bJ\u0010HJ\u0019\u0010L\u001a\u00020\b2\b\u0010K\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\bL\u0010\u0016J\u0019\u0010M\u001a\u00020\b2\b\u0010K\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\bM\u0010\u0016J\u000f\u0010N\u001a\u00020\bH\u0016¢\u0006\u0004\bN\u0010\u0007J\u001d\u0010R\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020Q0P0OH\u0016¢\u0006\u0004\bR\u0010SJ\u0015\u0010U\u001a\b\u0012\u0004\u0012\u00020T0OH\u0016¢\u0006\u0004\bU\u0010SJ\u0017\u0010X\u001a\u00020\b2\u0006\u0010W\u001a\u00020VH\u0016¢\u0006\u0004\bX\u0010YJ\u000f\u0010B\u001a\u00020\bH\u0016¢\u0006\u0004\bB\u0010\u0007R\"\u0010[\u001a\u00020Z8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b,\u0010]\"\u0004\b^\u0010_R\"\u0010a\u001a\u00020`8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010g\u001a\u00020`8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bg\u0010b\u001a\u0004\bh\u0010d\"\u0004\bi\u0010fR\"\u0010j\u001a\u00020`8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bj\u0010b\u001a\u0004\bk\u0010d\"\u0004\bl\u0010fR\u0016\u0010n\u001a\u00020m8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bn\u0010oR\u001d\u0010t\u001a\u0004\u0018\u00010\u00138TX\u0094\u0084\u0002¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u0016\u0010u\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010w\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010y\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010xR\"\u0010z\u001a\u00020\n8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bz\u0010x\u001a\u0004\b{\u0010|\"\u0004\b}\u0010\rR$\u0010W\u001a\u00020V8\u0004@\u0004X\u0084.¢\u0006\u0014\n\u0004\bW\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0005\b\u0081\u0001\u0010YR&\u0010\u0082\u0001\u001a\u00020\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010v\u001a\u0005\b\u0083\u0001\u0010s\"\u0005\b\u0084\u0001\u0010\u0016R\u0016\u0010\u0086\u0001\u001a\u00020\u001d8TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010\u001f¨\u0006\u0089\u0001"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/HybridPageActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/accesscontrol/AccessControlPlugin$AccessControlPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/pageEvents/PageEventsPlugin$PageEventsPluginListener;", "<init>", "()V", "", "onReady", "", "isVisible", "updateLoader", "(Z)V", "i1", "setUpHybridCoordinator", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "getHybridWebConfig", "()Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "", FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP, "openLink", "(Ljava/lang/String;)V", "", "", "contextData", "", "processContext", "(Ljava/util/Map;)Ljava/util/Map;", "", "getLayoutResourceId", "()I", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "Lcom/wdpr/ee/ra/rahybrid/plugin/accesscontrol/AccessControlPlugin;", "accessControlPlugin", "url", "onIntentRequireOpeningForURL", "(Lcom/wdpr/ee/ra/rahybrid/plugin/accesscontrol/AccessControlPlugin;Ljava/lang/String;)V", "p0", "p1", "onFailAccessWhitelistForURL", "onFailIntentWhitelistForURL", "Landroid/webkit/WebView;", "webView", "onStart", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "onFinish", "progressValue", "onLoading", "(Landroid/webkit/WebView;ILjava/lang/String;)V", "jsonResponse", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "cancelType", "onCancel", "timeoutType", ResortConfigurationModel.MB_DESC_KEY, "onTimeout", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "onDisabled", "errorType", SelfEncodeViewModel.ERROR_CODE_KEY, "onError", "(Landroid/webkit/WebView;IILjava/lang/String;Ljava/lang/String;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "trackState", "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "trackAction", "onReceivedTrackActionData", "commandParameters", "didReceiveClose", "didReceiveError", "trackAnalytics", "", "Ljava/lang/Class;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "y1", "()Ljava/util/List;", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "z1", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "hybridCoordinator", "A1", "(Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;)V", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "()Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "w1", "(Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;)V", "Landroid/view/View;", "loaderContainer", "Landroid/view/View;", "q1", "()Landroid/view/View;", "x1", "(Landroid/view/View;)V", "errorView", "n1", "u1", "containerHybridWeb", "m1", "t1", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/commons/monitor/v;", "pageUrl$delegate", "Lkotlin/Lazy;", "getPageUrl", "()Ljava/lang/String;", HybridPageActivity.PAGE_URl_PARAM, "pageTitle", "Ljava/lang/String;", "hidePageTitle", "Z", "isPageLoadError", "isPageReady", "r1", "()Z", "setPageReady", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "o1", "()Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "v1", "analyticsStateName", "getAnalyticsStateName", "setAnalyticsStateName", "getContentContainerId", "contentContainerId", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHybridPageActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HybridPageActivity.kt\ncom/disney/wdpro/facilityui/activities/HybridPageActivity\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,396:1\n466#2:397\n415#2:398\n1266#3,4:399\n*S KotlinDebug\n*F\n+ 1 HybridPageActivity.kt\ncom/disney/wdpro/facilityui/activities/HybridPageActivity\n*L\n363#1:397\n363#1:398\n363#1:399,4\n*E\n"})
public class HybridPageActivity extends com.disney.wdpro.support.activities.f implements WebViewLifecyclePluginListener, AccessControlPlugin.AccessControlPluginListener, WebAnalyticsPluginListener, PageEventsPlugin.PageEventsPluginListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String DEFAULT_TITLE = "";

    @NotNull
    public static final String ENTRY_ID = "access";

    @NotNull
    public static final String HIDE_TITLE_PARAM = "hideTitle";

    @NotNull
    public static final String PAGE_URl_PARAM = "pageUrl";

    @NotNull
    public static final String TITlE_PARAM = "title";
    protected View containerHybridWeb;
    protected View errorView;
    private boolean hidePageTitle;
    protected HybridCoordinator hybridCoordinator;
    private boolean isPageLoadError;
    private boolean isPageReady;
    protected VistaRadialLoader loader;
    protected View loaderContainer;
    private String pageTitle;
    private com.disney.wdpro.commons.monitor.v reachabilityMonitor;

    /* JADX INFO: renamed from: pageUrl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy pageUrl = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.facilityui.activities.i
        public final Object invoke() {
            return HybridPageActivity.s1(this.a);
        }
    });

    @NotNull
    private String analyticsStateName = "content/hybridpage";

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.activities.HybridPageActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/HybridPageActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", HybridPageActivity.PAGE_URl_PARAM, "pageTitle", "", "hidePageTitle", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Landroid/content/Intent;", "PAGE_URl_PARAM", "Ljava/lang/String;", "TITlE_PARAM", "HIDE_TITLE_PARAM", "ENTRY_ID", "DEFAULT_TITLE", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent a(@NotNull Context context, @NotNull String pageUrl, @Nullable String pageTitle, @Nullable Boolean hidePageTitle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(pageUrl, HybridPageActivity.PAGE_URl_PARAM);
            Intent intent = new Intent(context, (Class<?>) HybridPageActivity.class);
            intent.putExtra(HybridPageActivity.PAGE_URl_PARAM, pageUrl);
            if (pageTitle == null) {
                pageTitle = "";
            }
            intent.putExtra("title", pageTitle);
            intent.putExtra(HybridPageActivity.HIDE_TITLE_PARAM, hidePageTitle != null ? hidePageTitle.booleanValue() : false);
            return intent;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/disney/wdpro/facilityui/activities/HybridPageActivity$b", "Landroidx/fragment/app/FragmentManager$m;", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroidx/fragment/app/Fragment;", "f", "Landroid/view/View;", "v", "Landroid/os/Bundle;", "savedInstanceState", "", "onFragmentViewCreated", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends FragmentManager.m {
        b() {
        }

        public void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            Intrinsics.checkNotNullParameter(v, "v");
            super.onFragmentViewCreated(fm, f, v, savedInstanceState);
            if (f instanceof HybridFragment) {
                HybridPageActivity.this.o1().load(HybridPageActivity.ENTRY_ID, MapsKt.emptyMap());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final HybridWebConfig getHybridWebConfig() {
        HybridWebConfig hybridWebConfig = new HybridWebConfig();
        EntryPointsConfig entryPointsConfig = new EntryPointsConfig();
        entryPointsConfig.setId(ENTRY_ID);
        entryPointsConfig.setStartUrl(getPageUrl());
        PluginConfig pluginConfig = new PluginConfig();
        pluginConfig.setId("AccessControlPlugin");
        y.Companion companion = y.INSTANCE;
        pluginConfig.setConfig(MapsKt.mapOf(new Pair[]{TuplesKt.to(ENTRY_ID, companion.b(this)), TuplesKt.to("intent", companion.c(this))}));
        hybridWebConfig.setId("access-control");
        hybridWebConfig.setEntryPoints(CollectionsKt.listOf(entryPointsConfig));
        List listMutableListOf = CollectionsKt.mutableListOf(new PluginConfig[]{pluginConfig});
        listMutableListOf.addAll(z1());
        hybridWebConfig.setPlugins(CollectionsKt.toList(listMutableListOf));
        return hybridWebConfig;
    }

    private final void i1() {
        com.disney.wdpro.commons.utils.l.a aVar = com.disney.wdpro.commons.utils.l.Companion;
        String string = getResources().getString(o2.hybrid_web_loader);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String strC = aVar.c(string);
        p1().i(new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i(strC, strC, Integer.valueOf(g2.black)), com.disney.wdpro.support.radial_spinner.h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, new Function0() { // from class: com.disney.wdpro.facilityui.activities.j
            public final Object invoke() {
                return HybridPageActivity.j1();
            }
        }, new Function0() { // from class: com.disney.wdpro.facilityui.activities.k
            public final Object invoke() {
                return HybridPageActivity.k1();
            }
        }), new com.disney.wdpro.support.radial_spinner.a("HybridPageLoad_" + getPageUrl(), getClass().getSimpleName(), com.disney.wdpro.analytics.t.c.SHIELD, com.disney.wdpro.analytics.t.b.FULL, MapsKt.emptyMap()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j1() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k1() {
        return Unit.INSTANCE;
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent l1(@NotNull Context context, @NotNull String str, @Nullable String str2, @Nullable Boolean bool) {
        return INSTANCE.a(context, str, str2, bool);
    }

    private final void openLink(String deepLink) {
        if (deepLink != null) {
            ((com.disney.wdpro.commons.d) this).navigator.t(Uri.parse(deepLink)).navigate();
        }
    }

    private final Map<String, String> processContext(Map<String, Object> contextData) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final String s1(HybridPageActivity hybridPageActivity) {
        return hybridPageActivity.getIntent().getStringExtra(PAGE_URl_PARAM);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setUpHybridCoordinator() {
        List listListOf = CollectionsKt.listOf(new HttpCookie("advancedFinder", "true"));
        List listMutableListOf = CollectionsKt.mutableListOf(new Class[]{CookiePlugin.class, WebAnalyticsPlugin.class});
        listMutableListOf.addAll(y1());
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(this, getHybridWebConfig(), CollectionsKt.toList(listMutableListOf), listListOf);
        Intrinsics.checkNotNullExpressionValue(hybridCoordinatorMakeCoordinator, "makeCoordinator(...)");
        v1(hybridCoordinatorMakeCoordinator);
        o1().getWebViewLifecyclePlugin().setWebViewLifecyclePluginListener(new com.disney.wdpro.support.util.y(this, (String) null, this, 2, (DefaultConstructorMarker) null));
        o1().getWebAnalyticsPlugin().setWebAnalyticsPluginListener(this);
        o1().getPageEventsPlugin().setPageEventsPluginListener(this);
        A1(o1());
        AccessControlPlugin accessControlPlugin = o1().getAccessControlPlugin();
        Intrinsics.checkNotNullExpressionValue(accessControlPlugin, "getAccessControlPlugin(...)");
        accessControlPlugin.setActivity(this);
        accessControlPlugin.setAccessControlPluginListener(this);
    }

    private final void updateLoader(boolean isVisible) {
        if (isVisible) {
            q1().setVisibility(0);
            p1().u();
        } else {
            q1().setVisibility(8);
            p1().stop();
        }
        n1().setVisibility(8);
        m1().setVisibility(0);
    }

    public void A1(@NotNull HybridCoordinator hybridCoordinator) {
        Intrinsics.checkNotNullParameter(hybridCoordinator, "hybridCoordinator");
    }

    public void didReceiveClose(@Nullable String commandParameters) {
        finish();
    }

    public void didReceiveError(@Nullable String commandParameters) {
    }

    protected int getContentContainerId() {
        return k2.container;
    }

    public int getLayoutResourceId() {
        return m2.activity_hybrid_page;
    }

    @Nullable
    protected String getPageUrl() {
        return (String) this.pageUrl.getValue();
    }

    @NotNull
    protected final View m1() {
        View view = this.containerHybridWeb;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("containerHybridWeb");
        return null;
    }

    @NotNull
    protected final View n1() {
        View view = this.errorView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("errorView");
        return null;
    }

    @NotNull
    protected final HybridCoordinator o1() {
        HybridCoordinator hybridCoordinator = this.hybridCoordinator;
        if (hybridCoordinator != null) {
            return hybridCoordinator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hybridCoordinator");
        return null;
    }

    public void onCancel(@NotNull WebView webView, int cancelType, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Object applicationContext = getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.facilityui.FacilityUIComponentProvider");
        com.disney.wdpro.commons.monitor.v reachabilityMonitor = ((com.disney.wdpro.facilityui.b) applicationContext).q().getReachabilityMonitor();
        Intrinsics.checkNotNullExpressionValue(reachabilityMonitor, "getReachabilityMonitor(...)");
        this.reachabilityMonitor = reachabilityMonitor;
        String pageUrl = getPageUrl();
        if (pageUrl == null || pageUrl.length() == 0) {
            ((com.disney.wdpro.commons.d) this).crashHelper.recordHandledException(new Exception("Unable to load the hybrid page, the activity couldn't get the page url."));
            finish();
        }
        String stringExtra = getIntent().getStringExtra("title");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.pageTitle = stringExtra;
        this.hidePageTitle = getIntent().getBooleanExtra(HIDE_TITLE_PARAM, false);
        setUpHybridCoordinator();
        String str = null;
        if (getType() == com.disney.wdpro.aligator.d.STACK) {
            if (this.hidePageTitle) {
                getStackComponent().hideHeaderNoAnimation();
            } else {
                com.disney.wdpro.support.activities.n stackComponent = getStackComponent();
                String str2 = this.pageTitle;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageTitle");
                } else {
                    str = str2;
                }
                stackComponent.v(str);
            }
            findViewById(k2.tabContainer).setVisibility(8);
        } else {
            SnowballHeader snowballHeaderFindViewById = findViewById(k2.toolbar);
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
        View viewFindViewById = findViewById(k2.webview_loader_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        x1(viewFindViewById);
        VistaRadialLoader vistaRadialLoaderFindViewById = findViewById(k2.webview_loader);
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoaderFindViewById, "findViewById(...)");
        w1(vistaRadialLoaderFindViewById);
        i1();
        q1().setVisibility(0);
        p1().u();
        View viewFindViewById2 = findViewById(k2.view_hybrid_error);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        u1(viewFindViewById2);
        View viewFindViewById3 = findViewById(k2.fragment_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        t1(viewFindViewById3);
        ((com.disney.wdpro.commons.d) this).navigator.v(o1().getHybridFragment()).o(k2.fragment_container).m().navigate();
        getSupportFragmentManager().u1(new b(), false);
        if (!b0.INSTANCE.a()) {
            o1().load(ENTRY_ID, MapsKt.emptyMap());
        }
        trackAnalytics();
    }

    public void onDisabled() {
        updateLoader(false);
    }

    public void onError(@NotNull WebView webView, int errorType, int errorCode, @NotNull String description, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(url, "url");
        if (errorType == 4002 && errorCode == 403) {
            ((TextView) n1().findViewById(k2.hybrid_error_title)).setText(com.disney.wdpro.commons.utils.l.Companion.c(getResources().getText(o2.hybrid_web_access_denied_error).toString()));
            ((TextView) n1().findViewById(k2.hybrid_error_body)).setText("");
        }
        onError();
    }

    public void onFailAccessWhitelistForURL(@Nullable AccessControlPlugin p0, @Nullable String p1) {
    }

    public void onFailIntentWhitelistForURL(@Nullable AccessControlPlugin p0, @Nullable String p1) {
    }

    public void onFinish(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        onReady();
    }

    public void onIntentRequireOpeningForURL(@Nullable AccessControlPlugin accessControlPlugin, @Nullable String url) {
        openLink(url);
    }

    public void onLoading(@NotNull WebView webView, int progressValue, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    protected void onPause() {
        com.disney.wdpro.commons.monitor.v vVar = this.reachabilityMonitor;
        if (vVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reachabilityMonitor");
            vVar = null;
        }
        vVar.A();
        super/*com.disney.wdpro.commons.d*/.onPause();
    }

    public void onReady(@NotNull WebView webView, @NotNull String jsonResponse, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
        Intrinsics.checkNotNullParameter(url, "url");
        onReady();
    }

    public void onReceivedTrackActionData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String trackAction, @Nullable Map<String, Object> contextData) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (trackAction == null || trackAction.length() == 0) {
            return;
        }
        ((com.disney.wdpro.commons.d) this).analyticsHelper.b(trackAction, processContext(contextData));
    }

    public void onReceivedTrackStateData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String trackState, @Nullable Map<String, Object> contextData) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (trackState == null || trackState.length() == 0) {
            return;
        }
        ((com.disney.wdpro.commons.d) this).analyticsHelper.d(trackState, getClass().getSimpleName(), processContext(contextData));
    }

    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        com.disney.wdpro.commons.monitor.v vVar = this.reachabilityMonitor;
        com.disney.wdpro.commons.monitor.v vVar2 = null;
        if (vVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reachabilityMonitor");
            vVar = null;
        }
        vVar.z();
        com.disney.wdpro.commons.monitor.v vVar3 = this.reachabilityMonitor;
        if (vVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reachabilityMonitor");
        } else {
            vVar2 = vVar3;
        }
        vVar2.q();
    }

    public void onStart(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        updateLoader(true);
    }

    public void onTimeout(@NotNull WebView webView, int timeoutType, @NotNull String description, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(url, "url");
        onError();
    }

    @NotNull
    protected final VistaRadialLoader p1() {
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader != null) {
            return vistaRadialLoader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loader");
        return null;
    }

    @NotNull
    protected final View q1() {
        View view = this.loaderContainer;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loaderContainer");
        return null;
    }

    /* JADX INFO: renamed from: r1, reason: from getter */
    protected final boolean getIsPageReady() {
        return this.isPageReady;
    }

    protected final void t1(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.containerHybridWeb = view;
    }

    public void trackAnalytics() {
        com.disney.wdpro.analytics.k kVar = ((com.disney.wdpro.commons.d) this).analyticsHelper;
        String str = this.analyticsStateName;
        String simpleName = getClass().getSimpleName();
        Map mapR = ((com.disney.wdpro.commons.d) this).analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put("page.url", getPageUrl());
        String str2 = this.pageTitle;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageTitle");
            str2 = null;
        }
        mapR.put("page.title", str2);
        Unit unit = Unit.INSTANCE;
        kVar.d(str, simpleName, mapR);
    }

    protected final void u1(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.errorView = view;
    }

    protected final void v1(@NotNull HybridCoordinator hybridCoordinator) {
        Intrinsics.checkNotNullParameter(hybridCoordinator, "<set-?>");
        this.hybridCoordinator = hybridCoordinator;
    }

    protected final void w1(@NotNull VistaRadialLoader vistaRadialLoader) {
        Intrinsics.checkNotNullParameter(vistaRadialLoader, "<set-?>");
        this.loader = vistaRadialLoader;
    }

    protected final void x1(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.loaderContainer = view;
    }

    @NotNull
    public List<Class<? extends Plugin>> y1() {
        return CollectionsKt.emptyList();
    }

    @NotNull
    public List<PluginConfig> z1() {
        return CollectionsKt.emptyList();
    }

    private final void onReady() {
        this.isPageReady = true;
        updateLoader(false);
    }

    public void onError() {
        this.isPageLoadError = true;
        q1().setVisibility(8);
        p1().stop();
        n1().setVisibility(0);
        m1().setVisibility(8);
    }
}
