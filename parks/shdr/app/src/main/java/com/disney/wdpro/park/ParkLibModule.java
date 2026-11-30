package com.disney.wdpro.park;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsEnvironment;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.AnalyticsListener;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.analytics.SensorsAnalyticsHelper;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.commons.di.CommonsModule;
import com.disney.wdpro.commons.monitor.EventLocationMonitor;
import com.disney.wdpro.commons.monitor.LocationMonitor;
import com.disney.wdpro.commons.utils.ActivityManager;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.commons.viewmodels.ViewModelKey;
import com.disney.wdpro.dlr.fastpass_lib.common.service.DLRFastPassCacheRegions;
import com.disney.wdpro.facility.business.DSPScheduleApiClient;
import com.disney.wdpro.facility.business.DSPScheduleApiClientImpl;
import com.disney.wdpro.facility.business.FacilitySearchApiClient;
import com.disney.wdpro.facility.business.FacilitySearchApiClientImpl;
import com.disney.wdpro.facility.business.WaitTimesApiClient;
import com.disney.wdpro.facility.business.WaitTimesApiClientImpl;
import com.disney.wdpro.facility.i18n.DisneyLocale;
import com.disney.wdpro.facility.interceptors.AcceptLanguageInterceptor;
import com.disney.wdpro.facilityui.analytics.FinderNaviAnalyticsTracker;
import com.disney.wdpro.facilityui.manager.FacilityNavigationManager;
import com.disney.wdpro.facilityui.manager.FacilityNavigationManagerImpl;
import com.disney.wdpro.facilityui.manager.FacilitySearchManager;
import com.disney.wdpro.facilityui.manager.FacilitySearchManagerImpl;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.manager.FacilityUIManagerImpl;
import com.disney.wdpro.facilityui.manager.FavoriteManager;
import com.disney.wdpro.facilityui.manager.FavoriteManagerImpl;
import com.disney.wdpro.facilityui.manager.PathDistanceManager;
import com.disney.wdpro.facilityui.manager.PathDistanceManagerImpl;
import com.disney.wdpro.glimmer.di.GlimmerProvider;
import com.disney.wdpro.glimmer.service.GlimmerEnvironment;
import com.disney.wdpro.httpclient.BulkHttpApiClient;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.DefaultModelValidator;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.HttpClientAdapter;
import com.disney.wdpro.httpclient.HttpUrlConnectionClientAdapter;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.ui.HybridNavigationEntriesProvider;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridLoginManager;
import com.disney.wdpro.midichlorian.CacheSpec;
import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.midichlorian.InvocationCallableFactory;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.midichlorian.SimpleInvocationCacheLoader;
import com.disney.wdpro.midichlorian.StickyEventPoster;
import com.disney.wdpro.midichlorian.UIThreadEnforcer;
import com.disney.wdpro.mstemplate.di.VideoTemplateEnvironment;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.park.activities.FinderActivity;
import com.disney.wdpro.park.activities.SplashActivity;
import com.disney.wdpro.park.analytics.ParkAppsAnalyticsListener;
import com.disney.wdpro.park.finder.BaymaxTabViewModel;
import com.disney.wdpro.park.helpers.LegalNavigation;
import com.disney.wdpro.park.helpers.LegalNavigationHelper;
import com.disney.wdpro.park.httpclient.authentication.ParkAuthenticationManager;
import com.disney.wdpro.park.manager.HarmonyResourceDownloaderImpl;
import com.disney.wdpro.park.manager.MyCenterUserInfoManager;
import com.disney.wdpro.park.manager.MyCenterUserInfoManagerImpl;
import com.disney.wdpro.park.manager.MyFavoriteManager;
import com.disney.wdpro.park.manager.MyFavoriteManagerImpl;
import com.disney.wdpro.park.manager.ResourceDownloader;
import com.disney.wdpro.park.manager.SplashAnimationManager;
import com.disney.wdpro.park.manager.SplashAnimationManagerlmpl;
import com.disney.wdpro.park.model.TokenModel;
import com.disney.wdpro.park.model.UserInfoData;
import com.disney.wdpro.park.settings.Settings;
import com.disney.wdpro.park.tangram.support.TangramClickEventsSupport;
import com.disney.wdpro.park.tangram.support.TangramTrackEventsSupport;
import com.disney.wdpro.support.acp.ACPAPIClient;
import com.disney.wdpro.support.acp.ACPAPIClientImpl;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.DashboardRecommendationManager;
import com.disney.wdpro.support.acp.DashboardRecommendationManagerImpl;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.dialog.TncDialog;
import com.disney.wdpro.support.interceptors.SHDRSoftLaunchInterceptor;
import com.disney.wdpro.support.util.Utils;
import com.disney.wdpro.tangram.support.ClickEventsSupport;
import com.disney.wdpro.tangram.support.TrackEventsSupport;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.squareup.otto.StickyEventBus;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ParkLibModule {
    private final Locale originalDeviceLocale;

    /* JADX INFO: renamed from: $r8$lambda$lsTUfF-VPWIyUWA-fLp_rgSrIRc, reason: not valid java name */
    public static /* synthetic */ NavigationEntry m2559$r8$lambda$lsTUfFVPWIyUWAfLp_rgSrIRc(Context context, int i) {
        IntentNavigationEntry.Builder builderSingleTop = new IntentNavigationEntry.Builder(new Intent(context, (Class<?>) FinderActivity.class).putExtra("TAB_POSITION", i)).clearTop().singleTop();
        int i2 = com.disney.wdpro.support.R.anim.do_nothing;
        return ((IntentNavigationEntry.Builder) builderSingleTop.withAnimations(new NavigationEntry.CustomAnimations(i2, i2))).build();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0024  */
    public static /* synthetic */ boolean $r8$lambda$q8ZQxeBZS0duk1M_1rJymRshHyE(ParkLibModule parkLibModule, Context context, AuthenticationManager authenticationManager, final HybridNavigationEntriesProvider hybridNavigationEntriesProvider, ACPUtils aCPUtils, final Navigator navigator, final NavigationEntry navigationEntry) {
        String userSwid;
        parkLibModule.getClass();
        boolean z = SharedPreferenceUtility.getBoolean(context, Utils.PRIVACY_POLICY, false);
        if (z) {
            userSwid = authenticationManager.getUserSwid();
            if (!TextUtils.isEmpty(userSwid) && HybridLoginManager.INSTANCE.getInstance().isNativeTokenExpire(context, authenticationManager)) {
                userSwid = null;
            }
        } else {
            userSwid = null;
        }
        if (!navigationEntry.isLoginRequired() || userSwid != null) {
            return false;
        }
        if (z) {
            navigator.navigateTo((NavigationEntry) hybridNavigationEntriesProvider.getHybridLoginNavigationEntry(navigationEntry));
            return true;
        }
        final Activity activity = ActivityManager.getInstance().getActivity(FinderActivity.class);
        TncDialog.showTncPopupDialogUtil(activity, new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.park.ParkLibModule.2
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                navigator.navigateTo((NavigationEntry) hybridNavigationEntriesProvider.getHybridLoginNavigationEntry(navigationEntry));
            }
        }, new MulanStyleDialog.ClickLinkListener() { // from class: com.disney.wdpro.park.ParkLibModule$$ExternalSyntheticLambda2
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickLinkListener
            public final void onLinkClick(String str) {
                ViewUtils.INSTANCE.navigateToTncHybridWebpage(activity, str, true);
            }
        }, null, TncDialog.getAcpTncVersion(aCPUtils));
        return true;
    }

    public ParkLibModule(Locale locale) {
        this.originalDeviceLocale = locale;
    }

    public static Provider<NavigationEntry> entryForTab(final Context context, final int i) {
        return new Provider() { // from class: com.disney.wdpro.park.ParkLibModule$$ExternalSyntheticLambda1
            @Override // javax.inject.Provider
            public final Object get() {
                return ParkLibModule.m2559$r8$lambda$lsTUfFVPWIyUWAfLp_rgSrIRc(context, i);
            }
        };
    }

    @Singleton
    ACPAPIClient provideACPAPIClient(ProxyFactory proxyFactory, ACPAPIClientImpl aCPAPIClientImpl) {
        return (ACPAPIClient) proxyFactory.createProxy(aCPAPIClientImpl);
    }

    @Singleton
    AnalyticsHelper provideAnalyticsHelper(AnalyticsEnvironment analyticsEnvironment, CrashHelper crashHelper, AnalyticsListener analyticsListener, Context context) {
        return new SensorsAnalyticsHelper(analyticsEnvironment, crashHelper, analyticsListener, context);
    }

    @Singleton
    AnalyticsListener provideAnalyticsListener() {
        return new ParkAppsAnalyticsListener() { // from class: com.disney.wdpro.park.ParkLibModule.4
        };
    }

    @Singleton
    AuthenticationManager provideAuthenticationManager(ParkAuthenticationManager parkAuthenticationManager) {
        return parkAuthenticationManager;
    }

    @Singleton
    BulkHttpApiClient provideBulkHttpClientAdapter(OAuthApiClient oAuthApiClient, HttpApiClient httpApiClient, CommonsEnvironment commonsEnvironment) {
        return new BulkHttpApiClient(oAuthApiClient, httpApiClient, commonsEnvironment.getServiceBaseUrl());
    }

    @Singleton
    public ClickEventsSupport provideClickEventsSupport(ACPUtils aCPUtils) {
        return new TangramClickEventsSupport(aCPUtils);
    }

    @Singleton
    DSPScheduleApiClient provideDSPScheduleApiClient(ProxyFactory proxyFactory, DSPScheduleApiClientImpl dSPScheduleApiClientImpl) {
        return (DSPScheduleApiClient) proxyFactory.createProxy(dSPScheduleApiClientImpl);
    }

    DashboardRecommendationManager provideDashboardRecommendationManager(ProxyFactory proxyFactory, DashboardRecommendationManagerImpl dashboardRecommendationManagerImpl) {
        return (DashboardRecommendationManager) proxyFactory.createProxy(dashboardRecommendationManagerImpl);
    }

    @Singleton
    Decoder provideDecoder() {
        return new Decoder.GsonDecoder(new DefaultModelValidator());
    }

    @Singleton
    FacilitySearchManager provideFacilitySearchManager(ProxyFactory proxyFactory, FacilitySearchManagerImpl facilitySearchManagerImpl) {
        return (FacilitySearchManager) proxyFactory.createProxy(facilitySearchManagerImpl);
    }

    @Singleton
    FavoriteManager provideFavoriteManager(ProxyFactory proxyFactory, FavoriteManagerImpl favoriteManagerImpl) {
        return (FavoriteManager) proxyFactory.createProxy(favoriteManagerImpl);
    }

    @Singleton
    FinderNaviAnalyticsTracker provideFinderNaviAnalyticsTracker(AnalyticsHelper analyticsHelper) {
        return new FinderNaviAnalyticsTracker(analyticsHelper);
    }

    @Singleton
    GlimmerProvider provideGlimmer(final Settings<?> settings) {
        return new GlimmerProvider() { // from class: com.disney.wdpro.park.ParkLibModule.5
            @Override // com.disney.wdpro.glimmer.di.GlimmerProvider
            public String getCentralDomain() {
                return settings.getEnvironment().getCentralDomain();
            }

            @Override // com.disney.wdpro.glimmer.di.GlimmerProvider
            public String getCurrentEnvironment() {
                return settings.getConfig().getSelectedEnvironment().toLowerCase();
            }

            @Override // com.disney.wdpro.glimmer.di.GlimmerProvider
            public boolean getKillStatus() {
                return ParkApplication.INSTANCE.getInstance().getIsKilled();
            }

            @Override // com.disney.wdpro.glimmer.di.GlimmerProvider
            public void setKillStatus(boolean z) {
                ParkApplication.INSTANCE.getInstance().setKilled(z);
            }
        };
    }

    @Singleton
    protected GlimmerEnvironment provideGlimmerEnvironment(Settings<?> settings) {
        return settings.getEnvironment();
    }

    @Singleton
    ResourceDownloader provideHarmonyResourceDownloader(ProxyFactory proxyFactory, HarmonyResourceDownloaderImpl harmonyResourceDownloaderImpl) {
        return (ResourceDownloader) proxyFactory.createProxy(harmonyResourceDownloaderImpl);
    }

    @Singleton
    protected MyCenterUserInfoManager provideHybridWebViewManager(ProxyFactory proxyFactory, MyCenterUserInfoManagerImpl myCenterUserInfoManagerImpl) {
        return (MyCenterUserInfoManager) proxyFactory.createProxy(myCenterUserInfoManagerImpl);
    }

    @Singleton
    HttpApiClient.InterceptorFactory provideInterceptors(final Settings<?> settings, final DisneyLocale disneyLocale) {
        return new HttpApiClient.InterceptorFactory() { // from class: com.disney.wdpro.park.ParkLibModule.3
            @Override // com.disney.wdpro.httpclient.HttpApiClient.InterceptorFactory
            public List<Object> createInterceptors() {
                ArrayList arrayListNewArrayList = Lists.newArrayList();
                arrayListNewArrayList.add(new AcceptLanguageInterceptor(disneyLocale));
                if (settings.getSoftLaunchEnabled()) {
                    arrayListNewArrayList.add(new SHDRSoftLaunchInterceptor());
                }
                return arrayListNewArrayList;
            }
        };
    }

    @Singleton
    protected InvocationCache provideInvocationCache() {
        SimpleInvocationCacheLoader simpleInvocationCacheLoader = new SimpleInvocationCacheLoader();
        CacheSpec cacheSpec = new CacheSpec("maximumSize=10000,expireAfterWrite=5m");
        cacheSpec.addDefaultSpec(WaitTimesApiClient.class, "expireAfterWrite=3m,refreshAfterWrite=3m");
        cacheSpec.addCustomRegionSpec(DLRFastPassCacheRegions.DLR_FASTPASS_PARTY, "maximumSize=10000,expireAfterWrite=2m");
        cacheSpec.addCustomRegionSpec(DLRFastPassCacheRegions.DLR_FASTPASS_PARK_DATE, "maximumSize=10000,expireAfterWrite=2m");
        cacheSpec.addCustomRegionSpec(DLRFastPassCacheRegions.DLR_FASTPASS_ELIGIBLE_DATE, "maximumSize=10000,expireAfterWrite=2m");
        cacheSpec.addCustomRegionSpec("guest_image", "maximumSize=10000,expireAfterWrite=10m");
        return new InvocationCache(simpleInvocationCacheLoader, cacheSpec);
    }

    @Singleton
    InvocationCallableFactory provideInvocationCallableFactory(final StickyEventBus stickyEventBus, InvocationCache invocationCache) {
        return new InvocationCallableFactory(invocationCache, new StickyEventPoster() { // from class: com.disney.wdpro.park.ParkLibModule.1
            Handler handler = new Handler(Looper.getMainLooper());

            @Override // com.disney.wdpro.midichlorian.StickyEventPoster
            public Set<String> getStickyListenerIds(Class cls) {
                return stickyEventBus.getInstanceEventListerIds(cls);
            }

            @Override // com.disney.wdpro.midichlorian.StickyEventPoster
            public void postEvent(final Object obj, final Set<String> set) {
                this.handler.post(new Runnable() { // from class: com.disney.wdpro.park.ParkLibModule.1.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        stickyEventBus.postSticky(obj, set);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }
        });
    }

    @Singleton
    protected LegalNavigation provideLegalNavigation(Context context, AnalyticsHelper analyticsHelper) {
        return new LegalNavigationHelper(context, analyticsHelper);
    }

    @Singleton
    LocationMonitor provideLocationMonitor(EventLocationMonitor eventLocationMonitor) {
        return eventLocationMonitor;
    }

    @Singleton
    protected MyFavoriteManager provideMyFavoriteManager(ProxyFactory proxyFactory, MyFavoriteManagerImpl myFavoriteManagerImpl) {
        return (MyFavoriteManager) proxyFactory.createProxy(myFavoriteManagerImpl);
    }

    @Singleton
    PathDistanceManager providePathDistanceManager(ProxyFactory proxyFactory, PathDistanceManagerImpl pathDistanceManagerImpl) {
        return (PathDistanceManager) proxyFactory.createProxy(pathDistanceManagerImpl);
    }

    @Singleton
    ProxyFactory provideProxyFactory(InvocationCallableFactory invocationCallableFactory) {
        return new ProxyFactory(invocationCallableFactory, new UIThreadEnforcer());
    }

    @Singleton
    SplashAnimationManager provideSplashAnimationManager(ProxyFactory proxyFactory, SplashAnimationManagerlmpl splashAnimationManagerlmpl) {
        return (SplashAnimationManager) proxyFactory.createProxy(splashAnimationManagerlmpl);
    }

    @ViewModelKey(BaymaxTabViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    ViewModel provideTabFragmentViewModel() {
        return new BaymaxTabViewModel();
    }

    @Singleton
    protected TokenModel provideTokenModel() {
        return new TokenModel();
    }

    @Singleton
    public TrackEventsSupport provideTrackEventsSupport(AnalyticsHelper analyticsHelper) {
        return new TangramTrackEventsSupport(analyticsHelper);
    }

    @Singleton
    protected UserInfoData provideUserInfoData() {
        return new UserInfoData();
    }

    @Singleton
    VideoTemplateEnvironment provideVideoTemplateEnvironment(Settings<?> settings) {
        return settings.getEnvironment();
    }

    @Singleton
    WaitTimesApiClient provideWaitTimesApiClient(ProxyFactory proxyFactory, WaitTimesApiClientImpl waitTimesApiClientImpl) {
        return (WaitTimesApiClient) proxyFactory.createProxy(waitTimesApiClientImpl);
    }

    @Singleton
    AccessibilityManager providesAccessibilityManager(Context context) {
        return (AccessibilityManager) context.getSystemService("accessibility");
    }

    @Singleton
    HttpClientAdapter providesClientAdapter(HttpUrlConnectionClientAdapter httpUrlConnectionClientAdapter) {
        return httpUrlConnectionClientAdapter;
    }

    @Singleton
    protected Set<Class<? extends BaseActivity>> providesExcludedClasses() {
        return Sets.newHashSet(SplashActivity.class);
    }

    @Singleton
    FacilityUIManager providesFacilityManager(ProxyFactory proxyFactory, FacilityUIManagerImpl facilityUIManagerImpl) {
        return (FacilityUIManager) proxyFactory.createProxy(facilityUIManagerImpl);
    }

    @Singleton
    FacilityNavigationManager providesFacilityNavigationManager(ProxyFactory proxyFactory, FacilityNavigationManagerImpl facilityNavigationManagerImpl) {
        return (FacilityNavigationManager) proxyFactory.createProxy(facilityNavigationManagerImpl);
    }

    @Singleton
    FacilitySearchApiClient providesFacilitySearch(FacilitySearchApiClientImpl facilitySearchApiClientImpl) {
        return facilitySearchApiClientImpl;
    }

    @Singleton
    DisneyLocale providesLocale(Context context) {
        return new DisneyLocale(LanguageChangeManager.INSTANCE.getAppLanguage(context), context.getString(R.string.environment_region));
    }

    @Singleton
    LocationManager providesLocationManager(Context context) {
        return (LocationManager) context.getSystemService("location");
    }

    @Singleton
    Navigator.NavigationListener providesNavigationListener(Settings<?> settings, final Context context, final AuthenticationManager authenticationManager, final HybridNavigationEntriesProvider hybridNavigationEntriesProvider, final ACPUtils aCPUtils) {
        return new Navigator.NavigationListener() { // from class: com.disney.wdpro.park.ParkLibModule$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.aligator.Navigator.NavigationListener
            public final boolean onNavigate(Navigator navigator, NavigationEntry navigationEntry) {
                return ParkLibModule.$r8$lambda$q8ZQxeBZS0duk1M_1rJymRshHyE(this.f$0, context, authenticationManager, hybridNavigationEntriesProvider, aCPUtils, navigator, navigationEntry);
            }
        };
    }
}
