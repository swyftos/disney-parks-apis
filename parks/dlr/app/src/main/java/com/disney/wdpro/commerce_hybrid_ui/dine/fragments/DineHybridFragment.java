package com.disney.wdpro.commerce_hybrid_ui.dine.fragments;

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
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.r;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.disney.wdpro.commerce_hybrid_ui.R;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.common.utils.CustomHeaderInjectionHelper;
import com.disney.wdpro.commerce_hybrid_ui.dine.activities.DineHybridActivity;
import com.disney.wdpro.commerce_hybrid_ui.dine.config.DineHybridConstants;
import com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridPlugin;
import com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridWebViewLifecyclePlugin;
import com.disney.wdpro.commerce_hybrid_ui.dine.utils.DineHybridErrorBannerHelper;
import com.disney.wdpro.commerce_hybrid_ui.dine.utils.HybridUtilities;
import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.config.EnchantingExtrasConstants;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.UniversalCheckoutHelper;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.commons.utils.b0;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.profile_ui.identity.model.IdentityGuest;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.AgeBand;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.i;
import com.disney.wdpro.support.util.a0;
import com.squareup.otto.Subscribe;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.geolocation.GeoLocationPermissionPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.geolocation.GeoLocationPermissionPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.print.PrintPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.io.UnsupportedEncodingException;
import java.net.HttpCookie;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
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
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000Ô\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0006*\u0002á\u0001\u0018\u0000 ä\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0004ä\u0001å\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\tJ\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\tJ\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\tJ-\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010\tJ\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u0018¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u00020\n2\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\nH\u0016¢\u0006\u0004\b6\u0010\tJ\r\u00107\u001a\u00020\u0018¢\u0006\u0004\b7\u0010\u001aJ\r\u00108\u001a\u00020\n¢\u0006\u0004\b8\u0010\tJ\u000f\u00109\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\nH\u0016¢\u0006\u0004\b;\u0010\tJ\u000f\u0010<\u001a\u00020\nH\u0016¢\u0006\u0004\b<\u0010\tJ\u001f\u0010?\u001a\u00020\n2\u0006\u0010=\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\u0011H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\n2\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\nH\u0016¢\u0006\u0004\bE\u0010\tJ\u000f\u0010F\u001a\u00020\nH\u0016¢\u0006\u0004\bF\u0010\tJ\u000f\u0010G\u001a\u00020\nH\u0016¢\u0006\u0004\bG\u0010\tJ\u000f\u0010H\u001a\u00020\nH\u0016¢\u0006\u0004\bH\u0010\tJ\u000f\u0010I\u001a\u00020\nH\u0016¢\u0006\u0004\bI\u0010\tJ\u000f\u0010J\u001a\u00020\nH\u0016¢\u0006\u0004\bJ\u0010\tJ\u000f\u0010K\u001a\u00020\nH\u0016¢\u0006\u0004\bK\u0010\tJ\u000f\u0010L\u001a\u00020\nH\u0016¢\u0006\u0004\bL\u0010\tJ\u0017\u0010N\u001a\u00020\n2\u0006\u0010M\u001a\u00020\u0011H\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\nH\u0016¢\u0006\u0004\bP\u0010\tJ\u001f\u0010S\u001a\u00020\n2\u0006\u0010R\u001a\u00020Q2\u0006\u0010M\u001a\u00020\u0011H\u0016¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0011H\u0016¢\u0006\u0004\bU\u0010:J7\u0010[\u001a\u00020\n2\u0006\u0010W\u001a\u00020V2\b\u0010X\u001a\u0004\u0018\u00010\u00112\u0014\u0010Z\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020Y\u0018\u00010\u0010H\u0016¢\u0006\u0004\b[\u0010\\J7\u0010^\u001a\u00020\n2\u0006\u0010W\u001a\u00020V2\b\u0010]\u001a\u0004\u0018\u00010\u00112\u0014\u0010Z\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020Y\u0018\u00010\u0010H\u0016¢\u0006\u0004\b^\u0010\\J\r\u0010_\u001a\u00020\n¢\u0006\u0004\b_\u0010\tJ\u0017\u0010a\u001a\u00020\n2\u0006\u0010,\u001a\u00020`H\u0007¢\u0006\u0004\ba\u0010bJ\r\u0010c\u001a\u00020\u0018¢\u0006\u0004\bc\u0010\u001aJ\r\u0010d\u001a\u00020\u0018¢\u0006\u0004\bd\u0010\u001aJ\r\u0010e\u001a\u00020\n¢\u0006\u0004\be\u0010\tJ\u0017\u0010h\u001a\u00020\n2\u0006\u0010g\u001a\u00020fH\u0016¢\u0006\u0004\bh\u0010iJ#\u0010m\u001a\u00020\n2\b\u0010j\u001a\u0004\u0018\u00010\u00112\b\u0010l\u001a\u0004\u0018\u00010kH\u0016¢\u0006\u0004\bm\u0010nR\u0018\u0010=\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010oR\u0018\u0010p\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010oR\u0018\u0010q\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010oR\u0018\u0010r\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010oR\u0018\u0010t\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010vR\"\u0010x\u001a\u00020w8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R'\u0010\u007f\u001a\u00020~8\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R*\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R*\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R*\u0010\u0094\u0001\u001a\u00030\u0093\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R*\u0010\u009b\u0001\u001a\u00030\u009a\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R*\u0010¢\u0001\u001a\u00030¡\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R*\u0010©\u0001\u001a\u00030¨\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R*\u0010°\u0001\u001a\u00030¯\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b°\u0001\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R\u001a\u0010·\u0001\u001a\u00030¶\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R&\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086.¢\u0006\u0016\n\u0005\b\r\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001\"\u0005\b¼\u0001\u0010\u000fR*\u0010¾\u0001\u001a\u00030½\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b¾\u0001\u0010¿\u0001\u001a\u0006\bÀ\u0001\u0010Á\u0001\"\u0006\bÂ\u0001\u0010Ã\u0001RG\u0010È\u0001\u001a0\u0012\u0012\u0012\u0010\u0012\t\b\u0001\u0012\u0005\u0018\u00010Æ\u0001\u0018\u00010Å\u00010Ä\u0001j\u0017\u0012\u0012\u0012\u0010\u0012\t\b\u0001\u0012\u0005\u0018\u00010Æ\u0001\u0018\u00010Å\u0001`Ç\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R#\u0010Ì\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ë\u00010Ê\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u0019\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bR\u0010Î\u0001R\u001a\u0010Ð\u0001\u001a\u00030Ï\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u001b\u0010Ò\u0001\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u001c\u0010Õ\u0001\u001a\u0005\u0018\u00010Ô\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u0018\u0010×\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b×\u0001\u0010oR\u0019\u0010Ø\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001R\u001b\u0010Ú\u0001\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R\u001a\u0010Ü\u0001\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÜ\u0001\u0010oR'\u0010ß\u0001\u001a\u0012\u0012\r\u0012\u000b Þ\u0001*\u0004\u0018\u00010\u00110\u00110Ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bß\u0001\u0010à\u0001R\u0018\u0010â\u0001\u001a\u00030á\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001¨\u0006æ\u0001"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/fragments/DineHybridFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenForSSOListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/plugins/DineHybridPlugin$DineHybridPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/plugins/DineHybridWebViewLifecyclePlugin$DineHybridWebViewLifecyclePluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenForSSOListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/geolocation/GeoLocationPermissionPluginListener;", "<init>", "()V", "", "initHybridWeb", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "setPluginListeners", "(Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;)V", "", "", "getHeaders", "()Ljava/util/Map;", "", "Ljava/net/HttpCookie;", "getCookies", "()Ljava/util/List;", "", "isUserLoggedIn", "()Z", "fetchJwtToken", "requestTokenOrLogin", "onReadyForSSO", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "onActivityCreated", "onPause", "Lcom/disney/wdpro/commons/monitor/v$c;", "event", "onNetworkReachabilityEvent", "(Lcom/disney/wdpro/commons/monitor/v$c;)V", "isLoggedIn", "onLoginEvent", "(Z)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "requestTokenReadyForSSOListener", "requestTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;)V", "navigateBack", "canWebViewGoBack", "webViewGoBack", "getWebViewUrl", "()Ljava/lang/String;", "dismiss", "navigateToLogin", "facilityId", "entityType", "navigateFinderDetail", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onDetach", "onResume", "onDestroy", "onStartLoadingScreen", "onFinishLoadingScreen", "onDisabledWebView", "onTimeoutCalled", "onErrorCalled", "url", "onUkOrEuSiteDetected", "(Ljava/lang/String;)V", "onReady", "Landroid/webkit/WebView;", "webView", "injectCustomHeadersIntoWebView", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "getAnalyticsPageName", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "trackStateTitle", "", "contextDataMap", "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "trackActionTitle", "onReceivedTrackActionData", "checkIfNeedsToDismiss", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager$JwtTokenResponseEvent;", "onFetchJwtToken", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager$JwtTokenResponseEvent;)V", "isConfirmationLoaded", "isModalOpened", "sendBackButtonEvent", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;", "getOneIDAccessTokenReadyForSSOListener", "getOneIDAccessTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;)V", "origin", "Landroid/webkit/GeolocationPermissions$Callback;", "callback", "onGeolocationPermissionsShowPrompt", "(Ljava/lang/String;Landroid/webkit/GeolocationPermissions$Callback;)V", "Ljava/lang/String;", "partySize", DineHybridActivity.BUNDLE_DATE, "confirmationNumber", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/fragments/DineHybridFragment$OnDineHybridFragmentListener;", "listener", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/fragments/DineHybridFragment$OnDineHybridFragmentListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "environment", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "getEnvironment", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;", "setEnvironment", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridEnvironment;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "commerceHybridConfiguration", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "getCommerceHybridConfiguration", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;", "setCommerceHybridConfiguration", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridConfiguration;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "universalCheckoutDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "getUniversalCheckoutDataManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "setUniversalCheckoutDataManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;)V", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/commons/monitor/v;", "getReachabilityMonitor", "()Lcom/disney/wdpro/commons/monitor/v;", "setReachabilityMonitor", "(Lcom/disney/wdpro/commons/monitor/v;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "commerceHybridSecretConfig", "Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "getCommerceHybridSecretConfig", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;", "setCommerceHybridSecretConfig", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/config/CommerceHybridSecretConfig;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "globalResourceManager", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "getGlobalResourceManager", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "setGlobalResourceManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper;", "universalCheckoutHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/UniversalCheckoutHelper;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "getCoordinator", "()Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "setCoordinator", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", EnchantingExtrasConstants.CONFIG_DETAIL_FLOW, "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "getConfig", "()Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "setConfig", "(Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;)V", "Ljava/util/ArrayList;", "Ljava/lang/Class;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lkotlin/collections/ArrayList;", "pluginClasses", "Ljava/util/ArrayList;", "", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "plugins", "Ljava/util/List;", "Landroid/webkit/WebView;", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/utils/DineHybridErrorBannerHelper;", "dineHybridErrorBannerHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/utils/DineHybridErrorBannerHelper;", "loaderContainer", "Landroid/view/View;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "entryPointId", "isFirstLoad", "Z", "geoLocationCallback", "Landroid/webkit/GeolocationPermissions$Callback;", "geoLocationRequestOrigin", "Lg/c;", "kotlin.jvm.PlatformType", "requestPermissionLauncher", "Lg/c;", "com/disney/wdpro/commerce_hybrid_ui/dine/fragments/DineHybridFragment$ssoTokenUpdateListener$1", "ssoTokenUpdateListener", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/fragments/DineHybridFragment$ssoTokenUpdateListener$1;", "Companion", "OnDineHybridFragmentListener", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDineHybridFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineHybridFragment.kt\ncom/disney/wdpro/commerce_hybrid_ui/dine/fragments/DineHybridFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,762:1\n1#2:763\n29#3:764\n*S KotlinDebug\n*F\n+ 1 DineHybridFragment.kt\ncom/disney/wdpro/commerce_hybrid_ui/dine/fragments/DineHybridFragment\n*L\n579#1:764\n*E\n"})
public final class DineHybridFragment extends com.disney.wdpro.commons.f implements SSOPlugin.RequestTokenForSSOListener, DineHybridPlugin.DineHybridPluginListener, WebAnalyticsPluginListener, DineHybridWebViewLifecyclePlugin.DineHybridWebViewLifecyclePluginListener, SSOPlugin.GetOneIDAccessTokenForSSOListener, GeoLocationPermissionPluginListener {

    @NotNull
    private static final String ARG_CONFIRMATION_NUMBER = "ARG_CONFIRMATION_NUMBER";

    @NotNull
    private static final String ARG_DATE = "ARG_DATE";

    @NotNull
    private static final String ARG_FACILITY_ID = "ARG_FACILITY_ID";

    @NotNull
    private static final String ARG_PARTY_SIZE = "ARG_PARTY_SIZE";

    @NotNull
    private static final String CLIENT_CONVERSATION_ID_COOKIE = "clientConvId";

    @NotNull
    private static final String DEFAULT_PARTY_SIZE = "1";

    @NotNull
    private static final String X_DISNEY_INTERNAL_CLIENT_CONV_ID = "X-Disney-Internal-Client-Conv-Id";

    @Inject
    public com.disney.wdpro.commons.utils.a appVersionUtils;

    @Inject
    public CommerceHybridConfiguration commerceHybridConfiguration;

    @Inject
    public CommerceHybridSecretConfig commerceHybridSecretConfig;
    public HybridWebConfig config;

    @Nullable
    private String confirmationNumber;
    public HybridCoordinator coordinator;

    @Nullable
    private String date;
    private DineHybridErrorBannerHelper dineHybridErrorBannerHelper;
    private String entryPointId;

    @Inject
    public CommerceHybridEnvironment environment;

    @Nullable
    private String facilityId;

    @Nullable
    private GeolocationPermissions.Callback geoLocationCallback;

    @Nullable
    private String geoLocationRequestOrigin;

    @Inject
    public GlobalResourceManager globalResourceManager;
    private boolean isFirstLoad = true;

    @Nullable
    private OnDineHybridFragmentListener listener;

    @Nullable
    private VistaRadialLoader loader;

    @Nullable
    private View loaderContainer;

    @Nullable
    private String partySize;
    private ArrayList<Class<? extends Plugin>> pluginClasses;
    private List<? extends PluginConfig> plugins;

    @Inject
    public ProfileManager profileManager;

    @Inject
    public v reachabilityMonitor;

    @Inject
    public RemoteConfiguration remoteConfiguration;

    @NotNull
    private final g.c<String> requestPermissionLauncher;

    @Nullable
    private SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener;

    @NotNull
    private final DineHybridFragment$ssoTokenUpdateListener$1 ssoTokenUpdateListener;

    @Inject
    public UniversalCheckoutDataManager universalCheckoutDataManager;
    private UniversalCheckoutHelper universalCheckoutHelper;

    @Nullable
    private WebView webView;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = DineHybridFragment.class.getSimpleName();

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0007R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/fragments/DineHybridFragment$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", DineHybridFragment.ARG_FACILITY_ID, DineHybridFragment.ARG_PARTY_SIZE, DineHybridFragment.ARG_DATE, DineHybridFragment.ARG_CONFIRMATION_NUMBER, "DEFAULT_PARTY_SIZE", "X_DISNEY_INTERNAL_CLIENT_CONV_ID", "CLIENT_CONVERSATION_ID_COOKIE", "newInstance", "Lcom/disney/wdpro/commerce_hybrid_ui/dine/fragments/DineHybridFragment;", "facilityId", "partySize", DineHybridActivity.BUNDLE_DATE, "confirmationNumber", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final DineHybridFragment newInstance(@Nullable String facilityId, @Nullable String partySize, @Nullable String date, @Nullable String confirmationNumber) {
            DineHybridFragment dineHybridFragment = new DineHybridFragment();
            Bundle bundle = new Bundle();
            bundle.putString(DineHybridFragment.ARG_FACILITY_ID, facilityId);
            bundle.putString(DineHybridFragment.ARG_PARTY_SIZE, partySize);
            bundle.putString(DineHybridFragment.ARG_DATE, date);
            bundle.putString(DineHybridFragment.ARG_CONFIRMATION_NUMBER, confirmationNumber);
            dineHybridFragment.setArguments(bundle);
            return dineHybridFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/fragments/DineHybridFragment$OnDineHybridFragmentListener;", "", "onDismissPressed", "", "onBackNavigation", "onLoginPressed", "navigateToFinderDetail", "park", "", "facilityId", "entityType", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnDineHybridFragmentListener {
        void navigateToFinderDetail(@NotNull String park, @NotNull String facilityId, @NotNull String entityType);

        void onBackNavigation();

        void onDismissPressed();

        void onLoginPressed();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.disney.wdpro.commerce_hybrid_ui.dine.fragments.DineHybridFragment$ssoTokenUpdateListener$1] */
    public DineHybridFragment() {
        g.c<String> cVarRegisterForActivityResult = registerForActivityResult(new h.h(), new g.a() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.fragments.c
            public final void a(Object obj) {
                DineHybridFragment.requestPermissionLauncher$lambda$0(this.a, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.requestPermissionLauncher = cVarRegisterForActivityResult;
        this.ssoTokenUpdateListener = new SSOPlugin.SSOTokenUpdateListener() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.fragments.DineHybridFragment$ssoTokenUpdateListener$1
            public void onTokenUpdateFailure(SSOPlugin ssoPlugin, String error) {
                Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
                Intrinsics.checkNotNullParameter(error, "error");
                RAHybridLog.e(DineHybridFragment.TAG, "onTokenUpdateFailure(): " + error);
            }

            public void onTokenUpdateReady(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
                Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
                Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
                RAHybridLog.d(DineHybridFragment.TAG, "onTokenUpdateReady() startUrl : " + entryPointsConfig.getStartUrl());
                RAHybridLog.d(DineHybridFragment.TAG, "Called when url redirects to /login/?returnUrl=");
            }

            public void onTokenUpdateSuccess(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
                Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
                Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
                RAHybridLog.d(DineHybridFragment.TAG, "onTokenUpdateSuccess(): Successfully fetched token and request to load : " + entryPointsConfig.getStartUrl());
            }
        };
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

    private final List<HttpCookie> getCookies() {
        ArrayList arrayList = new ArrayList();
        String conversationId = getCommerceHybridConfiguration().getConversationId();
        if (conversationId != null) {
            arrayList.add(new HttpCookie(CLIENT_CONVERSATION_ID_COOKIE, conversationId));
        }
        return arrayList;
    }

    private final Map<String, String> getHeaders() {
        Map<String, String> headers = CustomHeaderInjectionHelper.INSTANCE.getHeaders(getCommerceHybridSecretConfig());
        String conversationId = getCommerceHybridConfiguration().getConversationId();
        if (conversationId != null) {
            headers.put(X_DISNEY_INTERNAL_CLIENT_CONV_ID, conversationId);
        }
        return headers;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x013f A[PHI: r7
  0x013f: PHI (r7v20 java.lang.String) = (r7v19 java.lang.String), (r7v19 java.lang.String), (r7v21 java.lang.String), (r7v21 java.lang.String) binds: [B:24:0x00fc, B:26:0x0102, B:29:0x011e, B:31:0x0124] A[DONT_GENERATE, DONT_INLINE]] */
    private final void initHybridWeb() throws UnsupportedEncodingException {
        String dineHybridUrl;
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
        this.universalCheckoutHelper = new UniversalCheckoutHelper(rVarRequireActivity, environment, cVar, kVar, fVar, getAppVersionUtils().b(RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "minAppVersionForUnifiedCheckoutAndroid"), false), getProfileManager(), getUniversalCheckoutDataManager(), getCommerceHybridConfiguration(), getRemoteConfiguration(), getAppVersionUtils(), getCommerceHybridSecretConfig(), getGlobalResourceManager(), null, 8192, null);
        HybridUtilities hybridUtilities2 = HybridUtilities.INSTANCE;
        this.plugins = hybridUtilities2.createPluginConfig(getEnvironment());
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        String str = null;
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
        String str2 = this.confirmationNumber;
        if (str2 == null || str2.length() == 0) {
            dineHybridUrl = getEnvironment().getDineHybridUrl();
        } else {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            dineHybridUrl = String.format(getEnvironment().getDineModsHybridUrl(), Arrays.copyOf(new Object[]{this.confirmationNumber}, 1));
            Intrinsics.checkNotNullExpressionValue(dineHybridUrl, "format(...)");
        }
        String str3 = this.facilityId;
        if (str3 != null && str3.length() != 0) {
            String str4 = this.facilityId;
            Intrinsics.checkNotNull(str4);
            String str5 = dineHybridUrl + URLEncoder.encode(str4, CheckoutConstants.UTF_8) + CommerceHybridConstants.TRAILING_SLASH;
            String str6 = this.partySize;
            if (str6 == null || str6.length() == 0) {
                dineHybridUrl = str5;
            } else {
                String str7 = this.partySize;
                Intrinsics.checkNotNull(str7);
                str5 = str5 + str7 + CommerceHybridConstants.TRAILING_SLASH;
                String str8 = this.date;
                if (str8 == null || str8.length() == 0) {
                    dineHybridUrl = str5;
                } else {
                    String str9 = this.date;
                    Intrinsics.checkNotNull(str9);
                    dineHybridUrl = str5 + str9 + CommerceHybridConstants.TRAILING_SLASH;
                }
            }
        }
        CommerceHybridEnvironment environment2 = getEnvironment();
        String str10 = this.entryPointId;
        if (str10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entryPointId");
            str10 = null;
        }
        List<? extends PluginConfig> list2 = this.plugins;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("plugins");
            list2 = null;
        }
        setConfig(hybridUtilities2.createHybridWebConfig(environment2, str10, dineHybridUrl, list2));
        ArrayList<Class<? extends Plugin>> arrayList = new ArrayList<>();
        this.pluginClasses = arrayList;
        arrayList.add(DineHybridPlugin.class);
        ArrayList<Class<? extends Plugin>> arrayList2 = this.pluginClasses;
        if (arrayList2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pluginClasses");
            arrayList2 = null;
        }
        arrayList2.add(SSOPlugin.class);
        ArrayList<Class<? extends Plugin>> arrayList3 = this.pluginClasses;
        if (arrayList3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pluginClasses");
            arrayList3 = null;
        }
        arrayList3.add(WebAnalyticsPlugin.class);
        ArrayList<Class<? extends Plugin>> arrayList4 = this.pluginClasses;
        if (arrayList4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pluginClasses");
            arrayList4 = null;
        }
        arrayList4.add(DineHybridWebViewLifecyclePlugin.class);
        UniversalCheckoutHelper universalCheckoutHelper2 = this.universalCheckoutHelper;
        if (universalCheckoutHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper2 = null;
        }
        ArrayList<Class<? extends Plugin>> arrayList5 = this.pluginClasses;
        if (arrayList5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pluginClasses");
            arrayList5 = null;
        }
        universalCheckoutHelper2.addPluginClasses(arrayList5);
        r activity = getActivity();
        HybridWebConfig config = getConfig();
        ArrayList<Class<? extends Plugin>> arrayList6 = this.pluginClasses;
        if (arrayList6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pluginClasses");
            arrayList6 = null;
        }
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(activity, config, arrayList6, getCookies(), getHeaders());
        Intrinsics.checkNotNullExpressionValue(hybridCoordinatorMakeCoordinator, "makeCoordinator(...)");
        setCoordinator(hybridCoordinatorMakeCoordinator);
        setPluginListeners(getCoordinator());
        UniversalCheckoutHelper universalCheckoutHelper3 = this.universalCheckoutHelper;
        if (universalCheckoutHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper3 = null;
        }
        HybridCoordinator coordinator = getCoordinator();
        HybridWebConfig config2 = getConfig();
        String str11 = this.entryPointId;
        if (str11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entryPointId");
            str11 = null;
        }
        universalCheckoutHelper3.setPluginListeners(coordinator, config2, str11, getRemoteConfiguration());
        PrintPlugin plugin = getCoordinator().getPlugin("PrintPlugin");
        PrintPlugin printPlugin = plugin instanceof PrintPlugin ? plugin : null;
        if (printPlugin != null) {
            DineHybridActivity dineHybridActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNull(dineHybridActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.dine.activities.DineHybridActivity");
            printPlugin.setPrintContext(dineHybridActivityRequireActivity.getOriginalContext());
        }
        GeoLocationPermissionPlugin plugin2 = getCoordinator().getPlugin("GeoLocationPermissionPlugin");
        Intrinsics.checkNotNull(plugin2, "null cannot be cast to non-null type com.wdpr.ee.ra.rahybrid.plugin.geolocation.GeoLocationPermissionPlugin");
        plugin2.setGeoLocationPermissionPluginListener(this);
        getChildFragmentManager().r().v(R.id.hybridfragment, getCoordinator().getHybridFragment()).k();
        getChildFragmentManager().t1(new FragmentManager.m() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.fragments.DineHybridFragment.initHybridWeb.1
            public void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle savedInstanceState) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(v, "v");
                super.onFragmentViewCreated(fm, f, v, savedInstanceState);
                if (f instanceof HybridFragment) {
                    DineHybridFragment dineHybridFragment = DineHybridFragment.this;
                    dineHybridFragment.webView = dineHybridFragment.getCoordinator().getHybridFragment().getWebView();
                    UniversalCheckoutHelper universalCheckoutHelper4 = DineHybridFragment.this.universalCheckoutHelper;
                    String str12 = null;
                    if (universalCheckoutHelper4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
                        universalCheckoutHelper4 = null;
                    }
                    universalCheckoutHelper4.initPopUpBridgeForPayPal();
                    if (DineHybridFragment.this.isUserLoggedIn() && DineHybridFragment.this.getAppVersionUtils().b(RemoteConfigurationKt.getAsString(DineHybridFragment.this.getRemoteConfiguration(), "minAppVersionForDineHybridLowTrust"), false)) {
                        String str13 = DineHybridFragment.this.entryPointId;
                        if (str13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("entryPointId");
                        } else {
                            str12 = str13;
                        }
                        if (!Intrinsics.areEqual(str12, DineHybridConstants.DINE_MODS_HYBRID_ENTRY_POINT)) {
                            DineHybridFragment.this.fetchJwtToken();
                            return;
                        }
                    }
                    if (DineHybridFragment.this.isUserLoggedIn() && ((com.disney.wdpro.commons.f) DineHybridFragment.this).authenticationManager.getTrustLevel().isHigh()) {
                        DineHybridFragment.this.fetchJwtToken();
                    } else {
                        DineHybridFragment.this.navigateToLogin();
                    }
                }
            }
        }, false);
        if (b0Var.a()) {
            return;
        }
        HybridCoordinator coordinator2 = getCoordinator();
        String str12 = this.entryPointId;
        if (str12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entryPointId");
        } else {
            str = str12;
        }
        coordinator2.load(str, MapsKt.emptyMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isUserLoggedIn() {
        return ((com.disney.wdpro.commons.f) this).authenticationManager.isUserAuthenticated();
    }

    @JvmStatic
    @NotNull
    public static final DineHybridFragment newInstance(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        return INSTANCE.newInstance(str, str2, str3, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGeolocationPermissionsShowPrompt$lambda$0(DineHybridFragment dineHybridFragment, DialogInterface dialogInterface, int i) {
        dineHybridFragment.requestPermissionLauncher.a("android.permission.ACCESS_FINE_LOCATION");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGeolocationPermissionsShowPrompt$lambda$1(DialogInterface dialogInterface, int i) {
    }

    private final void onReadyForSSO() {
        String str;
        String str2;
        if (!this.isFirstLoad) {
            HybridUtilities hybridUtilities = HybridUtilities.INSTANCE;
            hybridUtilities.addSwidCookie(((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid(), getCoordinator());
            String jwt = getUniversalCheckoutDataManager().getJwt();
            HybridCoordinator coordinator = getCoordinator();
            HybridWebConfig config = getConfig();
            CommerceHybridEnvironment environment = getEnvironment();
            String str3 = this.entryPointId;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entryPointId");
                str = null;
            } else {
                str = str3;
            }
            hybridUtilities.setCookiesIfJWTNotNullAndNotifySuccess(jwt, coordinator, config, environment, str);
            return;
        }
        this.isFirstLoad = false;
        if (b0.INSTANCE.a()) {
            CookieManager.getInstance().removeAllCookies(new ValueCallback() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.fragments.d
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    DineHybridFragment.onReadyForSSO$lambda$0(this.a, (Boolean) obj);
                }
            });
            return;
        }
        HybridUtilities hybridUtilities2 = HybridUtilities.INSTANCE;
        hybridUtilities2.addSwidCookie(((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid(), getCoordinator());
        String jwt2 = getUniversalCheckoutDataManager().getJwt();
        HybridCoordinator coordinator2 = getCoordinator();
        HybridWebConfig config2 = getConfig();
        CommerceHybridEnvironment environment2 = getEnvironment();
        String str4 = this.entryPointId;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entryPointId");
            str2 = null;
        } else {
            str2 = str4;
        }
        hybridUtilities2.setCookiesIfJWTNotNullAndNotifySuccess(jwt2, coordinator2, config2, environment2, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReadyForSSO$lambda$0(DineHybridFragment dineHybridFragment, Boolean bool) {
        HybridUtilities hybridUtilities = HybridUtilities.INSTANCE;
        hybridUtilities.addSwidCookie(((com.disney.wdpro.commons.f) dineHybridFragment).authenticationManager.getUserSwid(), dineHybridFragment.getCoordinator());
        String jwt = dineHybridFragment.getUniversalCheckoutDataManager().getJwt();
        HybridCoordinator coordinator = dineHybridFragment.getCoordinator();
        HybridWebConfig config = dineHybridFragment.getConfig();
        CommerceHybridEnvironment environment = dineHybridFragment.getEnvironment();
        String str = dineHybridFragment.entryPointId;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entryPointId");
            str = null;
        }
        hybridUtilities.setCookiesIfJWTNotNullAndNotifySuccess(jwt, coordinator, config, environment, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermissionLauncher$lambda$0(DineHybridFragment dineHybridFragment, Boolean bool) {
        Intrinsics.checkNotNullParameter(bool, "isGranted");
        if (bool.booleanValue()) {
            GeolocationPermissions.Callback callback = dineHybridFragment.geoLocationCallback;
            if (callback != null) {
                callback.invoke(dineHybridFragment.geoLocationRequestOrigin, true, false);
                return;
            }
            return;
        }
        GeolocationPermissions.Callback callback2 = dineHybridFragment.geoLocationCallback;
        if (callback2 != null) {
            callback2.invoke(dineHybridFragment.geoLocationRequestOrigin, false, false);
        }
    }

    private final void requestTokenOrLogin() {
        if (isUserLoggedIn() && ((com.disney.wdpro.commons.f) this).authenticationManager.getTrustLevel().isHigh()) {
            fetchJwtToken();
        } else {
            navigateToLogin();
        }
    }

    private final void setPluginListeners(HybridCoordinator coordinator) {
        Plugin plugin = coordinator.getPlugin("DineHybridPlugin");
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridPlugin");
        ((DineHybridPlugin) plugin).setListener(this);
        SSOPlugin sSOPlugin = coordinator.getSSOPlugin();
        List<? extends EntryPointsConfig> entryPoints = getConfig().getEntryPoints();
        if (entryPoints != null) {
            HybridUtilities hybridUtilities = HybridUtilities.INSTANCE;
            String str = this.entryPointId;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("entryPointId");
                str = null;
            }
            sSOPlugin.setEntryPointsConfig(hybridUtilities.findEntryPointsConfig(str, entryPoints));
        }
        sSOPlugin.setRequestTokenForSSOListener(this);
        sSOPlugin.addSSOTokenUpdateListener(this.ssoTokenUpdateListener);
        sSOPlugin.setGetOneIdAccessTokenForSSOListener(this);
        sSOPlugin.setHTTPHeaders(getHeaders());
        DineHybridWebViewLifecyclePlugin plugin2 = coordinator.getPlugin("DineHybridWebViewLifecyclePlugin");
        Intrinsics.checkNotNull(plugin2, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridWebViewLifecyclePlugin");
        plugin2.setListener(this);
        coordinator.getWebAnalyticsPlugin().setWebAnalyticsPluginListener(this);
    }

    public final boolean canWebViewGoBack() {
        WebView webView = this.webView;
        if (webView != null) {
            return webView.canGoBack();
        }
        return false;
    }

    public final void checkIfNeedsToDismiss() {
        WebView webView = this.webView;
        if (webView == null || !(webView == null || webView.canGoBack())) {
            requireActivity().finish();
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridPlugin.DineHybridPluginListener
    public void dismiss() {
        OnDineHybridFragmentListener onDineHybridFragmentListener = this.listener;
        if (onDineHybridFragmentListener != null) {
            onDineHybridFragmentListener.onDismissPressed();
        }
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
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
    public final HybridWebConfig getConfig() {
        HybridWebConfig hybridWebConfig = this.config;
        if (hybridWebConfig != null) {
            return hybridWebConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException(EnchantingExtrasConstants.CONFIG_DETAIL_FLOW);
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
    public final ProfileManager getProfileManager() {
        ProfileManager profileManager = this.profileManager;
        if (profileManager != null) {
            return profileManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileManager");
        return null;
    }

    @NotNull
    public final v getReachabilityMonitor() {
        v vVar = this.reachabilityMonitor;
        if (vVar != null) {
            return vVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reachabilityMonitor");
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

    @Nullable
    public final String getWebViewUrl() {
        WebView webView = this.webView;
        if (webView != null) {
            return webView.getUrl();
        }
        return null;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridWebViewLifecyclePlugin.DineHybridWebViewLifecyclePluginListener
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

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridPlugin.DineHybridPluginListener
    public void navigateBack() {
        OnDineHybridFragmentListener onDineHybridFragmentListener = this.listener;
        if (onDineHybridFragmentListener != null) {
            onDineHybridFragmentListener.onBackNavigation();
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridPlugin.DineHybridPluginListener
    public void navigateFinderDetail(@NotNull String facilityId, @NotNull String entityType) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(entityType, "entityType");
        String str = Intrinsics.areEqual(getCommerceHybridConfiguration().getDestinationCode(), "WDW") ? "mdx" : "dlr";
        OnDineHybridFragmentListener onDineHybridFragmentListener = this.listener;
        if (onDineHybridFragmentListener != null) {
            onDineHybridFragmentListener.navigateToFinderDetail(str, facilityId, entityType);
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridPlugin.DineHybridPluginListener
    public void navigateToLogin() {
        OnDineHybridFragmentListener onDineHybridFragmentListener = this.listener;
        if (onDineHybridFragmentListener != null) {
            onDineHybridFragmentListener.onLoginPressed();
        }
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) throws UnsupportedEncodingException {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        this.dineHybridErrorBannerHelper = new DineHybridErrorBannerHelper(rVarRequireActivity, getGlobalResourceManager());
        String hybridText = getGlobalResourceManager().getHybridText(CouchbaseResourceConstants.HybridConstants.LOADING);
        com.disney.wdpro.support.radial_spinner.g gVar = new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new i(hybridText, hybridText, Integer.valueOf(getResources().getColor(R.color.black, requireActivity().getTheme()))), com.disney.wdpro.support.radial_spinner.h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, new Function0() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.fragments.a
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }, new Function0() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.fragments.b
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
        String simpleName = DineHybridFragment.class.getSimpleName();
        t.c cVar = t.c.COMMERCE;
        t.b bVar = t.b.FULL;
        String str = this.entryPointId;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entryPointId");
            str = null;
        }
        com.disney.wdpro.support.radial_spinner.a aVar = new com.disney.wdpro.support.radial_spinner.a("HybridPageLoad", simpleName, cVar, bVar, MapsKt.mapOf(TuplesKt.to("entryPoint", str)));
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
        if (context instanceof OnDineHybridFragmentListener) {
            this.listener = (OnDineHybridFragmentListener) context;
            return;
        }
        throw new RuntimeException(context + " must implement OnDineHybridFragmentListener");
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        String str = DineHybridConstants.DINE_HYBRID_ENTRY_POINT;
        if (arguments == null) {
            this.entryPointId = DineHybridConstants.DINE_HYBRID_ENTRY_POINT;
            return;
        }
        this.facilityId = arguments.getString(ARG_FACILITY_ID);
        this.partySize = arguments.getString(ARG_PARTY_SIZE);
        this.date = arguments.getString(ARG_DATE);
        String string = arguments.getString(ARG_CONFIRMATION_NUMBER);
        this.confirmationNumber = string;
        if (string == null || string.length() == 0) {
            String str2 = this.facilityId;
            if (str2 != null && str2.length() != 0) {
                str = DineHybridConstants.DINE_HYBRID_WITH_FACILITY_ENTRY_POINT;
            }
        } else {
            str = DineHybridConstants.DINE_MODS_HYBRID_ENTRY_POINT;
        }
        this.entryPointId = str;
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

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridWebViewLifecyclePlugin.DineHybridWebViewLifecyclePluginListener
    public void onDisabledWebView() {
        FragmentManager supportFragmentManager;
        String strA = m.a(getString(R.string.cb_system_web_view_disabled));
        if (strA.length() == 0) {
            strA = getString(R.string.system_web_view_disabled_message);
            Intrinsics.checkNotNullExpressionValue(strA, "getString(...)");
        }
        a0 a0VarA = a0.Companion.a(strA);
        a0VarA.R(new a0.a() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.fragments.DineHybridFragment.onDisabledWebView.1
            public void onCloseDialog() {
                r activity = DineHybridFragment.this.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        });
        r activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
            return;
        }
        a0VarA.show(supportFragmentManager, (String) null);
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridWebViewLifecyclePlugin.DineHybridWebViewLifecyclePluginListener
    public void onErrorCalled() {
        DineHybridErrorBannerHelper dineHybridErrorBannerHelper = this.dineHybridErrorBannerHelper;
        if (dineHybridErrorBannerHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineHybridErrorBannerHelper");
            dineHybridErrorBannerHelper = null;
        }
        dineHybridErrorBannerHelper.showGenericErrorBanner();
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

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridPlugin.DineHybridPluginListener, com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridWebViewLifecyclePlugin.DineHybridWebViewLifecyclePluginListener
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

    public void onGeolocationPermissionsShowPrompt(@Nullable String origin, @Nullable GeolocationPermissions.Callback callback) {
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
            if (ActivityCompat.shouldShowRequestPermissionRationale(requireActivity(), "android.permission.ACCESS_FINE_LOCATION")) {
                new androidx.appcompat.app.c.a(requireActivity()).g(R.string.dine_permission_location).setPositiveButton(R.string.button_ok, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.fragments.g
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        DineHybridFragment.onGeolocationPermissionsShowPrompt$lambda$0(this.a, dialogInterface, i);
                    }
                }).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.fragments.h
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        DineHybridFragment.onGeolocationPermissionsShowPrompt$lambda$1(dialogInterface, i);
                    }
                }).r();
            } else {
                this.requestPermissionLauncher.a("android.permission.ACCESS_FINE_LOCATION");
                Unit unit2 = Unit.INSTANCE;
            }
        } catch (IllegalStateException e) {
            RAHybridLog.e("DineHybridFragment is not attached to an activity", e.getMessage());
            Unit unit3 = Unit.INSTANCE;
        }
    }

    public final void onLoginEvent(boolean isLoggedIn) {
        if (isLoggedIn) {
            fetchJwtToken();
        } else {
            onFinishLoadingScreen();
            onErrorCalled();
        }
    }

    @Subscribe
    public final void onNetworkReachabilityEvent(@NotNull v.c event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.b()) {
            return;
        }
        DineHybridErrorBannerHelper dineHybridErrorBannerHelper = this.dineHybridErrorBannerHelper;
        if (dineHybridErrorBannerHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineHybridErrorBannerHelper");
            dineHybridErrorBannerHelper = null;
        }
        dineHybridErrorBannerHelper.showConnectivityErrorBanner();
    }

    public void onPause() {
        super.onPause();
        getReachabilityMonitor().A();
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridWebViewLifecyclePlugin.DineHybridWebViewLifecyclePluginListener
    public void onReady() {
        Profile profile;
        AgeBand ageBand;
        IdentityGuest identityGuest = getProfileManager().getIdentityGuest();
        String strName = (identityGuest == null || (profile = identityGuest.toProfile()) == null || (ageBand = profile.getAgeBand()) == null) ? null : ageBand.name();
        if (strName != null) {
            Plugin plugin = getCoordinator().getPlugin("DineHybridPlugin");
            DineHybridPlugin dineHybridPlugin = plugin instanceof DineHybridPlugin ? (DineHybridPlugin) plugin : null;
            if (dineHybridPlugin != null) {
                dineHybridPlugin.sendGuestAgeBand(strName);
            }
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
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d(trackStateTitle, Reflection.getOrCreateKotlinClass(DineHybridFragment.class).getSimpleName(), contextDataMap);
    }

    public void onResume() {
        super.onResume();
        getReachabilityMonitor().z();
        UniversalCheckoutHelper universalCheckoutHelper = this.universalCheckoutHelper;
        if (universalCheckoutHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutHelper");
            universalCheckoutHelper = null;
        }
        universalCheckoutHelper.updateScreenFlag();
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridPlugin.DineHybridPluginListener, com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridWebViewLifecyclePlugin.DineHybridWebViewLifecyclePluginListener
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

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridWebViewLifecyclePlugin.DineHybridWebViewLifecyclePluginListener
    public void onTimeoutCalled() {
        DineHybridErrorBannerHelper dineHybridErrorBannerHelper = this.dineHybridErrorBannerHelper;
        if (dineHybridErrorBannerHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dineHybridErrorBannerHelper");
            dineHybridErrorBannerHelper = null;
        }
        dineHybridErrorBannerHelper.showGenericErrorBanner();
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.dine.plugins.DineHybridWebViewLifecyclePlugin.DineHybridWebViewLifecyclePluginListener
    public void onUkOrEuSiteDetected(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        DineHybridActivity activity = getActivity();
        DineHybridActivity dineHybridActivity = activity instanceof DineHybridActivity ? activity : null;
        if (dineHybridActivity != null) {
            dineHybridActivity.goToBrowser(Uri.parse(url));
        }
        r activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    public void requestTokenForSSO(@Nullable SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener) {
        RAHybridLog.d(TAG, "Called tokenForSSO");
        this.requestTokenReadyForSSOListener = requestTokenReadyForSSOListener;
        if (isUserLoggedIn() && ((com.disney.wdpro.commons.f) this).authenticationManager.getTrustLevel().isHigh()) {
            HybridUtilities.INSTANCE.runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.fragments.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.fetchJwtToken();
                }
            });
        } else {
            HybridUtilities.INSTANCE.runOnUIThread(new Runnable() { // from class: com.disney.wdpro.commerce_hybrid_ui.dine.fragments.f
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

    public final void setCommerceHybridConfiguration(@NotNull CommerceHybridConfiguration commerceHybridConfiguration) {
        Intrinsics.checkNotNullParameter(commerceHybridConfiguration, "<set-?>");
        this.commerceHybridConfiguration = commerceHybridConfiguration;
    }

    public final void setCommerceHybridSecretConfig(@NotNull CommerceHybridSecretConfig commerceHybridSecretConfig) {
        Intrinsics.checkNotNullParameter(commerceHybridSecretConfig, "<set-?>");
        this.commerceHybridSecretConfig = commerceHybridSecretConfig;
    }

    public final void setConfig(@NotNull HybridWebConfig hybridWebConfig) {
        Intrinsics.checkNotNullParameter(hybridWebConfig, "<set-?>");
        this.config = hybridWebConfig;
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

    public final void setProfileManager(@NotNull ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(profileManager, "<set-?>");
        this.profileManager = profileManager;
    }

    public final void setReachabilityMonitor(@NotNull v vVar) {
        Intrinsics.checkNotNullParameter(vVar, "<set-?>");
        this.reachabilityMonitor = vVar;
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
