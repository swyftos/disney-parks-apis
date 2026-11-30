package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import androidx.fragment.app.Fragment;
import com.couchbase.lite.CBLError;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.android.mdx.contentprovider.model.constants.MDXFacilityType;
import com.disney.wdpro.android.mdx.models.facetcategory.AccessibilityCategoryItem;
import com.disney.wdpro.android.mdx.models.facetcategory.AgeCategory;
import com.disney.wdpro.android.mdx.models.facetcategory.CuisineCategory;
import com.disney.wdpro.android.mdx.models.facetcategory.DiningExperienceCategory;
import com.disney.wdpro.android.mdx.models.facetcategory.FacetCategoryItem;
import com.disney.wdpro.android.mdx.models.facetcategory.GenieCategory;
import com.disney.wdpro.android.mdx.models.facetcategory.HeightCategory;
import com.disney.wdpro.android.mdx.models.facetcategory.MealCategory;
import com.disney.wdpro.android.mdx.models.facetcategory.MerchandiseCategory;
import com.disney.wdpro.android.mdx.models.facetcategory.NonBookableCategory;
import com.disney.wdpro.android.mdx.models.facetcategory.PhotopassCategory;
import com.disney.wdpro.android.mdx.models.facetcategory.PhysicalConsiderationsCategoryItem;
import com.disney.wdpro.android.mdx.models.facetcategory.PlayAppCategory;
import com.disney.wdpro.android.mdx.models.facetcategory.ResortCategory;
import com.disney.wdpro.android.mdx.models.finder.MapConfigurationProvider;
import com.disney.wdpro.android.mdx.models.finder.finderfilter.EntertainmentVenue;
import com.disney.wdpro.android.mdx.models.finder.finderfilter.Land;
import com.disney.wdpro.android.mdx.models.finder.finderfilter.Resort;
import com.disney.wdpro.android.mdx.models.finder.finderfilter.ThemePark;
import com.disney.wdpro.android.mdx.models.finder.finderfilter.WaterPark;
import com.disney.wdpro.android.mdx.models.park_hours.ParkHourEntry;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivity;
import com.disney.wdpro.facility.model.DeepLinkDetail;
import com.disney.wdpro.facility.model.DeepLinks;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.flutter.park.fragments.FeatureMenuFragment;
import com.disney.wdpro.flutter.park.fragments.HomeScreenFlutterFragment;
import com.disney.wdpro.hawkeye.ui.link.scan.HawkeyeScanTabFragment;
import com.disney.wdpro.ma.das.api.DasApi;
import com.disney.wdpro.ma.das.api.DasApiImpl;
import com.disney.wdpro.ma.das.api.mock.MockDasApi;
import com.disney.wdpro.ma.das.api.mock.MockDasConfig;
import com.disney.wdpro.ma.das.api.model.DasError;
import com.disney.wdpro.ma.das.api.model.DasLocalizedErrorBody;
import com.disney.wdpro.ma.das.api.model.asset.DasContentError;
import com.disney.wdpro.ma.orion.ui.deeplink.TripsTabDeepLinkNavigationFactory;
import com.disney.wdpro.ma.orion.ui.pam.fragments.OrionMapNavigator;
import com.disney.wdpro.ma.orion.ui.pam.fragments.OrionTripsTabFragment;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpCouchbaseChannel;
import com.disney.wdpro.opp.dine.common.data.config.CBMobileOrderConfigDAO;
import com.disney.wdpro.opp.dine.common.data.config.MobileOrderConfigurationRepository;
import com.disney.wdpro.park.activities.FinderActivity;
import com.disney.wdpro.park.activities.ParkLibVideoPlayerActivity;
import com.disney.wdpro.sag.data.datasource.database.CBScanAndGoDAO;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoRepository;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueLifeCycle;
import com.disney.wdpro.virtualqueue.couchbase.VirtualQueueRepository;
import com.disney.wdpro.virtualqueue.couchbase.dao.CBVirtualQueueDAO;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes32.dex */
public class k3 {
    public static final String CATEGORY_TYPES = "CategoryTypes";
    private static final String GET_DIRECTION = "Pin_GetDirections";
    private static final String JOIN_WALK_UP = "Pin_JoinWalkUpList";
    private static final String LISTEN_NOW = "Pin_ListenNow";
    public static final String WDW_THEMEABLE_HEADER_MBOX = "WDW_Themeable_Header_Mbox";
    private String affiliations = C4Constants.LogDomain.DEFAULT;

    class a implements gp.z {
        a() {
        }

        public boolean a(gp.a0 a0Var) {
            return ParkHourEntry.DISNEY_SPRINGS.equals(a0Var);
        }

        public List<gp.b0> b() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(ThemePark.MAGIC_KINGDOM);
            arrayList.add(ThemePark.EPCOT);
            arrayList.add(ThemePark.HOLLYWOOD_STUDIO);
            arrayList.add(ThemePark.ANIMAL_KINGDOM);
            arrayList.add(WaterPark.TYPHOON_LAGOON);
            arrayList.add(WaterPark.BLIZZARD_BEACH);
            arrayList.add(EntertainmentVenue.DISNEY_SPRINGS);
            return arrayList;
        }
    }

    class b implements com.disney.wdpro.park.linking.z {
        b() {
        }

        public Fragment a(Map<String, String> map) {
            return HawkeyeScanTabFragment.E0(map != null ? map.get("vid") : null);
        }

        public y80.c getType() {
            return y80.c.SCAN_VIEW;
        }
    }

    class c implements com.disney.wdpro.park.settings.z {
        final /* synthetic */ FlutterParkEngineManager val$flutterEngineManager;

        c(FlutterParkEngineManager flutterParkEngineManager) {
            this.val$flutterEngineManager = flutterParkEngineManager;
        }

        public Fragment a() {
            return FeatureMenuFragment.Companion.newInstance(this.val$flutterEngineManager);
        }
    }

    class d implements com.disney.wdpro.park.settings.c0 {
        final /* synthetic */ FlutterParkEngineManager val$flutterEngineManager;
        final /* synthetic */ OrionMapNavigator val$orionMapNavigator;

        d(FlutterParkEngineManager flutterParkEngineManager, OrionMapNavigator orionMapNavigator) {
            this.val$flutterEngineManager = flutterParkEngineManager;
            this.val$orionMapNavigator = orionMapNavigator;
        }

        public Fragment a() {
            return OrionTripsTabFragment.Companion.newInstance(this.val$flutterEngineManager, this.val$orionMapNavigator);
        }

        public void b(Fragment fragment, String str) {
            if (fragment instanceof OrionTripsTabFragment) {
                ((OrionTripsTabFragment) fragment).handleTripsDeepLink(str);
            }
        }
    }

    class e implements com.disney.wdpro.park.settings.a0 {
        final /* synthetic */ FlutterParkEngineManager val$flutterEngineManager;

        e(FlutterParkEngineManager flutterParkEngineManager) {
            this.val$flutterEngineManager = flutterParkEngineManager;
        }

        public Fragment a() {
            return HomeScreenFlutterFragment.Companion.newInstance(this.val$flutterEngineManager);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class f implements com.disney.wdpro.facilityui.fragments.y0 {
        private com.disney.wdpro.analytics.k analyticsHelper;
        private Context context;
        private com.disney.wdpro.analytics.o crashHelper;
        private final oo.j experienceRepository;
        private com.disney.wdpro.commons.utils.l glueTextUtil;
        private LiveConfigurations liveConfigurations;
        private com.disney.wdpro.facilityui.fragments.t3 mobileOrderpinBubbleCtaProvider;
        private com.disney.wdpro.park.helpers.p segmentationHelper;
        private com.disney.wdpro.wayfindingui.ui.ctas.b wayfindingNavigationEntries;

        f(Context context, com.disney.wdpro.wayfindingui.ui.ctas.b bVar, com.disney.wdpro.facilityui.fragments.t3 t3Var, LiveConfigurations liveConfigurations, com.disney.wdpro.analytics.k kVar, oo.j jVar, com.disney.wdpro.commons.utils.l lVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.park.helpers.p pVar) {
            this.context = context;
            this.wayfindingNavigationEntries = bVar;
            this.mobileOrderpinBubbleCtaProvider = t3Var;
            this.liveConfigurations = liveConfigurations;
            this.analyticsHelper = kVar;
            this.experienceRepository = jVar;
            this.glueTextUtil = lVar;
            this.crashHelper = oVar;
            this.segmentationHelper = pVar;
        }

        private com.disney.wdpro.facilityui.fragments.r3 i(gp.v vVar, Map<String, String> map) {
            com.disney.wdpro.facilityui.fragments.r3.a aVar = new com.disney.wdpro.facilityui.fragments.r3.a();
            Long l = vVar.l();
            if (l != null) {
                aVar.d(this.context.getDrawable(vk.e.ic_walking_blue));
                aVar.e(String.format(this.context.getResources().getQuantityString(vk.j.n_mins, l.intValue()), l));
            } else {
                aVar.e(com.disney.wdpro.commons.utils.m.a(this.context.getString(vk.k.get_directions)));
            }
            aVar.g(com.disney.wdpro.facilityui.fragments.s3.GET_DIRECTION);
            aVar.f(f().a().a(vVar.getId(), this.context, (gp.q) null, false));
            aVar.b(map);
            return aVar.a();
        }

        private com.disney.wdpro.facilityui.fragments.r3 j(gp.v vVar, Map<String, String> map) {
            DeepLinkDetail audioExperience;
            DeepLinks deepLinksA = vVar.a();
            if (deepLinksA == null || (audioExperience = deepLinksA.getAudioExperience()) == null) {
                return null;
            }
            String href = audioExperience.getHref();
            if (!(true ^ href.isEmpty()) || !(href != null)) {
                return null;
            }
            Uri uri = Uri.parse(href);
            ParkLibVideoPlayerActivity.z3(this.context, this.crashHelper, uri, this.experienceRepository);
            com.disney.wdpro.facilityui.fragments.r3.a aVar = new com.disney.wdpro.facilityui.fragments.r3.a();
            aVar.e(this.glueTextUtil.c(this.context.getResources().getString(vk.k.cb_finder_listen_now))).f(ParkLibVideoPlayerActivity.z3(this.context, this.crashHelper, uri, this.experienceRepository));
            aVar.b(map);
            return aVar.a();
        }

        private com.disney.wdpro.facilityui.fragments.r3 k(gp.x xVar, com.disney.wdpro.facilityui.event.i iVar, Map<String, String> map) {
            String strL = l(xVar, iVar);
            if (!TextUtils.isEmpty(strL)) {
                map.put("search.window", strL);
            }
            return new com.disney.wdpro.facilityui.fragments.r3.a().e(this.liveConfigurations.getFinderStringByKey(new ExperienceInfo.Strings.KeyBuilder().getFinderDetailWalkUpCta())).f(WalkUpListActivity.Companion.newNavigationEntry(this.context, xVar.getId(), (Integer) null, WalkUpListActivity.WaitTimeEntryPoint.FINDER_MAP)).b(map).a();
        }

        private String l(gp.x xVar, com.disney.wdpro.facilityui.event.i iVar) {
            if (iVar != null) {
                return iVar.k(xVar);
            }
            return null;
        }

        private boolean m(gp.x xVar) {
            String string = this.context.getString(DiningExperienceCategory.WALK_UP.getValueResourceId());
            if (com.disney.wdpro.commons.utils.d.a(xVar.getFacets())) {
                return false;
            }
            Iterator it = xVar.getFacets().iterator();
            while (it.hasNext()) {
                if (string.equals(((FacilityFacet) it.next()).getFacetId())) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(List list) {
            k3.this.affiliations = String.join(this.context.getString(vk.k.segmentation_delimiter), list);
        }

        public boolean a() {
            return false;
        }

        public com.disney.wdpro.facilityui.fragments.r3 b(gp.x xVar, boolean z, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.fragments.s3 s3Var) {
            HashMap map = new HashMap();
            if (s3Var != com.disney.wdpro.facilityui.fragments.s3.GET_DIRECTION) {
                return null;
            }
            map.put("action", k3.GET_DIRECTION);
            if (f().b() && (xVar instanceof gp.v)) {
                return i((gp.v) xVar, map);
            }
            return null;
        }

        public com.disney.wdpro.facilityui.fragments.r3 c(gp.x xVar, boolean z, com.disney.wdpro.facilityui.event.i iVar) {
            HashMap map = new HashMap();
            this.segmentationHelper.c().thenAccept(new Consumer() { // from class: com.disney.wdpro.android.mdx.application.di.l3
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.a.n((List) obj);
                }
            });
            Facility.FacilityDataType facilityDataType = Facility.FacilityDataType.DINING;
            if (facilityDataType.equals(xVar.getFacilityType().getDatabaseType()) && m(xVar)) {
                map.put("action", k3.JOIN_WALK_UP);
                map.put("affiliation", k3.this.affiliations);
                return k(xVar, iVar, map);
            }
            if (Facility.FacilityDataType.SHOPPING.equals(xVar.getFacilityType().getDatabaseType())) {
                map.put("action", k3.GET_DIRECTION);
                return i((gp.v) xVar, map);
            }
            if ((facilityDataType.equals(xVar.getFacilityType().getDatabaseType()) && !z) || (MDXFacilityType.DINING_MOBILE_ORDER.equals(xVar.getFacilityType()) && z)) {
                return this.mobileOrderpinBubbleCtaProvider.getPinBubbleCTAConfig(this.context, xVar);
            }
            if (Facility.FacilityDataType.AUDIO_TOUR.equals(xVar.getFacilityType().getDatabaseType())) {
                map.put("action", k3.LISTEN_NOW);
                return j((gp.v) xVar, map);
            }
            if (!f().b() || !(xVar instanceof gp.v)) {
                return null;
            }
            map.put("action", k3.GET_DIRECTION);
            return i((gp.v) xVar, map);
        }

        public com.disney.wdpro.facilityui.manager.n0 d() {
            com.disney.wdpro.facilityui.manager.n0.a aVar = new com.disney.wdpro.facilityui.manager.n0.a();
            ThemePark themePark = ThemePark.MAGIC_KINGDOM;
            Integer numValueOf = Integer.valueOf(themePark.getApiNameResourceId());
            ThemePark themePark2 = ThemePark.ANIMAL_KINGDOM;
            Integer numValueOf2 = Integer.valueOf(themePark2.getApiNameResourceId());
            ThemePark themePark3 = ThemePark.EPCOT;
            Integer numValueOf3 = Integer.valueOf(themePark3.getApiNameResourceId());
            ThemePark themePark4 = ThemePark.HOLLYWOOD_STUDIO;
            Integer numValueOf4 = Integer.valueOf(themePark4.getApiNameResourceId());
            EntertainmentVenue entertainmentVenue = EntertainmentVenue.DISNEY_SPRINGS;
            com.disney.wdpro.facilityui.manager.n0.a aVarS = aVar.t(Arrays.asList(numValueOf, numValueOf2, numValueOf3, numValueOf4, Integer.valueOf(entertainmentVenue.getApiNameResourceId()))).s(Arrays.asList(themePark.getFacilityId(), themePark3.getFacilityId(), themePark4.getFacilityId(), themePark2.getFacilityId(), WaterPark.TYPHOON_LAGOON.getFacilityId(), WaterPark.BLIZZARD_BEACH.getFacilityId(), EntertainmentVenue.BOARDWALK.getFacilityId(), EntertainmentVenue.ESPN_SPORTS_COMPLEX.getFacilityId(), entertainmentVenue.getFacilityId(), Land.STAR_WARS.getFacilityId()));
            final FragmentNavigationEntry.b bVarM = new FragmentNavigationEntry.b(new com.disney.wdpro.park.fragments.f2()).m();
            Objects.requireNonNull(bVarM);
            com.disney.wdpro.facilityui.manager.n0.a aVarN = aVarS.p(new ip.a() { // from class: com.disney.wdpro.android.mdx.application.di.m3
                public final FragmentNavigationEntry a() {
                    return bVarM.k();
                }
            }).o(com.google.common.collect.q1.l(new gp.a0[]{ParkHourEntry.MAGIC_KINGDOM, ParkHourEntry.EPCOT, ParkHourEntry.HOLLYWOOD_STUDIOS, ParkHourEntry.ANIMAL_KINGDOM})).m(true).v().r().n(k3.this.f(this.context, vk.k.blockout_assistance_message), k3.this.f(this.context, vk.k.about_blockout_assistance_message), this.context.getString(vk.k.blockout_phone_number));
            aVarN.q(gp.i.d(this.experienceRepository.b()));
            if (this.experienceRepository.a() != null) {
                aVarN.u(this.experienceRepository.a());
            }
            return aVarN.l();
        }

        public com.disney.wdpro.support.permissions.r e(Context context) {
            return super.e(context);
        }

        public com.disney.wdpro.facilityui.fragments.u3 f() {
            return new com.disney.wdpro.facilityui.fragments.u3.a().e(this.wayfindingNavigationEntries).d(true).c();
        }
    }

    public static /* synthetic */ IntentNavigationEntry a(Context context, Uri uri) {
        Intent intentCreateIntent = FinderActivity.createIntent(context);
        intentCreateIntent.putExtra("TRIPS_DEEPLINK_URI", uri.toString());
        return new IntentNavigationEntry.b(intentCreateIntent).w(com.disney.wdpro.aligator.d.FOUNDATION).o().q().m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CharSequence f(Context context, int i) {
        String string = context.getString(vk.k.blockout_phone_number);
        String string2 = context.getString(vk.k.blockout_phone_number_letters);
        String str = String.format(com.disney.wdpro.commons.utils.m.e(context.getString(i), new Object[0]), string2, string);
        int iIndexOf = str.indexOf(string2);
        int iIndexOf2 = str.indexOf(string);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (iIndexOf == -1 || iIndexOf2 == -1) {
            return str;
        }
        spannableStringBuilder.setSpan(new ForegroundColorSpan(androidx.core.content.a.getColor(context, vk.c.disney_blue)), iIndexOf, string2.length() + iIndexOf, 0);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(androidx.core.content.a.getColor(context, vk.c.disney_blue)), iIndexOf2, string.length() + iIndexOf2, 0);
        return spannableStringBuilder;
    }

    @Singleton
    protected oo.c A(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar) {
        return new com.disney.wdpro.dash.dao.w(wVar, com.disney.wdpro.android.mdx.application.settings.d.FACILITIES, com.disney.wdpro.android.mdx.application.settings.d.CATEGORY_FILTERS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Singleton
    wo.b B(com.disney.wdpro.park.cta.c cVar) {
        return new wo.a(new wo.b[]{cVar});
    }

    @Singleton
    @Named("CTACompositeSecondRow")
    wo.b C() {
        return new wo.a(new wo.b[0]);
    }

    @Singleton
    protected com.disney.wdpro.dash.dash_secure.e D(com.disney.wdpro.park.settings.b0 b0Var) {
        ArrayList arrayList = new ArrayList(com.google.common.collect.q1.l(new com.disney.wdpro.android.mdx.application.settings.d[]{com.disney.wdpro.android.mdx.application.settings.d.DASH_SECURE, com.disney.wdpro.android.mdx.application.settings.d.USERDATA}));
        if (b0Var.a()) {
            arrayList.add(com.disney.wdpro.android.mdx.application.settings.d.DASH_SECURE_COMMON);
            arrayList.add(com.disney.wdpro.android.mdx.application.settings.d.TRIPS);
        }
        return new com.disney.wdpro.dash.dash_secure.e("finder-private.82610", arrayList, true);
    }

    @Singleton
    protected com.disney.wdpro.dash.couchbase.m E(Context context, com.disney.wdpro.dash.couchbase.j jVar, com.disney.wdpro.commons.i18n.a aVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.park.analytics.i iVar, Optional<Set<com.disney.wdpro.dash.couchbase.n>> optional, com.disney.wdpro.commons.settings.f fVar, Provider<com.disney.wdpro.dash.couchbase.session_sync.i> provider) {
        com.disney.wdpro.dash.couchbase.m mVar = new com.disney.wdpro.dash.couchbase.m(context, provider);
        com.disney.wdpro.android.mdx.application.settings.d dVar = com.disney.wdpro.android.mdx.application.settings.d.DASH_SECURE;
        final com.disney.wdpro.dash.couchbase.w.c cVarF = new com.disney.wdpro.dash.couchbase.w.c(context, oVar).A().B("finder.82610").I(180000).z(com.google.common.collect.q1.l(new com.disney.wdpro.dash.couchbase.i[]{com.disney.wdpro.android.mdx.application.settings.d.CHARACTERS_APPEARANCES_V2, com.disney.wdpro.android.mdx.application.settings.d.BLOCKOUT_DATES, com.disney.wdpro.android.mdx.application.settings.d.TODAY, com.disney.wdpro.android.mdx.application.settings.d.CALENDAR, com.disney.wdpro.android.mdx.application.settings.d.CLOSED_RESTAURANTS, com.disney.wdpro.android.mdx.application.settings.d.FACILITIES, com.disney.wdpro.android.mdx.application.settings.d.FEATURED_HAPPENINGS, com.disney.wdpro.android.mdx.application.settings.d.CATEGORIES, com.disney.wdpro.android.mdx.application.settings.d.CATEGORY_FILTERS, com.disney.wdpro.android.mdx.application.settings.d.CATEGORY_LIST, com.disney.wdpro.android.mdx.application.settings.d.FACILITY_STATUS, com.disney.wdpro.android.mdx.application.settings.d.VIRTUAL_QUEUE, com.disney.wdpro.android.mdx.application.settings.d.SEARCH_SUGGESTIONS, com.disney.wdpro.android.mdx.application.settings.d.MOBILE_NETWORK, com.disney.wdpro.android.mdx.application.settings.d.DASHBOARD, dVar, com.disney.wdpro.android.mdx.application.settings.d.FEATURE_MENU, com.disney.wdpro.android.mdx.application.settings.d.EXPERIENCE, com.disney.wdpro.android.mdx.application.settings.d.MERLIN, com.disney.wdpro.android.mdx.application.settings.d.FOOD_AND_BEVERAGE, com.disney.wdpro.android.mdx.application.settings.d.MY_PLANS, com.disney.wdpro.android.mdx.application.settings.d.LINK_TO_ACCOUNT_CHANNEL, com.disney.wdpro.android.mdx.application.settings.d.RESORT_UI, MmdpCouchbaseChannel.MMDP_WDW, com.disney.wdpro.android.mdx.application.settings.d.MAGIC_ACCESS, com.disney.wdpro.android.mdx.application.settings.d.PHOTOPASS, com.disney.wdpro.android.mdx.application.settings.d.COMMERCE, com.disney.wdpro.android.mdx.application.settings.d.FORECASTED_WAIT_TIME, com.disney.wdpro.android.mdx.application.settings.d.PERMISSIONS, com.disney.wdpro.android.mdx.application.settings.d.GLUETEXT, com.disney.wdpro.android.mdx.application.settings.d.HUB, com.disney.wdpro.android.mdx.application.settings.d.EXTENDED_CATEGORIES, com.disney.wdpro.android.mdx.application.settings.d.ACTIONSHEET, com.disney.wdpro.android.mdx.application.settings.d.CHECKLIST, com.disney.wdpro.android.mdx.application.settings.d.USERDATA, com.disney.wdpro.android.mdx.application.settings.d.ANALYTICS_WATCHER_SURVEY, com.disney.wdpro.android.mdx.application.settings.d.NOTIFICATION_CENTER, com.disney.wdpro.android.mdx.application.settings.d.CONFIGURATIONS, com.disney.wdpro.android.mdx.application.settings.d.CONTENT, com.disney.wdpro.android.mdx.application.settings.d.GLOBAL_NAV})).H().Q(jVar.A()).O(jVar.y()).P(jVar.z()).N(jVar.l()).G(aVar.a(), aVar.c()).J().D("wdw").F();
        Objects.requireNonNull(cVarF);
        optional.ifPresent(new Consumer() { // from class: com.disney.wdpro.android.mdx.application.di.h3
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                cVarF.C((Set) obj);
            }
        });
        com.disney.wdpro.dash.couchbase.w wVarY = cVarF.y();
        mVar.a("finder.82610", wVarY);
        com.disney.wdpro.dash.couchbase.y.Companion.a().e(wVarY);
        mVar.b("dashboard.82610", new com.disney.wdpro.dash.couchbase.w.c(context, oVar).B("dashboard.82610").H().y(), false);
        mVar.a("finder-semi-private.82610", new com.disney.wdpro.dash.couchbase.w.c(context, oVar).A().B("finder-semi-private.82610").I(180000).H().Q(jVar.x()).O(jVar.v()).P(jVar.f()).z(com.google.common.collect.q1.l(new com.disney.wdpro.dash.couchbase.i[]{com.disney.wdpro.dash.dash_secure.h.a(dVar, iVar.getAppId())})).G(aVar.a(), aVar.c()).F().y());
        mVar.h(new String[]{"finder-private.82610"});
        return mVar;
    }

    com.disney.wdpro.facilityui.fragments.detail.config.h F(vo.a.a aVar, com.disney.wdpro.facilityui.fragments.detail.config.c2 c2Var, wo.b bVar, @Named("CTACompositeSecondRow") wo.b bVar2) {
        return new com.disney.wdpro.facilityui.fragments.detail.config.h(aVar, c2Var, bVar, bVar2).d();
    }

    @Singleton
    com.disney.wdpro.facilityui.manager.k G(Context context, com.disney.wdpro.commons.utils.l lVar) {
        com.disney.wdpro.facilityui.manager.k kVar = new com.disney.wdpro.facilityui.manager.k(context, lVar, new gp.j[][]{FacetCategoryItem.values(), CuisineCategory.values(), MealCategory.values(), HeightCategory.values(), AgeCategory.values(), DiningExperienceCategory.values(), PhotopassCategory.values(), AccessibilityCategoryItem.values(), MerchandiseCategory.values(), PhysicalConsiderationsCategoryItem.values(), NonBookableCategory.values(), PlayAppCategory.values(), ResortCategory.values(), GenieCategory.values()});
        kVar.b(gp.j.a.DINING_EXP, new gp.j.a[]{gp.j.a.TABLE_SERVICE, gp.j.a.QUICK});
        return kVar;
    }

    @Named("finderDB")
    protected com.disney.wdpro.dash.couchbase.w H(com.disney.wdpro.dash.couchbase.m mVar) {
        return mVar.e("finder.82610");
    }

    @Named("finderSemiPrivateDb")
    protected com.disney.wdpro.dash.couchbase.w I(com.disney.wdpro.dash.couchbase.m mVar) {
        return mVar.e("finder-semi-private.82610");
    }

    @Singleton
    com.disney.wdpro.facilityui.maps.r J(MapConfigurationProvider mapConfigurationProvider) {
        return mapConfigurationProvider;
    }

    com.disney.wdpro.facilityui.maps.provider.a K(com.disney.wdpro.park.settings.u uVar, com.disney.wdpro.facilityui.maps.provider.google.t0 t0Var, com.disney.wdpro.facilityui.maps.provider.google.a0 a0Var) {
        return uVar.getLocationMock() == null ? t0Var : a0Var;
    }

    gp.z L() {
        return new a();
    }

    @Singleton
    oo.c0 M(Context context, com.disney.wdpro.dash.couchbase.j jVar, com.disney.wdpro.analytics.o oVar) {
        return new com.disney.wdpro.dash.dao.k0.a("wdw", new com.disney.wdpro.dash.couchbase.w.c(context, oVar).A().H().H().Q(jVar.A()).O(jVar.y()).P(jVar.z()).N(jVar.l()).M()).a();
    }

    List<gp.b0> N() {
        ArrayList arrayListL = com.google.common.collect.q1.l(ThemePark.values());
        ArrayList arrayListL2 = com.google.common.collect.q1.l(Resort.values());
        ArrayList arrayListI = com.google.common.collect.q1.i();
        arrayListI.addAll(arrayListL);
        arrayListI.addAll(arrayListL2);
        return arrayListI;
    }

    @Singleton
    protected VirtualQueueRepository O(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar) {
        return new CBVirtualQueueDAO(wVar);
    }

    @Singleton
    List<gp.w> g() {
        return com.google.common.collect.y0.u(MDXFacilityType.values());
    }

    public com.disney.wdpro.facilityui.fragments.detail.config.a h(vo.a.a aVar, wo.b bVar, @Named("CTACompositeSecondRow") wo.b bVar2) {
        return new com.disney.wdpro.facilityui.fragments.detail.config.a(aVar, bVar, bVar2).d(false).e(false);
    }

    @Singleton
    Optional<Set<com.disney.wdpro.dash.couchbase.n>> i(Set<com.disney.wdpro.dash.couchbase.n> set) {
        return set.isEmpty() ? Optional.empty() : Optional.of(set);
    }

    @Singleton
    protected DasApi j(com.disney.wdpro.commons.n nVar, DasApiImpl dasApiImpl, Context context) {
        if (!androidx.preference.j.b(context).getBoolean(context.getString(vk.k.settings_fds_toggle_key), false) || nVar.j()) {
            return dasApiImpl;
        }
        boolean z = androidx.preference.j.b(context).getBoolean(context.getString(vk.k.settings_fds_mock_availability_error_key), false);
        boolean z2 = androidx.preference.j.b(context).getBoolean(context.getString(vk.k.settings_fds_mock_eligibility_error_key), false);
        boolean z3 = androidx.preference.j.b(context).getBoolean(context.getString(vk.k.settings_fds_mock_asset_error_key), false);
        return new MockDasApi(new MockDasConfig(MockDasConfig.MockDestination.WDW, z2 ? new DasError.NotEligible(new DasLocalizedErrorBody("Eligibility Error", "test eligibility Error")) : null, z ? new DasError.ServiceError(new DasLocalizedErrorBody("Availability Error", "test availability Error"), C4Constants.HttpError.NOT_FOUND) : null, z3 ? new DasContentError.UnknownError(new NullPointerException()) : null));
    }

    @Singleton
    protected q40.a k(com.disney.wdpro.park.t tVar) {
        return tVar;
    }

    @Singleton
    protected lp.a l(DasApi dasApi, @Named("ioDispatcher") kotlinx.coroutines.l0 l0Var) {
        return new com.disney.wdpro.park.das.b(dasApi, l0Var);
    }

    @Singleton
    com.disney.wdpro.facilityui.fragments.y0 m(com.disney.wdpro.wayfindingui.ui.ctas.b bVar, Context context, @Named("OPP_PIN_BUBBLE_CONFIGURATION") com.disney.wdpro.facilityui.fragments.t3 t3Var, com.disney.wdpro.analytics.k kVar, LiveConfigurations liveConfigurations, oo.j jVar, com.disney.wdpro.commons.utils.l lVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.park.helpers.p pVar) {
        return new f(context, bVar, t3Var, liveConfigurations, kVar, jVar, lVar, oVar, pVar);
    }

    @Singleton
    com.disney.wdpro.facilityui.manager.o n(com.disney.wdpro.facilityui.manager.k kVar) {
        ArrayList arrayListI = com.google.common.collect.q1.i();
        HashMap map = new HashMap();
        MDXFacilityType mDXFacilityType = MDXFacilityType.DINING_MOBILE_ORDER;
        map.put(mDXFacilityType.getDatabaseType(), mDXFacilityType);
        MDXFacilityType mDXFacilityType2 = MDXFacilityType.DINING_EVENT_MOBILE_ORDER;
        map.put(mDXFacilityType2.getDatabaseType(), mDXFacilityType2);
        arrayListI.add(new com.disney.wdpro.facilityui.manager.i0(kVar, map));
        HashMap map2 = new HashMap();
        MDXFacilityType mDXFacilityType3 = MDXFacilityType.PHOTO_PASS_AR_ENTITY;
        map2.put(mDXFacilityType3.getDatabaseType(), mDXFacilityType3);
        arrayListI.add(new com.disney.wdpro.facilityui.manager.c1(kVar, map2));
        return new com.disney.wdpro.facilityui.manager.j(arrayListI);
    }

    @Singleton
    protected com.disney.wdpro.park.finder.b o(Context context, VirtualQueueLifeCycle virtualQueueLifeCycle) {
        return new com.disney.wdpro.park.finder.b.a().i("com.disney.account").j(context.getString(vk.k.email_app_feedback_address)).k("com.disney.wdw.android.sync").l(Boolean.FALSE).m(Integer.valueOf(CBLError.Code.NETWORK_OFFSET)).g(virtualQueueLifeCycle).h();
    }

    @Singleton
    protected com.disney.wdpro.dash.dao.d0 p(com.disney.wdpro.dash.couchbase.m mVar) {
        return new com.disney.wdpro.dash.dao.d0(mVar.e("finder.82610"), com.disney.wdpro.android.mdx.application.settings.d.GLUETEXT);
    }

    @Singleton
    protected MobileOrderConfigurationRepository q(com.disney.wdpro.dash.couchbase.m mVar) {
        return new CBMobileOrderConfigDAO(mVar.e("finder.82610"), com.disney.wdpro.android.mdx.application.settings.d.FOOD_AND_BEVERAGE);
    }

    List<gp.a0> r() {
        return com.google.common.collect.y0.u(ParkHourEntry.values());
    }

    @Singleton
    protected ScanAndGoRepository s(@Named("finderDB") com.disney.wdpro.dash.couchbase.w wVar) {
        return new CBScanAndGoDAO(wVar, com.disney.wdpro.android.mdx.application.settings.d.FOOD_AND_BEVERAGE);
    }

    public com.disney.wdpro.park.linking.z t() {
        return new b();
    }

    @Singleton
    com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.y0 u(Context context, com.disney.wdpro.commons.x xVar, com.disney.wdpro.facilityui.util.i iVar, com.disney.wdpro.commons.utils.l lVar) {
        return new com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.y0(context, xVar, iVar, false, lVar);
    }

    @Singleton
    com.disney.wdpro.park.settings.z v(FlutterParkEngineManager flutterParkEngineManager) {
        return new c(flutterParkEngineManager);
    }

    @Singleton
    com.disney.wdpro.park.settings.a0 w(FlutterParkEngineManager flutterParkEngineManager) {
        return new e(flutterParkEngineManager);
    }

    @Singleton
    com.disney.wdpro.park.settings.c0 x(FlutterParkEngineManager flutterParkEngineManager, OrionMapNavigator orionMapNavigator) {
        return new d(flutterParkEngineManager, orionMapNavigator);
    }

    @Singleton
    com.disney.wdpro.park.settings.e0 y(final Context context) {
        return new com.disney.wdpro.park.settings.e0() { // from class: com.disney.wdpro.android.mdx.application.di.i3
            public final IntentNavigationEntry a(Uri uri) {
                return k3.a(context, uri);
            }
        };
    }

    @Singleton
    TripsTabDeepLinkNavigationFactory z(final com.disney.wdpro.park.settings.e0 e0Var) {
        return new TripsTabDeepLinkNavigationFactory() { // from class: com.disney.wdpro.android.mdx.application.di.j3
            public final IntentNavigationEntry forTripsTab(String str) {
                return e0Var.a(Uri.parse(str));
            }
        };
    }
}
