package com.disney.wdpro.dlr.settings;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.utils.a0;
import com.disney.wdpro.dinecheckin.analytics.WalkUpAnalyticsHelper;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivity;
import com.disney.wdpro.dlr.model.DLRFacilityType;
import com.disney.wdpro.dlr.model.EntertainmentVenue;
import com.disney.wdpro.dlr.model.Land;
import com.disney.wdpro.dlr.model.ParkHourEntries;
import com.disney.wdpro.dlr.model.ThemePark;
import com.disney.wdpro.dlr.model.facetcategories.DiningExperienceCategory;
import com.disney.wdpro.facility.model.DeepLinkDetail;
import com.disney.wdpro.facility.model.DeepLinks;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.facilityui.fragments.p3;
import com.disney.wdpro.facilityui.fragments.q3;
import com.disney.wdpro.facilityui.fragments.r3;
import com.disney.wdpro.facilityui.fragments.s3;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.manager.h0;
import com.disney.wdpro.park.activities.ParkLibVideoPlayerActivity;
import com.disney.wdpro.park.fragments.f2;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConfiguration;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.google.common.collect.e1;
import com.google.common.collect.n1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import ro.x;
import ro.z;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Singleton
public class DLRConfig implements com.disney.wdpro.facilityui.maps.r, com.disney.wdpro.commons.k, com.disney.wdpro.commons.i, y0, EntitlementLinkingConfiguration {
    public static final String PREF_ENVIRONMENT_PRODUCTION = "production";
    private static final Set<String> TICKET_SALES_DISABLED_COUNTRIES = e1.E(CountryCode.GB, CountryCode.IE, CountryCode.GBR, CountryCode.NIR, CountryCode.SCT, CountryCode.WLS, new String[]{CountryCode.IRL});
    private String affiliations = "";
    private final com.disney.wdpro.analytics.k analyticsHelper;
    private final Context context;
    private final com.disney.wdpro.analytics.o crashHelper;
    private final r3 dinePinBubbleCtaProvider;
    private final yn.i experienceRepository;
    private final GlobalResourceManager globalResourceManager;
    private final com.disney.wdpro.commons.utils.l glueTextUtil;
    private final LiveConfigurations liveConfigurations;
    private final com.disney.wdpro.commons.n parkAppConfiguration;
    private final com.disney.wdpro.park.helpers.p segmentationHelper;
    private final sk0.a<com.disney.wdpro.park.monitor.j> speedMonitor;
    private final sk0.a<TicketsAndPassesConfiguration> ticketsAndPassesConfiguration;

    public interface CountryCode {
        public static final String GB = "GB";
        public static final String GBR = "GBR";
        public static final String IE = "IE";
        public static final String IRL = "IRL";
        public static final String NIR = "NIR";
        public static final String SCT = "SCT";
        public static final String WLS = "WLS";
    }

    public interface DestinationDefaults {
        public static final String MAP_CLUSTER_ZOOM_LVL_DEFAULT = "18";
        public static final String MAP_DEFAULT_ZOOM_LVL_DEFAULT = "18";
        public static final String MAP_LATITUDE_DEFAULT = "33.813065";
        public static final String MAP_LONGITUDE_DEFAULT = "-117.91896";
        public static final String MAP_PAN_BOUNDS_NE_LAT_DEFAULT = "33.846";
        public static final String MAP_PAN_BOUNDS_NE_LONG_DEFAULT = "-117.8";
        public static final String MAP_PAN_BOUNDS_SW_LAT_DEFAULT = "33.786";
        public static final String MAP_PAN_BOUNDS_SW_LONG_DEFAULT = "-118.043635";
        public static final String MAP_PROP_BOUNDS_NE_LAT_DEFAULT = "33.84718";
        public static final String MAP_PROP_BOUNDS_NE_LONG_DEFAULT = "-117.852487";
        public static final String MAP_PROP_BOUNDS_SW_LAT_DEFAULT = "33.779838";
        public static final String MAP_PROP_BOUNDS_SW_LONG_DEFAULT = "-117.982001";
        public static final String MAP_TILES_VERSION_DEFAULT = "94";
        public static final String MAP_URL_DEFAULT = "https://secure.parksandresorts.wdpromedia.com/media/maps/prod/";
        public static final String MAP_ZOOM_LVL_DEFAULT = "18";
        public static final String MAP_ZOOM_MAX_DEFAULT = "20";
        public static final String MAP_ZOOM_MIN_DEFAULT = "14";
    }

    @Inject
    public DLRConfig(com.disney.wdpro.commons.n nVar, sk0.a<TicketsAndPassesConfiguration> aVar, sk0.a<com.disney.wdpro.park.monitor.j> aVar2, Context context, @Named("OPP_PIN_BUBBLE_CONFIGURATION") r3 r3Var, yn.i iVar, com.disney.wdpro.analytics.k kVar, LiveConfigurations liveConfigurations, com.disney.wdpro.park.settings.t tVar, com.disney.wdpro.commons.utils.l lVar, com.disney.wdpro.analytics.o oVar, com.disney.wdpro.park.helpers.p pVar, GlobalResourceManager globalResourceManager) {
        this.parkAppConfiguration = nVar;
        this.ticketsAndPassesConfiguration = aVar;
        this.speedMonitor = aVar2;
        this.context = context;
        this.dinePinBubbleCtaProvider = r3Var;
        this.analyticsHelper = kVar;
        this.liveConfigurations = liveConfigurations;
        this.experienceRepository = iVar;
        this.glueTextUtil = lVar;
        this.crashHelper = oVar;
        this.segmentationHelper = pVar;
        this.globalResourceManager = globalResourceManager;
    }

    private p3 configureCTAForListenNow(ro.v vVar, Map<String, String> map) {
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
        ParkLibVideoPlayerActivity.t2(this.context, this.crashHelper, uri, this.experienceRepository);
        p3.a aVar = new p3.a();
        aVar.d(this.glueTextUtil.c(this.context.getResources().getString(com.disney.wdpro.dlr.t.cb_finder_listen_now))).b(map).e(ParkLibVideoPlayerActivity.t2(this.context, this.crashHelper, uri, this.experienceRepository));
        return aVar.a();
    }

    private p3 configureCTAForWalkUp(x xVar, com.disney.wdpro.facilityui.event.i iVar, Map<String, String> map) {
        String estimatedWaitTime = getEstimatedWaitTime(xVar, iVar);
        if (!TextUtils.isEmpty(estimatedWaitTime)) {
            map.put(WalkUpAnalyticsHelper.WALK_UP_SEARCH_WINDOW, estimatedWaitTime);
        }
        return new p3.a().d(this.liveConfigurations.getFinderStringByKey(new ExperienceInfo.Strings.KeyBuilder().getFinderDetailWalkUpCta())).b(map).e(WalkUpListActivity.INSTANCE.newNavigationEntry(this.context, xVar.getId(), WalkUpListActivity.WaitTimeEntryPoint.FINDER_MAP)).a();
    }

    private FinderConfigurationModel.DestinationConfig getDestinationConfig() {
        return this.liveConfigurations.getDestinationConfig();
    }

    private String getEstimatedWaitTime(x xVar, com.disney.wdpro.facilityui.event.i iVar) {
        if (iVar != null) {
            return iVar.j(xVar);
        }
        return null;
    }

    private boolean isWalkUpEnabled(x xVar) {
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
    public /* synthetic */ void lambda$getPinBubbleCTA$1(List list) {
        this.affiliations = String.join(this.context.getString(com.disney.wdpro.dlr.t.segmentation_delimiter), list);
    }

    public void endTileRequest(int i, int i2, int i3, String str) {
        ((com.disney.wdpro.park.monitor.j) this.speedMonitor.get()).j();
    }

    public float getClusterZoom() {
        return (getDestinationConfig() == null || TextUtils.isEmpty(getDestinationConfig().getMapClusterZoomLevel())) ? Float.parseFloat("18") : a0.d(getDestinationConfig().getMapClusterZoomLevel(), "18");
    }

    public int getConnectTimeoutMillis() {
        return 15000;
    }

    public mm.a getCoordinateSystemType() {
        return mm.a.WGS;
    }

    public double getDefLat() {
        return (getDestinationConfig() == null || TextUtils.isEmpty(getDestinationConfig().getMapLatitude())) ? Double.parseDouble(DestinationDefaults.MAP_LATITUDE_DEFAULT) : a0.c(getDestinationConfig().getMapLatitude(), DestinationDefaults.MAP_LATITUDE_DEFAULT);
    }

    public double getDefLng() {
        return (getDestinationConfig() == null || TextUtils.isEmpty(getDestinationConfig().getMapLongitude())) ? Double.parseDouble(DestinationDefaults.MAP_LONGITUDE_DEFAULT) : a0.c(getDestinationConfig().getMapLongitude(), DestinationDefaults.MAP_LONGITUDE_DEFAULT);
    }

    public float getDefZoom() {
        return (getDestinationConfig() == null || TextUtils.isEmpty(getDestinationConfig().getMapZoomLevel())) ? Float.parseFloat("18") : a0.d(getDestinationConfig().getMapZoomLevel(), "18");
    }

    public float getDefaultInitialZoom() {
        return (getDestinationConfig() == null || TextUtils.isEmpty(getDestinationConfig().getMapDefaultZoomLevel())) ? Float.parseFloat("18") : a0.d(getDestinationConfig().getMapDefaultZoomLevel(), "18");
    }

    public String getDefaultTilesVersion() {
        return "58";
    }

    @Deprecated
    public String getDestination() {
        return this.parkAppConfiguration.i();
    }

    public com.disney.wdpro.commons.utils.q getDestinationPropertyBounds() {
        double dC = Double.parseDouble(DestinationDefaults.MAP_PROP_BOUNDS_NE_LAT_DEFAULT);
        if (getDestinationConfig() != null && !TextUtils.isEmpty(getDestinationConfig().getMapBoundsNELatitude())) {
            dC = a0.c(getDestinationConfig().getMapBoundsNELatitude(), DestinationDefaults.MAP_PROP_BOUNDS_NE_LAT_DEFAULT);
        }
        double dC2 = Double.parseDouble(DestinationDefaults.MAP_PROP_BOUNDS_NE_LONG_DEFAULT);
        if (getDestinationConfig() != null && !TextUtils.isEmpty(getDestinationConfig().getMapBoundsNELongitude())) {
            dC2 = a0.c(getDestinationConfig().getMapBoundsNELongitude(), DestinationDefaults.MAP_PROP_BOUNDS_NE_LONG_DEFAULT);
        }
        double dC3 = Double.parseDouble(DestinationDefaults.MAP_PROP_BOUNDS_SW_LAT_DEFAULT);
        if (getDestinationConfig() != null && !TextUtils.isEmpty(getDestinationConfig().getMapBoundsSWLatitude())) {
            dC3 = a0.c(getDestinationConfig().getMapBoundsSWLatitude(), DestinationDefaults.MAP_PROP_BOUNDS_SW_LAT_DEFAULT);
        }
        double dC4 = Double.parseDouble(DestinationDefaults.MAP_PROP_BOUNDS_SW_LONG_DEFAULT);
        if (getDestinationConfig() != null && !TextUtils.isEmpty(getDestinationConfig().getMapBoundsSWLongitude())) {
            dC4 = a0.c(getDestinationConfig().getMapBoundsSWLongitude(), DestinationDefaults.MAP_PROP_BOUNDS_SW_LONG_DEFAULT);
        }
        return new com.disney.wdpro.commons.utils.q(new com.disney.wdpro.commons.utils.p(dC3, dC4), new com.disney.wdpro.commons.utils.p(dC, dC2));
    }

    public com.disney.wdpro.commons.utils.q getMapPanningBounds() {
        double dC = Double.parseDouble(DestinationDefaults.MAP_PAN_BOUNDS_NE_LAT_DEFAULT);
        if (getDestinationConfig() != null && !TextUtils.isEmpty(getDestinationConfig().getMapPanningBoundsNELatitude())) {
            dC = a0.c(getDestinationConfig().getMapPanningBoundsNELatitude(), DestinationDefaults.MAP_PAN_BOUNDS_NE_LAT_DEFAULT);
        }
        double dC2 = Double.parseDouble(DestinationDefaults.MAP_PAN_BOUNDS_NE_LONG_DEFAULT);
        if (getDestinationConfig() != null && !TextUtils.isEmpty(getDestinationConfig().getMapPanningBoundsNELongitude())) {
            dC2 = a0.c(getDestinationConfig().getMapPanningBoundsNELongitude(), DestinationDefaults.MAP_PAN_BOUNDS_NE_LONG_DEFAULT);
        }
        double dC3 = Double.parseDouble(DestinationDefaults.MAP_PAN_BOUNDS_SW_LAT_DEFAULT);
        if (getDestinationConfig() != null && !TextUtils.isEmpty(getDestinationConfig().getMapPanningBoundsSWLatitude())) {
            dC3 = a0.c(getDestinationConfig().getMapPanningBoundsSWLatitude(), DestinationDefaults.MAP_PAN_BOUNDS_SW_LAT_DEFAULT);
        }
        double dC4 = Double.parseDouble(DestinationDefaults.MAP_PAN_BOUNDS_SW_LONG_DEFAULT);
        if (getDestinationConfig() != null && !TextUtils.isEmpty(getDestinationConfig().getMapPanningBoundsSWLongitude())) {
            dC4 = a0.c(getDestinationConfig().getMapPanningBoundsSWLongitude(), DestinationDefaults.MAP_PAN_BOUNDS_SW_LONG_DEFAULT);
        }
        return new com.disney.wdpro.commons.utils.q(new com.disney.wdpro.commons.utils.p(dC3, dC4), new com.disney.wdpro.commons.utils.p(dC, dC2));
    }

    public /* bridge */ /* synthetic */ String getMapTileSubPath() {
        return super.getMapTileSubPath();
    }

    public String getMapUrl() {
        if (getDestinationConfig() == null || TextUtils.isEmpty(getDestinationConfig().getMapUrl())) {
            return DestinationDefaults.MAP_URL_DEFAULT + getTileMapVersion();
        }
        getDestinationConfig().getMapUrl();
        return getDestinationConfig().getMapUrl() + getTileMapVersion();
    }

    public float getMaxZoom() {
        return (getDestinationConfig() == null || TextUtils.isEmpty(getDestinationConfig().getMapZoomMax())) ? Float.parseFloat(DestinationDefaults.MAP_ZOOM_MAX_DEFAULT) : a0.d(getDestinationConfig().getMapZoomMax(), DestinationDefaults.MAP_ZOOM_MAX_DEFAULT);
    }

    @Deprecated
    public String getMbtilesDb() {
        return "";
    }

    public float getMinZoom() {
        return (getDestinationConfig() == null || TextUtils.isEmpty(getDestinationConfig().getMapZoomMin())) ? Float.parseFloat(DestinationDefaults.MAP_ZOOM_MIN_DEFAULT) : a0.d(getDestinationConfig().getMapZoomMin(), DestinationDefaults.MAP_ZOOM_MIN_DEFAULT);
    }

    public h0 getParkHoursConfig() {
        h0.a aVarO = new h0.a().m(true).o(new to.a() { // from class: com.disney.wdpro.dlr.settings.a
            public final FragmentNavigationEntry a() {
                return new FragmentNavigationEntry.b(new f2()).m().k();
            }
        });
        ThemePark themePark = ThemePark.DISNEYLAND_PARK;
        String facilityId = themePark.getFacilityId();
        ThemePark themePark2 = ThemePark.DISNEYLAND_CALIFORNIA;
        h0.a aVarQ = aVarO.r(n1.l(new String[]{facilityId, themePark2.getFacilityId(), EntertainmentVenue.DOWNTOWN_DISNEY.getFacilityId(), Land.STAR_WARS.getFacilityId()})).s(n1.l(new Integer[]{Integer.valueOf(themePark.getNameResourceId()), Integer.valueOf(themePark2.getNameResourceId())})).u().n(n1.l(new z[]{ParkHourEntries.DISNEYLAND_PARK, ParkHourEntries.DISNEYLAND_CALIFORNIA})).q();
        aVarQ.p(ro.i.d(this.experienceRepository.b()));
        if (this.experienceRepository.a() != null) {
            aVarQ.t(this.experienceRepository.a());
        }
        return aVarQ.l();
    }

    public /* bridge */ /* synthetic */ com.disney.wdpro.support.permissions.r getPermissionsDialogs(Context context) {
        return super.getPermissionsDialogs(context);
    }

    public /* bridge */ /* synthetic */ p3 getPinBubbleCTA(x xVar, boolean z, com.disney.wdpro.facilityui.event.i iVar, q3 q3Var) {
        return super.getPinBubbleCTA(xVar, z, iVar, q3Var);
    }

    public int getReadTimeoutMillis() {
        return 30000;
    }

    public DisneyThemePark getThemePark() {
        return ((TicketsAndPassesConfiguration) this.ticketsAndPassesConfiguration.get()).getThemePark();
    }

    public String getThemeParkUrlAddress() {
        return this.context.getString(com.disney.wdpro.dlr.t.dlr_url_address);
    }

    public String getTicketsAndPassesHelpDeskDialPhoneNumber() {
        return this.globalResourceManager.getHelpDeskNumber("tickets");
    }

    public String getTicketsAndPassesHelpDeskDisplayedPhoneNumber() {
        return this.globalResourceManager.getHelpDeskNumber("tickets");
    }

    public String getTileMapVersion() {
        if (getDestinationConfig() == null || TextUtils.isEmpty(getDestinationConfig().getMapTilesVersion())) {
            return DestinationDefaults.MAP_TILES_VERSION_DEFAULT;
        }
        getDestinationConfig().getMapTilesVersion();
        return getDestinationConfig().getMapTilesVersion();
    }

    public int getTileSize() {
        return 512;
    }

    @Deprecated
    public String getTilesDatabaseCompleteName() {
        return "";
    }

    public Float getUserLocationInitialZoom() {
        return Float.valueOf(18.0f);
    }

    public s3 getWayfindingFacilityConfig() {
        return new s3.a().c();
    }

    public /* bridge */ /* synthetic */ boolean isFastPassReturnTimesBlockEnabled() {
        return super.isFastPassReturnTimesBlockEnabled();
    }

    public boolean isTicketSalesAllowedInCountryCode(String str) {
        return !TICKET_SALES_DISABLED_COUNTRIES.contains(str);
    }

    public /* bridge */ /* synthetic */ boolean isTipBoardSectionEnabled() {
        return super.isTipBoardSectionEnabled();
    }

    public void startTileRequest(int i, int i2, int i3, String str) {
        ((com.disney.wdpro.park.monitor.j) this.speedMonitor.get()).i(com.disney.wdpro.park.monitor.d.MAP_TILE);
    }

    public boolean useMockServices() {
        return ((TicketsAndPassesConfiguration) this.ticketsAndPassesConfiguration.get()).useMockServices();
    }

    public p3 getPinBubbleCTA(x xVar, boolean z, com.disney.wdpro.facilityui.event.i iVar) {
        HashMap map = new HashMap();
        this.segmentationHelper.c().thenAccept(new Consumer() { // from class: com.disney.wdpro.dlr.settings.b
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.lambda$getPinBubbleCTA$1((List) obj);
            }
        });
        if (Facility.FacilityDataType.DINING.equals(xVar.v1().getDatabaseType()) && isWalkUpEnabled(xVar)) {
            map.put("action", "Pin_JoinWalkUpList");
            map.put("affiliation", this.affiliations);
            return configureCTAForWalkUp(xVar, iVar, map);
        }
        if (!z || DLRFacilityType.DINING_MOBILE_ORDER.equals(xVar.v1())) {
            return this.dinePinBubbleCtaProvider.getPinBubbleCTAConfig(this.context, xVar);
        }
        if (!Facility.FacilityDataType.AUDIO_TOUR.equals(xVar.v1().getDatabaseType())) {
            return null;
        }
        map.put("action", "Pin_ListenNow");
        return configureCTAForListenNow((ro.v) xVar, map);
    }
}
