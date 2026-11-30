package com.disney.wdpro.hkdl;

import android.content.SharedPreferences;
import android.net.Uri;
import bl.b;
import bl.c;
import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponent;
import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponentProvider;
import com.disney.dpep_core.di.ClientIdProvider;
import com.disney.dpep_core.di.DpepCoreSubComponent;
import com.disney.dpep_profile.StickyEventBusProvider;
import com.disney.hkdlar.HKDLARComponent;
import com.disney.hkdlar.HKDLARComponentProvider;
import com.disney.hkdlar.di.interfaces.HKDLAREnvironmentModule;
import com.disney.hkdlcore.di.HKDLCoreComponent;
import com.disney.hkdlcore.di.HKDLCoreEnvironmentModule;
import com.disney.hkdlcore.di.HKDLCoreModule;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlprofile.di.HKDLProfileComponent;
import com.disney.hkdlprofile.di.HKDLProfileUIComponentProvider;
import com.disney.hkdlreservation.HKDLReservationComponent;
import com.disney.hkdlreservation.HKDLReservationComponentProvider;
import com.disney.wdpro.commons.deeplink.o;
import com.disney.wdpro.commons.deeplink.y;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.flutter.park.fragments.FeatureMenuFragment;
import com.disney.wdpro.flutter.park.fragments.HomeScreenFlutterFragment;
import com.disney.wdpro.flutter.park.fragments.SearchScreenFlutterFragment;
import com.disney.wdpro.httpclient.a0;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.locationservices.location_regions.di.DisneyLocationRegionsComponent;
import com.disney.wdpro.ma.detail.ui.detail.di.MADetailUiSubComponent;
import com.disney.wdpro.park.analytics.i;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.squareup.otto.StickyEventBus;
import io.flutter.embedding.engine.FlutterEngine;
import java.util.Arrays;
import java.util.Objects;
import javax.inject.Inject;
import javax.inject.Provider;
import js.d0;
import js.m;
import js.n;
import jw.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import nm.DeviceConfig;
import qm.f;
import w00.l0;
import xv.c2;
import xv.e5;
import xv.v0;
import xv.w0;
import y20.z;
import yk.d;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class HKDLApplication extends l0 implements w0, HKDLProfileUIComponentProvider, HKDLReservationComponentProvider, HKDLCoreComponentProvider, HKDLCommerceComponentProvider, HKDLARComponentProvider, c, StickyEventBusProvider, ClientIdProvider {

    @Inject
    i appInstanceIdProvider;

    @Inject
    AuthenticationManager authenticationManager;

    @Inject
    Provider<wt.a> baseMapProviderProvider;
    protected v0 dependencyInjector;
    private DpepCoreSubComponent dpepCoreSubComponent;

    @Inject
    m facilityRepository;

    @Inject
    n facilityStatusRepository;

    @Inject
    FlutterParkEngineManager flutterEngineManager;
    private HKDLCommerceComponent hkdlCommerceComponent;
    private HKDLCoreComponent hkdlCoreComponent;
    private b hkdlFulfillmentComponent;
    private HKDLReservationComponent hkdlReservationComponent;

    @Inject
    j hkdlSecretConfig;
    private HKDLARComponent hkdlarComponent;
    private DisneyLocationRegionsComponent locationRegionsComponent;
    private MADetailUiSubComponent maDetailUiSubComponent;
    private HKDLProfileComponent profileComponent;

    @Inject
    ProfileEnvironment profileEnvironment;

    @Inject
    d0 schedulesRepository;
    private d secretSettingsSubComponent;

    @Inject
    StickyEventBus stickyEventBus;

    @Inject
    lm.c themeBridge;

    @Inject
    z tripExploreNavBarOmnibusConfig;

    /* JADX WARN: Multi-variable type inference failed */
    private void P() {
        SharedPreferences sharedPreferences = getSharedPreferences("hkdl_das_mock_migration", 0);
        if (sharedPreferences.getBoolean("das_mock_preference_cleared", false)) {
            return;
        }
        getSharedPreferences("das_preferences", 0).edit().remove("mock_data_enabled").apply();
        sharedPreferences.edit().putBoolean("das_mock_preference_cleared", true).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit Q(DeviceConfig deviceConfig, FlutterEngine flutterEngine) {
        this.themeBridge.d(flutterEngine.getDartExecutor().getBinaryMessenger(), deviceConfig, lm.m.VISTA_NOW);
        return null;
    }

    public String A() {
        return this.appInstanceIdProvider.getAppId();
    }

    protected boolean H() {
        return false;
    }

    @Override // po.o
    public x a() {
        return this.dependencyInjector.a();
    }

    @Override // xv.w0
    public d b() {
        if (this.secretSettingsSubComponent == null) {
            this.secretSettingsSubComponent = this.dependencyInjector.b();
        }
        return this.secretSettingsSubComponent;
    }

    public b c() {
        if (this.hkdlFulfillmentComponent == null) {
            this.hkdlFulfillmentComponent = this.dependencyInjector.c();
        }
        return this.hkdlFulfillmentComponent;
    }

    @Override // fs.a
    public d0 f() {
        return this.schedulesRepository;
    }

    public MADetailUiSubComponent getDetailUiSubcomponent() {
        if (this.maDetailUiSubComponent == null) {
            this.maDetailUiSubComponent = this.dependencyInjector.getDetailUiSubcomponent();
        }
        return this.maDetailUiSubComponent;
    }

    public DisneyLocationRegionsComponent getDisneyLocationRegionsComponent() {
        if (this.locationRegionsComponent == null) {
            this.locationRegionsComponent = this.dependencyInjector.getDisneyLocationRegionsComponent();
        }
        return this.locationRegionsComponent;
    }

    @Override // xv.w0
    public DpepCoreSubComponent getDpepCoreSubComponent() {
        if (this.dpepCoreSubComponent == null) {
            this.dpepCoreSubComponent = this.dependencyInjector.getDpepCoreSubComponent();
        }
        return this.dpepCoreSubComponent;
    }

    @Override // fs.a
    public m getFacilityRepository() {
        return this.facilityRepository;
    }

    public HKDLARComponent getHKDLARComponent() {
        if (this.hkdlarComponent == null) {
            this.hkdlarComponent = this.dependencyInjector.getHKDLARComponent();
        }
        return this.hkdlarComponent;
    }

    public HKDLCommerceComponent getHKDLCommerceComponent() {
        if (this.hkdlCommerceComponent == null) {
            this.hkdlCommerceComponent = this.dependencyInjector.getHKDLCommerceComponent();
        }
        return this.hkdlCommerceComponent;
    }

    public HKDLCoreComponent getHKDLCoreComponent() {
        if (this.hkdlCoreComponent == null) {
            this.hkdlCoreComponent = this.dependencyInjector.getHKDLCoreComponent();
        }
        return this.hkdlCoreComponent;
    }

    @Override // com.disney.hkdlprofile.di.HKDLProfileUIComponentProvider
    public HKDLProfileComponent getHKDLProfileUiComponent() {
        if (this.profileComponent == null) {
            this.profileComponent = this.dependencyInjector.getHKDLProfileUiComponent();
        }
        return this.profileComponent;
    }

    @Override // com.disney.hkdlreservation.HKDLReservationComponentProvider
    public HKDLReservationComponent getHKDLReservationComponent() {
        if (this.hkdlReservationComponent == null) {
            this.hkdlReservationComponent = this.dependencyInjector.getHKDLReservationComponent();
        }
        return this.hkdlReservationComponent;
    }

    public String getLightboxClientId() {
        return Objects.toString(this.profileEnvironment.getOneIdClientId(), "");
    }

    public String getOAuthClientId() {
        return Objects.toString(this.profileEnvironment.getAuthzClientId(), "");
    }

    public StickyEventBus getStickyEventBus() {
        return this.stickyEventBus;
    }

    @Override // fs.a
    public n h() {
        return this.facilityStatusRepository;
    }

    @Override // qm.g
    public f j() {
        return this.dependencyInjector.j();
    }

    @Override // com.disney.wdpro.commons.b
    public com.disney.wdpro.commons.a m() {
        return this.dependencyInjector.m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        super.onCreate();
        if (J()) {
            return;
        }
        n20.b.INSTANCE.a(this.baseMapProviderProvider);
        if (H()) {
            P();
        }
        String link = y.NOTIFICATION_CENTER.getLink();
        this.flutterEngineManager.createEngine(link, "experience", "/" + link, null);
        o oVar = o.SEARCH;
        this.flutterEngineManager.createEngine(oVar.getLink(), "experience", SearchScreenFlutterFragment.INSTANCE.withExplore(Uri.parse("/" + oVar.getLink()), this.tripExploreNavBarOmnibusConfig.a()).toString(), null);
        if (this.tripExploreNavBarOmnibusConfig.a()) {
            this.flutterEngineManager.createEngine(HomeScreenFlutterFragment.HOME_SCREEN_ROUTE, "experience", "/" + HomeScreenFlutterFragment.HOME_SCREEN_ROUTE, null);
            this.flutterEngineManager.createEngine(FeatureMenuFragment.FEATURE_MENU_ROUTE, "experience", "/" + FeatureMenuFragment.FEATURE_MENU_ROUTE, null);
            final DeviceConfig deviceConfigD = nm.b.a.d(this);
            this.flutterEngineManager.createEngine("theme-engine", "themeEngine", "/", Arrays.asList("isDarkMode=" + deviceConfigD.getIsDarkMode(), "isHighContrast=" + deviceConfigD.getIsHighContrast(), "viewportWidth=" + deviceConfigD.getViewportWidthDp(), "themeName=vistaNow"), new Function1() { // from class: pv.j
                public final Object invoke(Object obj) {
                    return this.a.Q(deviceConfigD, (FlutterEngine) obj);
                }
            });
        }
    }

    @Override // dp.e
    public dp.d p() {
        return this.dependencyInjector.p();
    }

    @Override // com.disney.wdpro.httpclient.b0
    public a0 r() {
        return this.dependencyInjector.r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected cl0.b<? extends dagger.android.support.d> t() {
        v0 v0VarA = xv.a.e().d(new HKDLCoreModule()).c(new HKDLCoreEnvironmentModule()).e(new c2(this, B())).f(new e5()).b(new HKDLAREnvironmentModule()).g(new com.disney.wdpro.itinerary_cache.domain.interactor.x(this)).a();
        this.dependencyInjector = v0VarA;
        v0VarA.l(this);
        return this.dependencyInjector;
    }

    public w00.d0 z() {
        return this.dependencyInjector;
    }
}
