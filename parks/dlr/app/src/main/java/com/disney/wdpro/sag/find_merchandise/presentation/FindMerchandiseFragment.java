package com.disney.wdpro.sag.find_merchandise.presentation;

import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.activity.o0;
import androidx.fragment.app.r;
import androidx.lifecycle.u1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.commons.utils.b0;
import com.disney.wdpro.fnb.commons.util.a0;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.di.ScanAndGoComponentProvider;
import com.disney.wdpro.sag.find_merchandise.FindMerchandiseActivity;
import com.disney.wdpro.sag.find_merchandise.di.FindMerchandiseModule;
import com.disney.wdpro.sag.find_merchandise.hybrid.FindMerchHybridPlugin;
import com.disney.wdpro.sag.find_merchandise.hybrid.FindMerchHybridPluginKt;
import com.disney.wdpro.sag.find_merchandise.hybrid.FindMerchHybridPluginListener;
import com.disney.wdpro.sag.util.BannerUtils;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.net.HttpCookie;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0002\u0080\u0001\b\u0007\u0018\u0000 \u0086\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0086\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u000f\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0019\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001d\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001aJ#\u0010\u001e\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001aJ\u0019\u0010!\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J!\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0005J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0006H\u0016¢\u0006\u0004\b2\u0010\u0005J\u000f\u00103\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u0010\u0005J'\u00108\u001a\u00020\u00062\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u0002042\u0006\u00107\u001a\u00020\u0016H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0006H\u0016¢\u0006\u0004\b:\u0010\u0005J\u001b\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160;H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0006H\u0016¢\u0006\u0004\b>\u0010\u0005J\u000f\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b?\u0010\u0005J\u000f\u0010@\u001a\u00020\u0006H\u0016¢\u0006\u0004\b@\u0010\u0005J\u000f\u0010A\u001a\u00020\u0006H\u0016¢\u0006\u0004\bA\u0010\u0005J\u000f\u0010B\u001a\u00020\u0006H\u0016¢\u0006\u0004\bB\u0010\u0005J\u000f\u0010C\u001a\u00020\u0006H\u0016¢\u0006\u0004\bC\u0010\u0005J\u000f\u0010D\u001a\u00020\u0006H\u0016¢\u0006\u0004\bD\u0010\u0005J\u000f\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bF\u0010GJ\u0019\u0010J\u001a\u00020\u00062\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bJ\u0010KJ\u0019\u0010M\u001a\u00020\u00062\b\u0010I\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bM\u0010NJ7\u0010T\u001a\u00020\u00062\u0006\u0010P\u001a\u00020O2\b\u0010Q\u001a\u0004\u0018\u00010\u00162\u0014\u0010S\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020R\u0018\u00010;H\u0016¢\u0006\u0004\bT\u0010UJ7\u0010W\u001a\u00020\u00062\u0006\u0010P\u001a\u00020O2\b\u0010V\u001a\u0004\u0018\u00010\u00162\u0014\u0010S\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020R\u0018\u00010;H\u0016¢\u0006\u0004\bW\u0010UR(\u0010Z\u001a\b\u0012\u0004\u0012\u00020Y0X8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u001b\u0010d\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\"\u0010f\u001a\u00020e8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010m\u001a\u00020l8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\"\u0010t\u001a\u00020s8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\u0018\u0010z\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0018\u0010|\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0016\u0010~\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0018\u0010\u0081\u0001\u001a\u00030\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001¨\u0006\u0087\u0001"}, d2 = {"Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragment;", "Lcom/disney/wdpro/fnb/commons/hybrid/presentation/e;", "Lcom/disney/wdpro/sag/find_merchandise/hybrid/FindMerchHybridPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "<init>", "()V", "", "buildFindMerchandiseModule", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$ScreenState;", "state", "handleEventState", "(Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$ScreenState;)V", "Lkotlin/Function0;", "onRetry", "onDismiss", "displayErrorBanner", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "installHttpErrorInterceptor", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$SSOType;", "type", "onCancelLogin", "(Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$SSOType;)V", "", "jwt", com.disney.wdpro.ref_unify_messaging.model.b.EXTRA_SWID, "onReadyForSSO", "(Ljava/lang/String;Ljava/lang/String;)V", "accessToken", "guestData", "onReadyForOneIDAccessTokenSSO", "setCookiesAndNotifySSOPlugin", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lfq/a;", "getHybridFragmentConfig", "()Lfq/a;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "setPluginListeners", "(Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;)V", "Landroidx/activity/o0;", "getOnBackPressedCallback", "()Landroidx/activity/o0;", "onStartLoadingScreen", "onReady", "", "errorType", "errorCode", "description", "onErrorCalled", "(IILjava/lang/String;)V", FindMerchHybridPlugin.KEY_NAME_SHOW_ERROR_BANNER, "", "getHeaders", "()Ljava/util/Map;", "navigateBack", FindMerchHybridPlugin.KEY_NAME_DISMISS_BUTTON, "navigateToLogin", "checkIfGuestIsOnProperty", FindMerchHybridPlugin.KEY_NAME_GET_APP_VERSION, "getOsVersion", "getGeolocation", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$SSOTokenUpdateListener;", "getSSOTokenUpdateListener", "()Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$SSOTokenUpdateListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;", "listener", "fetchOneIDAccessTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "fetchTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "stateTitle", "", "contextDataMap", "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "trackActionTitle", "onReceivedTrackActionData", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel;", "findMerchViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getFindMerchViewModelFactory$scan_and_go_lib_release", "()Lcom/disney/wdpro/fnb/commons/k;", "setFindMerchViewModelFactory$scan_and_go_lib_release", "(Lcom/disney/wdpro/fnb/commons/k;)V", "findMerchViewModel$delegate", "Lkotlin/Lazy;", "getFindMerchViewModel", "()Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel;", "findMerchViewModel", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration$scan_and_go_lib_release", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration$scan_and_go_lib_release", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Lcom/disney/wdpro/aligator/c;", "navigator", "Lcom/disney/wdpro/aligator/c;", "getNavigator$scan_and_go_lib_release", "()Lcom/disney/wdpro/aligator/c;", "setNavigator$scan_and_go_lib_release", "(Lcom/disney/wdpro/aligator/c;)V", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/commons/monitor/l;", "getLocationMonitor$scan_and_go_lib_release", "()Lcom/disney/wdpro/commons/monitor/l;", "setLocationMonitor$scan_and_go_lib_release", "(Lcom/disney/wdpro/commons/monitor/l;)V", "requestTokenReadyForSSOListener", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "getOneIDAccessTokenReadyForSSOListener", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;", "navigateToLoginType", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragmentViewModel$SSOType;", "com/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragment$backPressedCallback$1", "backPressedCallback", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragment$backPressedCallback$1;", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseErrorCoordinator;", "errorCoordinator", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseErrorCoordinator;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFindMerchandiseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FindMerchandiseFragment.kt\ncom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,476:1\n1#2:477\n*E\n"})
public final class FindMerchandiseFragment extends com.disney.wdpro.fnb.commons.hybrid.presentation.e implements FindMerchHybridPluginListener, WebAnalyticsPluginListener {

    @NotNull
    private static final String DATE_TIME_ISO_FORMAT = "yyyy-MM-dd'T'HH:mm:ss.SSSZ";

    @NotNull
    private static final String FIND_MERCHANDISE_PARAMETERS = "FIND_MERCHANDISE_PARAMETERS";

    @NotNull
    private static final String GEOLOCATION_UNAVAILABLE = "Geolocation Unavailable";

    @NotNull
    private static final String HEADER_FEATURE_KEY = "feature";

    @NotNull
    private static final String HEADER_FEATURE_VALUE = "Find-Merch";

    @NotNull
    private static final String JWT_COOKIE_NAME = "pep_jwt_token";

    @NotNull
    private static final String PLATFORM_NAME = "Android -";

    @NotNull
    private static final String SWID_COOKIE_NAME = "SWID";

    @NotNull
    private static final String TAG = "FindMerchandiseFragment";

    @NotNull
    private static final String TIMEOUT_COOKIE_NAME = "SESSION_TIMEOUT";
    private static final int TIMEOUT_INTERVAL = 1800;

    @Inject
    public com.disney.wdpro.fnb.commons.k<FindMerchandiseFragmentViewModel> findMerchViewModelFactory;

    @Nullable
    private SSOPlugin.GetOneIDAccessTokenReadyForSSOListener getOneIDAccessTokenReadyForSSOListener;

    @Inject
    public com.disney.wdpro.commons.monitor.l locationMonitor;

    @Inject
    public com.disney.wdpro.aligator.c navigator;

    @Inject
    public ProfileConfiguration profileConfiguration;

    @Nullable
    private SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: findMerchViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy findMerchViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.disney.wdpro.sag.find_merchandise.presentation.c
        public final Object invoke() {
            return FindMerchandiseFragment.findMerchViewModel_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private FindMerchandiseFragmentViewModel.SSOType navigateToLoginType = FindMerchandiseFragmentViewModel.SSOType.JWT;

    @NotNull
    private final FindMerchandiseFragment$backPressedCallback$1 backPressedCallback = new o0() { // from class: com.disney.wdpro.sag.find_merchandise.presentation.FindMerchandiseFragment$backPressedCallback$1
        {
            super(false);
        }

        public void handleOnBackPressed() {
            FindMerchHybridPlugin findMerchHybridPlugin = FindMerchHybridPluginKt.getFindMerchHybridPlugin(this.this$0.getCoordinator());
            if (findMerchHybridPlugin != null) {
                findMerchHybridPlugin.notifyOnBackButtonPressed();
            }
        }
    };

    @NotNull
    private final FindMerchandiseErrorCoordinator errorCoordinator = new FindMerchandiseErrorCoordinator(new Function0() { // from class: com.disney.wdpro.sag.find_merchandise.presentation.d
        public final Object invoke() {
            return Boolean.valueOf(FindMerchandiseFragment.errorCoordinator$lambda$0(this.a));
        }
    }, new Function0() { // from class: com.disney.wdpro.sag.find_merchandise.presentation.e
        public final Object invoke() {
            return FindMerchandiseFragment.errorCoordinator$lambda$1(this.a);
        }
    }, new Function2() { // from class: com.disney.wdpro.sag.find_merchandise.presentation.f
        public final Object invoke(Object obj, Object obj2) {
            return FindMerchandiseFragment.errorCoordinator$lambda$2(this.a, (Function0) obj, (Function0) obj2);
        }
    }, new Function1() { // from class: com.disney.wdpro.sag.find_merchandise.presentation.g
        public final Object invoke(Object obj) {
            return FindMerchandiseFragment.errorCoordinator$lambda$3(this.a, ((Boolean) obj).booleanValue());
        }
    }, new Function0() { // from class: com.disney.wdpro.sag.find_merchandise.presentation.h
        public final Object invoke() {
            return FindMerchandiseFragment.errorCoordinator$lambda$4(this.a);
        }
    });

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0014H\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragment$Companion;", "", "<init>", "()V", "TAG", "", FindMerchandiseFragment.FIND_MERCHANDISE_PARAMETERS, "SWID_COOKIE_NAME", "TIMEOUT_INTERVAL", "", "JWT_COOKIE_NAME", "TIMEOUT_COOKIE_NAME", "DATE_TIME_ISO_FORMAT", "HEADER_FEATURE_KEY", "HEADER_FEATURE_VALUE", "GEOLOCATION_UNAVAILABLE", "PLATFORM_NAME", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "findMerchandiseParameters", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseParameters;", "newInstance", "Lcom/disney/wdpro/sag/find_merchandise/presentation/FindMerchandiseFragment;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final FindMerchandiseFragment newInstance(FindMerchandiseParameters findMerchandiseParameters) {
            FindMerchandiseFragment findMerchandiseFragment = new FindMerchandiseFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(FindMerchandiseFragment.FIND_MERCHANDISE_PARAMETERS, findMerchandiseParameters);
            findMerchandiseFragment.setArguments(bundle);
            return findMerchandiseFragment;
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(@NotNull FindMerchandiseParameters findMerchandiseParameters) {
            Intrinsics.checkNotNullParameter(findMerchandiseParameters, "findMerchandiseParameters");
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(newInstance(findMerchandiseParameters)).p(FindMerchandiseFragment.TAG).m().k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FindMerchandiseFragmentViewModel.SSOType.values().length];
            try {
                iArr[FindMerchandiseFragmentViewModel.SSOType.JWT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FindMerchandiseFragmentViewModel.SSOType.ONE_ID_ACCESS_TOKEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void buildFindMerchandiseModule() {
        FindMerchandiseActivity activity = getActivity();
        FindMerchandiseActivity findMerchandiseActivity = activity instanceof FindMerchandiseActivity ? activity : null;
        if (findMerchandiseActivity == null) {
            return;
        }
        Context context = getContext();
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.sag.di.ScanAndGoComponentProvider");
        ((ScanAndGoComponentProvider) applicationContext).getScanAndGoComponent().getFindMerchandiseSubcomponentBuilder().findMerchandiseModule(new FindMerchandiseModule(findMerchandiseActivity)).build().inject(this);
    }

    private final void displayErrorBanner(Function0<Unit> onRetry, Function0<Unit> onDismiss) {
        r activity = getActivity();
        if (activity != null) {
            BannerUtils.showErrorBanner$default(BannerUtils.INSTANCE, activity, activity.getString(R.string.scanngo_something_went_wrong_title), activity.getString(R.string.scanngo_there_was_a_problem_loading_requested), null, null, onRetry, onDismiss, 24, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean errorCoordinator$lambda$0(FindMerchandiseFragment findMerchandiseFragment) {
        return findMerchandiseFragment.isAdded() && !findMerchandiseFragment.getParentFragmentManager().Z0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit errorCoordinator$lambda$1(FindMerchandiseFragment findMerchandiseFragment) {
        WebView webView = findMerchandiseFragment.getCoordinator().getHybridFragment().getWebView();
        if (webView != null) {
            a0.a(webView);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit errorCoordinator$lambda$2(FindMerchandiseFragment findMerchandiseFragment, Function0 function0, Function0 function1) {
        Intrinsics.checkNotNullParameter(function0, "onRetry");
        Intrinsics.checkNotNullParameter(function1, "onDismiss");
        findMerchandiseFragment.displayErrorBanner(function0, function1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit errorCoordinator$lambda$3(FindMerchandiseFragment findMerchandiseFragment, boolean z) {
        findMerchandiseFragment.backPressedCallback.setEnabled(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit errorCoordinator$lambda$4(FindMerchandiseFragment findMerchandiseFragment) {
        findMerchandiseFragment.initHybridViewModel();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FindMerchandiseFragmentViewModel findMerchViewModel_delegate$lambda$0(FindMerchandiseFragment findMerchandiseFragment) {
        return (FindMerchandiseFragmentViewModel) new u1(findMerchandiseFragment, findMerchandiseFragment.getFindMerchViewModelFactory$scan_and_go_lib_release()).a(FindMerchandiseFragmentViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FindMerchandiseFragmentViewModel getFindMerchViewModel() {
        return (FindMerchandiseFragmentViewModel) this.findMerchViewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleEventState(FindMerchandiseFragmentViewModel.ScreenState state) throws NoWhenBranchMatchedException {
        if (state instanceof FindMerchandiseFragmentViewModel.ScreenState.NotifyGuestOnProperty) {
            FindMerchandiseFragmentViewModel.ScreenState.NotifyGuestOnProperty notifyGuestOnProperty = (FindMerchandiseFragmentViewModel.ScreenState.NotifyGuestOnProperty) state;
            boolean zIsOnProperty = notifyGuestOnProperty.isOnProperty();
            StringBuilder sb = new StringBuilder();
            sb.append("Guest is on property: ");
            sb.append(zIsOnProperty);
            FindMerchHybridPlugin findMerchHybridPlugin = FindMerchHybridPluginKt.getFindMerchHybridPlugin(getCoordinator());
            if (findMerchHybridPlugin != null) {
                findMerchHybridPlugin.notifyGuestIsOnProperty(notifyGuestOnProperty.isOnProperty());
                return;
            }
            return;
        }
        if (state instanceof FindMerchandiseFragmentViewModel.ScreenState.NavigateToLogin) {
            this.navigateToLoginType = ((FindMerchandiseFragmentViewModel.ScreenState.NavigateToLogin) state).getType();
            navigateToLogin();
            return;
        }
        if (state instanceof FindMerchandiseFragmentViewModel.ScreenState.NotifyReadyForSSO) {
            FindMerchandiseFragmentViewModel.ScreenState.NotifyReadyForSSO notifyReadyForSSO = (FindMerchandiseFragmentViewModel.ScreenState.NotifyReadyForSSO) state;
            onReadyForSSO(notifyReadyForSSO.getJwt(), notifyReadyForSSO.getSwid());
        } else if (state instanceof FindMerchandiseFragmentViewModel.ScreenState.NotifyReadyForSSOWithOneIDAccessToken) {
            FindMerchandiseFragmentViewModel.ScreenState.NotifyReadyForSSOWithOneIDAccessToken notifyReadyForSSOWithOneIDAccessToken = (FindMerchandiseFragmentViewModel.ScreenState.NotifyReadyForSSOWithOneIDAccessToken) state;
            onReadyForOneIDAccessTokenSSO(notifyReadyForSSOWithOneIDAccessToken.getAccessToken(), notifyReadyForSSOWithOneIDAccessToken.getGuestData());
        } else {
            if (!(state instanceof FindMerchandiseFragmentViewModel.ScreenState.CancelLogin)) {
                throw new NoWhenBranchMatchedException();
            }
            onCancelLogin(((FindMerchandiseFragmentViewModel.ScreenState.CancelLogin) state).getType());
        }
    }

    private final void installHttpErrorInterceptor() {
        WebView webView = getCoordinator().getHybridFragment().getWebView();
        if (webView == null || (webView.getWebViewClient() instanceof HttpErrorInterceptingWebViewClient)) {
            return;
        }
        WebViewClient webViewClient = webView.getWebViewClient();
        Intrinsics.checkNotNullExpressionValue(webViewClient, "getWebViewClient(...)");
        webView.setWebViewClient(new HttpErrorInterceptingWebViewClient(webViewClient, new Function1() { // from class: com.disney.wdpro.sag.find_merchandise.presentation.b
            public final Object invoke(Object obj) {
                return FindMerchandiseFragment.installHttpErrorInterceptor$lambda$0(this.a, ((Integer) obj).intValue());
            }
        }, null, 4, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit installHttpErrorInterceptor$lambda$0(FindMerchandiseFragment findMerchandiseFragment, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("HTTP ");
        sb.append(i);
        sb.append(" error on main frame");
        findMerchandiseFragment.errorCoordinator.onError(true);
        return Unit.INSTANCE;
    }

    @JvmStatic
    private static final FindMerchandiseFragment newInstance(FindMerchandiseParameters findMerchandiseParameters) {
        return INSTANCE.newInstance(findMerchandiseParameters);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void onCancelLogin(FindMerchandiseFragmentViewModel.SSOType type) throws NoWhenBranchMatchedException {
        RAHybridLog.d(TAG, "Login cancelled for type: " + type);
        int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            onReadyForSSO(null, null);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            onReadyForOneIDAccessTokenSSO(null, null);
        }
    }

    private final void onReadyForOneIDAccessTokenSSO(String accessToken, String guestData) {
        SSOPlugin.GetOneIDAccessTokenReadyForSSOListener getOneIDAccessTokenReadyForSSOListener = this.getOneIDAccessTokenReadyForSSOListener;
        if (getOneIDAccessTokenReadyForSSOListener != null) {
            getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO(accessToken, guestData);
        }
        this.getOneIDAccessTokenReadyForSSOListener = null;
    }

    private final void onReadyForSSO(final String jwt, final String swid) {
        if (b0.INSTANCE.a()) {
            CookieManager.getInstance().removeAllCookies(new ValueCallback() { // from class: com.disney.wdpro.sag.find_merchandise.presentation.i
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    FindMerchandiseFragment.onReadyForSSO$lambda$0(this.a, jwt, swid, (Boolean) obj);
                }
            });
        } else {
            setCookiesAndNotifySSOPlugin(jwt, swid);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReadyForSSO$lambda$0(final FindMerchandiseFragment findMerchandiseFragment, final String str, final String str2, Boolean bool) {
        View view = findMerchandiseFragment.getView();
        if (view != null) {
            view.post(new Runnable() { // from class: com.disney.wdpro.sag.find_merchandise.presentation.a
                @Override // java.lang.Runnable
                public final void run() {
                    FindMerchandiseFragment.onReadyForSSO$lambda$0$0(this.a, str, str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReadyForSSO$lambda$0$0(FindMerchandiseFragment findMerchandiseFragment, String str, String str2) {
        if (findMerchandiseFragment.isAdded()) {
            findMerchandiseFragment.setCookiesAndNotifySSOPlugin(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onViewCreated$lambda$0(FindMerchandiseFragment findMerchandiseFragment, FindMerchandiseFragmentViewModel.ScreenState screenState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(screenState);
        findMerchandiseFragment.handleEventState(screenState);
        return Unit.INSTANCE;
    }

    private final void setCookiesAndNotifySSOPlugin(String jwt, String swid) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HttpCookie(SWID_COOKIE_NAME, swid));
        if (jwt != null && jwt.length() != 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.add(13, TIMEOUT_INTERVAL);
            String str = new SimpleDateFormat(DATE_TIME_ISO_FORMAT, Locale.ROOT).format(calendar.getTime());
            arrayList.add(new HttpCookie(JWT_COOKIE_NAME, jwt));
            arrayList.add(new HttpCookie(TIMEOUT_COOKIE_NAME, str));
        }
        getCoordinator().getSSOPlugin().setCookies(arrayList);
        SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener = this.requestTokenReadyForSSOListener;
        if (requestTokenReadyForSSOListener != null) {
            requestTokenReadyForSSOListener.onJWTReadyForSSO(jwt);
        }
        this.requestTokenReadyForSSOListener = null;
    }

    @Override // com.disney.wdpro.sag.find_merchandise.hybrid.FindMerchHybridPluginListener
    public void checkIfGuestIsOnProperty() {
        getFindMerchViewModel().checkIfGuestIsOnProperty();
    }

    @Override // com.disney.wdpro.sag.find_merchandise.hybrid.FindMerchHybridPluginListener
    public void dismiss() {
        com.disney.wdpro.fnb.commons.hybrid.presentation.e.b listener = getListener();
        if (listener != null) {
            listener.onDismissPressed();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void fetchOneIDAccessTokenForSSO(@Nullable SSOPlugin.GetOneIDAccessTokenReadyForSSOListener listener) throws NoWhenBranchMatchedException {
        RAHybridLog.d(TAG, "getOneIDAccessTokenForSSO called");
        this.getOneIDAccessTokenReadyForSSOListener = listener;
        FindMerchandiseFragmentViewModel.fetchToken$default(getFindMerchViewModel(), false, FindMerchandiseFragmentViewModel.SSOType.ONE_ID_ACCESS_TOKEN, 1, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void fetchTokenForSSO(@Nullable SSOPlugin.RequestTokenReadyForSSOListener listener) throws NoWhenBranchMatchedException {
        this.requestTokenReadyForSSOListener = listener;
        FindMerchandiseFragmentViewModel.fetchToken$default(getFindMerchViewModel(), false, FindMerchandiseFragmentViewModel.SSOType.JWT, 1, null);
    }

    @Override // com.disney.wdpro.sag.find_merchandise.hybrid.FindMerchHybridPluginListener
    public void getAppVersion() {
        FindMerchHybridPlugin findMerchHybridPlugin = FindMerchHybridPluginKt.getFindMerchHybridPlugin(getCoordinator());
        if (findMerchHybridPlugin != null) {
            Context context = getContext();
            String strD = context != null ? com.disney.wdpro.fnb.commons.util.h.d(context) : null;
            if (strD == null) {
                strD = "";
            }
            findMerchHybridPlugin.notifyAppVersion(strD);
        }
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<FindMerchandiseFragmentViewModel> getFindMerchViewModelFactory$scan_and_go_lib_release() {
        com.disney.wdpro.fnb.commons.k<FindMerchandiseFragmentViewModel> kVar = this.findMerchViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("findMerchViewModelFactory");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    @Override // com.disney.wdpro.sag.find_merchandise.hybrid.FindMerchHybridPluginListener
    public void getGeolocation() {
        String str;
        Context context = getContext();
        Location locationC = null;
        if (context != null) {
            if (!jm.g.e(context, jm.f.LOCATION)) {
                context = null;
            }
            if (context != null) {
                locationC = getLocationMonitor$scan_and_go_lib_release().c(false);
            }
        }
        if (locationC != null) {
            str = locationC.getLatitude() + ScanAndGoConstantsKt.COMMA_SEPARATOR_NO_SPACE + locationC.getLongitude();
            if (str == null) {
                str = GEOLOCATION_UNAVAILABLE;
            }
        } else {
            str = GEOLOCATION_UNAVAILABLE;
        }
        FindMerchHybridPlugin findMerchHybridPlugin = FindMerchHybridPluginKt.getFindMerchHybridPlugin(getCoordinator());
        if (findMerchHybridPlugin != null) {
            findMerchHybridPlugin.notifyGeolocation(str);
        }
    }

    @NotNull
    public Map<String, String> getHeaders() {
        Map<String, String> headers = super.getHeaders();
        headers.put("feature", HEADER_FEATURE_VALUE);
        return headers;
    }

    @NotNull
    public fq.a getHybridFragmentConfig() {
        Bundle arguments = getArguments();
        return getFindMerchViewModel().getConfiguration(arguments != null ? (FindMerchandiseParameters) t4.d.a(arguments, FIND_MERCHANDISE_PARAMETERS, FindMerchandiseParameters.class) : null);
    }

    @NotNull
    public final com.disney.wdpro.commons.monitor.l getLocationMonitor$scan_and_go_lib_release() {
        com.disney.wdpro.commons.monitor.l lVar = this.locationMonitor;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationMonitor");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.aligator.c getNavigator$scan_and_go_lib_release() {
        com.disney.wdpro.aligator.c cVar = this.navigator;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigator");
        return null;
    }

    @NotNull
    public o0 getOnBackPressedCallback() {
        return this.backPressedCallback;
    }

    @Override // com.disney.wdpro.sag.find_merchandise.hybrid.FindMerchHybridPluginListener
    public void getOsVersion() {
        FindMerchHybridPlugin findMerchHybridPlugin = FindMerchHybridPluginKt.getFindMerchHybridPlugin(getCoordinator());
        if (findMerchHybridPlugin != null) {
            findMerchHybridPlugin.notifyOsVersion("Android - " + Build.VERSION.RELEASE);
        }
    }

    @NotNull
    public final ProfileConfiguration getProfileConfiguration$scan_and_go_lib_release() {
        ProfileConfiguration profileConfiguration = this.profileConfiguration;
        if (profileConfiguration != null) {
            return profileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileConfiguration");
        return null;
    }

    @NotNull
    public SSOPlugin.SSOTokenUpdateListener getSSOTokenUpdateListener() {
        return new SSOPlugin.SSOTokenUpdateListener() { // from class: com.disney.wdpro.sag.find_merchandise.presentation.FindMerchandiseFragment.getSSOTokenUpdateListener.1
            public void onTokenUpdateFailure(SSOPlugin ssoPlugin, String error) {
                Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
                Intrinsics.checkNotNullParameter(error, "error");
                StringBuilder sb = new StringBuilder();
                sb.append("onTokenUpdateFailure error:");
                sb.append(error);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public void onTokenUpdateReady(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) throws NoWhenBranchMatchedException {
                Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
                Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
                String startUrl = entryPointsConfig.getStartUrl();
                StringBuilder sb = new StringBuilder();
                sb.append("onTokenUpdateReady startURL:");
                sb.append(startUrl);
                FindMerchandiseFragmentViewModel.fetchToken$default(FindMerchandiseFragment.this.getFindMerchViewModel(), false, FindMerchandiseFragmentViewModel.SSOType.JWT, 1, null);
            }

            public void onTokenUpdateSuccess(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
                Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
                Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
                String startUrl = entryPointsConfig.getStartUrl();
                StringBuilder sb = new StringBuilder();
                sb.append("onTokenUpdateSuccess startURL:");
                sb.append(startUrl);
            }
        };
    }

    @Override // com.disney.wdpro.sag.find_merchandise.hybrid.FindMerchHybridPluginListener
    public void navigateBack() {
        com.disney.wdpro.fnb.commons.hybrid.presentation.e.b listener = getListener();
        if (listener != null) {
            listener.onBackNavigation();
        }
    }

    @Override // com.disney.wdpro.sag.find_merchandise.hybrid.FindMerchHybridPluginListener
    public void navigateToLogin() {
        ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider = getProfileConfiguration$scan_and_go_lib_release().getProfileNavEntriesBuilderProvider();
        r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        getNavigator$scan_and_go_lib_release().o(profileNavEntriesBuilderProvider.getNavigationEntryForSecondarySignIn(rVarRequireActivity).withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.sag.find_merchandise.presentation.FindMerchandiseFragment$navigateToLogin$lightBoxNavigationEntry$1
            public boolean onCancel() {
                this.this$0.getFindMerchViewModel().cancelLogin(this.this$0.navigateToLoginType);
                return true;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public boolean onSuccess() throws NoWhenBranchMatchedException {
                this.this$0.getFindMerchViewModel().fetchToken(false, this.this$0.navigateToLoginType);
                return true;
            }
        }).build());
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        buildFindMerchandiseModule();
    }

    public void onDestroyView() {
        this.errorCoordinator.reset();
        this.requestTokenReadyForSSOListener = null;
        this.getOneIDAccessTokenReadyForSSOListener = null;
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
    }

    public void onErrorCalled(int errorType, int errorCode, @NotNull String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.errorCoordinator.onError(true);
    }

    public void onReady() {
        this.errorCoordinator.onReady();
    }

    public void onReceivedTrackActionData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String trackActionTitle, @Nullable Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
    }

    public void onReceivedTrackStateData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String stateTitle, @Nullable Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        getFindMerchViewModel().onReceivedTrackStateData(stateTitle, contextDataMap);
    }

    public void onStartLoadingScreen() {
        super.onStartLoadingScreen();
        installHttpErrorInterceptor();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getFindMerchViewModel().getViewState().observe(getViewLifecycleOwner(), new FindMerchandiseFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.sag.find_merchandise.presentation.j
            public final Object invoke(Object obj) {
                return FindMerchandiseFragment.onViewCreated$lambda$0(this.a, (FindMerchandiseFragmentViewModel.ScreenState) obj);
            }
        }));
    }

    public final void setFindMerchViewModelFactory$scan_and_go_lib_release(@NotNull com.disney.wdpro.fnb.commons.k<FindMerchandiseFragmentViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.findMerchViewModelFactory = kVar;
    }

    public final void setLocationMonitor$scan_and_go_lib_release(@NotNull com.disney.wdpro.commons.monitor.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.locationMonitor = lVar;
    }

    public final void setNavigator$scan_and_go_lib_release(@NotNull com.disney.wdpro.aligator.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.navigator = cVar;
    }

    public void setPluginListeners(@NotNull HybridCoordinator coordinator) {
        Intrinsics.checkNotNullParameter(coordinator, "coordinator");
        super.setPluginListeners(coordinator);
        FindMerchHybridPlugin findMerchHybridPlugin = FindMerchHybridPluginKt.getFindMerchHybridPlugin(coordinator);
        if (findMerchHybridPlugin != null) {
            findMerchHybridPlugin.setListener(this);
        }
        WebAnalyticsPlugin webAnalyticsPlugin = coordinator.getWebAnalyticsPlugin();
        if (webAnalyticsPlugin != null) {
            webAnalyticsPlugin.setWebAnalyticsPluginListener(this);
        }
    }

    public final void setProfileConfiguration$scan_and_go_lib_release(@NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(profileConfiguration, "<set-?>");
        this.profileConfiguration = profileConfiguration;
    }

    @Override // com.disney.wdpro.sag.find_merchandise.hybrid.FindMerchHybridPluginListener
    public void showErrorBanner() {
        FindMerchandiseErrorCoordinator.onError$default(this.errorCoordinator, false, 1, null);
    }
}
