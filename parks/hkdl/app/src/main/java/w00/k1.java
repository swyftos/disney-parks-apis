package w00;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.location.LocationManager;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.PowerManager;
import android.view.accessibility.AccessibilityManager;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.aligator.DialogFragmentNavigationEntry;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.config.DebugRemoteConfiguration;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.config.VendomaticRemoteConfigurationImpl;
import com.disney.wdpro.commons.config.api.RemoteConfigProvider;
import com.disney.wdpro.commons.config.manager.RemoteConfigManager;
import com.disney.wdpro.commons.config.manager.RemoteConfigManagerImpl;
import com.disney.wdpro.commons.monitor.FakeLocationManager;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FeatureMenuAnalytics;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.facilityui.activities.CuratedMapActivity;
import com.disney.wdpro.facilityui.activities.HybridPageActivity;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.midichlorian.InvocationCallableFactory;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.midichlorian.StickyEventPoster;
import com.disney.wdpro.midichlorian.UIThreadEnforcer;
import com.disney.wdpro.park.activities.AboutActivity;
import com.disney.wdpro.park.activities.FinderActivity;
import com.disney.wdpro.park.activities.HubCampaignActivity;
import com.disney.wdpro.park.activities.ParkLibVideoPlayerActivity;
import com.disney.wdpro.park.activities.PrivacyAndLegalFoundationActivity;
import com.disney.wdpro.park.activities.SettingsActivity;
import com.disney.wdpro.park.activities.SplashActivity;
import com.disney.wdpro.park.checklist.ChecklistActivity;
import com.disney.wdpro.park.fragments.ActionSheetFragment;
import com.disney.wdpro.park.linking.LinkingHubActivity;
import com.disney.wdpro.park.model.FacilityAnalyticsNames;
import com.disney.wdpro.park.morescreen.linking.MoreLinkingActivity;
import com.disney.wdpro.park.tutorial.TutorialActivity;
import com.disney.wdpro.profile_ui.avatar_selector.presentation.view.AvatarSelectorFragment;
import com.disney.wdpro.profile_ui.ui.activities.ProfileFoundationActivity;
import com.disney.wdpro.ref_unify_messaging.ui.SubscriptionListsActivity;
import com.disney.wdpro.support.activities.CallDialogActivity;
import com.disney.wdpro.support.dashboard.CardSource;
import com.google.gson.JsonParser;
import com.squareup.otto.StickyEventBus;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import x10.DebugRemoteConfig;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class k1 {

    class a implements StickyEventPoster {
        private Handler handler = new Handler(Looper.getMainLooper());
        final /* synthetic */ StickyEventBus val$bus;

        a(StickyEventBus stickyEventBus) {
            this.val$bus = stickyEventBus;
        }

        public Set<String> getStickyListenerIds(Class cls) {
            return this.val$bus.getInstanceEventListerIds(cls);
        }

        public void postEvent(final Object obj, final Set<String> set) {
            Handler handler = this.handler;
            final StickyEventBus stickyEventBus = this.val$bus;
            handler.post(new Runnable() { // from class: w00.j1
                @Override // java.lang.Runnable
                public final void run() {
                    stickyEventBus.postSticky(obj, set);
                }
            });
        }
    }

    public static /* synthetic */ IntentNavigationEntry a(Context context, bp.a aVar, LiveConfigurations liveConfigurations, Uri uri) {
        return (androidx.preference.j.b(context).getBoolean(context.getString(o6.settings_linking_key), false) || aVar.b(liveConfigurations.getMinAppVersionForLinkToAccount(), false)) ? new IntentNavigationEntry.b(LinkingHubActivity.createIntent(context, uri.getQueryParameter("tab"), uri.getQueryParameter("vid"))).withLoginCheck().t(100301).m() : new IntentNavigationEntry.b(MoreLinkingActivity.createIntent(context)).withLoginCheck().m();
    }

    public static /* synthetic */ IntentNavigationEntry c(js.j jVar, Context context, qm.n nVar, Uri uri) {
        String queryParameter = uri.getQueryParameter("url");
        Map validationRegex = jVar.getConfiguration().getValidationRegex();
        if (validationRegex != null) {
            String str = (String) validationRegex.get("hybridUrl");
            if (!com.google.common.base.v.b(str)) {
                Pattern patternCompile = Pattern.compile(str);
                if (!com.google.common.base.v.b(queryParameter) && patternCompile.matcher(queryParameter).matches()) {
                    return new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(queryParameter))).m();
                }
                Exception exc = new Exception(context.getString(o6.url_regex_error, queryParameter));
                context.getString(o6.url_regex_error, queryParameter);
                nVar.recordHandledException(exc);
            }
        }
        return null;
    }

    public static /* synthetic */ Fragment d(y20.z zVar, Optional optional) {
        return (zVar.a() && optional.isPresent()) ? ((y20.x) optional.get()).a() : com.disney.wdpro.park.fragments.d2.INSTANCE.a();
    }

    public static /* synthetic */ List f(so.a aVar, h20.d dVar, com.disney.wdpro.httpclient.e eVar, Context context, qm.n nVar, y20.u uVar, com.disney.wdpro.commons.n nVar2, List list) {
        ArrayList arrayListH = com.google.common.collect.u0.h();
        arrayListH.add(new is.a(aVar));
        arrayListH.add(dVar);
        arrayListH.add(eVar);
        arrayListH.add(new h20.h(context));
        arrayListH.add(new h20.b(context, nVar, uVar, nVar2));
        if (uVar.getCustomHeaderEnabled()) {
            arrayListH.add(new h20.a(uVar.F()));
        }
        if (uVar.getProdCEnabled()) {
            arrayListH.add(new h20.c("CCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCCC"));
        } else if (uVar.o()) {
            arrayListH.add(new h20.c("YYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYY"));
        }
        if (!list.isEmpty()) {
            arrayListH.addAll(list);
        }
        return arrayListH;
    }

    public static /* synthetic */ NavigationEntry g(Context context, int i) {
        IntentNavigationEntry.b bVarP = new IntentNavigationEntry.b(new Intent(context, (Class<?>) FinderActivity.class).putExtra("TAB_POSITION", i)).n().p();
        int i2 = g6.do_nothing;
        return bVarP.withAnimations(new NavigationEntry.b(i2, i2)).m();
    }

    public static /* synthetic */ IntentNavigationEntry i(bl0.a aVar, jt.d dVar, Context context, qt.j jVar, Uri uri) {
        Facility facilityFindWithId;
        String queryParameter = uri.getQueryParameter("facilityId");
        String queryParameter2 = uri.getQueryParameter("context");
        String queryParameter3 = uri.getQueryParameter("entitlementId");
        String queryParameter4 = uri.getQueryParameter("hideCTA");
        ArrayList arrayList = new ArrayList();
        if (queryParameter4 != null && !queryParameter4.isEmpty()) {
            arrayList = new ArrayList(Arrays.asList(queryParameter4.split(",")));
        }
        ArrayList arrayList2 = arrayList;
        if (queryParameter == null || (facilityFindWithId = ((js.m) aVar.get()).findWithId(queryParameter)) == null) {
            return null;
        }
        return new IntentNavigationEntry.b(dVar.b(context, new au.v(facilityFindWithId, jVar.d(facilityFindWithId), arrayList2), false, new au.q.a().h(), 3, (String) null, false, queryParameter2, queryParameter3, arrayList2)).m();
    }

    public static /* synthetic */ Fragment j(y20.z zVar, Optional optional) {
        return (zVar.a() && optional.isPresent()) ? ((y20.y) optional.get()).a() : m10.n0.INSTANCE.a();
    }

    public static /* synthetic */ IntentNavigationEntry k(Context context, Uri uri) {
        Intent intent = new Intent(context, (Class<?>) FinderActivity.class);
        intent.setData(uri);
        return new IntentNavigationEntry.b(intent).m();
    }

    public static /* synthetic */ IntentNavigationEntry l(bl0.a aVar, jt.c cVar, Context context, qt.j jVar, Uri uri) {
        Facility facilityFindWithId;
        String queryParameter = uri.getQueryParameter("facilityId");
        if (queryParameter == null || (facilityFindWithId = ((js.m) aVar.get()).findWithId(queryParameter)) == null) {
            return null;
        }
        return new IntentNavigationEntry.b(cVar.a(context, new au.v(facilityFindWithId, jVar.d(facilityFindWithId)), (String) null)).m();
    }

    @Singleton
    static v10.a0 l0(Set<com.disney.wdpro.commons.deeplink.t> set) {
        return new v10.a0(set);
    }

    public static /* synthetic */ IntentNavigationEntry n(bl0.a aVar, Context context, qm.n nVar, Uri uri) {
        String queryParameter = uri.getQueryParameter("facilityId");
        if (queryParameter == null) {
            return null;
        }
        Facility facilityFindWithId = ((js.m) aVar.get()).findWithId(queryParameter);
        if (facilityFindWithId == null) {
            nVar.recordHandledException(new Exception("CallToBook - Facility not found for ID: " + queryParameter));
            return null;
        }
        String phone = facilityFindWithId.getPhone();
        if (!com.google.common.base.v.b(phone)) {
            return w(phone, context, o6.make_call_disclaimer);
        }
        nVar.recordHandledException(new Exception("CallToBook - Facility with ID " + queryParameter + " has no phone number"));
        return null;
    }

    public static /* synthetic */ IntentNavigationEntry o(qm.n nVar, Context context, Uri uri) {
        String queryParameter = uri.getQueryParameter("redirect");
        if (!com.google.common.base.v.b(queryParameter)) {
            return new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(queryParameter))).m();
        }
        String queryParameter2 = uri.getQueryParameter("url");
        if (com.google.common.base.v.b(queryParameter2)) {
            nVar.recordHandledException(new Exception("No url provided for deep linkL: " + uri));
            return null;
        }
        if (queryParameter2.endsWith(".pdf")) {
            queryParameter2 = "https://drive.google.com/viewerng/viewer?embedded=true&url=" + Uri.encode(queryParameter2);
        }
        return new IntentNavigationEntry.b(HybridPageActivity.Z1(context, queryParameter2, uri.getQueryParameter("title"), Boolean.valueOf(Boolean.parseBoolean(uri.getQueryParameter("hideTitle"))))).u(Boolean.parseBoolean(uri.getQueryParameter("foundation")) ? com.disney.wdpro.aligator.d.FOUNDATION : com.disney.wdpro.aligator.d.STACK).p().m();
    }

    public static /* synthetic */ IntentNavigationEntry s(Context context, Uri uri) {
        String queryParameter = uri.getQueryParameter("id");
        if (com.google.common.base.v.b(queryParameter)) {
            return null;
        }
        return new IntentNavigationEntry.b(ChecklistActivity.createIntent(context, queryParameter)).withLoginCheck().m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void t(bp.a aVar, AtomicReference<String> atomicReference, Map<String, String> map, FinderConfigurationModel finderConfigurationModel, AtomicReference<Boolean> atomicReference2) {
        FinderConfigurationModel.FinderConfig config = finderConfigurationModel.getConfig();
        FeatureMenuAnalytics moreScreenAnalytics = config != null ? finderConfigurationModel.getConfig().getMoreScreenAnalytics() : null;
        if (config != null) {
            if (moreScreenAnalytics != null) {
                String action = moreScreenAnalytics.getAction();
                if (action != null) {
                    atomicReference.set(action);
                }
                Map<? extends String, ? extends String> data = moreScreenAnalytics.getData();
                if (data != null) {
                    map.putAll(data);
                }
            }
            atomicReference2.set(Boolean.valueOf(aVar.b(config.getActionSheetMinAppVersion(), false)));
        }
    }

    private z20.d u(Context context, Resources resources, int i, String str) {
        return new z20.d.a(context).r(h6.splash_text_color).l(str).p(j6.splash_brand_logo).q(j6.splash_sponsor_logo).m(j6.splash_background).s(i).n(resources.getInteger(l6.distinctly_splash_fade_in_duration)).o(resources.getInteger(l6.distinctly_splash_fade_out_duration)).k();
    }

    private static Provider<NavigationEntry<?>> v(final Context context, final int i) {
        return new Provider() { // from class: w00.z0
            public final Object get() {
                return k1.g(context, i);
            }
        };
    }

    public static IntentNavigationEntry w(String str, Context context, int i) {
        Intent intent = new Intent(context, (Class<?>) CallDialogActivity.class);
        intent.putExtra("PHONE_NUMBER", str);
        intent.putExtra("DISCLAIMER_RES_ID", i);
        return new IntentNavigationEntry.b(intent).m();
    }

    private IntentNavigationEntry y(Context context) {
        return new IntentNavigationEntry.b(SubscriptionListsActivity.createIntent(context)).withLoginCheck().m();
    }

    @Singleton
    protected js.a A(@Named("finderDB") ep.w wVar, qm.n nVar) {
        return new hp.a(wVar, wVar.F(ep.i.a.ANALYTICS), nVar);
    }

    @Singleton
    protected js.d0 A0(@Named("finderDB") ep.w wVar, com.disney.wdpro.commons.x xVar) {
        return new hp.r0(wVar, xVar, wVar.F(ep.i.a.TODAY), wVar.F(ep.i.a.CALENDAR));
    }

    qm.m B(y20.u uVar) {
        return uVar;
    }

    @Singleton
    zo.b B0(h10.a aVar) {
        return aVar;
    }

    @Singleton
    public UUID C() {
        return UUID.randomUUID();
    }

    @Singleton
    protected js.e0 C0(@Named("finderDB") ep.w wVar) {
        return new hp.s0(wVar, wVar.F(ep.i.a.SEARCH_SUGGESTIONS));
    }

    @Singleton
    q70.v D(p000p20.a aVar) {
        return aVar;
    }

    @Named("more_adapters")
    public com.disney.wdpro.commons.adapter.c<?, ?> D0() {
        return new r20.e();
    }

    @Singleton
    protected js.b E(@Named("finderDB") ep.w wVar, com.disney.wdpro.commons.x xVar) {
        return new hp.f(wVar, wVar.F(ep.i.a.BLOCKOUT_DATES), xVar);
    }

    @Named("more_adapters")
    public com.disney.wdpro.commons.adapter.c<?, ?> E0() {
        return new r20.f();
    }

    @Named("ClientCardSourceMap")
    public o10.b F(p10.a aVar) {
        return new o10.b(aVar);
    }

    @Singleton
    SecretConfig F0(Context context) {
        return new SecretConfig(context).f();
    }

    hp.t G(@Named("finderDB") ep.w wVar) {
        return new hp.t(wVar, wVar.F(ep.i.a.EXPERIENCE));
    }

    @Singleton
    z20.d G0(Context context, ep.h hVar, LiveConfigurations liveConfigurations) {
        String distinctlyDisneyAnimationUrl;
        int iIntValue;
        String str;
        Resources resources = context.getResources();
        try {
            distinctlyDisneyAnimationUrl = liveConfigurations.getDistinctlyDisneyAnimationUrl();
            try {
                iIntValue = liveConfigurations.getDistinctlyDisneyMaxDuration().intValue() * 1000;
            } catch (NullPointerException unused) {
                iIntValue = 0;
            }
        } catch (NullPointerException unused2) {
            distinctlyDisneyAnimationUrl = null;
        }
        int i = iIntValue;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        JsonParser jsonParser = new JsonParser();
        if (distinctlyDisneyAnimationUrl != null) {
            try {
                if (!distinctlyDisneyAnimationUrl.isEmpty() && hVar.i(distinctlyDisneyAnimationUrl) && i > 0) {
                    hVar.c(distinctlyDisneyAnimationUrl);
                    String strG = hVar.g(distinctlyDisneyAnimationUrl);
                    return x(hVar, strG, i, context, resources, mediaMetadataRetriever, jsonParser, new FileReader(strG));
                }
                str = distinctlyDisneyAnimationUrl;
                if (str != null && !str.isEmpty() && hVar.h() && i > 0) {
                    String strE = hVar.e();
                    return x(hVar, strE, i, context, resources, mediaMetadataRetriever, jsonParser, new FileReader(strE));
                }
            } catch (FileNotFoundException unused3) {
            }
        } else {
            str = distinctlyDisneyAnimationUrl;
            if (str != null) {
                String strE2 = hVar.e();
                return x(hVar, strE2, i, context, resources, mediaMetadataRetriever, jsonParser, new FileReader(strE2));
            }
        }
        return null;
    }

    @Singleton
    protected hp.k0 H(@Named("finderDB") ep.w wVar) {
        return new hp.k0(wVar, wVar.F(ep.i.a.MOBILE_NETWORK));
    }

    List<s70.k> H0(Context context, z20.f fVar, js.q qVar, final bp.a aVar) {
        Provider provider = new Provider() { // from class: w00.w0
            public final Object get() {
                return new DialogFragmentNavigationEntry.b(ActionSheetFragment.INSTANCE.newInstance()).i("ActionSheetFragmentTAG").f();
            }
        };
        long integer = fVar.b() ? context.getResources().getInteger(l6.distinctly_splash_total_duration) : 0L;
        final AtomicReference atomicReference = new AtomicReference("");
        final HashMap mapN = com.google.common.collect.v0.n();
        Optional optionalFindFirst = qVar.a().stream().findFirst();
        final AtomicReference atomicReference2 = new AtomicReference(Boolean.FALSE);
        optionalFindFirst.ifPresent(new Consumer() { // from class: w00.x0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                k1.t(aVar, atomicReference, mapN, (FinderConfigurationModel) obj, atomicReference2);
            }
        });
        return com.google.common.collect.j0.t(new s70.k[]{new s70.k(v(context, 0), o6.cb_finderdefaults_home_tab_bar_accessibility, j6.home_tab_bar_selector, true, "Dashboard"), new s70.k(v(context, 1), o6.cb_finderdefaults_finder_tab_bar_accessibility, j6.finder_tab_bar_selector, true, "Finder"), new s70.k(provider, o6.cb_finderdefaults_actionsheet_tab_bar_accessibility, j6.tab_plus_icon, false, -1, "Plus", context.getString(o6.plus_pulse_animation), integer, (Map) null, !((Boolean) atomicReference2.get()).booleanValue()), new s70.k(v(context, 3), o6.cb_finderdefaults_search_tab_bar_accessibility, j6.search_tab_bar_selector, true, FacilityAnalyticsNames.SEARCH), new s70.k(v(context, 4), o6.cb_finderdefaults_more_tab_bar_accessibility, j6.more_tab_bar_selector, true, -1, (String) atomicReference.get(), (String) null, 0L, mapN)});
    }

    @Singleton
    protected js.l I(@Named("finderDB") ep.w wVar) {
        return new hp.w(wVar, wVar.F(ep.i.a.CATEGORIES), wVar.F(ep.i.a.CATEGORY_LIST));
    }

    @Named("view_models")
    androidx.lifecycle.r1 I0(List<s70.k> list, s70.i0 i0Var, s70.x xVar) {
        return new b20.a(com.google.common.collect.j0.q(list), i0Var.getType(), xVar);
    }

    @Singleton
    protected js.d J(@Named("finderDB") ep.w wVar) {
        return new hp.g(wVar, wVar.F(ep.i.a.CHARACTERS_APPEARANCES));
    }

    @Singleton
    RemoteConfigManager J0(ProxyFactory proxyFactory, RemoteConfigManagerImpl remoteConfigManagerImpl) {
        return (RemoteConfigManager) proxyFactory.createProxy(remoteConfigManagerImpl);
    }

    @Singleton
    h10.h K(h10.f fVar) {
        return fVar;
    }

    @Singleton
    public androidx.work.c K0(n0 n0Var) {
        return new androidx.work.c.a().u(n0Var).a();
    }

    @Singleton
    h10.c L(h10.d dVar) {
        return dVar;
    }

    @Singleton
    AccessibilityManager L0(Context context) {
        return (AccessibilityManager) context.getSystemService("accessibility");
    }

    @Singleton
    @Named("DashboardProvider")
    m10.i M(Context context, uo.a aVar, com.disney.wdpro.commons.monitor.l lVar, com.disney.wdpro.commons.k kVar, AuthenticationManager authenticationManager, LiveConfigurations liveConfigurations, @Named("ioDispatcher") kotlinx.coroutines.l0 l0Var, bp.e eVar, @Named("DashboardSourcesForDashboardProvider") m10.k kVar2) {
        return new m10.j(context, kVar2, aVar, lVar, kVar, authenticationManager, liveConfigurations, l0Var, eVar);
    }

    @Singleton
    protected Set<Class<? extends com.disney.wdpro.commons.d>> M0() {
        return com.google.common.collect.u1.g(new Class[]{SplashActivity.class, TutorialActivity.class});
    }

    @Singleton
    @Named("DashboardSourcesForDashboardProvider")
    m10.k N(@Named("DashboardSources") Set<CardSource> set, @Named("DashboardCache") m10.h hVar, ProxyFactory proxyFactory) {
        HandlerThread handlerThread = new HandlerThread("DashboardSourcesForDashboardProvider");
        handlerThread.start();
        return new m10.x0(new Handler(handlerThread.getLooper()), new ArrayList(set), hVar, (m10.f) proxyFactory.createProxy(new m10.g()));
    }

    @Singleton
    qt.m N0(ProxyFactory proxyFactory, qt.d0 d0Var) {
        return (qt.m) proxyFactory.createProxy(d0Var);
    }

    @Singleton
    @Named("DashboardSourcesForDashboardViewModelImpl")
    m10.k O(@Named("DashboardSources") Set<CardSource> set, @Named("DashboardCache") m10.h hVar, ProxyFactory proxyFactory) {
        HandlerThread handlerThread = new HandlerThread("DashboardSourcesForDashboardViewModelImpl");
        handlerThread.start();
        return new m10.x0(new Handler(handlerThread.getLooper()), new ArrayList(set), hVar, (m10.f) proxyFactory.createProxy(new m10.g()));
    }

    @Singleton
    so.a O0(Context context) {
        return new so.a(uo.c.b(context), context.getString(o6.environment_region));
    }

    @Named("view_models")
    androidx.lifecycle.r1 P(@Named("DashboardProvider") m10.i iVar, qm.j jVar, AuthenticationManager authenticationManager, ep.v vVar, a30.o oVar, ep.d dVar, c10.c cVar, com.disney.wdpro.park.analytics.f fVar, Provider<com.disney.wdpro.park.dashboard.sources.g> provider, @Named("ioDispatcher") kotlinx.coroutines.l0 l0Var, com.disney.wdpro.dash.userEvent.h hVar, y80.a0 a0Var, @Named("DashboardSourcesForDashboardViewModelImpl") m10.k kVar, Optional<com.disney.wdpro.dash.dash_secure.h> optional) {
        return new m10.r(iVar, jVar, authenticationManager, vVar, oVar, dVar, cVar, fVar, (com.disney.wdpro.park.dashboard.sources.g) provider.get(), l0Var, hVar, a0Var, kVar, optional);
    }

    @Singleton
    LocationManager P0(Context context) {
        return (LocationManager) context.getSystemService("location");
    }

    @Singleton
    com.disney.wdpro.httpclient.h Q() {
        return new com.disney.wdpro.httpclient.h.a(new com.disney.wdpro.httpclient.i());
    }

    @Singleton
    PowerManager Q0(Context context) {
        return (PowerManager) context.getSystemService("power");
    }

    @Singleton
    public com.disney.wdpro.commons.deeplink.f R(Context context, @Named("default_deep_link_navigation_provider") com.disney.wdpro.commons.deeplink.x xVar, Set<com.disney.wdpro.commons.deeplink.x> set) {
        ArrayList arrayListH = com.google.common.collect.u0.h();
        arrayListH.add(xVar);
        arrayListH.addAll(set);
        return new com.disney.wdpro.commons.deeplink.f(new com.disney.wdpro.commons.deeplink.d0(arrayListH));
    }

    @Singleton
    ss.z R0(n20.i iVar) {
        return iVar;
    }

    @Singleton
    @Named("deep_link_finder_navigation_function")
    Function1<Uri, IntentNavigationEntry> S(final Context context) {
        return new Function1() { // from class: w00.v0
            public final Object invoke(Object obj) {
                return k1.k(context, (Uri) obj);
            }
        };
    }

    @Singleton
    protected RemoteConfigProvider S0(@Named("finderDB") ep.w wVar, y20.u uVar, bp.a aVar, js.j jVar) {
        return new y20.m(wVar, uVar, aVar, jVar);
    }

    @Singleton
    public oo.a T(ProxyFactory proxyFactory, oo.b bVar) {
        return (oo.a) proxyFactory.createProxy(bVar);
    }

    @Singleton
    protected RemoteConfiguration T0(@Named("finderDB") ep.w wVar, RemoteConfigProvider remoteConfigProvider, Vendomatic vendomatic, y20.u uVar, a20.a aVar) {
        DebugRemoteConfiguration debugRemoteConfiguration = new DebugRemoteConfiguration(new a20.e(new VendomaticRemoteConfigurationImpl(vendomatic, new dp.c(wVar, wVar.F(ep.i.a.CONFIGURATIONS)), remoteConfigProvider), aVar, uVar.getSwitchRemoteConfigurationPriorityLaunchDarklyFirst()));
        List<DebugRemoteConfig> listG = uVar.G();
        if (listG != null && !listG.isEmpty()) {
            HashMap map = new HashMap();
            for (DebugRemoteConfig debugRemoteConfig : listG) {
                map.put(debugRemoteConfig.getKey(), debugRemoteConfig.getValue());
            }
            debugRemoteConfiguration.setDebugConfigs(map);
        }
        debugRemoteConfiguration.enableDebugConfigs(uVar.getDebugRemoteConfigurationsEnabled());
        return debugRemoteConfiguration;
    }

    @Singleton
    n0 U(Set<androidx.work.w0> set) {
        return new n0(set);
    }

    @Singleton
    h10.k U0(h10.i iVar) {
        return iVar;
    }

    @Named("ClientCardSourceMap")
    public o10.b V(p10.c cVar) {
        return new o10.b(cVar);
    }

    @Singleton
    protected js.i W(@Named("finderDB") ep.w wVar, qm.n nVar) {
        return new hp.s(wVar, wVar.F(ep.i.a.ACTIONSHEET), nVar);
    }

    @Singleton
    protected js.j X(@Named("finderDB") ep.w wVar) {
        return new hp.u(wVar, wVar.F(ep.i.a.EXPERIENCE));
    }

    @Singleton
    js.k Y(@Named("finderDB") ep.w wVar) {
        return new hp.v(wVar, wVar.F(ep.i.a.EXTENDED_CATEGORIES));
    }

    @Singleton
    protected js.m Z(@Named("finderDB") ep.w wVar) {
        return new hp.x(wVar, wVar.F(ep.i.a.FACILITIES), wVar.F(ep.i.a.CATEGORY_FILTERS));
    }

    @Singleton
    protected js.n a0(@Named("finderDB") ep.w wVar) {
        return new hp.y(wVar, wVar.F(ep.i.a.FACILITY_STATUS));
    }

    @Singleton
    protected js.p b0(@Named("finderDB") ep.w wVar, js.m mVar, bp.a aVar, Context context) {
        return new hp.z(wVar, wVar.F(ep.i.a.FEATURED_HAPPENINGS), mVar, aVar, context);
    }

    @Singleton
    y20.n c0(final y20.z zVar, final Optional<y20.x> optional) {
        return new y20.n() { // from class: w00.u0
            @Override // y20.n
            public final Fragment a() {
                return k1.d(zVar, optional);
            }
        };
    }

    @Named("more_adapters")
    public com.disney.wdpro.commons.adapter.c<?, ?> d0() {
        return new r20.d();
    }

    @Singleton
    protected js.q e0(@Named("finderDB") ep.w wVar) {
        return new hp.b0(wVar, wVar.F(ep.i.a.EXPERIENCE));
    }

    @Singleton
    js.r f0(@Named("finderDB") ep.w wVar) {
        return new hp.c0(wVar, wVar.F(ep.i.a.FORECASTED_WAIT_TIME));
    }

    x80.b g0() {
        return new x80.b();
    }

    @Singleton
    protected js.y h0(@Named("finderDB") ep.w wVar) {
        return new hp.f0(wVar, wVar.F(ep.i.a.DASHBOARD));
    }

    @Named("view_models")
    androidx.lifecycle.r1 i0(@Named("finderDB") ep.w wVar) {
        return new com.disney.wdpro.park.fragments.f(wVar, wVar.F(ep.i.a.EXPERIENCE));
    }

    @Singleton
    y20.o j0(final y20.z zVar, final Optional<y20.y> optional) {
        return new y20.o() { // from class: w00.y0
            @Override // y20.o
            public final Fragment a() {
                return k1.j(zVar, optional);
            }
        };
    }

    @Singleton
    com.disney.wdpro.httpclient.l.b k0(final y20.u uVar, final so.a aVar, final h20.d dVar, final com.disney.wdpro.commons.n nVar, final Context context, final com.disney.wdpro.httpclient.e eVar, @Named("AppSpecificInterceptors") final List<com.disney.wdpro.httpclient.w> list, final qm.n nVar2) {
        if (!nVar.j()) {
            com.disney.wdpro.httpclient.l.k(com.disney.wdpro.httpclient.l.c.FULL);
        }
        return new com.disney.wdpro.httpclient.l.b() { // from class: w00.q0
            public final List a() {
                return k1.f(aVar, dVar, eVar, context, nVar2, uVar, nVar, list);
            }
        };
    }

    @Singleton
    InvocationCallableFactory m0(StickyEventBus stickyEventBus, InvocationCache invocationCache) {
        return new InvocationCallableFactory(invocationCache, new a(stickyEventBus));
    }

    @Named("more_adapters")
    public com.disney.wdpro.commons.adapter.c<?, ?> n0() {
        return new r20.a();
    }

    @Singleton
    com.disney.wdpro.commons.monitor.l o0(y20.u uVar, com.disney.wdpro.commons.monitor.i iVar, FakeLocationManager fakeLocationManager) {
        String strK = uVar.k();
        if (strK == null) {
            return iVar;
        }
        fakeLocationManager.h(strK);
        return fakeLocationManager;
    }

    @Named("ClientCardSourceMap")
    public o10.b p0(p10.e eVar) {
        return new o10.b(eVar);
    }

    @Singleton
    protected js.a0 q0(@Named("finderDB") ep.w wVar, com.disney.wdpro.commons.x xVar, js.m mVar) {
        return new hp.h0(wVar, xVar, wVar.F(ep.i.a.CALENDAR), mVar);
    }

    @Singleton
    o20.j r0() {
        return new o20.j();
    }

    @Named("ClientCardSourceMap")
    public o10.b s0(p10.g gVar) {
        return new o10.b(gVar);
    }

    @Singleton
    o10.k t0(Context context, hp.k0 k0Var, o10.h hVar, bp.a aVar) {
        return new o10.k(context, k0Var, hVar, aVar);
    }

    @Singleton
    public com.disney.wdpro.commons.deeplink.x u0(final Context context, @Named("deep_link_finder_navigation_function") Function1<Uri, IntentNavigationEntry> function1, final qt.j jVar, final bl0.a<js.m> aVar, final qm.n nVar, final bp.a aVar2, final LiveConfigurations liveConfigurations, final jt.d dVar, SecretConfig secretConfig, final js.j jVar2, final jt.c cVar, com.disney.wdpro.commons.n nVar2) {
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        bVar.register(com.disney.wdpro.commons.deeplink.o.HOME.getLink(), function1);
        bVar.register(com.disney.wdpro.commons.deeplink.o.SEARCH.getLink(), function1);
        bVar.register(com.disney.wdpro.commons.deeplink.h.DASHBOARD.getLink(), function1);
        bVar.register(com.disney.wdpro.commons.deeplink.v.MORE_SCREEN.getLink(), function1);
        bVar.register(com.disney.wdpro.commons.deeplink.o.HELP.getLink(), new IntentNavigationEntry.b(AboutActivity.createIntent(context)).m());
        bVar.register(com.disney.wdpro.commons.deeplink.o.PRIVACY.getLink(), new IntentNavigationEntry.b(PrivacyAndLegalFoundationActivity.createIntent(context)).m());
        bVar.register("web_link", new Function1() { // from class: w00.a1
            public final Object invoke(Object obj) {
                return k1.c(jVar2, context, nVar, (Uri) obj);
            }
        });
        if (!nVar2.j()) {
            bVar.register("debugmenu", new Function1() { // from class: w00.d1
                public final Object invoke(Object obj) {
                    return new IntentNavigationEntry.b(new Intent(context, (Class<?>) SettingsActivity.class)).m();
                }
            });
        }
        bVar.register(com.disney.wdpro.commons.deeplink.o.DETAIL.getLink(), new Function1() { // from class: w00.e1
            public final Object invoke(Object obj) {
                return k1.i(aVar, dVar, context, jVar, (Uri) obj);
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.o.FIND_ON_MAP.getLink(), new Function1() { // from class: w00.f1
            public final Object invoke(Object obj) {
                return k1.l(aVar, cVar, context, jVar, (Uri) obj);
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.o.CALL_TO_BOOK.getLink(), new Function1() { // from class: w00.g1
            public final Object invoke(Object obj) {
                return k1.n(aVar, context, nVar, (Uri) obj);
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.h0.FULLSCREEN.getLink(), new Function1() { // from class: w00.h1
            public final Object invoke(Object obj) {
                return ParkLibVideoPlayerActivity.u4(context, nVar, (Uri) obj, jVar2);
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.o.FINDER.getLink(), function1);
        bVar.register(com.disney.wdpro.commons.deeplink.o.CHECK_LIST.getLink(), new Function1() { // from class: w00.i1
            public final Object invoke(Object obj) {
                return k1.s(context, (Uri) obj);
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.s.HYBRID_PAGE.getLink(), new Function1() { // from class: w00.r0
            public final Object invoke(Object obj) {
                return k1.o(nVar, context, (Uri) obj);
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.r.HUB.getLink(), new Function1() { // from class: w00.s0
            public final Object invoke(Object obj) {
                Uri uri = (Uri) obj;
                return new IntentNavigationEntry.b(HubCampaignActivity.INSTANCE.a(context, uri.getQueryParameter("id"), uri.getQueryParameter("tabId"))).m();
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.o.LINK_TO_ACCOUNT.getLink(), new Function1() { // from class: w00.t0
            public final Object invoke(Object obj) {
                return k1.a(context, aVar2, liveConfigurations, (Uri) obj);
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.c0.MOBILE_DEVICE_NOTIFICATIONS.getLink(), y(context));
        bVar.register(com.disney.wdpro.commons.deeplink.o.MOBILE_DEVICE_NOTIFICATIONS.getLink(), y(context));
        bVar.register(com.disney.wdpro.commons.deeplink.c0.AVATAR_SELECTION.getLink(), new Function1() { // from class: w00.b1
            public final Object invoke(Object obj) {
                return new IntentNavigationEntry.b(ProfileFoundationActivity.createDefaultIntent(context, new FragmentNavigationEntry.b(AvatarSelectorFragment.newInstance()).withLoginCheck().k(), true)).withLoginCheck().m();
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.j0.AUDIO_TOURS.getLink(), new IntentNavigationEntry.b(CuratedMapActivity.S1(context, "", "AudioToursMap")).m());
        bVar.register(com.disney.wdpro.commons.deeplink.j0.RECOMMENDER.getLink(), new IntentNavigationEntry.b(CuratedMapActivity.S1(context, "", "RecommenderMap")).m());
        bVar.register(com.disney.wdpro.commons.deeplink.j0.EXTENDED_CATEGORIES.getLink(), new Function1() { // from class: w00.c1
            public final Object invoke(Object obj) {
                return new IntentNavigationEntry.b(CuratedMapActivity.S1(context, ((Uri) obj).getQueryParameter("id"), "CuratedMap")).m();
            }
        });
        return bVar;
    }

    @Singleton
    public com.disney.wdpro.commons.deeplink.t v0() {
        return new v10.d0();
    }

    @Singleton
    rm.d w0(Context context, qm.n nVar) {
        return new rm.d(rm.d.Companion.a());
    }

    z20.d x(ep.h hVar, String str, int i, Context context, Resources resources, MediaMetadataRetriever mediaMetadataRetriever, JsonParser jsonParser, FileReader fileReader) {
        if (hVar.a(str, "mp4")) {
            try {
                mediaMetadataRetriever.setDataSource(str);
                long j = Long.parseLong(mediaMetadataRetriever.extractMetadata(9));
                if (j > 0 && j <= i) {
                    return u(context, resources, (int) j, str);
                }
            } catch (Exception unused) {
                return null;
            }
        }
        if (hVar.a(str, "json")) {
            try {
                JSONObject jSONObject = new JSONObject(jsonParser.parse(fileReader).toString());
                double dOptDouble = (jSONObject.optDouble("op") / jSONObject.optDouble("fr")) * 1000.0d;
                if (dOptDouble > 0.0d && dOptDouble <= i) {
                    return u(context, resources, (int) dOptDouble, str);
                }
            } catch (Exception unused2) {
            }
        }
        return null;
    }

    @Singleton
    protected ProxyFactory x0(InvocationCallableFactory invocationCallableFactory) {
        return new ProxyFactory(invocationCallableFactory, new UIThreadEnforcer());
    }

    @Singleton
    @Named("replicationExecutor")
    public ExecutorService y0() {
        return Executors.newSingleThreadExecutor();
    }

    public p001t10.a z(@Named("finderDB") ep.w wVar, qm.n nVar, @Named("ioDispatcher") kotlinx.coroutines.l0 l0Var) {
        return new p001t10.b(wVar, nVar, l0Var);
    }

    public ScheduledExecutorService z0() {
        return Executors.newSingleThreadScheduledExecutor();
    }
}
