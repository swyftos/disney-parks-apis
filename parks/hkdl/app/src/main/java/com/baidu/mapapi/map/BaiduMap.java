package com.baidu.mapapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.baidu.mapapi.NetworkUtil;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.PermissionUtils;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.map.bmsdk.ui.BaseUI;
import com.baidu.mapapi.map.track.TraceAnimationListener;
import com.baidu.mapapi.map.track.TraceOptions;
import com.baidu.mapapi.map.track.TraceOverlay;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapsdkplatform.comapi.map.q;
import com.baidu.mapsdkplatform.comapi.map.r;
import com.baidu.mapsdkplatform.comapi.map.s;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmArc;
import com.baidu.platform.comapi.bmsdk.BmBaseLine;
import com.baidu.platform.comapi.bmsdk.BmCircle;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGround;
import com.baidu.platform.comapi.bmsdk.BmIconMarker;
import com.baidu.platform.comapi.bmsdk.BmLayer;
import com.baidu.platform.comapi.bmsdk.BmMultiPoint;
import com.baidu.platform.comapi.bmsdk.BmPolygon;
import com.baidu.platform.comapi.bmsdk.BmPrism;
import com.baidu.platform.comapi.bmsdk.BmTextMarker;
import com.baidu.platform.comapi.bmsdk.ui.BmBaseUI;
import com.baidu.platform.comapi.logstatistics.SDKLogFactory;
import com.baidu.platform.comapi.map.CaptureMapViewListener;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comapi.map.OverlayLocationData;
import com.baidu.platform.comapi.map.v;
import com.baidu.platform.comapi.map.w;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.microedition.khronos.opengles.GL10;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class BaiduMap implements com.baidu.mapsdkplatform.comapi.util.c {
    public static final int MAP_TYPE_NONE = 3;
    public static final int MAP_TYPE_NORMAL = 1;
    public static final int MAP_TYPE_SATELLITE = 2;
    public static final float REAL_MAX_ZOOM_LEVEL = 22.0f;
    public static final float REAL_MIN_ZOOM_LEVEL = 4.0f;
    private static final String a = "BaiduMap";
    public static int mapStatusReason = 256;
    private OnMarkerDragListener J;
    private OnMyLocationClickListener K;
    private SnapshotReadyCallback L;
    private Building3DListener M;
    private CopyOnWriteArrayList<Building> N;
    private OnMapDrawFrameCallback O;
    private OnBaseIndoorMapListener P;
    private OnMapRenderValidDataListener Q;
    private OnHeatMapDrawFrameCallBack R;
    private OnSynchronizationListener S;
    com.baidu.mapapi.c T;
    private TileOverlay U;
    private HeatMap V;
    private HexagonMap W;
    private Map<String, InfoWindow> a0;
    private Projection b;
    private Map<InfoWindow, Marker> b0;
    private UiSettings c;
    private Marker c0;
    private MapSurfaceView d;
    private MyLocationData d0;
    private MapTextureView e;
    private MyLocationConfiguration e0;
    private NaviMapExpand f;
    private OnLocationModeChangeListener f0;
    private final com.baidu.mapsdkplatform.comapi.map.b g;
    MapView g0;
    private BmLayer h;
    TextureMapView h0;
    private List<Overlay> i;
    WearMapView i0;
    private List<Marker> j;
    r j0;
    private List<Marker> k;
    private boolean k0;
    private List<InfoWindow> l;
    private boolean l0;
    private Overlay.a m;
    private boolean m0;
    private BaseUI.onBaseUIListener n;
    private boolean n0;
    private HexagonMap.b o;
    private Point o0;
    private InfoWindow.a p;
    private InfoWindowAdapter q;
    private OnMapStatusChangeListener r;
    private com.baidu.mapsdkplatform.comapi.map.z.c r0;
    private OnMapTouchListener s;
    private onMapGestureListener t;
    private OnMapClickListener u;
    private OnMapLoadedCallback v;
    private OnMapTileLoadedCallback w;
    private OnMapRenderCallback x;
    private OnMapDoubleClickListener y;
    private OnMapLongClickListener z;
    private CopyOnWriteArrayList<OnMarkerClickListener> A = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<OnMarkerWithBaseUIClickListener> B = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<OnPolylineClickListener> C = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<OnMultiPointClickListener> D = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<OnCircleClickListener> E = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<OnPolygonClickListener> F = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<OnGroundOverlayClickListener> G = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<OnTextClickListener> H = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<OnArcClickListener> I = new CopyOnWriteArrayList<>();
    private Lock X = new ReentrantLock();
    private Lock Y = new ReentrantLock();
    private Lock Z = new ReentrantLock();
    private volatile boolean p0 = false;
    private boolean q0 = false;
    private boolean s0 = false;

    public interface OnArcClickListener {
        boolean onArcClick(Arc arc);
    }

    public interface OnBaseIndoorMapListener {
        void onBaseIndoorMapMode(boolean z, MapBaseIndoorMapInfo mapBaseIndoorMapInfo);
    }

    public interface OnCircleClickListener {
        boolean onCircleClick(Circle circle);
    }

    public interface OnGroundOverlayClickListener {
        boolean onGroundOverlayClick(GroundOverlay groundOverlay);
    }

    public interface OnHeatMapDrawFrameCallBack {
        void frameIndex(int i);
    }

    public interface OnLocationModeChangeListener {
        void onLocationModeChange(MyLocationConfiguration.LocationMode locationMode);
    }

    public interface OnMapClickListener {
        void onMapClick(LatLng latLng);

        void onMapPoiClick(MapPoi mapPoi);
    }

    public interface OnMapDoubleClickListener {
        void onMapDoubleClick(LatLng latLng);
    }

    public interface OnMapDrawFrameCallback {
        void onMapDrawFrame(MapStatus mapStatus);

        @Deprecated
        void onMapDrawFrame(GL10 gl10, MapStatus mapStatus);
    }

    public interface OnMapLoadedCallback {
        void onMapLoaded();
    }

    public interface OnMapLongClickListener {
        void onMapLongClick(LatLng latLng);
    }

    public interface OnMapRenderCallback {
        void onMapRenderFinished();
    }

    public interface OnMapRenderValidDataListener {
        void onMapRenderValidData(boolean z, int i, String str);
    }

    public interface OnMapStatusChangeListener {
        public static final int REASON_API_ANIMATION = 2;
        public static final int REASON_DEVELOPER_ANIMATION = 3;
        public static final int REASON_GESTURE = 1;

        void onMapStatusChange(MapStatus mapStatus);

        void onMapStatusChangeFinish(MapStatus mapStatus);

        void onMapStatusChangeStart(MapStatus mapStatus);

        void onMapStatusChangeStart(MapStatus mapStatus, int i);
    }

    public interface OnMapTileLoadedCallback {
        void onFirstMapTileLoaded();
    }

    public interface OnMapTouchListener {
        void onTouch(MotionEvent motionEvent);
    }

    public interface OnMarkerClickListener {
        boolean onMarkerClick(Marker marker);
    }

    public interface OnMarkerDragListener {
        void onMarkerDrag(Marker marker);

        void onMarkerDragEnd(Marker marker);

        void onMarkerDragStart(Marker marker);
    }

    public interface OnMarkerWithBaseUIClickListener {
        void onMarkerClick(Marker marker);

        void onMarkerClick(Marker marker, BaseUI baseUI);
    }

    public interface OnMultiPointClickListener {
        boolean onMultiPointClick(MultiPoint multiPoint, MultiPointItem multiPointItem);
    }

    public interface OnMyLocationClickListener {
        boolean onMyLocationClick();
    }

    public interface OnPolygonClickListener {
        boolean onPolygonClick(Polygon polygon);
    }

    public interface OnPolylineClickListener {
        boolean onPolylineClick(Polyline polyline);
    }

    public interface OnSynchronizationListener {
        void onMapStatusChangeReason(int i);
    }

    public interface OnTextClickListener {
        boolean onTextClick(Text text);
    }

    public interface SnapshotReadyCallback {
        void onSnapshotReady(Bitmap bitmap);
    }

    class a implements BaseUI.onBaseUIListener {
        a() {
        }

        @Override // com.baidu.mapapi.map.bmsdk.ui.BaseUI.onBaseUIListener
        public void onBaseUIRemove(BaseUI baseUI) {
            if (BaiduMap.this.h != null) {
                BaiduMap.this.h.b();
            }
        }

        @Override // com.baidu.mapapi.map.bmsdk.ui.BaseUI.onBaseUIListener
        public void onBaseUIUpdate(BaseUI baseUI) {
            if (BaiduMap.this.h != null) {
                BaiduMap.this.h.b();
            }
        }
    }

    class b implements CaptureMapViewListener {
        b() {
        }

        @Override // com.baidu.platform.comapi.map.CaptureMapViewListener
        public void onCompleted(Bitmap bitmap) {
            BaiduMap.this.L.onSnapshotReady(bitmap);
        }
    }

    class c implements CaptureMapViewListener {
        c() {
        }

        @Override // com.baidu.platform.comapi.map.CaptureMapViewListener
        public void onCompleted(Bitmap bitmap) {
            BaiduMap.this.L.onSnapshotReady(bitmap);
        }
    }

    class d implements CaptureMapViewListener {
        d() {
        }

        @Override // com.baidu.platform.comapi.map.CaptureMapViewListener
        public void onCompleted(Bitmap bitmap) {
            BaiduMap.this.L.onSnapshotReady(bitmap);
        }
    }

    class e implements CaptureMapViewListener {
        e() {
        }

        @Override // com.baidu.platform.comapi.map.CaptureMapViewListener
        public void onCompleted(Bitmap bitmap) {
            BaiduMap.this.L.onSnapshotReady(bitmap);
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = g.b[BaiduMap.this.j0.ordinal()];
            if (i == 1) {
                if (BaiduMap.this.e != null) {
                    BaiduMap.this.e.requestRender();
                }
            } else if (i == 2 && BaiduMap.this.d != null) {
                BaiduMap.this.d.requestRender();
            }
        }
    }

    static /* synthetic */ class g {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[r.values().length];
            b = iArr;
            try {
                iArr[r.TextureView.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[r.GLSurfaceView.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[MyLocationConfiguration.LocationMode.values().length];
            a = iArr2;
            try {
                iArr2[MyLocationConfiguration.LocationMode.COMPASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[MyLocationConfiguration.LocationMode.FOLLOWING.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[MyLocationConfiguration.LocationMode.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    class h implements com.baidu.mapapi.c {
        h() {
        }

        @Override // com.baidu.mapapi.c
        public void a() {
            if (BaiduMap.this.g == null || !BaiduMap.this.g.L()) {
                return;
            }
            BaiduMap.this.g.Z();
        }
    }

    class j implements Overlay.a {
        j() {
        }

        @Override // com.baidu.mapapi.map.Overlay.a
        public void a(Overlay overlay) {
            if (BaiduMap.this.p0) {
                return;
            }
            if (overlay != null && BaiduMap.this.i.contains(overlay)) {
                if (!OverlayUtil.isOverlayUpgrade() || (overlay instanceof Dot)) {
                    Bundle bundleA = overlay.a();
                    if (BaiduMap.this.g != null) {
                        BaiduMap.this.g.i(bundleA);
                    }
                }
                BaiduMap.this.i.remove(overlay);
            }
            if (overlay != null && BaiduMap.this.k.contains(overlay)) {
                BaiduMap.this.k.remove(overlay);
            }
            if (overlay != null && BaiduMap.this.N.contains(overlay)) {
                BaiduMap.this.N.remove(overlay);
            }
            if (overlay == null || !BaiduMap.this.j.contains(overlay)) {
                return;
            }
            Marker marker = (Marker) overlay;
            if (marker.G != null) {
                BaiduMap.this.j.remove(marker);
                if (BaiduMap.this.j.size() != 0 || BaiduMap.this.g == null) {
                    return;
                }
                BaiduMap.this.g.s(false);
            }
        }

        @Override // com.baidu.mapapi.map.Overlay.a
        public boolean b(Overlay overlay) {
            return (BaiduMap.this.i == null || BaiduMap.this.i.contains(overlay)) ? false : true;
        }

        @Override // com.baidu.mapapi.map.Overlay.a
        public void c(Overlay overlay) {
            boolean z;
            if (BaiduMap.this.p0) {
                return;
            }
            if (overlay != null && BaiduMap.this.i.contains(overlay)) {
                if (overlay instanceof Marker) {
                    Marker marker = (Marker) overlay;
                    z = true;
                    if (marker.h != null) {
                        ArrayList<BitmapDescriptor> arrayList = marker.G;
                        if (arrayList != null && arrayList.size() > 1) {
                            Bundle bundle = new Bundle();
                            if (BaiduMap.this.g != null && !BaiduMap.this.p0) {
                                marker.remove();
                                marker.G.clear();
                                BaiduMap.this.g.d(overlay.a(bundle));
                                BaiduMap.this.i.add(overlay);
                            }
                        }
                    } else {
                        ArrayList<BitmapDescriptor> arrayList2 = marker.G;
                        if (arrayList2 != null && arrayList2.size() != 0) {
                            if (BaiduMap.this.j.contains(marker)) {
                                BaiduMap.this.j.remove(marker);
                            }
                            BaiduMap.this.j.add(marker);
                            if (BaiduMap.this.g != null) {
                                BaiduMap.this.g.s(true);
                            }
                        }
                    }
                    z = false;
                } else {
                    z = false;
                }
                if (BaiduMap.this.g != null && !z && !BaiduMap.this.p0) {
                    if (!OverlayUtil.isOverlayUpgrade()) {
                        BaiduMap.this.g.l(overlay.a(new Bundle()));
                    } else if (overlay instanceof Polyline) {
                        BaiduMap.this.c(overlay);
                    } else {
                        BaiduMap.this.g.l(overlay.a(new Bundle()));
                    }
                }
            }
            if (BaiduMap.this.k.contains(overlay)) {
                BaiduMap.this.k.remove(overlay);
            }
            if (BaiduMap.this.N.contains(overlay)) {
                BaiduMap.this.N.remove(overlay);
            }
            if (overlay instanceof Marker) {
                BaiduMap.this.k.add((Marker) overlay);
            }
            if (overlay instanceof Building) {
                BaiduMap.this.N.add((Building) overlay);
            }
        }

        @Override // com.baidu.mapapi.map.Overlay.a
        public LatLngBounds d(Overlay overlay) {
            if (BaiduMap.this.g == null || overlay == null) {
                return null;
            }
            Bundle bundle = new Bundle();
            overlay.a(bundle);
            return BaiduMap.this.g.f(bundle);
        }
    }

    class k implements InfoWindow.a {
        k() {
        }

        @Override // com.baidu.mapapi.map.InfoWindow.a
        public void a(InfoWindow infoWindow) {
            BaiduMap.this.hideInfoWindow(infoWindow);
        }

        @Override // com.baidu.mapapi.map.InfoWindow.a
        public void b(InfoWindow infoWindow) {
            BaiduMap.this.b(infoWindow);
        }
    }

    class l implements w {
        l() {
        }

        @Override // com.baidu.platform.comapi.map.w
        public void a(int i) {
            for (int i2 = 0; i2 < BaiduMap.this.N.size(); i2++) {
                if (((Building) BaiduMap.this.N.get(i2)).getBuildingId() == i) {
                    BaiduMap.this.M.onBuildingFloorAnimationStop((Building) BaiduMap.this.N.get(i2));
                }
            }
        }
    }

    class m implements v {

        class a implements Runnable {
            final /* synthetic */ InfoWindow a;

            a(InfoWindow infoWindow) {
                this.a = infoWindow;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.c.setLayoutParams(new MapViewLayoutParams.Builder().layoutMode(MapViewLayoutParams.ELayoutMode.mapMode).position(this.a.d).yOffset(this.a.j).build());
            }
        }

        m() {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(s sVar) {
            MapStatus mapStatusA = MapStatus.a(sVar);
            if (BaiduMap.this.r != null) {
                BaiduMap.this.r.onMapStatusChangeFinish(mapStatusA);
            }
            if (BaiduMap.this.t != null) {
                BaiduMap.this.t.onMapStatusChangeFinish(mapStatusA);
            }
            BaiduMap.mapStatusReason = 0;
        }

        @Override // com.baidu.platform.comapi.map.v
        public void b(s sVar) {
            if (BaiduMap.this.r != null) {
                BaiduMap.this.r.onMapStatusChange(MapStatus.a(sVar));
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void c() {
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean d(Point point, Point point2, s sVar) {
            MapStatus mapStatusA = MapStatus.a(sVar);
            if (BaiduMap.this.t == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.t.onMapKneading(point, point2, mapStatusA);
        }

        @Override // com.baidu.platform.comapi.map.v
        public void e(GeoPoint geoPoint) {
            if (BaiduMap.this.c0 == null || !BaiduMap.this.c0.o) {
                return;
            }
            Point screenLocation = BaiduMap.this.b.toScreenLocation(CoordUtil.mc2ll(geoPoint));
            BaiduMap.this.c0.setPosition(BaiduMap.this.b.fromScreenLocation(new Point(screenLocation.x, screenLocation.y - 60)));
            if (BaiduMap.this.J != null && BaiduMap.this.c0.o) {
                BaiduMap.this.J.onMarkerDragEnd(BaiduMap.this.c0);
            }
            BaiduMap.this.c0 = null;
        }

        @Override // com.baidu.platform.comapi.map.v
        public void f(GeoPoint geoPoint) {
            if (BaiduMap.this.c0 == null || !BaiduMap.this.c0.o) {
                return;
            }
            Point screenLocation = BaiduMap.this.b.toScreenLocation(CoordUtil.mc2ll(geoPoint));
            BaiduMap.this.c0.setPosition(BaiduMap.this.b.fromScreenLocation(new Point(screenLocation.x, screenLocation.y - 60)));
            if (BaiduMap.this.J != null && BaiduMap.this.c0.o) {
                BaiduMap.this.J.onMarkerDragEnd(BaiduMap.this.c0);
            }
            BaiduMap.this.c0 = null;
        }

        @Override // com.baidu.platform.comapi.map.v
        public void g(GeoPoint geoPoint) {
            if (BaiduMap.this.c0 == null || !BaiduMap.this.c0.o) {
                return;
            }
            Point screenLocation = BaiduMap.this.b.toScreenLocation(CoordUtil.mc2ll(geoPoint));
            BaiduMap.this.c0.setPosition(BaiduMap.this.b.fromScreenLocation(new Point(screenLocation.x, screenLocation.y - 60)));
            if (BaiduMap.this.J == null || !BaiduMap.this.c0.o) {
                return;
            }
            BaiduMap.this.J.onMarkerDrag(BaiduMap.this.c0);
        }

        @Override // com.baidu.platform.comapi.map.v
        public void onFirstMapTileLoaded() {
            if (BaiduMap.this.w != null) {
                BaiduMap.this.w.onFirstMapTileLoaded();
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void c(s sVar) {
            int i;
            int i2 = BaiduMap.mapStatusReason;
            if ((i2 & 256) == 256) {
                i = 3;
            } else {
                i = (i2 & 16) == 16 ? 2 : 1;
            }
            if (BaiduMap.this.r != null) {
                MapStatus mapStatusA = MapStatus.a(sVar);
                BaiduMap.this.r.onMapStatusChangeStart(mapStatusA);
                BaiduMap.this.r.onMapStatusChangeStart(mapStatusA, i);
            }
            if (BaiduMap.this.S != null) {
                BaiduMap.this.S.onMapStatusChangeReason(i);
            }
            BaiduMap.mapStatusReason = 0;
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean b(Point point, Point point2, s sVar) {
            MapStatus mapStatusA = MapStatus.a(sVar);
            if (BaiduMap.this.t == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.t.onMapOverLooking(point, point2, mapStatusA);
        }

        @Override // com.baidu.platform.comapi.map.v
        public void d(GeoPoint geoPoint) {
            if (BaiduMap.this.z != null) {
                BaiduMap.this.z.onMapLongClick(CoordUtil.mc2ll(geoPoint));
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(MotionEvent motionEvent) {
            if (BaiduMap.this.s != null) {
                BaiduMap.this.s.onTouch(motionEvent);
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void b(GeoPoint geoPoint) {
            if (BaiduMap.this.u != null) {
                BaiduMap.this.u.onMapClick(CoordUtil.mc2ll(geoPoint));
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void d() {
            BaiduMap baiduMap = BaiduMap.this;
            baiduMap.b = new Projection(baiduMap.g);
            BaiduMap.this.n0 = true;
            if (BaiduMap.this.v != null) {
                BaiduMap.this.v.onMapLoaded();
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean a(Point point, Point point2, s sVar) {
            MapStatus mapStatusA = MapStatus.a(sVar);
            if (BaiduMap.this.t == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.t.onMapTwoClick(point, point2, mapStatusA);
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean c(Point point, Point point2, s sVar) {
            MapStatus mapStatusA = MapStatus.a(sVar);
            if (BaiduMap.this.t == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.t.onMapScroll(point, point2, mapStatusA);
        }

        @Override // com.baidu.platform.comapi.map.v
        public void b() {
            if (BaiduMap.this.x != null) {
                BaiduMap.this.x.onMapRenderFinished();
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean a(MotionEvent motionEvent, float f, float f2, s sVar) {
            MapStatus mapStatusA = MapStatus.a(sVar);
            if (BaiduMap.this.t == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.t.onMapFling(motionEvent, f, f2, mapStatusA);
        }

        @Override // com.baidu.platform.comapi.map.v
        public void b(String str) {
            JSONObject jSONObjectOptJSONObject;
            String strOptString;
            InfoWindow.OnInfoWindowClickListener onInfoWindowClickListener;
            s sVarY;
            try {
                JSONObject jSONObject = new JSONObject(str);
                GeoPoint geoPointA = BaiduMap.this.g.a(jSONObject.optInt("px"), jSONObject.optInt("py"));
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dataset");
                int iOptInt = -1;
                if (jSONArrayOptJSONArray != null) {
                    jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
                    if (jSONObjectOptJSONObject != null) {
                        iOptInt = jSONObjectOptJSONObject.optInt(MapBundleKey.MapObjKey.OBJ_TYPE);
                    }
                } else {
                    jSONObjectOptJSONObject = null;
                }
                if (iOptInt == 17) {
                    if (BaiduMap.this.u != null) {
                        MapPoi mapPoi = new MapPoi();
                        mapPoi.a(jSONObjectOptJSONObject);
                        BaiduMap.this.u.onMapPoiClick(mapPoi);
                        return;
                    }
                    return;
                }
                if (iOptInt == 18) {
                    if (BaiduMap.this.K != null) {
                        BaiduMap.this.K.onMyLocationClick();
                        return;
                    } else {
                        b(geoPointA);
                        return;
                    }
                }
                if (iOptInt == 19) {
                    if (BaiduMap.this.g != null && (sVarY = BaiduMap.this.g.y()) != null) {
                        sVarY.c = 0;
                        sVarY.b = 0;
                        BaiduMap.mapStatusReason |= 16;
                        BaiduMap.this.g.a(sVarY, UIMsg.MsgDefine.RENDER_STATE_FIRST_FRAME);
                        return;
                    }
                    return;
                }
                if (iOptInt == 6002) {
                    if (BaiduMap.this.u != null) {
                        MapPoi mapPoi2 = new MapPoi();
                        mapPoi2.a(jSONObjectOptJSONObject);
                        BaiduMap.this.u.onMapPoiClick(mapPoi2);
                        return;
                    }
                    return;
                }
                if (iOptInt == 90909) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("marker_id") : "";
                    Set<String> setKeySet = BaiduMap.this.a0.keySet();
                    if (!setKeySet.isEmpty() && setKeySet.contains(strOptString)) {
                        for (String str2 : setKeySet) {
                            if (str2 != null && str2.equals(strOptString)) {
                                InfoWindow infoWindow = (InfoWindow) BaiduMap.this.a0.get(str2);
                                if (infoWindow != null && (onInfoWindowClickListener = infoWindow.h) != null) {
                                    onInfoWindowClickListener.onInfoWindowClick();
                                    return;
                                } else {
                                    b(geoPointA);
                                    return;
                                }
                            }
                        }
                        return;
                    }
                    for (Overlay overlay : BaiduMap.this.i) {
                        if ((overlay instanceof Marker) && overlay.a.equals(strOptString)) {
                            if (!BaiduMap.this.A.isEmpty()) {
                                Iterator it = BaiduMap.this.A.iterator();
                                while (it.hasNext()) {
                                    ((OnMarkerClickListener) it.next()).onMarkerClick((Marker) overlay);
                                }
                                return;
                            }
                            b(geoPointA);
                        }
                    }
                    return;
                }
                if (iOptInt == 90910) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("polyline_id") : "";
                    for (Overlay overlay2 : BaiduMap.this.i) {
                        if ((overlay2 instanceof Polyline) && overlay2.a.equals(strOptString)) {
                            if (!BaiduMap.this.C.isEmpty()) {
                                Iterator it2 = BaiduMap.this.C.iterator();
                                while (it2.hasNext()) {
                                    ((OnPolylineClickListener) it2.next()).onPolylineClick((Polyline) overlay2);
                                }
                            } else {
                                b(geoPointA);
                            }
                        }
                    }
                    return;
                }
                if (iOptInt == 90911) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("multipoint_id") : "";
                    for (Overlay overlay3 : BaiduMap.this.i) {
                        if ((overlay3 instanceof MultiPoint) && overlay3.a.equals(strOptString)) {
                            if (!BaiduMap.this.D.isEmpty()) {
                                for (OnMultiPointClickListener onMultiPointClickListener : BaiduMap.this.D) {
                                    MultiPoint multiPoint = (MultiPoint) overlay3;
                                    List<MultiPointItem> multiPointItems = multiPoint.getMultiPointItems();
                                    if (jSONObjectOptJSONObject != null) {
                                        int iOptInt2 = jSONObjectOptJSONObject.optInt("multipoint_index");
                                        if (multiPointItems != null && iOptInt2 >= 0 && multiPointItems.size() > iOptInt2) {
                                            onMultiPointClickListener.onMultiPointClick(multiPoint, multiPointItems.get(iOptInt2));
                                        }
                                    }
                                }
                            } else {
                                b(geoPointA);
                            }
                        }
                    }
                    return;
                }
                if (iOptInt == 90912) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("overlay_id") : "";
                    for (Overlay overlay4 : BaiduMap.this.i) {
                        if ((overlay4 instanceof Polygon) && overlay4.a.equals(strOptString)) {
                            if (!BaiduMap.this.F.isEmpty()) {
                                for (OnPolygonClickListener onPolygonClickListener : BaiduMap.this.F) {
                                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("hole_clicked_index")) {
                                        ((Polygon) overlay4).w = jSONObjectOptJSONObject.optInt("hole_clicked_index");
                                    }
                                    onPolygonClickListener.onPolygonClick((Polygon) overlay4);
                                }
                            } else {
                                b(geoPointA);
                            }
                        }
                    }
                    return;
                }
                if (iOptInt == 90914) {
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString2 = jSONObjectOptJSONObject.optString("overlay_id");
                        for (Overlay overlay5 : BaiduMap.this.i) {
                            if ((overlay5 instanceof Circle) && overlay5.a.equals(strOptString2)) {
                                if (!BaiduMap.this.E.isEmpty()) {
                                    for (OnCircleClickListener onCircleClickListener : BaiduMap.this.E) {
                                        if (jSONObjectOptJSONObject.has("hole_clicked_index")) {
                                            ((Circle) overlay5).q = jSONObjectOptJSONObject.optInt("hole_clicked_index");
                                        }
                                        onCircleClickListener.onCircleClick((Circle) overlay5);
                                    }
                                }
                            } else {
                                b(geoPointA);
                            }
                        }
                        return;
                    }
                    return;
                }
                if (iOptInt == 90915) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("overlay_id") : "";
                    for (Overlay overlay6 : BaiduMap.this.i) {
                        if ((overlay6 instanceof GroundOverlay) && overlay6.a.equals(strOptString)) {
                            if (!BaiduMap.this.G.isEmpty()) {
                                Iterator it3 = BaiduMap.this.G.iterator();
                                while (it3.hasNext()) {
                                    ((OnGroundOverlayClickListener) it3.next()).onGroundOverlayClick((GroundOverlay) overlay6);
                                }
                            } else {
                                b(geoPointA);
                            }
                        }
                    }
                    return;
                }
                if (iOptInt == 90916) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("overlay_id") : "";
                    for (Overlay overlay7 : BaiduMap.this.i) {
                        if ((overlay7 instanceof Text) && overlay7.a.equals(strOptString)) {
                            if (!BaiduMap.this.H.isEmpty()) {
                                Iterator it4 = BaiduMap.this.H.iterator();
                                while (it4.hasNext()) {
                                    ((OnTextClickListener) it4.next()).onTextClick((Text) overlay7);
                                }
                            } else {
                                b(geoPointA);
                            }
                        }
                    }
                    return;
                }
                if (iOptInt == 90917) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("overlay_id") : "";
                    for (Overlay overlay8 : BaiduMap.this.i) {
                        if ((overlay8 instanceof Arc) && overlay8.a.equals(strOptString)) {
                            if (!BaiduMap.this.I.isEmpty()) {
                                Iterator it5 = BaiduMap.this.I.iterator();
                                while (it5.hasNext()) {
                                    ((OnArcClickListener) it5.next()).onArcClick((Arc) overlay8);
                                }
                            } else {
                                b(geoPointA);
                            }
                        }
                    }
                    return;
                }
                if (iOptInt == 90918) {
                    strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("overlay_id") : "";
                    for (Overlay overlay9 : BaiduMap.this.i) {
                        if ((overlay9 instanceof Polyline) && overlay9.a.equals(strOptString)) {
                            if (!BaiduMap.this.C.isEmpty()) {
                                Iterator it6 = BaiduMap.this.C.iterator();
                                while (it6.hasNext()) {
                                    ((OnPolylineClickListener) it6.next()).onPolylineClick((Polyline) overlay9);
                                }
                            } else {
                                b(geoPointA);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void c(GeoPoint geoPoint) {
            if (BaiduMap.this.c0 == null || !BaiduMap.this.c0.o) {
                return;
            }
            Point screenLocation = BaiduMap.this.b.toScreenLocation(CoordUtil.mc2ll(geoPoint));
            BaiduMap.this.c0.setPosition(BaiduMap.this.b.fromScreenLocation(new Point(screenLocation.x, screenLocation.y - 60)));
            if (BaiduMap.this.J == null || !BaiduMap.this.c0.o) {
                return;
            }
            BaiduMap.this.J.onMarkerDrag(BaiduMap.this.c0);
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean a(Point point, s sVar) {
            MapStatus mapStatusA = MapStatus.a(sVar);
            if (BaiduMap.this.t == null) {
                return false;
            }
            BaiduMap.mapStatusReason = 1;
            return BaiduMap.this.t.onMapDoubleTouch(point, mapStatusA);
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(GeoPoint geoPoint) {
            if (BaiduMap.this.y != null) {
                LatLng latLngMc2ll = CoordUtil.mc2ll(geoPoint);
                BaiduMap.mapStatusReason |= 1;
                BaiduMap.this.y.onMapDoubleClick(latLngMc2ll);
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean a(BmDrawItem bmDrawItem) {
            if (bmDrawItem == null) {
                return false;
            }
            Boolean bool = Boolean.FALSE;
            for (Overlay overlay : BaiduMap.this.i) {
                if ((overlay instanceof Marker) && overlay.getName().equals(bmDrawItem.getName())) {
                    Marker marker = (Marker) overlay;
                    if (!marker.o) {
                        break;
                    }
                    BaiduMap.this.c0 = marker;
                    BaiduMap.this.c0.setAnimateType(0);
                    Point screenLocation = BaiduMap.this.b.toScreenLocation(BaiduMap.this.c0.g);
                    BaiduMap.this.c0.setPosition(BaiduMap.this.b.fromScreenLocation(new Point(screenLocation.x, screenLocation.y - 60)));
                    if (BaiduMap.this.J != null) {
                        BaiduMap.this.J.onMarkerDragStart(BaiduMap.this.c0);
                    }
                    bool = Boolean.TRUE;
                    break;
                }
            }
            return bool.booleanValue();
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean a(String str) {
            JSONObject jSONObjectOptJSONObject;
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("dataset");
                if (jSONArrayOptJSONArray != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null && jSONObjectOptJSONObject.optInt(MapBundleKey.MapObjKey.OBJ_TYPE) == 90909) {
                    String strOptString = jSONObjectOptJSONObject.optString("marker_id");
                    Set setKeySet = BaiduMap.this.a0.keySet();
                    if (setKeySet.isEmpty() || !setKeySet.contains(strOptString)) {
                        for (Overlay overlay : BaiduMap.this.i) {
                            if ((overlay instanceof Marker) && overlay.a.equals(strOptString)) {
                                Marker marker = (Marker) overlay;
                                if (!marker.o) {
                                    break;
                                }
                                BaiduMap.this.c0 = marker;
                                Point screenLocation = BaiduMap.this.b.toScreenLocation(BaiduMap.this.c0.g);
                                BaiduMap.this.c0.setPosition(BaiduMap.this.b.fromScreenLocation(new Point(screenLocation.x, screenLocation.y - 60)));
                                if (BaiduMap.this.J == null) {
                                    return true;
                                }
                                BaiduMap.this.J.onMarkerDragStart(BaiduMap.this.c0);
                                return true;
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
            return false;
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(GL10 gl10, s sVar) {
            View view;
            if (BaiduMap.this.a0 != null && !BaiduMap.this.a0.values().isEmpty()) {
                for (InfoWindow infoWindow : BaiduMap.this.a0.values()) {
                    if (infoWindow != null && (view = infoWindow.c) != null) {
                        view.post(new a(infoWindow));
                    }
                }
            }
            if (BaiduMap.this.O != null) {
                BaiduMap.this.O.onMapDrawFrame(MapStatus.a(sVar));
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(boolean z) {
            if (BaiduMap.this.P != null) {
                if (z) {
                    BaiduMap.this.P.onBaseIndoorMapMode(z, BaiduMap.this.getFocusedBaseIndoorMapInfo());
                    BaiduMap.this.s0 = true;
                } else if (BaiduMap.this.s0) {
                    BaiduMap.this.P.onBaseIndoorMapMode(z, null);
                    BaiduMap.this.s0 = false;
                }
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a() {
            if (BaiduMap.this.g != null) {
                BaiduMap.this.g.s(false);
            }
            BaiduMap.this.X.lock();
            try {
                if (BaiduMap.this.V != null) {
                    BaiduMap baiduMap = BaiduMap.this;
                    baiduMap.a(baiduMap.V);
                }
            } finally {
                BaiduMap.this.X.unlock();
            }
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(boolean z, int i) {
            if (BaiduMap.this.Q != null) {
                BaiduMap.this.Q.onMapRenderValidData(z, i, BaiduMap.this.a(i));
            }
        }
    }

    class n implements com.baidu.mapsdkplatform.comapi.map.h {
        n() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.h
        public Bundle a(int i, int i2) {
            BaiduMap.this.X.lock();
            try {
                if (BaiduMap.this.V == null) {
                    return null;
                }
                if (BaiduMap.this.R != null) {
                    BaiduMap.this.R.frameIndex(i);
                }
                HeatMapData data = BaiduMap.this.V.getData(i, i2);
                if (data == null) {
                    return null;
                }
                return data.toBundle();
            } finally {
                BaiduMap.this.X.unlock();
            }
        }
    }

    @Instrumented
    class o implements com.baidu.mapsdkplatform.comapi.map.w {
        o() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.w
        public Bundle a(int i, int i2, int i3, Context context) {
            BaiduMap.this.Z.lock();
            try {
                if (BaiduMap.this.U != null) {
                    Tile tileA = BaiduMap.this.U.a(i, i2, i3);
                    StringBuilder sb = new StringBuilder();
                    sb.append("mapLayerDataReq tile t == null = ");
                    sb.append(tileA == null);
                    LogInstrumentation.e("SDKTileLayer", sb.toString());
                    if (tileA != null) {
                        return tileA.toBundle();
                    }
                }
                return null;
            } finally {
                BaiduMap.this.Z.unlock();
            }
        }
    }

    public interface onMapGestureListener {
        boolean onMapDoubleTouch(Point point, MapStatus mapStatus);

        boolean onMapFling(MotionEvent motionEvent, float f, float f2, MapStatus mapStatus);

        boolean onMapKneading(Point point, Point point2, MapStatus mapStatus);

        boolean onMapOverLooking(Point point, Point point2, MapStatus mapStatus);

        boolean onMapScroll(Point point, Point point2, MapStatus mapStatus);

        void onMapStatusChangeFinish(MapStatus mapStatus);

        boolean onMapTwoClick(Point point, Point point2, MapStatus mapStatus);
    }

    BaiduMap(Context context, MapTextureView mapTextureView, q qVar) {
        this.e = mapTextureView;
        com.baidu.mapsdkplatform.comapi.map.b bVar = new com.baidu.mapsdkplatform.comapi.map.b(context, mapTextureView, qVar, (String) null, 0);
        this.g = bVar;
        mapTextureView.setBaseMap(bVar);
        r rVar = r.TextureView;
        this.j0 = rVar;
        this.f = new NaviMapExpand(bVar, rVar, this.g0, null, this.h0, this.e);
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(int i2) {
        if (i2 == 0) {
            return "数据请求成功";
        }
        switch (i2) {
            case 1004:
                return "网络连接错误";
            case 1005:
                return "请求发送错误";
            case 1006:
                return "响应数据读取失败";
            case 1007:
                return "返回响应数据过大，数据溢出";
            case 1008:
                return "当前网络类型有问题";
            case 1009:
                return "数据不一致";
            case 1010:
                return "请求取消";
            case 1011:
                return "网络超时错误";
            case 1012:
                return "网络连接超时";
            case 1013:
                return "网络发送超时";
            case 1014:
                return "网络接收超时";
            case 1015:
                return "DNS解析错误";
            case 1016:
                return "DNS解析超时";
            case 1017:
                return "网络写错误";
            case 1018:
                return "SSL握手错误";
            case 1019:
                return "SSL握手超时";
            default:
                return "";
        }
    }

    public void addHeatMap(HeatMap heatMap) {
        if (heatMap == null || this.g == null) {
            return;
        }
        this.X.lock();
        try {
            HeatMap heatMap2 = this.V;
            if (heatMap == heatMap2) {
                return;
            }
            if (heatMap2 != null) {
                heatMap2.a();
                this.V.c();
                this.V.C = null;
                this.g.e();
            }
            this.V = heatMap;
            heatMap.C = this;
            Bundle bundle = heatMap.toBundle();
            this.g.n(true);
            this.g.g(bundle);
            HashMap map = new HashMap();
            HeatMap heatMap3 = this.V;
            if (heatMap3 != null) {
                map.put("H", Integer.valueOf(heatMap3.getMaxHigh()));
                map.put("I", Integer.valueOf(this.V.isInitAnimation() ? 1 : 0));
                map.put("F", Integer.valueOf(this.V.isFrameAnimation() ? 1 : 0));
            }
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "H", "0", map);
        } finally {
            this.X.unlock();
        }
    }

    public void addHexagonMap(HexagonMap hexagonMap) {
        if (hexagonMap == null || this.g == null) {
            return;
        }
        this.Y.lock();
        if (this.W != null) {
            this.g.f();
        }
        this.W = hexagonMap;
        hexagonMap.hexagonMapLayerListener = this.o;
        Bundle bundle = hexagonMap.toBundle();
        this.g.o(true);
        this.g.b(bundle);
        this.Y.unlock();
    }

    public final Overlay addOverlay(OverlayOptions overlayOptions) {
        if (overlayOptions != null && !this.p0) {
            if (OverlayUtil.isOverlayUpgrade()) {
                c();
            }
            Overlay overlay = overlayOptions.getOverlay();
            if (overlay != null) {
                overlay.listener = this.m;
                if (OverlayUtil.isOverlayUpgrade() && !(overlay instanceof Dot)) {
                    a(overlay);
                    if (overlay instanceof Marker) {
                        Marker marker = (Marker) overlay;
                        marker.Q = this.p;
                        InfoWindowAdapter infoWindowAdapter = this.q;
                        if (infoWindowAdapter != null) {
                            marker.X = infoWindowAdapter;
                        }
                        ArrayList<BitmapDescriptor> arrayList = marker.G;
                        if (arrayList != null && arrayList.size() != 0) {
                            this.j.add(marker);
                            com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
                            if (bVar != null) {
                                bVar.s(true);
                            }
                        }
                        this.k.add(marker);
                        InfoWindow infoWindow = marker.P;
                        if (infoWindow != null) {
                            showInfoWindow(infoWindow, false);
                        }
                    }
                    if (overlay instanceof Building) {
                        this.N.add((Building) overlay);
                    }
                    return overlay;
                }
                if (overlay instanceof Marker) {
                    Marker marker2 = (Marker) overlay;
                    marker2.Q = this.p;
                    ArrayList<BitmapDescriptor> arrayList2 = marker2.G;
                    if (arrayList2 != null && arrayList2.size() != 0) {
                        this.j.add(marker2);
                        com.baidu.mapsdkplatform.comapi.map.b bVar2 = this.g;
                        if (bVar2 != null) {
                            bVar2.s(true);
                        }
                    }
                    this.k.add(marker2);
                    InfoWindow infoWindow2 = marker2.P;
                    if (infoWindow2 != null) {
                        showInfoWindow(infoWindow2, false);
                    }
                } else if (overlay instanceof Building) {
                    this.N.add((Building) overlay);
                }
                Bundle bundle = new Bundle();
                overlay.a(bundle);
                if (this.g != null && !this.p0) {
                    this.g.d(bundle);
                }
                this.i.add(overlay);
                return overlay;
            }
        }
        return null;
    }

    public final List<Overlay> addOverlays(List<OverlayOptions> list) {
        if (list == null || this.p0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        if (OverlayUtil.isOverlayUpgrade()) {
            c();
            for (int i2 = 0; i2 < size; i2++) {
                OverlayOptions overlayOptions = list.get(i2);
                if (overlayOptions != null) {
                    Overlay overlay = overlayOptions.getOverlay();
                    overlay.listener = this.m;
                    if (!(overlay instanceof Dot)) {
                        if (overlay instanceof Marker) {
                            Marker marker = (Marker) overlay;
                            marker.Q = this.p;
                            InfoWindowAdapter infoWindowAdapter = this.q;
                            if (infoWindowAdapter != null) {
                                marker.X = infoWindowAdapter;
                            }
                            ArrayList<BitmapDescriptor> arrayList2 = marker.G;
                            if (arrayList2 != null && arrayList2.size() != 0) {
                                this.j.add(marker);
                                com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
                                if (bVar != null) {
                                    bVar.s(true);
                                }
                            }
                            this.k.add(marker);
                            InfoWindow infoWindow = marker.P;
                            if (infoWindow != null) {
                                showInfoWindow(infoWindow, false);
                            }
                        }
                        if (overlay instanceof Building) {
                            this.N.add((Building) overlay);
                        }
                        this.i.add(overlay);
                        arrayList.add(overlay);
                        overlay.setBmLayer(this.h);
                        BmDrawItem drawItem = overlay.toDrawItem();
                        this.h.a(drawItem, drawItem.b());
                    }
                }
            }
            this.h.b();
            return arrayList;
        }
        Bundle[] bundleArr = new Bundle[size];
        for (int i3 = 0; i3 < size; i3++) {
            OverlayOptions overlayOptions2 = list.get(i3);
            if (overlayOptions2 != null) {
                Overlay overlay2 = overlayOptions2.getOverlay();
                overlay2.listener = this.m;
                if (overlay2 instanceof Marker) {
                    Marker marker2 = (Marker) overlay2;
                    marker2.Q = this.p;
                    InfoWindowAdapter infoWindowAdapter2 = this.q;
                    if (infoWindowAdapter2 != null) {
                        marker2.X = infoWindowAdapter2;
                    }
                    ArrayList<BitmapDescriptor> arrayList3 = marker2.G;
                    if (arrayList3 != null && arrayList3.size() != 0) {
                        this.j.add(marker2);
                        com.baidu.mapsdkplatform.comapi.map.b bVar2 = this.g;
                        if (bVar2 != null) {
                            bVar2.s(true);
                        }
                    }
                    this.k.add(marker2);
                    InfoWindow infoWindow2 = marker2.P;
                    if (infoWindow2 != null) {
                        showInfoWindow(infoWindow2, false);
                    }
                }
                if (overlay2 instanceof Building) {
                    this.N.add((Building) overlay2);
                }
                this.i.add(overlay2);
                arrayList.add(overlay2);
                Bundle bundle = new Bundle();
                com.baidu.mapsdkplatform.comapi.map.b bVar3 = this.g;
                if (bVar3 != null) {
                    bVar3.c(bundle);
                    this.g.a(bundle);
                }
                overlay2.a(bundle);
                bundleArr[i3] = bundle;
            }
        }
        com.baidu.mapsdkplatform.comapi.map.b bVar4 = this.g;
        if (bVar4 != null) {
            bVar4.a(bundleArr);
        }
        return arrayList;
    }

    public TileOverlay addTileLayer(TileOverlayOptions tileOverlayOptions) {
        if (tileOverlayOptions == null) {
            return null;
        }
        TileOverlay tileOverlay = this.U;
        if (tileOverlay != null) {
            tileOverlay.c();
            this.U.c = null;
        }
        HashMap map = new HashMap();
        map.put("T", Integer.valueOf(tileOverlayOptions.datasource));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "T", "0", map);
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null || !bVar.e(tileOverlayOptions.a())) {
            return null;
        }
        TileOverlay tileOverlayA = tileOverlayOptions.a(this);
        this.U = tileOverlayA;
        return tileOverlayA;
    }

    public final TraceOverlay addTraceOverlay(TraceOptions traceOptions, TraceAnimationListener traceAnimationListener) {
        if (traceOptions == null) {
            return null;
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "TO", "0", null);
        com.baidu.mapsdkplatform.comapi.map.z.c cVar = this.r0;
        if (cVar == null || cVar.d()) {
            r rVar = this.j0;
            if (rVar == r.GLSurfaceView) {
                this.r0 = new com.baidu.mapsdkplatform.comapi.map.z.c(this.d);
            } else {
                if (rVar != r.TextureView) {
                    return null;
                }
                this.r0 = new com.baidu.mapsdkplatform.comapi.map.z.c(this.e);
            }
            this.r0.c();
            this.g.a(this.r0.b());
        }
        this.r0.a(traceAnimationListener);
        return this.r0.a(traceOptions);
    }

    public final void animateMapStatus(MapStatusUpdate mapStatusUpdate, int i2) {
        if (mapStatusUpdate == null || i2 < 0) {
            return;
        }
        s sVarA = a(mapStatusUpdate);
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return;
        }
        mapStatusReason |= 256;
        if (this.n0) {
            bVar.a(sVarA, i2);
        } else {
            bVar.a(sVarA);
        }
    }

    public void changeLocationLayerOrder(boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return;
        }
        bVar.a(z);
    }

    public void cleanCache(int i2) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return;
        }
        bVar.a(i2);
    }

    public final void clear() {
        if (this.p0) {
            return;
        }
        BmLayer bmLayer = this.h;
        if (bmLayer != null) {
            bmLayer.a();
            this.h.b();
            Iterator<Overlay> it = this.i.iterator();
            while (it.hasNext()) {
                try {
                    it.next().mDrawItem.close();
                } catch (Exception unused) {
                    LogInstrumentation.e("DrawItem", "DrawItem close failed");
                }
            }
        }
        this.i.clear();
        this.j.clear();
        this.k.clear();
        this.N.clear();
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar != null) {
            bVar.s(false);
            this.g.d();
        }
        hideInfoWindow();
        if (this.f != null) {
            this.f = null;
        }
    }

    public void closeParticleEffectByType(ParticleEffectType particleEffectType) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar != null) {
            bVar.a(particleEffectType);
        }
    }

    public boolean customParticleEffectByType(ParticleEffectType particleEffectType, ParticleOptions particleOptions) {
        if (this.g == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        if (particleOptions != null) {
            if (particleOptions.getParticleImgs() != null) {
                int size = particleOptions.getParticleImgs().size();
                bundle.putInt("total", size);
                for (int i2 = 0; i2 < size; i2++) {
                    if (particleOptions.getParticleImgs().get(i2) != null) {
                        bundle.putBundle(String.format("texture_%d", Integer.valueOf(i2)), particleOptions.getParticleImgs().get(i2).a());
                    }
                }
            }
            if (particleOptions.getParticlePos() != null) {
                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(particleOptions.getParticlePos());
                bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
                bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
            }
        }
        return this.g.a(particleEffectType, bundle);
    }

    public boolean downloadMapStyle(String str) {
        return this.g.a(str);
    }

    public List<InfoWindow> getAllInfoWindows() {
        return this.l;
    }

    public final Point getCompassPosition() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar != null) {
            return a(bVar.l());
        }
        return null;
    }

    public boolean getCustomTrafficColorEnable() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return false;
        }
        return bVar.m();
    }

    public MapBaseIndoorMapInfo getFocusedBaseIndoorMapInfo() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return null;
        }
        return bVar.o();
    }

    public final int getFontSizeLevel() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar != null) {
            return bVar.p();
        }
        return 1;
    }

    public MapSurfaceView getGLMapView() {
        return this.d;
    }

    public OnHeatMapDrawFrameCallBack getHeatMapDrawFrameCallBack() {
        return this.R;
    }

    public boolean getIsSDKLayerBelowBmLayer() {
        return this.q0;
    }

    @Deprecated
    public final MyLocationConfiguration getLocationConfigeration() {
        return getLocationConfiguration();
    }

    public final MyLocationConfiguration getLocationConfiguration() {
        return this.e0;
    }

    public final MyLocationData getLocationData() {
        return this.d0;
    }

    public final String getMapApprovalNumber() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        return bVar == null ? "" : bVar.t();
    }

    public final String getMapCopyrightInfo() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        return bVar == null ? "" : bVar.u();
    }

    public MapLanguage getMapLanguage() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return MapLanguage.CHINESE;
        }
        return MapLanguage.values()[bVar.w()];
    }

    public final String getMapMappingQualificationInfo() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        return bVar == null ? "" : bVar.x();
    }

    public final MapStatus getMapStatus() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return null;
        }
        return MapStatus.a(bVar.y());
    }

    public final LatLngBounds getMapStatusLimit() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return null;
        }
        return bVar.z();
    }

    public MapTextureView getMapTextureView() {
        return this.e;
    }

    public final int getMapType() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return 1;
        }
        if (bVar.L()) {
            return this.g.P() ? 2 : 1;
        }
        return 3;
    }

    public List<Marker> getMarkersInBounds(LatLngBounds latLngBounds) {
        if (getMapStatus() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.k.size() == 0) {
            return null;
        }
        for (Marker marker : this.k) {
            if (latLngBounds.contains(marker.getPosition())) {
                arrayList.add(marker);
            }
        }
        return arrayList;
    }

    public final float getMaxZoomLevel() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return 0.0f;
        }
        return bVar.A();
    }

    public final float getMinZoomLevel() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return 0.0f;
        }
        return bVar.e;
    }

    public NaviMapExpand getNaviMap() {
        return this.f;
    }

    public LatLngBounds getOverlayLatLngBounds(OverlayOptions overlayOptions) {
        if (overlayOptions == null || this.g == null) {
            return null;
        }
        Overlay overlay = overlayOptions.getOverlay();
        Bundle bundle = new Bundle();
        overlay.a(bundle);
        return this.g.f(bundle);
    }

    public boolean getPoiTagEnable(PoiTagType poiTagType) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar != null) {
            return bVar.a(poiTagType);
        }
        return false;
    }

    public final Projection getProjection() {
        return this.b;
    }

    public float[] getProjectionMatrix() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return null;
        }
        return bVar.B();
    }

    public final UiSettings getUiSettings() {
        return this.c;
    }

    public float[] getViewMatrix() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return null;
        }
        return bVar.C();
    }

    public float getZoomToBound(int i2, int i3, int i4, int i5, int i10, int i11) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return 0.0f;
        }
        return bVar.a(i2, i3, i4, i5, i10, i11);
    }

    @Deprecated
    public MapSurfaceView getmGLMapView() {
        return this.d;
    }

    public void hideInfoWindow() {
        View view;
        MapView mapView;
        Collection<InfoWindow> collectionValues = this.a0.values();
        if (!collectionValues.isEmpty()) {
            for (InfoWindow infoWindow : collectionValues) {
                if (infoWindow != null && (view = infoWindow.c) != null) {
                    int i2 = g.b[this.j0.ordinal()];
                    if (i2 == 1) {
                        TextureMapView textureMapView = this.h0;
                        if (textureMapView != null) {
                            textureMapView.removeView(view);
                        }
                    } else if (i2 == 2 && (mapView = this.g0) != null) {
                        mapView.removeView(view);
                    }
                }
            }
        }
        for (Overlay overlay : this.i) {
            Set<String> setKeySet = this.a0.keySet();
            String str = overlay.a;
            if ((overlay instanceof Marker) && !setKeySet.isEmpty() && setKeySet.contains(str)) {
                overlay.remove();
            }
        }
        this.a0.clear();
        this.b0.clear();
        this.l.clear();
    }

    public void hideSDKLayer() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return;
        }
        bVar.F();
    }

    public final boolean isBaiduHeatMapEnabled() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return false;
        }
        return bVar.J();
    }

    public boolean isBaseIndoorMapMode() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return false;
        }
        return bVar.K();
    }

    public final boolean isBuildingsEnabled() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return false;
        }
        return bVar.M();
    }

    public final boolean isMyLocationEnabled() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return false;
        }
        return bVar.s();
    }

    public final boolean isShowMapPoi() {
        return this.k0;
    }

    public final boolean isSupportBaiduHeatMap() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return false;
        }
        return bVar.j();
    }

    public final boolean isTrafficEnabled() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return false;
        }
        return bVar.R();
    }

    public final void mapRefresh(int i2) {
        if (i2 < 0) {
            return;
        }
        com.baidu.platform.comapi.util.j.a(new f(), i2);
    }

    @Override // com.baidu.mapsdkplatform.comapi.util.c
    public void onAdvPermissionUpdate(int i2) {
        if (com.baidu.platform.comapi.d.b.e().d() == MapLanguage.ENGLISH && !PermissionUtils.getInstance().isEnglishMapAuthorized()) {
            setMapLanguage(MapLanguage.CHINESE, true);
        }
        com.baidu.mapsdkplatform.comapi.util.d.b().b(this);
    }

    public final void removeMarkerClickListener(OnMarkerClickListener onMarkerClickListener) {
        if (this.A.contains(onMarkerClickListener)) {
            this.A.remove(onMarkerClickListener);
        }
    }

    public final void removeMarkerWithBaseUIClickListener(OnMarkerWithBaseUIClickListener onMarkerWithBaseUIClickListener) {
        if (this.B.contains(onMarkerWithBaseUIClickListener)) {
            this.B.remove(onMarkerWithBaseUIClickListener);
        }
    }

    public void removeOverLays(List<Overlay> list) {
        int i2;
        com.baidu.mapsdkplatform.comapi.map.b bVar;
        if (list == null || this.p0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i3 = size / 400;
        for (int i4 = 0; i4 < i3 + 1; i4++) {
            for (int i5 = 0; i5 < 400 && (i2 = (i4 * 400) + i5) < size; i5++) {
                if (this.p0) {
                    return;
                }
                Overlay overlay = list.get(i2);
                if (overlay != null) {
                    if (OverlayUtil.isOverlayUpgrade()) {
                        b(overlay);
                    } else {
                        Bundle bundleA = overlay.a();
                        com.baidu.mapsdkplatform.comapi.map.b bVar2 = this.g;
                        if (bVar2 != null) {
                            bVar2.c(bundleA);
                        }
                        arrayList.add(bundleA);
                    }
                    List<Marker> list2 = this.k;
                    if (list2 != null && list2.contains(overlay)) {
                        this.k.remove(overlay);
                    }
                    CopyOnWriteArrayList<Building> copyOnWriteArrayList = this.N;
                    if (copyOnWriteArrayList != null && copyOnWriteArrayList.contains(overlay)) {
                        this.N.remove(overlay);
                    }
                    if (this.j.contains(overlay)) {
                        Marker marker = (Marker) overlay;
                        if (marker.G != null) {
                            this.j.remove(marker);
                            if (this.j.size() == 0 && (bVar = this.g) != null) {
                                bVar.s(false);
                            }
                        }
                    }
                }
            }
            if (this.g != null && !arrayList.isEmpty()) {
                int size2 = arrayList.size();
                Bundle[] bundleArr = new Bundle[size2];
                for (int i10 = 0; i10 < size2; i10++) {
                    bundleArr[i10] = (Bundle) arrayList.get(i10);
                }
                this.g.b(bundleArr);
            }
        }
        this.i.removeAll(list);
    }

    public final void setBaiduHeatMapEnabled(boolean z) {
        if (this.g != null) {
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "H", "0", null);
            this.g.d(z);
        }
    }

    public final void setBuildingsEnabled(boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar != null) {
            bVar.b(z);
        }
    }

    public void setCompassEnable(boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return;
        }
        bVar.c(z);
    }

    public void setCompassIcon(Bitmap bitmap) {
        if (bitmap == null) {
            throw new IllegalArgumentException("BDMapSDKException: compass's icon can not be null");
        }
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return;
        }
        bVar.a(bitmap);
    }

    public void setCompassPosition(Point point) {
        if (this.g == null) {
            return;
        }
        if (this.g.a(new Point(point.x, point.y))) {
            this.o0 = point;
        }
    }

    @Deprecated
    public boolean setCustomTrafficColor(String str, String str2, String str3, String str4) {
        if (this.g == null) {
            return false;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3) || !TextUtils.isEmpty(str4)) {
                return true;
            }
            this.g.a(Color.parseColor("#ffffffff"), Color.parseColor("#ffffffff"), Color.parseColor("#ffffffff"), Color.parseColor("#ffffffff"), false);
            return true;
        }
        if (str.matches("^#[0-9a-fA-F]{8}$") && str2.matches("^#[0-9a-fA-F]{8}$") && str3.matches("^#[0-9a-fA-F]{8}$") && str4.matches("^#[0-9a-fA-F]{8}$")) {
            this.g.a(Color.parseColor(str), Color.parseColor(str2), Color.parseColor(str3), Color.parseColor(str4), true);
            return true;
        }
        LogInstrumentation.e(a, "the string of the input customTrafficColor is error");
        return false;
    }

    public void setCustomTrafficColorEnable(boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return;
        }
        bVar.g(z);
    }

    public void setDEMEnable(boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar != null) {
            bVar.h(z);
        }
    }

    public final void setFontSizeLevel(int i2) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar != null) {
            bVar.c(i2);
        }
    }

    public void setHeatMapFrameAnimationIndex(int i2) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return;
        }
        bVar.d(i2);
    }

    public final void setIndoorEnable(boolean z) {
        if (this.g != null) {
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3", null);
            this.m0 = z;
            this.g.D(z);
        }
        OnBaseIndoorMapListener onBaseIndoorMapListener = this.P;
        if (onBaseIndoorMapListener == null || z) {
            return;
        }
        onBaseIndoorMapListener.onBaseIndoorMapMode(false, null);
    }

    public final void setInfoWindowAdapter(InfoWindowAdapter infoWindowAdapter) {
        this.q = infoWindowAdapter;
    }

    public void setLayerClickable(MapLayer mapLayer, boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return;
        }
        bVar.a(mapLayer, z);
    }

    public void setMapBackgroundColor(int i2) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return;
        }
        bVar.b(i2);
    }

    public void setMapBackgroundImage(BitmapDescriptor bitmapDescriptor) {
        if (this.g == null) {
            return;
        }
        if (bitmapDescriptor == null) {
            Bundle bundle = new Bundle();
            bundle.putInt("reset", 1);
            this.g.j(bundle);
        } else {
            if (bitmapDescriptor.getBitmap().getByteCount() > 10240000) {
                return;
            }
            Bundle bundleA = bitmapDescriptor.a();
            bundleA.putInt("reset", 0);
            this.g.j(bundleA);
        }
    }

    public final void setMapLanguage(MapLanguage mapLanguage) {
        setMapLanguage(mapLanguage, com.baidu.platform.comapi.d.b.e().d() != mapLanguage);
    }

    public final void setMapStatus(MapStatusUpdate mapStatusUpdate) {
        if (mapStatusUpdate == null) {
            return;
        }
        s sVarA = a(mapStatusUpdate);
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return;
        }
        mapStatusReason |= 256;
        bVar.a(sVarA);
        OnMapStatusChangeListener onMapStatusChangeListener = this.r;
        if (onMapStatusChangeListener != null) {
            onMapStatusChangeListener.onMapStatusChange(getMapStatus());
        }
    }

    public final void setMapStatusLimits(LatLngBounds latLngBounds) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return;
        }
        bVar.a(latLngBounds);
        setMapStatus(MapStatusUpdateFactory.newLatLngBounds(latLngBounds));
    }

    public final void setMapType(int i2) {
        if (this.g == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("T", Integer.valueOf(i2));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "M", "4", map);
        if (i2 == 1) {
            this.g.x(false);
            this.g.H(this.k0);
            this.g.E(this.l0);
            this.g.e(true);
            this.g.D(this.m0);
        } else if (i2 == 2) {
            this.g.x(true);
            this.g.H(this.k0);
            this.g.E(this.l0);
            this.g.e(true);
        } else if (i2 == 3) {
            if (this.g.U()) {
                this.g.H(false);
            }
            if (this.g.G()) {
                this.g.E(false);
            }
            this.g.e(false);
            this.g.D(false);
        }
        if (OpenLogUtil.isMapLogEnable()) {
            com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("BasicMap setMapType type = " + i2);
        }
    }

    public final void setMaxAndMinZoomLevel(float f2, float f3) {
        com.baidu.mapsdkplatform.comapi.map.b bVar;
        if (f2 <= 22.0f && f3 >= 4.0f && f2 >= f3 && (bVar = this.g) != null) {
            bVar.a(f2, f3);
        }
    }

    @Deprecated
    public final void setMyLocationConfigeration(MyLocationConfiguration myLocationConfiguration) {
        setMyLocationConfiguration(myLocationConfiguration);
    }

    public final void setMyLocationConfiguration(MyLocationConfiguration myLocationConfiguration) {
        OnLocationModeChangeListener onLocationModeChangeListener;
        this.e0 = myLocationConfiguration;
        a(this.d0, myLocationConfiguration);
        a(this.e0);
        if (myLocationConfiguration == null || !isMyLocationEnabled() || (onLocationModeChangeListener = this.f0) == null) {
            return;
        }
        onLocationModeChangeListener.onLocationModeChange(myLocationConfiguration.locationMode);
    }

    public final void setMyLocationData(MyLocationData myLocationData) {
        this.d0 = myLocationData;
        if (this.e0 == null) {
            this.e0 = new MyLocationConfiguration(MyLocationConfiguration.LocationMode.NORMAL, false, null);
        }
        a(myLocationData, this.e0);
    }

    public final void setMyLocationEnabled(boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar != null) {
            bVar.q(z);
        }
    }

    public final void setOn3DBuildingListener(Building3DListener building3DListener) {
        this.M = building3DListener;
    }

    public final void setOnArcClickListener(OnArcClickListener onArcClickListener) {
        if (onArcClickListener != null) {
            this.I.add(onArcClickListener);
        }
    }

    public final void setOnBaseIndoorMapListener(OnBaseIndoorMapListener onBaseIndoorMapListener) {
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3.2", null);
        this.P = onBaseIndoorMapListener;
    }

    public final void setOnCircleClickListener(OnCircleClickListener onCircleClickListener) {
        if (onCircleClickListener != null) {
            this.E.add(onCircleClickListener);
        }
    }

    public final void setOnGroundOverlayClickListener(OnGroundOverlayClickListener onGroundOverlayClickListener) {
        if (onGroundOverlayClickListener != null) {
            this.G.add(onGroundOverlayClickListener);
        }
    }

    public void setOnHeatMapDrawFrameCallBack(OnHeatMapDrawFrameCallBack onHeatMapDrawFrameCallBack) {
        this.R = onHeatMapDrawFrameCallBack;
    }

    public final void setOnLocationModeChangeListener(OnLocationModeChangeListener onLocationModeChangeListener) {
        this.f0 = onLocationModeChangeListener;
    }

    public final void setOnMapClickListener(OnMapClickListener onMapClickListener) {
        this.u = onMapClickListener;
    }

    public final void setOnMapDoubleClickListener(OnMapDoubleClickListener onMapDoubleClickListener) {
        this.y = onMapDoubleClickListener;
    }

    public final void setOnMapDrawFrameCallback(OnMapDrawFrameCallback onMapDrawFrameCallback) {
        this.O = onMapDrawFrameCallback;
    }

    public final void setOnMapGestureListener(onMapGestureListener onmapgesturelistener) {
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "GD", "0", null);
        this.t = onmapgesturelistener;
    }

    public void setOnMapLoadedCallback(OnMapLoadedCallback onMapLoadedCallback) {
        this.v = onMapLoadedCallback;
    }

    public final void setOnMapLongClickListener(OnMapLongClickListener onMapLongClickListener) {
        this.z = onMapLongClickListener;
    }

    public void setOnMapRenderCallbadk(OnMapRenderCallback onMapRenderCallback) {
        this.x = onMapRenderCallback;
    }

    public final void setOnMapRenderValidDataListener(OnMapRenderValidDataListener onMapRenderValidDataListener) {
        this.Q = onMapRenderValidDataListener;
    }

    public final void setOnMapStatusChangeListener(OnMapStatusChangeListener onMapStatusChangeListener) {
        this.r = onMapStatusChangeListener;
    }

    public void setOnMapTileLoadedCallback(OnMapTileLoadedCallback onMapTileLoadedCallback) {
        this.w = onMapTileLoadedCallback;
    }

    public final void setOnMapTouchListener(OnMapTouchListener onMapTouchListener) {
        this.s = onMapTouchListener;
    }

    public final void setOnMarkerClickListener(OnMarkerClickListener onMarkerClickListener) {
        if (onMarkerClickListener == null || this.A.contains(onMarkerClickListener)) {
            return;
        }
        this.A.add(onMarkerClickListener);
    }

    public final void setOnMarkerDragListener(OnMarkerDragListener onMarkerDragListener) {
        this.J = onMarkerDragListener;
    }

    public final void setOnMarkerWithBaseUIClickListener(OnMarkerWithBaseUIClickListener onMarkerWithBaseUIClickListener) {
        if (onMarkerWithBaseUIClickListener == null || this.B.contains(onMarkerWithBaseUIClickListener)) {
            return;
        }
        this.B.add(onMarkerWithBaseUIClickListener);
    }

    public final void setOnMultiPointClickListener(OnMultiPointClickListener onMultiPointClickListener) {
        if (onMultiPointClickListener != null) {
            this.D.add(onMultiPointClickListener);
        }
    }

    public final void setOnMyLocationClickListener(OnMyLocationClickListener onMyLocationClickListener) {
        this.K = onMyLocationClickListener;
    }

    public final void setOnPolygonClickListener(OnPolygonClickListener onPolygonClickListener) {
        if (onPolygonClickListener != null) {
            this.F.add(onPolygonClickListener);
        }
    }

    public final void setOnPolylineClickListener(OnPolylineClickListener onPolylineClickListener) {
        if (onPolylineClickListener != null) {
            this.C.add(onPolylineClickListener);
        }
    }

    public final void setOnSynchronizationListener(OnSynchronizationListener onSynchronizationListener) {
        this.S = onSynchronizationListener;
    }

    public final void setOnTextClickListener(OnTextClickListener onTextClickListener) {
        if (onTextClickListener != null) {
            this.H.add(onTextClickListener);
        }
    }

    public void setOverlayUnderPoi(boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return;
        }
        bVar.t(z);
    }

    @Deprecated
    public final void setPadding(int i2, int i3, int i4, int i5) {
        setViewPadding(i2, i3, i4, i5);
    }

    public void setPixelFormatTransparent(boolean z) {
        MapSurfaceView mapSurfaceView = this.d;
        if (mapSurfaceView == null) {
            return;
        }
        if (z) {
            mapSurfaceView.setPixelFormatTransparent(true);
        } else {
            mapSurfaceView.setPixelFormatTransparent(false);
        }
    }

    public void setPoiTagEnable(PoiTagType poiTagType, boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar != null) {
            bVar.a(poiTagType, z);
        }
    }

    public final void setTrafficEnabled(boolean z) {
        if (this.g != null) {
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "1", null);
            this.g.z(z);
        }
    }

    public final void setViewPadding(int i2, int i3, int i4, int i5) {
        MapView mapView;
        if (i2 < 0 || i3 < 0 || i4 < 0 || i5 < 0 || this.g == null) {
            return;
        }
        int i10 = g.b[this.j0.ordinal()];
        if (i10 != 1) {
            if (i10 == 2 && (mapView = this.g0) != null) {
                float width = ((mapView.getWidth() - i2) - i4) / this.g0.getWidth();
                float height = ((this.g0.getHeight() - i3) - i5) / this.g0.getHeight();
                com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
                Point point = this.o0;
                bVar.a(new Point((int) (i2 + (point.x * width)), (int) (i3 + (point.y * height))));
                this.g0.setPadding(i2, i3, i4, i5);
                this.g0.invalidate();
                return;
            }
            return;
        }
        TextureMapView textureMapView = this.h0;
        if (textureMapView == null) {
            return;
        }
        float width2 = ((textureMapView.getWidth() - i2) - i4) / this.h0.getWidth();
        float height2 = ((this.h0.getHeight() - i3) - i5) / this.h0.getHeight();
        com.baidu.mapsdkplatform.comapi.map.b bVar2 = this.g;
        Point point2 = this.o0;
        bVar2.a(new Point((int) (i2 + (point2.x * width2)), (int) (i3 + (point2.y * height2))));
        this.h0.setPadding(i2, i3, i4, i5);
        this.h0.invalidate();
    }

    public void showInfoWindow(InfoWindow infoWindow) {
        showInfoWindow(infoWindow, true);
    }

    public void showInfoWindows(List<InfoWindow> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<InfoWindow> it = list.iterator();
        while (it.hasNext()) {
            showInfoWindow(it.next(), false);
        }
    }

    public final void showMapIndoorPoi(boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar != null) {
            bVar.E(z);
            this.l0 = z;
        }
    }

    public final void showMapPoi(boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar != null) {
            bVar.H(z);
            this.k0 = z;
        }
    }

    public void showOperateLayer(boolean z) {
        if (this.g == null) {
            return;
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "2", null);
        this.g.F(z);
    }

    public void showOperatePoiLayer(boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return;
        }
        bVar.G(z);
    }

    public boolean showParticleEffectByType(ParticleEffectType particleEffectType) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar != null) {
            return bVar.b(particleEffectType);
        }
        return false;
    }

    public void showSDKLayer() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return;
        }
        bVar.W();
    }

    public void showTrafficUGCMap(boolean z) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar != null) {
            bVar.I(z);
        }
    }

    public final void snapshot(SnapshotReadyCallback snapshotReadyCallback) {
        MapSurfaceView mapSurfaceView;
        this.L = snapshotReadyCallback;
        int i2 = g.b[this.j0.ordinal()];
        if (i2 != 1) {
            if (i2 != 2 || (mapSurfaceView = this.d) == null || mapSurfaceView.getController() == null) {
                return;
            }
            this.d.doCaptureMapView(new c(), new Rect(0, 0, this.d.getController().getScreenWidth(), this.d.getController().getScreenHeight()), Bitmap.Config.ARGB_8888);
            this.d.requestRender();
            return;
        }
        MapTextureView mapTextureView = this.e;
        if (mapTextureView == null || mapTextureView.getController() == null) {
            return;
        }
        this.e.doCaptureMapView(new b(), new Rect(0, 0, this.e.getController().getScreenWidth(), this.e.getController().getScreenHeight()), Bitmap.Config.ARGB_8888);
        this.e.requestRender();
    }

    public final void snapshotScope(Rect rect, SnapshotReadyCallback snapshotReadyCallback) {
        MapSurfaceView mapSurfaceView;
        if (this.g == null) {
            return;
        }
        this.L = snapshotReadyCallback;
        int i2 = g.b[this.j0.ordinal()];
        if (i2 != 1) {
            if (i2 == 2 && (mapSurfaceView = this.d) != null) {
                mapSurfaceView.doCaptureMapView(new e(), rect, Bitmap.Config.ARGB_8888);
                this.d.requestRender();
                return;
            }
            return;
        }
        MapTextureView mapTextureView = this.e;
        if (mapTextureView != null) {
            mapTextureView.doCaptureMapView(new d(), rect, Bitmap.Config.ARGB_8888);
            this.e.requestRender();
        }
    }

    public void startHeatMapFrameAnimation() {
        if (this.g == null) {
            return;
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "H", "1", null);
        this.g.X();
    }

    public void stopHeatMapFrameAnimation() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return;
        }
        bVar.Y();
    }

    public MapBaseIndoorMapInfo.SwitchFloorError switchBaseIndoorMapFloor(String str, String str2) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError = MapBaseIndoorMapInfo.SwitchFloorError.FLOOR_INFO_ERROR;
            map.put("S", switchFloorError.name());
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3.1", map);
            return switchFloorError;
        }
        MapBaseIndoorMapInfo focusedBaseIndoorMapInfo = getFocusedBaseIndoorMapInfo();
        if (focusedBaseIndoorMapInfo == null) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError2 = MapBaseIndoorMapInfo.SwitchFloorError.SWITCH_ERROR;
            map.put("S", switchFloorError2.name());
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3.1", map);
            return switchFloorError2;
        }
        if (!str2.equals(focusedBaseIndoorMapInfo.a)) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError3 = MapBaseIndoorMapInfo.SwitchFloorError.FOCUSED_ID_ERROR;
            map.put("S", switchFloorError3.name());
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3.1", map);
            return switchFloorError3;
        }
        ArrayList<String> floors = focusedBaseIndoorMapInfo.getFloors();
        if (floors == null || !floors.contains(str)) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError4 = MapBaseIndoorMapInfo.SwitchFloorError.FLOOR_OVERLFLOW;
            map.put("S", switchFloorError4.name());
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3.1", map);
            return switchFloorError4;
        }
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null || !bVar.b(str, str2)) {
            MapBaseIndoorMapInfo.SwitchFloorError switchFloorError5 = MapBaseIndoorMapInfo.SwitchFloorError.SWITCH_ERROR;
            map.put("S", switchFloorError5.name());
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3.1", map);
            return switchFloorError5;
        }
        MapBaseIndoorMapInfo.SwitchFloorError switchFloorError6 = MapBaseIndoorMapInfo.SwitchFloorError.SWITCH_OK;
        map.put("S", switchFloorError6.name());
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "3.1", map);
        return switchFloorError6;
    }

    public void switchLayerOrder(MapLayer mapLayer, MapLayer mapLayer2) {
        if (this.g == null) {
            return;
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "5", null);
        if ((this.g.a(mapLayer, mapLayer2) && mapLayer == MapLayer.BM_LAYER_OVERLAY && mapLayer2 == MapLayer.MAP_LAYER_OVERLAY) || (mapLayer == MapLayer.MAP_LAYER_OVERLAY && mapLayer2 == MapLayer.BM_LAYER_OVERLAY)) {
            boolean z = !this.q0;
            this.q0 = z;
            this.g.w(z);
        }
    }

    public boolean switchOverlayLayerAndNavigationLayer(boolean z) {
        if (this.g == null) {
            return false;
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "C", "4", null);
        return this.g.J(z);
    }

    public void updateBaseLayers() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null || !bVar.L()) {
            return;
        }
        this.g.Z();
    }

    public void updateHeatMap(HeatMap heatMap) {
        if (heatMap == null || this.g == null) {
            return;
        }
        this.X.lock();
        try {
            this.V = heatMap;
            heatMap.C = this;
            this.g.k(heatMap.toBundle());
        } finally {
            this.X.unlock();
        }
    }

    private synchronized void c() {
        if (OverlayUtil.isOverlayUpgrade()) {
            if (this.h != null) {
                return;
            }
            r rVar = this.j0;
            r rVar2 = r.GLSurfaceView;
            if (rVar == rVar2 && this.d == null) {
                return;
            }
            r rVar3 = r.TextureView;
            if (rVar == rVar3 && this.e == null) {
                return;
            }
            if (this.g != null) {
                BmLayer bmLayer = new BmLayer(true);
                this.h = bmLayer;
                bmLayer.setLayerTag("DefaultBmLayer");
                r rVar4 = this.j0;
                if (rVar4 == rVar2) {
                    this.d.addBmLayer(this.h);
                } else if (rVar4 == rVar3) {
                    this.e.addBmLayer(this.h);
                }
                this.g.a(this.h);
                this.h.a(new p());
                this.n = new a();
            }
        }
    }

    private void e() {
        if (getMapLanguage() != MapLanguage.ENGLISH) {
            com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
            if (bVar == null || bVar.v()) {
                return;
            }
            this.g.r(false);
            return;
        }
        Context cachedContext = JNIInitializer.getCachedContext();
        if (cachedContext == null || this.g == null) {
            return;
        }
        this.g.a(cachedContext.getFilesDir().getAbsolutePath() + "/cfg/a/mode_1/englishmap.sty", "");
        AppBaseMap appBaseMapI = this.g.i();
        if (appBaseMapI == null) {
            return;
        }
        appBaseMapI.setCustomStyleEnable(true);
    }

    void d() {
        this.p0 = true;
        com.baidu.mapsdkplatform.comapi.map.z.c cVar = this.r0;
        if (cVar != null) {
            cVar.e();
            this.r0 = null;
        }
        NetworkUtil.unregisterNetworkCallback();
        NetworkUtil.setNetworkUpdate2MapListener(null);
        hideInfoWindow();
        BmLayer bmLayer = this.h;
        if (bmLayer != null) {
            try {
                bmLayer.close();
            } catch (Exception unused) {
                LogInstrumentation.i("BmLayer", "BmLayer close failed");
            }
            this.h = null;
        }
    }

    public final void setMapLanguage(MapLanguage mapLanguage, boolean z) {
        TextureMapView textureMapView;
        MapTextureView mapTextureView;
        MapView mapView;
        MapSurfaceView mapSurfaceView;
        MapLanguage mapLanguage2 = MapLanguage.ENGLISH;
        if (mapLanguage == mapLanguage2 && !PermissionUtils.getInstance().isEnglishMapAuthorized()) {
            LogInstrumentation.e("baidumapsdk", " No advanced permission to set English map");
            if (com.baidu.platform.comapi.d.b.e().d() == mapLanguage2) {
                if (PermissionUtils.getInstance().getAdvancedPermission() != -1 && !PermissionUtils.getInstance().isEnglishMapAuthorized()) {
                    this.g.a(mapLanguage2.ordinal(), true);
                    setMapLanguage(MapLanguage.CHINESE, true);
                    com.baidu.platform.comapi.d.b.e().c();
                    return;
                } else if (PermissionUtils.getInstance().getAdvancedPermission() == -1) {
                    com.baidu.mapsdkplatform.comapi.util.d.b().a(this);
                }
            }
        }
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar != null) {
            bVar.a(mapLanguage.ordinal(), z);
            showOperatePoiLayer(mapLanguage != mapLanguage2);
            r rVar = this.j0;
            if (rVar == r.GLSurfaceView && (mapView = this.g0) != null && (mapSurfaceView = this.d) != null) {
                mapView.updateScaleUI(mapSurfaceView.getZoomLevel());
            } else if (rVar == r.TextureView && (textureMapView = this.h0) != null && (mapTextureView = this.e) != null) {
                textureMapView.updateScaleUI(mapTextureView.getZoomLevel());
            }
            com.baidu.platform.comapi.d.b.e().a(mapLanguage);
        }
        e();
    }

    public void showInfoWindow(InfoWindow infoWindow, boolean z) {
        boolean z2;
        MapView mapView;
        Set<InfoWindow> setKeySet = this.b0.keySet();
        if (infoWindow == null || setKeySet.contains(infoWindow) || this.p0) {
            return;
        }
        if (z) {
            hideInfoWindow();
        }
        infoWindow.i = this.p;
        View view = infoWindow.c;
        if (view == null || !infoWindow.n) {
            z2 = true;
        } else {
            view.destroyDrawingCache();
            MapViewLayoutParams mapViewLayoutParamsBuild = new MapViewLayoutParams.Builder().layoutMode(MapViewLayoutParams.ELayoutMode.mapMode).position(infoWindow.d).yOffset(infoWindow.j).build();
            int i2 = g.b[this.j0.ordinal()];
            if (i2 == 1) {
                TextureMapView textureMapView = this.h0;
                if (textureMapView != null) {
                    textureMapView.addView(view, mapViewLayoutParamsBuild);
                }
            } else if (i2 == 2 && (mapView = this.g0) != null) {
                mapView.addView(view, mapViewLayoutParamsBuild);
            }
            z2 = false;
        }
        BitmapDescriptor bitmapDescriptorA = a(infoWindow);
        if (bitmapDescriptorA == null) {
            return;
        }
        Overlay overlay = (!infoWindow.e ? new MarkerOptions().perspective(false).icon(bitmapDescriptorA).position(infoWindow.d).zIndex(Integer.MAX_VALUE).yOffset(infoWindow.j).infoWindow(infoWindow) : new MarkerOptions().perspective(false).icon(bitmapDescriptorA).position(infoWindow.d).fixedScreenPosition(new Point(infoWindow.f, infoWindow.g)).zIndex(Integer.MAX_VALUE).yOffset(infoWindow.j).infoWindow(infoWindow)).getOverlay();
        overlay.listener = this.m;
        if (!infoWindow.e) {
            overlay.type = com.baidu.mapsdkplatform.comapi.map.d.popup;
        }
        overlay.c = 32767;
        Bundle bundle = new Bundle();
        overlay.a(bundle);
        if (infoWindow.c != null) {
            bundle.putInt("draw_with_view", 1);
        } else {
            bundle.putInt("draw_with_view", 0);
        }
        Marker marker = (Marker) overlay;
        if (this.g != null && z2 && !this.p0) {
            if (OverlayUtil.isOverlayUpgrade()) {
                a(marker);
            } else {
                this.g.d(bundle);
            }
            this.i.add(overlay);
        }
        marker.Q = this.p;
        this.a0.put(marker.a, infoWindow);
        this.b0.put(infoWindow, marker);
        this.l.add(infoWindow);
    }

    private void b() {
        this.p0 = false;
        this.i = new CopyOnWriteArrayList();
        this.j = new CopyOnWriteArrayList();
        this.k = new CopyOnWriteArrayList();
        this.N = new CopyOnWriteArrayList<>();
        this.a0 = new ConcurrentHashMap();
        this.b0 = new ConcurrentHashMap();
        this.l = new CopyOnWriteArrayList();
        this.o0 = new Point((int) (SysOSUtil.getDensity() * 40.0f), (int) (SysOSUtil.getDensity() * 40.0f));
        h hVar = new h();
        this.T = hVar;
        NetworkUtil.setNetworkUpdate2MapListener(hVar);
        this.c = new UiSettings(this.g);
        this.o = new i();
        this.m = new j();
        this.p = new k();
        this.g.a(new l());
        this.g.a(new m());
        this.g.a(new n());
        this.g.a(new o());
        this.k0 = this.g.U();
        this.l0 = this.g.G();
    }

    class i implements HexagonMap.b {
        i() {
        }

        @Override // com.baidu.mapapi.map.HexagonMap.b
        public void a(HexagonMap hexagonMap) {
            if (BaiduMap.this.g == null || hexagonMap == null) {
                return;
            }
            BaiduMap.this.Y.lock();
            if (BaiduMap.this.W != null && hexagonMap == BaiduMap.this.W) {
                BaiduMap.this.g.f();
                BaiduMap.this.W = null;
                BaiduMap.this.g.n(false);
            }
            BaiduMap.this.Y.unlock();
        }

        @Override // com.baidu.mapapi.map.HexagonMap.b
        public void a(HexagonMap hexagonMap, boolean z) {
            if (BaiduMap.this.g == null || hexagonMap == null) {
                return;
            }
            BaiduMap.this.Y.lock();
            BaiduMap.this.g.o(z);
            BaiduMap.this.Y.unlock();
        }
    }

    public final void animateMapStatus(MapStatusUpdate mapStatusUpdate) {
        animateMapStatus(mapStatusUpdate, UIMsg.MsgDefine.RENDER_STATE_FIRST_FRAME);
    }

    public void setCustomTrafficColor(int i2, int i3, int i4, int i5) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar != null) {
            bVar.a(i2, i3, i4, i5);
        }
    }

    private Overlay a(Overlay overlay) {
        if (overlay == null || this.p0 || this.h == null || this.g == null) {
            return null;
        }
        this.i.add(overlay);
        overlay.setBmLayer(this.h);
        BmDrawItem drawItem = overlay.toDrawItem();
        this.h.a(drawItem, drawItem.b());
        this.h.b();
        return overlay;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Overlay overlay) {
        BmLayer bmLayer;
        BmDrawItem bmDrawItem;
        if (overlay == null || this.p0 || (bmLayer = this.h) == null || (bmDrawItem = overlay.mDrawItem) == null) {
            return;
        }
        bmLayer.a(bmDrawItem);
        try {
            bmDrawItem.close();
        } catch (Exception unused) {
            LogInstrumentation.e("DrawItem", "DrawItem close failed");
        }
        BmDrawItem drawItem = overlay.toDrawItem();
        this.h.a(drawItem, drawItem.b());
        this.h.b();
    }

    private s a(MapStatusUpdate mapStatusUpdate) {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return null;
        }
        s sVarY = bVar.y();
        MapStatus mapStatusA = mapStatusUpdate.a(this.g, getMapStatus());
        if (mapStatusA == null) {
            return null;
        }
        return mapStatusA.b(sVarY);
    }

    public void hideInfoWindow(InfoWindow infoWindow) {
        MapView mapView;
        Set<InfoWindow> setKeySet = this.b0.keySet();
        if (infoWindow == null || setKeySet.isEmpty() || !setKeySet.contains(infoWindow)) {
            return;
        }
        View view = infoWindow.c;
        if (view != null) {
            int i2 = g.b[this.j0.ordinal()];
            if (i2 == 1) {
                TextureMapView textureMapView = this.h0;
                if (textureMapView != null) {
                    textureMapView.removeView(view);
                }
            } else if (i2 == 2 && (mapView = this.g0) != null) {
                mapView.removeView(view);
            }
        }
        Marker marker = this.b0.get(infoWindow);
        if (marker != null) {
            marker.remove();
            this.a0.remove(marker.a);
        }
        this.b0.remove(infoWindow);
        this.l.remove(infoWindow);
    }

    private final void a(MyLocationConfiguration myLocationConfiguration) {
        Bitmap bitmap;
        com.baidu.mapsdkplatform.comapi.map.b bVar;
        Bitmap bitmap2;
        Bitmap bitmap3;
        com.baidu.mapsdkplatform.comapi.map.b bVar2 = this.g;
        if (bVar2 != null) {
            bVar2.g();
        }
        ArrayList arrayList = new ArrayList();
        if (myLocationConfiguration.isEnableCustom()) {
            if (myLocationConfiguration.getArrow() != null && (bitmap3 = myLocationConfiguration.getArrow().getBitmap()) != null && !bitmap3.isRecycled()) {
                OverlayLocationData overlayLocationData = new OverlayLocationData();
                overlayLocationData.setImage(bitmap3);
                overlayLocationData.setImgHeight(bitmap3.getHeight());
                overlayLocationData.setImgWidth(bitmap3.getWidth());
                overlayLocationData.setImgType("arrowicon");
                overlayLocationData.setImgName("arrowicon_" + bitmap3.hashCode());
                overlayLocationData.setArrowSize(myLocationConfiguration.getArrowSize());
                overlayLocationData.setRotation(1);
                arrayList.add(overlayLocationData);
            }
            if (myLocationConfiguration.getCustomMarker() != null && (bitmap2 = myLocationConfiguration.getCustomMarker().getBitmap()) != null && !bitmap2.isRecycled()) {
                OverlayLocationData overlayLocationData2 = new OverlayLocationData();
                overlayLocationData2.setImage(bitmap2);
                overlayLocationData2.setImgHeight(bitmap2.getHeight());
                overlayLocationData2.setImgWidth(bitmap2.getWidth());
                overlayLocationData2.setImgType("icon");
                overlayLocationData2.setImgName("icon_" + bitmap2.hashCode());
                overlayLocationData2.setMarkerSize(myLocationConfiguration.getMarkerSize());
                overlayLocationData2.setRotation(myLocationConfiguration.isEnableRotation() ? 1 : 0);
                overlayLocationData2.setAnimation(myLocationConfiguration.isNeedAnimation() ? 1 : 0);
                arrayList.add(overlayLocationData2);
            }
            if (myLocationConfiguration.getGifMarker() != null) {
                OverlayLocationData overlayLocationData3 = new OverlayLocationData();
                overlayLocationData3.setImgType("gificon");
                overlayLocationData3.setImgName("gificon");
                overlayLocationData3.setGIFImgPath(myLocationConfiguration.getGifMarker());
                overlayLocationData3.setMarkerSize(myLocationConfiguration.getMarkerSize());
                overlayLocationData3.setRotation(myLocationConfiguration.isEnableRotation() ? 1 : 0);
                overlayLocationData3.setAnimation(myLocationConfiguration.isNeedAnimation() ? 1 : 0);
                arrayList.add(overlayLocationData3);
            }
        } else if (myLocationConfiguration.getCustomMarker() != null && (bitmap = myLocationConfiguration.getCustomMarker().getBitmap()) != null && !bitmap.isRecycled()) {
            OverlayLocationData overlayLocationData4 = new OverlayLocationData();
            overlayLocationData4.setImage(bitmap);
            overlayLocationData4.setImgHeight(bitmap.getHeight());
            overlayLocationData4.setImgWidth(bitmap.getWidth());
            overlayLocationData4.setImgName("icon");
            overlayLocationData4.setRotation(myLocationConfiguration.enableDirection ? 1 : 0);
            arrayList.add(overlayLocationData4);
        }
        if (arrayList.size() <= 0 || (bVar = this.g) == null) {
            return;
        }
        bVar.a(arrayList);
    }

    BaiduMap(Context context, MapSurfaceView mapSurfaceView, q qVar) {
        this.d = mapSurfaceView;
        com.baidu.mapsdkplatform.comapi.map.b bVar = new com.baidu.mapsdkplatform.comapi.map.b(context, mapSurfaceView, qVar, (String) null, 0);
        this.g = bVar;
        mapSurfaceView.setBaseMap(bVar);
        r rVar = r.GLSurfaceView;
        this.j0 = rVar;
        this.f = new NaviMapExpand(bVar, rVar, this.g0, mapSurfaceView, null, this.e);
        b();
    }

    private void b(Overlay overlay) {
        BmLayer bmLayer;
        BmDrawItem bmDrawItem;
        if (overlay == null || this.p0 || (bmLayer = this.h) == null || (bmDrawItem = overlay.mDrawItem) == null) {
            return;
        }
        bmLayer.a(bmDrawItem);
        this.h.b();
        try {
            bmDrawItem.close();
        } catch (Exception unused) {
            LogInstrumentation.e("DrawItem", "DrawItem close failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x006c  */
    public void b(InfoWindow infoWindow) {
        boolean z;
        MapView mapView;
        if (infoWindow == null || this.p0) {
            return;
        }
        Set<InfoWindow> setKeySet = this.b0.keySet();
        if (!setKeySet.isEmpty() && setKeySet.contains(infoWindow)) {
            View view = infoWindow.c;
            if (view == null || !infoWindow.n) {
                z = true;
            } else {
                view.destroyDrawingCache();
                MapViewLayoutParams mapViewLayoutParamsBuild = new MapViewLayoutParams.Builder().layoutMode(MapViewLayoutParams.ELayoutMode.mapMode).position(infoWindow.d).yOffset(infoWindow.j).build();
                int i2 = g.b[this.j0.ordinal()];
                if (i2 == 1) {
                    TextureMapView textureMapView = this.h0;
                    if (textureMapView != null) {
                        textureMapView.addView(view, mapViewLayoutParamsBuild);
                        view.setLayoutParams(mapViewLayoutParamsBuild);
                    }
                } else if (i2 == 2 && (mapView = this.g0) != null) {
                    mapView.addView(view, mapViewLayoutParamsBuild);
                }
                if (infoWindow.m) {
                    z = false;
                } else {
                    z = true;
                }
            }
            BitmapDescriptor bitmapDescriptorA = a(infoWindow);
            Marker marker = this.b0.get(infoWindow);
            if (marker == null || this.g == null || !z || this.p0) {
                return;
            }
            if (OverlayUtil.isOverlayUpgrade()) {
                marker.setPosition(infoWindow.d);
                marker.setYOffset(infoWindow.j);
                marker.setIcon(bitmapDescriptorA);
                return;
            }
            Bundle bundle = new Bundle();
            if (infoWindow.b != null) {
                marker.type = com.baidu.mapsdkplatform.comapi.map.d.popup;
                marker.h = bitmapDescriptorA;
                if (infoWindow.c != null) {
                    bundle.putInt("draw_with_view", 1);
                } else {
                    bundle.putInt("draw_with_view", 0);
                }
            }
            marker.g = infoWindow.d;
            marker.t = infoWindow.j;
            marker.a(bundle);
            this.g.l(bundle);
            return;
        }
        showInfoWindow(infoWindow, false);
    }

    class p implements com.baidu.platform.comapi.bmsdk.c {
        p() {
        }

        @Override // com.baidu.platform.comapi.bmsdk.c
        public void a(BmDrawItem bmDrawItem) {
            InfoWindow.OnInfoWindowClickListener onInfoWindowClickListener;
            if (bmDrawItem instanceof BmArc) {
                BmArc bmArc = (BmArc) bmDrawItem;
                Iterator it = BaiduMap.this.I.iterator();
                while (it.hasNext()) {
                    ((OnArcClickListener) it.next()).onArcClick(bmArc.c());
                }
                return;
            }
            if (bmDrawItem instanceof BmBaseLine) {
                BmBaseLine bmBaseLine = (BmBaseLine) bmDrawItem;
                Iterator it2 = BaiduMap.this.C.iterator();
                while (it2.hasNext()) {
                    ((OnPolylineClickListener) it2.next()).onPolylineClick(bmBaseLine.d());
                }
                return;
            }
            if (bmDrawItem instanceof BmCircle) {
                BmCircle bmCircle = (BmCircle) bmDrawItem;
                bmCircle.e().q = (int) bmCircle.a();
                Iterator it3 = BaiduMap.this.E.iterator();
                while (it3.hasNext()) {
                    ((OnCircleClickListener) it3.next()).onCircleClick(bmCircle.e());
                }
                return;
            }
            if (bmDrawItem instanceof BmPolygon) {
                BmPolygon bmPolygon = (BmPolygon) bmDrawItem;
                bmPolygon.d().w = (int) bmPolygon.a();
                Iterator it4 = BaiduMap.this.F.iterator();
                while (it4.hasNext()) {
                    ((OnPolygonClickListener) it4.next()).onPolygonClick(bmPolygon.d());
                }
                return;
            }
            if (bmDrawItem instanceof BmIconMarker) {
                BmIconMarker bmIconMarker = (BmIconMarker) bmDrawItem;
                String name = bmIconMarker.getName();
                Set<String> setKeySet = BaiduMap.this.a0.keySet();
                if (setKeySet.isEmpty() || !setKeySet.contains(name)) {
                    Iterator it5 = BaiduMap.this.A.iterator();
                    while (it5.hasNext()) {
                        ((OnMarkerClickListener) it5.next()).onMarkerClick(bmIconMarker.d());
                    }
                    Iterator it6 = BaiduMap.this.B.iterator();
                    while (it6.hasNext()) {
                        ((OnMarkerWithBaseUIClickListener) it6.next()).onMarkerClick(bmIconMarker.d());
                    }
                    return;
                }
                for (String str : setKeySet) {
                    if (str != null && str.equals(name)) {
                        InfoWindow infoWindow = (InfoWindow) BaiduMap.this.a0.get(str);
                        if (infoWindow == null || (onInfoWindowClickListener = infoWindow.h) == null) {
                            return;
                        }
                        onInfoWindowClickListener.onInfoWindowClick();
                        return;
                    }
                }
                return;
            }
            if (bmDrawItem instanceof BmTextMarker) {
                BmTextMarker bmTextMarker = (BmTextMarker) bmDrawItem;
                Iterator it7 = BaiduMap.this.H.iterator();
                while (it7.hasNext()) {
                    ((OnTextClickListener) it7.next()).onTextClick(bmTextMarker.d());
                }
                return;
            }
            if (bmDrawItem instanceof BmGround) {
                BmGround bmGround = (BmGround) bmDrawItem;
                Iterator it8 = BaiduMap.this.G.iterator();
                while (it8.hasNext()) {
                    ((OnGroundOverlayClickListener) it8.next()).onGroundOverlayClick(bmGround.c());
                }
                return;
            }
            if (!(bmDrawItem instanceof BmPrism) && (bmDrawItem instanceof BmMultiPoint)) {
                BmMultiPoint bmMultiPoint = (BmMultiPoint) bmDrawItem;
                int iD = bmMultiPoint.d();
                MultiPoint multiPointE = bmMultiPoint.e();
                if (multiPointE == null) {
                    return;
                }
                Iterator it9 = BaiduMap.this.D.iterator();
                while (it9.hasNext()) {
                    ((OnMultiPointClickListener) it9.next()).onMultiPointClick(bmMultiPoint.e(), multiPointE.getMultiPointItem(iD));
                }
            }
        }

        @Override // com.baidu.platform.comapi.bmsdk.c
        public void a(BmDrawItem bmDrawItem, BmBaseUI bmBaseUI) {
            if (bmDrawItem instanceof BmIconMarker) {
                BmIconMarker bmIconMarker = (BmIconMarker) bmDrawItem;
                for (OnMarkerWithBaseUIClickListener onMarkerWithBaseUIClickListener : BaiduMap.this.B) {
                    if (bmIconMarker.d() != null && bmBaseUI != null && bmBaseUI.a() != null) {
                        onMarkerWithBaseUIClickListener.onMarkerClick(bmIconMarker.d(), bmBaseUI.a());
                    }
                }
            }
        }
    }

    private final void a(MyLocationData myLocationData, MyLocationConfiguration myLocationConfiguration) {
        float f2;
        if (myLocationData == null || myLocationConfiguration == null || !isMyLocationEnabled()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        LatLng latLng = new LatLng(myLocationData.latitude, myLocationData.longitude);
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
        try {
            jSONObject.put("type", 0);
            jSONObject2.put(MapBundleKey.MapObjKey.OBJ_SL_PTX, geoPointLl2mc.getLongitudeE6());
            jSONObject2.put(MapBundleKey.MapObjKey.OBJ_SL_PTY, geoPointLl2mc.getLatitudeE6());
            jSONObject2.put("radius", CoordUtil.getMCDistanceByOneLatLngAndRadius(latLng, (int) myLocationData.accuracy));
            float f3 = myLocationData.direction;
            if (myLocationConfiguration.enableDirection) {
                f2 = f3 % 360.0f;
                if (f2 > 180.0f) {
                    f2 -= 360.0f;
                } else if (f2 < -180.0f) {
                    f2 += 360.0f;
                }
            } else {
                f2 = -1001.0f;
            }
            jSONObject2.put("direction", f2);
            jSONObject2.put("iconarrownor", "NormalLocArrow");
            if (!myLocationConfiguration.isEnableCustom()) {
                jSONObject2.put("iconarrownorid", 28);
                jSONObject2.put("iconarrowfocid", 29);
            }
            jSONObject2.put("iconarrowfoc", "FocusLocArrow");
            jSONObject2.put("lineid", myLocationConfiguration.accuracyCircleStrokeColor);
            jSONObject2.put("areaid", myLocationConfiguration.accuracyCircleFillColor);
            jSONObject2.put("width", myLocationConfiguration.width);
            jSONArray.put(jSONObject2);
            if (myLocationConfiguration.locationMode == MyLocationConfiguration.LocationMode.COMPASS) {
                jSONObject3.put(MapBundleKey.MapObjKey.OBJ_SL_PTX, geoPointLl2mc.getLongitudeE6());
                jSONObject3.put(MapBundleKey.MapObjKey.OBJ_SL_PTY, geoPointLl2mc.getLatitudeE6());
                jSONObject3.put("radius", 0);
                jSONObject3.put("direction", 0);
                jSONObject3.put("iconarrownor", "direction_wheel");
                jSONObject3.put("iconarrowfoc", "direction_wheel");
                jSONObject3.put("iconarrownorid", 54);
                jSONObject3.put("iconarrowfocid", 54);
                jSONArray.put(jSONObject3);
            }
            jSONObject.put("data", jSONArray);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar != null) {
            bVar.a(JSONObjectInstrumentation.toString(jSONObject), (Bundle) null);
        }
        int i2 = g.a[myLocationConfiguration.locationMode.ordinal()];
        if (i2 == 1) {
            animateMapStatus(MapStatusUpdateFactory.newMapStatus(new MapStatus.Builder().rotate(myLocationData.direction).overlook(-45.0f).target(new LatLng(myLocationData.latitude, myLocationData.longitude)).targetScreen(getMapStatus().targetScreen).zoom(getMapStatus().zoom).build()));
        } else {
            if (i2 != 2) {
                return;
            }
            animateMapStatus(MapStatusUpdateFactory.newMapStatus(new MapStatus.Builder().target(new LatLng(myLocationData.latitude, myLocationData.longitude)).zoom(getMapStatus().zoom).rotate(getMapStatus().rotate).overlook(getMapStatus().overlook).targetScreen(getMapStatus().targetScreen).build()));
        }
    }

    void a(HeatMap heatMap) {
        this.X.lock();
        try {
            HeatMap heatMap2 = this.V;
            if (heatMap2 != null && this.g != null && heatMap == heatMap2) {
                heatMap2.a();
                this.V.c();
                this.V.C = null;
                this.g.e();
                this.V = null;
                this.g.n(false);
            }
        } finally {
            this.X.unlock();
        }
    }

    private Point a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIntValue = 0;
        int iIntValue2 = 0;
        for (String str2 : str.replaceAll("^\\{", "").replaceAll("\\}$", "").split(",")) {
            String[] strArrSplit = str2.replaceAll("\"", "").split(":");
            if ("x".equals(strArrSplit[0])) {
                iIntValue = Integer.valueOf(strArrSplit[1]).intValue();
            }
            if ("y".equals(strArrSplit[0])) {
                iIntValue2 = Integer.valueOf(strArrSplit[1]).intValue();
            }
        }
        return new Point(iIntValue, iIntValue2);
    }

    private BitmapDescriptor a(InfoWindow infoWindow) {
        View view = infoWindow.c;
        if (view != null && infoWindow.n) {
            if (infoWindow.k) {
                if (infoWindow.l <= 0) {
                    infoWindow.l = SysOSUtil.getDensityDpi();
                }
                return BitmapDescriptorFactory.fromViewWithDpi(infoWindow.c, infoWindow.l);
            }
            return BitmapDescriptorFactory.fromView(view);
        }
        return infoWindow.b;
    }

    boolean a() {
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
        if (bVar == null) {
            return false;
        }
        return bVar.c();
    }

    void a(TileOverlay tileOverlay) {
        this.Z.lock();
        if (tileOverlay != null) {
            try {
                if (this.U == tileOverlay) {
                    tileOverlay.c();
                    tileOverlay.c = null;
                    com.baidu.mapsdkplatform.comapi.map.b bVar = this.g;
                    if (bVar != null) {
                        bVar.V();
                    }
                }
            } finally {
                this.U = null;
                this.Z.unlock();
            }
        }
    }
}
