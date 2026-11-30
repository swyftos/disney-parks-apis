package com.disney.wdpro.reservation_mods.presenter;

import android.content.Context;
import android.content.res.Resources;
import android.webkit.WebView;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.domain.interactor.SoftDeleteItineraryItemInteractor;
import com.disney.wdpro.itinerary_cache.domain.interactor.transaction.SoftDeleteItineraryItemTransaction;
import com.disney.wdpro.reservation_mods.R;
import com.disney.wdpro.reservation_mods.ReservationModsConfiguration;
import com.disney.wdpro.reservation_mods.hybrid.WebAnalyticsPlugin;
import com.disney.wdpro.reservation_mods.hybrid.WebViewConfigProvider;
import com.disney.wdpro.reservation_mods.manager.CancelReservationManager;
import com.disney.wdpro.reservation_mods.utils.CancelReservationNewRelicUtils;
import com.disney.wdpro.reservations_linking_ui.fragment.d;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.sticky.StickyEventListener;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.p;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.accesscontrol.AccessControlPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.cookie.CookiePlugin;
import com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.net.HttpCookie;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u009a\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\b\u009b\u0001\u009c\u0001\u009d\u0001\u009a\u0001BI\b\u0001\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010!\u001a\u00020\u001b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b!\u0010\"J'\u0010&\u001a\u00020\u001b2\u0016\u0010%\u001a\u0012\u0012\u0004\u0012\u00020$\u0012\u0006\u0012\u0004\u0018\u00010$\u0018\u00010#H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020$2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u001bH\u0002¢\u0006\u0004\b,\u0010\u001dJ4\u00102\u001a\u00028\u0000\"\n\b\u0000\u0010.\u0018\u0001*\u00020-2\b\u0010/\u001a\u0004\u0018\u00010$2\f\u00101\u001a\b\u0012\u0004\u0012\u00028\u000000H\u0082\b¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H\u0002¢\u0006\u0004\b5\u00106J\u0015\u00109\u001a\u00020\u001b2\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020$H\u0016¢\u0006\u0004\b;\u0010<J\u0015\u0010?\u001a\u00020\u001b2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\u0015\u0010A\u001a\u00020\u001b2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bA\u0010@J\u001f\u0010D\u001a\u00020\u001b2\u0006\u0010B\u001a\u0002042\b\u0010C\u001a\u0004\u0018\u00010$¢\u0006\u0004\bD\u0010EJ\r\u0010G\u001a\u00020F¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020\u001b2\u0006\u0010J\u001a\u00020IH\u0007¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u001b2\u0006\u0010J\u001a\u00020FH\u0007¢\u0006\u0004\bM\u0010NJ7\u0010S\u001a\u00020\u001b2\u0006\u0010P\u001a\u00020O2\u0006\u0010)\u001a\u00020(2\u0006\u0010Q\u001a\u00020(2\u0006\u0010R\u001a\u00020$2\u0006\u0010C\u001a\u00020$H\u0016¢\u0006\u0004\bS\u0010TJ'\u0010W\u001a\u00020\u001b2\u0006\u0010P\u001a\u00020O2\u0006\u0010U\u001a\u00020$2\u0006\u0010V\u001a\u00020$H\u0016¢\u0006\u0004\bW\u0010XJ\u001f\u0010Y\u001a\u00020\u001b2\u0006\u0010P\u001a\u00020O2\u0006\u0010U\u001a\u00020$H\u0016¢\u0006\u0004\bY\u0010ZJ'\u0010[\u001a\u00020\u001b2\u0006\u0010P\u001a\u00020O2\u0006\u0010U\u001a\u00020(2\u0006\u0010V\u001a\u00020$H\u0016¢\u0006\u0004\b[\u0010\\J'\u0010]\u001a\u00020\u001b2\u0006\u0010P\u001a\u00020O2\u0006\u0010U\u001a\u00020(2\u0006\u0010V\u001a\u00020$H\u0016¢\u0006\u0004\b]\u0010\\J/\u0010_\u001a\u00020\u001b2\u0006\u0010P\u001a\u00020O2\u0006\u0010^\u001a\u00020(2\u0006\u0010R\u001a\u00020$2\u0006\u0010C\u001a\u00020$H\u0016¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\u001bH\u0016¢\u0006\u0004\ba\u0010\u001dJ\u001f\u0010b\u001a\u00020\u001b2\u0006\u0010P\u001a\u00020O2\u0006\u0010U\u001a\u00020$H\u0016¢\u0006\u0004\bb\u0010ZJ#\u0010d\u001a\u00020\u001b2\b\u0010P\u001a\u0004\u0018\u00010c2\b\u0010U\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\bd\u0010eJ#\u0010g\u001a\u00020\u001b2\b\u0010f\u001a\u0004\u0018\u00010c2\b\u0010C\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\bg\u0010eJ#\u0010h\u001a\u00020\u001b2\b\u0010P\u001a\u0004\u0018\u00010c2\b\u0010U\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\bh\u0010eJ\u0019\u0010i\u001a\u00020\u001b2\b\u0010/\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\bi\u0010jJ\u0019\u0010k\u001a\u00020\u001b2\b\u0010/\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\bk\u0010jJ\u001f\u0010p\u001a\u00020\u001b2\u0006\u0010m\u001a\u00020l2\u0006\u0010o\u001a\u00020nH\u0016¢\u0006\u0004\bp\u0010qJ\u001f\u0010s\u001a\u00020\u001b2\u0006\u0010m\u001a\u00020l2\u0006\u0010r\u001a\u00020$H\u0016¢\u0006\u0004\bs\u0010tJ\u001f\u0010u\u001a\u00020\u001b2\u0006\u0010m\u001a\u00020l2\u0006\u0010o\u001a\u00020nH\u0016¢\u0006\u0004\bu\u0010qJ\u0019\u0010x\u001a\u00020\u001b2\b\u0010w\u001a\u0004\u0018\u00010vH\u0016¢\u0006\u0004\bx\u0010yJ\u0019\u0010|\u001a\u00020\u001b2\b\u0010{\u001a\u0004\u0018\u00010zH\u0016¢\u0006\u0004\b|\u0010}J\u0085\u0001\u0010\u0082\u0001\u001a\u00020\u001b2\r\b\u0001\u0010P\u001a\u00070~¢\u0006\u0002\b\u007f2\u000f\b\u0001\u0010U\u001a\t\u0018\u00010$¢\u0006\u0002\b\u007f2P\b\u0001\u0010V\u001aJ\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010$0$\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010-0-\u0018\u0001 \u0080\u0001*#\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010$0$\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010-0-\u0018\u00010\u0081\u00010#H\u0096\u0001¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0085\u0001\u0010\u0084\u0001\u001a\u00020\u001b2\r\b\u0001\u0010P\u001a\u00070~¢\u0006\u0002\b\u007f2\u000f\b\u0001\u0010U\u001a\t\u0018\u00010$¢\u0006\u0002\b\u007f2P\b\u0001\u0010V\u001aJ\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010$0$\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010-0-\u0018\u0001 \u0080\u0001*#\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010$0$\u0012\r\u0012\u000b \u0080\u0001*\u0004\u0018\u00010-0-\u0018\u00010\u0081\u00010#H\u0096\u0001¢\u0006\u0006\b\u0084\u0001\u0010\u0083\u0001R\u0015\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\n\u0010\u0085\u0001R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010\u0086\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010\u0087\u0001R\u0015\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010\u0088\u0001R\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010\u0089\u0001R\u0015\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010\u008a\u0001R\u0015\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010\u008b\u0001R\u0015\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0018\u0010\u008c\u0001R \u0010\u008d\u0001\u001a\u000b \u0080\u0001*\u0004\u0018\u00010$0$8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0017\u0010\u008f\u0001\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u008e\u0001R\u001b\u0010\u0090\u0001\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u008e\u0001R\u001b\u0010\u0091\u0001\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001b\u0010\u0093\u0001\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001b\u0010\u0095\u0001\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001c\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001¨\u0006\u009e\u0001"}, d2 = {"Lcom/disney/wdpro/reservation_mods/presenter/CancelReservationPresenter;", "Lcom/disney/wdpro/sticky/StickyEventListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/accesscontrol/AccessControlPlugin$AccessControlPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/pageEvents/PageEventsPlugin$PageEventsPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$SSOTokenUpdateListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenForSSOListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenForSSOListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "Lcom/disney/wdpro/reservation_mods/hybrid/WebViewConfigProvider;", "configProvider", "Lcom/disney/wdpro/reservation_mods/manager/CancelReservationManager;", "manager", "Lcom/disney/wdpro/reservation_mods/hybrid/WebAnalyticsPlugin;", "webAnalyticsPlugin", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/SoftDeleteItineraryItemInteractor;", "softDeleteItineraryItemInteractor", "Lcom/disney/wdpro/reservation_mods/utils/CancelReservationNewRelicUtils;", "cancelReservationNewRelicUtils", "Lcom/google/gson/Gson;", "gson", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/reservation_mods/hybrid/WebViewConfigProvider;Lcom/disney/wdpro/reservation_mods/manager/CancelReservationManager;Lcom/disney/wdpro/reservation_mods/hybrid/WebAnalyticsPlugin;Lcom/disney/wdpro/itinerary_cache/domain/interactor/SoftDeleteItineraryItemInteractor;Lcom/disney/wdpro/reservation_mods/utils/CancelReservationNewRelicUtils;Lcom/google/gson/Gson;Lcom/disney/wdpro/commons/monitor/v;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "", "fetchCookies", "()V", "", "Ljava/net/HttpCookie;", "cookies", "setupAccessControl", "(Ljava/util/List;)V", "", "", "payload", "updateCookies", "(Ljava/util/Map;)V", "", "errorType", "getErrorTypeValue", "(I)Ljava/lang/String;", "updateResortItem", "", "T", "data", "Lkotlin/Function0;", "defaultValue", "checkDataFromWebView", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "", "hasNetworkConnection", "()Z", "Lcom/disney/wdpro/reservation_mods/presenter/CancelReservationPresenter$CancelWebView;", "view", "setView", "(Lcom/disney/wdpro/reservation_mods/presenter/CancelReservationPresenter$CancelWebView;)V", "getStickyListenerId", "()Ljava/lang/String;", "Lcom/squareup/otto/StickyEventBus;", "bus", "onResume", "(Lcom/squareup/otto/StickyEventBus;)V", "onPause", "canGoBack", "url", "onBackPressed", "(ZLjava/lang/String;)V", "Lcom/disney/wdpro/reservation_mods/manager/CancelReservationManager$RefreshTokenEvent;", "refreshToken", "()Lcom/disney/wdpro/reservation_mods/manager/CancelReservationManager$RefreshTokenEvent;", "Lcom/disney/wdpro/reservation_mods/manager/CancelReservationManager$CookiesEvent;", "event", "sendCookies", "(Lcom/disney/wdpro/reservation_mods/manager/CancelReservationManager$CookiesEvent;)V", "onRefreshToken", "(Lcom/disney/wdpro/reservation_mods/manager/CancelReservationManager$RefreshTokenEvent;)V", "Landroid/webkit/WebView;", "p0", "errorCode", "description", "onError", "(Landroid/webkit/WebView;IILjava/lang/String;Ljava/lang/String;)V", "p1", "p2", "onReady", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "onFinish", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "onLoading", "(Landroid/webkit/WebView;ILjava/lang/String;)V", "onCancel", "timeoutType", "onTimeout", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "onDisabled", "onStart", "Lcom/wdpr/ee/ra/rahybrid/plugin/accesscontrol/AccessControlPlugin;", "onFailAccessWhitelistForURL", "(Lcom/wdpr/ee/ra/rahybrid/plugin/accesscontrol/AccessControlPlugin;Ljava/lang/String;)V", "accessControlPlugin", "onIntentRequireOpeningForURL", "onFailIntentWhitelistForURL", "didReceiveClose", "(Ljava/lang/String;)V", "didReceiveError", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;", "ssoPlugin", "Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;", "entryPointsConfig", "onTokenUpdateSuccess", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;)V", "error", "onTokenUpdateFailure", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Ljava/lang/String;)V", "onTokenUpdateReady", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "listener", "requestTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;", "getOneIDAccessTokenReadyForSSOListener", "getOneIDAccessTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "Lkotlin/jvm/internal/EnhancedNullability;", "kotlin.jvm.PlatformType", "", "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "onReceivedTrackActionData", "Lcom/disney/wdpro/reservation_mods/hybrid/WebViewConfigProvider;", "Lcom/disney/wdpro/reservation_mods/manager/CancelReservationManager;", "Lcom/disney/wdpro/reservation_mods/hybrid/WebAnalyticsPlugin;", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/SoftDeleteItineraryItemInteractor;", "Lcom/disney/wdpro/reservation_mods/utils/CancelReservationNewRelicUtils;", "Lcom/google/gson/Gson;", "Lcom/disney/wdpro/commons/monitor/v;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "tag", "Ljava/lang/String;", "stickyListenerId", "accessToken", "cancelView", "Lcom/disney/wdpro/reservation_mods/presenter/CancelReservationPresenter$CancelWebView;", "tokenRequestListener", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "oneIdeTokenRequestListener", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "Companion", "CancelWebView", "MessagePayload", "ErrorPayload", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nCancelReservationPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancelReservationPresenter.kt\ncom/disney/wdpro/reservation_mods/presenter/CancelReservationPresenter\n*L\n1#1,460:1\n312#1,11:461\n312#1,11:472\n312#1,11:483\n*S KotlinDebug\n*F\n+ 1 CancelReservationPresenter.kt\ncom/disney/wdpro/reservation_mods/presenter/CancelReservationPresenter\n*L\n207#1:461,11\n342#1:472,11\n359#1:483,11\n*E\n"})
public final class CancelReservationPresenter implements StickyEventListener, WebViewLifecyclePluginListener, AccessControlPlugin.AccessControlPluginListener, PageEventsPlugin.PageEventsPluginListener, SSOPlugin.SSOTokenUpdateListener, SSOPlugin.RequestTokenForSSOListener, SSOPlugin.GetOneIDAccessTokenForSSOListener, WebAnalyticsPluginListener {

    @NotNull
    public static final String EMPTY_STRING = "";

    @NotNull
    public static final String URL_NO_CANCEL_SUB_STRING = "no-cancel";

    @Nullable
    private String accessToken;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final CancelReservationNewRelicUtils cancelReservationNewRelicUtils;

    @Nullable
    private CancelWebView cancelView;

    @NotNull
    private final WebViewConfigProvider configProvider;

    @Nullable
    private HybridCoordinator coordinator;

    @NotNull
    private final Gson gson;

    @NotNull
    private final CancelReservationManager manager;

    @Nullable
    private SSOPlugin.GetOneIDAccessTokenReadyForSSOListener oneIdeTokenRequestListener;

    @NotNull
    private final v reachabilityMonitor;

    @NotNull
    private final SoftDeleteItineraryItemInteractor softDeleteItineraryItemInteractor;

    @NotNull
    private final String stickyListenerId;
    private final String tag;

    @Nullable
    private SSOPlugin.RequestTokenReadyForSSOListener tokenRequestListener;

    @NotNull
    private final WebAnalyticsPlugin webAnalyticsPlugin;

    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\bH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0004J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ;\u0010)\u001a\u00020(2\u0006\u0010 \u001a\u00020\u001f2\u0014\u0010$\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020#0\"0!2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%H&¢\u0006\u0004\b)\u0010*J\u0019\u0010,\u001a\u00020\u00022\b\u0010+\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b,\u0010\u0010J\u001d\u0010-\u001a\u00020\u00022\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%H&¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H&¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0002H&¢\u0006\u0004\b2\u0010\u0004J\u000f\u00103\u001a\u00020\u0002H&¢\u0006\u0004\b3\u0010\u0004¨\u00064À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/reservation_mods/presenter/CancelReservationPresenter$CancelWebView;", "", "", "showLoading", "()V", "hideLoading", "showErrorScreen", "hideErrorScreen", "", "message", "Lcom/disney/wdpro/support/dialog/Banner$b;", "getBannerBuilder", "(Ljava/lang/String;)Lcom/disney/wdpro/support/dialog/Banner$b;", "showSignIn", "phoneNumber", "call", "(Ljava/lang/String;)V", "finalize", "success", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "getReservationItem", "()Lcom/disney/wdpro/service/model/resort/ResortItem;", "Landroid/content/res/Resources;", "getResources", "()Landroid/content/res/Resources;", "getPackageName", "()Ljava/lang/String;", "Ljava/lang/Runnable;", "runnable", "runOnMainThread", "(Ljava/lang/Runnable;)V", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "hybridWebConfig", "", "Ljava/lang/Class;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "pluginClasses", "", "Ljava/net/HttpCookie;", "cookies", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "setupCoordinator", "(Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;Ljava/util/List;Ljava/util/List;)Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "deeplink", "navigateTo", "updateCoordinatorCookies", "(Ljava/util/List;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "goBackInWebView", "goBack", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface CancelWebView {
        void call(@NotNull String phoneNumber);

        void finalize();

        @NotNull
        Banner.b getBannerBuilder(@NotNull String message);

        @NotNull
        Context getContext();

        @NotNull
        String getPackageName();

        @Nullable
        ResortItem getReservationItem();

        @NotNull
        Resources getResources();

        void goBack();

        void goBackInWebView();

        void hideErrorScreen();

        void hideLoading();

        void navigateTo(@Nullable String deeplink);

        void runOnMainThread(@NotNull Runnable runnable);

        @NotNull
        HybridCoordinator setupCoordinator(@NotNull HybridWebConfig hybridWebConfig, @NotNull List<? extends Class<? extends Plugin>> pluginClasses, @NotNull List<HttpCookie> cookies);

        void showErrorScreen();

        void showLoading();

        void showSignIn();

        void success();

        void updateCoordinatorCookies(@NotNull List<HttpCookie> cookies);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/reservation_mods/presenter/CancelReservationPresenter$ErrorPayload;", "", "", d.TITLE, "message", "callback", "Lcom/disney/wdpro/support/dialog/Banner$a;", "bannerType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dialog/Banner$a;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lcom/disney/wdpro/support/dialog/Banner$a;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dialog/Banner$a;)Lcom/disney/wdpro/reservation_mods/presenter/CancelReservationPresenter$ErrorPayload;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getMessage", "getCallback", "Lcom/disney/wdpro/support/dialog/Banner$a;", "getBannerType", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ErrorPayload {

        @NotNull
        private final Banner.a bannerType;

        @NotNull
        private final String callback;

        @NotNull
        private final String message;

        @NotNull
        private final String title;

        public ErrorPayload() {
            this(null, null, null, null, 15, null);
        }

        public static /* synthetic */ ErrorPayload copy$default(ErrorPayload errorPayload, String str, String str2, String str3, Banner.a aVar, int i, Object obj) {
            if ((i & 1) != 0) {
                str = errorPayload.title;
            }
            if ((i & 2) != 0) {
                str2 = errorPayload.message;
            }
            if ((i & 4) != 0) {
                str3 = errorPayload.callback;
            }
            if ((i & 8) != 0) {
                aVar = errorPayload.bannerType;
            }
            return errorPayload.copy(str, str2, str3, aVar);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCallback() {
            return this.callback;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Banner.a getBannerType() {
            return this.bannerType;
        }

        @NotNull
        public final ErrorPayload copy(@NotNull String title, @NotNull String message, @NotNull String callback, @NotNull Banner.a bannerType) {
            Intrinsics.checkNotNullParameter(title, d.TITLE);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(callback, "callback");
            Intrinsics.checkNotNullParameter(bannerType, "bannerType");
            return new ErrorPayload(title, message, callback, bannerType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorPayload)) {
                return false;
            }
            ErrorPayload errorPayload = (ErrorPayload) other;
            return Intrinsics.areEqual(this.title, errorPayload.title) && Intrinsics.areEqual(this.message, errorPayload.message) && Intrinsics.areEqual(this.callback, errorPayload.callback) && this.bannerType == errorPayload.bannerType;
        }

        @NotNull
        public final Banner.a getBannerType() {
            return this.bannerType;
        }

        @NotNull
        public final String getCallback() {
            return this.callback;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.callback.hashCode()) * 31) + this.bannerType.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorPayload(title=" + this.title + ", message=" + this.message + ", callback=" + this.callback + ", bannerType=" + this.bannerType + ")";
        }

        public ErrorPayload(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Banner.a aVar) {
            Intrinsics.checkNotNullParameter(str, d.TITLE);
            Intrinsics.checkNotNullParameter(str2, "message");
            Intrinsics.checkNotNullParameter(str3, "callback");
            Intrinsics.checkNotNullParameter(aVar, "bannerType");
            this.title = str;
            this.message = str2;
            this.callback = str3;
            this.bannerType = aVar;
        }

        public /* synthetic */ ErrorPayload(String str, String str2, String str3, Banner.a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "There was an error loading the page" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? Banner.a.ERROR : aVar);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/reservation_mods/presenter/CancelReservationPresenter$MessagePayload;", "", "code", "", "message", "bannerType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getMessage", "getBannerType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MessagePayload {

        @NotNull
        private final String bannerType;

        @NotNull
        private final String code;

        @NotNull
        private final String message;

        public MessagePayload() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ MessagePayload copy$default(MessagePayload messagePayload, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = messagePayload.code;
            }
            if ((i & 2) != 0) {
                str2 = messagePayload.message;
            }
            if ((i & 4) != 0) {
                str3 = messagePayload.bannerType;
            }
            return messagePayload.copy(str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBannerType() {
            return this.bannerType;
        }

        @NotNull
        public final MessagePayload copy(@NotNull String code, @NotNull String message, @NotNull String bannerType) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(bannerType, "bannerType");
            return new MessagePayload(code, message, bannerType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MessagePayload)) {
                return false;
            }
            MessagePayload messagePayload = (MessagePayload) other;
            return Intrinsics.areEqual(this.code, messagePayload.code) && Intrinsics.areEqual(this.message, messagePayload.message) && Intrinsics.areEqual(this.bannerType, messagePayload.bannerType);
        }

        @NotNull
        public final String getBannerType() {
            return this.bannerType;
        }

        @NotNull
        public final String getCode() {
            return this.code;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return (((this.code.hashCode() * 31) + this.message.hashCode()) * 31) + this.bannerType.hashCode();
        }

        @NotNull
        public String toString() {
            return "MessagePayload(code=" + this.code + ", message=" + this.message + ", bannerType=" + this.bannerType + ")";
        }

        public MessagePayload(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "code");
            Intrinsics.checkNotNullParameter(str2, "message");
            Intrinsics.checkNotNullParameter(str3, "bannerType");
            this.code = str;
            this.message = str2;
            this.bannerType = str3;
        }

        public /* synthetic */ MessagePayload(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
        }
    }

    @Inject
    public CancelReservationPresenter(@NotNull WebViewConfigProvider webViewConfigProvider, @NotNull CancelReservationManager cancelReservationManager, @NotNull WebAnalyticsPlugin webAnalyticsPlugin, @NotNull SoftDeleteItineraryItemInteractor softDeleteItineraryItemInteractor, @NotNull CancelReservationNewRelicUtils cancelReservationNewRelicUtils, @NotNull Gson gson, @NotNull v vVar, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(webViewConfigProvider, "configProvider");
        Intrinsics.checkNotNullParameter(cancelReservationManager, "manager");
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        Intrinsics.checkNotNullParameter(softDeleteItineraryItemInteractor, "softDeleteItineraryItemInteractor");
        Intrinsics.checkNotNullParameter(cancelReservationNewRelicUtils, "cancelReservationNewRelicUtils");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(vVar, "reachabilityMonitor");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.configProvider = webViewConfigProvider;
        this.manager = cancelReservationManager;
        this.webAnalyticsPlugin = webAnalyticsPlugin;
        this.softDeleteItineraryItemInteractor = softDeleteItineraryItemInteractor;
        this.cancelReservationNewRelicUtils = cancelReservationNewRelicUtils;
        this.gson = gson;
        this.reachabilityMonitor = vVar;
        this.authenticationManager = authenticationManager;
        this.tag = CancelReservationPresenter.class.getSimpleName();
        this.stickyListenerId = CancelReservationPresenter.class.getSimpleName() + ":" + System.currentTimeMillis();
    }

    private final /* synthetic */ <T> T checkDataFromWebView(String data, Function0<? extends T> defaultValue) {
        try {
            Gson gson = this.gson;
            Intrinsics.reifiedOperationMarker(4, "T");
            T t = gson == null ? (T) gson.fromJson(data, Object.class) : (T) GsonInstrumentation.fromJson(gson, data, Object.class);
            return t == null ? (T) defaultValue.invoke() : t;
        } catch (JsonSyntaxException unused) {
            return (T) defaultValue.invoke();
        }
    }

    private final void fetchCookies() {
        this.manager.getCookies();
    }

    private final String getErrorTypeValue(int errorType) {
        if (errorType != 4001) {
            return errorType != 4002 ? "" : "Status Code";
        }
        return "System";
    }

    private final boolean hasNetworkConnection() {
        return this.reachabilityMonitor.r() != null && this.reachabilityMonitor.r().b();
    }

    private final void setupAccessControl(List<HttpCookie> cookies) {
        List<? extends Class<? extends Plugin>> listListOf = CollectionsKt.listOf(new Class[]{CookiePlugin.class, PageEventsPlugin.class, SSOPlugin.class});
        HybridWebConfig hybridWebConfig = this.configProvider.getHybridWebConfig();
        CancelWebView cancelWebView = this.cancelView;
        this.coordinator = cancelWebView != null ? cancelWebView.setupCoordinator(hybridWebConfig, listListOf, cookies) : null;
    }

    private final void updateCookies(Map<String, String> payload) {
        ArrayList arrayList = new ArrayList();
        if (payload != null && !payload.isEmpty()) {
            for (Map.Entry<String, String> entry : payload.entrySet()) {
                arrayList.add(new HttpCookie(entry.getKey(), entry.getValue()));
            }
        }
        setupAccessControl(arrayList);
    }

    private final void updateResortItem() {
        final ResortItem reservationItem;
        CancelWebView cancelWebView = this.cancelView;
        if (cancelWebView == null || (reservationItem = cancelWebView.getReservationItem()) == null) {
            return;
        }
        cancelWebView.runOnMainThread(new Runnable() { // from class: com.disney.wdpro.reservation_mods.presenter.a
            @Override // java.lang.Runnable
            public final void run() {
                CancelReservationPresenter.updateResortItem$lambda$0$0(this.a, reservationItem);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateResortItem$lambda$0$0(CancelReservationPresenter cancelReservationPresenter, ResortItem resortItem) {
        cancelReservationPresenter.softDeleteItineraryItemInteractor.execute(new SoftDeleteItineraryItemTransaction.Builder(CollectionsKt.listOf(resortItem.getId())).build());
    }

    public void didReceiveClose(@Nullable String data) {
        Object messagePayload;
        try {
            Gson gson = this.gson;
            messagePayload = gson == null ? gson.fromJson(data, MessagePayload.class) : GsonInstrumentation.fromJson(gson, data, MessagePayload.class);
            if (messagePayload == null) {
                messagePayload = new MessagePayload(null, null, null, 7, null);
            }
        } catch (JsonSyntaxException unused) {
            messagePayload = new MessagePayload(null, null, null, 7, null);
        }
        MessagePayload messagePayload2 = (MessagePayload) messagePayload;
        CancelReservationNewRelicUtils.trackPageViewErrorEvent$default(this.cancelReservationNewRelicUtils, "PageEventsPlugin.didReceiveClose", null, null, messagePayload2.getMessage(), null, null, 54, null);
        if (Intrinsics.areEqual(WebViewConfigProvider.MessageProtocol.CANCEL_RESERVATION_SUCCESS_MESSAGE, messagePayload2.getCode())) {
            updateResortItem();
            ReservationModsConfiguration.CancelReservationCallback successNavigationCallback = this.configProvider.getSuccessNavigationCallback();
            if (successNavigationCallback != null) {
                successNavigationCallback.onSuccess();
            }
            CancelWebView cancelWebView = this.cancelView;
            if (cancelWebView != null) {
                cancelWebView.success();
            }
        }
        CancelWebView cancelWebView2 = this.cancelView;
        if (cancelWebView2 != null) {
            cancelWebView2.finalize();
        }
    }

    public void didReceiveError(@Nullable String data) {
        Object errorPayload;
        CancelWebView cancelWebView = this.cancelView;
        if (cancelWebView != null) {
            try {
                Gson gson = this.gson;
                errorPayload = gson == null ? gson.fromJson(data, ErrorPayload.class) : GsonInstrumentation.fromJson(gson, data, ErrorPayload.class);
                if (errorPayload == null) {
                    errorPayload = new ErrorPayload(null, null, null, null, 15, null);
                }
            } catch (JsonSyntaxException unused) {
                errorPayload = new ErrorPayload(null, null, null, null, 15, null);
            }
            ErrorPayload errorPayload2 = (ErrorPayload) errorPayload;
            CancelReservationNewRelicUtils.trackPageViewErrorEvent$default(this.cancelReservationNewRelicUtils, "PageEventsPlugin.didReceiveError", null, null, errorPayload2.getMessage(), null, null, 54, null);
            Banner.b bVarW = cancelWebView.getBannerBuilder(errorPayload2.getMessage()).C(errorPayload2.getTitle()).g().w(errorPayload2.getBannerType());
            if (errorPayload2.getBannerType() == Banner.a.ERROR) {
                bVarW.z();
            }
            if (errorPayload2.getCallback().length() > 0) {
                bVarW.B();
                bVarW.c(new p.d() { // from class: com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter$didReceiveError$1$1
                    public void onErrorBannerDismiss(String tag) {
                    }

                    public void onErrorBannerRetry(String tag) {
                    }
                });
            }
            bVarW.y();
        }
    }

    public void getOneIDAccessTokenForSSO(@Nullable SSOPlugin.GetOneIDAccessTokenReadyForSSOListener getOneIDAccessTokenReadyForSSOListener) {
        this.oneIdeTokenRequestListener = getOneIDAccessTokenReadyForSSOListener;
        RAHybridLog.d(this.tag, "Called getOneIDAccessTokenForSSO");
        if (!this.authenticationManager.isUserAuthenticated()) {
            if (getOneIDAccessTokenReadyForSSOListener != null) {
                getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO((String) null, (String) null);
            }
        } else {
            SSOPlugin.GetOneIDAccessTokenReadyForSSOListener getOneIDAccessTokenReadyForSSOListener2 = this.oneIdeTokenRequestListener;
            if (getOneIDAccessTokenReadyForSSOListener2 != null) {
                getOneIDAccessTokenReadyForSSOListener2.onOneIDAccessTokenReadyForSSO(this.authenticationManager.getAccessToken(), this.authenticationManager.getGuestData());
            }
        }
    }

    @NotNull
    public String getStickyListenerId() {
        return this.stickyListenerId;
    }

    public final void onBackPressed(boolean canGoBack, @Nullable String url) {
        if (url == null) {
            CancelWebView cancelWebView = this.cancelView;
            if (cancelWebView != null) {
                cancelWebView.goBack();
                return;
            }
            return;
        }
        boolean zContains = StringsKt.contains(url, URL_NO_CANCEL_SUB_STRING, true);
        if (canGoBack && !zContains) {
            CancelWebView cancelWebView2 = this.cancelView;
            if (cancelWebView2 != null) {
                cancelWebView2.goBackInWebView();
                return;
            }
            return;
        }
        if (canGoBack || zContains) {
            CancelWebView cancelWebView3 = this.cancelView;
            if (cancelWebView3 != null) {
                cancelWebView3.finalize();
                return;
            }
            return;
        }
        CancelWebView cancelWebView4 = this.cancelView;
        if (cancelWebView4 != null) {
            cancelWebView4.goBack();
        }
    }

    public void onCancel(@NotNull WebView p0, int p1, @NotNull String p2) {
        String str;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p2, "p2");
        if (p1 != 3001) {
            str = p1 != 3002 ? "" : "Blocked";
        } else {
            str = "Navigation";
        }
        RAHybridLog.d(this.tag, "onCancel() Cancelled because of : " + str + ", URL : " + p2);
    }

    public void onDisabled() {
        CancelWebView cancelWebView = this.cancelView;
        if (cancelWebView != null) {
            cancelWebView.hideLoading();
        }
    }

    public void onError(@NotNull WebView p0, int errorType, int errorCode, @NotNull String description, @NotNull String url) {
        Object errorPayload;
        String reservationNumber;
        Banner.b bVarW;
        ResortItem reservationItem;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        CancelWebView cancelWebView = this.cancelView;
        if (cancelWebView != null) {
            if (hasNetworkConnection()) {
                String errorTypeValue = getErrorTypeValue(errorType);
                RAHybridLog.e(this.tag, "onError() Type: " + errorTypeValue + ", Error Code: " + errorCode + ", Description: " + description + ", URL : " + url);
                try {
                    Gson gson = this.gson;
                    errorPayload = gson == null ? gson.fromJson(url, ErrorPayload.class) : GsonInstrumentation.fromJson(gson, url, ErrorPayload.class);
                    if (errorPayload == null) {
                        errorPayload = new ErrorPayload(null, null, null, null, 15, null);
                    }
                } catch (JsonSyntaxException unused) {
                    errorPayload = new ErrorPayload(null, null, null, null, 15, null);
                }
                ErrorPayload errorPayload2 = (ErrorPayload) errorPayload;
                CancelReservationNewRelicUtils cancelReservationNewRelicUtils = this.cancelReservationNewRelicUtils;
                Integer numValueOf = Integer.valueOf(errorCode);
                String message = errorPayload2.getMessage();
                CancelWebView cancelWebView2 = this.cancelView;
                if (cancelWebView2 == null || (reservationItem = cancelWebView2.getReservationItem()) == null || (reservationNumber = reservationItem.getReservationNumber()) == null) {
                    reservationNumber = "";
                }
                cancelReservationNewRelicUtils.trackPageViewErrorEvent("WebViewLifeCycle.onError", errorTypeValue, numValueOf, message, reservationNumber, url);
                bVarW = cancelWebView.getBannerBuilder(errorPayload2.getMessage()).C(errorPayload2.getTitle()).g().w(errorPayload2.getBannerType());
                Intrinsics.checkNotNullExpressionValue(bVarW, "setBannerType(...)");
                if (errorPayload2.getBannerType() == Banner.a.ERROR) {
                    bVarW.z();
                }
                if (errorPayload2.getCallback().length() > 0) {
                    bVarW.B();
                    bVarW.c(new p.d() { // from class: com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter$onError$1$1
                        public void onErrorBannerDismiss(String tag) {
                        }

                        public void onErrorBannerRetry(String tag) {
                        }
                    });
                }
            } else {
                String string = cancelWebView.getContext().getString(R.string.common_no_internet_connection);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                bVarW = cancelWebView.getBannerBuilder(string).A();
                Intrinsics.checkNotNullExpressionValue(bVarW, "withNetworkError(...)");
            }
            CancelWebView cancelWebView3 = this.cancelView;
            if (cancelWebView3 != null) {
                cancelWebView3.showErrorScreen();
                cancelWebView3.hideLoading();
            }
            bVarW.y();
        }
    }

    public void onFailAccessWhitelistForURL(@Nullable AccessControlPlugin p0, @Nullable String p1) {
    }

    public void onFailIntentWhitelistForURL(@Nullable AccessControlPlugin p0, @Nullable String p1) {
    }

    public void onFinish(@NotNull WebView p0, @NotNull String p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        CancelWebView cancelWebView = this.cancelView;
        if (cancelWebView != null) {
            cancelWebView.hideLoading();
        }
    }

    public void onIntentRequireOpeningForURL(@Nullable AccessControlPlugin accessControlPlugin, @Nullable String url) {
        String strGroup;
        CancelWebView cancelWebView;
        if (url == null || url.length() == 0) {
            return;
        }
        Matcher matcher = WebViewConfigProvider.MessageProtocol.INSTANCE.getPHONE_LINK_PATTERN().matcher(url);
        if (!matcher.find() || (strGroup = matcher.group(1)) == null || strGroup.length() == 0 || (cancelWebView = this.cancelView) == null) {
            return;
        }
        String strGroup2 = matcher.group(1);
        if (strGroup2 == null) {
            strGroup2 = "";
        }
        cancelWebView.call(strGroup2);
    }

    public void onLoading(@NotNull WebView p0, int p1, @NotNull String p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p2, "p2");
    }

    public final void onPause(@NotNull StickyEventBus bus) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        bus.unregister(this);
        this.reachabilityMonitor.A();
    }

    public void onReady(@NotNull WebView p0, @NotNull String p1, @NotNull String p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        CancelWebView cancelWebView = this.cancelView;
        if (cancelWebView != null) {
            cancelWebView.hideLoading();
        }
    }

    public void onReceivedTrackActionData(@NotNull com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin p0, @Nullable String p1, @Nullable Map<String, Object> p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.webAnalyticsPlugin.onReceivedTrackActionData(p0, p1, p2);
    }

    public void onReceivedTrackStateData(@NotNull com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin p0, @Nullable String p1, @Nullable Map<String, Object> p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.webAnalyticsPlugin.onReceivedTrackStateData(p0, p1, p2);
    }

    @Subscribe
    public final void onRefreshToken(@NotNull CancelReservationManager.RefreshTokenEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            if (((CancelReservationManager.RefreshTokenInfo) event.getPayload()).getLoggedIn()) {
                SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener = this.tokenRequestListener;
                if (requestTokenReadyForSSOListener != null) {
                    requestTokenReadyForSSOListener.onJWTReadyForSSO(((CancelReservationManager.RefreshTokenInfo) event.getPayload()).getJwtToken());
                    return;
                }
                return;
            }
            CancelWebView cancelWebView = this.cancelView;
            if (cancelWebView != null) {
                cancelWebView.showSignIn();
            }
        }
    }

    public final void onResume(@NotNull StickyEventBus bus) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        bus.register(this);
        this.reachabilityMonitor.z();
    }

    public void onStart(@NotNull WebView p0, @NotNull String p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        CancelWebView cancelWebView = this.cancelView;
        if (cancelWebView != null) {
            cancelWebView.hideErrorScreen();
        }
        CancelWebView cancelWebView2 = this.cancelView;
        if (cancelWebView2 != null) {
            cancelWebView2.showLoading();
        }
    }

    public void onTimeout(@NotNull WebView p0, int timeoutType, @NotNull String description, @NotNull String url) {
        String str;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        if (timeoutType != 2002) {
            str = timeoutType != 5001 ? "" : "Page Ready Timed-out";
        } else {
            str = "WebView Finish Timed-out";
        }
        RAHybridLog.e(this.tag, "onTimeout() time : " + str + ", Description : " + description + ", URL : " + url);
        CancelWebView cancelWebView = this.cancelView;
        if (cancelWebView != null) {
            cancelWebView.showErrorScreen();
        }
        CancelWebView cancelWebView2 = this.cancelView;
        if (cancelWebView2 != null) {
            cancelWebView2.hideLoading();
        }
    }

    public void onTokenUpdateFailure(@NotNull SSOPlugin ssoPlugin, @NotNull String error) {
        Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
        Intrinsics.checkNotNullParameter(error, "error");
        RAHybridLog.e(this.tag, "onTokenUpdateFailure(): " + error);
        final CancelWebView cancelWebView = this.cancelView;
        if (cancelWebView != null) {
            cancelWebView.showErrorScreen();
            cancelWebView.hideLoading();
            if (hasNetworkConnection()) {
                String string = cancelWebView.getContext().getString(R.string.banner_generic_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                cancelWebView.getBannerBuilder(string).C(cancelWebView.getContext().getString(R.string.banner_generic_retry_title)).g().w(Banner.a.MESSAGE).B().c(new p.d() { // from class: com.disney.wdpro.reservation_mods.presenter.CancelReservationPresenter$onTokenUpdateFailure$1$1
                    public void onErrorBannerDismiss(String tag) {
                    }

                    public void onErrorBannerRetry(String tag) {
                        cancelWebView.hideErrorScreen();
                        cancelWebView.showLoading();
                        this.manager.refreshToken();
                    }
                }).y();
            } else {
                String string2 = cancelWebView.getContext().getString(R.string.common_no_internet_connection);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                cancelWebView.getBannerBuilder(string2).A().y();
            }
        }
    }

    public void onTokenUpdateReady(@NotNull SSOPlugin ssoPlugin, @NotNull EntryPointsConfig entryPointsConfig) {
        Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
        Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
        RAHybridLog.d(this.tag, "onTokenUpdateReady() startUrl : " + entryPointsConfig.getStartUrl());
    }

    public void onTokenUpdateSuccess(@NotNull SSOPlugin ssoPlugin, @NotNull EntryPointsConfig entryPointsConfig) {
        Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
        Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
        RAHybridLog.d(this.tag, "onTokenUpdateSuccess(): Successfully fetched tokens and request to load : " + entryPointsConfig.getStartUrl());
    }

    @NotNull
    public final CancelReservationManager.RefreshTokenEvent refreshToken() {
        return this.manager.refreshToken();
    }

    public void requestTokenForSSO(@Nullable SSOPlugin.RequestTokenReadyForSSOListener listener) {
        this.tokenRequestListener = listener;
        RAHybridLog.d(this.tag, "Called tokenForSSO");
        this.manager.refreshToken();
    }

    @Subscribe
    public final void sendCookies(@NotNull CancelReservationManager.CookiesEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        updateCookies((Map) event.getPayload());
    }

    public final void setView(@NotNull CancelWebView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.cancelView = view;
        this.configProvider.setCancelView(view);
        CancelWebView cancelWebView = this.cancelView;
        if (cancelWebView != null) {
            cancelWebView.hideErrorScreen();
            cancelWebView.showLoading();
        }
        fetchCookies();
    }
}
