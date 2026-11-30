package com.disney.wdpro.park;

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
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FeatureMenuAnalytics;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.facilityui.activities.CuratedMapActivity;
import com.disney.wdpro.facilityui.activities.HybridPageActivity;
import com.disney.wdpro.httpclient.BulkHttpApiClient;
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
import t30.DebugRemoteConfig;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class n1 {
    public static final String ACTION_SHEET_FRAGMENT_TAG = "ActionSheetFragmentTAG";
    public static final String APP_SPECIFIC_INTERCEPTORS = "AppSpecificInterceptors";
    public static final String DASHBOARD_CACHE = "DashboardCache";
    public static final String DASHBOARD_PROVIDER = "DashboardProvider";
    public static final String DASHBOARD_SOURCE = "DashboardSources";
    public static final String DASHBOARD_SOURCES_FOR_PROVIDER = "DashboardSourcesForDashboardProvider";
    public static final String DASHBOARD_SOURCES_FOR_VIEW_MODEL = "DashboardSourcesForDashboardViewModelImpl";
    public static final String DEEP_LINK_FINDER_NAVIGATION_FUNCTION = "deep_link_finder_navigation_function";
    public static final String DEFAULT_DEEP_LINK_NAVIGATION_PROVIDER = "default_deep_link_navigation_provider";
    private static final String EMPTY_STRING = "";
    public static final String GOOGLE_PDF_VIEWER = "https://drive.google.com/viewerng/viewer?embedded=true&url=";
    public static final String KEY_REGEX_HYBRID_URL = "hybridUrl";
    public static final String KEY_REGEX_VIDEO_URL = "videoUrl";
    public static final String MORE_LINKING_LIST = "more_linking_list";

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
            handler.post(new Runnable() { // from class: com.disney.wdpro.park.m1
                @Override // java.lang.Runnable
                public final void run() {
                    stickyEventBus.postSticky(obj, set);
                }
            });
        }
    }

    public static /* synthetic */ IntentNavigationEntry a(Context context, com.disney.wdpro.commons.utils.a aVar, LiveConfigurations liveConfigurations, Uri uri) {
        return (androidx.preference.j.b(context).getBoolean(context.getString(a7.settings_linking_key), false) || aVar.b(liveConfigurations.getMinAppVersionForLinkToAccount(), false)) ? new IntentNavigationEntry.b(LinkingHubActivity.createIntent(context, uri.getQueryParameter("tab"), uri.getQueryParameter("vid"))).withLoginCheck().v(LinkingHubActivity.LINK_GUEST_REQUEST_CODE).m() : new IntentNavigationEntry.b(MoreLinkingActivity.createIntent(context)).withLoginCheck().m();
    }

    public static /* synthetic */ IntentNavigationEntry c(yn.i iVar, Context context, com.disney.wdpro.analytics.o oVar, Uri uri) {
        String queryParameter = uri.getQueryParameter("url");
        Map validationRegex = iVar.getConfiguration().getValidationRegex();
        if (validationRegex != null) {
            String str = (String) validationRegex.get(KEY_REGEX_HYBRID_URL);
            if (!com.google.common.base.y.b(str)) {
                Pattern patternCompile = Pattern.compile(str);
                if (!com.google.common.base.y.b(queryParameter) && patternCompile.matcher(queryParameter).matches()) {
                    return new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(queryParameter))).m();
                }
                Exception exc = new Exception(context.getString(a7.url_regex_error, queryParameter));
                context.getString(a7.url_regex_error, queryParameter);
                oVar.recordHandledException(exc);
            }
        }
        return null;
    }

    public static /* synthetic */ Fragment d(com.disney.wdpro.park.settings.a0 a0Var, Optional optional) {
        return (a0Var.a() && optional.isPresent()) ? ((com.disney.wdpro.park.settings.y) optional.get()).a() : com.disney.wdpro.park.fragments.d2.INSTANCE.a();
    }

    public static /* synthetic */ List f(com.disney.wdpro.commons.i18n.a aVar, z30.d dVar, com.disney.wdpro.httpclient.e eVar, Context context, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.park.settings.u uVar, com.disney.wdpro.commons.n nVar, List list) {
        ArrayList arrayListI = com.google.common.collect.n1.i();
        arrayListI.add(new xn.a(aVar));
        arrayListI.add(dVar);
        arrayListI.add(eVar);
        arrayListI.add(new z30.h(context));
        arrayListI.add(new z30.b(context, oVar, uVar, nVar));
        if (uVar.getCustomHeaderEnabled()) {
            arrayListI.add(new z30.a(uVar.getCustomHeaders()));
        }
        if (uVar.getProdCEnabled()) {
            arrayListI.add(new z30.c(z30.c.PRODC_HEADER_VALUE));
        } else if (uVar.getSoftLaunchEnabled()) {
            arrayListI.add(new z30.c(z30.c.SOFT_LAUNCH_HEADER_VALUE));
        }
        if (!list.isEmpty()) {
            arrayListI.addAll(list);
        }
        return arrayListI;
    }

    public static /* synthetic */ NavigationEntry g(Context context, int i) {
        IntentNavigationEntry.b bVarQ = new IntentNavigationEntry.b(new Intent(context, (Class<?>) FinderActivity.class).putExtra("TAB_POSITION", i)).o().q();
        int i2 = s6.do_nothing;
        return bVarQ.withAnimations(new NavigationEntry.b(i2, i2)).m();
    }

    public static /* synthetic */ IntentNavigationEntry i(sk0.a aVar, com.disney.wdpro.facilityui.fragments.finder.d dVar, Context context, com.disney.wdpro.facilityui.manager.k kVar, Uri uri) {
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
        if (queryParameter == null || (facilityFindWithId = ((yn.l) aVar.get()).findWithId(queryParameter)) == null) {
            return null;
        }
        return new IntentNavigationEntry.b(dVar.c(context, new ro.v(facilityFindWithId, kVar.d(facilityFindWithId), arrayList2), false, new ro.q.a().h(), 3, (String) null, false, queryParameter2, queryParameter3, arrayList2)).m();
    }

    public static /* synthetic */ Fragment j(com.disney.wdpro.park.settings.a0 a0Var, Optional optional) {
        return (a0Var.a() && optional.isPresent()) ? ((com.disney.wdpro.park.settings.z) optional.get()).a() : com.disney.wdpro.park.dashboard.n0.INSTANCE.a();
    }

    public static /* synthetic */ IntentNavigationEntry k(Context context, Uri uri) {
        Intent intent = new Intent(context, (Class<?>) FinderActivity.class);
        intent.setData(uri);
        return new IntentNavigationEntry.b(intent).m();
    }

    public static /* synthetic */ IntentNavigationEntry l(sk0.a aVar, com.disney.wdpro.facilityui.fragments.finder.c cVar, Context context, com.disney.wdpro.facilityui.manager.k kVar, Uri uri) {
        Facility facilityFindWithId;
        String queryParameter = uri.getQueryParameter("facilityId");
        if (queryParameter == null || (facilityFindWithId = ((yn.l) aVar.get()).findWithId(queryParameter)) == null) {
            return null;
        }
        return new IntentNavigationEntry.b(cVar.a(context, new ro.v(facilityFindWithId, kVar.d(facilityFindWithId)), (String) null)).m();
    }

    public static /* synthetic */ IntentNavigationEntry n(sk0.a aVar, Context context, com.disney.wdpro.analytics.o oVar, Uri uri) {
        String queryParameter = uri.getQueryParameter("facilityId");
        if (queryParameter == null) {
            return null;
        }
        Facility facilityFindWithId = ((yn.l) aVar.get()).findWithId(queryParameter);
        if (facilityFindWithId == null) {
            oVar.recordHandledException(new Exception("CallToBook - Facility not found for ID: " + queryParameter));
            return null;
        }
        String phone = facilityFindWithId.getPhone();
        if (!com.google.common.base.y.b(phone)) {
            return w(phone, context, a7.make_call_disclaimer);
        }
        oVar.recordHandledException(new Exception("CallToBook - Facility with ID " + queryParameter + " has no phone number"));
        return null;
    }

    @Singleton
    static com.disney.wdpro.park.deeplink.a0 n0(Set<com.disney.wdpro.commons.deeplink.v> set) {
        return new com.disney.wdpro.park.deeplink.a0(set);
    }

    public static /* synthetic */ IntentNavigationEntry o(com.disney.wdpro.analytics.o oVar, Context context, Uri uri) {
        String queryParameter = uri.getQueryParameter("redirect");
        if (!com.google.common.base.y.b(queryParameter)) {
            return new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(queryParameter))).m();
        }
        String queryParameter2 = uri.getQueryParameter("url");
        if (com.google.common.base.y.b(queryParameter2)) {
            oVar.recordHandledException(new Exception("No url provided for deep linkL: " + uri));
            return null;
        }
        if (queryParameter2.endsWith(".pdf")) {
            queryParameter2 = GOOGLE_PDF_VIEWER + Uri.encode(queryParameter2);
        }
        return new IntentNavigationEntry.b(HybridPageActivity.d0(context, queryParameter2, uri.getQueryParameter("title"), Boolean.valueOf(Boolean.parseBoolean(uri.getQueryParameter("hideTitle"))))).w(Boolean.parseBoolean(uri.getQueryParameter(com.disney.wdpro.park.deeplink.s.FOUNDATION)) ? com.disney.wdpro.aligator.d.FOUNDATION : com.disney.wdpro.aligator.d.STACK).q().m();
    }

    public static /* synthetic */ IntentNavigationEntry s(Context context, Uri uri) {
        String queryParameter = uri.getQueryParameter("id");
        if (com.google.common.base.y.b(queryParameter)) {
            return null;
        }
        return new IntentNavigationEntry.b(ChecklistActivity.createIntent(context, queryParameter)).withLoginCheck().m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void t(com.disney.wdpro.commons.utils.a aVar, AtomicReference<String> atomicReference, Map<String, String> map, FinderConfigurationModel finderConfigurationModel, AtomicReference<Boolean> atomicReference2) {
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

    private com.disney.wdpro.park.splash.d u(Context context, Resources resources, int i, String str) {
        return new com.disney.wdpro.park.splash.d.a(context).r(t6.splash_text_color).l(str).p(v6.splash_brand_logo).q(v6.splash_sponsor_logo).m(v6.splash_background).s(i).n(resources.getInteger(x6.distinctly_splash_fade_in_duration)).o(resources.getInteger(x6.distinctly_splash_fade_out_duration)).k();
    }

    private static Provider<NavigationEntry<?>> v(final Context context, final int i) {
        return new Provider() { // from class: com.disney.wdpro.park.c1
            public final Object get() {
                return n1.g(context, i);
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
    protected yn.a A(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar, com.disney.wdpro.analytics.o oVar) {
        return new com.disney.wdpro.dash.dao.a(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.ANALYTICS), oVar);
    }

    @Singleton
    @Named("replicationExecutor")
    public ExecutorService A0() {
        return Executors.newSingleThreadExecutor();
    }

    com.disney.wdpro.analytics.n B(com.disney.wdpro.park.settings.u uVar) {
        return uVar;
    }

    public ScheduledExecutorService B0() {
        return Executors.newSingleThreadScheduledExecutor();
    }

    @Singleton
    public UUID C() {
        return UUID.randomUUID();
    }

    @Singleton
    protected yn.c0 C0(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar, com.disney.wdpro.commons.x xVar) {
        return new com.disney.wdpro.dash.dao.q0(wVar, xVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.TODAY), wVar.F(com.disney.wdpro.dash.couchbase.i.a.CALENDAR));
    }

    @Singleton
    com.disney.wdpro.support.badging.w D(com.disney.wdpro.park.morescreen.a aVar) {
        return aVar;
    }

    @Singleton
    km.b D0(com.disney.wdpro.park.contentsquare.a aVar) {
        return aVar;
    }

    @Singleton
    protected yn.b E(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar, com.disney.wdpro.commons.x xVar) {
        return new com.disney.wdpro.dash.dao.f(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.BLOCKOUT_DATES), xVar);
    }

    @Singleton
    protected yn.d0 E0(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar) {
        return new com.disney.wdpro.dash.dao.r0(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.SEARCH_SUGGESTIONS));
    }

    @Named("ClientCardSourceMap")
    public com.disney.wdpro.park.dashboard.module.onboarding.c F(com.disney.wdpro.park.dashboard.module.onboarding.client.a aVar) {
        return new com.disney.wdpro.park.dashboard.module.onboarding.c(aVar);
    }

    @Named("more_adapters")
    public com.disney.wdpro.commons.adapter.c<?, ?> F0() {
        return new com.disney.wdpro.park.morescreen.adapters.delegates.e();
    }

    @Singleton
    BulkHttpApiClient G(com.disney.wdpro.httpclient.y yVar, com.disney.wdpro.httpclient.l lVar, com.disney.wdpro.commons.j jVar) {
        return new BulkHttpApiClient(yVar, lVar, jVar.getServiceBaseUrl());
    }

    @Named("more_adapters")
    public com.disney.wdpro.commons.adapter.c<?, ?> G0() {
        return new com.disney.wdpro.park.morescreen.adapters.delegates.f();
    }

    com.disney.wdpro.dash.dao.s H(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar) {
        return new com.disney.wdpro.dash.dao.s(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.EXPERIENCE));
    }

    @Singleton
    com.disney.wdpro.commons.settings.f H0(Context context) {
        return new com.disney.wdpro.commons.settings.f(context).fetch();
    }

    @Singleton
    protected com.disney.wdpro.dash.dao.j0 I(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar) {
        return new com.disney.wdpro.dash.dao.j0(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.MOBILE_NETWORK));
    }

    @Singleton
    com.disney.wdpro.park.splash.d I0(Context context, com.disney.wdpro.dash.couchbase.h hVar, LiveConfigurations liveConfigurations) {
        String distinctlyDisneyAnimationUrl;
        int iIntValue;
        String str;
        Resources resources = context.getResources();
        try {
            distinctlyDisneyAnimationUrl = liveConfigurations.getDistinctlyDisneyAnimationUrl();
            try {
                iIntValue = liveConfigurations.getDistinctlyDisneyMaxDuration().intValue() * com.disney.wdpro.park.checklist.adapters.c.MAXIMUM_GROUP_AMOUNT;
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
    protected yn.k J(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar) {
        return new com.disney.wdpro.dash.dao.v(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.CATEGORIES), wVar.F(com.disney.wdpro.dash.couchbase.i.a.CATEGORY_LIST));
    }

    List<com.disney.wdpro.support.bottombar.k> J0(Context context, com.disney.wdpro.park.splash.f fVar, yn.p pVar, final com.disney.wdpro.commons.utils.a aVar) {
        Provider provider = new Provider() { // from class: com.disney.wdpro.park.z0
            public final Object get() {
                return new DialogFragmentNavigationEntry.b(ActionSheetFragment.INSTANCE.newInstance()).i(n1.ACTION_SHEET_FRAGMENT_TAG).f();
            }
        };
        long integer = fVar.b() ? context.getResources().getInteger(x6.distinctly_splash_total_duration) : 0L;
        final AtomicReference atomicReference = new AtomicReference("");
        final HashMap mapT = com.google.common.collect.q1.t();
        Optional optionalFindFirst = pVar.a().stream().findFirst();
        final AtomicReference atomicReference2 = new AtomicReference(Boolean.FALSE);
        optionalFindFirst.ifPresent(new Consumer() { // from class: com.disney.wdpro.park.a1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                n1.t(aVar, atomicReference, mapT, (FinderConfigurationModel) obj, atomicReference2);
            }
        });
        return com.google.common.collect.v0.t(new com.disney.wdpro.support.bottombar.k[]{new com.disney.wdpro.support.bottombar.k(v(context, 0), a7.cb_finderdefaults_home_tab_bar_accessibility, v6.home_tab_bar_selector, true, "Dashboard"), new com.disney.wdpro.support.bottombar.k(v(context, 1), a7.cb_finderdefaults_finder_tab_bar_accessibility, v6.finder_tab_bar_selector, true, com.disney.wdpro.park.analytics.a.ANALYTICS_FINDER), new com.disney.wdpro.support.bottombar.k(provider, a7.cb_finderdefaults_actionsheet_tab_bar_accessibility, v6.tab_plus_icon, false, -1, "Plus", context.getString(a7.plus_pulse_animation), integer, (Map) null, !((Boolean) atomicReference2.get()).booleanValue()), new com.disney.wdpro.support.bottombar.k(v(context, 3), a7.cb_finderdefaults_search_tab_bar_accessibility, v6.search_tab_bar_selector, true, "Search"), new com.disney.wdpro.support.bottombar.k(v(context, 4), a7.cb_finderdefaults_more_tab_bar_accessibility, v6.more_tab_bar_selector, true, -1, (String) atomicReference.get(), (String) null, 0L, mapT)});
    }

    @Singleton
    protected yn.c K(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar) {
        return new com.disney.wdpro.dash.dao.g(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.CHARACTERS_APPEARANCES));
    }

    @Named("view_models")
    androidx.lifecycle.r1 K0(List<com.disney.wdpro.support.bottombar.k> list, com.disney.wdpro.support.bottombar.i0 i0Var, com.disney.wdpro.support.bottombar.x xVar) {
        return new com.disney.wdpro.park.finder.a(com.google.common.collect.v0.r(list), i0Var.getType(), xVar);
    }

    @Singleton
    protected yn.d L(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar, com.disney.wdpro.commons.x xVar) {
        return new com.disney.wdpro.dash.dao.h(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.CLOSED_RESTAURANTS), xVar);
    }

    @Singleton
    RemoteConfigManager L0(ProxyFactory proxyFactory, RemoteConfigManagerImpl remoteConfigManagerImpl) {
        return (RemoteConfigManager) proxyFactory.createProxy(remoteConfigManagerImpl);
    }

    @Singleton
    com.disney.wdpro.park.contentsquare.h M(com.disney.wdpro.park.contentsquare.f fVar) {
        return fVar;
    }

    @Singleton
    public androidx.work.c M0(q0 q0Var) {
        return new androidx.work.c.a().u(q0Var).a();
    }

    @Singleton
    com.disney.wdpro.park.contentsquare.c N(com.disney.wdpro.park.contentsquare.d dVar) {
        return dVar;
    }

    @Singleton
    AccessibilityManager N0(Context context) {
        return (AccessibilityManager) context.getSystemService("accessibility");
    }

    @Singleton
    @Named(DASHBOARD_PROVIDER)
    com.disney.wdpro.park.dashboard.i O(Context context, hm.a aVar, com.disney.wdpro.commons.monitor.l lVar, com.disney.wdpro.commons.k kVar, com.disney.wdpro.httpclient.authentication.f fVar, LiveConfigurations liveConfigurations, @Named("ioDispatcher") kotlinx.coroutines.l0 l0Var, com.disney.wdpro.commons.utils.e eVar, @Named(DASHBOARD_SOURCES_FOR_PROVIDER) com.disney.wdpro.park.dashboard.k kVar2) {
        return new com.disney.wdpro.park.dashboard.j(context, kVar2, aVar, lVar, kVar, fVar, liveConfigurations, l0Var, eVar);
    }

    @Singleton
    protected Set<Class<? extends com.disney.wdpro.commons.d>> O0() {
        return com.google.common.collect.t2.j(new Class[]{SplashActivity.class, TutorialActivity.class});
    }

    @Singleton
    @Named(DASHBOARD_SOURCES_FOR_PROVIDER)
    com.disney.wdpro.park.dashboard.k P(@Named(DASHBOARD_SOURCE) Set<CardSource> set, @Named(DASHBOARD_CACHE) com.disney.wdpro.park.dashboard.h hVar, ProxyFactory proxyFactory) {
        HandlerThread handlerThread = new HandlerThread(DASHBOARD_SOURCES_FOR_PROVIDER);
        handlerThread.start();
        return new com.disney.wdpro.park.dashboard.x0(new Handler(handlerThread.getLooper()), new ArrayList(set), hVar, (com.disney.wdpro.park.dashboard.f) proxyFactory.createProxy(new com.disney.wdpro.park.dashboard.g()));
    }

    @Singleton
    com.disney.wdpro.facilityui.manager.n P0(ProxyFactory proxyFactory, com.disney.wdpro.facilityui.manager.e0 e0Var) {
        return (com.disney.wdpro.facilityui.manager.n) proxyFactory.createProxy(e0Var);
    }

    @Singleton
    @Named(DASHBOARD_SOURCES_FOR_VIEW_MODEL)
    com.disney.wdpro.park.dashboard.k Q(@Named(DASHBOARD_SOURCE) Set<CardSource> set, @Named(DASHBOARD_CACHE) com.disney.wdpro.park.dashboard.h hVar, ProxyFactory proxyFactory) {
        HandlerThread handlerThread = new HandlerThread(DASHBOARD_SOURCES_FOR_VIEW_MODEL);
        handlerThread.start();
        return new com.disney.wdpro.park.dashboard.x0(new Handler(handlerThread.getLooper()), new ArrayList(set), hVar, (com.disney.wdpro.park.dashboard.f) proxyFactory.createProxy(new com.disney.wdpro.park.dashboard.g()));
    }

    @Singleton
    com.disney.wdpro.commons.i18n.a Q0(Context context) {
        return new com.disney.wdpro.commons.i18n.a(hm.c.b(context), context.getString(a7.environment_region));
    }

    @Named("view_models")
    androidx.lifecycle.r1 R(@Named(DASHBOARD_PROVIDER) com.disney.wdpro.park.dashboard.i iVar, com.disney.wdpro.analytics.k kVar, com.disney.wdpro.httpclient.authentication.f fVar, com.disney.wdpro.dash.couchbase.t tVar, com.disney.wdpro.park.tutorial.p pVar, com.disney.wdpro.dash.couchbase.d dVar, com.disney.wdpro.park.braze.c cVar, com.disney.wdpro.park.analytics.f fVar2, Provider<com.disney.wdpro.park.dashboard.sources.i> provider, @Named("ioDispatcher") kotlinx.coroutines.l0 l0Var, com.disney.wdpro.dash.userEvent.h hVar, com.disney.wdpro.support.video.a0 a0Var, @Named(DASHBOARD_SOURCES_FOR_VIEW_MODEL) com.disney.wdpro.park.dashboard.k kVar2, Optional<com.disney.wdpro.dash.dash_secure.k> optional) {
        return new com.disney.wdpro.park.dashboard.r(iVar, kVar, fVar, tVar, pVar, dVar, cVar, fVar2, (com.disney.wdpro.park.dashboard.sources.i) provider.get(), l0Var, hVar, a0Var, kVar2, optional);
    }

    @Singleton
    LocationManager R0(Context context) {
        return (LocationManager) context.getSystemService("location");
    }

    @Singleton
    com.disney.wdpro.httpclient.h S() {
        return new com.disney.wdpro.httpclient.h.a(new com.disney.wdpro.httpclient.i());
    }

    @Singleton
    PowerManager S0(Context context) {
        return (PowerManager) context.getSystemService("power");
    }

    @Singleton
    public com.disney.wdpro.commons.deeplink.f T(Context context, @Named(DEFAULT_DEEP_LINK_NAVIGATION_PROVIDER) com.disney.wdpro.commons.deeplink.a0 a0Var, Set<com.disney.wdpro.commons.deeplink.a0> set) {
        ArrayList arrayListI = com.google.common.collect.n1.i();
        arrayListI.add(a0Var);
        arrayListI.addAll(set);
        return new com.disney.wdpro.commons.deeplink.f(new com.disney.wdpro.commons.deeplink.h0(arrayListI));
    }

    @Singleton
    com.disney.wdpro.facilityui.datasources.z T0(com.disney.wdpro.park.map.i iVar) {
        return iVar;
    }

    @Singleton
    @Named(DEEP_LINK_FINDER_NAVIGATION_FUNCTION)
    Function1<Uri, IntentNavigationEntry> U(final Context context) {
        return new Function1() { // from class: com.disney.wdpro.park.y0
            public final Object invoke(Object obj) {
                return n1.k(context, (Uri) obj);
            }
        };
    }

    @Singleton
    protected RemoteConfigProvider U0(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar, com.disney.wdpro.park.settings.u uVar, com.disney.wdpro.commons.utils.a aVar, yn.i iVar) {
        return new com.disney.wdpro.park.settings.m(wVar, uVar, aVar, iVar);
    }

    @Singleton
    public fm.a V(ProxyFactory proxyFactory, fm.b bVar) {
        return (fm.a) proxyFactory.createProxy(bVar);
    }

    @Singleton
    protected RemoteConfiguration V0(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar, RemoteConfigProvider remoteConfigProvider, Vendomatic vendomatic, com.disney.wdpro.park.settings.u uVar, com.disney.wdpro.park.feature_flags.a aVar) {
        DebugRemoteConfiguration debugRemoteConfiguration = new DebugRemoteConfiguration(new com.disney.wdpro.park.feature_flags.e(new VendomaticRemoteConfigurationImpl(vendomatic, new com.disney.wdpro.dash.c(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.CONFIGURATIONS)), remoteConfigProvider), aVar, uVar.getSwitchRemoteConfigurationPriorityLaunchDarklyFirst()));
        List<DebugRemoteConfig> debugRemoteConfigurations = uVar.getDebugRemoteConfigurations();
        if (debugRemoteConfigurations != null && !debugRemoteConfigurations.isEmpty()) {
            HashMap map = new HashMap();
            for (DebugRemoteConfig debugRemoteConfig : debugRemoteConfigurations) {
                map.put(debugRemoteConfig.getKey(), debugRemoteConfig.getValue());
            }
            debugRemoteConfiguration.setDebugConfigs(map);
        }
        debugRemoteConfiguration.enableDebugConfigs(uVar.getDebugRemoteConfigurationsEnabled());
        return debugRemoteConfiguration;
    }

    @Singleton
    q0 W(Set<androidx.work.w0> set) {
        return new q0(set);
    }

    @Singleton
    com.disney.wdpro.park.contentsquare.k W0(com.disney.wdpro.park.contentsquare.i iVar) {
        return iVar;
    }

    @Named("ClientCardSourceMap")
    public com.disney.wdpro.park.dashboard.module.onboarding.c X(com.disney.wdpro.park.dashboard.module.onboarding.client.c cVar) {
        return new com.disney.wdpro.park.dashboard.module.onboarding.c(cVar);
    }

    @Singleton
    protected yn.h Y(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar, com.disney.wdpro.analytics.o oVar) {
        return new com.disney.wdpro.dash.dao.r(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.ACTIONSHEET), oVar);
    }

    @Singleton
    protected yn.i Z(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar) {
        return new com.disney.wdpro.dash.dao.t(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.EXPERIENCE));
    }

    @Singleton
    yn.j a0(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar) {
        return new com.disney.wdpro.dash.dao.u(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.EXTENDED_CATEGORIES));
    }

    @Singleton
    protected yn.l b0(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar) {
        return new com.disney.wdpro.dash.dao.w(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.FACILITIES), wVar.F(com.disney.wdpro.dash.couchbase.i.a.CATEGORY_FILTERS));
    }

    @Singleton
    protected yn.m c0(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar) {
        return new com.disney.wdpro.dash.dao.x(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.FACILITY_STATUS));
    }

    @Singleton
    protected yn.o d0(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar, yn.l lVar, com.disney.wdpro.commons.utils.a aVar, Context context) {
        return new com.disney.wdpro.dash.dao.y(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.FEATURED_HAPPENINGS), lVar, aVar, context);
    }

    @Singleton
    com.disney.wdpro.park.settings.n e0(final com.disney.wdpro.park.settings.a0 a0Var, final Optional<com.disney.wdpro.park.settings.y> optional) {
        return new com.disney.wdpro.park.settings.n() { // from class: com.disney.wdpro.park.x0
            @Override // com.disney.wdpro.park.settings.n
            public final Fragment a() {
                return n1.d(a0Var, optional);
            }
        };
    }

    @Named("more_adapters")
    public com.disney.wdpro.commons.adapter.c<?, ?> f0() {
        return new com.disney.wdpro.park.morescreen.adapters.delegates.d();
    }

    @Singleton
    protected yn.p g0(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar) {
        return new com.disney.wdpro.dash.dao.a0(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.EXPERIENCE));
    }

    @Singleton
    yn.q h0(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar) {
        return new com.disney.wdpro.dash.dao.b0(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.FORECASTED_WAIT_TIME));
    }

    com.disney.wdpro.support.util.gradient.b i0() {
        return new com.disney.wdpro.support.util.gradient.b();
    }

    @Singleton
    protected yn.x j0(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar) {
        return new com.disney.wdpro.dash.dao.e0(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.DASHBOARD));
    }

    @Named("view_models")
    androidx.lifecycle.r1 k0(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar) {
        return new com.disney.wdpro.park.fragments.f(wVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.EXPERIENCE));
    }

    @Singleton
    com.disney.wdpro.park.settings.o l0(final com.disney.wdpro.park.settings.a0 a0Var, final Optional<com.disney.wdpro.park.settings.z> optional) {
        return new com.disney.wdpro.park.settings.o() { // from class: com.disney.wdpro.park.b1
            @Override // com.disney.wdpro.park.settings.o
            public final Fragment a() {
                return n1.j(a0Var, optional);
            }
        };
    }

    @Singleton
    com.disney.wdpro.httpclient.l.b m0(final com.disney.wdpro.park.settings.u uVar, final com.disney.wdpro.commons.i18n.a aVar, final z30.d dVar, final com.disney.wdpro.commons.n nVar, final Context context, final com.disney.wdpro.httpclient.e eVar, @Named(APP_SPECIFIC_INTERCEPTORS) final List<com.disney.wdpro.httpclient.w> list, final com.disney.wdpro.analytics.o oVar) {
        if (!nVar.j()) {
            com.disney.wdpro.httpclient.l.k(com.disney.wdpro.httpclient.l.c.FULL);
        }
        return new com.disney.wdpro.httpclient.l.b() { // from class: com.disney.wdpro.park.t0
            public final List a() {
                return n1.f(aVar, dVar, eVar, context, oVar, uVar, nVar, list);
            }
        };
    }

    @Singleton
    InvocationCallableFactory o0(StickyEventBus stickyEventBus, InvocationCache invocationCache) {
        return new InvocationCallableFactory(invocationCache, new a(stickyEventBus));
    }

    @Named("more_adapters")
    public com.disney.wdpro.commons.adapter.c<?, ?> p0() {
        return new com.disney.wdpro.park.morescreen.adapters.delegates.a();
    }

    @Singleton
    com.disney.wdpro.commons.monitor.l q0(com.disney.wdpro.park.settings.u uVar, com.disney.wdpro.commons.monitor.i iVar, FakeLocationManager fakeLocationManager) {
        String locationMock = uVar.getLocationMock();
        if (locationMock == null) {
            return iVar;
        }
        fakeLocationManager.h(locationMock);
        return fakeLocationManager;
    }

    @Named("ClientCardSourceMap")
    public com.disney.wdpro.park.dashboard.module.onboarding.c r0(com.disney.wdpro.park.dashboard.module.onboarding.client.e eVar) {
        return new com.disney.wdpro.park.dashboard.module.onboarding.c(eVar);
    }

    @Singleton
    protected yn.z s0(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar, com.disney.wdpro.commons.x xVar, yn.l lVar) {
        return new com.disney.wdpro.dash.dao.g0(wVar, xVar, wVar.F(com.disney.wdpro.dash.couchbase.i.a.CALENDAR), lVar);
    }

    @Singleton
    com.disney.wdpro.park.monitor.j t0() {
        return new com.disney.wdpro.park.monitor.j();
    }

    @Named("ClientCardSourceMap")
    public com.disney.wdpro.park.dashboard.module.onboarding.c u0(com.disney.wdpro.park.dashboard.module.onboarding.client.g gVar) {
        return new com.disney.wdpro.park.dashboard.module.onboarding.c(gVar);
    }

    @Singleton
    com.disney.wdpro.park.dashboard.module.onboarding.l v0(Context context, com.disney.wdpro.dash.dao.j0 j0Var, com.disney.wdpro.park.dashboard.module.onboarding.i iVar, com.disney.wdpro.commons.utils.a aVar) {
        return new com.disney.wdpro.park.dashboard.module.onboarding.l(context, j0Var, iVar, aVar);
    }

    @Singleton
    public com.disney.wdpro.commons.deeplink.a0 w0(final Context context, @Named(DEEP_LINK_FINDER_NAVIGATION_FUNCTION) Function1<Uri, IntentNavigationEntry> function1, final com.disney.wdpro.facilityui.manager.k kVar, final sk0.a<yn.l> aVar, final com.disney.wdpro.analytics.o oVar, final com.disney.wdpro.commons.utils.a aVar2, final LiveConfigurations liveConfigurations, final com.disney.wdpro.facilityui.fragments.finder.d dVar, com.disney.wdpro.commons.settings.f fVar, final yn.i iVar, final com.disney.wdpro.facilityui.fragments.finder.c cVar, com.disney.wdpro.commons.n nVar) {
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        bVar.register(com.disney.wdpro.commons.deeplink.q.HOME.getLink(), function1);
        bVar.register(com.disney.wdpro.commons.deeplink.q.SEARCH.getLink(), function1);
        bVar.register(com.disney.wdpro.commons.deeplink.h.DASHBOARD.getLink(), function1);
        bVar.register(com.disney.wdpro.commons.deeplink.x.MORE_SCREEN.getLink(), function1);
        bVar.register(com.disney.wdpro.commons.deeplink.q.HELP.getLink(), new IntentNavigationEntry.b(AboutActivity.createIntent(context)).m());
        bVar.register(com.disney.wdpro.commons.deeplink.q.PRIVACY.getLink(), new IntentNavigationEntry.b(PrivacyAndLegalFoundationActivity.createIntent(context)).m());
        bVar.register("web_link", new Function1() { // from class: com.disney.wdpro.park.d1
            public final Object invoke(Object obj) {
                return n1.c(iVar, context, oVar, (Uri) obj);
            }
        });
        if (!nVar.j()) {
            bVar.register("debugmenu", new Function1() { // from class: com.disney.wdpro.park.g1
                public final Object invoke(Object obj) {
                    return new IntentNavigationEntry.b(new Intent(context, (Class<?>) SettingsActivity.class)).m();
                }
            });
        }
        bVar.register(com.disney.wdpro.commons.deeplink.q.DETAIL.getLink(), new Function1() { // from class: com.disney.wdpro.park.h1
            public final Object invoke(Object obj) {
                return n1.i(aVar, dVar, context, kVar, (Uri) obj);
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.q.FIND_ON_MAP.getLink(), new Function1() { // from class: com.disney.wdpro.park.i1
            public final Object invoke(Object obj) {
                return n1.l(aVar, cVar, context, kVar, (Uri) obj);
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.q.CALL_TO_BOOK.getLink(), new Function1() { // from class: com.disney.wdpro.park.j1
            public final Object invoke(Object obj) {
                return n1.n(aVar, context, oVar, (Uri) obj);
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.p0.FULLSCREEN.getLink(), new Function1() { // from class: com.disney.wdpro.park.k1
            public final Object invoke(Object obj) {
                return ParkLibVideoPlayerActivity.t2(context, oVar, (Uri) obj, iVar);
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.q.FINDER.getLink(), function1);
        bVar.register(com.disney.wdpro.commons.deeplink.q.CHECK_LIST.getLink(), new Function1() { // from class: com.disney.wdpro.park.l1
            public final Object invoke(Object obj) {
                return n1.s(context, (Uri) obj);
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.u.HYBRID_PAGE.getLink(), new Function1() { // from class: com.disney.wdpro.park.u0
            public final Object invoke(Object obj) {
                return n1.o(oVar, context, (Uri) obj);
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.t.HUB.getLink(), new Function1() { // from class: com.disney.wdpro.park.v0
            public final Object invoke(Object obj) {
                Uri uri = (Uri) obj;
                return new IntentNavigationEntry.b(HubCampaignActivity.INSTANCE.a(context, uri.getQueryParameter("id"), uri.getQueryParameter(HubCampaignActivity.TAB_ID))).m();
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.q.LINK_TO_ACCOUNT.getLink(), new Function1() { // from class: com.disney.wdpro.park.w0
            public final Object invoke(Object obj) {
                return n1.a(context, aVar2, liveConfigurations, (Uri) obj);
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.g0.MOBILE_DEVICE_NOTIFICATIONS.getLink(), y(context));
        bVar.register(com.disney.wdpro.commons.deeplink.q.MOBILE_DEVICE_NOTIFICATIONS.getLink(), y(context));
        bVar.register(com.disney.wdpro.commons.deeplink.g0.AVATAR_SELECTION.getLink(), new Function1() { // from class: com.disney.wdpro.park.e1
            public final Object invoke(Object obj) {
                return new IntentNavigationEntry.b(ProfileFoundationActivity.createDefaultIntent(context, new FragmentNavigationEntry.b(AvatarSelectorFragment.newInstance()).withLoginCheck().k(), true)).withLoginCheck().m();
            }
        });
        bVar.register(com.disney.wdpro.commons.deeplink.r0.AUDIO_TOURS.getLink(), new IntentNavigationEntry.b(CuratedMapActivity.X(context, "", "AudioToursMap")).m());
        bVar.register(com.disney.wdpro.commons.deeplink.r0.RECOMMENDER.getLink(), new IntentNavigationEntry.b(CuratedMapActivity.X(context, "", "RecommenderMap")).m());
        bVar.register(com.disney.wdpro.commons.deeplink.r0.EXTENDED_CATEGORIES.getLink(), new Function1() { // from class: com.disney.wdpro.park.f1
            public final Object invoke(Object obj) {
                return new IntentNavigationEntry.b(CuratedMapActivity.X(context, ((Uri) obj).getQueryParameter("id"), "CuratedMap")).m();
            }
        });
        return bVar;
    }

    com.disney.wdpro.park.splash.d x(com.disney.wdpro.dash.couchbase.h hVar, String str, int i, Context context, Resources resources, MediaMetadataRetriever mediaMetadataRetriever, JsonParser jsonParser, FileReader fileReader) {
        if (hVar.a(str, com.disney.wdpro.dash.couchbase.h.MP4_EXTENSION)) {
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
        if (hVar.a(str, com.disney.wdpro.dash.couchbase.h.JSON_EXTENSION)) {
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
    public com.disney.wdpro.commons.deeplink.v x0() {
        return new com.disney.wdpro.park.deeplink.d0();
    }

    @Singleton
    gl.d y0(Context context, com.disney.wdpro.analytics.o oVar) {
        return new gl.d(gl.d.Companion.a());
    }

    public com.disney.wdpro.park.data.repositories.a z(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar, com.disney.wdpro.analytics.o oVar, @Named("ioDispatcher") kotlinx.coroutines.l0 l0Var) {
        return new com.disney.wdpro.park.data.repositories.b(wVar, oVar, l0Var);
    }

    @Singleton
    protected ProxyFactory z0(InvocationCallableFactory invocationCallableFactory) {
        return new ProxyFactory(invocationCallableFactory, new UIThreadEnforcer());
    }
}
