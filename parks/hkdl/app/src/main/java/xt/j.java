package xt;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.e0;
import bp.p;
import bp.q;
import com.baidu.location.BDLocation;
import com.baidu.location.BDLocationListener;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationClientOption;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.MapPoi;
import com.baidu.mapapi.map.MapStatusUpdate;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.map.MyLocationConfiguration;
import com.baidu.mapapi.map.MyLocationData;
import com.baidu.mapapi.map.PolylineOptions;
import com.baidu.mapapi.map.TextureMapView;
import com.baidu.mapapi.map.TileOverlayOptions;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facilityui.maps.r;
import com.google.common.collect.b2;
import com.google.common.collect.k0;
import gu.c0;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ls.j2;
import ls.l2;
import ts.MapPinModel;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B9\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020\u001c2\b\u0010#\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u001cH\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u001cH\u0016¢\u0006\u0004\b(\u0010'J\u000f\u0010)\u001a\u00020\u001cH\u0016¢\u0006\u0004\b)\u0010'J\u000f\u0010*\u001a\u00020\u001cH\u0016¢\u0006\u0004\b*\u0010'J\u000f\u0010+\u001a\u00020\u001cH\u0016¢\u0006\u0004\b+\u0010'J\u000f\u0010,\u001a\u00020\u001cH\u0016¢\u0006\u0004\b,\u0010'J/\u00102\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\u0006\u00100\u001a\u00020-2\u0006\u00101\u001a\u00020-H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u001f\u0010:\u001a\u00020\u001c2\u0006\u00107\u001a\u00020\u00112\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b:\u0010;J\u001f\u0010:\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u0002042\u0006\u0010<\u001a\u00020-H\u0016¢\u0006\u0004\b:\u0010=J'\u0010:\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u0002042\u0006\u0010>\u001a\u00020-2\u0006\u0010?\u001a\u00020-H\u0016¢\u0006\u0004\b:\u0010@J\u0017\u0010B\u001a\u00020\u001c2\u0006\u0010A\u001a\u00020\u001fH\u0016¢\u0006\u0004\bB\u0010\"J\u000f\u0010C\u001a\u00020\u001cH\u0016¢\u0006\u0004\bC\u0010'J\u0017\u0010E\u001a\u00020\u001c2\u0006\u0010D\u001a\u00020\u001fH\u0016¢\u0006\u0004\bE\u0010\"J\u0017\u0010F\u001a\u00020\u001c2\u0006\u0010D\u001a\u00020\u001fH\u0004¢\u0006\u0004\bF\u0010\"J+\u0010K\u001a\u00020\u001c2\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020H0G2\u0006\u0010J\u001a\u00020\u001fH\u0016¢\u0006\u0004\bK\u0010LJ%\u0010P\u001a\u00020\u001c2\u0014\u0010O\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0N\u0018\u00010MH\u0016¢\u0006\u0004\bP\u0010QJ\u0019\u0010S\u001a\u00020\u001c2\b\u0010O\u001a\u0004\u0018\u00010RH\u0016¢\u0006\u0004\bS\u0010TJ\u0019\u0010W\u001a\u00020\u001c2\b\u0010V\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\bW\u0010XJ\u0019\u0010[\u001a\u00020\u001c2\b\u0010Z\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0004\b[\u0010\\J\u000f\u0010^\u001a\u00020]H\u0016¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020-H\u0016¢\u0006\u0004\b`\u0010aJ\u000f\u0010b\u001a\u00020-H\u0016¢\u0006\u0004\bb\u0010aJ#\u0010f\u001a\u00020\u001c2\b\u0010d\u001a\u0004\u0018\u00010c2\b\u0010e\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\bf\u0010gJ\u0019\u0010j\u001a\u00020\u001c2\b\u0010i\u001a\u0004\u0018\u00010hH\u0016¢\u0006\u0004\bj\u0010kJ\u0019\u0010m\u001a\u00020\u001c2\b\u0010O\u001a\u0004\u0018\u00010lH\u0016¢\u0006\u0004\bm\u0010nJ\u0019\u0010q\u001a\u00020\u001c2\b\u0010p\u001a\u0004\u0018\u00010oH\u0016¢\u0006\u0004\bq\u0010rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010sR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010tR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010uR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010vR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010wR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010xR\u0014\u0010y\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010|\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0019\u0010\u007f\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001c\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001b\u0010\u0084\u0001\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R'\u0010\u0086\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020H\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0017\u0010B\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bB\u0010\u0088\u0001R\u0017\u0010C\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bC\u0010\u0088\u0001R\u001b\u0010\u0089\u0001\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001c\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001a\u0010\u008f\u0001\u001a\u00030\u008e\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001c\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001¨\u0006\u0094\u0001"}, d2 = {"Lxt/j;", "Lwt/k;", "Lcom/baidu/location/BDLocationListener;", "Lcom/disney/wdpro/facilityui/maps/r;", "mapConfiguration", "Lzt/a;", "tileProvider", "Lqm/j;", "analyticsHelper", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lut/a;", "clusterRendererHelper", "<init>", "(Lcom/disney/wdpro/facilityui/maps/r;Lzt/a;Lqm/j;Landroid/content/Context;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lut/a;)V", "Lbp/p;", "bounds", "Lcom/baidu/mapapi/model/LatLng;", "e", "(Lbp/p;)Lcom/baidu/mapapi/model/LatLng;", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "view", "Landroidx/lifecycle/e0;", "lifecycleOwner", "", "onCreate", "(Landroid/os/Bundle;Landroid/view/View;Landroidx/lifecycle/e0;)V", "", "hidden", "onHiddenChanged", "(Z)V", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "onStart", "()V", "onStop", "onPause", "onResume", "onDestroy", "onLowMemory", "", "left", "top", "right", "bottom", "setPadding", "(IIII)V", "Lbp/q;", "displayBounds", "(Lbp/q;)V", "center", "", "zoom", "moveCamera", "(Lbp/p;F)V", "padding", "(Lbp/q;I)V", "width", "height", "(Lbp/q;II)V", "follow", "followUser", "centerOnUserLocation", "enabled", "setMyLocationEnabled", "g", "Lcom/google/common/collect/k0;", "Lts/o;", "mapItems", "clearPinCacheBeforeUpdate", "b", "(Lcom/google/common/collect/k0;Z)V", "Lms/l;", "Lut/c;", "listener", "a", "(Lms/l;)V", "Lwt/h$a;", "setOnMapClickListener", "(Lwt/h$a;)V", "Lwt/a$a;", "infoWindowAdapter", "setInfoWindowAdapter", "(Lwt/a$a;)V", "Lwt/a$b;", "onInfoWindowClickListener", "setOnInfoWindowClickListener", "(Lwt/a$b;)V", "Landroid/view/ViewGroup;", "getMapView", "()Landroid/view/ViewGroup;", "detailMapResourceId", "()I", "mapLayoutResourceId", "Lut/d;", "marker", "infoWindow", "setMarkerWithInfoWindow", "(Lut/d;Landroid/view/View;)V", "Lcom/baidu/location/BDLocation;", "location", "onReceiveLocation", "(Lcom/baidu/location/BDLocation;)V", "Lwt/g;", "setLocationChangeListener", "(Lwt/g;)V", "Lwt/h$b;", "provider", "setZoomLevelProvider", "(Lwt/h$b;)V", "Lcom/disney/wdpro/facilityui/maps/r;", "Lzt/a;", "Lqm/j;", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lut/a;", "CACHE_SIZE", "I", "Lvt/n;", "finderClusterManager", "Lvt/n;", "Lvt/p;", "renderer", "Lvt/p;", "Lcom/baidu/location/LocationClient;", "locationClient", "Lcom/baidu/location/LocationClient;", "locationListener", "Lwt/g;", "facilities", "Lcom/google/common/collect/k0;", "Z", "zoomLevelProvider", "Lwt/h$b;", "Lcom/baidu/mapapi/map/BaiduMap;", "baiduMap", "Lcom/baidu/mapapi/map/BaiduMap;", "Lcom/baidu/mapapi/map/TextureMapView;", "mapView", "Lcom/baidu/mapapi/map/TextureMapView;", "Lyt/a;", "tileVersionObserver", "Lyt/a;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class j implements wt.k, BDLocationListener {
    private final int CACHE_SIZE;
    private final qm.j analyticsHelper;
    private BaiduMap baiduMap;
    private boolean centerOnUserLocation;
    private final ut.a clusterRendererHelper;
    private final Context context;
    private k0<p, MapPinModel> facilities;
    private vt.n finderClusterManager;
    private boolean followUser;
    private final LiveConfigurations liveConfigurations;
    private LocationClient locationClient;
    private wt.g locationListener;
    private final r mapConfiguration;
    private TextureMapView mapView;
    private vt.p renderer;
    private final zt.a tileProvider;
    private yt.a tileVersionObserver;
    private wt.h.b zoomLevelProvider;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"xt/j$a", "Lcom/baidu/mapapi/map/BaiduMap$OnMapClickListener;", "Lcom/baidu/mapapi/model/LatLng;", "latLng", "", "onMapClick", "(Lcom/baidu/mapapi/model/LatLng;)V", "Lcom/baidu/mapapi/map/MapPoi;", "mapPoi", "onMapPoiClick", "(Lcom/baidu/mapapi/map/MapPoi;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements BaiduMap.OnMapClickListener {
        final /* synthetic */ wt.h.a $listener;

        a(wt.h.a aVar) {
            this.$listener = aVar;
        }

        public void onMapClick(LatLng latLng) {
            Intrinsics.checkNotNullParameter(latLng, "latLng");
            vt.n nVar = j.this.finderClusterManager;
            if (nVar != null) {
                nVar.t(latLng);
            }
            wt.h.a aVar = this.$listener;
            if (aVar != null) {
                aVar.a(new p(latLng.latitude, latLng.longitude));
            }
        }

        public void onMapPoiClick(MapPoi mapPoi) {
            Intrinsics.checkNotNullParameter(mapPoi, "mapPoi");
        }
    }

    @Inject
    public j(r rVar, zt.a aVar, qm.j jVar, Context context, LiveConfigurations liveConfigurations, ut.a aVar2) {
        Intrinsics.checkNotNullParameter(rVar, "mapConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "tileProvider");
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(aVar2, "clusterRendererHelper");
        this.mapConfiguration = rVar;
        this.tileProvider = aVar;
        this.analyticsHelper = jVar;
        this.context = context;
        this.liveConfigurations = liveConfigurations;
        this.clusterRendererHelper = aVar2;
        this.CACHE_SIZE = 419430400;
    }

    private final LatLng e(p bounds) {
        return new LatLng(bounds.getLatitude(), bounds.getLongitude());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(j jVar, String str) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        jVar.tileProvider.a(jVar.mapConfiguration.n());
        BaiduMap baiduMap = jVar.baiduMap;
        if (baiduMap != null) {
            baiduMap.clear();
        }
        TileOverlayOptions tileOverlayOptions = new TileOverlayOptions();
        tileOverlayOptions.tileProvider(jVar.tileProvider).setMaxTileTmp(jVar.CACHE_SIZE);
        BaiduMap baiduMap2 = jVar.baiduMap;
        if (baiduMap2 != null) {
            baiduMap2.addTileLayer(tileOverlayOptions);
        }
    }

    @Override // wt.k
    public void a(ms.l<ut.c<MapPinModel>> listener) {
        vt.n nVar = this.finderClusterManager;
        if (nVar != null) {
            nVar.y(listener);
        }
    }

    @Override // wt.k
    public void b(k0<p, MapPinModel> mapItems, boolean clearPinCacheBeforeUpdate) {
        vt.p pVar;
        Intrinsics.checkNotNullParameter(mapItems, "mapItems");
        k0<p, MapPinModel> k0Var = this.facilities;
        if (k0Var == null || !Intrinsics.areEqual(k0Var, mapItems)) {
            this.facilities = mapItems;
            k0.a aVarD = k0.D();
            k0<p, MapPinModel> k0Var2 = this.facilities;
            if (k0Var2 != null) {
                b2 b2VarH = k0Var2.z().h();
                Intrinsics.checkNotNullExpressionValue(b2VarH, "iterator(...)");
                while (b2VarH.hasNext()) {
                    p pVar2 = (p) b2VarH.next();
                    if (pVar2.hasCoordinates()) {
                        LatLng latLng = new LatLng(pVar2.getLatitude(), pVar2.getLongitude());
                        b2 b2VarH2 = k0Var2.H(pVar2).h();
                        Intrinsics.checkNotNullExpressionValue(b2VarH2, "iterator(...)");
                        while (b2VarH2.hasNext()) {
                            aVarD.f(latLng, (MapPinModel) b2VarH2.next());
                        }
                    }
                }
                if (clearPinCacheBeforeUpdate && (pVar = this.renderer) != null) {
                    pVar.p();
                }
                vt.n nVar = this.finderClusterManager;
                Intrinsics.checkNotNull(nVar);
                nVar.v(aVarD.e());
            }
        }
    }

    @Override // wt.h
    public void centerOnUserLocation() {
        BaiduMap baiduMap = this.baiduMap;
        MyLocationData locationData = baiduMap != null ? baiduMap.getLocationData() : null;
        if (locationData == null) {
            this.centerOnUserLocation = true;
            return;
        }
        MapStatusUpdate mapStatusUpdateNewLatLng = MapStatusUpdateFactory.newLatLng(new LatLng(locationData.latitude, locationData.longitude));
        BaiduMap baiduMap2 = this.baiduMap;
        Intrinsics.checkNotNull(baiduMap2);
        baiduMap2.animateMapStatus(mapStatusUpdateNewLatLng);
    }

    @Override // wt.b
    public int detailMapResourceId() {
        return l2.baidu_detail_map;
    }

    @Override // wt.h
    public void displayBounds(q bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        com.google.common.base.p.s(bounds);
        if (this.baiduMap == null) {
            bounds.toString();
            return;
        }
        p pVarC = bounds.c();
        p pVarD = bounds.d();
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
        PolylineOptions polylineOptionsPoints = new PolylineOptions().width(5).color(-65536).points(arrayList);
        Intrinsics.checkNotNullExpressionValue(polylineOptionsPoints, "points(...)");
        BaiduMap baiduMap = this.baiduMap;
        Intrinsics.checkNotNull(baiduMap);
        baiduMap.addOverlay(polylineOptionsPoints);
    }

    @Override // wt.k
    public void followUser(boolean follow) {
        this.followUser = follow;
    }

    protected final void g(boolean enabled) {
        LocationClient locationClient;
        if (!enabled) {
            LocationClient locationClient2 = this.locationClient;
            if (locationClient2 != null) {
                locationClient2.stop();
                return;
            }
            return;
        }
        LocationClient locationClient3 = this.locationClient;
        if (locationClient3 == null || locationClient3.isStarted() || (locationClient = this.locationClient) == null) {
            return;
        }
        locationClient.start();
    }

    @Override // wt.h
    public ViewGroup getMapView() {
        TextureMapView textureMapView = this.mapView;
        if (textureMapView != null) {
            return textureMapView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mapView");
        return null;
    }

    @Override // wt.h
    public int mapLayoutResourceId() {
        return l2.fragment_baidumap;
    }

    @Override // wt.h
    public void moveCamera(p center, float zoom) {
        Intrinsics.checkNotNullParameter(center, "center");
        MapStatusUpdate mapStatusUpdateNewLatLngZoom = MapStatusUpdateFactory.newLatLngZoom(new LatLng(center.getLatitude(), center.getLongitude()), zoom);
        BaiduMap baiduMap = this.baiduMap;
        Intrinsics.checkNotNull(baiduMap);
        baiduMap.animateMapStatus(mapStatusUpdateNewLatLngZoom);
    }

    @Override // wt.h
    public void onCreate(Bundle savedInstanceState, View view, e0 lifecycleOwner) {
        Intrinsics.checkNotNull(view);
        TextureMapView textureMapViewFindViewById = view.findViewById(j2.map_view);
        Intrinsics.checkNotNull(textureMapViewFindViewById, "null cannot be cast to non-null type com.baidu.mapapi.map.TextureMapView");
        TextureMapView textureMapView = textureMapViewFindViewById;
        this.mapView = textureMapView;
        if (textureMapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            textureMapView = null;
        }
        textureMapView.showZoomControls(false);
        TextureMapView textureMapView2 = this.mapView;
        if (textureMapView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            textureMapView2 = null;
        }
        textureMapView2.showScaleControl(false);
        TextureMapView textureMapView3 = this.mapView;
        if (textureMapView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            textureMapView3 = null;
        }
        this.baiduMap = textureMapView3.getMap();
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        builder.include(new LatLng(this.mapConfiguration.d().c().getLatitude(), this.mapConfiguration.d().c().getLongitude()));
        builder.include(new LatLng(this.mapConfiguration.d().d().getLatitude(), this.mapConfiguration.d().d().getLongitude()));
        BaiduMap baiduMap = this.baiduMap;
        if (baiduMap != null) {
            baiduMap.getUiSettings().setRotateGesturesEnabled(false);
            baiduMap.getUiSettings().setCompassEnabled(false);
            baiduMap.getUiSettings().setOverlookingGesturesEnabled(false);
            baiduMap.setMapType(3);
            baiduMap.setMaxAndMinZoomLevel(this.mapConfiguration.getMaxZoom(), this.mapConfiguration.getMinZoom());
            baiduMap.showMapPoi(false);
            baiduMap.setMapStatusLimits(builder.build());
        }
        double dK = this.mapConfiguration.k();
        double dJ = this.mapConfiguration.j();
        ExperienceInfo.DefaultLocation defaultLocation = this.liveConfigurations.getDefaultLocation();
        if (c0.f(defaultLocation)) {
            Intrinsics.checkNotNull(defaultLocation);
            String latitude = defaultLocation.getLatitude();
            Intrinsics.checkNotNull(latitude);
            dK = Double.parseDouble(latitude);
            String longitude = defaultLocation.getLongitude();
            Intrinsics.checkNotNull(longitude);
            dJ = Double.parseDouble(longitude);
        }
        LatLng latLng = new LatLng(dK, dJ);
        wt.h.b bVar = this.zoomLevelProvider;
        float zoomLevel = bVar != null ? bVar.getZoomLevel() : this.mapConfiguration.l();
        BaiduMap baiduMap2 = this.baiduMap;
        if (baiduMap2 != null) {
            baiduMap2.setMapStatus(MapStatusUpdateFactory.newLatLngZoom(latLng, zoomLevel));
        }
        TileOverlayOptions tileOverlayOptions = new TileOverlayOptions();
        tileOverlayOptions.tileProvider(this.tileProvider).setMaxTileTmp(this.CACHE_SIZE);
        BaiduMap baiduMap3 = this.baiduMap;
        if (baiduMap3 != null) {
            baiduMap3.addTileLayer(tileOverlayOptions);
        }
        yt.a aVar = new yt.a(this.liveConfigurations, new yt.a.b() { // from class: xt.i
            @Override // yt.a.b
            public final void a(String str) {
                j.f(this.a, str);
            }
        });
        this.tileVersionObserver = aVar;
        aVar.c();
        this.finderClusterManager = new vt.n(this.context, this.baiduMap, this.analyticsHelper, this.mapConfiguration);
        vt.p pVar = new vt.p(this.context, this.baiduMap, this.finderClusterManager, this.clusterRendererHelper);
        this.renderer = pVar;
        vt.n nVar = this.finderClusterManager;
        if (nVar != null) {
            nVar.setRenderer(pVar);
        }
        BaiduMap baiduMap4 = this.baiduMap;
        if (baiduMap4 != null) {
            baiduMap4.setOnMapStatusChangeListener(this.finderClusterManager);
        }
        BaiduMap baiduMap5 = this.baiduMap;
        if (baiduMap5 != null) {
            baiduMap5.setOnMarkerClickListener(this.finderClusterManager);
        }
        BaiduMap baiduMap6 = this.baiduMap;
        if (baiduMap6 != null) {
            baiduMap6.setMyLocationConfigeration(new MyLocationConfiguration(MyLocationConfiguration.LocationMode.NORMAL, true, (BitmapDescriptor) null));
        }
        this.locationClient = new LocationClient(this.context);
        LocationClientOption locationClientOption = new LocationClientOption();
        locationClientOption.setCoorType("bd09ll");
        locationClientOption.setLocationMode(LocationClientOption.LocationMode.Hight_Accuracy);
        locationClientOption.setScanSpan(1000);
        locationClientOption.setIsNeedAddress(false);
        locationClientOption.setNeedDeviceDirect(true);
        locationClientOption.setEnableSimulateGps(true);
        LocationClient locationClient = this.locationClient;
        if (locationClient != null) {
            locationClient.setLocOption(locationClientOption);
        }
        LocationClient locationClient2 = this.locationClient;
        if (locationClient2 != null) {
            locationClient2.registerLocationListener(this);
        }
    }

    @Override // wt.h
    public void onDestroy() {
        yt.a aVar = this.tileVersionObserver;
        if (aVar != null) {
            aVar.d();
        }
        TextureMapView textureMapView = this.mapView;
        if (textureMapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            textureMapView = null;
        }
        textureMapView.onDestroy();
        LocationClient locationClient = this.locationClient;
        Intrinsics.checkNotNull(locationClient);
        locationClient.unRegisterLocationListener(this);
    }

    @Override // wt.h
    public void onHiddenChanged(boolean hidden) {
        if (this.baiduMap != null) {
            g(!hidden);
            BaiduMap baiduMap = this.baiduMap;
            Intrinsics.checkNotNull(baiduMap);
            baiduMap.setMyLocationEnabled(!hidden);
        }
    }

    @Override // wt.h
    public void onLowMemory() {
    }

    @Override // wt.h
    public void onPause() {
        TextureMapView textureMapView = this.mapView;
        if (textureMapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            textureMapView = null;
        }
        textureMapView.onPause();
        g(false);
    }

    public void onReceiveLocation(BDLocation location) {
        if (location == null || Double.compare(location.getLatitude(), location.getLongitude()) == 0) {
            return;
        }
        double latitude = location.getLatitude();
        double longitude = location.getLongitude();
        p pVarC = n.c(latitude, longitude);
        Location location2 = new Location("gps");
        location2.setLatitude(pVarC.getLatitude());
        location2.setLongitude(pVarC.getLongitude());
        wt.g gVar = this.locationListener;
        if (gVar != null) {
            gVar.a(location2);
        }
        if (this.mapConfiguration.m().b(pVarC)) {
            MyLocationData myLocationDataBuild = new MyLocationData.Builder().direction(location.getDirection()).latitude(latitude).longitude(longitude).accuracy(location.getRadius()).build();
            BaiduMap baiduMap = this.baiduMap;
            if (baiduMap != null) {
                baiduMap.setMyLocationData(myLocationDataBuild);
            }
            if (this.followUser || this.centerOnUserLocation) {
                this.centerOnUserLocation = false;
                centerOnUserLocation();
            }
        }
    }

    @Override // wt.h
    public void onResume() {
        TextureMapView textureMapView = this.mapView;
        if (textureMapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            textureMapView = null;
        }
        textureMapView.onResume();
        g(true);
    }

    @Override // wt.h
    public void onSaveInstanceState(Bundle outState) {
    }

    @Override // wt.h
    public void onStart() {
    }

    @Override // wt.h
    public void onStop() {
    }

    @Override // wt.b
    public void setInfoWindowAdapter(wt.a.InterfaceC0143a infoWindowAdapter) {
        vt.n nVar = this.finderClusterManager;
        if (nVar != null) {
            nVar.w(infoWindowAdapter);
        }
    }

    @Override // wt.h
    public void setLocationChangeListener(wt.g listener) {
        this.locationListener = listener;
    }

    @Override // wt.b
    public void setMarkerWithInfoWindow(ut.d marker, View infoWindow) {
    }

    @Override // wt.h
    public void setMyLocationEnabled(boolean enabled) {
        BaiduMap baiduMap = this.baiduMap;
        if (baiduMap != null) {
            baiduMap.setMyLocationEnabled(enabled);
        }
    }

    @Override // wt.b
    public void setOnInfoWindowClickListener(wt.a.b onInfoWindowClickListener) {
        vt.n nVar = this.finderClusterManager;
        if (nVar != null) {
            nVar.x(onInfoWindowClickListener);
        }
    }

    @Override // wt.h
    public void setOnMapClickListener(wt.h.a listener) {
        BaiduMap baiduMap = this.baiduMap;
        if (baiduMap != null) {
            baiduMap.setOnMapClickListener(new a(listener));
        }
    }

    @Override // wt.h
    public void setPadding(int left, int top, int right, int bottom) {
    }

    @Override // wt.h
    public void setZoomLevelProvider(wt.h.b provider) {
        this.zoomLevelProvider = provider;
    }

    @Override // wt.b
    public /* bridge */ boolean showLocateMe() {
        return super.showLocateMe();
    }

    @Override // wt.h
    public void moveCamera(q bounds, int padding) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        p pVarD = bounds.d();
        Intrinsics.checkNotNullExpressionValue(pVarD, "getSouthwest(...)");
        LatLng latLngE = e(pVarD);
        p pVarC = bounds.c();
        Intrinsics.checkNotNullExpressionValue(pVarC, "getNortheast(...)");
        MapStatusUpdate mapStatusUpdateNewLatLngBounds = MapStatusUpdateFactory.newLatLngBounds(new LatLngBounds.Builder().include(latLngE).include(e(pVarC)).build(), padding, padding, padding, padding);
        BaiduMap baiduMap = this.baiduMap;
        Intrinsics.checkNotNull(baiduMap);
        baiduMap.animateMapStatus(mapStatusUpdateNewLatLngBounds);
    }

    @Override // wt.h
    public void moveCamera(q bounds, int width, int height) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        p pVarD = bounds.d();
        Intrinsics.checkNotNullExpressionValue(pVarD, "getSouthwest(...)");
        LatLng latLngE = e(pVarD);
        p pVarC = bounds.c();
        Intrinsics.checkNotNullExpressionValue(pVarC, "getNortheast(...)");
        LatLngBounds latLngBoundsBuild = new LatLngBounds.Builder().include(latLngE).include(e(pVarC)).build();
        MapStatusUpdate mapStatusUpdateNewLatLngZoom = MapStatusUpdateFactory.newLatLngZoom(latLngBoundsBuild.getCenter(), c0.c(bounds, width, height, this.mapConfiguration.e()));
        BaiduMap baiduMap = this.baiduMap;
        Intrinsics.checkNotNull(baiduMap);
        baiduMap.animateMapStatus(mapStatusUpdateNewLatLngZoom);
    }
}
