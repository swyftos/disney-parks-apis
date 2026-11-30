package com.disney.wdpro.android.mdx.application.di;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.braze.Braze;
import com.braze.configuration.BrazeConfig;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridSecretConfig;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutEnvironment;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.handlers.UCLifecycleHandlerImpl;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.config.api.RemoteConfigProvider;
import com.disney.wdpro.eservices_ui.key.domain.ResortItemsChangeHandler;
import com.disney.wdpro.eservices_ui.key.oauth.OAuthKeyListener;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.flutter.park.das.DasEligibilityProvider;
import com.disney.wdpro.flutter.park.fragments.SearchScreenFlutterFragment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.couchbase.CBMyPlansDAO;
import com.disney.wdpro.itinerary_cache.couchbase.CBMyPlansDashboardDAO;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.itinerary_cache.domain.interactor.GetMyPlansTtlInteractor;
import com.disney.wdpro.itinerary_cache.domain.interactor.GetMyPlansTtlInteractorImpl;
import com.disney.wdpro.itinerary_cache.domain.notification.ItineraryCacheChangesNotifier;
import com.disney.wdpro.ma.das.api.DasApi;
import com.disney.wdpro.magicble.auth.MbleOAuthListener;
import com.disney.wdpro.magicble.manager.MbleManager;
import com.disney.wdpro.my_plans_ui.MyPlansConfiguration;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManager;
import com.disney.wdpro.my_plans_ui.model.UIDiningItem;
import com.disney.wdpro.my_plans_ui.model.UIEECItem;
import com.disney.wdpro.my_plans_ui.model.UIFDSItem;
import com.disney.wdpro.my_plans_ui.model.UIFastPassItem;
import com.disney.wdpro.my_plans_ui.model.UIFlexEntitlementItem;
import com.disney.wdpro.my_plans_ui.model.UILineEntitlementItem;
import com.disney.wdpro.my_plans_ui.model.UINonBookableAttractionItem;
import com.disney.wdpro.my_plans_ui.model.UINonBookableItem;
import com.disney.wdpro.my_plans_ui.model.UINonBookableQSRItem;
import com.disney.wdpro.my_plans_ui.model.UINonStandardFastPassItem;
import com.disney.wdpro.my_plans_ui.model.UIParkPassItem;
import com.disney.wdpro.my_plans_ui.model.UIPersonalScheduleItem;
import com.disney.wdpro.my_plans_ui.model.UIResortItem;
import com.disney.wdpro.my_plans_ui.model.transformer.DineItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.EECItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.FDSItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.FastPassItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.FastPassNonStandardItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.FastPassStandardItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.FlexEntitlementItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.ItineraryItemTransformerUtils;
import com.disney.wdpro.my_plans_ui.model.transformer.LineEntitlementItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.NonBookableItemsTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.NonBookableQSRTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.NonBookableTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.ParkPassItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.PersonalScheduleItemTransformer;
import com.disney.wdpro.my_plans_ui.model.transformer.ResortItemTransformer;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.park.model.ContactUsValidator;
import com.disney.wdpro.park.model.DefaultContactUsValidator;
import com.disney.wdpro.photopasslib.authentication.PhotoPassOAuthListener;
import com.disney.wdpro.profile_ui.authentication.OAuthNotifier;
import com.disney.wdpro.profile_ui.listeners.AffiliationsUpdater;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.sag.authentication.ScanAndGoAuthListener;
import com.disney.wdpro.service.ItineraryConfiguration;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.fastpass.FastPassItem;
import com.disney.wdpro.service.model.line_entitlement.FDSItem;
import com.disney.wdpro.service.model.line_entitlement.FlexEntitlementItem;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementItem;
import com.disney.wdpro.service.model.non_bookable.NonBookableItem;
import com.disney.wdpro.service.model.non_bookable.PersonalScheduleItem;
import com.disney.wdpro.service.model.non_dine_reservable_experience.NDREItem;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Instrumented
public class d {
    private final Application application;

    class a implements com.disney.wdpro.park.settings.x {
        private final boolean flutterSearchEnabledSecretSettings;
        private final boolean isFlutterSearchScreenEnabled;
        private final boolean isValidAppVersion;
        private final String minAppVersionForFlutterSearchScreenUI;
        final /* synthetic */ com.disney.wdpro.commons.utils.a val$appVersionUtils;
        final /* synthetic */ FlutterParkEngineManager val$flutterParkEngineManager;
        final /* synthetic */ com.disney.wdpro.park.settings.u val$parkLibSecretConfig;
        final /* synthetic */ RemoteConfiguration val$remoteConfiguration;
        final /* synthetic */ com.disney.wdpro.park.settings.b0 val$tripExploreNavBarOmnibusConfig;

        a(RemoteConfiguration remoteConfiguration, com.disney.wdpro.park.settings.u uVar, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.park.settings.b0 b0Var, FlutterParkEngineManager flutterParkEngineManager) {
            this.val$remoteConfiguration = remoteConfiguration;
            this.val$parkLibSecretConfig = uVar;
            this.val$appVersionUtils = aVar;
            this.val$tripExploreNavBarOmnibusConfig = b0Var;
            this.val$flutterParkEngineManager = flutterParkEngineManager;
            String str = (String) remoteConfiguration.getAsType("minAppVersionForFlutterSearchScreenUI", String.class);
            this.minAppVersionForFlutterSearchScreenUI = str;
            boolean zS = uVar.s();
            this.flutterSearchEnabledSecretSettings = zS;
            boolean zB = aVar.b(str, false);
            this.isValidAppVersion = zB;
            this.isFlutterSearchScreenEnabled = zS || zB;
        }

        public void a(Fragment fragment, String str) {
            if (this.isFlutterSearchScreenEnabled) {
                ((SearchScreenFlutterFragment) fragment).showSearchFromDeepLink(str, this.val$tripExploreNavBarOmnibusConfig.a());
            } else {
                ((com.disney.wdpro.facilityui.search.d0) fragment).n1(str);
            }
        }

        @NotNull
        public Fragment b() {
            return this.isFlutterSearchScreenEnabled ? SearchScreenFlutterFragment.Companion.newInstance(this.val$flutterParkEngineManager, (String) null, this.val$tripExploreNavBarOmnibusConfig.a()) : new com.disney.wdpro.facilityui.search.d0();
        }
    }

    class b implements com.disney.wdpro.commons.n.b {
        b() {
        }

        public String a() {
            return "finder-private.82610";
        }

        public String b() {
            return "finder.82610";
        }
    }

    public d(Application application) {
        this.application = application;
    }

    @Singleton
    public az.a a(Application application, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return new c40.a(application, application.getString(vk.k.app_name), "8.26.1", eVar);
    }

    @Singleton
    Context b() {
        return this.application.getApplicationContext();
    }

    @Singleton
    protected com.disney.wdpro.park.braze.c c(com.disney.wdpro.park.braze.b bVar, Context context) {
        Braze.configure(context, new BrazeConfig.Builder().setApiKey(bVar.m()).setGeofencesEnabled(true).setAutomaticGeofenceRequestsEnabled(true).setFirebaseCloudMessagingSenderIdKey(bVar.B()).build());
        return new com.disney.wdpro.park.braze.d(Braze.getInstance(context), false);
    }

    @Singleton
    ContactUsValidator d() {
        return new DefaultContactUsValidator();
    }

    @Singleton
    DasEligibilityProvider e(DasApi dasApi) {
        return new com.disney.wdpro.park.das.a(dasApi);
    }

    @Singleton
    public GetMyPlansTtlInteractor f(MyPlansRepository myPlansRepository) {
        return new GetMyPlansTtlInteractorImpl(myPlansRepository, 900);
    }

    @Singleton
    x80.a g(RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, AuthenticationManager authenticationManager, ProfileManager profileManager, com.disney.wdpro.analytics.k kVar, UniversalCheckoutEnvironment universalCheckoutEnvironment, UniversalCheckoutDataManager universalCheckoutDataManager, UniversalCheckoutConfiguration universalCheckoutConfiguration, CommerceHybridSecretConfig commerceHybridSecretConfig, GlobalResourceManager globalResourceManager) {
        return new UCLifecycleHandlerImpl(remoteConfiguration, aVar, authenticationManager, profileManager, kVar, universalCheckoutEnvironment, universalCheckoutDataManager, universalCheckoutConfiguration, commerceHybridSecretConfig, globalResourceManager);
    }

    @Singleton
    ItineraryCacheChangesNotifier h(ResortItemsChangeHandler resortItemsChangeHandler) {
        return new ItineraryCacheChangesNotifier.Builder().addChangeListener(ResortItem.class, resortItemsChangeHandler).build();
    }

    @Singleton
    ItineraryConfiguration i(com.disney.wdpro.park.settings.b0 b0Var) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add("enableNdre=true");
        arrayList.add("enableea=true");
        map.put("X-Disney-Internal-Service-FeatureToggle", arrayList);
        return new ItineraryConfiguration.Builder().withItineraryPath("plan/wdw-itinerary-api/api/v1/itinerary-items").withCancelActivityReservationPath("plan/wdw-itinerary-api/api/v1/reservations/activity").withItineraryHeaders(map).withTripExploreEnabled(b0Var.a()).build();
    }

    @Singleton
    com.disney.wdpro.park.util.m j(final MbleManager mbleManager) {
        Objects.requireNonNull(mbleManager);
        return new com.disney.wdpro.park.util.m() { // from class: com.disney.wdpro.android.mdx.application.di.c
            public final void a() {
                mbleManager.startLocationTracking();
            }
        };
    }

    @Singleton
    MyPlansConfiguration k(Context context, Vendomatic vendomatic, MyPlansManager myPlansManager, @Named("my_plans_adapters") Map<Integer, com.disney.wdpro.commons.adapter.c> map, ItineraryItemTransformerUtils itineraryItemTransformerUtils, OppConfiguration oppConfiguration) {
        HashMap map2 = new HashMap();
        map2.put(ResortItem.class, new ResortItemTransformer(UIResortItem.class, itineraryItemTransformerUtils));
        map2.put(DiningItem.class, new DineItemTransformer(UIDiningItem.class));
        map2.put(NonBookableItem.class, new NonBookableItemsTransformer(new NonBookableTransformer(UINonBookableItem.class), new NonBookableQSRTransformer(UINonBookableQSRItem.class), new NonBookableTransformer(UINonBookableAttractionItem.class)));
        map2.put(PersonalScheduleItem.class, new PersonalScheduleItemTransformer(UIPersonalScheduleItem.class));
        map2.put(FastPassItem.class, new FastPassItemTransformer(new FastPassStandardItemTransformer(UIFastPassItem.class), new FastPassNonStandardItemTransformer(UINonStandardFastPassItem.class), new ParkPassItemTransformer(UIParkPassItem.class)));
        map2.put(NDREItem.class, new EECItemTransformer(UIEECItem.class));
        map2.put(FDSItem.class, new FDSItemTransformer(UIFDSItem.class));
        map2.put(LineEntitlementItem.class, new LineEntitlementItemTransformer(UILineEntitlementItem.class));
        map2.put(FlexEntitlementItem.class, new FlexEntitlementItemTransformer(UIFlexEntitlementItem.class));
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(com.disney.wdpro.commons.deeplink.q0.c(com.disney.wdpro.commons.deeplink.q0.a(context, new com.disney.wdpro.httpclient.j0.c().a(com.disney.wdpro.commons.deeplink.x.MY_GENIE_DAY.getLink()).c("tab", "day").toString()))).m();
        return new MyPlansConfiguration.Builder().withDestinationCode(DestinationCode.WDW).withResortOLCIGate(vendomatic.getResortOlciGate()).withResortOLCIEnabled(vendomatic.isResortOLCIEnabled()).withMyPlansManager(myPlansManager).withSectionAdapters(map).withTransformerMap(map2).withOrderFoodIntent(oppConfiguration.getOppNavigationConfig().getRestaurantListIntent()).withCancelActivityReservationPhone("(407) 939-7895").withLinkToAccountNavigationEntry(am.d.b(context)).withPartyOnBoardedNavigationEntry(intentNavigationEntryM).withPartyNotOnBoardedNavigationEntry(intentNavigationEntryM).build();
    }

    @Singleton
    protected MyPlansDashboardRepository l(com.disney.wdpro.dash.couchbase.m mVar) {
        return new CBMyPlansDashboardDAO(mVar.e("finder.82610"), com.disney.wdpro.android.mdx.application.settings.d.MY_PLANS);
    }

    @Singleton
    protected MyPlansRepository m(com.disney.wdpro.dash.couchbase.m mVar, com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return new CBMyPlansDAO(mVar.e("finder.82610"), com.disney.wdpro.android.mdx.application.settings.d.MY_PLANS, eVar);
    }

    @Singleton
    public OAuthNotifier n(OAuthKeyListener oAuthKeyListener, m60.a aVar, com.disney.wdpro.support.badging.x xVar, PhotoPassOAuthListener photoPassOAuthListener, AffiliationsUpdater affiliationsUpdater, com.disney.wdpro.park.adobe.q qVar, AuthenticationManager authenticationManager, com.disney.wdpro.park.braze.c cVar, ScanAndGoAuthListener scanAndGoAuthListener, Optional<com.disney.wdpro.dash.dash_secure.k> optional, com.disney.wdpro.ref_unify_messaging.manager.a aVar2, com.disney.wdpro.commons.i18n.a aVar3, com.disney.wdpro.dash.util.a aVar4, com.disney.wdpro.park.domain.interactors.e eVar, com.disney.wdpro.park.onetrust.e eVar2, com.disney.wdpro.dash.util.d dVar, Provider<com.disney.wdpro.support.badging.w> provider, @Named("mainDispatcher") kotlinx.coroutines.l0 l0Var, com.disney.wdpro.park.contentsquare.l lVar, MbleManager mbleManager) {
        return new OAuthNotifier.Builder().addOAuthListener(new com.disney.wdpro.park.listeners.g(aVar, com.google.common.collect.q1.l(new com.disney.wdpro.support.badging.x[]{xVar}), optional, aVar2, aVar4, eVar, eVar2, dVar, provider, l0Var)).addOAuthListener(new com.disney.wdpro.park.listeners.b(qVar)).addOAuthListener(new com.disney.wdpro.park.braze.e(authenticationManager, cVar, aVar3)).addOAuthListener(new com.disney.wdpro.park.listeners.a(qVar)).addOAuthListener(new MbleOAuthListener(mbleManager)).addOAuthListener(lVar).addOAuthListener(photoPassOAuthListener).addOAuthListener(oAuthKeyListener).addOAuthListener(affiliationsUpdater).addOAuthListener(scanAndGoAuthListener).build();
    }

    @Singleton
    com.disney.wdpro.commons.n o(Gson gson, en.f fVar) {
        String strDecryptAssetFile = fVar.decryptAssetFile("build_config.bin");
        return new com.disney.wdpro.commons.n.a().v("WDW").q(com.disney.wdpro.commons.p.WDW).w(jl.a.WDW_DESTINATION_ID).r(vk.k.app_name).p("com.disney.wdw.android").s(82610).t("8.26.1").o("20261022.2").x(Boolean.TRUE).n((com.disney.wdpro.android.mdx.application.settings.c) (gson == null ? gson.fromJson(strDecryptAssetFile, com.disney.wdpro.android.mdx.application.settings.c.class) : GsonInstrumentation.fromJson(gson, strDecryptAssetFile, com.disney.wdpro.android.mdx.application.settings.c.class))).u(new b()).m();
    }

    @Singleton
    com.disney.wdpro.park.o6 p(com.disney.wdpro.park.p6 p6Var) {
        return p6Var;
    }

    @Singleton
    com.disney.wdpro.park.settings.x q(com.disney.wdpro.park.settings.u uVar, FlutterParkEngineManager flutterParkEngineManager, RemoteConfiguration remoteConfiguration, com.disney.wdpro.park.settings.b0 b0Var, com.disney.wdpro.commons.utils.a aVar) {
        return new a(remoteConfiguration, uVar, aVar, b0Var, flutterParkEngineManager);
    }

    @Singleton
    protected Vendomatic r(Context context, com.disney.wdpro.commons.n nVar, com.disney.wdpro.park.settings.t tVar, com.disney.wdpro.commons.utils.a aVar, en.a aVar2, RemoteConfigProvider remoteConfigProvider) {
        return new Vendomatic(context, nVar, tVar.J(), aVar2, aVar, remoteConfigProvider);
    }
}
