package com.disney.wdpro.commerce_hybrid_ui.annual_passes.activities;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commerce_hybrid_ui.R;
import com.disney.wdpro.commerce_hybrid_ui.annual_passes.fragments.APHybridDownFragment;
import com.disney.wdpro.commerce_hybrid_ui.annual_passes.plugins.APHybridWebViewLifecyclePluginListener;
import com.disney.wdpro.commerce_hybrid_ui.annual_passes.plugins.PassSalesNavigationPlugin;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.common.utils.CustomHeaderInjectionHelper;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConstants;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.HybridUtilities;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.utils.b0;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.p;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import com.squareup.otto.Subscribe;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.cookie.CookiePlugin;
import com.wdpr.ee.ra.rahybrid.plugin.print.PrintPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePlugin;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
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

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000º\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 Ú\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n:\u0002Ú\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0019\u0010\u0011\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001a\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\fJ\u000f\u0010\u001c\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\fJ\u000f\u0010\u001d\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\fJ\u0019\u0010 \u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b$\u0010%J)\u0010+\u001a\u00020\r2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\b\u0010*\u001a\u0004\u0018\u00010)H\u0014¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\rH\u0014¢\u0006\u0004\b-\u0010\fJ\u000f\u0010.\u001a\u00020\rH\u0014¢\u0006\u0004\b.\u0010\fJ\u000f\u0010/\u001a\u00020\rH\u0016¢\u0006\u0004\b/\u0010\fJ7\u00107\u001a\u00020\r2\u0006\u00101\u001a\u0002002\b\u00103\u001a\u0004\u0018\u0001022\u0014\u00106\u001a\u0010\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u000205\u0018\u000104H\u0016¢\u0006\u0004\b7\u00108J7\u0010:\u001a\u00020\r2\u0006\u00101\u001a\u0002002\b\u00109\u001a\u0004\u0018\u0001022\u0014\u00106\u001a\u0010\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u000205\u0018\u000104H\u0016¢\u0006\u0004\b:\u00108J\u000f\u0010;\u001a\u00020\rH\u0016¢\u0006\u0004\b;\u0010\fJ\u000f\u0010<\u001a\u00020\rH\u0016¢\u0006\u0004\b<\u0010\fJ\u0017\u0010?\u001a\u00020\r2\u0006\u0010>\u001a\u00020=H\u0007¢\u0006\u0004\b?\u0010@J\u0019\u0010C\u001a\u00020\r2\b\u0010B\u001a\u0004\u0018\u00010AH\u0007¢\u0006\u0004\bC\u0010DJ\u001f\u0010H\u001a\u00020\r2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u000202H\u0016¢\u0006\u0004\bH\u0010IJ'\u0010K\u001a\u00020\r2\u0006\u0010F\u001a\u00020E2\u0006\u0010J\u001a\u00020&2\u0006\u0010G\u001a\u000202H\u0016¢\u0006\u0004\bK\u0010LJ\u001f\u0010M\u001a\u00020\r2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u000202H\u0016¢\u0006\u0004\bM\u0010IJ'\u0010O\u001a\u00020\r2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u0002022\u0006\u0010N\u001a\u000202H\u0016¢\u0006\u0004\bO\u0010PJ'\u0010Q\u001a\u00020\r2\u0006\u0010F\u001a\u00020E2\u0006\u0010J\u001a\u00020&2\u0006\u0010G\u001a\u000202H\u0016¢\u0006\u0004\bQ\u0010LJ7\u0010S\u001a\u00020\r2\u0006\u0010F\u001a\u00020E2\u0006\u0010J\u001a\u00020&2\u0006\u0010R\u001a\u00020&2\u0006\u0010G\u001a\u0002022\u0006\u0010N\u001a\u000202H\u0016¢\u0006\u0004\bS\u0010TJ/\u0010U\u001a\u00020\r2\u0006\u0010F\u001a\u00020E2\u0006\u0010J\u001a\u00020&2\u0006\u0010G\u001a\u0002022\u0006\u0010N\u001a\u000202H\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\rH\u0016¢\u0006\u0004\bW\u0010\fJ\u0017\u0010Y\u001a\u00020\r2\u0006\u0010X\u001a\u00020\u0016H\u0016¢\u0006\u0004\bY\u0010ZJ\u0019\u0010]\u001a\u00020\r2\b\u0010\\\u001a\u0004\u0018\u00010[H\u0016¢\u0006\u0004\b]\u0010^J\u0011\u0010_\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b_\u0010`J!\u0010e\u001a\u00020\r2\u0006\u0010b\u001a\u00020a2\b\u0010d\u001a\u0004\u0018\u00010cH\u0016¢\u0006\u0004\be\u0010fJ\u0019\u0010g\u001a\u00020\r2\b\u0010b\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\bg\u0010hJ\u0019\u0010i\u001a\u00020\r2\b\u0010b\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\bi\u0010hJ\u0019\u0010k\u001a\u00020\r2\b\u0010j\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\bk\u0010hJ\u0019\u0010n\u001a\u00020\r2\b\u0010m\u001a\u0004\u0018\u00010lH\u0016¢\u0006\u0004\bn\u0010oJ\u001f\u0010t\u001a\u00020\r2\u0006\u0010q\u001a\u00020p2\u0006\u0010s\u001a\u00020rH\u0016¢\u0006\u0004\bt\u0010uJ\u001f\u0010v\u001a\u00020\r2\u0006\u0010q\u001a\u00020p2\u0006\u0010s\u001a\u00020rH\u0016¢\u0006\u0004\bv\u0010uJ\u001f\u0010x\u001a\u00020\r2\u0006\u0010q\u001a\u00020p2\u0006\u0010w\u001a\u000202H\u0016¢\u0006\u0004\bx\u0010yJ\u0017\u0010|\u001a\u00020\r2\u0006\u0010{\u001a\u00020zH\u0016¢\u0006\u0004\b|\u0010}J\u001f\u0010\u007f\u001a\u00020\r2\u0006\u0010F\u001a\u00020E2\u0006\u0010~\u001a\u000202H\u0016¢\u0006\u0004\b\u007f\u0010IR\u001b\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001b\u0010\u0082\u0001\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0019\u0010~\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b~\u0010\u0083\u0001R\u001b\u0010\u0084\u0001\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001c\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0010\u0010\u0089\u0001R\u001c\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R0\u0010\u0090\u0001\u001a\u0019\u0012\u0012\u0012\u0010\u0012\t\b\u0001\u0012\u0005\u0018\u00010\u008f\u0001\u0018\u00010\u008e\u0001\u0018\u00010\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0019\u0010F\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bF\u0010\u0092\u0001R\u001c\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0019\u0010m\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bm\u0010\u0096\u0001R\u0019\u0010\u0097\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R*\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R*\u0010¡\u0001\u001a\u00030 \u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R*\u0010¨\u0001\u001a\u00030§\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R*\u0010¯\u0001\u001a\u00030®\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R*\u0010¶\u0001\u001a\u00030µ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R*\u0010½\u0001\u001a\u00030¼\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R*\u0010Ä\u0001\u001a\u00030Ã\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÄ\u0001\u0010Å\u0001\u001a\u0006\bÆ\u0001\u0010Ç\u0001\"\u0006\bÈ\u0001\u0010É\u0001R*\u0010Ë\u0001\u001a\u00030Ê\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bË\u0001\u0010Ì\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001\"\u0006\bÏ\u0001\u0010Ð\u0001R*\u0010Ò\u0001\u001a\u00030Ñ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÒ\u0001\u0010Ó\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0006\bÖ\u0001\u0010×\u0001R\u0016\u0010Ø\u0001\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bØ\u0001\u0010\u0018R\u0016\u0010Ù\u0001\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÙ\u0001\u0010\u0018¨\u0006Û\u0001"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/activities/APHybridActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenForSSOListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$SSOTokenUpdateListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/plugins/APHybridWebViewLifecyclePluginListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper$UniversalCheckoutNotificationListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/plugins/PassSalesNavigationPlugin$PassSalesNavigationPluginListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/fragments/APHybridDownFragment$SalesDownActions;", "Lcom/disney/wdpro/support/accessibility/a;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenForSSOListener;", "<init>", "()V", "", "fetchJwtToken", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "setPluginListeners", "(Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;)V", "showLoader", "hideLoader", "navigateToLogin", "", "canWebViewGoBack", "()Z", "webViewGoBack", HybridUtilities.KEY_NAME_SHOULD_SHOW_DISMISS_MODAL, "sendBackButtonEvent", "onReadyForSSO", "showErrorBannerMessage", "Landroid/content/Context;", "base", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", "onDestroy", "finish", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "", "trackStateTitle", "", "", "contextDataMap", "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "trackActionTitle", "onReceivedTrackActionData", "navigateBack", "onBackPressed", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager$JwtTokenResponseEvent;", "event", "onFetchJwtToken", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager$JwtTokenResponseEvent;)V", "Landroid/webkit/WebView;", "webView", "s", "onStart", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "i", "onLoading", "(Landroid/webkit/WebView;ILjava/lang/String;)V", "onFinish", "s1", "onReady", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "onCancel", "i1", "onError", "(Landroid/webkit/WebView;IILjava/lang/String;Ljava/lang/String;)V", "onTimeout", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "onDisabled", "isOpen", "isModalOpen", "(Z)V", "Landroid/net/Uri;", "uri", "goToBrowserAP", "(Landroid/net/Uri;)V", "getMobileWebTicketsUrlAP", "()Ljava/lang/String;", "", CheckoutCouchbaseConstants.TITLE, "Landroid/view/View;", "fragmentView", "setTitle", "(Ljava/lang/CharSequence;Landroid/view/View;)V", "setScreenTitleContentDescription", "(Ljava/lang/String;)V", "setScreenTitleContentDescriptionWithoutHeading", "msg", "announceScreenName", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "requestTokenReadyForSSOListener", "requestTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;", "ssoPlugin", "Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;", "entryPointsConfig", "onTokenUpdateReady", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;)V", "onTokenUpdateSuccess", "error", "onTokenUpdateFailure", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Ljava/lang/String;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;", "getOneIDAccessTokenReadyForSSOListener", "getOneIDAccessTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;)V", APHybridActivity.BUNDLE_URL, "injectCustomHeadersIntoWebView", "originalContext", "Landroid/content/Context;", "entryPoint", "Ljava/lang/String;", "loaderContainer", "Landroid/view/View;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "config", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "", "Ljava/lang/Class;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "pluginClasses", "Ljava/util/List;", "Landroid/webkit/WebView;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper;", "universalCheckoutHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "isFirstLoad", "Z", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT, "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "getEnvironment", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "setEnvironment", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;)V", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "universalCheckoutDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "getUniversalCheckoutDataManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "setUniversalCheckoutDataManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "commerceHybridConfiguration", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "getCommerceHybridConfiguration", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "setCommerceHybridConfiguration", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "commerceHybridSecretConfig", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "getCommerceHybridSecretConfig", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "setCommerceHybridSecretConfig", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "globalResourceManager", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "getGlobalResourceManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "setGlobalResourceManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;)V", "isConfirmationLoaded", "isModalOpened", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAPHybridActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 APHybridActivity.kt\ncom/disney/wdpro/commerce_hybrid_ui/annual_passes/activities/APHybridActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,714:1\n1#2:715\n*E\n"})
public final class APHybridActivity extends com.disney.wdpro.support.activities.f implements WebAnalyticsPluginListener, SSOPlugin.RequestTokenForSSOListener, SSOPlugin.SSOTokenUpdateListener, APHybridWebViewLifecyclePluginListener, UniversalCheckoutHelper.UniversalCheckoutNotificationListener, PassSalesNavigationPlugin.PassSalesNavigationPluginListener, APHybridDownFragment.SalesDownActions, com.disney.wdpro.support.accessibility.a, SSOPlugin.GetOneIDAccessTokenForSSOListener {

    @NotNull
    public static final String BUNDLE_ENTRY_POINT_KEY = "entryPoint";

    @NotNull
    private static final String BUNDLE_URL = "url";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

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
    private boolean isFirstLoad = true;

    @Nullable
    private VistaRadialLoader loader;

    @Nullable
    private View loaderContainer;

    @Nullable
    private Context originalContext;

    @Nullable
    private List<Class<? extends Plugin>> pluginClasses;

    @Inject
    public ProfileConfiguration profileConfiguration;

    @Inject
    public ProfileManager profileManager;

    @Inject
    public RemoteConfiguration remoteConfiguration;

    @Nullable
    private SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener;

    @Inject
    public UniversalCheckoutDataManager universalCheckoutDataManager;

    @Nullable
    private UniversalCheckoutHelper universalCheckoutHelper;

    @Nullable
    private String url;

    @Nullable
    private WebView webView;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\u001c\u0010\u0007\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/annual_passes/activities/APHybridActivity$Companion;", "", "<init>", "()V", "BUNDLE_ENTRY_POINT_KEY", "", "BUNDLE_URL", "createIntent", "Landroid/content/Intent;", "currentActivity", "Landroid/app/Activity;", "entryPoint", APHybridActivity.BUNDLE_URL, "context", "Landroid/content/Context;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@Nullable Activity currentActivity, @Nullable String entryPoint, @Nullable String url) {
            Intent intent = new Intent(currentActivity, (Class<?>) APHybridActivity.class);
            intent.putExtra("entryPoint", entryPoint);
            intent.putExtra(APHybridActivity.BUNDLE_URL, url);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            return intent;
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@Nullable Context context, @Nullable String entryPoint) {
            Intent intent = new Intent(context, (Class<?>) APHybridActivity.class);
            intent.putExtra("entryPoint", entryPoint);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            return intent;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.commerce_hybrid_ui.annual_passes.activities.APHybridActivity$onCreate$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/disney/wdpro/commerce_hybrid_ui/annual_passes/activities/APHybridActivity$onCreate$1", "Landroidx/fragment/app/FragmentManager$m;", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroidx/fragment/app/Fragment;", "f", "Landroid/view/View;", "v", "Landroid/os/Bundle;", "savedInstanceState", "", "onFragmentViewCreated", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C00451 extends FragmentManager.m {
        C00451() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onFragmentViewCreated$lambda$0(APHybridActivity aPHybridActivity, Boolean bool) {
            HybridCoordinator hybridCoordinator = aPHybridActivity.coordinator;
            Intrinsics.checkNotNull(hybridCoordinator);
            hybridCoordinator.load(aPHybridActivity.entryPoint, (Map) null);
        }

        public void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            Intrinsics.checkNotNullParameter(v, "v");
            super.onFragmentViewCreated(fm, f, v, savedInstanceState);
            if (f instanceof HybridFragment) {
                APHybridActivity.this.webView = ((HybridFragment) f).getWebView();
                if (Intrinsics.areEqual(com.disney.wdpro.commerce_hybrid_ui.annual_passes.utils.HybridUtilities.ENTRY_POINT_AP_UPGRADES_UPLIFT, APHybridActivity.this.entryPoint)) {
                    if (APHybridActivity.this.isUserLoggedIn() && APHybridActivity.this.authenticationManager.getTrustLevel().isHigh()) {
                        APHybridActivity.this.fetchJwtToken();
                        return;
                    } else {
                        APHybridActivity.this.navigateToLogin();
                        return;
                    }
                }
                if (!APHybridActivity.this.isFirstLoad) {
                    HybridCoordinator hybridCoordinator = APHybridActivity.this.coordinator;
                    Intrinsics.checkNotNull(hybridCoordinator);
                    hybridCoordinator.load(APHybridActivity.this.entryPoint, (Map) null);
                    return;
                }
                APHybridActivity.this.isFirstLoad = false;
                if (b0.INSTANCE.a()) {
                    CookieManager cookieManager = CookieManager.getInstance();
                    final APHybridActivity aPHybridActivity = APHybridActivity.this;
                    cookieManager.removeAllCookies(new ValueCallback() { // from class: com.disney.wdpro.commerce_hybrid_ui.annual_passes.activities.f
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            APHybridActivity.C00451.onFragmentViewCreated$lambda$0(aPHybridActivity, (Boolean) obj);
                        }
                    });
                } else {
                    HybridCoordinator hybridCoordinator2 = APHybridActivity.this.coordinator;
                    Intrinsics.checkNotNull(hybridCoordinator2);
                    hybridCoordinator2.load(APHybridActivity.this.entryPoint, (Map) null);
                }
            }
        }
    }

    private final boolean canWebViewGoBack() {
        WebView webView = this.webView;
        return webView != null && webView.canGoBack();
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@Nullable Context context, @Nullable String str) {
        return INSTANCE.createIntent(context, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchJwtToken() {
        getUniversalCheckoutDataManager().setJwt(null);
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper != null) {
            universalCheckoutHelper.fetchJwtToken();
        }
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

    private final boolean isConfirmationLoaded() {
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        return universalCheckoutHelper != null && universalCheckoutHelper.getIsConfirmationLoaded();
    }

    private final boolean isModalOpened() {
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        return universalCheckoutHelper != null && universalCheckoutHelper.getIsModalOpened();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void navigateToLogin() {
        navigate(null, getProfileConfiguration().getProfileNavEntriesBuilderProvider().getNavigationEntryForSecondarySignIn(this).withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.commerce_hybrid_ui.annual_passes.activities.APHybridActivity.navigateToLogin.1
            public boolean onCancel() {
                APHybridActivity.this.onBackPressed();
                return false;
            }

            public boolean onError() {
                return false;
            }

            public boolean onSuccess() {
                return false;
            }
        }).build());
    }

    private final void onReadyForSSO() {
        if (!this.isFirstLoad) {
            com.disney.wdpro.commerce_hybrid_ui.annual_passes.utils.HybridUtilities.INSTANCE.setCookiesIfJWTNotNullAndNotifySuccess(getUniversalCheckoutDataManager().getJwt(), this.coordinator, this.config, getEnvironment(), this.entryPoint);
            return;
        }
        this.isFirstLoad = false;
        if (b0.INSTANCE.a()) {
            CookieManager.getInstance().removeAllCookies(new ValueCallback() { // from class: com.disney.wdpro.commerce_hybrid_ui.annual_passes.activities.e
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    APHybridActivity.onReadyForSSO$lambda$0(this.a, (Boolean) obj);
                }
            });
        } else {
            com.disney.wdpro.commerce_hybrid_ui.annual_passes.utils.HybridUtilities.INSTANCE.setCookiesIfJWTNotNullAndNotifySuccess(getUniversalCheckoutDataManager().getJwt(), this.coordinator, this.config, getEnvironment(), this.entryPoint);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReadyForSSO$lambda$0(APHybridActivity aPHybridActivity, Boolean bool) {
        com.disney.wdpro.commerce_hybrid_ui.annual_passes.utils.HybridUtilities.INSTANCE.setCookiesIfJWTNotNullAndNotifySuccess(aPHybridActivity.getUniversalCheckoutDataManager().getJwt(), aPHybridActivity.coordinator, aPHybridActivity.config, aPHybridActivity.getEnvironment(), aPHybridActivity.entryPoint);
    }

    private final void sendBackButtonEvent() {
        HybridCoordinator hybridCoordinator;
        HybridFragment hybridFragment;
        HybridCoordinator hybridCoordinator2 = this.coordinator;
        if (hybridCoordinator2 != null) {
            if ((hybridCoordinator2 != null ? hybridCoordinator2.getHybridFragment() : null) == null || (hybridCoordinator = this.coordinator) == null || (hybridFragment = hybridCoordinator.getHybridFragment()) == null) {
                return;
            }
            hybridFragment.sendBackButtonEvent();
        }
    }

    private final void setPluginListeners(HybridCoordinator coordinator) {
        Plugin plugin = coordinator != null ? coordinator.getPlugin("PassSalesNavigationPlugin") : null;
        PassSalesNavigationPlugin passSalesNavigationPlugin = plugin instanceof PassSalesNavigationPlugin ? (PassSalesNavigationPlugin) plugin : null;
        if (passSalesNavigationPlugin != null) {
            passSalesNavigationPlugin.setListener(this);
        }
        SSOPlugin sSOPlugin = coordinator != null ? coordinator.getSSOPlugin() : null;
        if (sSOPlugin != null) {
            HybridWebConfig hybridWebConfig = this.config;
            if ((hybridWebConfig != null ? hybridWebConfig.getEntryPoints() : null) != null) {
                HybridUtilities hybridUtilities = HybridUtilities.INSTANCE;
                String str = this.entryPoint;
                Intrinsics.checkNotNull(str);
                HybridWebConfig hybridWebConfig2 = this.config;
                List<EntryPointsConfig> entryPoints = hybridWebConfig2 != null ? hybridWebConfig2.getEntryPoints() : null;
                Intrinsics.checkNotNull(entryPoints);
                sSOPlugin.setEntryPointsConfig(hybridUtilities.findEntryPointsConfig(str, entryPoints));
            }
            sSOPlugin.setRequestTokenForSSOListener(this);
            sSOPlugin.addSSOTokenUpdateListener(this);
            sSOPlugin.setGetOneIdAccessTokenForSSOListener(this);
        }
        WebAnalyticsPlugin webAnalyticsPlugin = coordinator != null ? coordinator.getWebAnalyticsPlugin() : null;
        if (webAnalyticsPlugin != null) {
            webAnalyticsPlugin.setWebAnalyticsPluginListener(this);
        }
        WebViewLifecyclePlugin webViewLifecyclePlugin = coordinator != null ? coordinator.getWebViewLifecyclePlugin() : null;
        if (webViewLifecyclePlugin != null) {
            webViewLifecyclePlugin.setWebViewLifecyclePluginListener(this);
        }
    }

    private final boolean shouldShowDismissModal() {
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        return universalCheckoutHelper != null && universalCheckoutHelper.getShouldShowDismissModal();
    }

    private final void showErrorBannerMessage() {
        Banner.b bVar = new Banner.b(StringsKt.replace$default(getGlobalResourceManager().getHybridText(CouchbaseResourceConstants.HybridConstants.COMMON_ERROR_MESSAGE_WITH_PHONE_NUMBER), CommerceHybridConstants.HELP_DESK_NUMBER_KEY, getGlobalResourceManager().getHelpDeskNumber(CouchbaseResourceConstants.HelpDeskConstants.ANNUAL_PASSES), false, 4, (Object) null), APHybridActivity.class.getSimpleName(), this);
        bVar.g().w(Banner.a.MESSAGE);
        bVar.c(new p.d() { // from class: com.disney.wdpro.commerce_hybrid_ui.annual_passes.activities.APHybridActivity.showErrorBannerMessage.1
            public void onErrorBannerDismiss(String tag) {
                APHybridActivity.this.finish();
            }

            public void onErrorBannerRetry(String tag) {
            }
        });
        Banner.showBanner(bVar, getSupportFragmentManager(), APHybridActivity.class.getSimpleName());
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

    private final void webViewGoBack() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.goBack();
        }
    }

    public void announceScreenName(@Nullable String msg) {
        getStackComponent().getToolbar().announceTitleContentDescription();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void attachBaseContext(@Nullable Context base) {
        super/*com.disney.wdpro.commons.d*/.attachBaseContext(base);
        this.originalContext = base;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commerce_hybrid_ui.annual_passes.plugins.PassSalesNavigationPlugin.PassSalesNavigationPluginListener
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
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
        Intrinsics.throwUninitializedPropertyAccessException(UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT);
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

    @Override // com.disney.wdpro.commerce_hybrid_ui.annual_passes.fragments.APHybridDownFragment.SalesDownActions
    @Nullable
    public String getMobileWebTicketsUrlAP() {
        return getEnvironment().getApUpgradesUpliftListingPageUrl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void getOneIDAccessTokenForSSO(@NotNull SSOPlugin.GetOneIDAccessTokenReadyForSSOListener getOneIDAccessTokenReadyForSSOListener) {
        Intrinsics.checkNotNullParameter(getOneIDAccessTokenReadyForSSOListener, "getOneIDAccessTokenReadyForSSOListener");
        if (this.authenticationManager.isUserAuthenticated()) {
            getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO(this.authenticationManager.getAccessToken(), this.authenticationManager.getGuestData());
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commerce_hybrid_ui.annual_passes.fragments.APHybridDownFragment.SalesDownActions
    public void goToBrowserAP(@Nullable Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.addCategory("android.intent.category.BROWSABLE");
        if (intent.resolveActivity(getPackageManager()) != null) {
            try {
                startActivity(intent);
                Unit unit = Unit.INSTANCE;
            } catch (ActivityNotFoundException unused) {
            }
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.annual_passes.plugins.APHybridWebViewLifecyclePluginListener
    public void injectCustomHeadersIntoWebView(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, BUNDLE_URL);
        CustomHeaderInjectionHelper customHeaderInjectionHelper = CustomHeaderInjectionHelper.INSTANCE;
        customHeaderInjectionHelper.inject(getCommerceHybridSecretConfig().getCustomHeaderEnabled(), webView, customHeaderInjectionHelper.getHeaders(getCommerceHybridSecretConfig()), getEnvironment().getWebBaseUrl());
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper.UniversalCheckoutNotificationListener
    public void isModalOpen(boolean isOpen) {
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.annual_passes.plugins.PassSalesNavigationPlugin.PassSalesNavigationPluginListener
    public void navigateBack() {
        if (!canWebViewGoBack()) {
            super.onBackPressed();
            return;
        }
        WebView webView = this.webView;
        if (webView != null) {
            webView.goBack();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1) {
            getUniversalCheckoutDataManager().setReloadUC(true);
        }
    }

    public void onBackPressed() {
        if (isModalOpened()) {
            sendBackButtonEvent();
            return;
        }
        if (isConfirmationLoaded()) {
            UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
            if (universalCheckoutHelper != null) {
                universalCheckoutHelper.dismiss();
                return;
            }
            return;
        }
        if (shouldShowDismissModal()) {
            UniversalCheckoutHelper universalCheckoutHelper2 = this.universalCheckoutHelper;
            if (universalCheckoutHelper2 != null) {
                universalCheckoutHelper2.sendMessageToShowDismissModal();
                return;
            }
            return;
        }
        if (canWebViewGoBack()) {
            webViewGoBack();
        } else {
            super.onBackPressed();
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
        Map map;
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((CommerceHybridComponentProvider) application).getCommerceHybridComponent().inject(this);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.entryPoint = extras.getString("entryPoint");
            this.url = extras.getString(BUNDLE_URL);
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ap_activity_hybrid);
        this.loaderContainer = findViewById(R.id.commerce_hybrid_loader_container);
        this.loader = findViewById(R.id.commerce_hybrid_loader);
        String hybridText = getGlobalResourceManager().getHybridText(CouchbaseResourceConstants.HybridConstants.LOADING);
        g gVar = new g("genie_loader.json", new i(hybridText, hybridText, Integer.valueOf(getResources().getColor(R.color.black, getTheme()))), h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, new Function0() { // from class: com.disney.wdpro.commerce_hybrid_ui.annual_passes.activities.c
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, new Function0() { // from class: com.disney.wdpro.commerce_hybrid_ui.annual_passes.activities.d
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
        String simpleName = APHybridActivity.class.getSimpleName();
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
        if (Intrinsics.areEqual(com.disney.wdpro.commerce_hybrid_ui.annual_passes.utils.HybridUtilities.ENTRY_POINT_AP_UPGRADES_UPLIFT, this.entryPoint) && !getAppVersionUtils().b(RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "minAppVersionForAnnualPassUpgradesAndroid"), false)) {
            hideLoader();
            this.navigator.v(APHybridDownFragment.INSTANCE.newInstance()).o(R.id.hybridfragment).withAnimations(new com.disney.wdpro.support.anim.g()).m().navigate();
            return;
        }
        getStackComponent().hideHeaderNoAnimation();
        ArrayList arrayList = new ArrayList();
        this.pluginClasses = arrayList;
        Intrinsics.checkNotNull(arrayList);
        arrayList.add(PassSalesNavigationPlugin.class);
        List<Class<? extends Plugin>> list = this.pluginClasses;
        Intrinsics.checkNotNull(list);
        list.add(WebAnalyticsPlugin.class);
        List<Class<? extends Plugin>> list2 = this.pluginClasses;
        Intrinsics.checkNotNull(list2);
        list2.add(CookiePlugin.class);
        if (Intrinsics.areEqual(com.disney.wdpro.commerce_hybrid_ui.annual_passes.utils.HybridUtilities.ENTRY_POINT_AP_UPGRADES_UPLIFT, this.entryPoint)) {
            if (b0.INSTANCE.a()) {
                com.disney.wdpro.commerce_hybrid_ui.annual_passes.utils.HybridUtilities hybridUtilities = com.disney.wdpro.commerce_hybrid_ui.annual_passes.utils.HybridUtilities.INSTANCE;
                CookieManager cookieManager = CookieManager.getInstance();
                Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
                hybridUtilities.clearCookies(cookieManager);
            }
            CommerceHybridEnvironment environment = getEnvironment();
            com.disney.wdpro.aligator.c cVar2 = this.navigator;
            Intrinsics.checkNotNullExpressionValue(cVar2, "navigator");
            k kVar = this.analyticsHelper;
            Intrinsics.checkNotNullExpressionValue(kVar, "analyticsHelper");
            AuthenticationManager authenticationManager = this.authenticationManager;
            Intrinsics.checkNotNullExpressionValue(authenticationManager, "authenticationManager");
            this.universalCheckoutHelper = new UniversalCheckoutHelper(this, environment, cVar2, kVar, authenticationManager, getAppVersionUtils().b(RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "minAppVersionForUnifiedCheckoutAndroid"), false), getProfileManager(), getUniversalCheckoutDataManager(), getCommerceHybridConfiguration(), getRemoteConfiguration(), getAppVersionUtils(), getCommerceHybridSecretConfig(), getGlobalResourceManager(), null, 8192, null);
            com.disney.wdpro.commerce_hybrid_ui.annual_passes.utils.HybridUtilities hybridUtilities2 = com.disney.wdpro.commerce_hybrid_ui.annual_passes.utils.HybridUtilities.INSTANCE;
            List<PluginConfig> listCreatePluginConfigForAPUplift = hybridUtilities2.createPluginConfigForAPUplift(getEnvironment());
            UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
            Intrinsics.checkNotNull(universalCheckoutHelper);
            universalCheckoutHelper.addPluginConfigs(listCreatePluginConfigForAPUplift);
            UniversalCheckoutHelper universalCheckoutHelper2 = this.universalCheckoutHelper;
            Intrinsics.checkNotNull(universalCheckoutHelper2);
            universalCheckoutHelper2.setUniversalCheckoutNotificationListener(this);
            this.config = hybridUtilities2.createHybridWebConfig(this.entryPoint, getEnvironment().getApUpgradesUpliftListingPageUrl(), listCreatePluginConfigForAPUplift);
            UniversalCheckoutHelper universalCheckoutHelper3 = this.universalCheckoutHelper;
            Intrinsics.checkNotNull(universalCheckoutHelper3);
            universalCheckoutHelper3.addPluginClasses(this.pluginClasses);
            map = null;
            HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(this, this.config, this.pluginClasses, (List) null, CustomHeaderInjectionHelper.INSTANCE.getHeaders(getCommerceHybridSecretConfig()));
            this.coordinator = hybridCoordinatorMakeCoordinator;
            setPluginListeners(hybridCoordinatorMakeCoordinator);
            UniversalCheckoutHelper universalCheckoutHelper4 = this.universalCheckoutHelper;
            Intrinsics.checkNotNull(universalCheckoutHelper4);
            universalCheckoutHelper4.setPluginListeners(this.coordinator, this.config, this.entryPoint, getRemoteConfiguration());
            HybridCoordinator hybridCoordinator = this.coordinator;
            Intrinsics.checkNotNull(hybridCoordinator);
            PrintPlugin plugin = hybridCoordinator.getPlugin("PrintPlugin");
            if (plugin != null) {
                plugin.setPrintContext(this.originalContext);
            }
        } else {
            map = null;
            com.disney.wdpro.commerce_hybrid_ui.annual_passes.utils.HybridUtilities hybridUtilities3 = com.disney.wdpro.commerce_hybrid_ui.annual_passes.utils.HybridUtilities.INSTANCE;
            HybridWebConfig hybridWebConfigCreateHybridWebConfig = hybridUtilities3.createHybridWebConfig(this.entryPoint, this.url, hybridUtilities3.createPluginConfig());
            this.config = hybridWebConfigCreateHybridWebConfig;
            HybridCoordinator hybridCoordinatorMakeCoordinator2 = HybridFactory.makeCoordinator(this, hybridWebConfigCreateHybridWebConfig, this.pluginClasses, (List) null, CustomHeaderInjectionHelper.INSTANCE.getHeaders(getCommerceHybridSecretConfig()));
            this.coordinator = hybridCoordinatorMakeCoordinator2;
            setPluginListeners(hybridCoordinatorMakeCoordinator2);
        }
        com.disney.wdpro.aligator.c cVar3 = this.navigator;
        HybridCoordinator hybridCoordinator2 = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator2);
        cVar3.v(hybridCoordinator2.getHybridFragment()).o(R.id.hybridfragment).m().navigate();
        getSupportFragmentManager().u1(new C00451(), false);
        if (b0.INSTANCE.a()) {
            return;
        }
        HybridCoordinator hybridCoordinator3 = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator3);
        hybridCoordinator3.load(this.entryPoint, map);
    }

    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        if (b0.INSTANCE.a()) {
            com.disney.wdpro.commerce_hybrid_ui.annual_passes.utils.HybridUtilities hybridUtilities = com.disney.wdpro.commerce_hybrid_ui.annual_passes.utils.HybridUtilities.INSTANCE;
            CookieManager cookieManager = CookieManager.getInstance();
            Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
            hybridUtilities.clearCookies(cookieManager);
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
        com.disney.wdpro.support.util.b0 b0VarA = com.disney.wdpro.support.util.b0.Companion.a(strA);
        b0VarA.h0(new com.disney.wdpro.support.util.b0.a() { // from class: com.disney.wdpro.commerce_hybrid_ui.annual_passes.activities.APHybridActivity.onDisabled.1
            public void onCloseDialog() {
                APHybridActivity.this.finish();
            }
        });
        b0VarA.show(getSupportFragmentManager(), (String) null);
    }

    public void onError(@NotNull WebView webView, int i, int i1, @NotNull String s, @NotNull String s1) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(s1, "s1");
        hideLoader();
    }

    @Subscribe
    public final void onFetchJwtToken(@Nullable UniversalCheckoutDataManager.JwtTokenResponseEvent event) {
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper != null) {
            universalCheckoutHelper.initPopUpBridgeForPayPal();
        }
        onReadyForSSO();
    }

    public void onFinish(@NotNull WebView webView, @NotNull String s) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(s, "s");
        hideLoader();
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

    /* JADX WARN: Multi-variable type inference failed */
    public void onReceivedTrackActionData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String trackActionTitle, @Nullable Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (contextDataMap == null || trackActionTitle == null || trackActionTitle.length() == 0) {
            return;
        }
        for (Map.Entry<String, Object> entry : contextDataMap.entrySet()) {
            entry.setValue(entry.getValue().toString());
        }
        this.analyticsHelper.b(trackActionTitle, contextDataMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onReceivedTrackStateData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String trackStateTitle, @Nullable Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (contextDataMap == null || trackStateTitle == null || trackStateTitle.length() == 0) {
            return;
        }
        for (Map.Entry<String, Object> entry : contextDataMap.entrySet()) {
            entry.setValue(entry.getValue().toString());
        }
        this.analyticsHelper.d(trackStateTitle, Reflection.getOrCreateKotlinClass(APHybridActivity.class).getSimpleName(), contextDataMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper != null) {
            universalCheckoutHelper.updateScreenFlag();
        }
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
        hideLoader();
    }

    public void onTokenUpdateReady(@NotNull SSOPlugin ssoPlugin, @NotNull EntryPointsConfig entryPointsConfig) {
        Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
        Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
        entryPointsConfig.getStartUrl();
    }

    public void onTokenUpdateSuccess(@NotNull SSOPlugin ssoPlugin, @NotNull EntryPointsConfig entryPointsConfig) {
        Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
        Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
        entryPointsConfig.getStartUrl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void requestTokenForSSO(@Nullable SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener) {
        this.requestTokenReadyForSSOListener = requestTokenReadyForSSOListener;
        if (isUserLoggedIn() && this.authenticationManager.getTrustLevel().isHigh()) {
            com.disney.wdpro.commerce_hybrid_ui.annual_passes.utils.HybridUtilities.INSTANCE.runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.annual_passes.activities.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.fetchJwtToken();
                }
            });
        } else {
            com.disney.wdpro.commerce_hybrid_ui.annual_passes.utils.HybridUtilities.INSTANCE.runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.annual_passes.activities.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.navigateToLogin();
                }
            });
        }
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

    public final void setRemoteConfiguration(@NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<set-?>");
        this.remoteConfiguration = remoteConfiguration;
    }

    public void setScreenTitleContentDescription(@Nullable String title) {
        getStackComponent().setTitleAndContentDescription(title, title);
    }

    public void setScreenTitleContentDescriptionWithoutHeading(@Nullable String title) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commerce_hybrid_ui.annual_passes.fragments.APHybridDownFragment.SalesDownActions
    public void setTitle(@NotNull CharSequence title, @Nullable View fragmentView) {
        Intrinsics.checkNotNullParameter(title, CheckoutCouchbaseConstants.TITLE);
        setScreenTitleContentDescription(title.toString());
        announceScreenName(title.toString());
        getWindow().getDecorView().sendAccessibilityEvent(32);
    }

    public final void setUniversalCheckoutDataManager(@NotNull UniversalCheckoutDataManager universalCheckoutDataManager) {
        Intrinsics.checkNotNullParameter(universalCheckoutDataManager, "<set-?>");
        this.universalCheckoutDataManager = universalCheckoutDataManager;
    }
}
