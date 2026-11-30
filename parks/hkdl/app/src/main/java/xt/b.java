package xt;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.e0;
import au.x;
import bp.p;
import bp.q;
import com.baidu.location.BDLocation;
import com.baidu.location.BDLocationListener;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationClientOption;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.MapPoi;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.map.MyLocationConfiguration;
import com.baidu.mapapi.map.MyLocationData;
import com.baidu.mapapi.map.PolylineOptions;
import com.baidu.mapapi.map.TextureMapView;
import com.baidu.mapapi.map.TileOverlayOptions;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facilityui.maps.r;
import com.google.common.collect.b2;
import com.google.common.collect.k0;
import gu.c0;
import java.util.ArrayList;
import javax.inject.Inject;
import ls.j2;
import ls.l2;
import qs.v;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class b implements wt.a, BDLocationListener {
    private final qm.j analyticsHelper;
    private BaiduMap baiduMap;
    private boolean centerOnUserLocation;
    private final Context context;
    private k0<p, x> facilities;
    private final v facilityStatusRule;
    private vt.e finderClusterManager;
    private boolean followUser = false;
    private final LiveConfigurations liveConfigurations;
    private LocationClient locationClient;
    private wt.g locationListener;
    protected final r mapConfiguration;
    private TextureMapView mapView;
    private vt.g renderer;
    private final zt.a tileProvider;
    private yt.a tileVersionObserver;
    private wt.h.b zoomLevelProvider;

    class a implements BaiduMap.OnMapClickListener {
        final /* synthetic */ wt.h.a val$listener;

        a(wt.h.a aVar) {
            this.val$listener = aVar;
        }

        public void onMapClick(LatLng latLng) {
            b.this.finderClusterManager.s(latLng);
            this.val$listener.a(new p(latLng.latitude, latLng.longitude));
        }

        public void onMapPoiClick(MapPoi mapPoi) {
        }
    }

    @Inject
    public b(r rVar, zt.a aVar, v vVar, qm.j jVar, Context context, LiveConfigurations liveConfigurations) {
        this.mapConfiguration = rVar;
        this.facilityStatusRule = vVar;
        this.tileProvider = aVar;
        this.analyticsHelper = jVar;
        this.context = context;
        this.liveConfigurations = liveConfigurations;
    }

    private LatLng e(p pVar) {
        return new LatLng(pVar.getLatitude(), pVar.getLongitude());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(String str) {
        this.tileProvider.a(this.mapConfiguration.n());
        this.baiduMap.clear();
        TileOverlayOptions tileOverlayOptions = new TileOverlayOptions();
        tileOverlayOptions.tileProvider(this.tileProvider).setMaxTileTmp(419430400);
        this.baiduMap.addTileLayer(tileOverlayOptions);
    }

    @Override // wt.h
    public void centerOnUserLocation() {
        MyLocationData locationData = this.baiduMap.getLocationData();
        if (locationData == null) {
            this.centerOnUserLocation = true;
        } else {
            this.baiduMap.animateMapStatus(MapStatusUpdateFactory.newLatLng(new LatLng(locationData.latitude, locationData.longitude)));
        }
    }

    @Override // wt.b
    public int detailMapResourceId() {
        return l2.baidu_detail_map;
    }

    @Override // wt.h
    public void displayBounds(q qVar) {
        com.google.common.base.p.s(qVar);
        if (this.baiduMap == null) {
            qVar.toString();
            return;
        }
        p pVarC = qVar.c();
        p pVarD = qVar.d();
        p pVarH = n.h(pVarC.getLatitude(), pVarC.getLongitude());
        p pVarH2 = n.h(pVarD.getLatitude(), pVarD.getLongitude());
        LatLng latLng = new LatLng(pVarH.getLatitude(), pVarH.getLongitude());
        LatLng latLng2 = new LatLng(pVarH2.getLatitude(), pVarH.getLongitude());
        LatLng latLng3 = new LatLng(pVarH2.getLatitude(), pVarH2.getLongitude());
        LatLng latLng4 = new LatLng(pVarH.getLatitude(), pVarH2.getLongitude());
        ArrayList arrayList = new ArrayList();
        arrayList.add(latLng);
        arrayList.add(latLng2);
        arrayList.add(latLng3);
        arrayList.add(latLng4);
        arrayList.add(latLng);
        this.baiduMap.addOverlay(new PolylineOptions().width(5).color(-65536).points(arrayList));
    }

    @Override // wt.a
    public void followUser(boolean z) {
        this.followUser = z;
    }

    protected void g(boolean z) {
        if (!z) {
            this.locationClient.stop();
        } else {
            if (this.locationClient.isStarted()) {
                return;
            }
            this.locationClient.start();
        }
    }

    @Override // wt.h
    public ViewGroup getMapView() {
        return this.mapView;
    }

    @Override // wt.h
    public int mapLayoutResourceId() {
        return l2.fragment_baidumap;
    }

    @Override // wt.h
    public void moveCamera(p pVar, float f) {
        this.baiduMap.animateMapStatus(MapStatusUpdateFactory.newLatLngZoom(new LatLng(pVar.getLatitude(), pVar.getLongitude()), f));
    }

    @Override // wt.h
    public void onCreate(Bundle bundle, View view, e0 e0Var) {
        TextureMapView textureMapViewFindViewById = view.findViewById(j2.map_view);
        this.mapView = textureMapViewFindViewById;
        textureMapViewFindViewById.showZoomControls(false);
        this.mapView.showScaleControl(false);
        BaiduMap map = this.mapView.getMap();
        this.baiduMap = map;
        map.getUiSettings().setRotateGesturesEnabled(false);
        this.baiduMap.getUiSettings().setCompassEnabled(false);
        this.baiduMap.getUiSettings().setOverlookingGesturesEnabled(false);
        this.baiduMap.setMapType(3);
        this.baiduMap.setMaxAndMinZoomLevel(this.mapConfiguration.getMaxZoom(), this.mapConfiguration.getMinZoom());
        this.baiduMap.showMapPoi(false);
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        builder.include(new LatLng(this.mapConfiguration.d().c().getLatitude(), this.mapConfiguration.d().c().getLongitude()));
        builder.include(new LatLng(this.mapConfiguration.d().d().getLatitude(), this.mapConfiguration.d().d().getLongitude()));
        this.baiduMap.setMapStatusLimits(builder.build());
        double dK = this.mapConfiguration.k();
        double dJ = this.mapConfiguration.j();
        ExperienceInfo.DefaultLocation defaultLocation = this.liveConfigurations.getDefaultLocation();
        if (c0.f(defaultLocation)) {
            dK = Double.parseDouble(defaultLocation.getLatitude());
            dJ = Double.parseDouble(defaultLocation.getLongitude());
        }
        LatLng latLng = new LatLng(dK, dJ);
        wt.h.b bVar = this.zoomLevelProvider;
        this.baiduMap.setMapStatus(MapStatusUpdateFactory.newLatLngZoom(latLng, bVar != null ? bVar.getZoomLevel() : this.mapConfiguration.l()));
        TileOverlayOptions tileOverlayOptions = new TileOverlayOptions();
        tileOverlayOptions.tileProvider(this.tileProvider).setMaxTileTmp(419430400);
        this.baiduMap.addTileLayer(tileOverlayOptions);
        yt.a aVar = new yt.a(this.liveConfigurations, new yt.a.b() { // from class: xt.a
            @Override // yt.a.b
            public final void a(String str) {
                this.a.f(str);
            }
        });
        this.tileVersionObserver = aVar;
        aVar.c();
        this.finderClusterManager = new vt.e(this.context, this.baiduMap, this.analyticsHelper, this.mapConfiguration);
        vt.g gVar = new vt.g(this.context, this.baiduMap, this.finderClusterManager, this.facilityStatusRule);
        this.renderer = gVar;
        this.finderClusterManager.setRenderer(gVar);
        this.baiduMap.setOnMapStatusChangeListener(this.finderClusterManager);
        this.baiduMap.setOnMarkerClickListener(this.finderClusterManager);
        this.baiduMap.setMyLocationConfigeration(new MyLocationConfiguration(MyLocationConfiguration.LocationMode.NORMAL, true, (BitmapDescriptor) null));
        try {
            this.locationClient = new LocationClient(this.context);
            LocationClientOption locationClientOption = new LocationClientOption();
            locationClientOption.setCoorType("bd09ll");
            locationClientOption.setLocationMode(LocationClientOption.LocationMode.Hight_Accuracy);
            locationClientOption.setScanSpan(1000);
            locationClientOption.setIsNeedAddress(false);
            locationClientOption.setNeedDeviceDirect(true);
            locationClientOption.setEnableSimulateGps(true);
            this.locationClient.setLocOption(locationClientOption);
            this.locationClient.registerLocationListener(this);
        } catch (Exception e) {
            e.getMessage();
            throw new RuntimeException(e);
        }
    }

    @Override // wt.h
    public void onDestroy() {
        yt.a aVar = this.tileVersionObserver;
        if (aVar != null) {
            aVar.d();
        }
        this.mapView.onDestroy();
        this.locationClient.unRegisterLocationListener(this);
    }

    @Override // wt.h
    public void onHiddenChanged(boolean z) {
        if (this.baiduMap != null) {
            g(!z);
            this.baiduMap.setMyLocationEnabled(!z);
        }
    }

    @Override // wt.h
    public void onLowMemory() {
    }

    @Override // wt.h
    public void onPause() {
        this.mapView.onPause();
        g(false);
    }

    public void onReceiveLocation(BDLocation bDLocation) {
        if (bDLocation == null || Double.compare(bDLocation.getLatitude(), bDLocation.getLongitude()) == 0) {
            return;
        }
        double latitude = bDLocation.getLatitude();
        double longitude = bDLocation.getLongitude();
        p pVarC = n.c(latitude, longitude);
        Location location = new Location("gps");
        location.setLatitude(pVarC.getLatitude());
        location.setLongitude(pVarC.getLongitude());
        wt.g gVar = this.locationListener;
        if (gVar != null) {
            gVar.a(location);
        }
        if (this.mapConfiguration.m().b(pVarC)) {
            this.baiduMap.setMyLocationData(new MyLocationData.Builder().direction(bDLocation.getDirection()).latitude(latitude).longitude(longitude).accuracy(bDLocation.getRadius()).build());
            if (this.followUser || this.centerOnUserLocation) {
                this.centerOnUserLocation = false;
                centerOnUserLocation();
            }
        }
    }

    @Override // wt.h
    public void onResume() {
        this.mapView.onResume();
        g(true);
    }

    @Override // wt.h
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // wt.h
    public void onStart() {
    }

    @Override // wt.h
    public void onStop() {
    }

    @Override // wt.a
    public void reloadWaitTimes(ws.i iVar, ws.g gVar) {
        if (iVar == null || gVar == null) {
            return;
        }
        this.renderer.p(false);
        this.finderClusterManager.y(gVar);
        this.finderClusterManager.z(iVar);
        this.finderClusterManager.B();
    }

    @Override // wt.a
    public void setFacilities(k0<p, x> k0Var) {
        k0<p, x> k0Var2 = this.facilities;
        if (k0Var2 == null || !k0Var2.equals(k0Var)) {
            this.facilities = k0Var;
            k0.a aVarD = k0.D();
            if (k0Var != null) {
                b2 b2VarH = k0Var.z().h();
                while (b2VarH.hasNext()) {
                    p pVar = (p) b2VarH.next();
                    if (pVar.hasCoordinates()) {
                        LatLng latLng = new LatLng(pVar.getLatitude(), pVar.getLongitude());
                        b2 b2VarH2 = k0Var.H(pVar).h();
                        while (b2VarH2.hasNext()) {
                            aVarD.f(latLng, (x) b2VarH2.next());
                        }
                    }
                }
                this.finderClusterManager.u(aVarD.e());
            }
        }
    }

    @Override // wt.b
    public void setInfoWindowAdapter(wt.a.InterfaceC0143a interfaceC0143a) {
        this.finderClusterManager.v(interfaceC0143a);
    }

    @Override // wt.h
    public void setLocationChangeListener(wt.g gVar) {
        this.locationListener = gVar;
    }

    @Override // wt.b
    public void setMarkerWithInfoWindow(ut.d dVar, View view) {
    }

    @Override // wt.h
    public void setMyLocationEnabled(boolean z) {
        BaiduMap baiduMap = this.baiduMap;
        if (baiduMap != null) {
            baiduMap.setMyLocationEnabled(z);
        }
    }

    @Override // wt.a
    public void setOnFacilitySelectedListener(ut.e eVar) {
        this.finderClusterManager.x(eVar);
    }

    @Override // wt.b
    public void setOnInfoWindowClickListener(wt.a.b bVar) {
        this.finderClusterManager.w(bVar);
    }

    @Override // wt.h
    public void setOnMapClickListener(wt.h.a aVar) {
        this.baiduMap.setOnMapClickListener(new a(aVar));
    }

    @Override // wt.h
    public void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // wt.h
    public void setZoomLevelProvider(wt.h.b bVar) {
        this.zoomLevelProvider = bVar;
    }

    @Override // wt.a
    public void showFacilityPin() {
        this.renderer.p(true);
    }

    @Override // wt.b
    public boolean showLocateMe() {
        return true;
    }

    @Override // wt.h
    public void moveCamera(q qVar, int i) {
        LatLng latLngE = e(qVar.d());
        this.baiduMap.animateMapStatus(MapStatusUpdateFactory.newLatLngBounds(new LatLngBounds.Builder().include(latLngE).include(e(qVar.c())).build(), i, i, i, i));
    }

    @Override // wt.b
    public void centerOnUserLocation(float f) {
        MyLocationData locationData;
        BaiduMap baiduMap = this.baiduMap;
        if (baiduMap == null || (locationData = baiduMap.getLocationData()) == null) {
            return;
        }
        moveCamera(new p(locationData.latitude, locationData.longitude), f);
    }

    @Override // wt.h
    public void moveCamera(q qVar, int i, int i2) {
        LatLng latLngE = e(qVar.d());
        LatLngBounds latLngBoundsBuild = new LatLngBounds.Builder().include(latLngE).include(e(qVar.c())).build();
        this.baiduMap.animateMapStatus(MapStatusUpdateFactory.newLatLngZoom(latLngBoundsBuild.getCenter(), c0.c(qVar, i, i2, this.mapConfiguration.l())));
    }
}
