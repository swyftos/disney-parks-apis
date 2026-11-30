package com.disney.wdpro.dlr.di;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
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
import com.disney.wdpro.dinecheckin.interceptor.DineCheckInInterceptor;
import com.disney.wdpro.dlr.model.DLRFacilityType;
import com.disney.wdpro.dlr.model.EntertainmentVenue;
import com.disney.wdpro.dlr.model.ParkHourEntries;
import com.disney.wdpro.dlr.model.Resort;
import com.disney.wdpro.dlr.model.ThemePark;
import com.disney.wdpro.dlr.model.facetcategories.AccessibilityCategoryItem;
import com.disney.wdpro.dlr.model.facetcategories.AgeCategory;
import com.disney.wdpro.dlr.model.facetcategories.DiningExperienceCategory;
import com.disney.wdpro.dlr.model.facetcategories.FacetCategoryTitleItem;
import com.disney.wdpro.dlr.model.facetcategories.GenieCategory;
import com.disney.wdpro.dlr.model.facetcategories.HeightCategory;
import com.disney.wdpro.dlr.model.facetcategories.MaxPassCategory;
import com.disney.wdpro.dlr.model.facetcategories.PhotopassCategory;
import com.disney.wdpro.dlr.model.facetcategories.PhysicalConsiderationsCategoryItem;
import com.disney.wdpro.dlr.model.facetcategories.PlayAppCategory;
import com.disney.wdpro.dlr.settings.DLRAppBuildConfig;
import com.disney.wdpro.dlr.settings.DLRConfig;
import com.disney.wdpro.dlr.settings.DLRCouchBaseChannel;
import com.disney.wdpro.dlr.settings.DLRCouchbaseDBName;
import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.eservices_ui.key.actions.ActivationAction;
import com.disney.wdpro.eservices_ui.key.actions.DeactivationAction;
import com.disney.wdpro.eservices_ui.key.oauth.OAuthKeyListener;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.flutter.park.das.DasEligibilityProvider;
import com.disney.wdpro.flutter.park.fragments.FeatureMenuFragment;
import com.disney.wdpro.flutter.park.fragments.HomeScreenFlutterFragment;
import com.disney.wdpro.flutter.park.fragments.SearchScreenFlutterFragment;
import com.disney.wdpro.hawkeye.ui.link.scan.HawkeyeScanTabFragment;
import com.disney.wdpro.ma.das.api.DasApi;
import com.disney.wdpro.ma.das.api.DasApiImpl;
import com.disney.wdpro.ma.das.api.mock.MockDasApi;
import com.disney.wdpro.ma.das.api.mock.MockDasConfig;
import com.disney.wdpro.ma.das.api.model.DasError;
import com.disney.wdpro.ma.das.api.model.DasLocalizedErrorBody;
import com.disney.wdpro.ma.das.api.model.asset.DasContentError;
import com.disney.wdpro.ma.orion.ui.deeplink.TripsTabDeepLinkNavigationFactory;
import com.disney.wdpro.magicble.auth.MbleOAuthListener;
import com.disney.wdpro.magicble.manager.MbleManager;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.opp.dine.common.data.config.CBMobileOrderConfigDAO;
import com.disney.wdpro.opp.dine.common.data.config.MobileOrderConfigurationRepository;
import com.disney.wdpro.park.activities.FinderActivity;
import com.disney.wdpro.park.model.AnalyticsConfiguration;
import com.disney.wdpro.park.model.ContactUsValidator;
import com.disney.wdpro.park.model.DefaultContactUsValidator;
import com.disney.wdpro.photopasslib.authentication.PhotoPassOAuthListener;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProviderImpl;
import com.disney.wdpro.profile_ui.authentication.OAuthNotifier;
import com.disney.wdpro.profile_ui.listeners.AffiliationsUpdater;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.sag.authentication.ScanAndGoAuthListener;
import com.disney.wdpro.sag.data.datasource.database.CBScanAndGoDAO;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoRepository;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.ticketsandpasses.di.TicketsAndPassesNavigationEntriesProvider;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConfiguration;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueLifeCycle;
import com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository;
import com.disney.wdpro.virtualqueue.couchbase.dao.CBVirtualQueueDAO;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TimeZone;
import java.util.function.Consumer;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Instrumented
public class a1 {
    private static final String CATEGORY_TYPES = "CategoryTypes";
    protected final Context context;

    class a implements com.disney.wdpro.park.settings.x {
        private final boolean flutterSearchEnabledSecretSettings;
        private final boolean isFlutterSearchScreenEnabled;
        private final boolean isValidAppVersion;
        private final String minAppVersionForFlutterSearchScreenUI;
        final /* synthetic */ com.disney.wdpro.commons.utils.a val$appVersionUtils;
        final /* synthetic */ FlutterParkEngineManager val$flutterParkEngineManager;
        final /* synthetic */ com.disney.wdpro.park.settings.u val$parkLibSecretConfig;
        final /* synthetic */ RemoteConfiguration val$remoteConfiguration;
        final /* synthetic */ com.disney.wdpro.park.settings.a0 val$tripExploreNavBarOmnibusConfig;

        a(RemoteConfiguration remoteConfiguration, com.disney.wdpro.park.settings.u uVar, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.park.settings.a0 a0Var, FlutterParkEngineManager flutterParkEngineManager) {
            this.val$remoteConfiguration = remoteConfiguration;
            this.val$parkLibSecretConfig = uVar;
            this.val$appVersionUtils = aVar;
            this.val$tripExploreNavBarOmnibusConfig = a0Var;
            this.val$flutterParkEngineManager = flutterParkEngineManager;
            String str = (String) remoteConfiguration.getAsType("minAppVersionForFlutterSearchScreenUI", String.class);
            this.minAppVersionForFlutterSearchScreenUI = str;
            boolean flutterSearchEnabled = uVar.getFlutterSearchEnabled();
            this.flutterSearchEnabledSecretSettings = flutterSearchEnabled;
            boolean zB = aVar.b(str, false);
            this.isValidAppVersion = zB;
            this.isFlutterSearchScreenEnabled = flutterSearchEnabled || zB;
        }

        public void a(Fragment fragment, String str) {
            if (this.isFlutterSearchScreenEnabled) {
                ((SearchScreenFlutterFragment) fragment).showSearchFromDeepLink(str, this.val$tripExploreNavBarOmnibusConfig.a());
            } else {
                ((com.disney.wdpro.facilityui.search.d0) fragment).W0(str);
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
            return DLRCouchbaseDBName.FINDER_PRIVATE;
        }

        public String b() {
            return DLRCouchbaseDBName.FINDER;
        }
    }

    class c implements com.disney.wdpro.analytics.j {
        final /* synthetic */ com.disney.wdpro.park.analytics.i val$appInstanceIdProvider;
        final /* synthetic */ sk0.a val$manager;
        final /* synthetic */ com.disney.wdpro.commons.n val$parkAppConfiguration;

        c(com.disney.wdpro.park.analytics.i iVar, sk0.a aVar, com.disney.wdpro.commons.n nVar) {
            this.val$appInstanceIdProvider = iVar;
            this.val$manager = aVar;
            this.val$parkAppConfiguration = nVar;
        }

        public String a() {
            return a1.this.context.getString(com.disney.wdpro.dlr.t.app_name);
        }

        public String b() {
            return this.val$parkAppConfiguration.b();
        }

        public String c() {
            return this.val$appInstanceIdProvider.getAppId();
        }

        public boolean d() {
            return this.val$parkAppConfiguration.j();
        }

        public String getSwid() {
            return ((com.disney.wdpro.httpclient.authentication.f) this.val$manager.get()).getUserSwid();
        }

        public String getVersionName() {
            return this.val$parkAppConfiguration.f();
        }
    }

    class d implements com.disney.wdpro.facilityui.maps.provider.m {
        d() {
        }

        public com.disney.wdpro.facilityui.maps.provider.m.a b(ro.x xVar) {
            return new com.disney.wdpro.facilityui.maps.provider.m.a((Long) null);
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Long a(double d, double d2, Continuation<? super Long> continuation) {
            return null;
        }
    }

    class e implements com.disney.wdpro.park.util.m {
        final /* synthetic */ MbleManager val$mbleManager;

        e(MbleManager mbleManager) {
            this.val$mbleManager = mbleManager;
        }

        public void a() {
            this.val$mbleManager.startLocationTracking();
        }
    }

    class f implements com.disney.wdpro.park.linking.z {
        f() {
        }

        public Fragment a(Map<String, String> map) {
            return HawkeyeScanTabFragment.p0(map != null ? map.get("vid") : null);
        }

        public y70.c getType() {
            return y70.c.SCAN_VIEW;
        }
    }

    class g implements com.disney.wdpro.park.settings.y {
        final /* synthetic */ FlutterParkEngineManager val$flutterEngineManager;

        g(FlutterParkEngineManager flutterParkEngineManager) {
            this.val$flutterEngineManager = flutterParkEngineManager;
        }

        public Fragment a() {
            return FeatureMenuFragment.Companion.newInstance(this.val$flutterEngineManager);
        }
    }

    class h implements com.disney.wdpro.park.settings.z {
        final /* synthetic */ FlutterParkEngineManager val$flutterEngineManager;

        h(FlutterParkEngineManager flutterParkEngineManager) {
            this.val$flutterEngineManager = flutterParkEngineManager;
        }

        public Fragment a() {
            return HomeScreenFlutterFragment.Companion.newInstance(this.val$flutterEngineManager);
        }
    }

    public a1(Context context) {
        this.context = context;
    }

    public static /* synthetic */ IntentNavigationEntry a(Context context, Uri uri) {
        Intent intentCreateIntent = FinderActivity.createIntent(context);
        intentCreateIntent.putExtra("TRIPS_DEEPLINK_URI", uri.toString());
        return new IntentNavigationEntry.b(intentCreateIntent).w(com.disney.wdpro.aligator.d.FOUNDATION).o().q().m();
    }

    @Singleton
    protected com.disney.wdpro.dash.dao.d0 A(com.disney.wdpro.dash.couchbase.m mVar) {
        return new com.disney.wdpro.dash.dao.d0(mVar.e(DLRCouchbaseDBName.FINDER), DLRCouchBaseChannel.GLUETEXT);
    }

    @Singleton
    Gson B() {
        return new Gson();
    }

    @Singleton
    x70.a C(RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.httpclient.authentication.f fVar, ProfileManager profileManager, com.disney.wdpro.analytics.k kVar, UniversalCheckoutEnvironment universalCheckoutEnvironment, UniversalCheckoutDataManager universalCheckoutDataManager, UniversalCheckoutConfiguration universalCheckoutConfiguration, CommerceHybridSecretConfig commerceHybridSecretConfig, GlobalResourceManager globalResourceManager) {
        return new UCLifecycleHandlerImpl(remoteConfiguration, aVar, fVar, profileManager, kVar, universalCheckoutEnvironment, universalCheckoutDataManager, universalCheckoutConfiguration, commerceHybridSecretConfig, globalResourceManager);
    }

    @Singleton
    com.disney.wdpro.park.util.m D(MbleManager mbleManager) {
        return new e(mbleManager);
    }

    @Singleton
    com.disney.wdpro.commons.k E(DLRConfig dLRConfig) {
        return dLRConfig;
    }

    @Singleton
    protected MobileOrderConfigurationRepository F(com.disney.wdpro.dash.couchbase.m mVar) {
        return new CBMobileOrderConfigDAO(mVar.e(DLRCouchbaseDBName.FINDER), DLRCouchBaseChannel.FOOD_AND_BEVERAGE);
    }

    @Singleton
    public OAuthNotifier G(a60.a aVar, AffiliationsUpdater affiliationsUpdater, PhotoPassOAuthListener photoPassOAuthListener, com.disney.wdpro.support.badging.x xVar, com.disney.wdpro.park.adobe.q qVar, com.disney.wdpro.httpclient.authentication.f fVar, com.disney.wdpro.park.braze.c cVar, com.disney.wdpro.analytics.o oVar, ScanAndGoAuthListener scanAndGoAuthListener, OAuthKeyListener oAuthKeyListener, Optional<com.disney.wdpro.dash.dash_secure.k> optional, com.disney.wdpro.ref_unify_messaging.manager.a aVar2, com.disney.wdpro.commons.i18n.a aVar3, com.disney.wdpro.dash.util.a aVar4, com.disney.wdpro.park.domain.interactors.e eVar, com.disney.wdpro.park.onetrust.e eVar2, com.disney.wdpro.dash.util.d dVar, Provider<com.disney.wdpro.support.badging.w> provider, @Named("mainDispatcher") kotlinx.coroutines.l0 l0Var, com.disney.wdpro.park.contentsquare.l lVar, MbleManager mbleManager) {
        return new OAuthNotifier.Builder().addOAuthListener(new com.disney.wdpro.park.listeners.g(aVar, com.google.common.collect.n1.l(new com.disney.wdpro.support.badging.x[]{xVar}), optional, aVar2, aVar4, eVar, eVar2, dVar, provider, l0Var)).addOAuthListener(new com.disney.wdpro.park.listeners.b(qVar)).addOAuthListener(new com.disney.wdpro.park.braze.e(fVar, cVar, aVar3)).addOAuthListener(new g40.a(fVar, oVar)).addOAuthListener(new com.disney.wdpro.park.listeners.a(qVar)).addOAuthListener(lVar).addOAuthListener(affiliationsUpdater).addOAuthListener(photoPassOAuthListener).addOAuthListener(scanAndGoAuthListener).addOAuthListener(oAuthKeyListener).addOAuthListener(new MbleOAuthListener(mbleManager)).build();
    }

    @Singleton
    protected Optional<Set<com.disney.wdpro.dash.couchbase.n>> H(Set<com.disney.wdpro.dash.couchbase.n> set) {
        return set.isEmpty() ? Optional.empty() : Optional.of(set);
    }

    @Singleton
    com.disney.wdpro.commons.n I(Gson gson, lm.f fVar) {
        String strDecryptAssetFile = fVar.decryptAssetFile("build_config.bin");
        return new com.disney.wdpro.commons.n.a().v("DLR").q(com.disney.wdpro.commons.p.DLR).w("80008297;entityType=destination").r(com.disney.wdpro.dlr.t.about_email_app_name_text).p("com.disney.wdpro.dlr").s(82610).t("8.26.1").o("20261022.1").x(Boolean.TRUE).n((DLRAppBuildConfig) (gson == null ? gson.fromJson(strDecryptAssetFile, DLRAppBuildConfig.class) : GsonInstrumentation.fromJson(gson, strDecryptAssetFile, DLRAppBuildConfig.class))).u(new b()).m();
    }

    List<ro.z> J() {
        return com.google.common.collect.v0.t(ParkHourEntries.values());
    }

    @Singleton
    protected com.disney.wdpro.park.j6 K(ProxyFactory proxyFactory, ln.a aVar) {
        return (com.disney.wdpro.park.j6) proxyFactory.createProxy(aVar);
    }

    @Singleton
    com.disney.wdpro.park.p6 L(com.disney.wdpro.park.q6 q6Var) {
        return q6Var;
    }

    @Singleton
    public z50.i M(com.disney.wdpro.park.p pVar, DeactivationAction deactivationAction, ActivationAction activationAction) {
        return new z50.i.a().h(FinderActivity.class).f("DB_RESET", pVar).f("DIGITAL_KEY_DEACTIVATED", deactivationAction).f("DIGITAL_KEY_NEW_KEY", activationAction).g();
    }

    @Singleton
    protected ScanAndGoRepository N(com.disney.wdpro.dash.couchbase.m mVar) {
        return new CBScanAndGoDAO(mVar.e(DLRCouchbaseDBName.FINDER), DLRCouchBaseChannel.FOOD_AND_BEVERAGE);
    }

    public com.disney.wdpro.park.linking.z O() {
        return new f();
    }

    @Singleton
    com.disney.wdpro.park.settings.x P(com.disney.wdpro.park.settings.u uVar, FlutterParkEngineManager flutterParkEngineManager, RemoteConfiguration remoteConfiguration, com.disney.wdpro.park.settings.a0 a0Var, com.disney.wdpro.commons.utils.a aVar) {
        return new a(remoteConfiguration, uVar, aVar, a0Var, flutterParkEngineManager);
    }

    @Singleton
    com.disney.wdpro.park.helpers.p Q(com.disney.wdpro.park.braze.c cVar, com.disney.wdpro.httpclient.authentication.f fVar, ProfileManager profileManager) {
        return new com.disney.wdpro.park.helpers.p(cVar, fVar, profileManager);
    }

    @Singleton
    com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.y0 R(Context context, com.disney.wdpro.commons.x xVar, Vendomatic vendomatic, com.disney.wdpro.facilityui.util.i iVar, com.disney.wdpro.commons.utils.l lVar) {
        return new com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.y0(context, xVar, iVar, !vendomatic.isFastPassEnabled(), lVar);
    }

    @Singleton
    com.disney.wdpro.m S(com.disney.wdpro.dlr.l lVar) {
        com.disney.wdpro.n nVar = new com.disney.wdpro.n();
        nVar.c(lVar.getTicketsAndPassesNavigationEntry());
        return nVar.b();
    }

    @Singleton
    TicketsAndPassesNavigationEntriesProvider T(com.disney.wdpro.dlr.l lVar) {
        return lVar;
    }

    @Singleton
    com.disney.wdpro.commons.x U(com.disney.wdpro.commons.i18n.a aVar) {
        return new com.disney.wdpro.commons.x(TimeZone.getTimeZone("America/Los_Angeles"), aVar.b());
    }

    @Singleton
    public com.disney.wdpro.facilityui.maps.provider.m V() {
        return new d();
    }

    @Singleton
    com.disney.wdpro.park.settings.y W(FlutterParkEngineManager flutterParkEngineManager) {
        return new g(flutterParkEngineManager);
    }

    @Singleton
    com.disney.wdpro.park.settings.z X(FlutterParkEngineManager flutterParkEngineManager) {
        return new h(flutterParkEngineManager);
    }

    @Singleton
    com.disney.wdpro.park.settings.d0 Y(final Context context) {
        return new com.disney.wdpro.park.settings.d0() { // from class: com.disney.wdpro.dlr.di.y0
            public final IntentNavigationEntry a(Uri uri) {
                return a1.a(context, uri);
            }
        };
    }

    @Singleton
    TripsTabDeepLinkNavigationFactory Z(final com.disney.wdpro.park.settings.d0 d0Var) {
        return new TripsTabDeepLinkNavigationFactory() { // from class: com.disney.wdpro.dlr.di.z0
            public final IntentNavigationEntry forTripsTab(String str) {
                return d0Var.a(Uri.parse(str));
            }
        };
    }

    @Singleton
    protected Vendomatic a0(Context context, com.disney.wdpro.commons.n nVar, com.disney.wdpro.park.settings.t tVar, com.disney.wdpro.commons.utils.a aVar, lm.a aVar2, RemoteConfigProvider remoteConfigProvider) {
        return new Vendomatic(context, nVar, tVar.getRemoteConfigurationPreloadedPath(), aVar2, aVar, remoteConfigProvider);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Singleton
    ho.b b0(com.disney.wdpro.park.cta.c cVar) {
        return new ho.a(new ho.b[]{cVar});
    }

    @Singleton
    public my.a c(Application application, DLREnvironment dLREnvironment) {
        return new o30.a(application, application.getString(com.disney.wdpro.dlr.t.app_name), "8.26.1", dLREnvironment);
    }

    @Singleton
    @Named("CTACompositeSecondRow")
    ho.b c0() {
        return new ho.a(new ho.b[0]);
    }

    @Singleton
    List<ro.w> d() {
        return com.google.common.collect.v0.t(DLRFacilityType.values());
    }

    Context d0() {
        return this.context;
    }

    @Singleton
    AnalyticsConfiguration e(com.disney.wdpro.commons.settings.b bVar) {
        return new AnalyticsConfiguration("AA8327f7bb37b8f76e1d36cad9d81ab70b2bf03c2c", "-nr", "20261022.1", "8.26.1", DLRConfig.PREF_ENVIRONMENT_PRODUCTION, bVar.f());
    }

    @Singleton
    ProfileConfiguration e0(RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, DLRSecretConfig dLRSecretConfig, DLREnvironment dLREnvironment, ProfileNavEntriesBuilderProviderImpl profileNavEntriesBuilderProviderImpl) {
        return new mn.a.C0010a().withRemoteConfiguration(remoteConfiguration).withAppVersionUtils(aVar).withProfileNavEntriesBuilderProvider(profileNavEntriesBuilderProviderImpl).withScreenRecordingEnabled(dLRSecretConfig.getProfileScreenRecordingEnabled()).withWalletIdConfig(dLREnvironment.getWalletIdConfig()).withMepConfig(ProfileConfiguration.getMEP_PASSES_CONFIG()).build();
    }

    @Singleton
    com.disney.wdpro.analytics.j f(sk0.a<com.disney.wdpro.httpclient.authentication.f> aVar, com.disney.wdpro.commons.n nVar, com.disney.wdpro.park.analytics.i iVar) {
        return new c(iVar, aVar, nVar);
    }

    @Singleton
    protected com.disney.wdpro.dash.dash_secure.e f0(com.disney.wdpro.park.settings.a0 a0Var) {
        ArrayList arrayList = new ArrayList(com.google.common.collect.n1.l(new DLRCouchBaseChannel[]{DLRCouchBaseChannel.DASH_SECURE, DLRCouchBaseChannel.USERDATA}));
        if (a0Var.a()) {
            arrayList.add(DLRCouchBaseChannel.DASH_SECURE_COMMON);
            arrayList.add(DLRCouchBaseChannel.TRIPS);
        }
        return new com.disney.wdpro.dash.dash_secure.e(DLRCouchbaseDBName.FINDER_PRIVATE, arrayList, true);
    }

    @Singleton
    com.disney.wdpro.analytics.k g(com.disney.wdpro.analytics.j jVar, com.disney.wdpro.analytics.o oVar, gl.d dVar, com.disney.wdpro.analytics.l lVar, com.disney.wdpro.analytics.n nVar) {
        return new com.disney.wdpro.analytics.f(jVar, oVar, dVar, lVar, nVar);
    }

    @Singleton
    protected com.disney.wdpro.dash.couchbase.m g0(Context context, com.disney.wdpro.dash.couchbase.j jVar, com.disney.wdpro.commons.i18n.a aVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.park.analytics.i iVar, Optional<Set<com.disney.wdpro.dash.couchbase.n>> optional, com.disney.wdpro.commons.settings.f fVar, Provider<com.disney.wdpro.dash.couchbase.session_sync.i> provider) {
        com.disney.wdpro.dash.couchbase.m mVar = new com.disney.wdpro.dash.couchbase.m(context, provider);
        DLRCouchBaseChannel dLRCouchBaseChannel = DLRCouchBaseChannel.DASH_SECURE;
        final com.disney.wdpro.dash.couchbase.w.c cVarD = new com.disney.wdpro.dash.couchbase.w.c(context, oVar).A().B(DLRCouchbaseDBName.FINDER).I(180000).H().P(jVar.getSyncGatewayUser()).N(jVar.getSyncGatewayPass()).O(jVar.getSyncGatewayUrl()).M(jVar.getSyncGatewayDBSuffix()).z(com.google.common.collect.n1.l(new com.disney.wdpro.dash.couchbase.i[]{DLRCouchBaseChannel.CHARACTERS_APPEARANCES_V2, DLRCouchBaseChannel.BLOCKOUT_DATES, DLRCouchBaseChannel.TODAY, DLRCouchBaseChannel.CALENDAR, DLRCouchBaseChannel.CLOSED_RESTAURANTS, DLRCouchBaseChannel.FACILITIES, DLRCouchBaseChannel.FEATURED_HAPPENINGS, DLRCouchBaseChannel.CATEGORIES, DLRCouchBaseChannel.CATEGORY_LIST, DLRCouchBaseChannel.CATEGORY_FILTERS, DLRCouchBaseChannel.FACILITY_STATUS, DLRCouchBaseChannel.VIRTUAL_QUEUE, DLRCouchBaseChannel.SEARCH_SUGGESTIONS, DLRCouchBaseChannel.MOBILE_NETWORK, DLRCouchBaseChannel.DASHBOARD, dLRCouchBaseChannel, DLRCouchBaseChannel.FEATURE_MENU, DLRCouchBaseChannel.LINK_TO_ACCOUNT_CHANNEL, DLRCouchBaseChannel.EXPERIENCE, DLRCouchBaseChannel.FOOD_AND_BEVERAGE, DLRCouchBaseChannel.MY_PLANS, DLRCouchBaseChannel.MAGIC_ACCESS, DLRCouchBaseChannel.MERLIN, DLRCouchBaseChannel.PHOTOPASS, DLRCouchBaseChannel.RESORT_UI, DLRCouchBaseChannel.COMMERCE, DLRCouchBaseChannel.FORECASTED_WAIT_TIME, DLRCouchBaseChannel.PERMISSIONS, DLRCouchBaseChannel.GLUETEXT, DLRCouchBaseChannel.HUB, DLRCouchBaseChannel.EXTENDED_CATEGORIES, DLRCouchBaseChannel.ACTIONSHEET, DLRCouchBaseChannel.CHECKLIST, DLRCouchBaseChannel.USERDATA, DLRCouchBaseChannel.ANALYTICS_WATCHER_SURVEY, DLRCouchBaseChannel.NOTIFICATION_CENTER, DLRCouchBaseChannel.CONFIGURATIONS, DLRCouchBaseChannel.CONTENT, DLRCouchBaseChannel.GLOBAL_NAV})).G(aVar.a(), aVar.c()).J().D(DLRCouchBaseChannel.DESTINATION);
        Objects.requireNonNull(cVarD);
        optional.ifPresent(new Consumer() { // from class: com.disney.wdpro.dlr.di.x0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                cVarD.C((Set) obj);
            }
        });
        com.disney.wdpro.dash.couchbase.w wVarY = cVarD.y();
        mVar.a(DLRCouchbaseDBName.FINDER, wVarY);
        com.disney.wdpro.dash.couchbase.y.Companion.a().e(wVarY);
        mVar.b(DLRCouchbaseDBName.DASHBOARD, new com.disney.wdpro.dash.couchbase.w.c(context, oVar).B(DLRCouchbaseDBName.DASHBOARD).H().y(), false);
        mVar.a(DLRCouchbaseDBName.FINDER_SEMI_PRIVATE, new com.disney.wdpro.dash.couchbase.w.c(context, oVar).A().B(DLRCouchbaseDBName.FINDER_SEMI_PRIVATE).I(180000).H().P(jVar.getSemiPrivateSyncGatewayUser()).N(jVar.getSemiPrivateSyncGatewayPass()).O(jVar.getSemiPrivateSyncGatewayUrl()).z(com.google.common.collect.n1.l(new com.disney.wdpro.dash.couchbase.i[]{com.disney.wdpro.dash.dash_secure.h.a(dLRCouchBaseChannel, iVar.getAppId())})).G(aVar.a(), aVar.c()).F().y());
        mVar.h(new String[]{DLRCouchbaseDBName.FINDER_PRIVATE});
        return mVar;
    }

    @Singleton
    com.disney.wdpro.analytics.l h(com.disney.wdpro.park.analytics.q qVar) {
        return qVar;
    }

    @Singleton
    com.disney.wdpro.facilityui.manager.i h0(Context context, com.disney.wdpro.commons.utils.l lVar) {
        com.disney.wdpro.facilityui.manager.i iVar = new com.disney.wdpro.facilityui.manager.i(context, lVar, new ro.j[][]{FacetCategoryTitleItem.values(), DiningExperienceCategory.values(), PhotopassCategory.values(), AccessibilityCategoryItem.values(), HeightCategory.values(), AgeCategory.values(), PhysicalConsiderationsCategoryItem.values(), PlayAppCategory.values(), MaxPassCategory.values(), GenieCategory.values()});
        iVar.b(ro.j.a.DINING_EXP, new ro.j.a[]{ro.j.a.TABLE_SERVICE, ro.j.a.QUICK, ro.j.a.OTHER_DINING});
        return iVar;
    }

    @Singleton
    public com.disney.wdpro.park.analytics.i i(Context context) {
        return new com.disney.wdpro.park.analytics.i(context, "wDLR");
    }

    @Named("finderDB")
    protected com.disney.wdpro.dash.couchbase.w i0(com.disney.wdpro.dash.couchbase.m mVar) {
        return mVar.e(DLRCouchbaseDBName.FINDER);
    }

    @Named("AppSpecificInterceptors")
    protected List<com.disney.wdpro.httpclient.w> j(DLRSecretConfig dLRSecretConfig) {
        ArrayList arrayListI = com.google.common.collect.n1.i();
        String timeMachineHeader = dLRSecretConfig.getTimeMachineHeader();
        if (timeMachineHeader != null && !timeMachineHeader.isEmpty()) {
            arrayListI.add(new DineCheckInInterceptor(timeMachineHeader));
        }
        return arrayListI;
    }

    @Singleton
    com.disney.wdpro.park.v j0(com.disney.wdpro.dlr.h hVar) {
        return hVar;
    }

    @Singleton
    com.disney.wdpro.park.a k(com.disney.wdpro.dlr.n nVar) {
        return nVar;
    }

    @Named("finderSemiPrivateDb")
    protected com.disney.wdpro.dash.couchbase.w k0(com.disney.wdpro.dash.couchbase.m mVar) {
        return mVar.e(DLRCouchbaseDBName.FINDER_SEMI_PRIVATE);
    }

    @Singleton
    com.disney.wdpro.httpclient.authentication.a l() {
        return new com.disney.wdpro.httpclient.authentication.a.a().e("async-messaging").f().a();
    }

    @Singleton
    com.disney.wdpro.facilityui.maps.r l0(DLRConfig dLRConfig) {
        return dLRConfig;
    }

    @Singleton
    protected com.disney.wdpro.park.braze.c m(com.disney.wdpro.park.braze.b bVar, Context context) {
        Braze.configure(context, new BrazeConfig.Builder().setApiKey(bVar.getAppBoyApiKey()).setGeofencesEnabled(true).setAutomaticGeofenceRequestsEnabled(true).setFirebaseCloudMessagingSenderIdKey(bVar.getAppBoyFCMSenderID()).build());
        return new com.disney.wdpro.park.braze.d(Braze.getInstance(context), false);
    }

    com.disney.wdpro.facilityui.maps.provider.a m0(com.disney.wdpro.park.settings.u uVar, com.disney.wdpro.facilityui.maps.provider.google.t0 t0Var, com.disney.wdpro.facilityui.maps.provider.google.a0 a0Var) {
        return uVar.getLocationMock() == null ? t0Var : a0Var;
    }

    @Singleton
    ContactUsValidator n() {
        return new DefaultContactUsValidator();
    }

    List<ro.a0> n0() {
        ArrayList arrayListL = com.google.common.collect.n1.l(ThemePark.values());
        ArrayList arrayListL2 = com.google.common.collect.n1.l(Resort.values());
        ArrayList arrayListL3 = com.google.common.collect.n1.l(EntertainmentVenue.values());
        ArrayList arrayListI = com.google.common.collect.n1.i();
        arrayListI.addAll(arrayListL);
        arrayListI.addAll(arrayListL2);
        arrayListI.addAll(arrayListL3);
        return arrayListI;
    }

    @Singleton
    DasEligibilityProvider o(DasApi dasApi) {
        return new com.disney.wdpro.park.das.a(dasApi);
    }

    @Singleton
    protected com.disney.wdpro.commons.v.a o0() {
        return new com.disney.wdpro.commons.v.a();
    }

    @Singleton
    protected lm.f p(lm.a aVar) {
        return aVar;
    }

    @Singleton
    VirtualQueueRepository p0(com.disney.wdpro.dash.couchbase.m mVar) {
        return new CBVirtualQueueDAO(mVar.e(DLRCouchbaseDBName.FINDER));
    }

    @Singleton
    DestinationCode q() {
        return DestinationCode.DLR;
    }

    @Singleton
    EntitlementLinkingConfiguration r(DLRConfig dLRConfig) {
        return dLRConfig;
    }

    @Singleton
    protected DasApi s(com.disney.wdpro.commons.n nVar, DasApiImpl dasApiImpl, Context context) {
        if (!androidx.preference.j.b(context).getBoolean(context.getString(com.disney.wdpro.dlr.t.settings_fds_toggle_key), false) || nVar.j()) {
            return dasApiImpl;
        }
        boolean z = androidx.preference.j.b(context).getBoolean(context.getString(com.disney.wdpro.dlr.t.settings_fds_mock_availability_error_key), false);
        boolean z2 = androidx.preference.j.b(context).getBoolean(context.getString(com.disney.wdpro.dlr.t.settings_fds_mock_eligibility_error_key), false);
        boolean z3 = androidx.preference.j.b(context).getBoolean(context.getString(com.disney.wdpro.dlr.t.settings_fds_mock_asset_error_key), false);
        return new MockDasApi(new MockDasConfig(MockDasConfig.MockDestination.DLR, z2 ? new DasError.NotEligible(new DasLocalizedErrorBody("Eligibility Error", "test eligibility Error")) : null, z ? new DasError.ServiceError(new DasLocalizedErrorBody("Availability Error", "test availability Error"), 404) : null, z3 ? new DasContentError.UnknownError(new NullPointerException()) : null));
    }

    @Singleton
    protected c40.a t(com.disney.wdpro.park.t tVar) {
        return tVar;
    }

    @Named("view_models")
    public androidx.lifecycle.r1 u(com.disney.wdpro.park.viewmodels.c cVar) {
        return cVar;
    }

    @Singleton
    protected vo.a v(DasApi dasApi, @Named("ioDispatcher") kotlinx.coroutines.l0 l0Var) {
        return new com.disney.wdpro.park.das.b(dasApi, l0Var);
    }

    @Singleton
    com.disney.wdpro.facilityui.fragments.y0 w(DLRConfig dLRConfig) {
        return dLRConfig;
    }

    @Singleton
    public com.disney.wdpro.facilityui.fragments.finder.d x(com.disney.wdpro.dlr.h hVar) {
        return hVar;
    }

    @Singleton
    com.disney.wdpro.facilityui.manager.m y(com.disney.wdpro.facilityui.manager.i iVar) {
        ArrayList arrayListI = com.google.common.collect.n1.i();
        HashMap map = new HashMap();
        DLRFacilityType dLRFacilityType = DLRFacilityType.DINING_MOBILE_ORDER;
        map.put(dLRFacilityType.getDatabaseType(), dLRFacilityType);
        DLRFacilityType dLRFacilityType2 = DLRFacilityType.DINING_EVENT_MOBILE_ORDER;
        map.put(dLRFacilityType2.getDatabaseType(), dLRFacilityType2);
        arrayListI.add(new com.disney.wdpro.facilityui.manager.g0(iVar, map));
        HashMap map2 = new HashMap();
        DLRFacilityType dLRFacilityType3 = DLRFacilityType.PHOTO_PASS_AR_ENTITY;
        map2.put(dLRFacilityType3.getDatabaseType(), dLRFacilityType3);
        arrayListI.add(new com.disney.wdpro.facilityui.manager.w0(iVar, map2));
        return new com.disney.wdpro.facilityui.manager.h(arrayListI);
    }

    @Singleton
    protected com.disney.wdpro.park.finder.b z(VirtualQueueLifeCycle virtualQueueLifeCycle) {
        return new com.disney.wdpro.park.finder.b.a().i("com.disney.account").j("app.support@disneyland.com").k("com.disney.wdpro.dlr.sync").l(Boolean.FALSE).m(5000).g(virtualQueueLifeCycle).h();
    }
}
