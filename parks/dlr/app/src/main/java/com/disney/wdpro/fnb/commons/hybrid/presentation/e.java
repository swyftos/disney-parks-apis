package com.disney.wdpro.fnb.commons.hybrid.presentation;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import androidx.activity.o0;
import androidx.activity.t0;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.n0;
import androidx.fragment.app.r;
import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.fnb.commons.hybrid.plugins.FnBHybridWebViewLifecyclePlugin;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.general_ticket_sales_ui.activities.TicketSalesHybridActivity;
import com.disney.wdpro.support.util.a0;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.camera.CameraPermissionPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.geolocation.GeoLocationPermissionPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import fp.Breadcrumb;
import fq.FnbHybridConfiguration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u0000 \u009d\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0004\u009e\u0001\u009f\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ?\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2&\u0010\u0010\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r0\fj\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r`\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\tJ\u000f\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\tJ\u0019\u0010\u001c\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\"2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00112\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0011H\u0016¢\u0006\u0004\b,\u0010\tJ\u000f\u0010.\u001a\u00020-H&¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H&¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0011H&¢\u0006\u0004\b3\u0010\tJ\u0019\u00106\u001a\u00020\u00112\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b6\u00107J#\u0010;\u001a\u00020\u00112\b\u00108\u001a\u0004\u0018\u00010\u00142\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0011H\u0016¢\u0006\u0004\b=\u0010\tJ\u000f\u0010>\u001a\u00020\u0011H\u0016¢\u0006\u0004\b>\u0010\tJ\u000f\u0010?\u001a\u00020\u0011H\u0016¢\u0006\u0004\b?\u0010\tJ\u000f\u0010@\u001a\u00020\u0011H\u0016¢\u0006\u0004\b@\u0010\tJ'\u0010E\u001a\u00020\u00112\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020A2\u0006\u0010D\u001a\u00020\u0014H\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0011H\u0016¢\u0006\u0004\bG\u0010\tJ7\u0010N\u001a\u00020\u00112\u0006\u0010I\u001a\u00020H2\b\u0010J\u001a\u0004\u0018\u00010\u00142\u0014\u0010M\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020L\u0018\u00010KH\u0016¢\u0006\u0004\bN\u0010OJ7\u0010Q\u001a\u00020\u00112\u0006\u0010I\u001a\u00020H2\b\u0010P\u001a\u0004\u0018\u00010\u00142\u0014\u0010M\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020L\u0018\u00010KH\u0016¢\u0006\u0004\bQ\u0010OJ\u0019\u0010T\u001a\u00020\u00112\b\u0010S\u001a\u0004\u0018\u00010RH\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010X\u001a\u00020\u00112\u0006\u0010W\u001a\u00020VH\u0016¢\u0006\u0004\bX\u0010YJ\r\u0010Z\u001a\u00020\u0011¢\u0006\u0004\bZ\u0010\tJ\u001b\u0010[\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140KH\u0016¢\u0006\u0004\b[\u0010\\J\u0019\u0010_\u001a\u00020\u00112\b\u0010^\u001a\u0004\u0018\u00010]H\u0016¢\u0006\u0004\b_\u0010`J\u0019\u0010c\u001a\u00020\u00112\b\u0010b\u001a\u0004\u0018\u00010aH\u0016¢\u0006\u0004\bc\u0010dJ\u0019\u0010f\u001a\u00020\u00112\b\u0010e\u001a\u0004\u0018\u00010]H&¢\u0006\u0004\bf\u0010`J\u0019\u0010g\u001a\u00020\u00112\b\u0010e\u001a\u0004\u0018\u00010aH&¢\u0006\u0004\bg\u0010dJ\u000f\u0010i\u001a\u00020hH&¢\u0006\u0004\bi\u0010jR\"\u0010l\u001a\u00020k8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010W\u001a\u00020V8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bW\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010YR\u0016\u0010w\u001a\u00020v8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bw\u0010xR$\u0010e\u001a\u0004\u0018\u00010y8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\be\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010\u007fR \u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u0080\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R'\u0010\u0084\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00140\u0083\u00010\u0080\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0082\u0001R\u001b\u0010\u0085\u0001\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001b\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R1\u0010\u008b\u0001\u001a\n\u0012\u0005\u0012\u00030\u008a\u00010\u0089\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R!\u0010\u0095\u0001\u001a\u00030\u008a\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R*\u0010\u0097\u0001\u001a\u00030\u0096\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001¨\u0006 \u0001"}, d2 = {"Lcom/disney/wdpro/fnb/commons/hybrid/presentation/e;", "Lcom/disney/wdpro/fnb/commons/a;", "Lcom/disney/wdpro/fnb/commons/hybrid/plugins/FnBHybridWebViewLifecyclePlugin$b;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/camera/CameraPermissionPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/geolocation/GeoLocationPermissionPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenForSSOListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenForSSOListener;", "<init>", "()V", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "config", "Ljava/util/ArrayList;", "Ljava/lang/Class;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lkotlin/collections/ArrayList;", "pluginClasses", StringUtils.EMPTY, "showHybridComponent", "(Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;Ljava/util/ArrayList;)V", StringUtils.EMPTY, TicketSalesHybridActivity.BUNDLE_ENTRY_POINT_KEY, "loadEntryPoint", "(Ljava/lang/String;)V", "requestLocationPermission", "setUpPermissionsLaunchers", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onDetach", "Lfq/a;", "getHybridFragmentConfig", "()Lfq/a;", "Landroidx/activity/o0;", "getOnBackPressedCallback", "()Landroidx/activity/o0;", "showErrorBanner", "Landroid/webkit/PermissionRequest;", "permissionRequest", "onRequestCameraPermission", "(Landroid/webkit/PermissionRequest;)V", "origin", "Landroid/webkit/GeolocationPermissions$Callback;", "callback", "onGeolocationPermissionsShowPrompt", "(Ljava/lang/String;Landroid/webkit/GeolocationPermissions$Callback;)V", "onStartLoadingScreen", "onFinishLoadingScreen", "onDisabledWebView", "onTimeoutCalled", StringUtils.EMPTY, "errorType", "errorCode", Breadcrumb.ERROR_DESCRIPTION_KEY, "onErrorCalled", "(IILjava/lang/String;)V", "onReady", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "trackActionTitle", StringUtils.EMPTY, StringUtils.EMPTY, "contextDataMap", "onReceivedTrackActionData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "stateTitle", "onReceivedTrackStateData", "Lcom/disney/wdpro/fnb/commons/hybrid/presentation/g$a;", "event", "handleFnBHybridEvents", "(Lcom/disney/wdpro/fnb/commons/hybrid/presentation/g$a;)V", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "setPluginListeners", "(Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;)V", "initHybridViewModel", "getHeaders", "()Ljava/util/Map;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;", "getOneIDAccessTokenReadyForSSOListener", "getOneIDAccessTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "tokenReadyForSSOListener", "requestTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;)V", "listener", "fetchOneIDAccessTokenForSSO", "fetchTokenForSSO", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$SSOTokenUpdateListener;", "getSSOTokenUpdateListener", "()Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$SSOTokenUpdateListener;", "Leq/a;", "fnBHybridSubComponent", "Leq/a;", "getFnBHybridSubComponent", "()Leq/a;", "setFnBHybridSubComponent", "(Leq/a;)V", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "getCoordinator", "()Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "setCoordinator", "Lzp/g;", "binding", "Lzp/g;", "Lcom/disney/wdpro/fnb/commons/hybrid/presentation/e$b;", "Lcom/disney/wdpro/fnb/commons/hybrid/presentation/e$b;", "getListener", "()Lcom/disney/wdpro/fnb/commons/hybrid/presentation/e$b;", "setListener", "(Lcom/disney/wdpro/fnb/commons/hybrid/presentation/e$b;)V", "Landroid/webkit/PermissionRequest;", "Lg/c;", "cameraPermissionLauncher", "Lg/c;", StringUtils.EMPTY, "locationPermissionLauncher", "geolocationPermissionCallback", "Landroid/webkit/GeolocationPermissions$Callback;", "geolocationPermissionOrigin", "Ljava/lang/String;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/fnb/commons/hybrid/presentation/g;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/fnb/commons/hybrid/presentation/g;", "viewModel", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/k;)V", "Companion", "a", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFnBHybridFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FnBHybridFragment.kt\ncom/disney/wdpro/fnb/commons/hybrid/presentation/FnBHybridFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$1\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,346:1\n65#2,2:347\n50#2:349\n67#2:350\n34#2,3:352\n37#2:356\n1#3:351\n34#4:355\n1740#5,3:357\n*S KotlinDebug\n*F\n+ 1 FnBHybridFragment.kt\ncom/disney/wdpro/fnb/commons/hybrid/presentation/FnBHybridFragment\n*L\n81#1:347,2\n81#1:349\n81#1:350\n73#1:352,3\n73#1:356\n73#1:355\n299#1:357,3\n*E\n"})
public abstract class e extends com.disney.wdpro.fnb.commons.a implements FnBHybridWebViewLifecyclePlugin.b, WebAnalyticsPluginListener, CameraPermissionPluginListener, GeoLocationPermissionPluginListener, SSOPlugin.RequestTokenForSSOListener, SSOPlugin.GetOneIDAccessTokenForSSOListener {

    @NotNull
    public static final String X_DISNEY_ACF_SENSOR_DATA = "X-acf-sensor-data";

    @Inject
    public k analyticsHelper;
    private zp.g binding;
    private g.c<String> cameraPermissionLauncher;
    protected HybridCoordinator coordinator;
    public eq.a fnBHybridSubComponent;

    @Nullable
    private GeolocationPermissions.Callback geolocationPermissionCallback;

    @Nullable
    private String geolocationPermissionOrigin;

    @Nullable
    private b listener;
    private g.c<String[]> locationPermissionLauncher;

    @Nullable
    private PermissionRequest permissionRequest;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: com.disney.wdpro.fnb.commons.hybrid.presentation.a
        public final Object invoke() {
            return e.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public com.disney.wdpro.fnb.commons.k<g> viewModelFactory;
    public static final int $stable = 8;
    private static final String TAG = e.class.getSimpleName();

    @NotNull
    private static final String[] LOCATION_PERMISSIONS = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};

    @NotNull
    private static final String[] LOCATION_PERMISSIONS_BACKGROUND_ACCESS = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_BACKGROUND_LOCATION"};

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/fnb/commons/hybrid/presentation/e$b;", StringUtils.EMPTY, StringUtils.EMPTY, "onDismissPressed", "()V", "onBackNavigation", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void onBackNavigation();

        void onDismissPressed();
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$observe$1\n+ 2 FnBHybridFragment.kt\ncom/disney/wdpro/fnb/commons/hybrid/presentation/FnBHybridFragment\n*L\n1#1,67:1\n81#2:68\n*E\n"})
    public static final class c implements Function1<g.a, Unit> {
        public c() {
        }

        public final void a(g.a aVar) {
            e.this.handleFnBHybridEvents(aVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/fnb/commons/hybrid/presentation/e$d", "Lcom/disney/wdpro/support/util/a0$a;", StringUtils.EMPTY, "onCloseDialog", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements a0.a {
        d() {
        }

        public void onCloseDialog() {
            r activity = e.this.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    private final g getViewModel() {
        return (g) this.viewModel.getValue();
    }

    private final void loadEntryPoint(String entryPoint) {
        getCoordinator().load(entryPoint, MapsKt.emptyMap());
    }

    private final void requestLocationPermission() {
        g.c<String[]> cVar = this.locationPermissionLauncher;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationPermissionLauncher");
            cVar = null;
        }
        cVar.a(Build.VERSION.SDK_INT == 29 ? LOCATION_PERMISSIONS_BACKGROUND_ACCESS : LOCATION_PERMISSIONS);
    }

    private final void setUpPermissionsLaunchers() {
        g.c<String> cVarRegisterForActivityResult = registerForActivityResult(new h.h(), new g.a() { // from class: com.disney.wdpro.fnb.commons.hybrid.presentation.b
            public final void a(Object obj) {
                e.setUpPermissionsLaunchers$lambda$0(this.a, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.cameraPermissionLauncher = cVarRegisterForActivityResult;
        g.c<String[]> cVarRegisterForActivityResult2 = registerForActivityResult(new h.g(), new g.a() { // from class: com.disney.wdpro.fnb.commons.hybrid.presentation.c
            public final void a(Object obj) {
                e.setUpPermissionsLaunchers$lambda$1(this.a, (Map) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult2, "registerForActivityResult(...)");
        this.locationPermissionLauncher = cVarRegisterForActivityResult2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpPermissionsLaunchers$lambda$0(e eVar, Boolean bool) {
        Intrinsics.checkNotNullParameter(bool, "isGranted");
        PermissionRequest permissionRequest = eVar.permissionRequest;
        if (permissionRequest != null) {
            if (bool.booleanValue()) {
                permissionRequest.grant(new String[]{"android.webkit.resource.VIDEO_CAPTURE"});
            } else {
                permissionRequest.deny();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpPermissionsLaunchers$lambda$1(e eVar, Map map) {
        Intrinsics.checkNotNullParameter(map, "it");
        Collection collectionValues = map.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                if (!((Boolean) it.next()).booleanValue()) {
                    GeolocationPermissions.Callback callback = eVar.geolocationPermissionCallback;
                    if (callback != null) {
                        callback.invoke(eVar.geolocationPermissionOrigin, false, false);
                        return;
                    }
                    return;
                }
            }
        }
        GeolocationPermissions.Callback callback2 = eVar.geolocationPermissionCallback;
        if (callback2 != null) {
            callback2.invoke(eVar.geolocationPermissionOrigin, true, false);
        }
    }

    private final void showHybridComponent(HybridWebConfig config, ArrayList<Class<? extends Plugin>> pluginClasses) {
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(getActivity(), config, pluginClasses, CollectionsKt.emptyList(), getHeaders());
        Intrinsics.checkNotNullExpressionValue(hybridCoordinatorMakeCoordinator, "makeCoordinator(...)");
        setCoordinator(hybridCoordinatorMakeCoordinator);
        setPluginListeners(getCoordinator());
        n0 n0VarR = getChildFragmentManager().r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction(...)");
        n0VarR.v(com.disney.wdpro.fnb.commons.f.hybridfragment, getCoordinator().getHybridFragment());
        n0VarR.x(new Runnable() { // from class: com.disney.wdpro.fnb.commons.hybrid.presentation.d
            @Override // java.lang.Runnable
            public final void run() {
                e.showHybridComponent$lambda$0(this.a);
            }
        }).k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showHybridComponent$lambda$0(e eVar) {
        eVar.getViewModel().u(FnbHybridConfiguration.ENTRY_POINT_START_URL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g viewModel_delegate$lambda$0(e eVar) {
        return (g) v1.d(eVar, eVar.getViewModelFactory()).a(g.class);
    }

    public abstract void fetchOneIDAccessTokenForSSO(@Nullable SSOPlugin.GetOneIDAccessTokenReadyForSSOListener listener);

    public abstract void fetchTokenForSSO(@Nullable SSOPlugin.RequestTokenReadyForSSOListener listener);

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
    protected final HybridCoordinator getCoordinator() {
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator != null) {
            return hybridCoordinator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("coordinator");
        return null;
    }

    @NotNull
    public final eq.a getFnBHybridSubComponent() {
        eq.a aVar = this.fnBHybridSubComponent;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fnBHybridSubComponent");
        return null;
    }

    @NotNull
    public Map<String, String> getHeaders() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("X-acf-sensor-data", re.a.a())});
    }

    @NotNull
    public abstract FnbHybridConfiguration getHybridFragmentConfig();

    @Nullable
    protected final b getListener() {
        return this.listener;
    }

    @NotNull
    public abstract o0 getOnBackPressedCallback();

    public void getOneIDAccessTokenForSSO(@Nullable SSOPlugin.GetOneIDAccessTokenReadyForSSOListener getOneIDAccessTokenReadyForSSOListener) {
        fetchOneIDAccessTokenForSSO(getOneIDAccessTokenReadyForSSOListener);
    }

    @NotNull
    public abstract SSOPlugin.SSOTokenUpdateListener getSSOTokenUpdateListener();

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<g> getViewModelFactory() {
        com.disney.wdpro.fnb.commons.k<g> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void handleFnBHybridEvents(@Nullable g.a event) {
        if (event instanceof g.a.c) {
            g.a.c cVar = (g.a.c) event;
            showHybridComponent(cVar.getConfig(), cVar.b());
        } else if (event instanceof g.a.C0011a) {
            loadEntryPoint(((g.a.C0011a) event).getEntryPoint());
        } else if (event instanceof g.a.b) {
            showErrorBanner();
        }
    }

    public final void initHybridViewModel() {
        getViewModel().s(getHybridFragmentConfig());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.fnb.commons.di.FnbCommonsComponentProvider");
        setFnBHybridSubComponent(((aq.c) applicationContext).i().a());
        getFnBHybridSubComponent().a(this);
        if (context instanceof b) {
            this.listener = (b) context;
            return;
        }
        throw new RuntimeException(context + " must implement OnFnBHybridFragmentListener");
    }

    @Override // com.disney.wdpro.fnb.commons.a
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m0<g.a> m0VarR = getViewModel().r();
        ViewModelExtKt.a(this, m0VarR);
        m0VarR.observe(this, new ViewModelExtKt.a(new c()));
        setUpPermissionsLaunchers();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        zp.g gVarC = zp.g.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(gVarC, "inflate(...)");
        this.binding = gVarC;
        if (gVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gVarC = null;
        }
        return gVarC.getRoot();
    }

    public void onDetach() {
        super.onDetach();
        this.listener = null;
    }

    @Override // com.disney.wdpro.fnb.commons.hybrid.plugins.FnBHybridWebViewLifecyclePlugin.b
    public void onDisabledWebView() {
        FragmentManager supportFragmentManager;
        String string = getString(com.disney.wdpro.fnb.commons.h.system_web_view_disabled_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        a0 a0VarA = a0.Companion.a(string);
        a0VarA.R(new d());
        r activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
            return;
        }
        a0VarA.show(supportFragmentManager, (String) null);
    }

    @Override // com.disney.wdpro.fnb.commons.hybrid.plugins.FnBHybridWebViewLifecyclePlugin.b
    public void onErrorCalled(int errorType, int errorCode, @NotNull String description) {
        Intrinsics.checkNotNullParameter(description, Breadcrumb.ERROR_DESCRIPTION_KEY);
        showErrorBanner();
    }

    @Override // com.disney.wdpro.fnb.commons.hybrid.plugins.FnBHybridWebViewLifecyclePlugin.b
    public void onFinishLoadingScreen() {
        zp.g gVar = this.binding;
        if (gVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gVar = null;
        }
        ViewExtKt.i(gVar.hybridLoadingLayout.loaderContainer);
    }

    public void onGeolocationPermissionsShowPrompt(@Nullable String origin, @Nullable GeolocationPermissions.Callback callback) {
        if (com.disney.wdpro.fnb.commons.util.h.c(getContext(), "android.permission.ACCESS_COARSE_LOCATION")) {
            if (callback != null) {
                callback.invoke(origin, true, false);
            }
        } else {
            this.geolocationPermissionCallback = callback;
            this.geolocationPermissionOrigin = origin;
            requestLocationPermission();
        }
    }

    @Override // com.disney.wdpro.fnb.commons.hybrid.plugins.FnBHybridWebViewLifecyclePlugin.b
    public void onReady() {
    }

    public void onReceivedTrackActionData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String trackActionTitle, @Nullable Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        getViewModel().v(trackActionTitle, contextDataMap);
    }

    public void onReceivedTrackStateData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String stateTitle, @Nullable Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        getViewModel().onReceivedTrackStateData(stateTitle, contextDataMap);
    }

    public void onRequestCameraPermission(@Nullable PermissionRequest permissionRequest) {
        if (androidx.core.content.a.checkSelfPermission(requireActivity(), "android.permission.CAMERA") == 0) {
            if (permissionRequest != null) {
                permissionRequest.grant(new String[]{"android.webkit.resource.VIDEO_CAPTURE"});
            }
        } else {
            this.permissionRequest = permissionRequest;
            g.c<String> cVar = this.cameraPermissionLauncher;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cameraPermissionLauncher");
                cVar = null;
            }
            cVar.a("android.permission.CAMERA");
        }
    }

    @Override // com.disney.wdpro.fnb.commons.hybrid.plugins.FnBHybridWebViewLifecyclePlugin.b
    public void onStartLoadingScreen() {
        zp.g gVar = this.binding;
        if (gVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gVar = null;
        }
        ViewExtKt.j(gVar.hybridLoadingLayout.loaderContainer);
    }

    @Override // com.disney.wdpro.fnb.commons.hybrid.plugins.FnBHybridWebViewLifecyclePlugin.b
    public void onTimeoutCalled() {
        showErrorBanner();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initHybridViewModel();
        t0 onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        onBackPressedDispatcher.g(viewLifecycleOwner, getOnBackPressedCallback());
    }

    public void requestTokenForSSO(@Nullable SSOPlugin.RequestTokenReadyForSSOListener tokenReadyForSSOListener) {
        fetchTokenForSSO(tokenReadyForSSOListener);
    }

    public final void setAnalyticsHelper(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.analyticsHelper = kVar;
    }

    protected final void setCoordinator(@NotNull HybridCoordinator hybridCoordinator) {
        Intrinsics.checkNotNullParameter(hybridCoordinator, "<set-?>");
        this.coordinator = hybridCoordinator;
    }

    public final void setFnBHybridSubComponent(@NotNull eq.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.fnBHybridSubComponent = aVar;
    }

    protected final void setListener(@Nullable b bVar) {
        this.listener = bVar;
    }

    public void setPluginListeners(@NotNull HybridCoordinator coordinator) {
        Intrinsics.checkNotNullParameter(coordinator, "coordinator");
        FnBHybridWebViewLifecyclePlugin plugin = coordinator.getPlugin(FnBHybridWebViewLifecyclePlugin.ID);
        if (plugin != null) {
            plugin.a(this);
        }
        coordinator.getWebAnalyticsPlugin().setWebAnalyticsPluginListener(this);
        coordinator.getCameraPermissionPlugin().setCameraPermissionPluginListener(this);
        coordinator.getGeoLocationPermissionPlugin().setGeoLocationPermissionPluginListener(this);
        SSOPlugin sSOPlugin = coordinator.getSSOPlugin();
        sSOPlugin.setRequestTokenForSSOListener(this);
        sSOPlugin.setGetOneIdAccessTokenForSSOListener(this);
        sSOPlugin.addSSOTokenUpdateListener(getSSOTokenUpdateListener());
    }

    public final void setViewModelFactory(@NotNull com.disney.wdpro.fnb.commons.k<g> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }

    public abstract void showErrorBanner();
}
