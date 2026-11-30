package nn;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.GeolocationPermissions;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.r;
import bp.b0;
import bp.m;
import com.disney.id.android.OneIDSCALPController;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commerce_hybrid_ui.dine.activities.DineHybridActivity;
import com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridPlugin;
import com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridWebViewLifecyclePlugin;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.profile_ui.identity.model.IdentityGuest;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.AgeBand;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.squareup.otto.Subscribe;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.geolocation.GeoLocationPermissionPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import v80.x;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n*\u0002\u0096\u0001\u0018\u0000 µ\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0004¶\u0001·\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u000f\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\tJ-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001c\u0010\tJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020\n¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\rH\u0016¢\u0006\u0004\b(\u0010\tJ\r\u0010)\u001a\u00020\n¢\u0006\u0004\b)\u0010\fJ\r\u0010*\u001a\u00020\r¢\u0006\u0004\b*\u0010\tJ\u000f\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\rH\u0016¢\u0006\u0004\b.\u0010\tJ\u000f\u0010/\u001a\u00020\rH\u0016¢\u0006\u0004\b/\u0010\tJ\u001f\u00102\u001a\u00020\r2\u0006\u00100\u001a\u00020+2\u0006\u00101\u001a\u00020+H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\r2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\rH\u0016¢\u0006\u0004\b8\u0010\tJ\u000f\u00109\u001a\u00020\rH\u0016¢\u0006\u0004\b9\u0010\tJ\u000f\u0010:\u001a\u00020\rH\u0016¢\u0006\u0004\b:\u0010\tJ\u000f\u0010;\u001a\u00020\rH\u0016¢\u0006\u0004\b;\u0010\tJ\u000f\u0010<\u001a\u00020\rH\u0016¢\u0006\u0004\b<\u0010\tJ\u000f\u0010=\u001a\u00020\rH\u0016¢\u0006\u0004\b=\u0010\tJ\u000f\u0010>\u001a\u00020\rH\u0016¢\u0006\u0004\b>\u0010\tJ\u000f\u0010?\u001a\u00020\rH\u0016¢\u0006\u0004\b?\u0010\tJ\u0017\u0010A\u001a\u00020\r2\u0006\u0010@\u001a\u00020+H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\rH\u0016¢\u0006\u0004\bC\u0010\tJ\u001f\u0010F\u001a\u00020\r2\u0006\u0010E\u001a\u00020D2\u0006\u0010@\u001a\u00020+H\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020+H\u0016¢\u0006\u0004\bH\u0010-J7\u0010O\u001a\u00020\r2\u0006\u0010J\u001a\u00020I2\b\u0010K\u001a\u0004\u0018\u00010+2\u0014\u0010N\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020M\u0018\u00010LH\u0016¢\u0006\u0004\bO\u0010PJ7\u0010R\u001a\u00020\r2\u0006\u0010J\u001a\u00020I2\b\u0010Q\u001a\u0004\u0018\u00010+2\u0014\u0010N\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020M\u0018\u00010LH\u0016¢\u0006\u0004\bR\u0010PJ\r\u0010S\u001a\u00020\r¢\u0006\u0004\bS\u0010\tJ\u0017\u0010U\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020TH\u0007¢\u0006\u0004\bU\u0010VJ\r\u0010W\u001a\u00020\n¢\u0006\u0004\bW\u0010\fJ\r\u0010X\u001a\u00020\n¢\u0006\u0004\bX\u0010\fJ\r\u0010Y\u001a\u00020\r¢\u0006\u0004\bY\u0010\tJ\u0017\u0010\\\u001a\u00020\r2\u0006\u0010[\u001a\u00020ZH\u0016¢\u0006\u0004\b\\\u0010]J#\u0010a\u001a\u00020\r2\b\u0010^\u001a\u0004\u0018\u00010+2\b\u0010`\u001a\u0004\u0018\u00010_H\u0016¢\u0006\u0004\ba\u0010bR\u0018\u00100\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010cR\u0018\u0010d\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010cR\u0018\u0010e\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010cR\u0018\u0010f\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010cR\u0018\u0010h\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010jR\"\u0010l\u001a\u00020k8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010s\u001a\u00020r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\u0016\u0010z\u001a\u00020y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bz\u0010{R%\u0010}\u001a\u00020|8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0019\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bE\u0010\u0083\u0001R\u001a\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001b\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0018\u0010\u008c\u0001\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010cR\u0019\u0010\u008d\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001b\u0010\u008f\u0001\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001a\u0010\u0091\u0001\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010cR'\u0010\u0094\u0001\u001a\u0012\u0012\r\u0012\u000b \u0093\u0001*\u0004\u0018\u00010+0+0\u0092\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0018\u0010\u0097\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R*\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R*\u0010¡\u0001\u001a\u00030 \u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R*\u0010¨\u0001\u001a\u00030§\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R*\u0010¯\u0001\u001a\u00030®\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001¨\u0006¸\u0001"}, d2 = {"Lnn/h;", "Lcom/disney/wdpro/commons/f;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenForSSOListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/plugins/DineHybridPlugin$b;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/plugins/DineHybridWebViewLifecyclePlugin$b;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenForSSOListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/geolocation/GeoLocationPermissionPluginListener;", "<init>", "()V", "", "G2", "()Z", "", "x2", "L2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "onActivityCreated", "onPause", "Lcom/disney/wdpro/commons/monitor/v$c;", "event", "onNetworkReachabilityEvent", "(Lcom/disney/wdpro/commons/monitor/v$c;)V", "isLoggedIn", "K2", "(Z)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "requestTokenReadyForSSOListener", "requestTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;)V", "navigateBack", OneIDSCALPController.USE_VERSION_2, "Q2", "", "D2", "()Ljava/lang/String;", "dismiss", "H2", "facilityId", "entityType", "g1", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "onAttach", "(Landroid/content/Context;)V", "onDetach", "onResume", "onDestroy", "k", "j", "m", "C", "k0", "url", "Q0", "(Ljava/lang/String;)V", "onReady", "Landroid/webkit/WebView;", "webView", "l", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "getAnalyticsPageName", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "trackStateTitle", "", "", "contextDataMap", "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "trackActionTitle", "onReceivedTrackActionData", "w2", "Lgo/a$a;", "onFetchJwtToken", "(Lgo/a$a;)V", "E2", "F2", "sendBackButtonEvent", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;", "getOneIDAccessTokenReadyForSSOListener", "getOneIDAccessTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;)V", "origin", "Landroid/webkit/GeolocationPermissions$Callback;", "callback", "onGeolocationPermissionsShowPrompt", "(Ljava/lang/String;Landroid/webkit/GeolocationPermissions$Callback;)V", "Ljava/lang/String;", "partySize", "date", "confirmationNumber", "Lnn/h$b;", "listener", "Lnn/h$b;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/commons/monitor/v;", "getReachabilityMonitor", "()Lcom/disney/wdpro/commons/monitor/v;", "setReachabilityMonitor", "(Lcom/disney/wdpro/commons/monitor/v;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f;", "universalCheckoutHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "A2", "()Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "setCoordinator", "(Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;)V", "Landroid/webkit/WebView;", "Lpn/a;", "dineHybridErrorBannerHelper", "Lpn/a;", "loaderContainer", "Landroid/view/View;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "entryPointId", "isFirstLoad", "Z", "geoLocationCallback", "Landroid/webkit/GeolocationPermissions$Callback;", "geoLocationRequestOrigin", "Lg/b;", "kotlin.jvm.PlatformType", "requestPermissionLauncher", "Lg/b;", "nn/h$d", "ssoTokenUpdateListener", "Lnn/h$d;", "Lin/c;", "commerceHybridConfiguration", "Lin/c;", "y2", "()Lin/c;", "setCommerceHybridConfiguration", "(Lin/c;)V", "Lgo/a;", "universalCheckoutDataManager", "Lgo/a;", "C2", "()Lgo/a;", "setUniversalCheckoutDataManager", "(Lgo/a;)V", "Lin/e;", "commerceHybridSecretConfig", "Lin/e;", "z2", "()Lin/e;", "setCommerceHybridSecretConfig", "(Lin/e;)V", "Lkn/a;", "globalResourceManager", "Lkn/a;", "B2", "()Lkn/a;", "setGlobalResourceManager", "(Lkn/a;)V", "Companion", "a", "b", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDineHybridFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineHybridFragment.kt\ncom/disney/wdpro/commerce_hybrid_ui/dine/fragments/DineHybridFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,762:1\n1#2:763\n29#3:764\n*S KotlinDebug\n*F\n+ 1 DineHybridFragment.kt\ncom/disney/wdpro/commerce_hybrid_ui/dine/fragments/DineHybridFragment\n*L\n579#1:764\n*E\n"})
public final class h extends com.disney.wdpro.commons.f implements SSOPlugin.RequestTokenForSSOListener, DineHybridPlugin.b, WebAnalyticsPluginListener, DineHybridWebViewLifecyclePlugin.b, SSOPlugin.GetOneIDAccessTokenForSSOListener, GeoLocationPermissionPluginListener {
    private static final String TAG = h.class.getSimpleName();
    private String confirmationNumber;
    public HybridCoordinator coordinator;
    private String date;
    private pn.a dineHybridErrorBannerHelper;
    private String entryPointId;
    private String facilityId;
    private GeolocationPermissions.Callback geoLocationCallback;
    private String geoLocationRequestOrigin;
    private boolean isFirstLoad = true;
    private b listener;
    private VistaRadialLoader loader;
    private View loaderContainer;
    private String partySize;

    @Inject
    public ProfileManager profileManager;

    @Inject
    public v reachabilityMonitor;
    private final g.b<String> requestPermissionLauncher;
    private SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener;
    private final d ssoTokenUpdateListener;
    private com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f universalCheckoutHelper;
    private WebView webView;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lnn/h$b;", "", "", "l", "()V", "r", "j", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void j();

        void l();

        void r();
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"nn/h$c", "Lv80/x$a;", "", "a", "()V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements x.a {
        c() {
        }

        public void a() {
            r activity = h.this.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"nn/h$d", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$SSOTokenUpdateListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;", "ssoPlugin", "Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;", "entryPointsConfig", "", "onTokenUpdateReady", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;)V", "onTokenUpdateSuccess", "", "error", "onTokenUpdateFailure", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Ljava/lang/String;)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements SSOPlugin.SSOTokenUpdateListener {
        d() {
        }

        public void onTokenUpdateFailure(SSOPlugin ssoPlugin, String error) {
            Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
            Intrinsics.checkNotNullParameter(error, "error");
            RAHybridLog.e(h.TAG, "onTokenUpdateFailure(): " + error);
        }

        public void onTokenUpdateReady(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
            Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
            Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
            RAHybridLog.d(h.TAG, "onTokenUpdateReady() startUrl : " + entryPointsConfig.getStartUrl());
            RAHybridLog.d(h.TAG, "Called when url redirects to /login/?returnUrl=");
        }

        public void onTokenUpdateSuccess(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
            Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
            Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
            RAHybridLog.d(h.TAG, "onTokenUpdateSuccess(): Successfully fetched token and request to load : " + entryPointsConfig.getStartUrl());
        }
    }

    public h() {
        g.b<String> bVarRegisterForActivityResult = registerForActivityResult(new h.h(), new g.a() { // from class: nn.b
            public final void a(Object obj) {
                h.N2(this.a, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(bVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.requestPermissionLauncher = bVarRegisterForActivityResult;
        this.ssoTokenUpdateListener = new d();
    }

    private final boolean G2() {
        return this.authenticationManager.isUserAuthenticated();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I2(h hVar, DialogInterface dialogInterface, int i) {
        hVar.requestPermissionLauncher.a("android.permission.ACCESS_FINE_LOCATION");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J2(DialogInterface dialogInterface, int i) {
    }

    private final void L2() {
        if (!this.isFirstLoad) {
            pn.c.INSTANCE.b(this.authenticationManager.getUserSwid(), A2());
            C2();
            throw null;
        }
        this.isFirstLoad = false;
        if (b0.INSTANCE.a()) {
            CookieManager.getInstance().removeAllCookies(new ValueCallback() { // from class: nn.c
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    h.M2(this.a, (Boolean) obj);
                }
            });
        } else {
            pn.c.INSTANCE.b(this.authenticationManager.getUserSwid(), A2());
            C2();
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M2(h hVar, Boolean bool) {
        pn.c.INSTANCE.b(hVar.authenticationManager.getUserSwid(), hVar.A2());
        hVar.C2();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N2(h hVar, Boolean bool) {
        Intrinsics.checkNotNullParameter(bool, "isGranted");
        if (bool.booleanValue()) {
            GeolocationPermissions.Callback callback = hVar.geoLocationCallback;
            if (callback != null) {
                callback.invoke(hVar.geoLocationRequestOrigin, true, false);
                return;
            }
            return;
        }
        GeolocationPermissions.Callback callback2 = hVar.geoLocationCallback;
        if (callback2 != null) {
            callback2.invoke(hVar.geoLocationRequestOrigin, false, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O2(h hVar) {
        hVar.x2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P2(h hVar) {
        hVar.H2();
    }

    private final void x2() {
        C2();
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

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridWebViewLifecyclePlugin.b
    public void C() {
        pn.a aVar = this.dineHybridErrorBannerHelper;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineHybridErrorBannerHelper");
            aVar = null;
        }
        aVar.d();
    }

    public final go.a C2() {
        Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutDataManager");
        return null;
    }

    public final String D2() {
        WebView webView = this.webView;
        if (webView != null) {
            return webView.getUrl();
        }
        return null;
    }

    public final boolean E2() {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            fVar = null;
        }
        return fVar.getIsConfirmationLoaded();
    }

    public final boolean F2() {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            fVar = null;
        }
        return fVar.getIsModalOpened();
    }

    public void H2() {
        b bVar = this.listener;
        if (bVar != null) {
            bVar.j();
        }
    }

    public final void K2(boolean isLoggedIn) {
        if (isLoggedIn) {
            x2();
        } else {
            j();
            k0();
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridWebViewLifecyclePlugin.b
    public void Q0(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        DineHybridActivity activity = getActivity();
        DineHybridActivity dineHybridActivity = activity instanceof DineHybridActivity ? activity : null;
        if (dineHybridActivity != null) {
            dineHybridActivity.S1(Uri.parse(url));
        }
        r activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    public final void Q2() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.goBack();
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridPlugin.b
    public void dismiss() {
        b bVar = this.listener;
        if (bVar != null) {
            bVar.l();
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridPlugin.b
    public void g1(String facilityId, String entityType) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(entityType, "entityType");
        y2();
        throw null;
    }

    @Override // com.disney.wdpro.commons.f
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void getOneIDAccessTokenForSSO(SSOPlugin.GetOneIDAccessTokenReadyForSSOListener getOneIDAccessTokenReadyForSSOListener) {
        Intrinsics.checkNotNullParameter(getOneIDAccessTokenReadyForSSOListener, "getOneIDAccessTokenReadyForSSOListener");
        if (this.authenticationManager.isUserAuthenticated()) {
            getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO(this.authenticationManager.getAccessToken(), this.authenticationManager.getGuestData());
        } else {
            getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO((String) null, (String) null);
        }
    }

    public final ProfileManager getProfileManager() {
        ProfileManager profileManager = this.profileManager;
        if (profileManager != null) {
            return profileManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileManager");
        return null;
    }

    public final v getReachabilityMonitor() {
        v vVar = this.reachabilityMonitor;
        if (vVar != null) {
            return vVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reachabilityMonitor");
        return null;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridPlugin.b, com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridWebViewLifecyclePlugin.b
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

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridPlugin.b, com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridWebViewLifecyclePlugin.b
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

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridWebViewLifecyclePlugin.b
    public void k0() {
        pn.a aVar = this.dineHybridErrorBannerHelper;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineHybridErrorBannerHelper");
            aVar = null;
        }
        aVar.d();
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridWebViewLifecyclePlugin.b
    public void l(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        mn.a aVar = mn.a.INSTANCE;
        z2();
        throw null;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridWebViewLifecyclePlugin.b
    public void m() {
        FragmentManager supportFragmentManager;
        String strA = m.a(getString(zm.f.cb_system_web_view_disabled));
        if (strA.length() == 0) {
            strA = getString(zm.f.system_web_view_disabled_message);
            Intrinsics.checkNotNullExpressionValue(strA, "getString(...)");
        }
        x xVarA = x.Companion.a(strA);
        xVarA.p2(new c());
        r activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
            return;
        }
        xVarA.show(supportFragmentManager, (String) null);
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridPlugin.b
    public void navigateBack() {
        b bVar = this.listener;
        if (bVar != null) {
            bVar.r();
        }
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        B2();
        this.dineHybridErrorBannerHelper = new pn.a(rVarRequireActivity, null);
        B2();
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
        String str = "dineHybridEntrypoint";
        if (arguments == null) {
            this.entryPointId = "dineHybridEntrypoint";
            return;
        }
        this.facilityId = arguments.getString("ARG_FACILITY_ID");
        this.partySize = arguments.getString("ARG_PARTY_SIZE");
        this.date = arguments.getString("ARG_DATE");
        String string = arguments.getString("ARG_CONFIRMATION_NUMBER");
        this.confirmationNumber = string;
        if (string == null || string.length() == 0) {
            String str2 = this.facilityId;
            if (str2 != null && str2.length() != 0) {
                str = "dineHybridWithFacilityEntrypoint";
            }
        } else {
            str = "dineModsHybridEntrypoint";
        }
        this.entryPointId = str;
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
            pn.c cVar = pn.c.INSTANCE;
            CookieManager cookieManager = CookieManager.getInstance();
            Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
            cVar.c(cookieManager);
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
        L2();
    }

    public void onGeolocationPermissionsShowPrompt(String origin, GeolocationPermissions.Callback callback) {
        if (!isAdded()) {
            RAHybridLog.e("DineHybridFragment is not attached to an activity", "");
            return;
        }
        try {
            this.geoLocationRequestOrigin = origin;
            this.geoLocationCallback = callback;
            if (androidx.core.content.a.checkSelfPermission(requireActivity(), "android.permission.ACCESS_FINE_LOCATION") == 0) {
                if (callback != null) {
                    callback.invoke(origin, true, false);
                    Unit unit = Unit.INSTANCE;
                    return;
                }
                return;
            }
            if (androidx.core.app.a.j(requireActivity(), "android.permission.ACCESS_FINE_LOCATION")) {
                new androidx.appcompat.app.c.a(requireActivity()).h(zm.f.dine_permission_location).setPositiveButton(zm.f.button_ok, new DialogInterface.OnClickListener() { // from class: nn.f
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        h.I2(this.a, dialogInterface, i);
                    }
                }).setNegativeButton(zm.f.cancel, new DialogInterface.OnClickListener() { // from class: nn.g
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        h.J2(dialogInterface, i);
                    }
                }).s();
            } else {
                this.requestPermissionLauncher.a("android.permission.ACCESS_FINE_LOCATION");
                Unit unit2 = Unit.INSTANCE;
            }
        } catch (IllegalStateException e) {
            RAHybridLog.e("DineHybridFragment is not attached to an activity", e.getMessage());
            Unit unit3 = Unit.INSTANCE;
        }
    }

    @Subscribe
    public final void onNetworkReachabilityEvent(v.c event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.b()) {
            return;
        }
        pn.a aVar = this.dineHybridErrorBannerHelper;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineHybridErrorBannerHelper");
            aVar = null;
        }
        aVar.c();
    }

    @Override // com.disney.wdpro.commons.f
    public void onPause() {
        super.onPause();
        getReachabilityMonitor().A();
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridWebViewLifecyclePlugin.b
    public void onReady() {
        Profile profile;
        AgeBand ageBand;
        IdentityGuest identityGuest = getProfileManager().getIdentityGuest();
        String strName = (identityGuest == null || (profile = identityGuest.toProfile()) == null || (ageBand = profile.getAgeBand()) == null) ? null : ageBand.name();
        if (strName != null) {
            Plugin plugin = A2().getPlugin("DineHybridPlugin");
            DineHybridPlugin dineHybridPlugin = plugin instanceof DineHybridPlugin ? (DineHybridPlugin) plugin : null;
            if (dineHybridPlugin != null) {
                dineHybridPlugin.p(strName);
            }
        }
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
        this.analyticsHelper.d(trackStateTitle, Reflection.getOrCreateKotlinClass(h.class).getSimpleName(), contextDataMap);
    }

    @Override // com.disney.wdpro.commons.f
    public void onResume() {
        super.onResume();
        getReachabilityMonitor().z();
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
        if (G2() && this.authenticationManager.getTrustLevel().isHigh()) {
            pn.c.INSTANCE.f(new Runnable() { // from class: nn.d
                @Override // java.lang.Runnable
                public final void run() {
                    h.O2(this.a);
                }
            });
        } else {
            pn.c.INSTANCE.f(new Runnable() { // from class: nn.e
                @Override // java.lang.Runnable
                public final void run() {
                    h.P2(this.a);
                }
            });
        }
    }

    public final void sendBackButtonEvent() {
        HybridFragment hybridFragment = A2().getHybridFragment();
        if (hybridFragment != null) {
            hybridFragment.sendBackButtonEvent();
        }
    }

    public final boolean v2() {
        WebView webView = this.webView;
        if (webView != null) {
            return webView.canGoBack();
        }
        return false;
    }

    public final void w2() {
        WebView webView = this.webView;
        if (webView == null || !(webView == null || webView.canGoBack())) {
            requireActivity().finish();
        }
    }

    public final in.c y2() {
        Intrinsics.throwUninitializedPropertyAccessException("commerceHybridConfiguration");
        return null;
    }

    public final in.e z2() {
        Intrinsics.throwUninitializedPropertyAccessException("commerceHybridSecretConfig");
        return null;
    }
}
