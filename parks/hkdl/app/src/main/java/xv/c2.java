package xv;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.braze.Braze;
import com.braze.configuration.BrazeConfig;
import com.disney.hkdlar.HKDLARConfiguration;
import com.disney.hkdlar.HKDLARNavEntriesBuilderProviderImpl;
import com.disney.hkdlcore.couchbase.HKDLConfigInfoDao;
import com.disney.hkdlcore.couchbase.HKDLConfigInfoRepository;
import com.disney.hkdlprofile.HKDLProfileConfiguration;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.config.api.RemoteConfigProvider;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.dash.dash_secure.DashSecureConfig;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.flutter.park.das.DasEligibilityProvider;
import com.disney.wdpro.flutter.park.fragments.FeatureMenuFragment;
import com.disney.wdpro.flutter.park.fragments.HomeScreenFlutterFragment;
import com.disney.wdpro.flutter.park.fragments.SearchScreenFlutterFragment;
import com.disney.wdpro.httpclient.authentication.AuthConfig;
import com.disney.wdpro.ma.das.api.DasApi;
import com.disney.wdpro.park.activities.FinderActivity;
import com.disney.wdpro.park.model.AnalyticsConfiguration;
import com.disney.wdpro.park.model.ContactUsValidator;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProviderImpl;
import com.disney.wdpro.profile_ui.authentication.OAuthNotifier;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.otto.Bus;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TimeZone;
import java.util.function.Consumer;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Instrumented
public class c2 {
    protected final Context context;
    protected final Locale originalDeviceLocale;

    class a implements y20.w {
        final /* synthetic */ FlutterParkEngineManager val$flutterParkEngineManager;
        final /* synthetic */ boolean val$isFlutterSearchScreenEnabled;
        final /* synthetic */ y20.z val$tripExploreNavBarOmnibusConfig;

        a(boolean z, y20.z zVar, FlutterParkEngineManager flutterParkEngineManager) {
            this.val$isFlutterSearchScreenEnabled = z;
            this.val$tripExploreNavBarOmnibusConfig = zVar;
            this.val$flutterParkEngineManager = flutterParkEngineManager;
        }

        public void a(Fragment fragment, String str) throws UnsupportedEncodingException {
            if (this.val$isFlutterSearchScreenEnabled) {
                ((SearchScreenFlutterFragment) fragment).showSearchFromDeepLink(str, this.val$tripExploreNavBarOmnibusConfig.a());
            } else {
                ((eu.d0) fragment).p3(str);
            }
        }

        public Fragment b() {
            return this.val$isFlutterSearchScreenEnabled ? SearchScreenFlutterFragment.INSTANCE.newInstance(this.val$flutterParkEngineManager, null, this.val$tripExploreNavBarOmnibusConfig.a()) : new eu.d0();
        }
    }

    class b implements com.disney.wdpro.commons.n.b {
        b() {
        }

        @Override // com.disney.wdpro.commons.n.b
        public String a() {
            return "finder-private.82603";
        }

        @Override // com.disney.wdpro.commons.n.b
        public String b() {
            return "finder.82603";
        }
    }

    class c implements bt.c2 {
        c() {
        }

        @Override // bt.c2
        public boolean a() {
            return false;
        }

        @Override // bt.c2
        public boolean b() {
            return false;
        }
    }

    class d extends b30.m {
        d() {
        }

        public void a(FinderActivity finderActivity) {
        }
    }

    class e implements wt.m {
        e() {
        }

        @Override // wt.m
        public wt.m.a b(au.x xVar) {
            return new wt.m.a(null);
        }

        @Override // wt.m
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Long a(double d, double d2, Continuation<? super Long> continuation) {
            return null;
        }
    }

    class f implements y20.x {
        final /* synthetic */ FlutterParkEngineManager val$flutterEngineManager;

        f(FlutterParkEngineManager flutterParkEngineManager) {
            this.val$flutterEngineManager = flutterParkEngineManager;
        }

        public Fragment a() {
            return FeatureMenuFragment.INSTANCE.newInstance(this.val$flutterEngineManager);
        }
    }

    class g implements y20.y {
        final /* synthetic */ FlutterParkEngineManager val$flutterEngineManager;

        g(FlutterParkEngineManager flutterParkEngineManager) {
            this.val$flutterEngineManager = flutterParkEngineManager;
        }

        public Fragment a() {
            return HomeScreenFlutterFragment.INSTANCE.newInstance(this.val$flutterEngineManager);
        }
    }

    private class h implements qm.i {
        final com.disney.wdpro.park.analytics.i appInstanceIdProvider;
        private final HKDLProfileConfiguration hKDLProfileConfiguration;
        private final com.disney.wdpro.commons.n parkAppConfiguration;

        public h(com.disney.wdpro.park.analytics.i iVar, HKDLProfileConfiguration hKDLProfileConfiguration, com.disney.wdpro.commons.n nVar) {
            this.appInstanceIdProvider = iVar;
            this.hKDLProfileConfiguration = hKDLProfileConfiguration;
            this.parkAppConfiguration = nVar;
        }

        @Override // qm.i
        public String a() {
            return "8.26";
        }

        @Override // qm.i
        public String b() {
            return "Disneyland";
        }

        @Override // qm.i
        public String c() {
            return "20261016.1";
        }

        @Override // qm.i
        public String d() {
            return this.appInstanceIdProvider.getAppId();
        }

        @Override // qm.i
        public boolean e() {
            return this.parkAppConfiguration.j();
        }

        @Override // qm.i
        public String getSwid() {
            return this.hKDLProfileConfiguration.getHkdllProfileServiceProvider().getHKDLUserProfile(c2.this.context).getSwid();
        }
    }

    public c2(Context context, Locale locale) {
        this.context = context;
        this.originalDeviceLocale = locale;
    }

    @Singleton
    b30.j A(Provider<js.j> provider) {
        return new b30.k(provider);
    }

    @Singleton
    protected hp.e0 B(Context context, ln0.m mVar) {
        return new hp.e0(mVar.d("finder.82603"), jw.e.GLUETEXT);
    }

    @Singleton
    b30.m C() {
        return new d();
    }

    @Singleton
    Gson D() {
        return new Gson();
    }

    @Singleton
    HKDLConfigInfoRepository E(Context context, ln0.m mVar) {
        return new HKDLConfigInfoDao(mVar.d("finder.82603"), jw.e.EXPERIENCE);
    }

    protected mw.t F() {
        return null;
    }

    @Singleton
    com.disney.wdpro.commons.k G(jw.c cVar) {
        return cVar;
    }

    @Singleton
    b30.p H() {
        return new pv.q();
    }

    @Singleton
    bt.c2 I() {
        return new c();
    }

    @Singleton
    OAuthNotifier J() {
        return new OAuthNotifier.Builder().build();
    }

    @Singleton
    com.disney.wdpro.commons.n K(Gson gson, ap.f fVar) {
        String strB = fVar.b("build_config.bin");
        return new com.disney.wdpro.commons.n.a().v("HKDL").q(com.disney.wdpro.commons.p.HKDL).w("hkdl;entityType=destination").r(pv.j0.about_email_app_name_text).p("com.disney.hongkongdisneyland_goo").s(82603).t("8.26").o("20261016.1").x(Boolean.TRUE).n((jw.a) (gson == null ? gson.fromJson(strB, jw.a.class) : GsonInstrumentation.fromJson(gson, strB, jw.a.class))).u(new b()).m();
    }

    List<au.z> L() {
        return com.google.common.collect.j0.t(ew.e.values());
    }

    @Singleton
    public com.disney.wdpro.facilityui.fragments.r3 M(ps.c cVar, Bus bus, qt.h hVar, LiveConfigurations liveConfigurations) {
        return new sv.d(cVar, bus, hVar, liveConfigurations);
    }

    @Singleton
    w00.f6 N(hw.e eVar) {
        return eVar;
    }

    @Singleton
    n60.f O() {
        return new n60.f.a().g(FinderActivity.class).f();
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0017  */
    @Singleton
    y20.w P(y20.u uVar, FlutterParkEngineManager flutterParkEngineManager, RemoteConfiguration remoteConfiguration, y20.z zVar, bp.a aVar) {
        boolean z;
        String str = (String) remoteConfiguration.getAsType("minAppVersionForFlutterSearchScreenUI", String.class);
        if (!uVar.L()) {
            z = aVar.b(str, false);
        }
        return new a(z, zVar, flutterParkEngineManager);
    }

    @Singleton
    protected com.disney.wdpro.commons.h Q(Context context, com.disney.wdpro.commons.i iVar, RemoteConfiguration remoteConfiguration) {
        return new pv.k0(context, iVar, this.originalDeviceLocale, remoteConfiguration);
    }

    @Singleton
    com.disney.wdpro.commons.i R(jw.c cVar) {
        return cVar;
    }

    protected n80.d S() {
        return new r1();
    }

    @Singleton
    com.disney.wdpro.commons.x T() {
        return new com.disney.wdpro.commons.x(TimeZone.getTimeZone("Asia/Hong_Kong"));
    }

    @Singleton
    public wt.m U() {
        return new e();
    }

    @Singleton
    y20.x V(FlutterParkEngineManager flutterParkEngineManager) {
        return new f(flutterParkEngineManager);
    }

    @Singleton
    y20.y W(FlutterParkEngineManager flutterParkEngineManager) {
        return new g(flutterParkEngineManager);
    }

    @Singleton
    protected Vendomatic X(Context context, com.disney.wdpro.commons.n nVar, y20.t tVar, bp.a aVar, ap.a aVar2, RemoteConfigProvider remoteConfigProvider) {
        return new Vendomatic(context, nVar, tVar.p(), aVar2, aVar, remoteConfigProvider);
    }

    @Singleton
    jt.d Y(w00.s sVar) {
        return sVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Singleton
    dt.b Z(j10.c cVar) {
        return new dt.a(cVar);
    }

    @Singleton
    public kw.a a(Application application, jw.f fVar) {
        return new b10.a(application, application.getString(pv.j0.app_name), "8.26", fVar);
    }

    Context a0() {
        return this.context;
    }

    @Singleton
    List<au.w> b() {
        return com.google.common.collect.j0.t(ew.a.values());
    }

    @Singleton
    protected DashSecureConfig b0() {
        return new DashSecureConfig("finder-private.82603", com.google.common.collect.u0.k(new ln0.i[]{jw.e.DASH_SECURE, jw.e.DASH_SECURE_COMMON, jw.e.USERDATA}), true);
    }

    @Singleton
    AnalyticsConfiguration c(com.disney.wdpro.commons.settings.b bVar) {
        return new AnalyticsConfiguration("AAb522d67b942affa253dee9f17def40b5ec4dc08a", "-nr", "20261016.1", "8.26", "production", bVar.f());
    }

    @Singleton
    ln0.m c0(Context context, ln0.j jVar, so.a aVar, qm.n nVar, com.disney.wdpro.park.analytics.i iVar, Optional<Set<ln0.n>> optional, SecretConfig secretConfig, Provider<fp.i> provider) {
        ln0.m mVar = new ln0.m(context, provider);
        jw.e eVar = jw.e.DASH_SECURE;
        final ep.w.c cVarG = new ep.w.c(context, nVar).A().B("finder.82603").J(180000).I().F(jVar).Q(jVar.getSyncGatewayUser()).O(jVar.getSyncGatewayPass()).P(jVar.getSyncGatewayUrl()).N(jVar.getSyncGatewayDBSuffix()).z(com.google.common.collect.u0.k(new ln0.i[]{jw.e.TODAY, jw.e.CALENDAR, jw.e.BLOCKOUT_DATES, jw.e.FACILITIES, jw.e.FEATURED_HAPPENINGS, jw.e.CATEGORIES, jw.e.CATEGORY_FILTERS, jw.e.CATEGORY_LIST, jw.e.FACILITY_STATUS, jw.e.SEARCH_SUGGESTIONS, jw.e.MOBILE_NETWORK, jw.e.DASHBOARD, eVar, jw.e.FEATURE_MENU, jw.e.EXPERIENCE, jw.e.LINK_TO_ACCOUNT_CHANNEL, jw.e.CHARACTERS_APPEARANCES_V2, jw.e.GLUETEXT, jw.e.FORECASTED_WAIT_TIME, jw.e.HUB, jw.e.EXTENDED_CATEGORIES, jw.e.ACTIONSHEET, jw.e.ANALYTICS_WATCHER_SURVEY, jw.e.PERMISSIONS, jw.e.USERDATA, jw.e.NOTIFICATION_CENTER, jw.e.CONFIGURATIONS, jw.e.CONTENT, jw.e.GLOBAL_NAV, jw.e.MAGIC_ACCESS})).H(aVar.a(), aVar.c()).K().D("hkdl").G();
        Objects.requireNonNull(cVarG);
        optional.ifPresent(new Consumer() { // from class: xv.b2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                cVarG.C((Set) obj);
            }
        });
        ln0.w wVarY = cVarG.y();
        mVar.a("finder.82603", wVarY);
        ln0.y.INSTANCE.a().e(wVarY);
        mVar.b("dashboard.82603", new ep.w.c(context, nVar).B("dashboard.82603").I().y(), false);
        mVar.a("finder-semi-private.82603", new ep.w.c(context, nVar).A().B("finder-semi-private.82603").J(180000).I().Q(jVar.getSemiPrivateSyncGatewayUser()).O(jVar.getSemiPrivateSyncGatewayPass()).P(jVar.getSemiPrivateSyncGatewayUrl()).z(com.google.common.collect.u0.k(new ln0.i[]{com.disney.wdpro.dash.dash_secure.e.a(eVar, iVar.getAppId())})).H(aVar.a(), aVar.c()).G().y());
        mVar.g("finder-private.82603");
        return mVar;
    }

    @Singleton
    qm.i d(com.disney.wdpro.park.analytics.i iVar, HKDLProfileConfiguration hKDLProfileConfiguration, com.disney.wdpro.commons.n nVar) {
        return new h(iVar, hKDLProfileConfiguration, nVar);
    }

    @Singleton
    qt.h d0(Context context, bp.l lVar) {
        qt.h hVar = new qt.h(context, lVar, fw.d.values(), fw.c.values(), fw.f.values(), fw.a.values(), fw.b.values(), fw.g.values(), fw.e.values());
        hVar.b(au.j.a.DINING_EXP, au.j.a.TABLE_SERVICE, au.j.a.QUICK, au.j.a.OTHER_DINING);
        return hVar;
    }

    @Singleton
    qm.j e(qm.i iVar, qm.n nVar, rm.d dVar, qm.k kVar, qm.m mVar, b30.k kVar2) {
        return new pv.e(iVar, nVar, dVar, kVar, mVar, kVar2);
    }

    @Named("finderDB")
    protected ln0.w e0(ln0.m mVar) {
        return mVar.d("finder.82603");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Singleton
    qm.k f(pv.h hVar) {
        return hVar;
    }

    @Singleton
    w00.r f0(w00.s sVar) {
        return sVar;
    }

    @Singleton
    public com.disney.wdpro.park.analytics.i g(Context context) {
        return new com.disney.wdpro.park.analytics.i(context, "wHKDL");
    }

    @Named("finderSemiPrivateDb")
    protected ln0.w g0(ln0.m mVar) {
        return mVar.d("finder-semi-private.82603");
    }

    @Named("AppSpecificInterceptors")
    protected List<com.disney.wdpro.httpclient.w> h() {
        return com.google.common.collect.u0.h();
    }

    @Singleton
    HKDLARConfiguration h0(HKDLARNavEntriesBuilderProviderImpl hKDLARNavEntriesBuilderProviderImpl) {
        return new HKDLARConfiguration.Builder().withHKDLARNavEntriesBuilderProvider(hKDLARNavEntriesBuilderProviderImpl).build();
    }

    @Singleton
    w00.a i(pv.e0 e0Var) {
        return e0Var;
    }

    @Singleton
    com.disney.wdpro.facilityui.maps.r i0(jw.c cVar) {
        return cVar;
    }

    @Singleton
    Application j() {
        return (Application) this.context;
    }

    wt.a j0(y20.u uVar, xt.b bVar, xt.g gVar) {
        return uVar.k() == null ? bVar : gVar;
    }

    @Singleton
    bt.a k(ct.a.C0057a c0057a, dt.b bVar, @Named("CTACompositeSecondRow") dt.b bVar2) {
        return new bt.a(c0057a, bVar, bVar2).d(false);
    }

    @Singleton
    ProfileConfiguration k0(ProfileNavEntriesBuilderProviderImpl profileNavEntriesBuilderProviderImpl) {
        return new ProfileConfiguration.Builder().withProfileNavEntriesBuilderProvider(profileNavEntriesBuilderProviderImpl).build();
    }

    @Singleton
    AuthConfig l() {
        return new AuthConfig.Builder().build();
    }

    List<au.a0> l0() {
        ArrayList arrayListK = com.google.common.collect.u0.k(ew.g.values());
        ArrayList arrayListK2 = com.google.common.collect.u0.k(ew.f.values());
        ArrayList arrayListH = com.google.common.collect.u0.h();
        arrayListH.addAll(arrayListK);
        arrayListH.addAll(arrayListK2);
        return arrayListH;
    }

    @Singleton
    protected c10.c m(c10.b bVar, Context context, b30.k kVar) {
        Braze.configure(context, new BrazeConfig.Builder().setApiKey(bVar.f()).setGeofencesEnabled(true).setAutomaticGeofenceRequestsEnabled(true).setFirebaseCloudMessagingSenderIdKey(bVar.k()).build());
        return new pv.l(Braze.getInstance(context), true, kVar);
    }

    @Singleton
    @Named("CTACompositeSecondRow")
    dt.b m0() {
        return new dt.a(new dt.b[0]);
    }

    @Singleton
    protected Optional<Set<ln0.n>> n(Set<ln0.n> set) {
        return set.isEmpty() ? Optional.empty() : Optional.of(set);
    }

    protected r60.a n0(hw.c cVar) {
        return cVar;
    }

    @Singleton
    ContactUsValidator o() {
        return new pv.n();
    }

    @Singleton
    DasEligibilityProvider p(DasApi dasApi) {
        return new k10.a(dasApi);
    }

    @Singleton
    protected ap.f q(ap.a aVar) {
        return aVar;
    }

    @Singleton
    bt.j r(ct.a.C0057a c0057a, dt.b bVar, @Named("CTACompositeSecondRow") dt.b bVar2) {
        return new bt.j(c0057a, bVar, bVar2).d(false);
    }

    @Singleton
    zs.k.c s() {
        return new q1();
    }

    @Singleton
    protected k20.a t(pv.o oVar) {
        return oVar;
    }

    @Named("view_models")
    public androidx.lifecycle.r1 u(c30.c cVar) {
        return cVar;
    }

    @Singleton
    protected hu.a v(DasApi dasApi, @Named("ioDispatcher") kotlinx.coroutines.l0 l0Var) {
        return new k10.b(dasApi, l0Var);
    }

    @Singleton
    com.disney.wdpro.facilityui.fragments.y0 w(Context context, com.disney.wdpro.facilityui.fragments.r3 r3Var, jw.c cVar, b30.q qVar) {
        return new jw.i(context, r3Var, cVar, qVar);
    }

    @Singleton
    qt.l x(qt.h hVar) {
        HashMap map = new HashMap();
        ew.a aVar = ew.a.DINING_MOBILE_ORDER;
        map.put(aVar.getDatabaseType(), aVar);
        return new qt.f0(hVar, map);
    }

    @Singleton
    protected b20.b y() {
        return new b20.b.a().h(this.context.getString(pv.j0.account_type)).i("app.support@hongkongdisneyland.com").j("com.disney.wdpro.hkdl.sync").k(Boolean.FALSE).l(4190).g();
    }

    @Singleton
    c20.e z(bw.a aVar) {
        return aVar;
    }
}
