package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment;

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
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConstants;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.activities.TicketSalesHybridActivity;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.config.TicketSalesHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketModsHybridNavigationPlugin;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketSalesHybridNavigationPlugin;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketSalesHybridWebViewLifecyclePlugin;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.utils.HybridUtilities;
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
import com.disney.wdpro.support.widget.AnimatedFloatingButton;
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
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000Ü\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0006*\u0002Ü\u0001\u0018\u0000 ß\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0004ß\u0001à\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\nJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\nJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\nJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\nJ\u000f\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010\nJ-\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b+\u0010*J\u0015\u0010-\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u0015¢\u0006\u0004\b-\u0010\u001aJ\u0019\u00100\u001a\u00020\u000b2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u000bH\u0016¢\u0006\u0004\b2\u0010\nJ\r\u00103\u001a\u00020\u0015¢\u0006\u0004\b3\u0010\u0017J\r\u00104\u001a\u00020\u000b¢\u0006\u0004\b4\u0010\nJ\r\u00106\u001a\u000205¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u000bH\u0016¢\u0006\u0004\b8\u0010\nJ\u000f\u00109\u001a\u00020\u000bH\u0016¢\u0006\u0004\b9\u0010\nJ\u0019\u0010;\u001a\u00020\u000b2\b\u0010:\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u000bH\u0016¢\u0006\u0004\bA\u0010\nJ\u000f\u0010B\u001a\u00020\u000bH\u0016¢\u0006\u0004\bB\u0010\nJ)\u0010H\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020C2\u0006\u0010E\u001a\u00020C2\b\u0010G\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u000bH\u0016¢\u0006\u0004\bJ\u0010\nJ\u000f\u0010K\u001a\u00020\u000bH\u0016¢\u0006\u0004\bK\u0010\nJ\u000f\u0010L\u001a\u00020\u000bH\u0016¢\u0006\u0004\bL\u0010\nJ\u000f\u0010M\u001a\u00020\u000bH\u0016¢\u0006\u0004\bM\u0010\nJ\u001f\u0010Q\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020N2\u0006\u0010P\u001a\u000205H\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u000205H\u0016¢\u0006\u0004\bS\u00107J7\u0010Z\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020T2\b\u0010V\u001a\u0004\u0018\u0001052\u0014\u0010Y\u001a\u0010\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020X\u0018\u00010WH\u0016¢\u0006\u0004\bZ\u0010[J7\u0010]\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020T2\b\u0010\\\u001a\u0004\u0018\u0001052\u0014\u0010Y\u001a\u0010\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020X\u0018\u00010WH\u0016¢\u0006\u0004\b]\u0010[J\u0017\u0010`\u001a\u00020\u000b2\u0006\u0010_\u001a\u00020^H\u0007¢\u0006\u0004\b`\u0010aJ\r\u0010b\u001a\u000205¢\u0006\u0004\bb\u00107J\r\u0010c\u001a\u00020\u0015¢\u0006\u0004\bc\u0010\u0017J\r\u0010d\u001a\u00020\u0015¢\u0006\u0004\bd\u0010\u0017J\r\u0010e\u001a\u00020\u000b¢\u0006\u0004\be\u0010\nJ\r\u0010f\u001a\u00020\u000b¢\u0006\u0004\bf\u0010\nJ\u0015\u0010i\u001a\n\u0018\u00010gj\u0004\u0018\u0001`h¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020\u000b2\u0006\u0010k\u001a\u00020\u0015H\u0016¢\u0006\u0004\bl\u0010\u001aJ\r\u0010m\u001a\u00020\u000b¢\u0006\u0004\bm\u0010\nJ\u0017\u0010p\u001a\u00020\u000b2\u0006\u0010o\u001a\u00020nH\u0016¢\u0006\u0004\bp\u0010qR\u0018\u0010r\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010u\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\"\u0010x\u001a\u00020w8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R'\u0010\u007f\u001a\u00020~8\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R*\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R*\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R*\u0010\u0094\u0001\u001a\u00030\u0093\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R*\u0010\u009b\u0001\u001a\u00030\u009a\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R*\u0010¢\u0001\u001a\u00030¡\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R*\u0010©\u0001\u001a\u00030¨\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R\u001a\u0010°\u0001\u001a\u00030¯\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R&\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086.¢\u0006\u0016\n\u0005\b\u0012\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001\"\u0005\bµ\u0001\u0010\u0014R*\u0010·\u0001\u001a\u00030¶\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R=\u0010À\u0001\u001a\u0017\u0012\u0012\u0012\u0010\u0012\t\b\u0001\u0012\u0005\u0018\u00010¿\u0001\u0018\u00010¾\u00010½\u00018\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0006\bÀ\u0001\u0010Á\u0001\u001a\u0005\bÂ\u0001\u0010\u0010\"\u0006\bÃ\u0001\u0010Ä\u0001R\"\u0010Æ\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010Å\u00010\r8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÆ\u0001\u0010Á\u0001R\u0019\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bO\u0010Ç\u0001R\u0019\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b/\u0010È\u0001R\u001c\u0010Ê\u0001\u001a\u0005\u0018\u00010É\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R\u001b\u0010Ì\u0001\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u001c\u0010Ï\u0001\u001a\u0005\u0018\u00010Î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R!\u0010Ñ\u0001\u001a\n\u0018\u00010gj\u0004\u0018\u0001`h8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u001c\u0010Ô\u0001\u001a\u0005\u0018\u00010Ó\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R\u001a\u0010×\u0001\u001a\u00030Ö\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R\u0018\u0010Ù\u0001\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÙ\u0001\u0010sR\u0019\u0010Ú\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R\u0018\u0010Ý\u0001\u001a\u00030Ü\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001¨\u0006á\u0001"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/fragment/TicketSalesHybridFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenForSSOListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridNavigationPlugin$TicketSalesHybridNavigationPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridWebViewLifecyclePlugin$TicketSalesHybridWebViewLifecyclePluginListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper$UniversalCheckoutNotificationListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketModsHybridNavigationPlugin$TicketModsHybridNavigationPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenForSSOListener;", "<init>", "()V", "", "initHybridWeb", "", "Ljava/net/HttpCookie;", "setCookies", "()Ljava/util/List;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "setPluginListeners", "(Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;)V", "", "isUserLoggedIn", "()Z", "isHighTrust", "loadWebView", "(Z)V", "fetchJwtToken", "onReadyForSSO", "requestTokenOrLogin", "updateChatButtonVisibility", "showErrorBannerMessage", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "onActivityCreated", "isLoggedIn", "onLoginEvent", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "requestTokenReadyForSSOListener", "requestTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;)V", "navigateBack", "canWebViewGoBack", "webViewGoBack", "", "getWebViewUrl", "()Ljava/lang/String;", "dismiss", "navigateToLogin", "pageName", HybridUtilities.KEY_NAME_TRIGGER_NAVIGATION_ANALYTICS, "(Ljava/lang/String;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onDetach", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "onStartLoadingScreen", "onFinishLoadingScreen", "onDisabledWebView", "Landroid/webkit/WebView;", "webView", "url", "injectCustomHeadersIntoWebView", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "getAnalyticsPageName", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "trackStateTitle", "", "", "contextDataMap", "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "trackActionTitle", "onReceivedTrackActionData", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager$JwtTokenResponseEvent;", "event", "onFetchJwtToken", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager$JwtTokenResponseEvent;)V", "getAnalyticsPageDetailName", "isConfirmationLoaded", "isModalOpened", "sendBackButtonEvent", "sendWebBackButtonWasClickedEvent", "Ljava/lang/Error;", "Lkotlin/Error;", "getSalesChatErrorInformation", "()Ljava/lang/Error;", "open", "isModalOpen", "loginFailed", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;", "getOneIDAccessTokenReadyForSSOListener", "getOneIDAccessTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;)V", "entryPointId", "Ljava/lang/String;", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/fragment/TicketSalesHybridFragment$TicketSalesAndroidHybridFragmentListener;", "listener", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/fragment/TicketSalesHybridFragment$TicketSalesAndroidHybridFragmentListener;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "environment", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "getEnvironment", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "setEnvironment", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "configuration", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "getConfiguration", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "setConfiguration", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "universalCheckoutDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "getUniversalCheckoutDataManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "setUniversalCheckoutDataManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "commerceHybridSecretConfig", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "getCommerceHybridSecretConfig", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "setCommerceHybridSecretConfig", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "globalResourceManager", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "getGlobalResourceManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "setGlobalResourceManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper;", "universalCheckoutHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "getCoordinator", "()Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "setCoordinator", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", EnchantingExtrasConstants.CONFIG_DETAIL_FLOW, "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "getConfig", "()Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "setConfig", "(Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;)V", "", "Ljava/lang/Class;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "pluginClasses", "Ljava/util/List;", "getPluginClasses", "setPluginClasses", "(Ljava/util/List;)V", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "plugins", "Landroid/webkit/WebView;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "Ljava/text/SimpleDateFormat;", "dateFormat", "Ljava/text/SimpleDateFormat;", "loaderContainer", "Landroid/view/View;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "salesChatErrorInformation", "Ljava/lang/Error;", "Lcom/disney/wdpro/support/widget/AnimatedFloatingButton;", "chatButton", "Lcom/disney/wdpro/support/widget/AnimatedFloatingButton;", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridNavigationPlugin;", "navigationPlugin", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/plugins/TicketSalesHybridNavigationPlugin;", "analyticsPageName", "isFirstLoad", "Z", "com/disney/wdpro/commerce_hybrid_ui/ticket_sales/fragment/TicketSalesHybridFragment$ssoTokenUpdateListener$1", "ssoTokenUpdateListener", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/fragment/TicketSalesHybridFragment$ssoTokenUpdateListener$1;", "Companion", "TicketSalesAndroidHybridFragmentListener", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTicketSalesHybridFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TicketSalesHybridFragment.kt\ncom/disney/wdpro/commerce_hybrid_ui/ticket_sales/fragment/TicketSalesHybridFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,724:1\n1#2:725\n*E\n"})
public final class TicketSalesHybridFragment extends com.disney.wdpro.commons.f implements SSOPlugin.RequestTokenForSSOListener, TicketSalesHybridNavigationPlugin.TicketSalesHybridNavigationPluginListener, WebAnalyticsPluginListener, TicketSalesHybridWebViewLifecyclePlugin.TicketSalesHybridWebViewLifecyclePluginListener, UniversalCheckoutHelper.UniversalCheckoutNotificationListener, TicketModsHybridNavigationPlugin.TicketModsHybridNavigationPluginListener, SSOPlugin.GetOneIDAccessTokenForSSOListener {

    @NotNull
    private static final String CLIENT_CONVERSATION_ID_COOKIE = "clientConvId";

    @NotNull
    private static final String DATE_TIME_ISO_FORMAT = "yyyy-MM-dd'T'HH:mm:ss.SSSZ";

    @NotNull
    private static final String SET_SYSTEM_TIME_COOKIE = "setSystemTime";

    @NotNull
    private static final String SWID_COOKIE_NAME = "SWID";

    @NotNull
    private static final String TIME_MACHINE_FORMAT = "yyyy-MM-dd'T'HH:mm:ssXXX";

    @Inject
    public com.disney.wdpro.commons.utils.a appVersionUtils;

    @Nullable
    private AnimatedFloatingButton chatButton;

    @Inject
    public CommerceHybridSecretConfig commerceHybridSecretConfig;
    public HybridWebConfig config;

    @Inject
    public CommerceHybridConfiguration configuration;
    public HybridCoordinator coordinator;

    @Nullable
    private SimpleDateFormat dateFormat;

    @Nullable
    private String entryPointId;

    @Inject
    public CommerceHybridEnvironment environment;

    @Inject
    public GlobalResourceManager globalResourceManager;

    @Nullable
    private TicketSalesAndroidHybridFragmentListener listener;

    @Nullable
    private VistaRadialLoader loader;

    @Nullable
    private View loaderContainer;
    private TicketSalesHybridNavigationPlugin navigationPlugin;
    public List<Class<? extends Plugin>> pluginClasses;
    private List<? extends PluginConfig> plugins;

    @Inject
    public ProfileManager profileManager;

    @Inject
    public RemoteConfiguration remoteConfiguration;

    @Nullable
    private SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener;

    @Nullable
    private Error salesChatErrorInformation;

    @Inject
    public UniversalCheckoutDataManager universalCheckoutDataManager;
    private UniversalCheckoutHelper universalCheckoutHelper;

    @Nullable
    private WebView webView;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = TicketSalesHybridFragment.class.getSimpleName();

    @NotNull
    private String analyticsPageName = "";
    private boolean isFirstLoad = true;

    @NotNull
    private final TicketSalesHybridFragment$ssoTokenUpdateListener$1 ssoTokenUpdateListener = new SSOPlugin.SSOTokenUpdateListener() { // from class: com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.TicketSalesHybridFragment$ssoTokenUpdateListener$1
        public void onTokenUpdateFailure(SSOPlugin ssoPlugin, String error) {
            Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
            Intrinsics.checkNotNullParameter(error, "error");
            RAHybridLog.e(TicketSalesHybridFragment.TAG, "onTokenUpdateFailure(): " + error);
            this.this$0.onFinishLoadingScreen();
        }

        public void onTokenUpdateReady(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
            Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
            Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
            RAHybridLog.d(TicketSalesHybridFragment.TAG, "onTokenUpdateReady() startUrl : " + entryPointsConfig.getStartUrl());
            RAHybridLog.d(TicketSalesHybridFragment.TAG, "Called when url redirects to /login/?returnUrl=");
            UniversalCheckoutHelper universalCheckoutHelper = this.this$0.universalCheckoutHelper;
            if (universalCheckoutHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
                universalCheckoutHelper = null;
            }
            universalCheckoutHelper.initPopUpBridgeForPayPal();
        }

        public void onTokenUpdateSuccess(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
            Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
            Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
            RAHybridLog.d(TicketSalesHybridFragment.TAG, "onTokenUpdateSuccess(): Successfully fetched token and request to load : " + entryPointsConfig.getStartUrl());
            UniversalCheckoutHelper universalCheckoutHelper = this.this$0.universalCheckoutHelper;
            if (universalCheckoutHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
                universalCheckoutHelper = null;
            }
            universalCheckoutHelper.initPopUpBridgeForPayPal();
        }
    };

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0007R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/fragment/TicketSalesHybridFragment$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "DATE_TIME_ISO_FORMAT", "SET_SYSTEM_TIME_COOKIE", "TIME_MACHINE_FORMAT", "CLIENT_CONVERSATION_ID_COOKIE", "SWID_COOKIE_NAME", "newInstance", "Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/fragment/TicketSalesHybridFragment;", "entryPointId", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final TicketSalesHybridFragment newInstance(@NotNull String entryPointId) {
            Intrinsics.checkNotNullParameter(entryPointId, "entryPointId");
            TicketSalesHybridFragment ticketSalesHybridFragment = new TicketSalesHybridFragment();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_ENTRY_POINT_ID", entryPointId);
            ticketSalesHybridFragment.setArguments(bundle);
            return ticketSalesHybridFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/ticket_sales/fragment/TicketSalesHybridFragment$TicketSalesAndroidHybridFragmentListener;", "", "onDismissPressed", "", "onBackNavigation", "onLoginPressed", "navigateToSalesChatScreen", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface TicketSalesAndroidHybridFragmentListener {
        void navigateToSalesChatScreen();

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
        if (b0.INSTANCE.a()) {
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
        UniversalCheckoutHelper universalCheckoutHelper2 = this.universalCheckoutHelper;
        if (universalCheckoutHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper2 = null;
        }
        universalCheckoutHelper2.setUniversalCheckoutNotificationListener(this);
        String str = this.entryPointId;
        CommerceHybridEnvironment environment2 = getEnvironment();
        List<? extends PluginConfig> list2 = this.plugins;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("plugins");
            list2 = null;
        }
        setConfig(hybridUtilities2.createHybridWebConfig(str, environment2, list2));
        setPluginClasses(new ArrayList());
        getPluginClasses().add(TicketSalesHybridNavigationPlugin.class);
        getPluginClasses().add(TicketModsHybridNavigationPlugin.class);
        getPluginClasses().add(SSOPlugin.class);
        getPluginClasses().add(WebAnalyticsPlugin.class);
        getPluginClasses().add(TicketSalesHybridWebViewLifecyclePlugin.class);
        UniversalCheckoutHelper universalCheckoutHelper3 = this.universalCheckoutHelper;
        if (universalCheckoutHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper3 = null;
        }
        universalCheckoutHelper3.addPluginClasses(getPluginClasses());
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(getActivity(), getConfig(), getPluginClasses(), setCookies(), CustomHeaderInjectionHelper.INSTANCE.getHeaders(getCommerceHybridSecretConfig()));
        Intrinsics.checkNotNullExpressionValue(hybridCoordinatorMakeCoordinator, "makeCoordinator(...)");
        setCoordinator(hybridCoordinatorMakeCoordinator);
        setPluginListeners(getCoordinator());
        UniversalCheckoutHelper universalCheckoutHelper4 = this.universalCheckoutHelper;
        if (universalCheckoutHelper4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper4 = null;
        }
        universalCheckoutHelper4.setPluginListeners(getCoordinator(), getConfig(), this.entryPointId, getRemoteConfiguration());
        Plugin plugin = getCoordinator().getPlugin("PrintPlugin");
        PrintPlugin printPlugin = plugin instanceof PrintPlugin ? (PrintPlugin) plugin : null;
        if (printPlugin != null) {
            TicketSalesHybridActivity ticketSalesHybridActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNull(ticketSalesHybridActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.ticket_sales.activities.TicketSalesHybridActivity");
            printPlugin.setPrintContext(ticketSalesHybridActivityRequireActivity.getOriginalContext());
        }
        getChildFragmentManager().r().v(R.id.hybridfragment, getCoordinator().getHybridFragment()).k();
        getChildFragmentManager().t1(new FragmentManager.m() { // from class: com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.TicketSalesHybridFragment.initHybridWeb.1
            public void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle savedInstanceState) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(v, "v");
                super.onFragmentViewCreated(fm, f, v, savedInstanceState);
                if (f instanceof HybridFragment) {
                    TicketSalesHybridFragment.this.webView = ((HybridFragment) f).getWebView();
                    if (TicketSalesHybridFragment.this.isUserLoggedIn()) {
                        TicketSalesHybridFragment.this.fetchJwtToken();
                    } else if (Intrinsics.areEqual(TicketSalesHybridConstants.TICKET_MODS_ENTRYPOINT, TicketSalesHybridFragment.this.entryPointId)) {
                        TicketSalesHybridFragment.this.navigateToLogin();
                    } else {
                        TicketSalesHybridFragment.loadWebView$default(TicketSalesHybridFragment.this, false, 1, null);
                    }
                }
            }
        }, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isUserLoggedIn() {
        return ((com.disney.wdpro.commons.f) this).authenticationManager.isUserAuthenticated();
    }

    private final void loadWebView(boolean isHighTrust) {
        if (isHighTrust) {
            fetchJwtToken();
            return;
        }
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper = null;
        }
        universalCheckoutHelper.initPopUpBridgeForPayPal();
        if (!this.isFirstLoad) {
            getCoordinator().load(this.entryPointId, MapsKt.emptyMap());
            return;
        }
        this.isFirstLoad = false;
        if (b0.INSTANCE.a()) {
            CookieManager.getInstance().removeAllCookies(new ValueCallback() { // from class: com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.b
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    TicketSalesHybridFragment.loadWebView$lambda$0(this.a, ((Boolean) obj).booleanValue());
                }
            });
        } else {
            getCoordinator().load(this.entryPointId, MapsKt.emptyMap());
        }
    }

    static /* synthetic */ void loadWebView$default(TicketSalesHybridFragment ticketSalesHybridFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        ticketSalesHybridFragment.loadWebView(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadWebView$lambda$0(TicketSalesHybridFragment ticketSalesHybridFragment, boolean z) {
        ticketSalesHybridFragment.getCoordinator().load(ticketSalesHybridFragment.entryPointId, MapsKt.emptyMap());
    }

    @JvmStatic
    @NotNull
    public static final TicketSalesHybridFragment newInstance(@NotNull String str) {
        return INSTANCE.newInstance(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$0(TicketSalesHybridFragment ticketSalesHybridFragment, View view) {
        TicketSalesAndroidHybridFragmentListener ticketSalesAndroidHybridFragmentListener = ticketSalesHybridFragment.listener;
        if (ticketSalesAndroidHybridFragmentListener != null) {
            ticketSalesAndroidHybridFragmentListener.navigateToSalesChatScreen();
        }
    }

    private final void onReadyForSSO() {
        if (!this.isFirstLoad) {
            HybridUtilities.INSTANCE.setCookiesIfJWTNotNullAndNotifySuccess(getUniversalCheckoutDataManager().getJwt(), getCoordinator(), getConfig(), getEnvironment(), this.entryPointId);
            return;
        }
        this.isFirstLoad = false;
        if (b0.INSTANCE.a()) {
            CookieManager.getInstance().removeAllCookies(new ValueCallback() { // from class: com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.f
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    TicketSalesHybridFragment.onReadyForSSO$lambda$0(this.a, (Boolean) obj);
                }
            });
        } else {
            HybridUtilities.INSTANCE.setCookiesIfJWTNotNullAndNotifySuccess(getUniversalCheckoutDataManager().getJwt(), getCoordinator(), getConfig(), getEnvironment(), this.entryPointId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReadyForSSO$lambda$0(TicketSalesHybridFragment ticketSalesHybridFragment, Boolean bool) {
        HybridUtilities.INSTANCE.setCookiesIfJWTNotNullAndNotifySuccess(ticketSalesHybridFragment.getUniversalCheckoutDataManager().getJwt(), ticketSalesHybridFragment.getCoordinator(), ticketSalesHybridFragment.getConfig(), ticketSalesHybridFragment.getEnvironment(), ticketSalesHybridFragment.entryPointId);
    }

    private final void requestTokenOrLogin() {
        if (isUserLoggedIn() && ((com.disney.wdpro.commons.f) this).authenticationManager.getTrustLevel().isHigh()) {
            fetchJwtToken();
        } else {
            navigateToLogin();
        }
    }

    private final List<HttpCookie> setCookies() {
        ArrayList arrayList = new ArrayList();
        Calendar ticketSalesSellableDate = getConfiguration().getTicketSalesSellableDate();
        if (ticketSalesSellableDate != null) {
            arrayList.add(new HttpCookie(SET_SYSTEM_TIME_COOKIE, new SimpleDateFormat(TIME_MACHINE_FORMAT).format(ticketSalesSellableDate.getTime())));
        }
        String conversationId = getConfiguration().getConversationId();
        if (conversationId != null) {
            arrayList.add(new HttpCookie(CLIENT_CONVERSATION_ID_COOKIE, conversationId));
        }
        if (isUserLoggedIn()) {
            arrayList.add(new HttpCookie(SWID_COOKIE_NAME, ((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid()));
        }
        return arrayList;
    }

    private final void setPluginListeners(HybridCoordinator coordinator) {
        List<? extends EntryPointsConfig> entryPoints;
        Plugin plugin = coordinator.getPlugin("TixSalesNavigationPlugin");
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketSalesHybridNavigationPlugin");
        TicketSalesHybridNavigationPlugin ticketSalesHybridNavigationPlugin = (TicketSalesHybridNavigationPlugin) plugin;
        this.navigationPlugin = ticketSalesHybridNavigationPlugin;
        if (ticketSalesHybridNavigationPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationPlugin");
            ticketSalesHybridNavigationPlugin = null;
        }
        ticketSalesHybridNavigationPlugin.setListener(this);
        Plugin plugin2 = coordinator.getPlugin("TixModsNavigationPlugin");
        Intrinsics.checkNotNull(plugin2, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketModsHybridNavigationPlugin");
        ((TicketModsHybridNavigationPlugin) plugin2).setListener(this);
        SSOPlugin sSOPlugin = coordinator.getSSOPlugin();
        HybridWebConfig config = getConfig();
        if (config != null && (entryPoints = config.getEntryPoints()) != null) {
            sSOPlugin.setEntryPointsConfig(HybridUtilities.INSTANCE.findEntryPointsConfig(this.entryPointId, entryPoints));
        }
        sSOPlugin.setRequestTokenForSSOListener(this);
        sSOPlugin.addSSOTokenUpdateListener(this.ssoTokenUpdateListener);
        sSOPlugin.setGetOneIdAccessTokenForSSOListener(this);
        sSOPlugin.setCookies(setCookies());
        TicketSalesHybridWebViewLifecyclePlugin plugin3 = coordinator.getPlugin("TicketSalesHybridWebViewLifecyclePlugin");
        Intrinsics.checkNotNull(plugin3, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketSalesHybridWebViewLifecyclePlugin");
        plugin3.setListener(this);
        coordinator.getWebAnalyticsPlugin().setWebAnalyticsPluginListener(this);
    }

    private final void showErrorBannerMessage() {
        com.disney.wdpro.support.dialog.c.b bVar = new com.disney.wdpro.support.dialog.c.b(getGlobalResourceManager().getHybridText(CouchbaseResourceConstants.HybridConstants.COMMON_ERROR_MESSAGE), TicketSalesHybridFragment.class.getSimpleName(), requireActivity());
        bVar.g().w(com.disney.wdpro.support.dialog.c.a.MESSAGE);
        bVar.c(new ErrorBannerFragment.d() { // from class: com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.TicketSalesHybridFragment.showErrorBannerMessage.1
            public void onErrorBannerDismiss(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                TicketSalesAndroidHybridFragmentListener ticketSalesAndroidHybridFragmentListener = TicketSalesHybridFragment.this.listener;
                if (ticketSalesAndroidHybridFragmentListener != null) {
                    ticketSalesAndroidHybridFragmentListener.onDismissPressed();
                }
            }

            public void onErrorBannerRetry(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }
        });
        com.disney.wdpro.support.dialog.c.n(bVar, requireActivity().getSupportFragmentManager(), TicketSalesHybridFragment.class.getSimpleName());
    }

    private final void updateChatButtonVisibility() {
        if (this.chatButton == null) {
            return;
        }
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper = null;
        }
        if (universalCheckoutHelper.getIsModalOpened()) {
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
        HybridUtilities.INSTANCE.runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.e
            @Override // java.lang.Runnable
            public final void run() {
                TicketSalesHybridFragment.updateChatButtonVisibility$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateChatButtonVisibility$lambda$0(TicketSalesHybridFragment ticketSalesHybridFragment) {
        AnimatedFloatingButton animatedFloatingButton = ticketSalesHybridFragment.chatButton;
        if (animatedFloatingButton != null) {
            animatedFloatingButton.m();
        }
        AnimatedFloatingButton animatedFloatingButton2 = ticketSalesHybridFragment.chatButton;
        if (animatedFloatingButton2 != null) {
            animatedFloatingButton2.bringToFront();
        }
    }

    public final boolean canWebViewGoBack() {
        WebView webView = this.webView;
        if (webView != null) {
            return webView.canGoBack();
        }
        return false;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketSalesHybridNavigationPlugin.TicketSalesHybridNavigationPluginListener, com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketModsHybridNavigationPlugin.TicketModsHybridNavigationPluginListener
    public void dismiss() {
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper = null;
        }
        universalCheckoutHelper.setConfirmationLoaded(false);
        TicketSalesAndroidHybridFragmentListener ticketSalesAndroidHybridFragmentListener = this.listener;
        if (ticketSalesAndroidHybridFragmentListener != null) {
            ticketSalesAndroidHybridFragmentListener.onDismissPressed();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: getAnalyticsPageDetailName, reason: from getter */
    public final String getAnalyticsPageName() {
        return this.analyticsPageName;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return this.analyticsPageName;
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

    @Nullable
    public final Error getSalesChatErrorInformation() {
        return this.salesChatErrorInformation;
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

    @Override // com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketSalesHybridWebViewLifecyclePlugin.TicketSalesHybridWebViewLifecyclePluginListener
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

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper.UniversalCheckoutNotificationListener
    public void isModalOpen(boolean open) {
        updateChatButtonVisibility();
    }

    public final boolean isModalOpened() {
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper = null;
        }
        return universalCheckoutHelper.getIsModalOpened();
    }

    public final void loginFailed() {
        TicketSalesHybridNavigationPlugin ticketSalesHybridNavigationPlugin = this.navigationPlugin;
        if (ticketSalesHybridNavigationPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationPlugin");
            ticketSalesHybridNavigationPlugin = null;
        }
        ticketSalesHybridNavigationPlugin.loginFailed();
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketSalesHybridNavigationPlugin.TicketSalesHybridNavigationPluginListener, com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketModsHybridNavigationPlugin.TicketModsHybridNavigationPluginListener
    public void navigateBack() {
        TicketSalesAndroidHybridFragmentListener ticketSalesAndroidHybridFragmentListener = this.listener;
        if (ticketSalesAndroidHybridFragmentListener != null) {
            ticketSalesAndroidHybridFragmentListener.onBackNavigation();
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketSalesHybridNavigationPlugin.TicketSalesHybridNavigationPluginListener, com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketModsHybridNavigationPlugin.TicketModsHybridNavigationPluginListener
    public void navigateToLogin() {
        TicketSalesAndroidHybridFragmentListener ticketSalesAndroidHybridFragmentListener = this.listener;
        if (ticketSalesAndroidHybridFragmentListener != null) {
            ticketSalesAndroidHybridFragmentListener.onLoginPressed();
        }
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        Map mapEmptyMap;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.getDefault());
        String hybridText = getGlobalResourceManager().getHybridText(CouchbaseResourceConstants.HybridConstants.LOADING);
        com.disney.wdpro.support.radial_spinner.g gVar = new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i(hybridText, hybridText, Integer.valueOf(getResources().getColor(R.color.black, requireActivity().getTheme()))), com.disney.wdpro.support.radial_spinner.h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, new Function0() { // from class: com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.c
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, new Function0() { // from class: com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.d
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
        String simpleName = TicketSalesHybridFragment.class.getSimpleName();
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

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1) {
            getUniversalCheckoutDataManager().setReloadUC(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNull(rVarRequireActivity);
        ComponentCallbacks2 application = rVarRequireActivity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((CommerceHybridComponentProvider) application).getCommerceHybridComponent().inject(this);
        if (context instanceof TicketSalesAndroidHybridFragmentListener) {
            this.listener = (TicketSalesAndroidHybridFragmentListener) context;
            return;
        }
        throw new RuntimeException(context + " must implement TicketSalesAndroidHybridFragmentListener");
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.entryPointId = arguments.getString("ARG_ENTRY_POINT_ID");
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_ticket_sales_android_hybrid, container, false);
        this.loaderContainer = viewInflate.findViewById(R.id.commerce_hybrid_loader_container);
        this.loader = viewInflate.findViewById(R.id.commerce_hybrid_loader);
        if (StringsKt.equals(TicketSalesHybridConstants.TICKET_SALES_ENTRYPOINT, this.entryPointId, true) && getAppVersionUtils().b(RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "minAppVersionForTicketSalesMobileSalesChat"), false)) {
            AnimatedFloatingButton animatedFloatingButtonFindViewById = viewInflate.findViewById(R.id.ticket_sales_chat_button);
            this.chatButton = animatedFloatingButtonFindViewById;
            if (animatedFloatingButtonFindViewById != null) {
                animatedFloatingButtonFindViewById.setVisibility(0);
                animatedFloatingButtonFindViewById.l(getString(R.string.animated_chat_button_chat_text), new View.OnClickListener() { // from class: com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        TicketSalesHybridFragment.onCreateView$lambda$0$0(this.a, view);
                    }
                });
                animatedFloatingButtonFindViewById.n();
            }
        }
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

    @Override // com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketSalesHybridWebViewLifecyclePlugin.TicketSalesHybridWebViewLifecyclePluginListener
    public void onDisabledWebView() {
        FragmentManager supportFragmentManager;
        String strA = m.a(getString(R.string.cb_system_web_view_disabled));
        if (strA.length() == 0) {
            strA = getString(R.string.system_web_view_disabled_message);
            Intrinsics.checkNotNullExpressionValue(strA, "getString(...)");
        }
        a0 a0VarA = strA != null ? a0.Companion.a(strA) : null;
        if (a0VarA != null) {
            a0VarA.R(new a0.a() { // from class: com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.TicketSalesHybridFragment.onDisabledWebView.1
                public void onCloseDialog() {
                    r activity = TicketSalesHybridFragment.this.getActivity();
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
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper = null;
        }
        universalCheckoutHelper.initPopUpBridgeForPayPal();
        onReadyForSSO();
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketSalesHybridWebViewLifecyclePlugin.TicketSalesHybridWebViewLifecyclePluginListener
    public void onFinishLoadingScreen() {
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
        updateChatButtonVisibility();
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
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d(trackStateTitle, Reflection.getOrCreateKotlinClass(TicketSalesHybridFragment.class).getSimpleName(), contextDataMap);
    }

    public void onResume() {
        super.onResume();
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper = null;
        }
        universalCheckoutHelper.updateScreenFlag();
        updateChatButtonVisibility();
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketSalesHybridWebViewLifecyclePlugin.TicketSalesHybridWebViewLifecyclePluginListener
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
            HybridUtilities.INSTANCE.runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.fetchJwtToken();
                }
            });
        } else {
            HybridUtilities.INSTANCE.runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.ticket_sales.fragment.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.navigateToLogin();
                }
            });
        }
    }

    public final void sendBackButtonEvent() {
        if (getCoordinator() == null || getCoordinator().getHybridFragment() == null) {
            return;
        }
        getCoordinator().getHybridFragment().sendBackButtonEvent();
    }

    public final void sendWebBackButtonWasClickedEvent() {
        TicketSalesHybridNavigationPlugin ticketSalesHybridNavigationPlugin = this.navigationPlugin;
        if (ticketSalesHybridNavigationPlugin == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navigationPlugin");
            ticketSalesHybridNavigationPlugin = null;
        }
        ticketSalesHybridNavigationPlugin.sendWebBackWasPressed();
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

    @Override // com.disney.wdpro.commerce_hybrid_ui.ticket_sales.plugins.TicketSalesHybridNavigationPlugin.TicketSalesHybridNavigationPluginListener
    public void triggerNavigationAnalytics(@Nullable String pageName) {
        if (pageName != null) {
            this.analyticsPageName = pageName;
        }
    }

    public final void webViewGoBack() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.goBack();
        }
    }
}
