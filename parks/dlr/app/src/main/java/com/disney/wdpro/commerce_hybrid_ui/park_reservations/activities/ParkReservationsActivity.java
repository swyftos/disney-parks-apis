package com.disney.wdpro.commerce_hybrid_ui.park_reservations.activities;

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
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commerce_hybrid_ui.R;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.common.utils.CustomHeaderInjectionHelper;
import com.disney.wdpro.commerce_hybrid_ui.common.utils.StringUtils;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConstants;
import com.disney.wdpro.commerce_hybrid_ui.park_reservations.config.ParkReservationsConstants;
import com.disney.wdpro.commerce_hybrid_ui.park_reservations.managers.ParkReservationsDataManager;
import com.disney.wdpro.commerce_hybrid_ui.park_reservations.plugins.ComHeaderNavigationPlugin;
import com.disney.wdpro.commerce_hybrid_ui.park_reservations.plugins.ParkReservationsUrlManagerPlugin;
import com.disney.wdpro.commerce_hybrid_ui.park_reservations.plugins.ParkReservationsWebViewLifecyclePluginListener;
import com.disney.wdpro.commerce_hybrid_ui.park_reservations.utils.HybridUtilities;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConstants;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.deeplink.j0;
import com.disney.wdpro.commons.deeplink.w;
import com.disney.wdpro.commons.utils.b0;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.i;
import com.disney.wdpro.support.util.a0;
import com.google.common.base.y;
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
import h70.l;
import java.net.HttpCookie;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.LinkedHashMap;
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
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u009e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 É\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0002É\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\nJ\u000f\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\nJ\u001f\u0010\u001c\u001a\u00020\u000b2\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001f\u0010\u0016J\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u0013H\u0002¢\u0006\u0004\b!\u0010\u0016J\u0017\u0010$\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000bH\u0002¢\u0006\u0004\b&\u0010\nJ\u000f\u0010'\u001a\u00020\u000bH\u0002¢\u0006\u0004\b'\u0010\nJ\u000f\u0010(\u001a\u00020\u000bH\u0002¢\u0006\u0004\b(\u0010\nJ\u0017\u0010*\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u0013H\u0002¢\u0006\u0004\b*\u0010\u0016J\u0017\u0010+\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u0013H\u0002¢\u0006\u0004\b+\u0010\u0016J\u0017\u0010,\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u0013H\u0002¢\u0006\u0004\b,\u0010\u0016J\u0019\u0010/\u001a\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010-H\u0014¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\b1\u0010\nJ\u000f\u00102\u001a\u00020\u000bH\u0014¢\u0006\u0004\b2\u0010\nJ7\u00109\u001a\u00020\u000b2\u0006\u00104\u001a\u0002032\b\u00105\u001a\u0004\u0018\u00010\u00132\u0014\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u000207\u0018\u000106H\u0016¢\u0006\u0004\b9\u0010:J7\u0010<\u001a\u00020\u000b2\u0006\u00104\u001a\u0002032\b\u0010;\u001a\u0004\u0018\u00010\u00132\u0014\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u000207\u0018\u000106H\u0016¢\u0006\u0004\b<\u0010:J\u001f\u0010@\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020\u0013H\u0016¢\u0006\u0004\b@\u0010AJ'\u0010D\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020=2\u0006\u0010C\u001a\u00020B2\u0006\u0010?\u001a\u00020\u0013H\u0016¢\u0006\u0004\bD\u0010EJ\u001f\u0010F\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020\u0013H\u0016¢\u0006\u0004\bF\u0010AJ'\u0010H\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020\u00132\u0006\u0010G\u001a\u00020\u0013H\u0016¢\u0006\u0004\bH\u0010IJ'\u0010J\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020=2\u0006\u0010C\u001a\u00020B2\u0006\u0010?\u001a\u00020\u0013H\u0016¢\u0006\u0004\bJ\u0010EJ7\u0010L\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020=2\u0006\u0010C\u001a\u00020B2\u0006\u0010K\u001a\u00020B2\u0006\u0010?\u001a\u00020\u00132\u0006\u0010G\u001a\u00020\u0013H\u0016¢\u0006\u0004\bL\u0010MJ/\u0010N\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020=2\u0006\u0010C\u001a\u00020B2\u0006\u0010?\u001a\u00020\u00132\u0006\u0010G\u001a\u00020\u0013H\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u000bH\u0016¢\u0006\u0004\bP\u0010\nJ\u000f\u0010Q\u001a\u00020\u000bH\u0016¢\u0006\u0004\bQ\u0010\nJ\u000f\u0010R\u001a\u00020\u000bH\u0016¢\u0006\u0004\bR\u0010\nJ\u0017\u0010U\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020SH\u0007¢\u0006\u0004\bU\u0010VJ\u0019\u0010Y\u001a\u00020\u000b2\b\u0010X\u001a\u0004\u0018\u00010WH\u0016¢\u0006\u0004\bY\u0010ZJ\u0017\u0010]\u001a\u00020\u000b2\u0006\u0010\\\u001a\u00020[H\u0007¢\u0006\u0004\b]\u0010^J\u001f\u0010c\u001a\u00020\u000b2\u0006\u0010`\u001a\u00020_2\u0006\u0010b\u001a\u00020aH\u0016¢\u0006\u0004\bc\u0010dJ\u001f\u0010e\u001a\u00020\u000b2\u0006\u0010`\u001a\u00020_2\u0006\u0010b\u001a\u00020aH\u0016¢\u0006\u0004\be\u0010dJ\u001f\u0010f\u001a\u00020\u000b2\u0006\u0010`\u001a\u00020_2\u0006\u0010?\u001a\u00020\u0013H\u0016¢\u0006\u0004\bf\u0010gJ!\u0010i\u001a\u00020\u000b2\b\u0010h\u001a\u0004\u0018\u00010\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\bi\u0010jJ\u0017\u0010m\u001a\u00020\u000b2\u0006\u0010l\u001a\u00020kH\u0016¢\u0006\u0004\bm\u0010nJ\u0017\u0010o\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u0013H\u0016¢\u0006\u0004\bo\u0010\u0016J\u001f\u0010p\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020=2\u0006\u0010)\u001a\u00020\u0013H\u0016¢\u0006\u0004\bp\u0010AR\u0018\u0010q\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010s\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010rR\u0018\u0010t\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010vR\u0018\u0010x\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0018\u0010{\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0018\u0010~\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001a\u0010\u0081\u0001\u001a\u00030\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R*\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R*\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R*\u0010\u0092\u0001\u001a\u00030\u0091\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R*\u0010\u0099\u0001\u001a\u00030\u0098\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R*\u0010 \u0001\u001a\u00030\u009f\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R*\u0010§\u0001\u001a\u00030¦\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R*\u0010®\u0001\u001a\u00030\u00ad\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001\"\u0006\b²\u0001\u0010³\u0001R*\u0010µ\u0001\u001a\u00030´\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001\"\u0006\b¹\u0001\u0010º\u0001R*\u0010¼\u0001\u001a\u00030»\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001R*\u0010Ã\u0001\u001a\u00030Â\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÃ\u0001\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001\"\u0006\bÇ\u0001\u0010È\u0001¨\u0006Ê\u0001"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/activities/ParkReservationsActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/plugins/ParkReservationsWebViewLifecyclePluginListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/plugins/ComHeaderNavigationPlugin$ComHeaderNavigationPluginListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/plugins/ParkReservationsUrlManagerPlugin$ParkReservationsUrlManagerPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenForSSOListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$SSOTokenUpdateListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenForSSOListener;", "<init>", "()V", "", "loadExistingParkReservationPage", "showLoader", "hideLoader", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "setPluginListeners", "(Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;)V", "", "jwtToken", "onReadyForSSO", "(Ljava/lang/String;)V", "navigateToLogin", "fetchJwtToken", "", "Ljava/net/HttpCookie;", "cookies", "setCookiesForSSO", "(Ljava/util/List;)V", "entryPointId", "notifySuccessToSSOTokenUpdateListeners", "ssoErrorType", "notifyErrorToSSOTokenUpdateListeners", "Ljava/lang/Runnable;", "runnable", "runOnUIThread", "(Ljava/lang/Runnable;)V", "showErrorBannerMessage", "navigateToLinking", "navigateToDlrMyHotelReservation", "url", "navigateToMyPlans", "navigateToPhoneDialer", "navigateToBrowser", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "onDestroy", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "trackStateTitle", "", "", "contextDataMap", "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "trackActionTitle", "onReceivedTrackActionData", "Landroid/webkit/WebView;", "webView", "s", "onStart", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "", "i", "onLoading", "(Landroid/webkit/WebView;ILjava/lang/String;)V", "onFinish", "s1", "onReady", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "onCancel", "i1", "onError", "(Landroid/webkit/WebView;IILjava/lang/String;Ljava/lang/String;)V", "onTimeout", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "onDisabled", "dismiss", "finish", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "requestTokenReadyForSSOListener", "requestTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/managers/ParkReservationsDataManager$JwtTokenResponseEvent;", "event", "onFetchJwtToken", "(Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/managers/ParkReservationsDataManager$JwtTokenResponseEvent;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;", "ssoPlugin", "Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;", "entryPointsConfig", "onTokenUpdateReady", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;)V", "onTokenUpdateSuccess", "onTokenUpdateFailure", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Ljava/lang/String;)V", "jwt", "setCookiesIfJWTNotNullAndNotifySuccess", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;", "getOneIDAccessTokenReadyForSSOListener", "getOneIDAccessTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;)V", "onInterceptUrl", "injectCustomHeadersIntoWebView", "entryPoint", "Ljava/lang/String;", "id", "webview", "Landroid/webkit/WebView;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", EnchantingExtrasConstants.CONFIG_DETAIL_FLOW, "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "Landroid/view/View;", "loaderContainer", "Landroid/view/View;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "", "isFirstLoad", "Z", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/k;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "environment", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "getEnvironment", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "setEnvironment", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/managers/ParkReservationsDataManager;", "parkReservationsDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/managers/ParkReservationsDataManager;", "getParkReservationsDataManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/managers/ParkReservationsDataManager;", "setParkReservationsDataManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/managers/ParkReservationsDataManager;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "commerceHybridConfiguration", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "getCommerceHybridConfiguration", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "setCommerceHybridConfiguration", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "commerceHybridSecretConfig", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "getCommerceHybridSecretConfig", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "setCommerceHybridSecretConfig", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;)V", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "globalResourceManager", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "getGlobalResourceManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "setGlobalResourceManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;)V", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkReservationsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkReservationsActivity.kt\ncom/disney/wdpro/commerce_hybrid_ui/park_reservations/activities/ParkReservationsActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,695:1\n1#2:696\n29#3:697\n29#3:698\n29#3:699\n29#3:700\n*S KotlinDebug\n*F\n+ 1 ParkReservationsActivity.kt\ncom/disney/wdpro/commerce_hybrid_ui/park_reservations/activities/ParkReservationsActivity\n*L\n267#1:697\n618#1:698\n635#1:699\n649#1:700\n*E\n"})
public final class ParkReservationsActivity extends com.disney.wdpro.support.activities.f implements WebAnalyticsPluginListener, ParkReservationsWebViewLifecyclePluginListener, ComHeaderNavigationPlugin.ComHeaderNavigationPluginListener, ParkReservationsUrlManagerPlugin.ParkReservationsUrlManagerPluginListener, SSOPlugin.RequestTokenForSSOListener, SSOPlugin.SSOTokenUpdateListener, SSOPlugin.GetOneIDAccessTokenForSSOListener {

    @NotNull
    public static final String BUNDLE_ENTRY_POINT_KEY = "entryPoint";

    @NotNull
    public static final String BUNDLE_ID_KEY = "id";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public k analyticsHelper;

    @Inject
    public com.disney.wdpro.commons.utils.a appVersionUtils;

    @Inject
    public CommerceHybridConfiguration commerceHybridConfiguration;

    @Inject
    public CommerceHybridSecretConfig commerceHybridSecretConfig;

    @Nullable
    private HybridWebConfig config;

    @Nullable
    private HybridCoordinator coordinator;

    @Nullable
    private String entryPoint;

    @Inject
    public CommerceHybridEnvironment environment;

    @Inject
    public GlobalResourceManager globalResourceManager;

    @Nullable
    private String id;
    private boolean isFirstLoad = true;

    @Nullable
    private VistaRadialLoader loader;

    @Nullable
    private View loaderContainer;

    @Inject
    public ParkReservationsDataManager parkReservationsDataManager;

    @Inject
    public ProfileConfiguration profileConfiguration;

    @Inject
    public ProfileManager profileManager;

    @Inject
    public RemoteConfiguration remoteConfiguration;

    @Nullable
    private WebView webview;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/activities/ParkReservationsActivity$Companion;", "", "<init>", "()V", "BUNDLE_ENTRY_POINT_KEY", "", "BUNDLE_ID_KEY", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "entryPoint", "id", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@Nullable Context context, @Nullable String entryPoint, @Nullable String id) {
            Intent intent = new Intent(context, (Class<?>) ParkReservationsActivity.class);
            intent.putExtra("entryPoint", entryPoint);
            intent.putExtra("id", id);
            return intent;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@Nullable Context context, @Nullable String str, @Nullable String str2) {
        return INSTANCE.createIntent(context, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchJwtToken() {
        getParkReservationsDataManager().fetchJwtToken();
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

    /* JADX WARN: Multi-variable type inference failed */
    private final void loadExistingParkReservationPage() {
        String str = Intrinsics.areEqual(getCommerceHybridConfiguration().getDestinationCode(), "WDW") ? ParkReservationsConstants.EXISTING_WDW_PARK_RESERVATION_DEEP_LINK : ParkReservationsConstants.EXISTING_DLR_PARK_RESERVATION_DEEP_LINK;
        String str2 = this.id;
        if (str2 != null && str2.length() != 0) {
            String stringWithoutLastCharacter = StringUtils.getStringWithoutLastCharacter(getEnvironment().getWebBaseUrl(), CommerceHybridConstants.TRAILING_SLASH);
            String str3 = this.id;
            Intrinsics.checkNotNull(str3);
            str = stringWithoutLastCharacter + StringsKt.replace$default(ParkReservationsConstants.EXISTING_PARK_RESERVATION_DETAILS_URL, "[id]", str3, false, 4, (Object) null);
        }
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        finish();
    }

    private final void navigateToBrowser(String url) {
        try {
            ((com.disney.wdpro.commons.d) this).navigator.o(new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(url))).m());
        } catch (ActivityNotFoundException unused) {
        }
    }

    private final void navigateToDlrMyHotelReservation() {
        try {
            DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b();
            bVar.j(j0.SUMMARY_LIST.getLink());
            ((com.disney.wdpro.commons.d) this).navigator.o(bVar.k());
        } catch (ActivityNotFoundException unused) {
        }
    }

    private final void navigateToLinking() {
        try {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%s" + com.disney.wdpro.commons.deeplink.d.LINKING.getLink(), Arrays.copyOf(new Object[]{Intrinsics.areEqual("WDW", getCommerceHybridConfiguration().getDestinationCode()) ? CommerceHybridConstants.WDW_DEEP_LINK_BASE_URL : CommerceHybridConstants.DLR_DEEP_LINK_BASE_URL}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ((com.disney.wdpro.commons.d) this).navigator.o(new DeepLinkNavigationEntry.b(str).k());
        } catch (ActivityNotFoundException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void navigateToLogin() {
        navigate((String) null, getProfileConfiguration().getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(this).withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.commerce_hybrid_ui.park_reservations.activities.ParkReservationsActivity.navigateToLogin.1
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
        }).build());
    }

    private final void navigateToMyPlans(String url) {
        try {
            DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b();
            Bundle bundle = new Bundle();
            bundle.putSerializable("aligator_extra_activity_type", com.disney.wdpro.aligator.d.STACK);
            bVar.j(w.MY_GENIE_DAY.getLink());
            bVar.i("tab", UniversalCheckoutHelper.MY_GENIE_DAY_TAB);
            String queryParameter = Uri.parse(url).getQueryParameter(UniversalCheckoutHelper.MY_PLANS_URL_START_DATE_PARAMETER);
            if (!y.b(queryParameter)) {
                Intrinsics.checkNotNull(queryParameter);
                bVar.i(UniversalCheckoutHelper.MAGIC_ACCESS_DISPLAY_DATE_PARAMETER, queryParameter);
            }
            bVar.o(bundle);
            ((com.disney.wdpro.commons.d) this).navigator.o(bVar.k());
        } catch (ActivityNotFoundException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateToPhoneDialer(String url) {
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

    private final void notifyErrorToSSOTokenUpdateListeners(final String ssoErrorType) {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.park_reservations.activities.g
            @Override // java.lang.Runnable
            public final void run() {
                ParkReservationsActivity.notifyErrorToSSOTokenUpdateListeners$lambda$0(this.a, ssoErrorType);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyErrorToSSOTokenUpdateListeners$lambda$0(ParkReservationsActivity parkReservationsActivity, String str) {
        HybridCoordinator hybridCoordinator = parkReservationsActivity.coordinator;
        SSOPlugin sSOPlugin = hybridCoordinator != null ? hybridCoordinator.getSSOPlugin() : null;
        Intrinsics.checkNotNull(sSOPlugin);
        parkReservationsActivity.onTokenUpdateFailure(sSOPlugin, str);
    }

    private final void notifySuccessToSSOTokenUpdateListeners(final String entryPointId) {
        SSOPlugin sSOPlugin;
        String str;
        HybridUtilities hybridUtilities = HybridUtilities.INSTANCE;
        HybridWebConfig hybridWebConfig = this.config;
        EntryPointsConfig entryPointsConfigFindEntryPointsConfig = hybridUtilities.findEntryPointsConfig(entryPointId, hybridWebConfig != null ? hybridWebConfig.getEntryPoints() : null);
        if (entryPointsConfigFindEntryPointsConfig == null) {
            entryPointsConfigFindEntryPointsConfig = new EntryPointsConfig();
            String cmeParkReservationsHybridUrl = getEnvironment().getCmeParkReservationsHybridUrl();
            String str2 = this.id;
            if (str2 == null || str2.length() == 0) {
                str = "";
            } else {
                str = this.id + CommerceHybridConstants.TRAILING_SLASH;
            }
            entryPointsConfigFindEntryPointsConfig.setStartUrl(cmeParkReservationsHybridUrl + str);
        }
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator != null && (sSOPlugin = hybridCoordinator.getSSOPlugin()) != null) {
            sSOPlugin.setEntryPointsConfig(entryPointsConfigFindEntryPointsConfig);
        }
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.park_reservations.activities.f
            @Override // java.lang.Runnable
            public final void run() {
                ParkReservationsActivity.notifySuccessToSSOTokenUpdateListeners$lambda$0(this.a, entryPointId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifySuccessToSSOTokenUpdateListeners$lambda$0(ParkReservationsActivity parkReservationsActivity, String str) {
        HybridCoordinator hybridCoordinator = parkReservationsActivity.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        hybridCoordinator.load(str, new LinkedHashMap());
    }

    private final void onReadyForSSO(final String jwtToken) {
        if (!this.isFirstLoad) {
            setCookiesIfJWTNotNullAndNotifySuccess(jwtToken, this.entryPoint);
            return;
        }
        this.isFirstLoad = false;
        if (b0.INSTANCE.a()) {
            CookieManager.getInstance().removeAllCookies(new ValueCallback() { // from class: com.disney.wdpro.commerce_hybrid_ui.park_reservations.activities.h
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    ParkReservationsActivity.onReadyForSSO$lambda$0(this.a, jwtToken, (Boolean) obj);
                }
            });
        } else {
            setCookiesIfJWTNotNullAndNotifySuccess(jwtToken, this.entryPoint);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReadyForSSO$lambda$0(ParkReservationsActivity parkReservationsActivity, String str, Boolean bool) {
        parkReservationsActivity.setCookiesIfJWTNotNullAndNotifySuccess(str, parkReservationsActivity.entryPoint);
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
    public static final void setCookiesIfJWTNotNullAndNotifySuccess$lambda$0(String str, ParkReservationsActivity parkReservationsActivity, String str2) {
        if (!TextUtils.isEmpty(str)) {
            Calendar calendar = Calendar.getInstance();
            calendar.add(13, CommerceHybridConstants.TIMEOUT_INTERVAL);
            String str3 = new SimpleDateFormat(CommerceHybridConstants.DATE_TIME_ISO_FORMAT, Locale.getDefault()).format(calendar.getTime());
            ArrayList arrayList = new ArrayList();
            arrayList.add(new HttpCookie(CommerceHybridConstants.JWT_COOKIE_NAME, str));
            arrayList.add(new HttpCookie(CommerceHybridConstants.TIMEOUT_COOKIE_NAME, str3));
            parkReservationsActivity.setCookiesForSSO(arrayList);
        }
        parkReservationsActivity.notifySuccessToSSOTokenUpdateListeners(str2);
    }

    private final void setPluginListeners(HybridCoordinator coordinator) {
        coordinator.getWebAnalyticsPlugin().setWebAnalyticsPluginListener(this);
        coordinator.getWebViewLifecyclePlugin().setWebViewLifecyclePluginListener(this);
        Plugin plugin = coordinator.getPlugin("comHeaderPlugin");
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.park_reservations.plugins.ComHeaderNavigationPlugin");
        ((ComHeaderNavigationPlugin) plugin).setListener(this);
        Plugin plugin2 = coordinator.getPlugin(ParkReservationsUrlManagerPlugin.ID);
        Intrinsics.checkNotNull(plugin2, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.park_reservations.plugins.ParkReservationsUrlManagerPlugin");
        ((ParkReservationsUrlManagerPlugin) plugin2).init(getEnvironment().getCmeParkReservationsHybridUrl(), this);
        SSOPlugin sSOPlugin = coordinator.getSSOPlugin();
        HybridWebConfig hybridWebConfig = this.config;
        Intrinsics.checkNotNull(hybridWebConfig);
        if (hybridWebConfig.getEntryPoints() != null) {
            HybridUtilities hybridUtilities = HybridUtilities.INSTANCE;
            String str = this.entryPoint;
            HybridWebConfig hybridWebConfig2 = this.config;
            Intrinsics.checkNotNull(hybridWebConfig2);
            sSOPlugin.setEntryPointsConfig(hybridUtilities.findEntryPointsConfig(str, hybridWebConfig2.getEntryPoints()));
        }
        sSOPlugin.setRequestTokenForSSOListener(this);
        sSOPlugin.setGetOneIdAccessTokenForSSOListener(this);
        sSOPlugin.addSSOTokenUpdateListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showErrorBannerMessage() {
        com.disney.wdpro.support.dialog.c.b bVar = new com.disney.wdpro.support.dialog.c.b(getString(R.string.commerce_hybrid_common_error_message), ParkReservationsActivity.class.getSimpleName(), this);
        bVar.g().B().w(com.disney.wdpro.support.dialog.c.a.MESSAGE);
        bVar.c(new ErrorBannerFragment.d() { // from class: com.disney.wdpro.commerce_hybrid_ui.park_reservations.activities.ParkReservationsActivity.showErrorBannerMessage.1
            public void onErrorBannerDismiss(String tag) {
                ParkReservationsActivity.this.finish();
            }

            public void onErrorBannerRetry(String tag) {
                if (((com.disney.wdpro.commons.d) ParkReservationsActivity.this).authenticationManager.isUserAuthenticated()) {
                    ParkReservationsActivity.this.fetchJwtToken();
                } else {
                    ParkReservationsActivity.this.navigateToLogin();
                }
            }
        });
        com.disney.wdpro.support.dialog.c.n(bVar, getSupportFragmentManager(), ParkReservationsActivity.class.getSimpleName());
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

    @Override // com.disney.wdpro.commerce_hybrid_ui.park_reservations.plugins.ComHeaderNavigationPlugin.ComHeaderNavigationPluginListener
    public void dismiss() {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public final com.disney.wdpro.commons.utils.a getAppVersionUtils() {
        com.disney.wdpro.commons.utils.a aVar = this.appVersionUtils;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appVersionUtils");
        return null;
    }

    @NotNull
    public final CommerceHybridConfiguration getCommerceHybridConfiguration() {
        CommerceHybridConfiguration commerceHybridConfiguration = this.commerceHybridConfiguration;
        if (commerceHybridConfiguration != null) {
            return commerceHybridConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commerceHybridConfiguration");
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
    public final ParkReservationsDataManager getParkReservationsDataManager() {
        ParkReservationsDataManager parkReservationsDataManager = this.parkReservationsDataManager;
        if (parkReservationsDataManager != null) {
            return parkReservationsDataManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkReservationsDataManager");
        return null;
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

    @NotNull
    public final RemoteConfiguration getRemoteConfiguration() {
        RemoteConfiguration remoteConfiguration = this.remoteConfiguration;
        if (remoteConfiguration != null) {
            return remoteConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteConfiguration");
        return null;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.park_reservations.plugins.ParkReservationsWebViewLifecyclePluginListener
    public void injectCustomHeadersIntoWebView(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        CustomHeaderInjectionHelper customHeaderInjectionHelper = CustomHeaderInjectionHelper.INSTANCE;
        customHeaderInjectionHelper.inject(getCommerceHybridSecretConfig().getCustomHeaderEnabled(), webView, customHeaderInjectionHelper.getHeaders(getCommerceHybridSecretConfig()), getEnvironment().getWebBaseUrl());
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
            this.id = extras.getString("id");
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
        com.disney.wdpro.support.radial_spinner.g gVar = new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new i(hybridText, hybridText, Integer.valueOf(getResources().getColor(R.color.black, getTheme()))), com.disney.wdpro.support.radial_spinner.h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, new Function0() { // from class: com.disney.wdpro.commerce_hybrid_ui.park_reservations.activities.d
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, new Function0() { // from class: com.disney.wdpro.commerce_hybrid_ui.park_reservations.activities.e
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
        String simpleName = ParkReservationsActivity.class.getSimpleName();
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
        this.config = HybridUtilities.INSTANCE.createHybridWebConfig(this.entryPoint, this.id, getEnvironment());
        ArrayList arrayList = new ArrayList();
        arrayList.add(WebAnalyticsPlugin.class);
        arrayList.add(WebViewLifecyclePlugin.class);
        arrayList.add(CookiePlugin.class);
        arrayList.add(ComHeaderNavigationPlugin.class);
        arrayList.add(ParkReservationsUrlManagerPlugin.class);
        arrayList.add(SSOPlugin.class);
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(this, this.config, arrayList, (List) null, CustomHeaderInjectionHelper.INSTANCE.getHeaders(getCommerceHybridSecretConfig()));
        this.coordinator = hybridCoordinatorMakeCoordinator;
        Intrinsics.checkNotNull(hybridCoordinatorMakeCoordinator);
        setPluginListeners(hybridCoordinatorMakeCoordinator);
        if (getAppVersionUtils().b(RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "minAppVersionForCmeParkReservationsHybrid"), false)) {
            com.disney.wdpro.aligator.c cVar2 = ((com.disney.wdpro.commons.d) this).navigator;
            HybridCoordinator hybridCoordinator = this.coordinator;
            Intrinsics.checkNotNull(hybridCoordinator);
            cVar2.v(hybridCoordinator.getHybridFragment()).o(R.id.hybridfragment).m().navigate();
        } else {
            loadExistingParkReservationPage();
        }
        getSupportFragmentManager().t1(new FragmentManager.m() { // from class: com.disney.wdpro.commerce_hybrid_ui.park_reservations.activities.ParkReservationsActivity.onCreate.1
            public void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle savedInstanceState2) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(v, "v");
                super.onFragmentViewCreated(fm, f, v, savedInstanceState2);
                if (f instanceof HybridFragment) {
                    ParkReservationsActivity parkReservationsActivity = ParkReservationsActivity.this;
                    HybridCoordinator hybridCoordinator2 = parkReservationsActivity.coordinator;
                    Intrinsics.checkNotNull(hybridCoordinator2);
                    parkReservationsActivity.webview = hybridCoordinator2.getHybridFragment().webView;
                    if (((com.disney.wdpro.commons.d) ParkReservationsActivity.this).authenticationManager.isUserAuthenticated()) {
                        ParkReservationsActivity.this.fetchJwtToken();
                    } else {
                        ParkReservationsActivity.this.navigateToLogin();
                    }
                }
            }
        }, false);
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
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDisabled() {
        hideLoader();
        String string = getString(R.string.system_web_view_disabled_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        a0 a0VarA = a0.Companion.a(string);
        a0VarA.R(new a0.a() { // from class: com.disney.wdpro.commerce_hybrid_ui.park_reservations.activities.ParkReservationsActivity.onDisabled.1
            public void onCloseDialog() {
                ParkReservationsActivity.this.finish();
            }
        });
        a0VarA.show(getSupportFragmentManager(), (String) null);
    }

    public void onError(@NotNull WebView webView, int i, int i1, @NotNull String s, @NotNull String s1) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(s1, "s1");
        hideLoader();
        showErrorBannerMessage();
    }

    @Subscribe
    public final void onFetchJwtToken(@NotNull ParkReservationsDataManager.JwtTokenResponseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        onReadyForSSO(event.jwtToken);
    }

    public void onFinish(@NotNull WebView webView, @NotNull String s) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        hideLoader();
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.park_reservations.plugins.ParkReservationsUrlManagerPlugin.ParkReservationsUrlManagerPluginListener
    public void onInterceptUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        boolean z = StringsKt.contains$default(url, CommerceHybridConstants.WDW_LINK_TNP_URL, false, 2, (Object) null) || StringsKt.contains$default(url, CommerceHybridConstants.DLR_LINK_TNP_URL, false, 2, (Object) null) || StringsKt.contains$default(url, CommerceHybridConstants.RESORT_CLAIM_URL, false, 2, (Object) null);
        boolean zContains$default = StringsKt.contains$default(url, "/my-hotel-reservation", false, 2, (Object) null);
        boolean z2 = !StringsKt.contains$default(url, UniversalCheckoutConstants.DINING_PLANS_LINK, false, 2, (Object) null) && StringsKt.endsWith$default(url, UniversalCheckoutConstants.MY_PLANS_LINK, false, 2, (Object) null);
        boolean zContains$default2 = StringsKt.contains$default(url, CommerceHybridConstants.TEL_CONSTANT, false, 2, (Object) null);
        if (z) {
            navigateToLinking();
            return;
        }
        if (zContains$default) {
            navigateToDlrMyHotelReservation();
            return;
        }
        if (z2) {
            navigateToMyPlans(url);
        } else if (zContains$default2) {
            navigateToPhoneDialer(url);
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
        getAnalyticsHelper().d(trackStateTitle, Reflection.getOrCreateKotlinClass(ParkReservationsActivity.class).getSimpleName(), contextDataMap);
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
        showErrorBannerMessage();
    }

    public void onTokenUpdateFailure(@NotNull SSOPlugin ssoPlugin, @NotNull String s) {
        Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
        Intrinsics.checkNotNullParameter(s, "s");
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
        if (isUserLoggedIn()) {
            runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.park_reservations.activities.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.fetchJwtToken();
                }
            });
        } else {
            runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.park_reservations.activities.c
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

    public final void setAppVersionUtils(@NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.appVersionUtils = aVar;
    }

    public final void setCommerceHybridConfiguration(@NotNull CommerceHybridConfiguration commerceHybridConfiguration) {
        Intrinsics.checkNotNullParameter(commerceHybridConfiguration, "<set-?>");
        this.commerceHybridConfiguration = commerceHybridConfiguration;
    }

    public final void setCommerceHybridSecretConfig(@NotNull CommerceHybridSecretConfig commerceHybridSecretConfig) {
        Intrinsics.checkNotNullParameter(commerceHybridSecretConfig, "<set-?>");
        this.commerceHybridSecretConfig = commerceHybridSecretConfig;
    }

    public final void setCookiesIfJWTNotNullAndNotifySuccess(@Nullable final String jwt, @Nullable final String entryPointId) {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.park_reservations.activities.a
            @Override // java.lang.Runnable
            public final void run() {
                ParkReservationsActivity.setCookiesIfJWTNotNullAndNotifySuccess$lambda$0(jwt, this, entryPointId);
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

    public final void setParkReservationsDataManager(@NotNull ParkReservationsDataManager parkReservationsDataManager) {
        Intrinsics.checkNotNullParameter(parkReservationsDataManager, "<set-?>");
        this.parkReservationsDataManager = parkReservationsDataManager;
    }

    public final void setProfileConfiguration(@NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(profileConfiguration, "<set-?>");
        this.profileConfiguration = profileConfiguration;
    }

    public final void setProfileManager(@NotNull ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(profileManager, "<set-?>");
        this.profileManager = profileManager;
    }

    public final void setRemoteConfiguration(@NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<set-?>");
        this.remoteConfiguration = remoteConfiguration;
    }
}
