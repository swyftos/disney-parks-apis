package com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.r;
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
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.activities.EnchantingExtrasActivity;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConstants;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECDetailPlugin;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECNavigationPlugin;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECWebViewLifecyclePlugin;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.utils.HybridUtilities;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.utils.b0;
import com.disney.wdpro.commons.utils.m;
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
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.print.PrintPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.net.HttpCookie;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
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
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000¼\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0006*\u0002Ú\u0001\u0018\u0000 Ý\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0004Ý\u0001Þ\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\tJ\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\tJ\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\tJ\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\tJ#\u0010\u001a\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010 \u001a\u00020\n2\u001a\u0010\u001f\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001cj\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d`\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u0017H\u0002¢\u0006\u0004\b%\u0010#J\u0017\u0010(\u001a\u00020\n2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010\tJ-\u00102\u001a\u0004\u0018\u0001012\u0006\u0010,\u001a\u00020+2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b4\u00105J\u0019\u00106\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b6\u00105J\u0015\u00108\u001a\u00020\n2\u0006\u00107\u001a\u00020\u0010¢\u0006\u0004\b8\u00109J\u0019\u0010<\u001a\u00020\n2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\nH\u0016¢\u0006\u0004\b>\u0010\tJ\r\u0010?\u001a\u00020\u0010¢\u0006\u0004\b?\u0010\u0012J\r\u0010@\u001a\u00020\n¢\u0006\u0004\b@\u0010\tJ\r\u0010A\u001a\u00020\u0017¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\nH\u0016¢\u0006\u0004\bC\u0010\tJ\u000f\u0010D\u001a\u00020\nH\u0016¢\u0006\u0004\bD\u0010\tJ'\u0010H\u001a\u00020\n2\u0006\u0010E\u001a\u00020\u00172\u0006\u0010F\u001a\u00020\u00172\u0006\u0010G\u001a\u00020\u0017H\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010L\u001a\u00020\n2\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\nH\u0016¢\u0006\u0004\bN\u0010\tJ\u000f\u0010O\u001a\u00020\nH\u0016¢\u0006\u0004\bO\u0010\tJ\u000f\u0010P\u001a\u00020\nH\u0016¢\u0006\u0004\bP\u0010\tJ\u000f\u0010Q\u001a\u00020\nH\u0016¢\u0006\u0004\bQ\u0010\tJ\u000f\u0010R\u001a\u00020\nH\u0016¢\u0006\u0004\bR\u0010\tJ\u000f\u0010S\u001a\u00020\nH\u0016¢\u0006\u0004\bS\u0010\tJ\u001f\u0010W\u001a\u00020\n2\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020\u0017H\u0016¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\u0017H\u0016¢\u0006\u0004\bY\u0010BJ7\u0010`\u001a\u00020\n2\u0006\u0010[\u001a\u00020Z2\b\u0010\\\u001a\u0004\u0018\u00010\u00172\u0014\u0010_\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020^\u0018\u00010]H\u0016¢\u0006\u0004\b`\u0010aJ7\u0010c\u001a\u00020\n2\u0006\u0010[\u001a\u00020Z2\b\u0010b\u001a\u0004\u0018\u00010\u00172\u0014\u0010_\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020^\u0018\u00010]H\u0016¢\u0006\u0004\bc\u0010aJ\u0017\u0010f\u001a\u00020\n2\u0006\u0010e\u001a\u00020dH\u0007¢\u0006\u0004\bf\u0010gJ\r\u0010h\u001a\u00020\n¢\u0006\u0004\bh\u0010\tJ\r\u0010i\u001a\u00020\u0010¢\u0006\u0004\bi\u0010\u0012J\r\u0010j\u001a\u00020\u0010¢\u0006\u0004\bj\u0010\u0012J\r\u0010k\u001a\u00020\n¢\u0006\u0004\bk\u0010\tJ\u0017\u0010n\u001a\u00020\n2\u0006\u0010m\u001a\u00020lH\u0016¢\u0006\u0004\bn\u0010oR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010pR\u0018\u0010q\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010pR\u0018\u0010r\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010pR\u0018\u0010s\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010pR\u0018\u0010t\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010pR\u0018\u0010u\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010pR\u0018\u0010v\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010pR\u0018\u0010w\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010pR\u0018\u0010x\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010pR\u0018\u0010z\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R%\u0010}\u001a\u00020|8\u0006@\u0006X\u0087.¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R*\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R*\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R*\u0010\u0092\u0001\u001a\u00030\u0091\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R*\u0010\u0099\u0001\u001a\u00030\u0098\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R*\u0010 \u0001\u001a\u00030\u009f\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R*\u0010§\u0001\u001a\u00030¦\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R*\u0010®\u0001\u001a\u00030\u00ad\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001\"\u0006\b²\u0001\u0010³\u0001R\u001a\u0010µ\u0001\u001a\u00030´\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R&\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086.¢\u0006\u0016\n\u0005\b\r\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0005\bº\u0001\u0010\u000fR*\u0010¼\u0001\u001a\u00030»\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001R>\u0010Å\u0001\u001a\u0017\u0012\u0012\u0012\u0010\u0012\t\b\u0001\u0012\u0005\u0018\u00010Ä\u0001\u0018\u00010Ã\u00010Â\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bÅ\u0001\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001\"\u0006\bÉ\u0001\u0010Ê\u0001R#\u0010Í\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ì\u00010Ë\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÍ\u0001\u0010Æ\u0001R\u0019\u0010U\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bU\u0010Î\u0001R\u0019\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b;\u0010Ï\u0001R\u001c\u0010Ñ\u0001\u001a\u0005\u0018\u00010Ð\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u001b\u0010Ó\u0001\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u001c\u0010Ö\u0001\u001a\u0005\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u0019\u0010Ø\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001R\u0018\u0010Û\u0001\u001a\u00030Ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001¨\u0006ß\u0001"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/fragment/EnchantingExtrasFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenForSSOListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/plugins/EECNavigationPlugin$EECNavigationPluginListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/plugins/EECDetailPlugin$EECDetailPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/plugins/EECWebViewLifecyclePlugin$EECWebViewLifecyclePluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenForSSOListener;", "<init>", "()V", "", "initHybridWeb", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "setPluginListeners", "(Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;)V", "", "isUserLoggedIn", "()Z", "loadWebView", "fetchJwtToken", "onReadyForSSO", "requestTokenOrLogin", "", "jwt", "entryPointId", "setCookiesIfJWTNotNullAndNotifySuccess", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/util/ArrayList;", "Ljava/net/HttpCookie;", "Lkotlin/collections/ArrayList;", "cookies", "setCookiesForSSO", "(Ljava/util/ArrayList;)V", "notifySuccessToSSOTokenUpdateListeners", "(Ljava/lang/String;)V", "ssoErrorType", "notifyErrorToSSOTokenUpdateListeners", "Ljava/lang/Runnable;", "runnable", "runOnUIThread", "(Ljava/lang/Runnable;)V", "showErrorBannerMessage", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "onActivityCreated", "isLoggedIn", "onLoginEvent", "(Z)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "requestTokenReadyForSSOListener", "requestTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;)V", "navigateBack", "canWebViewGoBack", "webViewGoBack", "getWebViewUrl", "()Ljava/lang/String;", "dismiss", "navigateToLogin", "facilityId", "entityType", EnchantingExtrasConstants.DETAIL_FLOW_KEY, "navigateFinderDetail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onDetach", "onResume", "onDestroy", "onStartLoadingScreen", "onFinishLoadingScreen", "onDisabledWebView", "Landroid/webkit/WebView;", "webView", "url", "injectCustomHeadersIntoWebView", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "getAnalyticsPageName", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "trackStateTitle", "", "", "contextDataMap", "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "trackActionTitle", "onReceivedTrackActionData", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager$JwtTokenResponseEvent;", "event", "onFetchJwtToken", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager$JwtTokenResponseEvent;)V", "navigateToListScreen", "isConfirmationLoaded", "isModalOpened", "sendBackButtonEvent", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;", "getOneIDAccessTokenReadyForSSOListener", "getOneIDAccessTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;)V", "Ljava/lang/String;", "urlFriendlyId", "presentationType", "ageGroups", "quantities", UniversalCheckoutHelper.MY_PLANS_URL_START_DATE_PARAMETER, "endDate", "time", "deeplink", "Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/fragment/EnchantingExtrasFragment$OnEnchantingExtrasFragmentListener;", "listener", "Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/fragment/EnchantingExtrasFragment$OnEnchantingExtrasFragmentListener;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "environment", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "getEnvironment", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "setEnvironment", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "configuration", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "getConfiguration", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "setConfiguration", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "universalCheckoutDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "getUniversalCheckoutDataManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "setUniversalCheckoutDataManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "commerceHybridSecretConfig", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "getCommerceHybridSecretConfig", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "setCommerceHybridSecretConfig", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "globalResourceManager", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "getGlobalResourceManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "setGlobalResourceManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper;", "universalCheckoutHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "getCoordinator", "()Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "setCoordinator", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", EnchantingExtrasConstants.CONFIG_DETAIL_FLOW, "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "getConfig", "()Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "setConfig", "(Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;)V", "", "Ljava/lang/Class;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "pluginClasses", "Ljava/util/List;", "getPluginClasses", "()Ljava/util/List;", "setPluginClasses", "(Ljava/util/List;)V", "", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "plugins", "Landroid/webkit/WebView;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "Ljava/text/SimpleDateFormat;", "dateFormat", "Ljava/text/SimpleDateFormat;", "loaderContainer", "Landroid/view/View;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "isFirstLoad", "Z", "com/disney/wdpro/commerce_hybrid_ui/enchanting_extras/fragment/EnchantingExtrasFragment$ssoTokenUpdateListener$1", "ssoTokenUpdateListener", "Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/fragment/EnchantingExtrasFragment$ssoTokenUpdateListener$1;", "Companion", "OnEnchantingExtrasFragmentListener", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nEnchantingExtrasFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnchantingExtrasFragment.kt\ncom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/fragment/EnchantingExtrasFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,800:1\n1#2:801\n*E\n"})
public final class EnchantingExtrasFragment extends com.disney.wdpro.commons.f implements SSOPlugin.RequestTokenForSSOListener, EECNavigationPlugin.EECNavigationPluginListener, EECDetailPlugin.EECDetailPluginListener, WebAnalyticsPluginListener, EECWebViewLifecyclePlugin.EECWebViewLifecyclePluginListener, SSOPlugin.GetOneIDAccessTokenForSSOListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = EnchantingExtrasFragment.class.getSimpleName();

    @Nullable
    private String ageGroups;

    @Inject
    public com.disney.wdpro.commons.utils.a appVersionUtils;

    @Inject
    public CommerceHybridSecretConfig commerceHybridSecretConfig;
    public HybridWebConfig config;

    @Inject
    public CommerceHybridConfiguration configuration;
    public HybridCoordinator coordinator;

    @Nullable
    private SimpleDateFormat dateFormat;

    @Nullable
    private String deeplink;

    @Nullable
    private String endDate;

    @Nullable
    private String entryPointId;

    @Inject
    public CommerceHybridEnvironment environment;

    @Inject
    public GlobalResourceManager globalResourceManager;

    @Nullable
    private OnEnchantingExtrasFragmentListener listener;

    @Nullable
    private VistaRadialLoader loader;

    @Nullable
    private View loaderContainer;
    public List<Class<? extends Plugin>> pluginClasses;
    private List<? extends PluginConfig> plugins;

    @Nullable
    private String presentationType;

    @Inject
    public ProfileManager profileManager;

    @Nullable
    private String quantities;

    @Inject
    public RemoteConfiguration remoteConfiguration;

    @Nullable
    private SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener;

    @Nullable
    private String startDate;

    @Nullable
    private String time;

    @Inject
    public UniversalCheckoutDataManager universalCheckoutDataManager;
    private UniversalCheckoutHelper universalCheckoutHelper;

    @Nullable
    private String urlFriendlyId;

    @Nullable
    private WebView webView;
    private boolean isFirstLoad = true;

    @NotNull
    private final EnchantingExtrasFragment$ssoTokenUpdateListener$1 ssoTokenUpdateListener = new EnchantingExtrasFragment$ssoTokenUpdateListener$1();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J`\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0007R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/fragment/EnchantingExtrasFragment$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "newInstance", "Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/fragment/EnchantingExtrasFragment;", "entryPointId", "urlFriendlyId", "presentationType", "ageGroups", "quantities", UniversalCheckoutHelper.MY_PLANS_URL_START_DATE_PARAMETER, "endDate", "time", "deeplink", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final EnchantingExtrasFragment newInstance(@NotNull String entryPointId, @Nullable String urlFriendlyId, @Nullable String presentationType, @Nullable String ageGroups, @Nullable String quantities, @Nullable String startDate, @Nullable String endDate, @Nullable String time, @Nullable String deeplink) {
            Intrinsics.checkNotNullParameter(entryPointId, "entryPointId");
            EnchantingExtrasFragment enchantingExtrasFragment = new EnchantingExtrasFragment();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_ENTRY_POINT_ID", entryPointId);
            bundle.putString("ARG_URL_FRIENDLY_ID", urlFriendlyId);
            bundle.putString("PRESENTATION_TYPE", presentationType);
            bundle.putString("ARG_AGE_GROUPS", ageGroups);
            bundle.putString("ARG_QUANTITIES", quantities);
            bundle.putString("ARG_START_DATES", startDate);
            bundle.putString("ARG_END_DATES", endDate);
            bundle.putString("ARG_TIME", time);
            bundle.putString("ARG_DEEPLINK", deeplink);
            enchantingExtrasFragment.setArguments(bundle);
            return enchantingExtrasFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J(\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/enchanting_extras/fragment/EnchantingExtrasFragment$OnEnchantingExtrasFragmentListener;", "", "onDismissPressed", "", "onBackNavigation", "onLoginPressed", "navigateToFinderDetail", "park", "", "facilityId", "entityType", "withBackNavigation", "", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnEnchantingExtrasFragmentListener {
        void navigateToFinderDetail(@NotNull String park, @NotNull String facilityId, @NotNull String entityType, boolean withBackNavigation);

        void onBackNavigation();

        void onDismissPressed();

        void onLoginPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchJwtToken() {
        UniversalCheckoutHelper universalCheckoutHelper = null;
        getUniversalCheckoutDataManager().setJwt(null);
        UniversalCheckoutHelper universalCheckoutHelper2 = this.universalCheckoutHelper;
        if (universalCheckoutHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
        } else {
            universalCheckoutHelper = universalCheckoutHelper2;
        }
        universalCheckoutHelper.fetchJwtToken();
    }

    private final void initHybridWeb() {
        b0 b0Var = b0.INSTANCE;
        if (b0Var.a()) {
            HybridUtilities hybridUtilities = HybridUtilities.INSTANCE;
            CookieManager cookieManager = CookieManager.getInstance();
            Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
            hybridUtilities.clearCookies(cookieManager);
        }
        r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        CommerceHybridEnvironment environment = getEnvironment();
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.f) this).childNavigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "childNavigator");
        k kVar = ((com.disney.wdpro.commons.f) this).analyticsHelper;
        Intrinsics.checkNotNullExpressionValue(kVar, "analyticsHelper");
        com.disney.wdpro.httpclient.authentication.f fVar = ((com.disney.wdpro.commons.f) this).authenticationManager;
        Intrinsics.checkNotNullExpressionValue(fVar, "authenticationManager");
        this.universalCheckoutHelper = new UniversalCheckoutHelper(rVarRequireActivity, environment, cVar, kVar, fVar, getAppVersionUtils().b(RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "minAppVersionForUnifiedCheckoutAndroid"), false), getProfileManager(), getUniversalCheckoutDataManager(), getConfiguration(), getRemoteConfiguration(), getAppVersionUtils(), getCommerceHybridSecretConfig(), getGlobalResourceManager(), null, 8192, null);
        HybridUtilities hybridUtilities2 = HybridUtilities.INSTANCE;
        this.plugins = hybridUtilities2.createPluginConfig(getEnvironment());
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper = null;
        }
        List<? extends PluginConfig> list = this.plugins;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("plugins");
            list = null;
        }
        universalCheckoutHelper.addPluginConfigs(TypeIntrinsics.asMutableList(list));
        String str = this.entryPointId;
        String str2 = this.urlFriendlyId;
        CommerceHybridEnvironment environment2 = getEnvironment();
        List<? extends PluginConfig> list2 = this.plugins;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("plugins");
            list2 = null;
        }
        setConfig(hybridUtilities2.createHybridWebConfig(str, str2, environment2, list2, this.presentationType, this.ageGroups, this.quantities, this.startDate, this.endDate, this.time, this.deeplink));
        setPluginClasses(new ArrayList());
        getPluginClasses().add(EECDetailPlugin.class);
        getPluginClasses().add(EECNavigationPlugin.class);
        getPluginClasses().add(SSOPlugin.class);
        getPluginClasses().add(WebAnalyticsPlugin.class);
        getPluginClasses().add(EECWebViewLifecyclePlugin.class);
        UniversalCheckoutHelper universalCheckoutHelper2 = this.universalCheckoutHelper;
        if (universalCheckoutHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper2 = null;
        }
        universalCheckoutHelper2.addPluginClasses(getPluginClasses());
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(getActivity(), getConfig(), getPluginClasses(), (List) null, CustomHeaderInjectionHelper.INSTANCE.getHeaders(getCommerceHybridSecretConfig()));
        Intrinsics.checkNotNullExpressionValue(hybridCoordinatorMakeCoordinator, "makeCoordinator(...)");
        setCoordinator(hybridCoordinatorMakeCoordinator);
        setPluginListeners(getCoordinator());
        UniversalCheckoutHelper universalCheckoutHelper3 = this.universalCheckoutHelper;
        if (universalCheckoutHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper3 = null;
        }
        universalCheckoutHelper3.setPluginListeners(getCoordinator(), getConfig(), this.entryPointId, getRemoteConfiguration());
        Plugin plugin = getCoordinator().getPlugin("PrintPlugin");
        PrintPlugin printPlugin = plugin instanceof PrintPlugin ? (PrintPlugin) plugin : null;
        if (printPlugin != null) {
            EnchantingExtrasActivity enchantingExtrasActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNull(enchantingExtrasActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.activities.EnchantingExtrasActivity");
            printPlugin.setPrintContext(enchantingExtrasActivityRequireActivity.getOriginalContext());
        }
        getChildFragmentManager().r().v(R.id.hybridfragment, getCoordinator().getHybridFragment()).k();
        getChildFragmentManager().t1(new FragmentManager.m() { // from class: com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment.EnchantingExtrasFragment.initHybridWeb.1
            public void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle savedInstanceState) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(v, "v");
                super.onFragmentViewCreated(fm, f, v, savedInstanceState);
                if (f instanceof HybridFragment) {
                    EnchantingExtrasFragment.this.webView = ((HybridFragment) f).getWebView();
                    UniversalCheckoutHelper universalCheckoutHelper4 = EnchantingExtrasFragment.this.universalCheckoutHelper;
                    if (universalCheckoutHelper4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
                        universalCheckoutHelper4 = null;
                    }
                    universalCheckoutHelper4.initPopUpBridgeForPayPal();
                    if (EnchantingExtrasFragment.this.isUserLoggedIn()) {
                        EnchantingExtrasFragment.this.fetchJwtToken();
                    } else {
                        EnchantingExtrasFragment.this.loadWebView();
                    }
                }
            }
        }, false);
        if (b0Var.a()) {
            return;
        }
        getCoordinator().load(this.entryPointId, MapsKt.emptyMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isUserLoggedIn() {
        return ((com.disney.wdpro.commons.f) this).authenticationManager.isUserAuthenticated();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadWebView() {
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper = null;
        }
        universalCheckoutHelper.initPopUpBridgeForPayPal();
        if (this.isFirstLoad) {
            this.isFirstLoad = false;
            if (b0.INSTANCE.a()) {
                CookieManager.getInstance().removeAllCookies(new ValueCallback() { // from class: com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment.i
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        EnchantingExtrasFragment.loadWebView$lambda$0(this.a, (Boolean) obj);
                    }
                });
            } else {
                getCoordinator().load(this.entryPointId, MapsKt.emptyMap());
            }
        } else {
            getCoordinator().load(this.entryPointId, MapsKt.emptyMap());
        }
        this.webView = getCoordinator().getHybridFragment().getWebView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadWebView$lambda$0(EnchantingExtrasFragment enchantingExtrasFragment, Boolean bool) {
        enchantingExtrasFragment.getCoordinator().load(enchantingExtrasFragment.entryPointId, MapsKt.emptyMap());
    }

    @JvmStatic
    @NotNull
    public static final EnchantingExtrasFragment newInstance(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        return INSTANCE.newInstance(str, str2, str3, str4, str5, str6, str7, str8, str9);
    }

    private final void notifyErrorToSSOTokenUpdateListeners(final String ssoErrorType) {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment.e
            @Override // java.lang.Runnable
            public final void run() {
                EnchantingExtrasFragment.notifyErrorToSSOTokenUpdateListeners$lambda$0(this.a, ssoErrorType);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifyErrorToSSOTokenUpdateListeners$lambda$0(EnchantingExtrasFragment enchantingExtrasFragment, String str) {
        EnchantingExtrasFragment$ssoTokenUpdateListener$1 enchantingExtrasFragment$ssoTokenUpdateListener$1 = enchantingExtrasFragment.ssoTokenUpdateListener;
        SSOPlugin sSOPlugin = enchantingExtrasFragment.getCoordinator().getSSOPlugin();
        Intrinsics.checkNotNullExpressionValue(sSOPlugin, "getSSOPlugin(...)");
        enchantingExtrasFragment$ssoTokenUpdateListener$1.onTokenUpdateFailure(sSOPlugin, str);
    }

    private final void notifySuccessToSSOTokenUpdateListeners(final String entryPointId) {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment.a
            @Override // java.lang.Runnable
            public final void run() {
                EnchantingExtrasFragment.notifySuccessToSSOTokenUpdateListeners$lambda$0(entryPointId, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notifySuccessToSSOTokenUpdateListeners$lambda$0(String str, EnchantingExtrasFragment enchantingExtrasFragment) {
        HybridUtilities hybridUtilities = HybridUtilities.INSTANCE;
        List<? extends EntryPointsConfig> entryPoints = enchantingExtrasFragment.getConfig().getEntryPoints();
        Intrinsics.checkNotNullExpressionValue(entryPoints, "getEntryPoints(...)");
        if (hybridUtilities.findEntryPointsConfig(str, entryPoints) == null) {
            EntryPointsConfig entryPointsConfig = new EntryPointsConfig();
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != 408208100) {
                    if (iHashCode != 1193679880) {
                        if (iHashCode == 1829483609 && str.equals(EnchantingExtrasConstants.PROFILE_PAGE_ENTRYPOINT)) {
                            entryPointsConfig.setStartUrl(enchantingExtrasFragment.getEnvironment().getProfilePageUrl());
                        }
                    } else if (str.equals(EnchantingExtrasConstants.CONFIG_PAGE_ENTRYPOINT) && !y.b(enchantingExtrasFragment.urlFriendlyId)) {
                        StringBuilder sb = new StringBuilder(enchantingExtrasFragment.getEnvironment().getConfigPageUrl());
                        sb.append(enchantingExtrasFragment.urlFriendlyId);
                        sb.append(CommerceHybridConstants.TRAILING_SLASH);
                        sb.append("?loader=native");
                        String str2 = enchantingExtrasFragment.ageGroups;
                        if (str2 != null) {
                            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                            String str3 = String.format(HybridUtilities.EEC_AGE_GROUP, Arrays.copyOf(new Object[]{str2}, 1));
                            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                            sb.append(str3);
                        }
                        String str4 = enchantingExtrasFragment.quantities;
                        if (str4 != null) {
                            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                            String str5 = String.format(HybridUtilities.EEC_QUANTITIES, Arrays.copyOf(new Object[]{str4}, 1));
                            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                            sb.append(str5);
                        }
                        String str6 = enchantingExtrasFragment.startDate;
                        if (str6 != null) {
                            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                            String str7 = String.format(HybridUtilities.EEC_START_DATE, Arrays.copyOf(new Object[]{str6}, 1));
                            Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                            sb.append(str7);
                        }
                        String str8 = enchantingExtrasFragment.endDate;
                        if (str8 != null) {
                            StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                            String str9 = String.format(HybridUtilities.EEC_END_DATE, Arrays.copyOf(new Object[]{str8}, 1));
                            Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
                            sb.append(str9);
                        }
                        String str10 = enchantingExtrasFragment.time;
                        if (str10 != null) {
                            StringCompanionObject stringCompanionObject5 = StringCompanionObject.INSTANCE;
                            String str11 = String.format(HybridUtilities.EEC_TIME, Arrays.copyOf(new Object[]{str10}, 1));
                            Intrinsics.checkNotNullExpressionValue(str11, "format(...)");
                            sb.append(str11);
                        }
                        String str12 = enchantingExtrasFragment.deeplink;
                        if (str12 != null) {
                            StringCompanionObject stringCompanionObject6 = StringCompanionObject.INSTANCE;
                            String str13 = String.format(HybridUtilities.EEC_DEEPLINK, Arrays.copyOf(new Object[]{str12}, 1));
                            Intrinsics.checkNotNullExpressionValue(str13, "format(...)");
                            sb.append(str13);
                        }
                        sb.append(HybridUtilities.REFERRER_DETAIL);
                        String str14 = enchantingExtrasFragment.presentationType;
                        if (str14 != null && Intrinsics.areEqual(EnchantingExtrasConstants.FOUNDATION_PRESENTATION, str14)) {
                            sb.append(HybridUtilities.NAVIGATION_ACTION_CLOSE);
                        }
                        entryPointsConfig.setStartUrl(sb.toString());
                    }
                } else if (str.equals(EnchantingExtrasConstants.LIST_PAGE_ENTRYPOINT)) {
                    entryPointsConfig.setStartUrl(enchantingExtrasFragment.getEnvironment().getListPageUrl() + "?loader=native");
                }
            }
            enchantingExtrasFragment.getCoordinator().getSSOPlugin().setEntryPointsConfig(entryPointsConfig);
        }
        UniversalCheckoutHelper universalCheckoutHelper = enchantingExtrasFragment.universalCheckoutHelper;
        if (universalCheckoutHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper = null;
        }
        universalCheckoutHelper.initPopUpBridgeForPayPal();
        enchantingExtrasFragment.getCoordinator().load(str, MapsKt.emptyMap());
    }

    private final void onReadyForSSO() {
        if (!this.isFirstLoad) {
            setCookiesIfJWTNotNullAndNotifySuccess(getUniversalCheckoutDataManager().getJwt(), this.entryPointId);
            return;
        }
        this.isFirstLoad = false;
        if (b0.INSTANCE.a()) {
            CookieManager.getInstance().removeAllCookies(new ValueCallback() { // from class: com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment.b
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    EnchantingExtrasFragment.onReadyForSSO$lambda$0(this.a, (Boolean) obj);
                }
            });
        } else {
            setCookiesIfJWTNotNullAndNotifySuccess(getUniversalCheckoutDataManager().getJwt(), this.entryPointId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReadyForSSO$lambda$0(EnchantingExtrasFragment enchantingExtrasFragment, Boolean bool) {
        enchantingExtrasFragment.setCookiesIfJWTNotNullAndNotifySuccess(enchantingExtrasFragment.getUniversalCheckoutDataManager().getJwt(), enchantingExtrasFragment.entryPointId);
    }

    private final void requestTokenOrLogin() {
        if (isUserLoggedIn() && ((com.disney.wdpro.commons.f) this).authenticationManager.getTrustLevel().isHigh()) {
            fetchJwtToken();
        } else {
            navigateToLogin();
        }
    }

    private final void runOnUIThread(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            new Handler(Looper.getMainLooper()).post(runnable);
        } else {
            runnable.run();
        }
    }

    private final void setCookiesForSSO(ArrayList<HttpCookie> cookies) {
        List<HttpCookie> cookies2 = getCoordinator().getCookiePlugin().getCookies();
        if (cookies2 == null) {
            cookies2 = new ArrayList<>();
        }
        HybridUtilities.INSTANCE.removeDuplicateJwtCookies(cookies2);
        cookies2.addAll(cookies);
        getCoordinator().getSSOPlugin().setCookies(cookies2);
    }

    private final void setCookiesIfJWTNotNullAndNotifySuccess(final String jwt, final String entryPointId) {
        runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment.f
            @Override // java.lang.Runnable
            public final void run() {
                EnchantingExtrasFragment.setCookiesIfJWTNotNullAndNotifySuccess$lambda$0(jwt, this, entryPointId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCookiesIfJWTNotNullAndNotifySuccess$lambda$0(String str, EnchantingExtrasFragment enchantingExtrasFragment, String str2) {
        if (!TextUtils.isEmpty(str)) {
            Calendar calendar = Calendar.getInstance();
            calendar.add(13, CommerceHybridConstants.TIMEOUT_INTERVAL);
            Date time = calendar.getTime();
            SimpleDateFormat simpleDateFormat = enchantingExtrasFragment.dateFormat;
            String str3 = simpleDateFormat != null ? simpleDateFormat.format(time) : null;
            ArrayList<HttpCookie> arrayList = new ArrayList<>();
            arrayList.add(new HttpCookie(CommerceHybridConstants.JWT_COOKIE_NAME, str));
            arrayList.add(new HttpCookie(CommerceHybridConstants.TIMEOUT_COOKIE_NAME, str3));
            enchantingExtrasFragment.setCookiesForSSO(arrayList);
        }
        enchantingExtrasFragment.notifySuccessToSSOTokenUpdateListeners(str2);
    }

    private final void setPluginListeners(HybridCoordinator coordinator) {
        List<? extends EntryPointsConfig> entryPoints;
        Plugin plugin = coordinator.getPlugin("EECNavigationPlugin");
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECNavigationPlugin");
        ((EECNavigationPlugin) plugin).setListener(this);
        SSOPlugin sSOPlugin = coordinator.getSSOPlugin();
        HybridWebConfig config = getConfig();
        if (config != null && (entryPoints = config.getEntryPoints()) != null) {
            sSOPlugin.setEntryPointsConfig(HybridUtilities.INSTANCE.findEntryPointsConfig(this.entryPointId, entryPoints));
        }
        sSOPlugin.setRequestTokenForSSOListener(this);
        sSOPlugin.addSSOTokenUpdateListener(this.ssoTokenUpdateListener);
        sSOPlugin.setGetOneIdAccessTokenForSSOListener(this);
        Plugin plugin2 = coordinator.getPlugin("EECDetailPlugin");
        Intrinsics.checkNotNull(plugin2, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECDetailPlugin");
        ((EECDetailPlugin) plugin2).setListener(this);
        EECWebViewLifecyclePlugin plugin3 = coordinator.getPlugin("EECWebViewLifecyclePlugin");
        Intrinsics.checkNotNull(plugin3, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECWebViewLifecyclePlugin");
        plugin3.setListener(this);
        coordinator.getWebAnalyticsPlugin().setWebAnalyticsPluginListener(this);
    }

    private final void showErrorBannerMessage() {
        com.disney.wdpro.support.dialog.c.b bVar = new com.disney.wdpro.support.dialog.c.b(getGlobalResourceManager().getHybridText(CouchbaseResourceConstants.HybridConstants.COMMON_ERROR_MESSAGE), EnchantingExtrasFragment.class.getSimpleName(), requireActivity());
        bVar.g().w(com.disney.wdpro.support.dialog.c.a.MESSAGE);
        bVar.c(new ErrorBannerFragment.d() { // from class: com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment.EnchantingExtrasFragment.showErrorBannerMessage.1
            public void onErrorBannerDismiss(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                OnEnchantingExtrasFragmentListener onEnchantingExtrasFragmentListener = EnchantingExtrasFragment.this.listener;
                if (onEnchantingExtrasFragmentListener != null) {
                    onEnchantingExtrasFragmentListener.onDismissPressed();
                }
            }

            public void onErrorBannerRetry(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }
        });
        com.disney.wdpro.support.dialog.c.n(bVar, requireActivity().getSupportFragmentManager(), EnchantingExtrasFragment.class.getSimpleName());
    }

    public final boolean canWebViewGoBack() {
        WebView webView = this.webView;
        if (webView != null) {
            return webView.canGoBack();
        }
        return false;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECNavigationPlugin.EECNavigationPluginListener
    public void dismiss() {
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper = null;
        }
        universalCheckoutHelper.setConfirmationLoaded(false);
        OnEnchantingExtrasFragmentListener onEnchantingExtrasFragmentListener = this.listener;
        if (onEnchantingExtrasFragmentListener != null) {
            onEnchantingExtrasFragmentListener.onDismissPressed();
        }
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "";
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
    public final CommerceHybridSecretConfig getCommerceHybridSecretConfig() {
        CommerceHybridSecretConfig commerceHybridSecretConfig = this.commerceHybridSecretConfig;
        if (commerceHybridSecretConfig != null) {
            return commerceHybridSecretConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commerceHybridSecretConfig");
        return null;
    }

    @NotNull
    public final HybridWebConfig getConfig() {
        HybridWebConfig hybridWebConfig = this.config;
        if (hybridWebConfig != null) {
            return hybridWebConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException(EnchantingExtrasConstants.CONFIG_DETAIL_FLOW);
        return null;
    }

    @NotNull
    public final CommerceHybridConfiguration getConfiguration() {
        CommerceHybridConfiguration commerceHybridConfiguration = this.configuration;
        if (commerceHybridConfiguration != null) {
            return commerceHybridConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("configuration");
        return null;
    }

    @NotNull
    public final HybridCoordinator getCoordinator() {
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator != null) {
            return hybridCoordinator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("coordinator");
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
        if (((com.disney.wdpro.commons.f) this).authenticationManager.isUserAuthenticated()) {
            getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO(((com.disney.wdpro.commons.f) this).authenticationManager.getAccessToken(), ((com.disney.wdpro.commons.f) this).authenticationManager.e());
        } else {
            getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO((String) null, (String) null);
        }
    }

    @NotNull
    public final List<Class<? extends Plugin>> getPluginClasses() {
        List<Class<? extends Plugin>> list = this.pluginClasses;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pluginClasses");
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

    @NotNull
    public final UniversalCheckoutDataManager getUniversalCheckoutDataManager() {
        UniversalCheckoutDataManager universalCheckoutDataManager = this.universalCheckoutDataManager;
        if (universalCheckoutDataManager != null) {
            return universalCheckoutDataManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutDataManager");
        return null;
    }

    @NotNull
    public final String getWebViewUrl() {
        String url;
        String strRemoveSuffix;
        WebView webView = this.webView;
        return (webView == null || (url = webView.getUrl()) == null || (strRemoveSuffix = StringsKt.removeSuffix(url, CommerceHybridConstants.TRAILING_SLASH)) == null) ? "" : strRemoveSuffix;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECWebViewLifecyclePlugin.EECWebViewLifecyclePluginListener
    public void injectCustomHeadersIntoWebView(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        CustomHeaderInjectionHelper customHeaderInjectionHelper = CustomHeaderInjectionHelper.INSTANCE;
        customHeaderInjectionHelper.inject(getCommerceHybridSecretConfig().getCustomHeaderEnabled(), webView, customHeaderInjectionHelper.getHeaders(getCommerceHybridSecretConfig()), getEnvironment().getWebBaseUrl());
    }

    public final boolean isConfirmationLoaded() {
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper = null;
        }
        return universalCheckoutHelper.getIsConfirmationLoaded();
    }

    public final boolean isModalOpened() {
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper = null;
        }
        return universalCheckoutHelper.getIsModalOpened();
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECNavigationPlugin.EECNavigationPluginListener
    public void navigateBack() {
        OnEnchantingExtrasFragmentListener onEnchantingExtrasFragmentListener = this.listener;
        if (onEnchantingExtrasFragmentListener != null) {
            onEnchantingExtrasFragmentListener.onBackNavigation();
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECDetailPlugin.EECDetailPluginListener
    public void navigateFinderDetail(@NotNull String facilityId, @NotNull String entityType, @NotNull String detailFlow) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(entityType, "entityType");
        Intrinsics.checkNotNullParameter(detailFlow, EnchantingExtrasConstants.DETAIL_FLOW_KEY);
        if (Intrinsics.areEqual(EnchantingExtrasConstants.STACK_PRESENTATION, this.presentationType)) {
            OnEnchantingExtrasFragmentListener onEnchantingExtrasFragmentListener = this.listener;
            if (onEnchantingExtrasFragmentListener != null) {
                onEnchantingExtrasFragmentListener.onBackNavigation();
                return;
            }
            return;
        }
        String str = Intrinsics.areEqual(getConfiguration().getDestinationCode(), "WDW") ? "mdx" : "dlr";
        boolean zAreEqual = Intrinsics.areEqual(detailFlow, EnchantingExtrasConstants.CONFIG_DETAIL_FLOW);
        OnEnchantingExtrasFragmentListener onEnchantingExtrasFragmentListener2 = this.listener;
        if (onEnchantingExtrasFragmentListener2 != null) {
            onEnchantingExtrasFragmentListener2.navigateToFinderDetail(str, facilityId, entityType, zAreEqual);
        }
    }

    public final void navigateToListScreen() {
        WebView webView;
        String listPageUrl = getEnvironment().getListPageUrl();
        if (listPageUrl == null || (webView = this.webView) == null) {
            return;
        }
        WebViewInstrumentationCallbacks.loadUrlCalled(webView);
        webView.loadUrl(listPageUrl);
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECNavigationPlugin.EECNavigationPluginListener
    public void navigateToLogin() {
        OnEnchantingExtrasFragmentListener onEnchantingExtrasFragmentListener = this.listener;
        if (onEnchantingExtrasFragmentListener != null) {
            onEnchantingExtrasFragmentListener.onLoginPressed();
        }
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        Map mapEmptyMap;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        this.dateFormat = new SimpleDateFormat(CommerceHybridConstants.DATE_TIME_ISO_FORMAT, Locale.getDefault());
        String hybridText = getGlobalResourceManager().getHybridText(CouchbaseResourceConstants.HybridConstants.LOADING);
        com.disney.wdpro.support.radial_spinner.g gVar = new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i(hybridText, hybridText, Integer.valueOf(getResources().getColor(R.color.black, requireActivity().getTheme()))), com.disney.wdpro.support.radial_spinner.h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, new Function0() { // from class: com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment.g
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, new Function0() { // from class: com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment.h
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
        String simpleName = EnchantingExtrasFragment.class.getSimpleName();
        t.c cVar = t.c.COMMERCE;
        t.b bVar = t.b.FULL;
        String str = this.entryPointId;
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
        initHybridWeb();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((CommerceHybridComponentProvider) application).getCommerceHybridComponent().inject(this);
        if (context instanceof OnEnchantingExtrasFragmentListener) {
            this.listener = (OnEnchantingExtrasFragmentListener) context;
            return;
        }
        throw new RuntimeException(context + " must implement OnEnchantingExtrasFragmentListener");
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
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

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_common_hybrid_with_loader, container, false);
        this.loaderContainer = viewInflate.findViewById(R.id.commerce_hybrid_loader_container);
        this.loader = viewInflate.findViewById(R.id.commerce_hybrid_loader);
        return viewInflate;
    }

    public void onDestroy() {
        if (b0.INSTANCE.a()) {
            HybridUtilities hybridUtilities = HybridUtilities.INSTANCE;
            CookieManager cookieManager = CookieManager.getInstance();
            Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
            hybridUtilities.clearCookies(cookieManager);
        }
        super/*androidx.fragment.app.Fragment*/.onDestroy();
    }

    public void onDetach() {
        super/*androidx.fragment.app.Fragment*/.onDetach();
        this.listener = null;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECWebViewLifecyclePlugin.EECWebViewLifecyclePluginListener
    public void onDisabledWebView() {
        FragmentManager supportFragmentManager;
        String strA = m.a(getString(R.string.cb_system_web_view_disabled));
        if (strA.length() == 0) {
            strA = getString(R.string.system_web_view_disabled_message);
            Intrinsics.checkNotNullExpressionValue(strA, "getString(...)");
        }
        a0 a0VarA = strA != null ? a0.Companion.a(strA) : null;
        if (a0VarA != null) {
            a0VarA.R(new a0.a() { // from class: com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment.EnchantingExtrasFragment.onDisabledWebView.1
                public void onCloseDialog() {
                    r activity = EnchantingExtrasFragment.this.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }
            });
        }
        r activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || a0VarA == null) {
            return;
        }
        a0VarA.show(supportFragmentManager, (String) null);
    }

    @Subscribe
    public final void onFetchJwtToken(@NotNull UniversalCheckoutDataManager.JwtTokenResponseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        onReadyForSSO();
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECWebViewLifecyclePlugin.EECWebViewLifecyclePluginListener
    public void onFinishLoadingScreen() {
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

    public final void onLoginEvent(boolean isLoggedIn) {
        if (isLoggedIn) {
            fetchJwtToken();
        } else {
            onFinishLoadingScreen();
            showErrorBannerMessage();
        }
    }

    public void onReceivedTrackActionData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String trackActionTitle, @Nullable Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (contextDataMap == null || trackActionTitle == null || trackActionTitle.length() == 0) {
            return;
        }
        for (Map.Entry<String, Object> entry : contextDataMap.entrySet()) {
            entry.setValue(entry.getValue().toString());
        }
        ((com.disney.wdpro.commons.f) this).analyticsHelper.b(trackActionTitle, contextDataMap);
    }

    public void onReceivedTrackStateData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String trackStateTitle, @Nullable Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (contextDataMap == null || trackStateTitle == null || trackStateTitle.length() == 0) {
            return;
        }
        for (Map.Entry<String, Object> entry : contextDataMap.entrySet()) {
            entry.setValue(entry.getValue().toString());
        }
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d(trackStateTitle, Reflection.getOrCreateKotlinClass(EnchantingExtrasFragment.class).getSimpleName(), contextDataMap);
    }

    public void onResume() {
        super.onResume();
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper = null;
        }
        universalCheckoutHelper.updateScreenFlag();
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.plugins.EECWebViewLifecyclePlugin.EECWebViewLifecyclePluginListener
    public void onStartLoadingScreen() {
        View view = this.loaderContainer;
        if (view == null || view.getVisibility() != 8) {
            return;
        }
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.u();
        }
        View view2 = this.loaderContainer;
        if (view2 != null) {
            view2.setVisibility(0);
        }
    }

    public void requestTokenForSSO(@Nullable SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener) {
        RAHybridLog.d(TAG, "Called tokenForSSO");
        this.requestTokenReadyForSSOListener = requestTokenReadyForSSOListener;
        if (isUserLoggedIn() && ((com.disney.wdpro.commons.f) this).authenticationManager.getTrustLevel().isHigh()) {
            runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.fetchJwtToken();
                }
            });
        } else {
            runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.navigateToLogin();
                }
            });
        }
    }

    public final void sendBackButtonEvent() {
        HybridFragment hybridFragment = getCoordinator().getHybridFragment();
        if (hybridFragment != null) {
            hybridFragment.sendBackButtonEvent();
        }
    }

    public final void setAppVersionUtils(@NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.appVersionUtils = aVar;
    }

    public final void setCommerceHybridSecretConfig(@NotNull CommerceHybridSecretConfig commerceHybridSecretConfig) {
        Intrinsics.checkNotNullParameter(commerceHybridSecretConfig, "<set-?>");
        this.commerceHybridSecretConfig = commerceHybridSecretConfig;
    }

    public final void setConfig(@NotNull HybridWebConfig hybridWebConfig) {
        Intrinsics.checkNotNullParameter(hybridWebConfig, "<set-?>");
        this.config = hybridWebConfig;
    }

    public final void setConfiguration(@NotNull CommerceHybridConfiguration commerceHybridConfiguration) {
        Intrinsics.checkNotNullParameter(commerceHybridConfiguration, "<set-?>");
        this.configuration = commerceHybridConfiguration;
    }

    public final void setCoordinator(@NotNull HybridCoordinator hybridCoordinator) {
        Intrinsics.checkNotNullParameter(hybridCoordinator, "<set-?>");
        this.coordinator = hybridCoordinator;
    }

    public final void setEnvironment(@NotNull CommerceHybridEnvironment commerceHybridEnvironment) {
        Intrinsics.checkNotNullParameter(commerceHybridEnvironment, "<set-?>");
        this.environment = commerceHybridEnvironment;
    }

    public final void setGlobalResourceManager(@NotNull GlobalResourceManager globalResourceManager) {
        Intrinsics.checkNotNullParameter(globalResourceManager, "<set-?>");
        this.globalResourceManager = globalResourceManager;
    }

    public final void setPluginClasses(@NotNull List<Class<? extends Plugin>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.pluginClasses = list;
    }

    public final void setProfileManager(@NotNull ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(profileManager, "<set-?>");
        this.profileManager = profileManager;
    }

    public final void setRemoteConfiguration(@NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<set-?>");
        this.remoteConfiguration = remoteConfiguration;
    }

    public final void setUniversalCheckoutDataManager(@NotNull UniversalCheckoutDataManager universalCheckoutDataManager) {
        Intrinsics.checkNotNullParameter(universalCheckoutDataManager, "<set-?>");
        this.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public final void webViewGoBack() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.goBack();
        }
    }
}
