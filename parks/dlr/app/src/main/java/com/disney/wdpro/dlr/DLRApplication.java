package com.disney.wdpro.dlr;

import android.net.Uri;
import com.disney.dpep_core.di.ClientIdProvider;
import com.disney.dpep_core.di.DpepCoreSubComponent;
import com.disney.dpep_profile.StickyEventBusProvider;
import com.disney.wdpro.ap_commerce_checkout.di.APCommerceCheckoutComponent;
import com.disney.wdpro.apcommerce.di.APCommerceComponent;
import com.disney.wdpro.base_sales_ui_lib.di.TicketSalesUIComponent;
import com.disney.wdpro.beaconanalytics.di.BeaconAnalyticsComponent;
import com.disney.wdpro.beaconservices.di.BeaconServicesComponent;
import com.disney.wdpro.commerce.admissionsoverview.di.AdmissionsOverviewComponent;
import com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponent;
import com.disney.wdpro.commercecheckout.di.CommerceCheckoutComponent;
import com.disney.wdpro.commons.deeplink.b0;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.di.DiningComponent;
import com.disney.wdpro.dinecheckin.checkin.di.DineCheckInComponent;
import com.disney.wdpro.dlr.di.a1;
import com.disney.wdpro.dlr.di.h5;
import com.disney.wdpro.dlr.di.ma;
import com.disney.wdpro.dlr.di.z;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.eservices_ui.key.component.ResortKeyComponent;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.flutter.park.fragments.SearchScreenFlutterFragment;
import com.disney.wdpro.general_ticket_sales_ui.di.GeneralTicketSalesUiComponent;
import com.disney.wdpro.geofence.di.GeofenceComponent;
import com.disney.wdpro.itinerary_cache.domain.interactor.CleanCacheInteractor;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheInteractorModule;
import com.disney.wdpro.locationservices.location_regions.di.DisneyLocationRegionsComponent;
import com.disney.wdpro.ma.detail.ui.detail.di.MADetailUiSubComponent;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponent;
import com.disney.wdpro.magicble.di.MbleComponent;
import com.disney.wdpro.mblecore.di.MbleCoreComponent;
import com.disney.wdpro.my_plans_ui.di.MyPlansComponent;
import com.disney.wdpro.opp.dine.di.OppDineComponent;
import com.disney.wdpro.park.g0;
import com.disney.wdpro.park.o0;
import com.disney.wdpro.park.settings.a0;
import com.disney.wdpro.paymentsui.di.PaymentsComponent;
import com.disney.wdpro.photopass_plus.di.PhotoPassPlusUIComponent;
import com.disney.wdpro.photopasslib.di.PhotoPassComponent;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.recommender.core.di.RecommenderComponent;
import com.disney.wdpro.sag.di.ScanAndGoComponent;
import com.disney.wdpro.secommerce.di.SpecialEventCommerceComponent;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.ticket_sales_managers.di.TicketSalesManagersComponent;
import com.disney.wdpro.ticketsandpasses.di.TicketsAndPassesComponent;
import com.disney.wdpro.ticketsandpasses.linking.di.EntitlementLinkingComponent;
import com.disney.wdpro.transportation.car_finder_ui.di.CarFinderComponent;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import io.flutter.embedding.engine.FlutterEngine;
import java.util.Arrays;
import java.util.Objects;
import javax.inject.Inject;
import javax.inject.Provider;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import yn.c0;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Instrumented
public class DLRApplication extends o0 implements c, StickyEventBusProvider, ClientIdProvider {
    private static final String THEME_ENGINE_ID = "theme-engine";
    private AdmissionsOverviewComponent admissionsOverviewComponent;
    private APCommerceCheckoutComponent apCommerceCheckoutComponent;
    private APCommerceComponent apCommerceComponent;

    @Inject
    sk0.a<com.disney.wdpro.park.analytics.i> appInstanceIdProvider;

    @Inject
    com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @Inject
    Provider<com.disney.wdpro.facilityui.maps.provider.a> baseMapProviderProvider;
    private BeaconAnalyticsComponent beaconAnalyticsComponent;
    private BeaconServicesComponent beaconServicesComponent;
    private CarFinderComponent carFinderComponent;

    @Inject
    CleanCacheInteractor cleanCacheInteractor;
    private CommerceCheckoutComponent commerceCheckoutComponent;
    private CommerceHybridComponent commerceHybridComponent;
    protected z dependencyInjector;
    private DineCheckInComponent dineCheckInComponent;
    private DiningComponent diningComponent;

    @Inject
    DLRSecretConfig dlrSecretConfig;
    private DpepCoreSubComponent dpepCoreSubComponent;
    private EntitlementLinkingComponent entitlementLinkingComponent;
    private rn.b experiencesComponent;

    @Inject
    yn.l facilityRepository;

    @Inject
    yn.m facilityStatusRepository;

    @Inject
    FlutterParkEngineManager flutterEngineManager;
    private aq.b fnBCommonsComponent;
    private GeneralTicketSalesUiComponent generalTicketSalesUiComponent;
    private GeofenceComponent geofenceComponent;
    private com.disney.wdpro.hawkeye.ui.di.k hawkeyeUiSubComponent;
    private jl.j liveChatComponent;
    private DisneyLocationRegionsComponent locationRegionsComponent;
    private MADetailUiSubComponent maDetailUiSubComponent;
    private MbleComponent mbleComponent;
    private MbleCoreComponent mbleCoreComponent;
    private z50.h messagingComponent;
    private MyPlansComponent myPlansComponent;
    private OppDineComponent oppDineComponent;
    private OrionUiSubComponent orionUiSubComponent;
    private PaymentsComponent paymentsComponent;
    private PhotoPassComponent photoPassComponent;
    private PhotoPassPlusUIComponent photoPassPlusUIComponent;

    @Inject
    ProfileEnvironment profileEnvironment;
    private v reachabilityMonitor;
    private RecommenderComponent recommmenderComponent;
    private ResortKeyComponent resortKeyComponent;
    private ScanAndGoComponent scanAndGoComponent;

    @Inject
    c0 schedulesRepository;
    private rk.d secretSettingsSubComponent;
    private SpecialEventCommerceComponent specialEventCommerceComponent;

    @Inject
    StickyEventBus stickyEventBus;

    @Inject
    cl.c themeBridge;
    private TicketSalesManagersComponent ticketSalesManagersComponent;
    private TicketSalesUIComponent ticketSalesUIComponent;
    private TicketsAndPassesComponent ticketsAndPassesComponent;

    @Inject
    a0 tripExploreNavBarOmnibusConfig;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit R(el.a aVar, FlutterEngine flutterEngine) {
        this.themeBridge.d(flutterEngine.getDartExecutor().getBinaryMessenger(), aVar, cl.m.VISTA_NOW);
        return null;
    }

    public g0 B() {
        return this.dependencyInjector;
    }

    public String C() {
        return ((com.disney.wdpro.park.analytics.i) this.appInstanceIdProvider.get()).getAppId();
    }

    protected boolean J() {
        return false;
    }

    @Subscribe
    public void S(ProfileManager.LoginDataEvent loginDataEvent) {
        if (loginDataEvent.isSuccess()) {
            this.cleanCacheInteractor.execute();
        }
    }

    @Override // com.disney.wdpro.dlr.c
    public rk.d a() {
        if (this.secretSettingsSubComponent == null) {
            this.secretSettingsSubComponent = this.dependencyInjector.a();
        }
        return this.secretSettingsSubComponent;
    }

    public rn.b c() {
        if (this.experiencesComponent == null) {
            this.experiencesComponent = this.dependencyInjector.c();
        }
        return this.experiencesComponent;
    }

    public jl.j d() {
        if (this.liveChatComponent == null) {
            this.liveChatComponent = this.dependencyInjector.d();
        }
        return this.liveChatComponent;
    }

    public c0 e() {
        return this.schedulesRepository;
    }

    public APCommerceCheckoutComponent getAPCommerceCheckoutComponent() {
        if (this.apCommerceCheckoutComponent == null) {
            this.apCommerceCheckoutComponent = this.dependencyInjector.getAPCommerceCheckoutComponent();
        }
        return this.apCommerceCheckoutComponent;
    }

    public APCommerceComponent getAPCommerceComponent() {
        if (this.apCommerceComponent == null) {
            this.apCommerceComponent = this.dependencyInjector.getAPCommerceComponent();
        }
        return this.apCommerceComponent;
    }

    public AdmissionsOverviewComponent getAdmissionsOverviewComponent() {
        if (this.admissionsOverviewComponent == null) {
            this.admissionsOverviewComponent = this.dependencyInjector.getAdmissionsOverviewComponent();
        }
        return this.admissionsOverviewComponent;
    }

    public BeaconAnalyticsComponent getBeaconAnalyticsComponent() {
        if (this.beaconAnalyticsComponent == null) {
            this.beaconAnalyticsComponent = this.dependencyInjector.getBeaconAnalyticsComponent();
        }
        return this.beaconAnalyticsComponent;
    }

    public BeaconServicesComponent getBeaconServicesComponent() {
        if (this.beaconServicesComponent == null) {
            this.beaconServicesComponent = this.dependencyInjector.getBeaconServicesComponent();
        }
        return this.beaconServicesComponent;
    }

    public CarFinderComponent getCarFinderComponent() {
        if (this.carFinderComponent == null) {
            this.carFinderComponent = this.dependencyInjector.getCarFinderComponent();
        }
        return this.carFinderComponent;
    }

    public CommerceCheckoutComponent getCommerceCheckoutComponent() {
        if (this.commerceCheckoutComponent == null) {
            this.commerceCheckoutComponent = this.dependencyInjector.getCommerceCheckoutComponent();
        }
        return this.commerceCheckoutComponent;
    }

    public CommerceHybridComponent getCommerceHybridComponent() {
        if (this.commerceHybridComponent == null) {
            this.commerceHybridComponent = this.dependencyInjector.getCommerceHybridComponent();
        }
        return this.commerceHybridComponent;
    }

    public MADetailUiSubComponent getDetailUiSubcomponent() {
        if (this.maDetailUiSubComponent == null) {
            this.maDetailUiSubComponent = this.dependencyInjector.getDetailUiSubcomponent();
        }
        return this.maDetailUiSubComponent;
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.di.DineCheckInComponentProvider
    public DineCheckInComponent getDineCheckInComponent() {
        if (this.dineCheckInComponent == null) {
            this.dineCheckInComponent = this.dependencyInjector.getDineCheckInComponent();
        }
        return this.dineCheckInComponent;
    }

    public synchronized DiningComponent getDiningComponent() {
        try {
            if (this.diningComponent == null) {
                this.diningComponent = this.dependencyInjector.getDiningComponent();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.diningComponent;
    }

    public DisneyLocationRegionsComponent getDisneyLocationRegionsComponent() {
        if (this.locationRegionsComponent == null) {
            this.locationRegionsComponent = this.dependencyInjector.getDisneyLocationRegionsComponent();
        }
        return this.locationRegionsComponent;
    }

    public DpepCoreSubComponent getDpepCoreSubComponent() {
        if (this.dpepCoreSubComponent == null) {
            this.dpepCoreSubComponent = this.dependencyInjector.getDpepCoreSubComponent();
        }
        return this.dpepCoreSubComponent;
    }

    public synchronized GeneralTicketSalesUiComponent getGeneralTicketSalesUiComponent() {
        try {
            if (this.generalTicketSalesUiComponent == null) {
                this.generalTicketSalesUiComponent = this.dependencyInjector.getGeneralTicketSalesUiComponent();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.generalTicketSalesUiComponent;
    }

    public GeofenceComponent getGeofenceComponent() {
        if (this.geofenceComponent == null) {
            this.geofenceComponent = this.dependencyInjector.getGeofenceComponent();
        }
        return this.geofenceComponent;
    }

    public ItineraryCacheApiClient getItineraryCacheApiClient() {
        return this.dependencyInjector.getItineraryCacheApiClient();
    }

    public String getLightboxClientId() {
        return Objects.toString(this.profileEnvironment.getOneIdClientId(), "");
    }

    public MbleComponent getMbleComponent() {
        if (this.mbleComponent == null) {
            this.mbleComponent = this.dependencyInjector.getMbleComponent();
        }
        return this.mbleComponent;
    }

    public MbleCoreComponent getMbleCoreComponent() {
        if (this.mbleCoreComponent == null) {
            this.mbleCoreComponent = this.dependencyInjector.getMbleCoreComponent();
        }
        return this.mbleCoreComponent;
    }

    public MyPlansComponent getMyPlansComponent() {
        if (this.myPlansComponent == null) {
            this.myPlansComponent = this.dependencyInjector.getMyPlansComponent();
        }
        return this.myPlansComponent;
    }

    public String getOAuthClientId() {
        return Objects.toString(this.profileEnvironment.getAuthzClientId(), "");
    }

    public OppDineComponent getOppDineComponent() {
        if (this.oppDineComponent == null) {
            this.oppDineComponent = this.dependencyInjector.getOppDineComponent();
        }
        return this.oppDineComponent;
    }

    public OrionUiSubComponent getOrionUiSubComponent() {
        if (this.orionUiSubComponent == null) {
            this.orionUiSubComponent = this.dependencyInjector.getOrionUiSubComponent();
        }
        return this.orionUiSubComponent;
    }

    public PaymentsComponent getPaymentsComponent() {
        if (this.paymentsComponent == null) {
            this.paymentsComponent = this.dependencyInjector.getPaymentsComponent();
        }
        return this.paymentsComponent;
    }

    public synchronized PhotoPassComponent getPhotoPassComponent() {
        try {
            if (this.photoPassComponent == null) {
                this.photoPassComponent = this.dependencyInjector.getPhotoPassComponent();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.photoPassComponent;
    }

    public synchronized PhotoPassPlusUIComponent getPhotoPassUIComponent() {
        try {
            if (this.photoPassPlusUIComponent == null) {
                this.photoPassPlusUIComponent = this.dependencyInjector.getPhotoPassUIComponent();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.photoPassPlusUIComponent;
    }

    public RecommenderComponent getRecommenderComponent() {
        if (this.recommmenderComponent == null) {
            this.recommmenderComponent = this.dependencyInjector.getRecommenderComponent();
        }
        return this.recommmenderComponent;
    }

    public ResortKeyComponent getResortKeyComponent() {
        if (this.resortKeyComponent == null) {
            this.resortKeyComponent = this.dependencyInjector.getResortKeyComponent();
        }
        return this.resortKeyComponent;
    }

    public ScanAndGoComponent getScanAndGoComponent() {
        if (this.scanAndGoComponent == null) {
            this.scanAndGoComponent = this.dependencyInjector.getScanAndGoComponent();
        }
        return this.scanAndGoComponent;
    }

    public SpecialEventCommerceComponent getSpecialEventCommerceComponent() {
        if (this.specialEventCommerceComponent == null) {
            this.specialEventCommerceComponent = this.dependencyInjector.getSpecialEventCommerceComponent();
        }
        return this.specialEventCommerceComponent;
    }

    public StickyEventBus getStickyEventBus() {
        return this.stickyEventBus;
    }

    public synchronized TicketSalesManagersComponent getTicketSalesManagersComponent() {
        try {
            if (this.ticketSalesManagersComponent == null) {
                this.ticketSalesManagersComponent = this.dependencyInjector.getTicketSalesManagersComponent();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.ticketSalesManagersComponent;
    }

    public synchronized TicketSalesUIComponent getTicketSalesUIComponent() {
        try {
            if (this.ticketSalesUIComponent == null) {
                this.ticketSalesUIComponent = this.dependencyInjector.getTicketSalesUIComponent();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.ticketSalesUIComponent;
    }

    public synchronized TicketsAndPassesComponent getTicketsAndPassesComponent() {
        try {
            if (this.ticketsAndPassesComponent == null) {
                this.ticketsAndPassesComponent = this.dependencyInjector.getTicketsAndPassesComponent();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.ticketsAndPassesComponent;
    }

    public EntitlementLinkingComponent getTicketsAndPassesLinkingComponent() {
        if (this.entitlementLinkingComponent == null) {
            this.entitlementLinkingComponent = this.dependencyInjector.getTicketsAndPassesLinkingComponent();
        }
        return this.entitlementLinkingComponent;
    }

    public x getTime() {
        return this.dependencyInjector.getTime();
    }

    public com.disney.wdpro.hawkeye.ui.di.k h() {
        return this.dependencyInjector.h();
    }

    public aq.b i() {
        if (this.fnBCommonsComponent == null) {
            this.fnBCommonsComponent = this.dependencyInjector.i();
        }
        return this.fnBCommonsComponent;
    }

    public yn.m k() {
        return this.facilityStatusRepository;
    }

    public com.disney.wdpro.analytics.g l() {
        return this.dependencyInjector.l();
    }

    public com.disney.wdpro.commons.a n() {
        return this.dependencyInjector.n();
    }

    public yn.l o() {
        return this.facilityRepository;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        LogInstrumentation.d("DLR STARTUP", "starting up");
        super.onCreate();
        if (L()) {
            return;
        }
        com.disney.wdpro.park.map.b.INSTANCE.a(this.baseMapProviderProvider);
        String link = b0.NOTIFICATION_CENTER.getLink();
        this.flutterEngineManager.createEngine(link, "experience", "/" + link, (Function1) null);
        com.disney.wdpro.commons.deeplink.q qVar = com.disney.wdpro.commons.deeplink.q.SEARCH;
        this.flutterEngineManager.createEngine(qVar.getLink(), "experience", SearchScreenFlutterFragment.Companion.withExplore(Uri.parse("/" + qVar.getLink()), this.tripExploreNavBarOmnibusConfig.a()).toString(), (Function1) null);
        if (this.tripExploreNavBarOmnibusConfig.a()) {
            this.flutterEngineManager.createEngine("homescreen", "experience", "/homescreen", (Function1) null);
            this.flutterEngineManager.createEngine("feature-menu", "experience", "/feature-menu", (Function1) null);
            final el.a aVarD = el.b.a.d(this);
            this.flutterEngineManager.createEngine(THEME_ENGINE_ID, "themeEngine", "/", Arrays.asList("isDarkMode=" + aVarD.b(), "isHighContrast=" + aVarD.c(), "viewportWidth=" + aVarD.a(), "themeName=vistaNow"), new Function1() { // from class: com.disney.wdpro.dlr.d
                public final Object invoke(Object obj) {
                    return this.a.R(aVarD, (FlutterEngine) obj);
                }
            });
        }
    }

    public com.disney.wdpro.dash.d r() {
        return this.dependencyInjector.r();
    }

    public com.disney.wdpro.httpclient.a0 t() {
        return this.dependencyInjector.t();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected dagger.android.b<? extends dagger.android.support.b> v() {
        z zVarA = h5.e().b(new a1(this)).d(new ma(D())).c(new ItineraryCacheInteractorModule(this)).a();
        this.dependencyInjector = zVarA;
        zVarA.f(this);
        return this.dependencyInjector;
    }
}
