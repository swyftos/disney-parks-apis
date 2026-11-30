package com.disney.wdpro.android.mdx.application;

import android.net.Uri;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_core.di.ClientIdProvider;
import com.disney.dpep_core.di.DpepCoreSubComponent;
import com.disney.dpep_profile.StickyEventBusProvider;
import com.disney.wdpro.android.mdx.application.di.c5;
import com.disney.wdpro.android.mdx.application.di.e2;
import com.disney.wdpro.android.mdx.application.di.g3;
import com.disney.wdpro.android.mdx.application.di.ka;
import com.disney.wdpro.android.mdx.application.di.n9;
import com.disney.wdpro.android.mdx.application.di.r8;
import com.disney.wdpro.android.mdx.application.di.w;
import com.disney.wdpro.android.mdx.application.di.w2;
import com.disney.wdpro.ap_commerce_checkout.di.APCommerceCheckoutComponent;
import com.disney.wdpro.apcommerce.di.APCommerceComponent;
import com.disney.wdpro.base_sales_ui_lib.di.TicketSalesUIComponent;
import com.disney.wdpro.beaconanalytics.di.BeaconAnalyticsComponent;
import com.disney.wdpro.beaconservices.di.BeaconServicesComponent;
import com.disney.wdpro.commerce.admissionsoverview.di.AdmissionsOverviewComponent;
import com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponent;
import com.disney.wdpro.commercecheckout.di.CommerceCheckoutComponent;
import com.disney.wdpro.commons.deeplink.d0;
import com.disney.wdpro.commons.deeplink.r;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.di.DiningComponent;
import com.disney.wdpro.dinecheckin.checkin.di.DineCheckInComponent;
import com.disney.wdpro.eservices_ui.commons.component.ResortCommonsComponent;
import com.disney.wdpro.eservices_ui.key.component.ResortKeyComponent;
import com.disney.wdpro.eservices_ui.olci.component.ResortOlciComponent;
import com.disney.wdpro.eservices_ui.resort.component.ResortUIComponent;
import com.disney.wdpro.eservices_ui.resort.self_encode.di.SelfEncodeComponent;
import com.disney.wdpro.family_and_friends_ui.di.FriendsComponent;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.flutter.park.fragments.SearchScreenFlutterFragment;
import com.disney.wdpro.geofence.di.GeofenceComponent;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.z;
import com.disney.wdpro.itinerary_cache.domain.interactor.CleanCacheInteractor;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheInteractorModule;
import com.disney.wdpro.locationservices.location_regions.di.DisneyLocationRegionsComponent;
import com.disney.wdpro.ma.detail.ui.detail.di.MADetailUiSubComponent;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponent;
import com.disney.wdpro.ma.orion.ui.pam.fragments.OrionTripsTabFragment;
import com.disney.wdpro.ma.support.app_setup.foreground.MAForegroundDispatcher;
import com.disney.wdpro.magicble.di.MbleComponent;
import com.disney.wdpro.mblecore.di.MbleCoreComponent;
import com.disney.wdpro.mmdp.di.MmdpUiSubComponent;
import com.disney.wdpro.my_plans_ui.di.MyPlansComponent;
import com.disney.wdpro.opp.dine.di.OppDineComponent;
import com.disney.wdpro.park.adobe.q;
import com.disney.wdpro.park.g0;
import com.disney.wdpro.park.o0;
import com.disney.wdpro.park.settings.b0;
import com.disney.wdpro.paymentsui.di.PaymentsComponent;
import com.disney.wdpro.photopass_plus.abtesting.ExperienceType;
import com.disney.wdpro.photopass_plus.di.PhotoPassPlusUIComponent;
import com.disney.wdpro.photopasslib.di.MdxPhotopassComponent;
import com.disney.wdpro.photopasslib.di.PhotoPassComponent;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.recommender.core.di.RecommenderComponent;
import com.disney.wdpro.reservation_mods.di.ReservationModsComponent;
import com.disney.wdpro.sag.di.ScanAndGoComponent;
import com.disney.wdpro.secommerce.di.SpecialEventCommerceComponent;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.disney.wdpro.ticket_sales_managers.di.TicketSalesManagersComponent;
import com.disney.wdpro.ticketcommerce.di.TicketCommerceComponent;
import com.disney.wdpro.ticketsandpasses.di.TicketsAndPassesComponent;
import com.disney.wdpro.ticketsandpasses.linking.di.EntitlementLinkingComponent;
import com.disney.wdpro.transportation.car_finder_ui.di.CarFinderComponent;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import fl.DeviceConfig;
import io.flutter.embedding.engine.FlutterEngine;
import java.util.Arrays;
import java.util.Objects;
import javax.inject.Inject;
import javax.inject.Provider;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oo.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
public class MdxApplication extends o0 implements f, StickyEventBusProvider, ClientIdProvider {
    private static final String THEME_ENGINE_ID = "theme-engine";
    private ExperienceType abExperienceType = ExperienceType.UNDEFINED;
    private AdmissionsOverviewComponent admissionsOverviewComponent;
    private com.disney.wdpro.commons.a androidRefCommonsComponent;
    private APCommerceCheckoutComponent apCommerceCheckoutComponent;
    private APCommerceComponent apCommerceComponent;
    private String appInstanceId;
    private ReservationModsComponent appMonetizationComponent;

    @Inject
    AuthenticationManager authenticationManager;

    @Inject
    Provider<com.disney.wdpro.facilityui.maps.provider.a> baseMapProviderProvider;
    private BeaconAnalyticsComponent beaconAnalyticsComponent;
    private BeaconServicesComponent beaconServicesComponent;

    @Inject
    StickyEventBus bus;

    @Inject
    q campaignHelper;
    private CarFinderComponent carFinderComponent;

    @Inject
    CleanCacheInteractor cleanCacheInteractor;
    private CommerceCheckoutComponent commerceCheckoutComponent;
    private CommerceHybridComponent commerceHybridComponent;
    private com.disney.wdpro.dash.d dashComponent;
    private DineCheckInComponent dineCheckInComponent;
    private DiningComponent diningComponent;
    private DpepCoreSubComponent dpepCoreSubComponent;
    private EntitlementLinkingComponent entitlementLinkingComponent;
    private ho.b experiencesComponent;

    @Inject
    oo.m facilityRepository;

    @Inject
    oo.n facilityStatusRepository;
    private g3 finderComponent;

    @Inject
    FlutterParkEngineManager flutterEngineManager;
    private qq.b fnBCommonsComponent;
    private FriendsComponent friendsComponent;
    private GeofenceComponent geofenceComponent;
    private com.disney.wdpro.hawkeye.ui.di.k hawkeyeUiSubComponent;
    private cm.j liveChatComponent;
    private DisneyLocationRegionsComponent locationRegionsComponent;
    private MADetailUiSubComponent maDetailUiSubComponent;

    @Inject
    MAForegroundDispatcher maForegroundDispatcher;
    private MbleComponent mbleComponent;
    private MbleCoreComponent mbleCoreComponent;
    protected r8 mdxComponent;
    private n9 mdxManagerComponent;
    private MdxPhotopassComponent mdxPhotopassComponent;

    @Inject
    c5 mdxSecretConfig;

    @Inject
    g mdxSession;
    private ka mdxUtilityComponent;
    private l60.h messagingComponent;
    private MmdpUiSubComponent mmdpUiSubComponent;
    private MyPlansComponent myPlansComponent;
    private z oAuthComponent;
    private OppDineComponent oppDineComponent;
    private OrionUiSubComponent orionUiSubComponent;
    private PaymentsComponent paymentsComponent;
    private PhotoPassPlusUIComponent photoPassPlusComponent;

    @Inject
    ProfileEnvironment profileEnvironment;
    private s50.a qrCodeLibComponent;
    private RecommenderComponent recommmenderComponent;
    private u60.o reservationsLinkingComponent;
    private ResortCommonsComponent resortCommonsComponent;
    private ResortKeyComponent resortKeyComponent;
    private ResortOlciComponent resortOlciComponent;
    private ResortUIComponent resortUIComponent;
    private ScanAndGoComponent scanAndGoComponent;

    @Inject
    e0 schedulesRepository;
    private rk.d secretSettingsSubComponent;
    private SelfEncodeComponent selfEncodeComponent;
    private SpecialEventCommerceComponent specialEventCommerceComponent;

    @Inject
    dl.c themeBridge;
    private TicketCommerceComponent ticketCommerceComponent;
    private TicketSalesUIComponent ticketSalesComponent;
    private TicketSalesManagersComponent ticketSalesManagersComponent;
    private TicketsAndPassesComponent ticketsAndPassesComponent;

    @Inject
    b0 tripExploreNavBarOmnibusConfig;
    private s90.o wayfindingUIComponent;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit Z(DeviceConfig deviceConfig, FlutterEngine flutterEngine) {
        this.themeBridge.d(flutterEngine.getDartExecutor().getBinaryMessenger(), deviceConfig, dl.m.VISTA_NOW);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected dagger.android.b<? extends dagger.android.support.b> B() {
        r8 r8VarB = e2.e().a(new com.disney.wdpro.android.mdx.application.di.d(this)).f(new com.disney.wdpro.android.mdx.photopass.b()).e(new ItineraryCacheInteractorModule(this)).c(new w(J())).d(new w2()).b();
        this.mdxComponent = r8VarB;
        r8VarB.j(this);
        return this.mdxComponent;
    }

    public g0 H() {
        return this.mdxComponent;
    }

    public String I() {
        return this.appInstanceId;
    }

    protected boolean P() {
        return false;
    }

    public ExperienceType X() {
        return this.abExperienceType;
    }

    public r8 Y() {
        return this.mdxComponent;
    }

    @Override // com.disney.wdpro.android.mdx.application.f, rk.c
    public rk.d a() {
        if (this.secretSettingsSubComponent == null) {
            this.secretSettingsSubComponent = this.mdxComponent.a();
        }
        return this.secretSettingsSubComponent;
    }

    @Subscribe
    public void a0(ProfileManager.LoginDataEvent loginDataEvent) {
        if (loginDataEvent.isSuccess()) {
            this.cleanCacheInteractor.execute();
        }
    }

    @Subscribe
    public void b0(ProfileManager.LogoutDataEvent logoutDataEvent) {
        this.mdxSession.a();
        this.campaignHelper.z();
    }

    public ho.b c() {
        if (this.experiencesComponent == null) {
            this.experiencesComponent = this.mdxComponent.c();
        }
        return this.experiencesComponent;
    }

    public cm.j d() {
        if (this.liveChatComponent == null) {
            this.liveChatComponent = this.mdxComponent.d();
        }
        return this.liveChatComponent;
    }

    public e0 e() {
        return this.schedulesRepository;
    }

    public u60.o f() {
        if (this.reservationsLinkingComponent == null) {
            this.reservationsLinkingComponent = this.mdxComponent.f();
        }
        return this.reservationsLinkingComponent;
    }

    public APCommerceCheckoutComponent getAPCommerceCheckoutComponent() {
        if (this.apCommerceCheckoutComponent == null) {
            this.apCommerceCheckoutComponent = this.mdxComponent.getAPCommerceCheckoutComponent();
        }
        return this.apCommerceCheckoutComponent;
    }

    public APCommerceComponent getAPCommerceComponent() {
        if (this.apCommerceComponent == null) {
            this.apCommerceComponent = this.mdxComponent.getAPCommerceComponent();
        }
        return this.apCommerceComponent;
    }

    public AdmissionsOverviewComponent getAdmissionsOverviewComponent() {
        if (this.admissionsOverviewComponent == null) {
            this.admissionsOverviewComponent = this.mdxComponent.getAdmissionsOverviewComponent();
        }
        return this.admissionsOverviewComponent;
    }

    public BeaconAnalyticsComponent getBeaconAnalyticsComponent() {
        if (this.beaconAnalyticsComponent == null) {
            this.beaconAnalyticsComponent = this.mdxComponent.getBeaconAnalyticsComponent();
        }
        return this.beaconAnalyticsComponent;
    }

    public BeaconServicesComponent getBeaconServicesComponent() {
        if (this.beaconServicesComponent == null) {
            this.beaconServicesComponent = this.mdxComponent.getBeaconServicesComponent();
        }
        return this.beaconServicesComponent;
    }

    public CarFinderComponent getCarFinderComponent() {
        if (this.carFinderComponent == null) {
            this.carFinderComponent = this.mdxComponent.getCarFinderComponent();
        }
        return this.carFinderComponent;
    }

    public CommerceCheckoutComponent getCommerceCheckoutComponent() {
        if (this.commerceCheckoutComponent == null) {
            this.commerceCheckoutComponent = this.mdxComponent.getCommerceCheckoutComponent();
        }
        return this.commerceCheckoutComponent;
    }

    public CommerceHybridComponent getCommerceHybridComponent() {
        if (this.commerceHybridComponent == null) {
            this.commerceHybridComponent = this.mdxComponent.getCommerceHybridComponent();
        }
        return this.commerceHybridComponent;
    }

    @NotNull
    public MADetailUiSubComponent getDetailUiSubcomponent() {
        if (this.maDetailUiSubComponent == null) {
            this.maDetailUiSubComponent = this.mdxComponent.getDetailUiSubcomponent();
        }
        return this.maDetailUiSubComponent;
    }

    public DineCheckInComponent getDineCheckInComponent() {
        if (this.dineCheckInComponent == null) {
            this.dineCheckInComponent = this.mdxComponent.getDineCheckInComponent();
        }
        return this.dineCheckInComponent;
    }

    public DiningComponent getDiningComponent() {
        if (this.diningComponent == null) {
            this.diningComponent = this.mdxComponent.getDiningComponent();
        }
        return this.diningComponent;
    }

    @NotNull
    public DisneyLocationRegionsComponent getDisneyLocationRegionsComponent() {
        if (this.locationRegionsComponent == null) {
            this.locationRegionsComponent = this.mdxComponent.getDisneyLocationRegionsComponent();
        }
        return this.locationRegionsComponent;
    }

    @Override // com.disney.wdpro.android.mdx.application.f, com.disney.dpep_core.di.DpepCoreSubComponentProvider
    public DpepCoreSubComponent getDpepCoreSubComponent() {
        if (this.dpepCoreSubComponent == null) {
            this.dpepCoreSubComponent = this.mdxComponent.getDpepCoreSubComponent();
        }
        return this.dpepCoreSubComponent;
    }

    public FriendsComponent getFriendsComponent() {
        if (this.friendsComponent == null) {
            this.friendsComponent = this.mdxComponent.getFriendsComponent();
        }
        return this.friendsComponent;
    }

    public GeofenceComponent getGeofenceComponent() {
        if (this.geofenceComponent == null) {
            this.geofenceComponent = this.mdxComponent.getGeofenceComponent();
        }
        return this.geofenceComponent;
    }

    public ItineraryCacheApiClient getItineraryCacheApiClient() {
        return this.mdxComponent.getItineraryCacheApiClient();
    }

    @Override // com.disney.dpep_core.di.ClientIdProvider
    public String getLightboxClientId() {
        return Objects.toString(this.profileEnvironment.getOneIdClientId(), C4Constants.LogDomain.DEFAULT);
    }

    public MbleComponent getMbleComponent() {
        if (this.mbleComponent == null) {
            this.mbleComponent = this.mdxComponent.getMbleComponent();
        }
        return this.mbleComponent;
    }

    public MbleCoreComponent getMbleCoreComponent() {
        if (this.mbleCoreComponent == null) {
            this.mbleCoreComponent = this.mdxComponent.getMbleCoreComponent();
        }
        return this.mbleCoreComponent;
    }

    @Override // com.disney.wdpro.android.mdx.application.di.p7
    public MdxPhotopassComponent getMdxPhotoPassComponent() {
        if (this.mdxPhotopassComponent == null) {
            this.mdxPhotopassComponent = this.mdxComponent.getMdxPhotoPassComponent();
        }
        return this.mdxPhotopassComponent;
    }

    public MmdpUiSubComponent getMmdpUiSubComponent() {
        if (this.mmdpUiSubComponent == null) {
            this.mmdpUiSubComponent = this.mdxComponent.getMmdpUiSubComponent();
        }
        return this.mmdpUiSubComponent;
    }

    public MyPlansComponent getMyPlansComponent() {
        if (this.myPlansComponent == null) {
            this.myPlansComponent = this.mdxComponent.getMyPlansComponent();
        }
        return this.myPlansComponent;
    }

    @Override // com.disney.dpep_core.di.ClientIdProvider
    public String getOAuthClientId() {
        return Objects.toString(this.profileEnvironment.getAuthzClientId(), C4Constants.LogDomain.DEFAULT);
    }

    public OppDineComponent getOppDineComponent() {
        if (this.oppDineComponent == null) {
            this.oppDineComponent = this.mdxComponent.getOppDineComponent();
        }
        return this.oppDineComponent;
    }

    public OrionUiSubComponent getOrionUiSubComponent() {
        if (this.orionUiSubComponent == null) {
            this.orionUiSubComponent = this.mdxComponent.getOrionUiSubComponent();
        }
        return this.orionUiSubComponent;
    }

    public PaymentsComponent getPaymentsComponent() {
        if (this.paymentsComponent == null) {
            this.paymentsComponent = this.mdxComponent.getPaymentsComponent();
        }
        return this.paymentsComponent;
    }

    public PhotoPassComponent getPhotoPassComponent() {
        return getMdxPhotoPassComponent().getMdxPhotoPassComponent();
    }

    public PhotoPassPlusUIComponent getPhotoPassUIComponent() {
        if (this.photoPassPlusComponent == null) {
            this.photoPassPlusComponent = this.mdxComponent.getPhotoPassUIComponent();
        }
        return this.photoPassPlusComponent;
    }

    public RecommenderComponent getRecommenderComponent() {
        if (this.recommmenderComponent == null) {
            this.recommmenderComponent = this.mdxComponent.getRecommenderComponent();
        }
        return this.recommmenderComponent;
    }

    public ReservationModsComponent getReservationModsComponent() {
        if (this.appMonetizationComponent == null) {
            this.appMonetizationComponent = this.mdxComponent.getReservationModsComponent();
        }
        return this.appMonetizationComponent;
    }

    public ResortCommonsComponent getResortCommonsComponent() {
        if (this.resortCommonsComponent == null) {
            this.resortCommonsComponent = this.mdxComponent.getResortCommonsComponent();
        }
        return this.resortCommonsComponent;
    }

    public ResortKeyComponent getResortKeyComponent() {
        if (this.resortKeyComponent == null) {
            this.resortKeyComponent = this.mdxComponent.getResortKeyComponent();
        }
        return this.resortKeyComponent;
    }

    public ResortOlciComponent getResortOlciComponentProvider() {
        if (this.resortOlciComponent == null) {
            this.resortOlciComponent = this.mdxComponent.getResortOlciComponentProvider();
        }
        return this.resortOlciComponent;
    }

    public SelfEncodeComponent getResortSelfEncodeComponent() {
        if (this.selfEncodeComponent == null) {
            this.selfEncodeComponent = this.mdxComponent.getResortSelfEncodeComponent();
        }
        return this.selfEncodeComponent;
    }

    public ResortUIComponent getResortUiComponent() {
        if (this.resortUIComponent == null) {
            this.resortUIComponent = this.mdxComponent.getResortUiComponent();
        }
        return this.resortUIComponent;
    }

    public ScanAndGoComponent getScanAndGoComponent() {
        if (this.scanAndGoComponent == null) {
            this.scanAndGoComponent = this.mdxComponent.getScanAndGoComponent();
        }
        return this.scanAndGoComponent;
    }

    public SpecialEventCommerceComponent getSpecialEventCommerceComponent() {
        if (this.specialEventCommerceComponent == null) {
            this.specialEventCommerceComponent = this.mdxComponent.getSpecialEventCommerceComponent();
        }
        return this.specialEventCommerceComponent;
    }

    @Override // com.disney.dpep_profile.StickyEventBusProvider
    public StickyEventBus getStickyEventBus() {
        return this.bus;
    }

    public TicketCommerceComponent getTicketCommerceComponent() {
        if (this.ticketCommerceComponent == null) {
            this.ticketCommerceComponent = this.mdxComponent.getTicketCommerceComponent();
        }
        return this.ticketCommerceComponent;
    }

    public TicketSalesManagersComponent getTicketSalesManagersComponent() {
        if (this.ticketSalesManagersComponent == null) {
            this.ticketSalesManagersComponent = this.mdxComponent.getTicketSalesManagersComponent();
        }
        return this.ticketSalesManagersComponent;
    }

    public TicketSalesUIComponent getTicketSalesUIComponent() {
        if (this.ticketSalesComponent == null) {
            this.ticketSalesComponent = this.mdxComponent.getTicketSalesUIComponent();
        }
        return this.ticketSalesComponent;
    }

    public TicketsAndPassesComponent getTicketsAndPassesComponent() {
        if (this.ticketsAndPassesComponent == null) {
            this.ticketsAndPassesComponent = this.mdxComponent.getTicketsAndPassesComponent();
        }
        return this.ticketsAndPassesComponent;
    }

    public EntitlementLinkingComponent getTicketsAndPassesLinkingComponent() {
        if (this.entitlementLinkingComponent == null) {
            this.entitlementLinkingComponent = this.mdxComponent.getTicketsAndPassesLinkingComponent();
        }
        return this.entitlementLinkingComponent;
    }

    public x getTime() {
        return this.mdxComponent.getTime();
    }

    @NotNull
    public com.disney.wdpro.hawkeye.ui.di.k i() {
        if (this.hawkeyeUiSubComponent == null) {
            this.hawkeyeUiSubComponent = this.mdxComponent.i();
        }
        return this.hawkeyeUiSubComponent;
    }

    public qq.b k() {
        if (this.fnBCommonsComponent == null) {
            this.fnBCommonsComponent = this.mdxComponent.k();
        }
        return this.fnBCommonsComponent;
    }

    public oo.n m() {
        return this.facilityStatusRepository;
    }

    public s90.o o() {
        if (this.wayfindingUIComponent == null) {
            this.wayfindingUIComponent = this.mdxComponent.o();
        }
        return this.wayfindingUIComponent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        super.onCreate();
        if (R()) {
            return;
        }
        com.disney.wdpro.park.map.b.INSTANCE.a(this.baseMapProviderProvider);
        this.bus.register(this);
        this.appInstanceId = am.a.a(this, jl.a.APP_INSTANCE_ID_QUALIFIER);
        this.maForegroundDispatcher.initialize();
        String link = d0.NOTIFICATION_CENTER.getLink();
        this.flutterEngineManager.createEngine(link, "experience", "/" + link, (Function1) null);
        r rVar = r.SEARCH;
        this.flutterEngineManager.createEngine(rVar.getLink(), "experience", SearchScreenFlutterFragment.Companion.withExplore(Uri.parse("/" + rVar.getLink()), this.tripExploreNavBarOmnibusConfig.a()).toString(), (Function1) null);
        if (this.tripExploreNavBarOmnibusConfig.a()) {
            OrionTripsTabFragment.Companion.preWarmEngine(this.flutterEngineManager);
            this.flutterEngineManager.createEngine("homescreen", "experience", "/homescreen", (Function1) null);
            this.flutterEngineManager.createEngine("feature-menu", "experience", "/feature-menu", (Function1) null);
            final DeviceConfig deviceConfigD = fl.b.a.d(this);
            this.flutterEngineManager.createEngine(THEME_ENGINE_ID, "themeEngine", "/", Arrays.asList("isDarkMode=" + deviceConfigD.getIsDarkMode(), "isHighContrast=" + deviceConfigD.getIsHighContrast(), "viewportWidth=" + deviceConfigD.getViewportWidthDp(), "themeName=vistaNow"), new Function1() { // from class: com.disney.wdpro.android.mdx.application.b
                public final Object invoke(Object obj) {
                    return this.a.Z(deviceConfigD, (FlutterEngine) obj);
                }
            });
        }
    }

    public com.disney.wdpro.analytics.g p() {
        return this.mdxComponent.p();
    }

    public com.disney.wdpro.commons.a r() {
        if (this.androidRefCommonsComponent == null) {
            this.androidRefCommonsComponent = this.mdxComponent.r();
        }
        return this.androidRefCommonsComponent;
    }

    @Override // com.disney.wdpro.android.mdx.application.di.p7
    public n9 s() {
        if (this.mdxManagerComponent == null) {
            this.mdxManagerComponent = this.mdxComponent.s();
        }
        return this.mdxManagerComponent;
    }

    public s50.a t() {
        if (this.qrCodeLibComponent == null) {
            this.qrCodeLibComponent = this.mdxComponent.t();
        }
        return this.qrCodeLibComponent;
    }

    public oo.m u() {
        return this.facilityRepository;
    }

    public com.disney.wdpro.dash.d x() {
        if (this.dashComponent == null) {
            this.dashComponent = this.mdxComponent.x();
        }
        return this.dashComponent;
    }

    public z z() {
        if (this.oAuthComponent == null) {
            this.oAuthComponent = this.mdxComponent.z();
        }
        return this.oAuthComponent;
    }
}
