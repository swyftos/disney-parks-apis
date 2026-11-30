package com.disney.wdpro.facilityui.maps.pins.baidu;

import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.InfoWindow;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.map.Marker;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.baidu.clusterutil.clustering.Cluster;
import com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem;
import com.disney.wdpro.baidu.clusterutil.clustering.ClusterManager;
import com.disney.wdpro.commons.utils.LatitudeLongitude;
import com.disney.wdpro.facilityui.FacilityUIComponent;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.maps.MapConfiguration;
import com.disney.wdpro.facilityui.maps.pins.DisneyMarker;
import com.disney.wdpro.facilityui.maps.pins.OnFinderClusterItemSelectedListener;
import com.disney.wdpro.facilityui.maps.provider.BaseMapProvider;
import com.disney.wdpro.facilityui.maps.provider.MapChangeListener;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.support.acp.ACPUtils;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.Maps;
import com.google.common.collect.UnmodifiableIterator;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class BaiduClusterManager extends ClusterManager {
    private static final int DELAY_CLUSTER_CALL = 700;
    private final float MAP_EACH_ZOOM_LEVEL;
    private ACPUtils acpUtils;
    private AuthenticationManager authenticationManager;
    private List<BaiduFinderClusterItem> baiduFinderClusterItems;
    private final BaiduMap baiduMap;
    private final Context context;
    private ImmutableListMultimap<LatLng, FinderItem> facilities;
    private FacilityStatusRule facilityStatusRule;
    private FacilityUIComponent facilityUIComponent;
    private final Handler handler;
    private BaseMapProvider.InfoWindowAdapter infoWindowAdapter;
    private BaseMapProvider.OnInfoWindowClickListener infoWindowClickListener;
    private boolean infoWindowShown;
    private boolean isCorrecting;
    private LatLng lastCenterLatLng;
    private MapChangeListener mapChangeListener;
    private final MapConfiguration mapConfiguration;
    private OnFinderClusterItemSelectedListener onFinderClusterItemSelectedListener;
    private LatLngBounds previousBounds;
    private BaiduFinderClusterItem previousSelectedMarkerItem;
    private final Runnable resetCorrectingRunnable;
    private final SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper;
    private WaitTimesEvent waitTimesEvent;

    /* JADX INFO: Access modifiers changed from: private */
    class MarkerWrapper implements DisneyMarker {
        private final BaiduFinderClusterItem marker;

        private MarkerWrapper(BaiduFinderClusterItem baiduFinderClusterItem) {
            this.marker = baiduFinderClusterItem;
        }

        @Override // com.disney.wdpro.facilityui.maps.pins.DisneyMarker
        public void hideInfoWindow() {
            BaiduClusterManager.this.infoWindowShown = false;
            BaiduClusterManager.this.baiduMap.hideInfoWindow();
        }

        @Override // com.disney.wdpro.facilityui.maps.pins.DisneyMarker
        public boolean isInfoWindowShown() {
            return BaiduClusterManager.this.infoWindowShown;
        }

        @Override // com.disney.wdpro.facilityui.maps.pins.DisneyMarker
        public void moveToCenterWithAnimation() {
            BaiduFinderClusterItem baiduFinderClusterItem = this.marker;
            if (baiduFinderClusterItem != null) {
                BaiduClusterManager.this.animateCamera(baiduFinderClusterItem.getPosition(), BaiduClusterManager.this.baiduMap.getMapStatus().zoom);
            }
        }

        @Override // com.disney.wdpro.facilityui.maps.pins.DisneyMarker
        public void showInfoWindow() {
            View infoWindow;
            BaiduClusterManager.this.infoWindowShown = true;
            if (BaiduClusterManager.this.infoWindowAdapter == null || (infoWindow = BaiduClusterManager.this.infoWindowAdapter.getInfoWindow(this)) == null) {
                return;
            }
            BaiduClusterManager.this.baiduMap.showInfoWindow(new InfoWindow(infoWindow, this.marker.getPosition(), 0));
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$-ukQ4ahhaSHsZJRCBgz0rgwLG3Q, reason: not valid java name */
    public static /* synthetic */ boolean m2163$r8$lambda$ukQ4ahhaSHsZJRCBgz0rgwLG3Q(BaiduClusterManager baiduClusterManager, BaiduFinderClusterItem baiduFinderClusterItem) {
        if (baiduFinderClusterItem == null) {
            baiduClusterManager.getClass();
            return false;
        }
        BaiduFinderClusterItem baiduFinderClusterItem2 = baiduClusterManager.previousSelectedMarkerItem;
        if (baiduFinderClusterItem2 != baiduFinderClusterItem) {
            baiduClusterManager.resetPreviousSelectedMarkerItem(baiduFinderClusterItem2);
            baiduClusterManager.setMarkerItemView(baiduFinderClusterItem, true);
            baiduClusterManager.animateCamera(baiduFinderClusterItem.getPosition(), 19.5f);
            OnFinderClusterItemSelectedListener onFinderClusterItemSelectedListener = baiduClusterManager.onFinderClusterItemSelectedListener;
            if (onFinderClusterItemSelectedListener != null) {
                onFinderClusterItemSelectedListener.onFinderClusterItemSelected(baiduFinderClusterItem);
                new MarkerWrapper(baiduFinderClusterItem).showInfoWindow();
            }
        }
        return false;
    }

    public static /* synthetic */ boolean $r8$lambda$W2Ypqzd0i1qzyRg4vYL_NE5fc1s(BaiduClusterManager baiduClusterManager, AnalyticsHelper analyticsHelper, Cluster cluster) {
        baiduClusterManager.getClass();
        analyticsHelper.trackAction("ExpandPinCluster", AnalyticsConstants.FINDER_LINK_CATEGORY_CONTEXT_ENTRY, Maps.immutableEntry(AnalyticsConstants.MAP_ZOOM_LEVEL, String.valueOf(baiduClusterManager.mapConfiguration.getDefZoom())), Maps.immutableEntry("view.type", "Map"));
        if (baiduClusterManager.baiduMap.getMapStatus().zoom < baiduClusterManager.mapConfiguration.getMaxZoom()) {
            baiduClusterManager.mapZoomIn(cluster.getPosition());
        }
        return false;
    }

    public BaiduClusterManager(Context context, BaiduMap baiduMap, final AnalyticsHelper analyticsHelper, MapConfiguration mapConfiguration, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, FacilityStatusRule facilityStatusRule, AuthenticationManager authenticationManager, ACPUtils aCPUtils) {
        super(context, baiduMap);
        this.MAP_EACH_ZOOM_LEVEL = 1.0f;
        this.previousSelectedMarkerItem = null;
        this.baiduFinderClusterItems = new ArrayList();
        this.lastCenterLatLng = null;
        this.isCorrecting = false;
        this.handler = new Handler();
        this.resetCorrectingRunnable = new Runnable() { // from class: com.disney.wdpro.facilityui.maps.pins.baidu.BaiduClusterManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.isCorrecting = false;
            }
        };
        this.mapConfiguration = mapConfiguration;
        this.baiduMap = baiduMap;
        this.context = context;
        this.schedulesAndWaitTimesWrapper = schedulesAndWaitTimesWrapper;
        this.facilityStatusRule = facilityStatusRule;
        this.authenticationManager = authenticationManager;
        this.acpUtils = aCPUtils;
        this.facilityUIComponent = ((FacilityUIComponentProvider) context.getApplicationContext()).getFacilityUiComponent();
        setOnClusterItemClickListener(new ClusterManager.OnClusterItemClickListener() { // from class: com.disney.wdpro.facilityui.maps.pins.baidu.BaiduClusterManager$$ExternalSyntheticLambda1
            @Override // com.disney.wdpro.baidu.clusterutil.clustering.ClusterManager.OnClusterItemClickListener
            public final boolean onClusterItemClick(ClusterItem clusterItem) {
                return BaiduClusterManager.m2163$r8$lambda$ukQ4ahhaSHsZJRCBgz0rgwLG3Q(this.f$0, (BaiduFinderClusterItem) clusterItem);
            }
        });
        setOnClusterClickListener(new ClusterManager.OnClusterClickListener() { // from class: com.disney.wdpro.facilityui.maps.pins.baidu.BaiduClusterManager$$ExternalSyntheticLambda2
            @Override // com.disney.wdpro.baidu.clusterutil.clustering.ClusterManager.OnClusterClickListener
            public final boolean onClusterClick(Cluster cluster) {
                return BaiduClusterManager.$r8$lambda$W2Ypqzd0i1qzyRg4vYL_NE5fc1s(this.f$0, analyticsHelper, cluster);
            }
        });
        setAlgorithm(new BaiduClusterAlgorithm(mapConfiguration));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateCamera(LatLng latLng, float f) {
        this.baiduMap.animateMapStatus(MapStatusUpdateFactory.newLatLngZoom(latLng, f));
    }

    private synchronized void detailMapAddClusterItem(FinderItem finderItem) {
        if (finderItem != null) {
            try {
                if (this.facilities != null) {
                    this.baiduFinderClusterItems.clear();
                    clearItems();
                    LatLng latLng = new LatLng(finderItem.getLatitude(), finderItem.getLongitude());
                    UnmodifiableIterator<LatLng> it = this.facilities.keySet().iterator();
                    while (it.hasNext()) {
                        LatLng next = it.next();
                        BaiduFinderClusterItem baiduFinderClusterItem = new BaiduFinderClusterItem(this.facilities.get(next), getClusterMarkerView(this.context), next.toString().equals(latLng.toString()), this.schedulesAndWaitTimesWrapper, this.facilityStatusRule, this.acpUtils, this.authenticationManager, this.facilityUIComponent);
                        if (baiduFinderClusterItem.isSelect()) {
                            this.previousSelectedMarkerItem = baiduFinderClusterItem;
                        }
                        this.baiduFinderClusterItems.add(baiduFinderClusterItem);
                    }
                    addItems(this.baiduFinderClusterItems);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private View getClusterMarkerView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.map_marker_layout, new LinearLayout(context));
        viewInflate.invalidate();
        return viewInflate;
    }

    private synchronized void mainMapAddClusterMarkers(BaiduFinderClusterItem baiduFinderClusterItem) {
        try {
            if (this.facilities == null) {
                return;
            }
            this.baiduFinderClusterItems.clear();
            clearItems();
            UnmodifiableIterator<LatLng> it = this.facilities.keySet().iterator();
            while (it.hasNext()) {
                LatLng next = it.next();
                if (next != null) {
                    BaiduFinderClusterItem baiduFinderClusterItem2 = new BaiduFinderClusterItem(this.facilities.get(next), getClusterMarkerView(this.context), this.schedulesAndWaitTimesWrapper, this.facilityStatusRule, this.acpUtils, this.authenticationManager, this.facilityUIComponent);
                    if (baiduFinderClusterItem != null && baiduFinderClusterItem.getFacility().getId().equals(baiduFinderClusterItem2.getFacility().getId())) {
                        baiduFinderClusterItem2.setSelect(true);
                        this.previousSelectedMarkerItem = baiduFinderClusterItem2;
                    }
                    this.baiduFinderClusterItems.add(baiduFinderClusterItem2);
                }
            }
            addItems(this.baiduFinderClusterItems);
        } catch (Throwable th) {
            throw th;
        }
    }

    private void mapZoomIn(LatLng latLng) {
        this.baiduMap.animateMapStatus(MapStatusUpdateFactory.newLatLngZoom(latLng, this.baiduMap.getMapStatus().zoom + 1.0f));
    }

    private void postponeCluster() {
        new Handler().postDelayed(new Runnable() { // from class: com.disney.wdpro.facilityui.maps.pins.baidu.BaiduClusterManager.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                BaiduClusterManager.this.cluster();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, 700L);
    }

    private void resetPreviousSelectedMarkerItem(BaiduFinderClusterItem baiduFinderClusterItem) {
        setMarkerItemView(baiduFinderClusterItem, false);
    }

    private void setMarkerItemView(BaiduFinderClusterItem baiduFinderClusterItem, boolean z) {
        if (baiduFinderClusterItem == null) {
            return;
        }
        baiduFinderClusterItem.setSelect(z);
        BitmapDescriptor bitmapDescriptorFromView = BitmapDescriptorFactory.fromView(baiduFinderClusterItem.getView());
        Marker marker = getDefaultClusterRenderer().getMarker(baiduFinderClusterItem);
        if (marker != null) {
            marker.setIcon(bitmapDescriptorFromView);
            marker.setZIndex(z ? 1 : 0);
            if (z) {
                this.previousSelectedMarkerItem = baiduFinderClusterItem;
            } else {
                this.previousSelectedMarkerItem = null;
            }
        }
    }

    public void hideInfoWindow() {
        resetPreviousSelectedMarkerItem(this.previousSelectedMarkerItem);
        if (this.infoWindowShown) {
            this.baiduMap.hideInfoWindow();
            this.infoWindowShown = false;
        }
    }

    public boolean isVisibleRegionWithinCustomTileBounds(LatLng latLng) {
        return this.mapConfiguration.getMapPanningBounds().contains(new LatitudeLongitude(latLng.latitude, latLng.longitude));
    }

    public void onMapClick(LatLng latLng) {
        hideInfoWindow();
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.ClusterManager, com.baidu.mapapi.map.BaiduMap.OnMapStatusChangeListener
    public void onMapStatusChangeFinish(MapStatus mapStatus) {
        super.onMapStatusChangeFinish(mapStatus);
        if (this.isCorrecting) {
            return;
        }
        LatLng center = mapStatus.bound.getCenter();
        if (isVisibleRegionWithinCustomTileBounds(center)) {
            this.lastCenterLatLng = center;
            return;
        }
        LatLng latLng = this.lastCenterLatLng;
        if (latLng != null) {
            this.isCorrecting = true;
            this.baiduMap.animateMapStatus(MapStatusUpdateFactory.newLatLng(latLng));
            this.handler.postDelayed(this.resetCorrectingRunnable, 350L);
        }
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.ClusterManager, com.baidu.mapapi.map.BaiduMap.OnMapStatusChangeListener
    public void onMapStatusChangeStart(MapStatus mapStatus) {
        super.onMapStatusChangeStart(mapStatus);
    }

    public void reloadWaitTimes() {
        WaitTimesEvent waitTimesEvent = this.schedulesAndWaitTimesWrapper.getWaitTimesEvent();
        if (waitTimesEvent == null || !waitTimesEvent.equals(this.waitTimesEvent)) {
            this.waitTimesEvent = waitTimesEvent;
            mainMapAddClusterMarkers(this.previousSelectedMarkerItem);
        }
    }

    public void setFacilities(ImmutableListMultimap<LatLng, FinderItem> immutableListMultimap) {
        this.facilities = immutableListMultimap;
        hideInfoWindow();
        mainMapAddClusterMarkers(null);
    }

    public void setFacilities(ImmutableListMultimap<LatLng, FinderItem> immutableListMultimap, FinderItem finderItem) {
        this.facilities = immutableListMultimap;
        hideInfoWindow();
        detailMapAddClusterItem(finderItem);
    }

    public void setInfoWindowAdapter(BaseMapProvider.InfoWindowAdapter infoWindowAdapter) {
        this.infoWindowAdapter = infoWindowAdapter;
    }

    public void setInfoWindowClickListener(BaseMapProvider.OnInfoWindowClickListener onInfoWindowClickListener) {
        this.infoWindowClickListener = onInfoWindowClickListener;
    }

    public void setMapChangeListener(MapChangeListener mapChangeListener) {
        this.mapChangeListener = mapChangeListener;
    }

    public void setOnFacilitySelectedListener(OnFinderClusterItemSelectedListener onFinderClusterItemSelectedListener) {
        this.onFinderClusterItemSelectedListener = onFinderClusterItemSelectedListener;
    }
}
