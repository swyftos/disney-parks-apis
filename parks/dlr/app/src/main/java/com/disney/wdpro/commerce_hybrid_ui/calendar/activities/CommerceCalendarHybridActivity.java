package com.disney.wdpro.commerce_hybrid_ui.calendar.activities;

import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commerce_hybrid_ui.R;
import com.disney.wdpro.commerce_hybrid_ui.calendar.managers.CommerceCalendarHybridDataManager;
import com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.AvailCalendarNavigationPlugin;
import com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.CommerceCalendarHybridUrlManagerPlugin;
import com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.CommerceCalendarHybridWebViewLifecyclePluginListener;
import com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.PBDSpaNavigationPlugin;
import com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.PacUiSpaNavigationPlugin;
import com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.TnpSpaNavigationPlugin;
import com.disney.wdpro.commerce_hybrid_ui.calendar.utils.HybridUtilities;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.common.utils.CustomHeaderInjectionHelper;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConstants;
import com.disney.wdpro.commerce_hybrid_ui.park_reservations.config.ParkReservationsConstants;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConstants;
import com.disney.wdpro.commons.utils.b0;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.util.a0;
import com.google.common.base.y;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import com.squareup.otto.Subscribe;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.cookie.CookiePlugin;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePlugin;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import java.io.Serializable;
import java.net.HttpCookie;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0092\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ¶\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b:\u0002¶\u0001B\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\rJ\u000f\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\rJ\u001f\u0010\u001e\u001a\u00020\u000e2\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0015H\u0002¢\u0006\u0004\b!\u0010\u0018J\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u0015H\u0002¢\u0006\u0004\b#\u0010\u0018J\u0017\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000eH\u0002¢\u0006\u0004\b(\u0010\rJ\u000f\u0010)\u001a\u00020\u000eH\u0002¢\u0006\u0004\b)\u0010\rJ\u0017\u0010+\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u0015H\u0002¢\u0006\u0004\b+\u0010\u0018J\u0019\u0010.\u001a\u00020\u000e2\b\u0010-\u001a\u0004\u0018\u00010,H\u0014¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u000eH\u0016¢\u0006\u0004\b0\u0010\rJ\u000f\u00101\u001a\u00020\u000eH\u0014¢\u0006\u0004\b1\u0010\rJ7\u00108\u001a\u00020\u000e2\u0006\u00103\u001a\u0002022\b\u00104\u001a\u0004\u0018\u00010\u00152\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u000206\u0018\u000105H\u0016¢\u0006\u0004\b8\u00109J7\u0010;\u001a\u00020\u000e2\u0006\u00103\u001a\u0002022\b\u0010:\u001a\u0004\u0018\u00010\u00152\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u000206\u0018\u000105H\u0016¢\u0006\u0004\b;\u00109J\u001f\u0010?\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020\u0015H\u0016¢\u0006\u0004\b?\u0010@J'\u0010C\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020<2\u0006\u0010B\u001a\u00020A2\u0006\u0010>\u001a\u00020\u0015H\u0016¢\u0006\u0004\bC\u0010DJ\u001f\u0010E\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020\u0015H\u0016¢\u0006\u0004\bE\u0010@J'\u0010G\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020\u00152\u0006\u0010F\u001a\u00020\u0015H\u0016¢\u0006\u0004\bG\u0010HJ'\u0010I\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020<2\u0006\u0010B\u001a\u00020A2\u0006\u0010>\u001a\u00020\u0015H\u0016¢\u0006\u0004\bI\u0010DJ7\u0010K\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020<2\u0006\u0010B\u001a\u00020A2\u0006\u0010J\u001a\u00020A2\u0006\u0010>\u001a\u00020\u00152\u0006\u0010F\u001a\u00020\u0015H\u0016¢\u0006\u0004\bK\u0010LJ/\u0010M\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020<2\u0006\u0010B\u001a\u00020A2\u0006\u0010>\u001a\u00020\u00152\u0006\u0010F\u001a\u00020\u0015H\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u000eH\u0016¢\u0006\u0004\bO\u0010\rJ\u000f\u0010P\u001a\u00020\u000eH\u0016¢\u0006\u0004\bP\u0010\rJ\u000f\u0010Q\u001a\u00020\u000eH\u0016¢\u0006\u0004\bQ\u0010\rJ\u0017\u0010T\u001a\u00020\u000e2\u0006\u0010S\u001a\u00020RH\u0007¢\u0006\u0004\bT\u0010UJ\u0019\u0010X\u001a\u00020\u000e2\b\u0010W\u001a\u0004\u0018\u00010VH\u0016¢\u0006\u0004\bX\u0010YJ\u0017\u0010\\\u001a\u00020\u000e2\u0006\u0010[\u001a\u00020ZH\u0007¢\u0006\u0004\b\\\u0010]J\u001f\u0010b\u001a\u00020\u000e2\u0006\u0010_\u001a\u00020^2\u0006\u0010a\u001a\u00020`H\u0016¢\u0006\u0004\bb\u0010cJ\u001f\u0010d\u001a\u00020\u000e2\u0006\u0010_\u001a\u00020^2\u0006\u0010a\u001a\u00020`H\u0016¢\u0006\u0004\bd\u0010cJ\u001f\u0010f\u001a\u00020\u000e2\u0006\u0010_\u001a\u00020^2\u0006\u0010e\u001a\u00020\u0015H\u0016¢\u0006\u0004\bf\u0010gJ\u001f\u0010i\u001a\u00020\u000e2\b\u0010h\u001a\u0004\u0018\u00010\u00152\u0006\u0010 \u001a\u00020\u0015¢\u0006\u0004\bi\u0010jJ\u0017\u0010m\u001a\u00020\u000e2\u0006\u0010l\u001a\u00020kH\u0016¢\u0006\u0004\bm\u0010nJ\u001f\u0010o\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020<2\u0006\u0010*\u001a\u00020\u0015H\u0016¢\u0006\u0004\bo\u0010@J\u0017\u0010p\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u0015H\u0016¢\u0006\u0004\bp\u0010\u0018R\u0018\u0010q\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010*\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010rR\u0018\u0010s\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010rR\u0018\u0010t\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010rR\u0018\u0010u\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010rR\u0018\u0010v\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010xR\u0018\u0010z\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0018\u0010}\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001b\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001a\u0010\u0083\u0001\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R*\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R*\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R*\u0010\u0094\u0001\u001a\u00030\u0093\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R*\u0010\u009b\u0001\u001a\u00030\u009a\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R*\u0010¢\u0001\u001a\u00030¡\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R*\u0010©\u0001\u001a\u00030¨\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R*\u0010°\u0001\u001a\u00030¯\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b°\u0001\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001¨\u0006·\u0001"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/calendar/activities/CommerceCalendarHybridActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/calendar/plugins/CommerceCalendarHybridWebViewLifecyclePluginListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/calendar/plugins/AvailCalendarNavigationPlugin$AvailCalendarNavigationPluginListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/calendar/plugins/PBDSpaNavigationPlugin$PBDSpaNavigationPluginListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/calendar/plugins/PacUiSpaNavigationPlugin$PacUiSpaNavigationPluginListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/calendar/plugins/CommerceCalendarHybridUrlManagerPlugin$CommerceCalendarHybridUrlManagerPluginListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/calendar/plugins/TnpSpaNavigationPlugin$TnpSpaNavigationPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenForSSOListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$SSOTokenUpdateListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenForSSOListener;", "<init>", "()V", "", "showLoader", "hideLoader", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "setPluginListeners", "(Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;)V", "", "jwtToken", "onReadyForSSO", "(Ljava/lang/String;)V", "navigateToLogin", "fetchJwtToken", "", "Ljava/net/HttpCookie;", "cookies", "setCookiesForSSO", "(Ljava/util/List;)V", "entryPointId", "notifySuccessToSSOTokenUpdateListeners", "ssoErrorType", "notifyErrorToSSOTokenUpdateListeners", "Ljava/lang/Runnable;", "runnable", "runOnUIThread", "(Ljava/lang/Runnable;)V", "showErrorBannerMessage", "navigateToCmeParkReservations", CommerceCalendarHybridActivity.BUNDLE_URL, "navigateToBrowser", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "onDestroy", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "trackStateTitle", "", "", "contextDataMap", "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "trackActionTitle", "onReceivedTrackActionData", "Landroid/webkit/WebView;", "webView", "s", "onStart", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "", "i", "onLoading", "(Landroid/webkit/WebView;ILjava/lang/String;)V", "onFinish", "s1", "onReady", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "onCancel", "i1", "onError", "(Landroid/webkit/WebView;IILjava/lang/String;Ljava/lang/String;)V", "onTimeout", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "onDisabled", "navigateBack", "finish", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "requestTokenReadyForSSOListener", "requestTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/calendar/managers/CommerceCalendarHybridDataManager$JwtTokenResponseEvent;", "event", "onFetchJwtToken", "(Lcom/disney/wdpro/commerce_hybrid_ui/calendar/managers/CommerceCalendarHybridDataManager$JwtTokenResponseEvent;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;", "ssoPlugin", "Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;", "entryPointsConfig", "onTokenUpdateReady", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;)V", "onTokenUpdateSuccess", "error", "onTokenUpdateFailure", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Ljava/lang/String;)V", "jwt", "setCookiesIfJWTNotNullAndNotifySuccess", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;", "getOneIDAccessTokenReadyForSSOListener", "getOneIDAccessTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;)V", "injectCustomHeadersIntoWebView", "onInterceptUrl", "entryPoint", "Ljava/lang/String;", CommerceCalendarHybridActivity.BUNDLE_PRODUCT_TYPE, CommerceCalendarHybridActivity.BUNDLE_ENTITLEMENT_ID, CommerceCalendarHybridActivity.BUNDLE_RESERVATION_ID, "webview", "Landroid/webkit/WebView;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", EnchantingExtrasConstants.CONFIG_DETAIL_FLOW, "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "Landroid/view/View;", "loaderContainer", "Landroid/view/View;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "", "isFirstLoad", "Z", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/k;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "environment", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "getEnvironment", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "setEnvironment", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/calendar/managers/CommerceCalendarHybridDataManager;", "commerceCalendarHybridDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/calendar/managers/CommerceCalendarHybridDataManager;", "getCommerceCalendarHybridDataManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/calendar/managers/CommerceCalendarHybridDataManager;", "setCommerceCalendarHybridDataManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/calendar/managers/CommerceCalendarHybridDataManager;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "commerceHybridSecretConfig", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "getCommerceHybridSecretConfig", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "setCommerceHybridSecretConfig", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "globalResourceManager", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "getGlobalResourceManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "setGlobalResourceManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;)V", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nCommerceCalendarHybridActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommerceCalendarHybridActivity.kt\ncom/disney/wdpro/commerce_hybrid_ui/calendar/activities/CommerceCalendarHybridActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,720:1\n1#2:721\n29#3:722\n*S KotlinDebug\n*F\n+ 1 CommerceCalendarHybridActivity.kt\ncom/disney/wdpro/commerce_hybrid_ui/calendar/activities/CommerceCalendarHybridActivity\n*L\n668#1:722\n*E\n"})
public final class CommerceCalendarHybridActivity extends com.disney.wdpro.support.activities.f implements WebAnalyticsPluginListener, CommerceCalendarHybridWebViewLifecyclePluginListener, AvailCalendarNavigationPlugin.AvailCalendarNavigationPluginListener, PBDSpaNavigationPlugin.PBDSpaNavigationPluginListener, PacUiSpaNavigationPlugin.PacUiSpaNavigationPluginListener, CommerceCalendarHybridUrlManagerPlugin.CommerceCalendarHybridUrlManagerPluginListener, TnpSpaNavigationPlugin.TnpSpaNavigationPluginListener, SSOPlugin.RequestTokenForSSOListener, SSOPlugin.SSOTokenUpdateListener, SSOPlugin.GetOneIDAccessTokenForSSOListener {

    @NotNull
    private static final String BUNDLE_ENTITLEMENT_ID = "entitlementId";

    @NotNull
    public static final String BUNDLE_ENTRY_POINT_KEY = "entryPoint";

    @NotNull
    private static final String BUNDLE_PRODUCT_TYPE = "productTypeId";

    @NotNull
    private static final String BUNDLE_RESERVATION_ID = "reservationId";

    @NotNull
    private static final String BUNDLE_URL = "url";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public k analyticsHelper;

    @Inject
    public CommerceCalendarHybridDataManager commerceCalendarHybridDataManager;

    @Inject
    public CommerceHybridSecretConfig commerceHybridSecretConfig;

    @Nullable
    private HybridWebConfig config;

    @Nullable
    private HybridCoordinator coordinator;

    @Nullable
    private String entitlementId;

    @Nullable
    private String entryPoint;

    @Inject
    public CommerceHybridEnvironment environment;

    @Inject
    public GlobalResourceManager globalResourceManager;
    private boolean isFirstLoad = true;

    @Nullable
    private VistaRadialLoader loader;

    @Nullable
    private View loaderContainer;

    @Nullable
    private String productTypeId;

    @Inject
    public ProfileConfiguration profileConfiguration;

    @Inject
    public ProfileManager profileManager;

    @Nullable
    private String reservationId;

    @Nullable
    private String url;

    @Nullable
    private WebView webview;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0007J&\u0010\u0010\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0007J0\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/calendar/activities/CommerceCalendarHybridActivity$Companion;", "", "<init>", "()V", "BUNDLE_ENTRY_POINT_KEY", "", "BUNDLE_PRODUCT_TYPE", "BUNDLE_URL", "BUNDLE_ENTITLEMENT_ID", "BUNDLE_RESERVATION_ID", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "entryPoint", CommerceCalendarHybridActivity.BUNDLE_URL, "createIntentWithProductType", CommerceCalendarHybridActivity.BUNDLE_PRODUCT_TYPE, CommerceCalendarHybridActivity.BUNDLE_ENTITLEMENT_ID, CommerceCalendarHybridActivity.BUNDLE_RESERVATION_ID, "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@Nullable Context context, @Nullable String entryPoint, @Nullable String url) {
            Intent intent = new Intent(context, (Class<?>) CommerceCalendarHybridActivity.class);
            intent.putExtra("entryPoint", entryPoint);
            intent.putExtra(CommerceCalendarHybridActivity.BUNDLE_URL, url);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            return intent;
        }

        @JvmStatic
        @NotNull
        public final Intent createIntentWithProductType(@Nullable Context context, @Nullable String entryPoint, @Nullable String productTypeId) {
            Intent intent = new Intent(context, (Class<?>) CommerceCalendarHybridActivity.class);
            intent.putExtra("entryPoint", entryPoint);
            intent.putExtra(CommerceCalendarHybridActivity.BUNDLE_PRODUCT_TYPE, productTypeId);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            return intent;
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@Nullable Context context, @Nullable String entryPoint, @Nullable String entitlementId, @Nullable String reservationId) {
            Intent intent = new Intent(context, (Class<?>) CommerceCalendarHybridActivity.class);
            intent.putExtra("entryPoint", entryPoint);
            intent.putExtra(CommerceCalendarHybridActivity.BUNDLE_ENTITLEMENT_ID, entitlementId);
            intent.putExtra(CommerceCalendarHybridActivity.BUNDLE_RESERVATION_ID, reservationId);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            return intent;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.commerce_hybrid_ui.calendar.activities.CommerceCalendarHybridActivity$onCreate$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/disney/wdpro/commerce_hybrid_ui/calendar/activities/CommerceCalendarHybridActivity$onCreate$1", "Landroidx/fragment/app/FragmentManager$m;", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroidx/fragment/app/Fragment;", "f", "Landroid/view/View;", "v", "Landroid/os/Bundle;", "savedInstanceState", "", "onFragmentViewCreated", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C00131 extends FragmentManager.m {
        C00131() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onFragmentViewCreated$lambda$0(CommerceCalendarHybridActivity commerceCalendarHybridActivity, Boolean bool) {
            HybridCoordinator hybridCoordinator = commerceCalendarHybridActivity.coordinator;
            Intrinsics.checkNotNull(hybridCoordinator);
            String str = commerceCalendarHybridActivity.entryPoint;
            HybridUtilities hybridUtilities = HybridUtilities.INSTANCE;
            String str2 = commerceCalendarHybridActivity.entryPoint;
            Intrinsics.checkNotNull(str2);
            hybridCoordinator.load(str, hybridUtilities.getEntryPointDetails(str2, commerceCalendarHybridActivity.productTypeId, commerceCalendarHybridActivity.reservationId, commerceCalendarHybridActivity.entitlementId).getUrlTokens());
        }

        public void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle savedInstanceState) {
            int iHashCode;
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            Intrinsics.checkNotNullParameter(v, "v");
            super.onFragmentViewCreated(fm, f, v, savedInstanceState);
            if (f instanceof HybridFragment) {
                CommerceCalendarHybridActivity commerceCalendarHybridActivity = CommerceCalendarHybridActivity.this;
                HybridCoordinator hybridCoordinator = commerceCalendarHybridActivity.coordinator;
                Intrinsics.checkNotNull(hybridCoordinator);
                commerceCalendarHybridActivity.webview = hybridCoordinator.getHybridFragment().webView;
                String str = CommerceCalendarHybridActivity.this.entryPoint;
                if (str != null && ((iHashCode = str.hashCode()) == -1029765145 ? str.equals(HybridUtilities.ENTRY_POINT_VIEW_RESERVATION) : !(iHashCode == -941919125 ? !str.equals(HybridUtilities.ENTRY_POINT_ADD_RESERVATION) : !(iHashCode == 1170000058 && str.equals(HybridUtilities.ENTRY_POINT_MEP_ACCESS_CALENDAR))))) {
                    if (CommerceCalendarHybridActivity.this.isUserLoggedIn() && ((com.disney.wdpro.commons.d) CommerceCalendarHybridActivity.this).authenticationManager.getTrustLevel().isHigh()) {
                        CommerceCalendarHybridActivity.this.fetchJwtToken();
                        return;
                    } else {
                        CommerceCalendarHybridActivity.this.navigateToLogin();
                        return;
                    }
                }
                if (!CommerceCalendarHybridActivity.this.isFirstLoad) {
                    HybridCoordinator hybridCoordinator2 = CommerceCalendarHybridActivity.this.coordinator;
                    Intrinsics.checkNotNull(hybridCoordinator2);
                    String str2 = CommerceCalendarHybridActivity.this.entryPoint;
                    HybridUtilities hybridUtilities = HybridUtilities.INSTANCE;
                    String str3 = CommerceCalendarHybridActivity.this.entryPoint;
                    Intrinsics.checkNotNull(str3);
                    hybridCoordinator2.load(str2, hybridUtilities.getEntryPointDetails(str3, CommerceCalendarHybridActivity.this.productTypeId, CommerceCalendarHybridActivity.this.reservationId, CommerceCalendarHybridActivity.this.entitlementId).getUrlTokens());
                    return;
                }
                CommerceCalendarHybridActivity.this.isFirstLoad = false;
                if (b0.INSTANCE.a()) {
                    CookieManager cookieManager = CookieManager.getInstance();
                    final CommerceCalendarHybridActivity commerceCalendarHybridActivity2 = CommerceCalendarHybridActivity.this;
                    cookieManager.removeAllCookies(new ValueCallback() { // from class: com.disney.wdpro.commerce_hybrid_ui.calendar.activities.i
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            CommerceCalendarHybridActivity.C00131.onFragmentViewCreated$lambda$0(commerceCalendarHybridActivity2, (Boolean) obj);
                        }
                    });
                    return;
                }
                HybridCoordinator hybridCoordinator3 = CommerceCalendarHybridActivity.this.coordinator;
                Intrinsics.checkNotNull(hybridCoordinator3);
                String str4 = CommerceCalendarHybridActivity.this.entryPoint;
                HybridUtilities hybridUtilities2 = HybridUtilities.INSTANCE;
                String str5 = CommerceCalendarHybridActivity.this.entryPoint;
                Intrinsics.checkNotNull(str5);
                hybridCoordinator3.load(str4, hybridUtilities2.getEntryPointDetails(str5, CommerceCalendarHybridActivity.this.productTypeId, CommerceCalendarHybridActivity.this.reservationId, CommerceCalendarHybridActivity.this.entitlementId).getUrlTokens());
            }
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@Nullable Context context, @Nullable String str, @Nullable String str2) {
        return INSTANCE.createIntent(context, str, str2);
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntentWithProductType(@Nullable Context context, @Nullable String str, @Nullable String str2) {
        return INSTANCE.createIntentWithProductType(context, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchJwtToken() {
        getCommerceCalendarHybridDataManager().fetchJwtToken();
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

    private final void navigateToBrowser(String url) {
        try {
            ((com.disney.wdpro.commons.d) this).navigator.o(new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(url))).m());
        } catch (ActivityNotFoundException unused) {
        }
    }

    private final void navigateToCmeParkReservations() {
        try {
            DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b();
            bVar.j(ParkReservationsConstants.PARK_RESERVATION_DEEP_LINK);
            ((com.disney.wdpro.commons.d) this).navigator.o(bVar.k());
        } catch (ActivityNotFoundException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void navigateToLogin() {
        navigate((String) null, getProfileConfiguration().getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(this).withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.commerce_hybrid_ui.calendar.activities.CommerceCalendarHybridActivity.navigateToLogin.1
            public boolean onCancel() {
                CommerceCalendarHybridActivity.this.finish();
                return true;
            }

            public boolean onError() {
                return false;
            }

            public boolean onSuccess() {
                return false;
            }
        }).build());
    }

    private final void notifyErrorToSSOTokenUpdateListeners(final String ssoErrorType) {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.calendar.activities.g
            @Override // java.lang.Runnable
            public final void run() {
                CommerceCalendarHybridActivity.notifyErrorToSSOTokenUpdateListeners$lambda$0(this.a, ssoErrorType);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyErrorToSSOTokenUpdateListeners$lambda$0(CommerceCalendarHybridActivity commerceCalendarHybridActivity, String str) {
        HybridCoordinator hybridCoordinator = commerceCalendarHybridActivity.coordinator;
        SSOPlugin sSOPlugin = hybridCoordinator != null ? hybridCoordinator.getSSOPlugin() : null;
        Intrinsics.checkNotNull(sSOPlugin);
        commerceCalendarHybridActivity.onTokenUpdateFailure(sSOPlugin, str);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void notifySuccessToSSOTokenUpdateListeners(final String entryPointId) {
        SSOPlugin sSOPlugin;
        HybridUtilities hybridUtilities = HybridUtilities.INSTANCE;
        HybridWebConfig hybridWebConfig = this.config;
        EntryPointsConfig entryPointsConfigFindEntryPointsConfig = hybridUtilities.findEntryPointsConfig(entryPointId, hybridWebConfig != null ? hybridWebConfig.getEntryPoints() : null);
        if (entryPointsConfigFindEntryPointsConfig == null) {
            entryPointsConfigFindEntryPointsConfig = new EntryPointsConfig();
            switch (entryPointId.hashCode()) {
                case -1029765145:
                    if (entryPointId.equals(HybridUtilities.ENTRY_POINT_VIEW_RESERVATION)) {
                        entryPointsConfigFindEntryPointsConfig.setStartUrl(getEnvironment().getHybridReservationViewCancelUrl());
                    }
                    break;
                case -941919125:
                    if (entryPointId.equals(HybridUtilities.ENTRY_POINT_ADD_RESERVATION)) {
                        entryPointsConfigFindEntryPointsConfig.setStartUrl(getEnvironment().getHybridReservationReserveDaysUrl());
                    }
                    break;
                case -643080601:
                    if (entryPointId.equals(HybridUtilities.ENTRY_POINT_ADMISSION_CALENDAR)) {
                        entryPointsConfigFindEntryPointsConfig.setStartUrl(y.b(this.url) ? getEnvironment().getHybridAdmissionCalendarUrl() : this.url);
                    }
                    break;
                case 1170000058:
                    if (entryPointId.equals(HybridUtilities.ENTRY_POINT_MEP_ACCESS_CALENDAR)) {
                        entryPointsConfigFindEntryPointsConfig.setStartUrl(this.url);
                    }
                    break;
            }
        }
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator != null && (sSOPlugin = hybridCoordinator.getSSOPlugin()) != null) {
            sSOPlugin.setEntryPointsConfig(entryPointsConfigFindEntryPointsConfig);
        }
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.calendar.activities.h
            @Override // java.lang.Runnable
            public final void run() {
                CommerceCalendarHybridActivity.notifySuccessToSSOTokenUpdateListeners$lambda$0(this.a, entryPointId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifySuccessToSSOTokenUpdateListeners$lambda$0(CommerceCalendarHybridActivity commerceCalendarHybridActivity, String str) {
        HybridCoordinator hybridCoordinator = commerceCalendarHybridActivity.coordinator;
        if (hybridCoordinator != null) {
            HybridUtilities hybridUtilities = HybridUtilities.INSTANCE;
            String str2 = commerceCalendarHybridActivity.entryPoint;
            Intrinsics.checkNotNull(str2);
            hybridCoordinator.load(str, hybridUtilities.getEntryPointDetails(str2, commerceCalendarHybridActivity.productTypeId, commerceCalendarHybridActivity.reservationId, commerceCalendarHybridActivity.entitlementId).getUrlTokens());
        }
    }

    private final void onReadyForSSO(final String jwtToken) {
        if (!this.isFirstLoad) {
            String str = this.entryPoint;
            Intrinsics.checkNotNull(str);
            setCookiesIfJWTNotNullAndNotifySuccess(jwtToken, str);
            return;
        }
        this.isFirstLoad = false;
        if (b0.INSTANCE.a()) {
            CookieManager.getInstance().removeAllCookies(new ValueCallback() { // from class: com.disney.wdpro.commerce_hybrid_ui.calendar.activities.a
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    CommerceCalendarHybridActivity.onReadyForSSO$lambda$0(this.a, jwtToken, (Boolean) obj);
                }
            });
            return;
        }
        String str2 = this.entryPoint;
        Intrinsics.checkNotNull(str2);
        setCookiesIfJWTNotNullAndNotifySuccess(jwtToken, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReadyForSSO$lambda$0(CommerceCalendarHybridActivity commerceCalendarHybridActivity, String str, Boolean bool) {
        String str2 = commerceCalendarHybridActivity.entryPoint;
        Intrinsics.checkNotNull(str2);
        commerceCalendarHybridActivity.setCookiesIfJWTNotNullAndNotifySuccess(str, str2);
    }

    private final void runOnUIThread(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            new Handler(Looper.getMainLooper()).post(runnable);
        } else {
            runnable.run();
        }
    }

    private final void setCookiesForSSO(List<HttpCookie> cookies) {
        SSOPlugin sSOPlugin;
        CookiePlugin cookiePlugin;
        HybridCoordinator hybridCoordinator = this.coordinator;
        List<HttpCookie> cookies2 = (hybridCoordinator == null || (cookiePlugin = hybridCoordinator.getCookiePlugin()) == null) ? null : cookiePlugin.getCookies();
        if (cookies2 == null) {
            cookies2 = new ArrayList<>();
        }
        HybridUtilities.INSTANCE.removeDuplicateJwtCookies(cookies2);
        cookies2.addAll(cookies);
        HybridCoordinator hybridCoordinator2 = this.coordinator;
        if (hybridCoordinator2 == null || (sSOPlugin = hybridCoordinator2.getSSOPlugin()) == null) {
            return;
        }
        sSOPlugin.setCookies(cookies2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCookiesIfJWTNotNullAndNotifySuccess$lambda$0(String str, CommerceCalendarHybridActivity commerceCalendarHybridActivity, String str2) {
        if (!TextUtils.isEmpty(str)) {
            Calendar calendar = Calendar.getInstance();
            calendar.add(13, CommerceHybridConstants.TIMEOUT_INTERVAL);
            String str3 = new SimpleDateFormat(CommerceHybridConstants.DATE_TIME_ISO_FORMAT, Locale.getDefault()).format(calendar.getTime());
            ArrayList arrayList = new ArrayList();
            arrayList.add(new HttpCookie(CommerceHybridConstants.JWT_COOKIE_NAME, str));
            arrayList.add(new HttpCookie(CommerceHybridConstants.TIMEOUT_COOKIE_NAME, str3));
            commerceCalendarHybridActivity.setCookiesForSSO(arrayList);
        }
        commerceCalendarHybridActivity.notifySuccessToSSOTokenUpdateListeners(str2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x00c4  */
    private final void setPluginListeners(HybridCoordinator coordinator) {
        String str;
        String hybridReservationViewCancelUrl;
        coordinator.getWebAnalyticsPlugin().setWebAnalyticsPluginListener(this);
        coordinator.getWebViewLifecyclePlugin().setWebViewLifecyclePluginListener(this);
        Plugin plugin = coordinator.getPlugin("AvailCalendarNavigationPlugin");
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.AvailCalendarNavigationPlugin");
        ((AvailCalendarNavigationPlugin) plugin).setListener(this);
        Plugin plugin2 = coordinator.getPlugin("PBDSpaPlugin");
        Intrinsics.checkNotNull(plugin2, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.PBDSpaNavigationPlugin");
        ((PBDSpaNavigationPlugin) plugin2).setListener(this);
        Plugin plugin3 = coordinator.getPlugin("pacUINavigationPlugin");
        Intrinsics.checkNotNull(plugin3, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.PacUiSpaNavigationPlugin");
        ((PacUiSpaNavigationPlugin) plugin3).setListener(this);
        Plugin plugin4 = coordinator.getPlugin("TNPSpaPlugin");
        Intrinsics.checkNotNull(plugin4, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.TnpSpaNavigationPlugin");
        ((TnpSpaNavigationPlugin) plugin4).setListener(this);
        Plugin plugin5 = coordinator.getPlugin(CommerceCalendarHybridUrlManagerPlugin.ID);
        Intrinsics.checkNotNull(plugin5, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.CommerceCalendarHybridUrlManagerPlugin");
        CommerceCalendarHybridUrlManagerPlugin commerceCalendarHybridUrlManagerPlugin = (CommerceCalendarHybridUrlManagerPlugin) plugin5;
        String str2 = this.url;
        if ((str2 == null || str2.length() == 0) && (str = this.entryPoint) != null) {
            switch (str) {
                case "viewReservation":
                    hybridReservationViewCancelUrl = getEnvironment().getHybridReservationViewCancelUrl();
                    break;
                case "addReservation":
                    hybridReservationViewCancelUrl = getEnvironment().getHybridReservationReserveDaysUrl();
                    break;
                case "admissionCalendar":
                    String str3 = this.url;
                    hybridReservationViewCancelUrl = (str3 != null && str3.length() != 0) ? this.url : getEnvironment().getHybridAdmissionCalendarUrl();
                    break;
                case "mepAccessCalendar":
                    hybridReservationViewCancelUrl = this.url;
                    break;
                default:
                    hybridReservationViewCancelUrl = this.url;
                    break;
            }
        } else {
            hybridReservationViewCancelUrl = this.url;
        }
        commerceCalendarHybridUrlManagerPlugin.init(hybridReservationViewCancelUrl, this);
        if (Intrinsics.areEqual(HybridUtilities.ENTRY_POINT_VIEW_RESERVATION, this.entryPoint) || Intrinsics.areEqual(HybridUtilities.ENTRY_POINT_ADD_RESERVATION, this.entryPoint) || Intrinsics.areEqual(HybridUtilities.ENTRY_POINT_MEP_ACCESS_CALENDAR, this.entryPoint)) {
            SSOPlugin sSOPlugin = coordinator.getSSOPlugin();
            HybridWebConfig hybridWebConfig = this.config;
            if ((hybridWebConfig != null ? hybridWebConfig.getEntryPoints() : null) != null) {
                HybridUtilities hybridUtilities = HybridUtilities.INSTANCE;
                String str4 = this.entryPoint;
                Intrinsics.checkNotNull(str4);
                HybridWebConfig hybridWebConfig2 = this.config;
                sSOPlugin.setEntryPointsConfig(hybridUtilities.findEntryPointsConfig(str4, hybridWebConfig2 != null ? hybridWebConfig2.getEntryPoints() : null));
            }
            sSOPlugin.setRequestTokenForSSOListener(this);
            sSOPlugin.setGetOneIdAccessTokenForSSOListener(this);
            sSOPlugin.addSSOTokenUpdateListener(this);
        }
    }

    private final void showErrorBannerMessage() {
        com.disney.wdpro.support.dialog.c.b bVar = new com.disney.wdpro.support.dialog.c.b(getGlobalResourceManager().getHybridText(CouchbaseResourceConstants.HybridConstants.COMMON_ERROR_MESSAGE), CommerceCalendarHybridActivity.class.getSimpleName(), this);
        bVar.g().w(com.disney.wdpro.support.dialog.c.a.MESSAGE);
        bVar.c(new ErrorBannerFragment.d() { // from class: com.disney.wdpro.commerce_hybrid_ui.calendar.activities.CommerceCalendarHybridActivity.showErrorBannerMessage.1
            public void onErrorBannerDismiss(String tag) {
                CommerceCalendarHybridActivity.this.finish();
            }

            public void onErrorBannerRetry(String tag) {
            }
        });
        com.disney.wdpro.support.dialog.c.n(bVar, getSupportFragmentManager(), CommerceCalendarHybridActivity.class.getSimpleName());
    }

    private final void showLoader() {
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.u();
        }
        View view = this.loaderContainer;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.PBDSpaNavigationPlugin.PBDSpaNavigationPluginListener, com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.PacUiSpaNavigationPlugin.PacUiSpaNavigationPluginListener, com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.TnpSpaNavigationPlugin.TnpSpaNavigationPluginListener
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    @NotNull
    public final k getAnalyticsHelper() {
        k kVar = this.analyticsHelper;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    @NotNull
    public final CommerceCalendarHybridDataManager getCommerceCalendarHybridDataManager() {
        CommerceCalendarHybridDataManager commerceCalendarHybridDataManager = this.commerceCalendarHybridDataManager;
        if (commerceCalendarHybridDataManager != null) {
            return commerceCalendarHybridDataManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commerceCalendarHybridDataManager");
        return null;
    }

    @NotNull
    public final CommerceHybridSecretConfig getCommerceHybridSecretConfig() {
        CommerceHybridSecretConfig commerceHybridSecretConfig = this.commerceHybridSecretConfig;
        if (commerceHybridSecretConfig != null) {
            return commerceHybridSecretConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commerceHybridSecretConfig");
        return null;
    }

    @NotNull
    public final CommerceHybridEnvironment getEnvironment() {
        CommerceHybridEnvironment commerceHybridEnvironment = this.environment;
        if (commerceHybridEnvironment != null) {
            return commerceHybridEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("environment");
        return null;
    }

    @NotNull
    public final GlobalResourceManager getGlobalResourceManager() {
        GlobalResourceManager globalResourceManager = this.globalResourceManager;
        if (globalResourceManager != null) {
            return globalResourceManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("globalResourceManager");
        return null;
    }

    public void getOneIDAccessTokenForSSO(@NotNull SSOPlugin.GetOneIDAccessTokenReadyForSSOListener getOneIDAccessTokenReadyForSSOListener) {
        Intrinsics.checkNotNullParameter(getOneIDAccessTokenReadyForSSOListener, "getOneIDAccessTokenReadyForSSOListener");
        if (((com.disney.wdpro.commons.d) this).authenticationManager.isUserAuthenticated()) {
            getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO(((com.disney.wdpro.commons.d) this).authenticationManager.getAccessToken(), ((com.disney.wdpro.commons.d) this).authenticationManager.e());
        } else {
            getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO((String) null, (String) null);
        }
    }

    @NotNull
    public final ProfileConfiguration getProfileConfiguration() {
        ProfileConfiguration profileConfiguration = this.profileConfiguration;
        if (profileConfiguration != null) {
            return profileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileConfiguration");
        return null;
    }

    @NotNull
    public final ProfileManager getProfileManager() {
        ProfileManager profileManager = this.profileManager;
        if (profileManager != null) {
            return profileManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileManager");
        return null;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.CommerceCalendarHybridWebViewLifecyclePluginListener
    public void injectCustomHeadersIntoWebView(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, BUNDLE_URL);
        CustomHeaderInjectionHelper customHeaderInjectionHelper = CustomHeaderInjectionHelper.INSTANCE;
        customHeaderInjectionHelper.inject(getCommerceHybridSecretConfig().getCustomHeaderEnabled(), webView, customHeaderInjectionHelper.getHeaders(getCommerceHybridSecretConfig()), getEnvironment().getWebBaseUrl());
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.AvailCalendarNavigationPlugin.AvailCalendarNavigationPluginListener, com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.PBDSpaNavigationPlugin.PBDSpaNavigationPluginListener, com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.PacUiSpaNavigationPlugin.PacUiSpaNavigationPluginListener, com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.TnpSpaNavigationPlugin.TnpSpaNavigationPluginListener
    public void navigateBack() {
        onBackPressed();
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

    public void onCancel(@NotNull WebView webView, int i, @NotNull String s) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        hideLoader();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Map mapEmptyMap;
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((CommerceHybridComponentProvider) application).getCommerceHybridComponent().inject(this);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.entryPoint = extras.getString("entryPoint");
            this.url = extras.getString(BUNDLE_URL);
            this.productTypeId = extras.getString(BUNDLE_PRODUCT_TYPE);
            this.entitlementId = extras.getString(BUNDLE_ENTITLEMENT_ID);
            this.reservationId = extras.getString(BUNDLE_RESERVATION_ID);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_common_hybrid_with_loader);
        try {
            getStackComponent().getToolbar().hide();
        } catch (UnsupportedOperationException e) {
            e.getMessage();
        }
        this.loaderContainer = findViewById(R.id.commerce_hybrid_loader_container);
        this.loader = findViewById(R.id.commerce_hybrid_loader);
        String hybridText = getGlobalResourceManager().getHybridText(CouchbaseResourceConstants.HybridConstants.LOADING);
        com.disney.wdpro.support.radial_spinner.g gVar = new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i(hybridText, hybridText, Integer.valueOf(getResources().getColor(R.color.black, getTheme()))), com.disney.wdpro.support.radial_spinner.h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, new Function0() { // from class: com.disney.wdpro.commerce_hybrid_ui.calendar.activities.e
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, new Function0() { // from class: com.disney.wdpro.commerce_hybrid_ui.calendar.activities.f
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
        String simpleName = CommerceCalendarHybridActivity.class.getSimpleName();
        t.c cVar = t.c.COMMERCE;
        t.b bVar = t.b.FULL;
        String str = this.entryPoint;
        if (str == null || (mapEmptyMap = MapsKt.mapOf(TuplesKt.to("entryPoint", str))) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        com.disney.wdpro.support.radial_spinner.a aVar = new com.disney.wdpro.support.radial_spinner.a("HybridPageLoad", simpleName, cVar, bVar, mapEmptyMap);
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.i(gVar, aVar);
        }
        VistaRadialLoader vistaRadialLoader2 = this.loader;
        if (vistaRadialLoader2 != null) {
            vistaRadialLoader2.u();
        }
        HybridUtilities hybridUtilities = HybridUtilities.INSTANCE;
        String str2 = this.entryPoint;
        Intrinsics.checkNotNull(str2);
        this.config = hybridUtilities.createHybridWebConfig(str2, getEnvironment(), this.url);
        ArrayList arrayList = new ArrayList();
        arrayList.add(WebAnalyticsPlugin.class);
        arrayList.add(WebViewLifecyclePlugin.class);
        arrayList.add(CookiePlugin.class);
        arrayList.add(AvailCalendarNavigationPlugin.class);
        arrayList.add(PBDSpaNavigationPlugin.class);
        arrayList.add(PacUiSpaNavigationPlugin.class);
        arrayList.add(TnpSpaNavigationPlugin.class);
        arrayList.add(CommerceCalendarHybridUrlManagerPlugin.class);
        arrayList.add(SSOPlugin.class);
        HybridWebConfig hybridWebConfig = this.config;
        String str3 = this.entryPoint;
        Intrinsics.checkNotNull(str3);
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(this, hybridWebConfig, arrayList, hybridUtilities.getCookiesByEntryPoint(str3), CustomHeaderInjectionHelper.INSTANCE.getHeaders(getCommerceHybridSecretConfig()));
        this.coordinator = hybridCoordinatorMakeCoordinator;
        Intrinsics.checkNotNull(hybridCoordinatorMakeCoordinator);
        setPluginListeners(hybridCoordinatorMakeCoordinator);
        com.disney.wdpro.aligator.c cVar2 = ((com.disney.wdpro.commons.d) this).navigator;
        HybridCoordinator hybridCoordinator = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        cVar2.v(hybridCoordinator.getHybridFragment()).o(R.id.hybridfragment).m().navigate();
        getSupportFragmentManager().t1(new C00131(), false);
        if (b0.INSTANCE.a()) {
            return;
        }
        HybridCoordinator hybridCoordinator2 = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator2);
        hybridCoordinator2.load(this.entryPoint, (Map) null);
    }

    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        if (b0.INSTANCE.a()) {
            HybridUtilities hybridUtilities = HybridUtilities.INSTANCE;
            CookieManager cookieManager = CookieManager.getInstance();
            Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
            hybridUtilities.clearCookies(cookieManager);
        }
        WebView webView = this.webview;
        if (webView != null) {
            WebViewInstrumentationCallbacks.loadUrlCalled(webView);
            webView.loadUrl(CommerceHybridConstants.EMPTY_URL);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDisabled() {
        hideLoader();
        String strA = m.a(getString(R.string.cb_system_web_view_disabled));
        if (strA.length() == 0) {
            strA = getString(R.string.system_web_view_disabled_message);
            Intrinsics.checkNotNullExpressionValue(strA, "getString(...)");
        }
        a0 a0VarA = a0.Companion.a(strA);
        a0VarA.R(new a0.a() { // from class: com.disney.wdpro.commerce_hybrid_ui.calendar.activities.CommerceCalendarHybridActivity.onDisabled.1
            public void onCloseDialog() {
                CommerceCalendarHybridActivity.this.finish();
            }
        });
        a0VarA.show(getSupportFragmentManager(), (String) null);
    }

    public void onError(@NotNull WebView webView, int i, int i1, @NotNull String s, @NotNull String s1) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(s1, "s1");
        hideLoader();
    }

    @Subscribe
    public final void onFetchJwtToken(@NotNull CommerceCalendarHybridDataManager.JwtTokenResponseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        onReadyForSSO(event.jwtToken);
    }

    public void onFinish(@NotNull WebView webView, @NotNull String s) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        hideLoader();
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.calendar.plugins.CommerceCalendarHybridUrlManagerPlugin.CommerceCalendarHybridUrlManagerPluginListener
    public void onInterceptUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, BUNDLE_URL);
        if (StringsKt.contains$default(url, UniversalCheckoutConstants.ENTRY_RESERVATION_URL, false, 2, (Object) null)) {
            navigateToCmeParkReservations();
        } else {
            navigateToBrowser(url);
        }
    }

    public void onLoading(@NotNull WebView webView, int i, @NotNull String s) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        showLoader();
    }

    @Subscribe
    public final void onLoginEvent(@NotNull ProfileManager.LoginDataEvent loginDataEvent) {
        Intrinsics.checkNotNullParameter(loginDataEvent, "loginDataEvent");
        if (loginDataEvent.isSuccess()) {
            fetchJwtToken();
        } else {
            hideLoader();
            showErrorBannerMessage();
        }
    }

    public void onReady(@NotNull WebView webView, @NotNull String s, @NotNull String s1) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(s1, "s1");
        hideLoader();
    }

    public void onReceivedTrackActionData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String trackActionTitle, @Nullable Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (contextDataMap == null || trackActionTitle == null || trackActionTitle.length() == 0) {
            return;
        }
        for (Map.Entry<String, Object> entry : contextDataMap.entrySet()) {
            entry.setValue(entry.getValue().toString());
        }
        getAnalyticsHelper().b(trackActionTitle, contextDataMap);
    }

    public void onReceivedTrackStateData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String trackStateTitle, @Nullable Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (contextDataMap == null || trackStateTitle == null || trackStateTitle.length() == 0) {
            return;
        }
        for (Map.Entry<String, Object> entry : contextDataMap.entrySet()) {
            entry.setValue(entry.getValue().toString());
        }
        getAnalyticsHelper().d(trackStateTitle, Reflection.getOrCreateKotlinClass(CommerceCalendarHybridActivity.class).getSimpleName(), contextDataMap);
    }

    public void onStart(@NotNull WebView webView, @NotNull String s) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        showLoader();
    }

    public void onTimeout(@NotNull WebView webView, int i, @NotNull String s, @NotNull String s1) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(s1, "s1");
        hideLoader();
    }

    public void onTokenUpdateFailure(@NotNull SSOPlugin ssoPlugin, @NotNull String error) {
        Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
        Intrinsics.checkNotNullParameter(error, "error");
    }

    public void onTokenUpdateReady(@NotNull SSOPlugin ssoPlugin, @NotNull EntryPointsConfig entryPointsConfig) {
        Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
        Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
    }

    public void onTokenUpdateSuccess(@NotNull SSOPlugin ssoPlugin, @NotNull EntryPointsConfig entryPointsConfig) {
        Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
        Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
    }

    public void requestTokenForSSO(@Nullable SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener) {
        if (isUserLoggedIn() && ((com.disney.wdpro.commons.d) this).authenticationManager.getTrustLevel().isHigh()) {
            runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.calendar.activities.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.fetchJwtToken();
                }
            });
        } else {
            runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.calendar.activities.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.navigateToLogin();
                }
            });
        }
    }

    public final void setAnalyticsHelper(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.analyticsHelper = kVar;
    }

    public final void setCommerceCalendarHybridDataManager(@NotNull CommerceCalendarHybridDataManager commerceCalendarHybridDataManager) {
        Intrinsics.checkNotNullParameter(commerceCalendarHybridDataManager, "<set-?>");
        this.commerceCalendarHybridDataManager = commerceCalendarHybridDataManager;
    }

    public final void setCommerceHybridSecretConfig(@NotNull CommerceHybridSecretConfig commerceHybridSecretConfig) {
        Intrinsics.checkNotNullParameter(commerceHybridSecretConfig, "<set-?>");
        this.commerceHybridSecretConfig = commerceHybridSecretConfig;
    }

    public final void setCookiesIfJWTNotNullAndNotifySuccess(@Nullable final String jwt, @NotNull final String entryPointId) {
        Intrinsics.checkNotNullParameter(entryPointId, "entryPointId");
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.calendar.activities.b
            @Override // java.lang.Runnable
            public final void run() {
                CommerceCalendarHybridActivity.setCookiesIfJWTNotNullAndNotifySuccess$lambda$0(jwt, this, entryPointId);
            }
        });
    }

    public final void setEnvironment(@NotNull CommerceHybridEnvironment commerceHybridEnvironment) {
        Intrinsics.checkNotNullParameter(commerceHybridEnvironment, "<set-?>");
        this.environment = commerceHybridEnvironment;
    }

    public final void setGlobalResourceManager(@NotNull GlobalResourceManager globalResourceManager) {
        Intrinsics.checkNotNullParameter(globalResourceManager, "<set-?>");
        this.globalResourceManager = globalResourceManager;
    }

    public final void setProfileConfiguration(@NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(profileConfiguration, "<set-?>");
        this.profileConfiguration = profileConfiguration;
    }

    public final void setProfileManager(@NotNull ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(profileManager, "<set-?>");
        this.profileManager = profileManager;
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@Nullable Context context, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        return INSTANCE.createIntent(context, str, str2, str3);
    }
}
