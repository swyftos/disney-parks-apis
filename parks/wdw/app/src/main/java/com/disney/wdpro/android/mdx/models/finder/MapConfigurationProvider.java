package com.disney.wdpro.android.mdx.models.finder;

import android.text.TextUtils;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.utils.a0;
import com.disney.wdpro.commons.utils.p;
import com.disney.wdpro.commons.utils.q;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.facilityui.maps.r;
import com.disney.wdpro.park.monitor.d;
import com.disney.wdpro.park.monitor.j;
import im0.a;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes33.dex */
@Singleton
public class MapConfigurationProvider implements r {
    private static final double BOTTOM_LEFT_LAT = 28.3326d;
    private static final double BOTTOM_LEFT_LNG = -81.6098d;
    private static final double TOP_RIGHT_LAT = 28.4294d;
    private static final double TOP_RIGHT_LNG = -81.5046d;
    private final LiveConfigurations liveConfigurations;
    private final a<j> speedMonitor;

    public interface DestinationDefaults {
        public static final String MAP_CLUSTER_ZOOM_LVL_DEFAULT = "18";
        public static final String MAP_DEFAULT_ZOOM_LVL_DEFAULT = "18";
        public static final String MAP_LATITUDE_DEFAULT = "33.813065";
        public static final String MAP_LONGITUDE_DEFAULT = "-117.91896";
        public static final String MAP_PAN_BOUNDS_NE_LAT_DEFAULT = "33.846";
        public static final String MAP_PAN_BOUNDS_NE_LONG_DEFAULT = "-117.8";
        public static final String MAP_PAN_BOUNDS_SW_LAT_DEFAULT = "33.786";
        public static final String MAP_PAN_BOUNDS_SW_LONG_DEFAULT = "-118.043635";
        public static final String MAP_PROP_BOUNDS_NE_LAT_DEFAULT = "28.4312915441";
        public static final String MAP_PROP_BOUNDS_NE_LONG_DEFAULT = "-81.503462";
        public static final String MAP_PROP_BOUNDS_SW_LAT_DEFAULT = "28.3335772821";
        public static final String MAP_PROP_BOUNDS_SW_LONG_DEFAULT = "-81.640045";
        public static final String MAP_TILES_VERSION_DEFAULT = "94";
        public static final String MAP_URL_DEFAULT = "https://secure.parksandresorts.wdpromedia.com/media/maps/prod/";
        public static final String MAP_ZOOM_LVL_DEFAULT = "18";
        public static final String MAP_ZOOM_MAX_DEFAULT = "20";
        public static final String MAP_ZOOM_MIN_DEFAULT = "14";
    }

    @Inject
    public MapConfigurationProvider(a<j> aVar, LiveConfigurations liveConfigurations) {
        this.speedMonitor = aVar;
        this.liveConfigurations = liveConfigurations;
    }

    private FinderConfigurationModel.DestinationConfig getDestinationConfig() {
        return this.liveConfigurations.getDestinationConfig();
    }

    public void endTileRequest(int i, int i2, int i3, String str) {
        ((j) this.speedMonitor.get()).j();
    }

    public float getClusterZoom() {
        return (getDestinationConfig() == null || TextUtils.isEmpty(getDestinationConfig().getMapClusterZoomLevel())) ? Float.parseFloat("18") : a0.d(getDestinationConfig().getMapClusterZoomLevel(), "18");
    }

    public int getConnectTimeoutMillis() {
        return 15000;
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
        return "119";
    }

    public q getDestinationPropertyBounds() {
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
        return new q(new p(dC3, dC4), new p(dC, dC2));
    }

    public q getMapPanningBounds() {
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
        return new q(new p(dC3, dC4), new p(dC, dC2));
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

    public int getReadTimeoutMillis() {
        return 30000;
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
        return Float.valueOf(19.0f);
    }

    public void startTileRequest(int i, int i2, int i3, String str) {
        ((j) this.speedMonitor.get()).i(d.MAP_TILE);
    }
}
