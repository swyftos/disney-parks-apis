package com.disney.wdpro.wayfindingui.maps.provider.google;

import android.content.Context;
import android.graphics.Color;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.e0;
import com.disney.wdpro.facilityui.maps.r;
import com.disney.wdpro.facilityui.util.a0;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.Circle;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolygonOptions;
import com.google.android.gms.maps.model.Polyline;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.TileOverlayOptions;
import com.google.common.base.s;
import com.google.common.collect.q1;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes30.dex */
public class c implements t90.c {
    public static final int LOCATION_UPDATE_INTERVAL = 5000;
    public static final String MAP_LISTENER_TAG = "MapListenerTag";
    public static final float MIN_DISTANCE_METERS = 2.0f;
    private final com.disney.wdpro.analytics.k analyticsHelper;
    private final Context context;
    private boolean drawPathBounds;

    @Inject
    public com.disney.wdpro.commons.monitor.l locationMonitor;
    private final r mapConfiguration;
    private MapView mapView;
    private final fp.a tileProvider;
    private com.disney.wdpro.wayfindingui.manager.b wayfindingConfig;
    private com.disney.wdpro.facilityui.maps.provider.h.b zoomLevelProvider;
    private com.google.common.base.p<q> currentLocation = com.google.common.base.p.a();
    private List<Polyline> polylines = q1.i();
    private List<Marker> turnByTurnMarkers = q1.i();
    private List<Circle> circles = q1.i();

    class a implements OnMapReadyCallback {
        final /* synthetic */ q val$marker;
        final /* synthetic */ com.disney.wdpro.commons.utils.p val$position;

        a(q qVar, com.disney.wdpro.commons.utils.p pVar) {
            this.val$marker = qVar;
            this.val$position = pVar;
        }

        @Override // com.google.android.gms.maps.OnMapReadyCallback
        public void onMapReady(GoogleMap googleMap) {
            if (this.val$marker != null) {
                this.val$marker.marker.setPosition(new LatLng(this.val$position.getLatitude(), this.val$position.getLongitude()));
            }
        }
    }

    class b implements OnMapReadyCallback {
        final /* synthetic */ q val$markerWrapper;
        final /* synthetic */ float val$orientation;

        b(q qVar, float f) {
            this.val$markerWrapper = qVar;
            this.val$orientation = f;
        }

        @Override // com.google.android.gms.maps.OnMapReadyCallback
        public void onMapReady(GoogleMap googleMap) {
            q qVar = this.val$markerWrapper;
            if (qVar != null) {
                com.disney.wdpro.wayfindingui.maps.provider.google.a.m(qVar.marker, this.val$orientation);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.wayfindingui.maps.provider.google.c$c, reason: collision with other inner class name */
    class C0006c implements OnMapReadyCallback {
        final /* synthetic */ boolean val$adjustForPin;
        final /* synthetic */ com.disney.wdpro.commons.utils.q val$bounds;
        final /* synthetic */ int val$mapHeight;
        final /* synthetic */ int val$mapWidth;

        C0006c(com.disney.wdpro.commons.utils.q qVar, int i, int i2, boolean z) {
            this.val$bounds = qVar;
            this.val$mapHeight = i;
            this.val$mapWidth = i2;
            this.val$adjustForPin = z;
        }

        @Override // com.google.android.gms.maps.OnMapReadyCallback
        public void onMapReady(GoogleMap googleMap) {
            c.this.u(this.val$bounds, this.val$mapHeight, this.val$mapWidth, this.val$adjustForPin, googleMap);
        }
    }

    class d implements OnMapReadyCallback {
        final /* synthetic */ q val$currentLocation;

        class a implements GoogleMap.OnMarkerClickListener {
            a() {
            }

            @Override // com.google.android.gms.maps.GoogleMap.OnMarkerClickListener
            public boolean onMarkerClick(Marker marker) {
                q qVar = d.this.val$currentLocation;
                if (qVar == null) {
                    return true;
                }
                qVar.c();
                return true;
            }
        }

        d(q qVar) {
            this.val$currentLocation = qVar;
        }

        @Override // com.google.android.gms.maps.OnMapReadyCallback
        public void onMapReady(GoogleMap googleMap) {
            googleMap.setOnMarkerClickListener(new a());
        }
    }

    class e implements OnMapReadyCallback {
        final /* synthetic */ GoogleMap.InfoWindowAdapter val$fakeInfoWindowAdapter;

        e(GoogleMap.InfoWindowAdapter infoWindowAdapter) {
            this.val$fakeInfoWindowAdapter = infoWindowAdapter;
        }

        @Override // com.google.android.gms.maps.OnMapReadyCallback
        public void onMapReady(GoogleMap googleMap) {
            googleMap.setInfoWindowAdapter(this.val$fakeInfoWindowAdapter);
        }
    }

    class f implements OnMapReadyCallback {
        final /* synthetic */ t90.c.a val$onMapLoadedCallback;

        class a implements GoogleMap.OnMapLoadedCallback {
            a() {
            }

            @Override // com.google.android.gms.maps.GoogleMap.OnMapLoadedCallback
            public void onMapLoaded() {
                f.this.val$onMapLoadedCallback.onMapLoaded();
            }
        }

        f(t90.c.a aVar) {
            this.val$onMapLoadedCallback = aVar;
        }

        @Override // com.google.android.gms.maps.OnMapReadyCallback
        public void onMapReady(GoogleMap googleMap) {
            googleMap.setOnMapLoadedCallback(new a());
        }
    }

    class g implements OnMapReadyCallback {
        final /* synthetic */ int val$destinationIcon;
        final /* synthetic */ boolean val$isMapPreview;
        final /* synthetic */ int val$originIcon;
        final /* synthetic */ com.disney.wdpro.wayfinding.model.d val$route;

        g(com.disney.wdpro.wayfinding.model.d dVar, int i, int i2, boolean z) {
            this.val$route = dVar;
            this.val$originIcon = i;
            this.val$destinationIcon = i2;
            this.val$isMapPreview = z;
        }

        @Override // com.google.android.gms.maps.OnMapReadyCallback
        public void onMapReady(GoogleMap googleMap) {
            c.this.j();
            c.this.v(this.val$route, this.val$originIcon, this.val$destinationIcon, this.val$isMapPreview, googleMap);
        }
    }

    class h implements OnMapReadyCallback {
        final /* synthetic */ int val$drawable;
        final /* synthetic */ com.disney.wdpro.commons.utils.p val$position;

        h(com.disney.wdpro.commons.utils.p pVar, int i) {
            this.val$position = pVar;
            this.val$drawable = i;
        }

        @Override // com.google.android.gms.maps.OnMapReadyCallback
        public void onMapReady(GoogleMap googleMap) {
            c cVar = c.this;
            cVar.x(googleMap.addMarker(cVar.y(this.val$position, this.val$drawable)));
        }
    }

    class i implements OnMapReadyCallback {
        final /* synthetic */ boolean val$enable;

        i(boolean z) {
            this.val$enable = z;
        }

        @Override // com.google.android.gms.maps.OnMapReadyCallback
        public void onMapReady(GoogleMap googleMap) {
            googleMap.getUiSettings().setMyLocationButtonEnabled(this.val$enable);
            googleMap.getUiSettings().setZoomControlsEnabled(this.val$enable);
        }
    }

    class j implements OnMapReadyCallback {
        final /* synthetic */ boolean val$enable;

        j(boolean z) {
            this.val$enable = z;
        }

        @Override // com.google.android.gms.maps.OnMapReadyCallback
        public void onMapReady(GoogleMap googleMap) {
            googleMap.getUiSettings().setAllGesturesEnabled(this.val$enable);
        }
    }

    class k implements OnMapReadyCallback {
        final /* synthetic */ boolean val$hidden;

        k(boolean z) {
            this.val$hidden = z;
        }

        @Override // com.google.android.gms.maps.OnMapReadyCallback
        public void onMapReady(GoogleMap googleMap) {
            if (this.val$hidden) {
                googleMap.setMyLocationEnabled(false);
            } else {
                googleMap.setMyLocationEnabled(true);
            }
        }
    }

    class l implements OnMapReadyCallback {
        final /* synthetic */ com.disney.wdpro.commons.utils.q val$bounds;

        l(com.disney.wdpro.commons.utils.q qVar) {
            this.val$bounds = qVar;
        }

        @Override // com.google.android.gms.maps.OnMapReadyCallback
        public void onMapReady(GoogleMap googleMap) {
            s.s(this.val$bounds);
            googleMap.addPolyline(new PolylineOptions().add(a0.b(this.val$bounds.c())).add(new LatLng(this.val$bounds.d().getLatitude(), this.val$bounds.c().getLongitude())).add(a0.b(this.val$bounds.d())).add(new LatLng(this.val$bounds.c().getLatitude(), this.val$bounds.d().getLongitude())).add(a0.b(this.val$bounds.c())).color(-65536).zIndex(1000.0f));
        }
    }

    class m implements OnMapReadyCallback {
        final /* synthetic */ com.disney.wdpro.commons.utils.p val$center;
        final /* synthetic */ float val$zoom;

        m(com.disney.wdpro.commons.utils.p pVar, float f) {
            this.val$center = pVar;
            this.val$zoom = f;
        }

        @Override // com.google.android.gms.maps.OnMapReadyCallback
        public void onMapReady(GoogleMap googleMap) {
            googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(a0.b(this.val$center), this.val$zoom));
        }
    }

    class n implements OnMapReadyCallback {
        n() {
        }

        @Override // com.google.android.gms.maps.OnMapReadyCallback
        public void onMapReady(GoogleMap googleMap) {
            Location locationC = c.this.locationMonitor.c(true);
            if (locationC != null) {
                googleMap.animateCamera(CameraUpdateFactory.newLatLng(new LatLng(locationC.getLatitude(), locationC.getLongitude())));
            }
        }
    }

    class o implements OnMapReadyCallback {
        final /* synthetic */ boolean val$enabled;

        o(boolean z) {
            this.val$enabled = z;
        }

        @Override // com.google.android.gms.maps.OnMapReadyCallback
        public void onMapReady(GoogleMap googleMap) {
            googleMap.setMyLocationEnabled(this.val$enabled);
        }
    }

    class p implements OnMapReadyCallback {
        final /* synthetic */ com.disney.wdpro.facilityui.maps.provider.h.a val$listener;

        class a implements GoogleMap.OnMapClickListener {
            a() {
            }

            @Override // com.google.android.gms.maps.GoogleMap.OnMapClickListener
            public void onMapClick(LatLng latLng) {
                p.this.val$listener.a(new com.disney.wdpro.commons.utils.p(latLng.latitude, latLng.longitude));
            }
        }

        p(com.disney.wdpro.facilityui.maps.provider.h.a aVar) {
            this.val$listener = aVar;
        }

        @Override // com.google.android.gms.maps.OnMapReadyCallback
        public void onMapReady(GoogleMap googleMap) {
            googleMap.setOnMapClickListener(new a());
        }
    }

    public static class q implements ep.d {
        private final Marker marker;

        public void a() {
            this.marker.hideInfoWindow();
        }

        public boolean b() {
            return this.marker.isInfoWindowShown();
        }

        public void c() {
            this.marker.showInfoWindow();
        }

        private q(Marker marker) {
            this.marker = marker;
        }
    }

    @Inject
    public c(r rVar, fp.a aVar, com.disney.wdpro.analytics.k kVar, Context context, com.disney.wdpro.wayfindingui.manager.b bVar) {
        this.mapConfiguration = rVar;
        this.analyticsHelper = kVar;
        this.context = context;
        this.tileProvider = aVar;
        this.wayfindingConfig = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(com.disney.wdpro.commons.utils.q qVar, int i2, int i3, boolean z, GoogleMap googleMap) {
        if (this.mapView.getHeight() > 0) {
            LatLng latLng = new LatLng(qVar.c().getLatitude(), qVar.c().getLongitude());
            LatLng latLng2 = new LatLng(qVar.d().getLatitude(), qVar.d().getLongitude());
            if (this.drawPathBounds) {
                googleMap.addPolygon(new PolygonOptions().add(latLng, new LatLng(qVar.c().getLatitude(), qVar.d().getLongitude()), latLng2, new LatLng(qVar.d().getLatitude(), qVar.c().getLongitude())).strokeColor(-65536).fillColor(Color.parseColor("#88FF0000")));
            }
            com.disney.wdpro.wayfindingui.maps.provider.google.a.e(googleMap, latLng, latLng2, (int) this.mapConfiguration.getMaxZoom(), i2, i3, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(com.disney.wdpro.wayfinding.model.d dVar, int i2, int i3, boolean z, GoogleMap googleMap) {
        this.polylines = com.disney.wdpro.wayfindingui.maps.provider.google.a.h(dVar, this.context, googleMap);
        List<Marker> listI = z ? q1.i() : com.disney.wdpro.wayfindingui.maps.provider.google.a.d(dVar, googleMap);
        this.turnByTurnMarkers = listI;
        listI.addAll(com.disney.wdpro.wayfindingui.maps.provider.google.a.c(this.context, googleMap, dVar));
        this.wayfindingConfig.f();
        LatLng latLng = new LatLng(dVar.h().m().lat, dVar.h().m().lng);
        LatLng latLng2 = new LatLng(dVar.i().e().lat, dVar.i().e().lng);
        this.turnByTurnMarkers.add(com.disney.wdpro.wayfindingui.maps.provider.google.a.b(latLng, r90.d.end_start_pin, googleMap));
        this.turnByTurnMarkers.add(com.disney.wdpro.wayfindingui.maps.provider.google.a.b(latLng2, r90.d.end_start_pin, googleMap));
        if (i2 != 0) {
            this.turnByTurnMarkers.add(com.disney.wdpro.wayfindingui.maps.provider.google.a.a(this.context, latLng, i2, googleMap));
        }
        if (i3 != 0) {
            this.turnByTurnMarkers.add(com.disney.wdpro.wayfindingui.maps.provider.google.a.a(this.context, latLng2, i3, googleMap));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(GoogleMap googleMap) {
        googleMap.setMapType(0);
        googleMap.getUiSettings().setZoomControlsEnabled(false);
        googleMap.getUiSettings().setScrollGesturesEnabled(false);
        googleMap.getUiSettings().setZoomGesturesEnabled(true);
        googleMap.getUiSettings().setRotateGesturesEnabled(false);
        googleMap.getUiSettings().setTiltGesturesEnabled(false);
        googleMap.getUiSettings().setCompassEnabled(false);
        googleMap.getUiSettings().setIndoorLevelPickerEnabled(false);
        googleMap.getUiSettings().setMyLocationButtonEnabled(false);
        googleMap.getUiSettings().setMapToolbarEnabled(false);
        googleMap.setMyLocationEnabled(this.wayfindingConfig.d());
        TileOverlayOptions tileOverlayOptionsTileProvider = new TileOverlayOptions().tileProvider(this.tileProvider);
        tileOverlayOptionsTileProvider.fadeIn(false);
        googleMap.addTileOverlay(tileOverlayOptionsTileProvider);
        com.disney.wdpro.facilityui.maps.pins.google.c cVar = new com.disney.wdpro.facilityui.maps.pins.google.c(this.analyticsHelper, this.context, googleMap, this.mapConfiguration);
        googleMap.setOnCameraIdleListener(cVar);
        googleMap.setOnMarkerClickListener(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(Marker marker) {
        if (marker == null) {
            this.currentLocation = com.google.common.base.p.a();
        } else {
            this.currentLocation = com.google.common.base.p.e(new q(marker));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MarkerOptions y(com.disney.wdpro.commons.utils.p pVar, int i2) {
        return new MarkerOptions().position(new LatLng(pVar.getLatitude(), pVar.getLongitude())).flat(true).anchor(0.5f, 0.5f).icon(BitmapDescriptorFactory.fromResource(i2)).draggable(false);
    }

    @Override // t90.c
    public void a(com.disney.wdpro.commons.utils.q qVar, int i2, int i3, boolean z) {
        this.mapView.getMapAsync(new C0006c(qVar, i2, i3, z));
    }

    @Override // t90.c
    public void c(com.disney.wdpro.wayfinding.model.d dVar, int i2, int i3, boolean z) {
        this.mapView.getMapAsync(new g(dVar, i2, i3, z));
    }

    public void centerOnUserLocation() {
        this.mapView.getMapAsync(new n());
    }

    @Override // t90.c
    public void d(q qVar, float f2) {
        this.mapView.getMapAsync(new b(qVar, f2));
    }

    public void displayBounds(com.disney.wdpro.commons.utils.q qVar) {
        this.mapView.getMapAsync(new l(qVar));
    }

    @Override // t90.c
    public void e(q qVar) {
        this.mapView.getMapAsync(new d(qVar));
    }

    @Override // t90.c
    public void f(t90.c.a aVar) {
        this.mapView.getMapAsync(new f(aVar));
    }

    @Override // t90.c
    public void h(boolean z) {
        this.mapView.getMapAsync(new i(z));
    }

    @Override // t90.c
    public void i(com.disney.wdpro.commons.utils.p pVar, int i2) {
        if (pVar == null) {
            return;
        }
        this.mapView.getMapAsync(new h(pVar, i2));
    }

    @Override // t90.c
    public void j() {
        Iterator<Polyline> it = this.polylines.iterator();
        while (it.hasNext()) {
            it.next().remove();
        }
        Iterator<Marker> it2 = this.turnByTurnMarkers.iterator();
        while (it2.hasNext()) {
            it2.next().remove();
        }
        Iterator<Circle> it3 = this.circles.iterator();
        while (it3.hasNext()) {
            it3.next().remove();
        }
        this.polylines.clear();
        this.turnByTurnMarkers.clear();
        this.circles.clear();
    }

    @Override // t90.c
    public void l(GoogleMap.InfoWindowAdapter infoWindowAdapter) {
        this.mapView.getMapAsync(new e(infoWindowAdapter));
    }

    @Override // t90.c
    public com.google.common.base.p<q> m() {
        return this.currentLocation;
    }

    public int mapLayoutResourceId() {
        return r90.h.fragment_map;
    }

    public void moveCamera(com.disney.wdpro.commons.utils.p pVar, float f2) {
        this.mapView.getMapAsync(new m(pVar, f2));
    }

    @Override // t90.c
    public void n(boolean z) {
        this.mapView.getMapAsync(new j(z));
    }

    @Override // t90.c
    public void o(boolean z) {
        this.drawPathBounds = z;
    }

    public void onCreate(Bundle bundle, View view, e0 e0Var) {
        MapView mapView = (MapView) view.findViewById(r90.f.map_view);
        this.mapView = mapView;
        mapView.onCreate(bundle);
        this.drawPathBounds = false;
        this.locationMonitor.c(true);
        this.mapView.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.wayfindingui.maps.provider.google.b
            @Override // com.google.android.gms.maps.OnMapReadyCallback
            public final void onMapReady(GoogleMap googleMap) {
                this.a.w(googleMap);
            }
        });
    }

    public void onDestroy() {
        try {
            MapView mapView = this.mapView;
            if (mapView != null) {
                mapView.onDestroy();
            }
        } catch (NullPointerException unused) {
        }
    }

    public void onHiddenChanged(boolean z) {
        this.mapView.getMapAsync(new k(z));
    }

    public void onLowMemory() {
        MapView mapView = this.mapView;
        if (mapView != null) {
            mapView.onLowMemory();
        }
    }

    public void onPause() {
        try {
            MapView mapView = this.mapView;
            if (mapView != null) {
                mapView.onPause();
                this.locationMonitor.e(MAP_LISTENER_TAG);
            }
        } catch (NullPointerException unused) {
        }
    }

    public void onResume() {
        MapView mapView = this.mapView;
        if (mapView != null) {
            mapView.onResume();
            this.locationMonitor.d(5000L, 2.0f, MAP_LISTENER_TAG, false);
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        this.mapView.onSaveInstanceState(bundle);
    }

    @Override // t90.c
    public void p(q qVar, com.disney.wdpro.commons.utils.p pVar) {
        this.mapView.getMapAsync(new a(qVar, pVar));
    }

    public void setLocationChangeListener(com.disney.wdpro.facilityui.maps.provider.g gVar) {
    }

    public void setMyLocationEnabled(boolean z) {
        this.mapView.getMapAsync(new o(z));
    }

    public void setOnMapClickListener(com.disney.wdpro.facilityui.maps.provider.h.a aVar) {
        this.mapView.getMapAsync(new p(aVar));
    }
}
