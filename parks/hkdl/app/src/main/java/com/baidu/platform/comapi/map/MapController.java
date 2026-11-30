package com.baidu.platform.comapi.map;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.map.OverlayUtil;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.license.LicenseCode;
import com.baidu.platform.comapi.location.CoordinateUtil;
import com.baidu.platform.comapi.logstatistics.SDKLogFactory;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comjni.engine.MessageProxy;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class MapController {
    public static final String ANDROID_SDK_LAYER_TAG = "android_sdk";
    public static final String CITY_AREA_TAG = "cityarea";
    public static final String COMPASS_LAYER_TAG = "compass";
    public static final String DEFAULT_LAYER_TAG = "default";
    public static final String DYNAMIC_MAP_LAYER_TAG = "dynamicmap";
    public static final String FOOTSURFACE_LAYER_TAG = "footsurface";
    public static final String HEATMAP_LAYER_TAG = "heatmap";
    public static final String ITEM_LAYER_TAG = "item";
    public static final String ITSROUTE_LAYER_TAG = "itsroute";
    public static final String LOCAL_LIMIT_MAP_LAYER_TAG = "dynamiclimit";
    public static final String LOCATION_LAYER_TAG = "location";
    public static final int MSG_LONGLINK_CONNECT = 1;
    public static final int MSG_LONGLINK_DISCONNECT = 2;
    public static final String POISON_LAYER_TAG = "poison";
    public static final String POPUP_LAYER_TAG = "popup";
    public static final String RTPOPUP_LAYER_TAG = "rtpopup";
    public static final String RT_POPUP_LAYER_TAG = "rtpopup";
    public static final String SHARELOCATION_BUBBLE = "smshare";
    public static final String STREETPOPUP_LAYER_TAG = "streetpopup";
    public static final String STREETROUTE_LAYER_TAG = "streetroute";
    private static final String a = "MapController";
    private static boolean b = true;
    private static float c = 0.0f;
    private static float d = 0.0f;
    private static boolean e = false;
    private static long f = 0;
    private static List<AppBaseMap> g = new ArrayList();
    public static boolean isCompass = false;
    public static boolean mLocIconOnScreen = true;
    public static boolean m_registered_SENSOR_ORIENTATION;
    private long N;
    SoftReference<MapViewInterface> d0;
    NaviMapViewListener e0;
    private long f0;
    private com.baidu.platform.comapi.map.c0.c h;
    public boolean mHasBmDrawItemDraging;
    public boolean mHasMapObjDraging;
    public boolean mIsMapLoadFinish;
    public boolean mIsMapLoadStart;
    public w mOverlayListener;
    private MapFirstFrameCallback o;
    private Point q;
    private LatLng r;
    private Handler x;
    private boolean i = true;
    private boolean j = true;
    int k = 0;
    private int l = 1;
    private int m = 1;
    private boolean n = false;
    private boolean p = false;
    private boolean s = false;
    private boolean t = false;
    private boolean u = false;
    private AppBaseMap v = null;
    private long w = 0;
    public int nearlyRadius = 20;
    private boolean A = false;
    private boolean B = false;
    private boolean C = false;
    private boolean D = false;
    private a E = new a();
    private boolean F = true;
    private boolean G = false;
    private boolean H = true;
    private boolean I = true;
    private boolean J = false;
    private float K = -1.0f;
    private float L = -1.0f;
    private float M = 0.0f;
    private boolean O = false;
    private boolean P = false;
    private boolean Q = false;
    private boolean R = true;
    private boolean S = true;
    private boolean T = true;
    private boolean U = true;
    public boolean mIsInertialAnimation = true;
    private boolean V = false;
    MapViewListener W = null;
    CaptureMapListener X = null;
    g Y = null;
    y Z = null;
    MapRenderModeChangeListener a0 = null;
    EngineMsgListener b0 = null;
    MapViewSurfaceListener c0 = null;
    public float mMaxZoomLevel = 22.0f;
    public float mMinZoomLevel = 4.0f;
    public boolean mIsMoving = false;
    public boolean mIsAnimating = false;
    private boolean g0 = false;
    private boolean h0 = false;
    private com.baidu.platform.comapi.map.c0.b i0 = new com.baidu.platform.comapi.map.c0.b(this);
    private MapControlMode j0 = MapControlMode.DEFAULT;
    public List<v> mListeners = new CopyOnWriteArrayList();
    private int y = SysOSUtil.getInstance().getScreenWidth();
    private int z = SysOSUtil.getInstance().getScreenHeight();

    public enum HeatMapType {
        CITY(0),
        SCENERY(1),
        CEMETERY(2);

        private final int b;

        HeatMapType(int i) {
            this.b = i;
        }

        public int getId() {
            return this.b;
        }
    }

    public enum MapControlMode {
        DEFAULT(1),
        INDOOR(2),
        STREET(3),
        STREET_WAITING(4);

        private final int b;

        MapControlMode(int i) {
            this.b = i;
        }
    }

    public interface MapFirstFrameCallback {
        void onFirstFrameDrawing(MapController mapController);
    }

    public enum MapLayerType {
        DEFAULT(1),
        SATELLITE(2),
        INDOOR(3),
        STREET(5);

        private final int b;

        MapLayerType(int i) {
            this.b = i;
        }
    }

    public enum MapSceneMode {
        DEFAULT(0),
        POI(1),
        ROUTE(2),
        INTERNAL(3),
        INDOOR(7);

        private final int b;

        MapSceneMode(int i) {
            this.b = i;
        }

        public int getMode() {
            return this.b;
        }
    }

    public enum MapStyleMode {
        DEFAULT(1),
        SEARCH_POI(2),
        SEARCH_ROUTE(3),
        NAV_DAY(4),
        NAV_NIGHT(5),
        WALK_DAY(6),
        INTERNAL(7),
        INTERNAL_SPECIAL(8),
        FOOT_PRINT(9);

        private final int b;

        MapStyleMode(int i) {
            this.b = i;
        }

        public int getMode() {
            return this.b;
        }
    }

    public enum RecommendPoiScene {
        BASE(0),
        INTERNATIONAL(1);

        public int value;

        RecommendPoiScene(int i) {
            this.value = i;
        }
    }

    public enum RecycleMemoryLevel {
        NORMAL(0),
        FULL(1);

        private final int b;

        RecycleMemoryLevel(int i) {
            this.b = i;
        }

        public int getLevel() {
            return this.b;
        }
    }

    class a {
        public boolean a = false;
        float b = 0.0f;
        GeoPoint c;
        com.baidu.platform.comapi.basestruct.Point d;

        a() {
        }

        public void a() {
            this.a = false;
            this.b = 0.0f;
            this.c = null;
            this.d = null;
        }
    }

    @SuppressLint({"HandlerLeak"})
    class b extends com.baidu.platform.comapi.util.i {

        class a implements Runnable {
            final /* synthetic */ MapStatus a;

            a(MapStatus mapStatus) {
                this.a = mapStatus;
            }

            @Override // java.lang.Runnable
            public void run() {
                GeoPoint geoPointFromPixels = (MapController.this.getMapView() == null || MapController.this.getMapView().getProjection() == null) ? null : MapController.this.d0.get().getProjection().fromPixels(this.a.winRound.left + (MapController.this.getScreenWidth() / 2), this.a.winRound.top + (MapController.this.getScreenHeight() / 2));
                if (geoPointFromPixels != null) {
                    MapController.CleanAfterDBClick(MapController.this.w, (float) geoPointFromPixels.getLongitudeE6(), (float) geoPointFromPixels.getLatitudeE6());
                }
                MapController.this.P = false;
            }
        }

        /* JADX INFO: renamed from: com.baidu.platform.comapi.map.MapController$b$b, reason: collision with other inner class name */
        class RunnableC0121b implements Runnable {
            RunnableC0121b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                com.baidu.mapsdkplatform.comapi.map.s mapStatusInner = MapController.this.getMapStatusInner();
                if (MapController.this.mListeners != null) {
                    for (int i = 0; i < MapController.this.mListeners.size(); i++) {
                        v vVar = MapController.this.mListeners.get(i);
                        if (vVar != null) {
                            vVar.d();
                            MapController.this.O = true;
                            vVar.a(mapStatusInner);
                        }
                    }
                }
            }
        }

        b() {
            super(Looper.getMainLooper());
        }

        @Override // com.baidu.platform.comapi.util.i
        public void a(Message message) {
            boolean z;
            NaviMapViewListener naviMapViewListener;
            NaviMapViewListener naviMapViewListener2;
            w wVar;
            g gVar;
            CaptureMapListener captureMapListener;
            if (message.what == 4000 && (captureMapListener = MapController.this.X) != null) {
                captureMapListener.onGetCaptureMap(message.arg2 == 1);
            }
            if (message.what == 519 && (gVar = MapController.this.Y) != null) {
                gVar.a();
            }
            if (message.what == 65304 && (wVar = MapController.this.mOverlayListener) != null) {
                wVar.a(message.arg2);
            }
            int i = message.what;
            if (i == 39) {
                if (((Long) message.obj).longValue() != MapController.this.w) {
                    return;
                }
                int i2 = message.arg1;
                if (i2 == 2) {
                    if (MapController.this.mListeners == null) {
                        return;
                    }
                    for (int i3 = 0; i3 < MapController.this.mListeners.size(); i3++) {
                        v vVar = MapController.this.mListeners.get(i3);
                        if (vVar != null) {
                            vVar.b();
                        }
                    }
                    MapController mapController = MapController.this;
                    mapController.mIsMoving = false;
                    mapController.mIsAnimating = false;
                } else if (i2 == 100) {
                    if (MapController.this.P) {
                        SoftReference<MapViewInterface> softReference = MapController.this.d0;
                        if (softReference == null || softReference.get() == null) {
                            return;
                        } else {
                            com.baidu.platform.comapi.util.j.a().execute(new a(MapController.this.getMapStatus()));
                        }
                    }
                    if (MapController.this.Q) {
                        MapController.this.Q = false;
                    }
                    MapController.this.B = false;
                    MapController mapController2 = MapController.this;
                    mapController2.mIsMoving = false;
                    mapController2.mIsAnimating = false;
                    if (mapController2.getMapViewListener() != null) {
                        MapController.this.getMapViewListener().onMapAnimationFinish();
                    }
                    if (MapController.this.isNaviMode() && (naviMapViewListener = MapController.this.e0) != null) {
                        naviMapViewListener.onMapAnimationFinish();
                    }
                    MapController mapController3 = MapController.this;
                    if (mapController3.mListeners != null && mapController3.O) {
                        com.baidu.mapsdkplatform.comapi.map.s mapStatusInner = MapController.this.getMapStatusInner();
                        for (int i4 = 0; i4 < MapController.this.mListeners.size(); i4++) {
                            v vVar2 = MapController.this.mListeners.get(i4);
                            if (vVar2 != null) {
                                vVar2.a(mapStatusInner);
                            }
                        }
                    }
                } else if (i2 == 200) {
                    MapController.this.mIsMoving = false;
                } else if (i2 != 300) {
                    if (i2 != 400) {
                        MapRenderModeChangeListener mapRenderModeChangeListener = MapController.this.a0;
                        if (mapRenderModeChangeListener != null) {
                            mapRenderModeChangeListener.onMapRenderModeChange(i2);
                        }
                        if (MapController.this.isNaviMode() && (naviMapViewListener2 = MapController.this.e0) != null) {
                            naviMapViewListener2.onMapRenderModeChange(message.arg1);
                        }
                    } else {
                        for (int i5 = 0; i5 < MapController.this.mListeners.size(); i5++) {
                            v vVar3 = MapController.this.mListeners.get(i5);
                            if (vVar3 != null) {
                                vVar3.onFirstMapTileLoaded();
                            }
                        }
                    }
                } else if (MapController.this.o != null) {
                    MapController.this.o.onFirstFrameDrawing(MapController.this);
                }
                MapController mapController4 = MapController.this;
                if (!mapController4.mIsMapLoadFinish && mapController4.z > 0 && MapController.this.y > 0 && MapController.this.getMapView() != null && MapController.this.getMapView().getProjection() != null && MapController.this.getMapView().getProjection().fromPixels(0, 0) != null) {
                    MapController.this.mIsMapLoadFinish = true;
                    com.baidu.platform.comapi.util.j.a(new RunnableC0121b(), 0L);
                }
                if (MapController.this.mListeners != null) {
                    for (int i10 = 0; i10 < MapController.this.mListeners.size(); i10++) {
                        v vVar4 = MapController.this.mListeners.get(i10);
                        if (vVar4 != null) {
                            vVar4.c();
                        }
                    }
                }
            } else if (i == 41) {
                if (((Long) message.obj).longValue() != MapController.this.w) {
                    return;
                }
                MapController mapController5 = MapController.this;
                if (mapController5.mListeners == null) {
                    return;
                }
                if (mapController5.mIsMoving || mapController5.mIsAnimating) {
                    com.baidu.mapsdkplatform.comapi.map.s mapStatusInner2 = mapController5.getMapStatusInner();
                    for (int i11 = 0; i11 < MapController.this.mListeners.size(); i11++) {
                        v vVar5 = MapController.this.mListeners.get(i11);
                        if (vVar5 != null) {
                            vVar5.b(mapStatusInner2);
                        }
                    }
                }
            } else if (i == 2082) {
                int i12 = message.arg1;
                if (i12 == 1003) {
                    z = true;
                    i12 = 0;
                } else {
                    z = false;
                }
                if (OpenLogUtil.isMapLogEnable()) {
                    com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("onMapRenderValidFrame isValid = " + z + "; errorCode = " + i12);
                }
                if (MapController.this.mListeners != null) {
                    for (int i13 = 0; i13 < MapController.this.mListeners.size(); i13++) {
                        v vVar6 = MapController.this.mListeners.get(i13);
                        if (vVar6 != null) {
                            vVar6.a(z, i12);
                        }
                    }
                }
            }
            if (message.what == 512) {
                int i14 = message.arg1;
                if (MapController.this.getMapViewListener() != null) {
                    MapController.this.getMapViewListener().onClickedPopup(i14);
                }
            }
            if (message.what == 50) {
                if (OpenLogUtil.isMapLogEnable()) {
                    com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("EngineMeassage IndoorMap msg.what = " + message.what + "; msg.arg1 = " + message.arg1);
                }
                MapController mapController6 = MapController.this;
                EngineMsgListener engineMsgListener = mapController6.b0;
                if (engineMsgListener != null) {
                    int i15 = message.arg1;
                    if (i15 == 1) {
                        MapController.this.b0.onEnterIndoorMapMode(mapController6.getFocusedBaseIndoorMapInfo());
                    } else if (i15 == 0) {
                        engineMsgListener.onExitIndoorMapMode();
                    }
                }
                MapController mapController7 = MapController.this;
                if (mapController7.mListeners == null) {
                    return;
                }
                IndoorMapInfo focusedBaseIndoorMapInfo = mapController7.getFocusedBaseIndoorMapInfo();
                for (int i16 = 0; i16 < MapController.this.mListeners.size(); i16++) {
                    v vVar7 = MapController.this.mListeners.get(i16);
                    if (vVar7 != null) {
                        int i17 = message.arg1;
                        if (i17 == 0) {
                            vVar7.a(false);
                            MapController.this.mMaxZoomLevel = 22.0f;
                        } else if (i17 == 1) {
                            if (MapController.this.getMapStatus().level < 18.0f || focusedBaseIndoorMapInfo == null) {
                                vVar7.a(false);
                                MapController.this.mMaxZoomLevel = 22.0f;
                            } else {
                                vVar7.a(true);
                                MapController.this.mMaxZoomLevel = 22.0f;
                            }
                        }
                    }
                }
            }
            if (message.what == 51) {
                MapController.this.setNetStatus(message.arg1);
            }
            if (message.what == 65301) {
                MapController mapController8 = MapController.this;
                if (mapController8.b0 != null) {
                    int i18 = message.arg1;
                    if (i18 == 1) {
                        mapController8.getMapBarData();
                    } else if (i18 == 0) {
                        com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.a());
                    }
                }
            }
        }
    }

    public MapController() {
        this.x = null;
        this.x = new b();
        b();
    }

    public static native int CleanAfterDBClick(long j, float f2, float f3);

    public static int GetAdaptKeyCode(int i) {
        switch (i) {
            case 19:
                return 17;
            case 20:
                return 19;
            case 21:
                return 16;
            case 22:
                return 18;
            default:
                return 0;
        }
    }

    public static native int MapProc(long j, int i, int i2, int i3, int i4, int i5, double d2, double d3, double d4, double d5);

    public static int getScaleDis(int i) {
        switch (i) {
            case 1:
                return 10000000;
            case 2:
                return 5000000;
            case 3:
                return 2000000;
            case 4:
                return 1000000;
            case 5:
                return 500000;
            case 6:
                return 200000;
            case 7:
                return 100000;
            case 8:
                return 50000;
            case 9:
                return 25000;
            case 10:
                return 20000;
            case 11:
                return androidx.media3.exoplayer.trackselection.a.DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS;
            case 12:
                return 5000;
            case 13:
                return 2000;
            case 14:
                return 1000;
            case 15:
                return 500;
            case 16:
                return LicenseCode.CODE_LICENSE_SERVICE_NO_PERMISSION;
            case 17:
                return 100;
            case 18:
                return 50;
            case 19:
                return 20;
            case 20:
                return 10;
            case 21:
                return 5;
            case 22:
                return 2;
            default:
                return 0;
        }
    }

    public float GetFZoomToBoundF(Bundle bundle, Bundle bundle2) {
        if (a()) {
            return this.v.GetFZoomToBoundF(bundle, bundle2);
        }
        return 0.0f;
    }

    public int MapMsgProc(int i, int i2, int i3) {
        return MapMsgProc(i, i2, i3, 0, 0, 0.0d, 0.0d, 0.0d, 0.0d);
    }

    public void SetStyleMode(int i) {
        setMapScene(i);
    }

    public void addOneOverlayItem(Bundle bundle) {
        this.v.addOneOverlayItem(bundle);
    }

    public void addStreetCustomMarker(Bundle bundle, Bitmap bitmap) {
        if (a()) {
            this.v.AddStreetCustomMarker(bundle, bitmap);
        }
    }

    public void animateTo(GeoPoint geoPoint, int i) {
        if (a()) {
            MapStatus mapStatus = getMapStatus();
            mapStatus.centerPtX = geoPoint.getLongitude();
            mapStatus.centerPtY = geoPoint.getLatitude();
            setMapStatusWithAnimation(mapStatus, i);
        }
    }

    public boolean cleanCache(MapLayerType mapLayerType) {
        AppBaseMap appBaseMap = this.v;
        return appBaseMap != null && appBaseMap.cleanCache(mapLayerType.b, false);
    }

    public void clearUniversalLayer() {
        if (a()) {
            this.v.clearUniversalLayer();
        }
    }

    public boolean createByDuplicateAppBaseMap(long j) {
        AppBaseMap appBaseMap = new AppBaseMap();
        this.v = appBaseMap;
        if (!appBaseMap.CreateByDuplicate(j)) {
            this.v = null;
            this.w = 0L;
            return false;
        }
        this.h0 = true;
        this.w = this.v.GetId();
        List<AppBaseMap> list = g;
        if (list != null) {
            list.add(this.v);
        }
        return true;
    }

    public void enablePOIAnimation(boolean z) {
        if (a()) {
            this.v.enablePOIAnimation(z);
        }
    }

    public void forceSetMapScene(int i) {
        this.l = i;
        if (a()) {
            this.v.setMapScene(this.l);
        }
    }

    public boolean forceSetMapThemeScene(int i, int i2, Bundle bundle) {
        this.m = i;
        this.l = i2;
        if (a()) {
            return this.v.setMapThemeScene(i, i2, bundle);
        }
        return false;
    }

    public float getAdapterZoomUnitsEx() {
        if (a()) {
            return this.v.GetAdapterZoomUnitsEx();
        }
        return 0.0f;
    }

    public AppBaseMap getBaseMap() {
        return this.v;
    }

    public int getCacheSize(MapLayerType mapLayerType) {
        AppBaseMap appBaseMap = this.v;
        if (appBaseMap == null) {
            return 0;
        }
        return appBaseMap.GetCacheSize(mapLayerType.b);
    }

    public CaptureMapListener getCaptureMapListener() {
        return this.X;
    }

    public String getCityInfoByID(int i) {
        AppBaseMap appBaseMap = this.v;
        if (appBaseMap != null) {
            return appBaseMap.GetCityInfoByID(i);
        }
        return null;
    }

    public MapStatus getCurrentMapStatus() {
        return a(false);
    }

    public float getCurrentZoomLevel() {
        Bundle bundleGetMapStatus;
        AppBaseMap appBaseMap = this.v;
        if (appBaseMap == null || (bundleGetMapStatus = appBaseMap.GetMapStatus(false)) == null) {
            return 4.0f;
        }
        return (float) bundleGetMapStatus.getDouble(MapBundleKey.MapObjKey.OBJ_LEVEL);
    }

    public IndoorMapInfo getFocusedBaseIndoorMapInfo() {
        String[] strArr;
        int[] iArr;
        if (!a()) {
            return null;
        }
        String strGetFocusedBaseIndoorMapInfo = this.v.GetFocusedBaseIndoorMapInfo();
        if (!TextUtils.isEmpty(strGetFocusedBaseIndoorMapInfo)) {
            try {
                JSONObject jSONObject = new JSONObject(strGetFocusedBaseIndoorMapInfo);
                String strOptString = jSONObject.optString("focusindoorid");
                String strOptString2 = jSONObject.optString("curfloor");
                int iOptInt = jSONObject.optInt("idrtype");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("floorlist");
                if (jSONArrayOptJSONArray != null) {
                    strArr = new String[jSONArrayOptJSONArray.length()];
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        arrayList.add(jSONArrayOptJSONArray.getString(i));
                    }
                    arrayList.toArray(strArr);
                } else {
                    strArr = null;
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("floorattribute");
                if (jSONArrayOptJSONArray2 != null) {
                    iArr = new int[jSONArrayOptJSONArray2.length()];
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        iArr[i2] = jSONArrayOptJSONArray2.optInt(i2);
                    }
                } else {
                    iArr = null;
                }
                return new IndoorMapInfo(strOptString, strOptString2, strArr, iArr, iOptInt, jSONObject.optInt("idrguide"), jSONObject.optString("idrsearch"));
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public com.baidu.platform.comapi.map.c0.c getGestureMonitor() {
        if (this.h == null) {
            this.h = new com.baidu.platform.comapi.map.c0.c(this);
        }
        return this.h;
    }

    public Bundle getGestureOptInfoForLog() {
        Bundle bundle = null;
        if (!this.E.a) {
            return null;
        }
        MapStatus mapStatus = getMapStatus();
        int intX = this.E.d.getIntX();
        int intY = this.E.d.getIntY();
        double dSqrt = Math.sqrt((intX * intX) + (intY * intY));
        boolean z = false;
        boolean z2 = dSqrt > 100.0d;
        float f2 = this.E.b;
        if (f2 > 0.0f && Math.abs(mapStatus.level - f2) >= 0.5d) {
            z = true;
        }
        if (z2 || z) {
            bundle = new Bundle();
            bundle.putDouble("pre_x", this.E.c.getLongitude());
            bundle.putDouble("pre_y", this.E.c.getLatitude());
            bundle.putFloat("pre_level", this.E.b);
        }
        this.E.a();
        return bundle;
    }

    public g getHideIndoorPopupListener() {
        return this.Y;
    }

    public EngineMsgListener getIndoorMapListener() {
        return this.b0;
    }

    public LatLng getLatLngGesturesCenter() {
        return this.r;
    }

    public List<v> getListeners() {
        return this.mListeners;
    }

    public boolean getMapBarData() {
        if (!a()) {
            return false;
        }
        Bundle bundle = new Bundle();
        this.v.getMapBarData(bundle);
        byte[] byteArray = new byte[0];
        String string = bundle.containsKey("uid") ? bundle.getString("uid") : null;
        String string2 = bundle.containsKey("searchbound") ? bundle.getString("searchbound") : null;
        String string3 = bundle.containsKey("curfloor") ? bundle.getString("curfloor") : null;
        if (bundle.containsKey("barinfo")) {
            byteArray = bundle.getByteArray("barinfo");
        }
        com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.b(string, string2, string3, byteArray));
        return true;
    }

    public boolean getMapBarShowData() {
        if (!a()) {
            return false;
        }
        return this.v.getMapBarData(new Bundle());
    }

    public boolean getMapClickEnable() {
        return this.A;
    }

    public MapControlMode getMapControlMode() {
        return this.j0;
    }

    public long getMapId() {
        return this.w;
    }

    public MapRenderModeChangeListener getMapRenderModeChangeListener() {
        return this.a0;
    }

    public int getMapScene() {
        if (a()) {
            return this.v.getMapScene();
        }
        return 0;
    }

    public MapStatus getMapStatus() {
        return a(true);
    }

    public com.baidu.mapsdkplatform.comapi.map.s getMapStatusInner() {
        if (!a()) {
            return null;
        }
        Bundle bundleGetMapStatus = this.v.GetMapStatus();
        com.baidu.mapsdkplatform.comapi.map.s sVar = new com.baidu.mapsdkplatform.comapi.map.s();
        sVar.a(bundleGetMapStatus);
        return sVar;
    }

    public int getMapTheme() {
        if (a()) {
            return this.v.getMapTheme();
        }
        return 0;
    }

    public MapViewInterface getMapView() {
        SoftReference<MapViewInterface> softReference = this.d0;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    public MapViewListener getMapViewListener() {
        return this.W;
    }

    public MapViewSurfaceListener getMapViewSurfaceListener() {
        return this.c0;
    }

    public NaviMapViewListener getNaviMapViewListener() {
        return this.e0;
    }

    public Point getPointGesturesCenter() {
        return this.q;
    }

    public String getProjectionPt(String str) {
        if (a()) {
            return this.v.getProjectionPt(str);
        }
        return null;
    }

    public int getScaleLevel(int i, int i2) {
        if (a()) {
            return this.v.getScaleLevel(i, i2);
        }
        return 0;
    }

    public int getSceneLayerScene() {
        return this.l;
    }

    public int getSceneLayerTheme() {
        return this.m;
    }

    public int getScreenHeight() {
        MapStatus.WinRound winRound = getMapStatus().winRound;
        int i = winRound.bottom - winRound.top;
        this.z = i;
        return i;
    }

    public int getScreenWidth() {
        MapStatus.WinRound winRound = getMapStatus().winRound;
        int i = winRound.right - winRound.left;
        this.y = i;
        return i;
    }

    public y getStreetArrowClickListener() {
        return this.Z;
    }

    public int getVMPMapCityCode() {
        if (this.v == null) {
            return 0;
        }
        Bundle bundle = new Bundle();
        bundle.putString("querytype", "map");
        this.v.GetVMPMapCityInfo(bundle);
        return bundle.getInt("code");
    }

    public int getVMPMapCityItsInfo() {
        if (this.v == null) {
            return 0;
        }
        Bundle bundle = new Bundle();
        bundle.putString("querytype", "its");
        this.v.GetVMPMapCityInfo(bundle);
        return bundle.getInt("rst");
    }

    public int getVMPMapCityLevel() {
        if (this.v == null) {
            return 0;
        }
        Bundle bundle = new Bundle();
        bundle.putString("querytype", "map");
        this.v.GetVMPMapCityInfo(bundle);
        return bundle.getInt(MapBundleKey.MapObjKey.OBJ_LEVEL);
    }

    public int getVMPMapCitySatInfo() {
        if (this.v == null) {
            return 0;
        }
        Bundle bundle = new Bundle();
        bundle.putString("querytype", "sat");
        this.v.GetVMPMapCityInfo(bundle);
        return bundle.getInt("rst");
    }

    public float getZoomLevel() {
        Bundle bundleGetMapStatus;
        AppBaseMap appBaseMap = this.v;
        if (appBaseMap == null || (bundleGetMapStatus = appBaseMap.GetMapStatus()) == null) {
            return 4.0f;
        }
        return (float) bundleGetMapStatus.getDouble(MapBundleKey.MapObjKey.OBJ_LEVEL);
    }

    public float getZoomToBound(Bundle bundle, int i, int i2) {
        if (a()) {
            return this.v.GetZoomToBound(bundle, i, i2);
        }
        return 0.0f;
    }

    public float getZoomToBoundF(Bundle bundle) {
        if (a()) {
            return this.v.GetZoomToBoundF(bundle);
        }
        return 0.0f;
    }

    public double getZoomUnitsInMeter() {
        Bundle bundleGetMapStatus;
        AppBaseMap baseMap = getBaseMap();
        if (baseMap != null && (bundleGetMapStatus = baseMap.GetMapStatus()) != null) {
            double d2 = bundleGetMapStatus.getFloat("adapterZoomUnits");
            if (d2 > 1.0E-4d) {
                return d2;
            }
        }
        return Math.pow(2.0d, 18.0f - getZoomLevel());
    }

    public void handleClick(MotionEvent motionEvent) {
        MapMsgProc(UIMsg.KEvent.V_WM_LBUTTONCLICK, 0, ((int) motionEvent.getX()) | (((int) motionEvent.getY()) << 16));
    }

    public void handleDoubleClickZoom(MotionEvent motionEvent) {
        if (this.H && System.currentTimeMillis() - this.N >= 100) {
            mapStatusChangeStart();
            this.mIsAnimating = true;
            float y = motionEvent.getY();
            float f2 = this.L - y;
            MapMsgProc(8193, 3, (int) ((f2 / (getScreenHeight() / 9.0f)) * 10000.0f));
            this.M = f2;
            this.L = y;
            com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.b0.d());
            if (!isNaviMode() || getNaviMapViewListener() == null) {
                return;
            }
            getNaviMapViewListener().onAction(521, null);
        }
    }

    public void handleDoubleDownClick(MotionEvent motionEvent) {
        this.G = true;
        this.K = motionEvent.getX();
        this.L = motionEvent.getY();
        this.N = System.currentTimeMillis();
        com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.b0.d());
    }

    public void handleDoubleTouch(MotionEvent motionEvent) {
        SoftReference<MapViewInterface> softReference;
        GeoPoint geoPointFromPixels;
        float latitudeE6;
        NaviMapViewListener naviMapViewListener;
        if (System.currentTimeMillis() - this.N > 150) {
            return;
        }
        if (isNaviMode() && (naviMapViewListener = this.e0) != null) {
            naviMapViewListener.onAction(513, motionEvent);
            return;
        }
        if (!this.F || (softReference = this.d0) == null || softReference.get() == null || this.d0.get().getProjection() == null) {
            return;
        }
        MapStatus mapStatus = getMapStatus();
        float x = motionEvent.getX() - (mapStatus.winRound.left + (getScreenWidth() / 2));
        float y = (motionEvent.getY() - (mapStatus.winRound.top + (getScreenHeight() / 2))) * (-1.0f);
        float longitudeE6 = 0.0f;
        if (isCompass || this.J) {
            geoPointFromPixels = this.d0.get().getProjection().fromPixels(mapStatus.winRound.left + (getScreenWidth() / 2), mapStatus.winRound.top + (getScreenHeight() / 2));
            x = 0.0f;
            y = 0.0f;
        } else if (this.q == null || !this.s) {
            LatLng latLng = this.r;
            geoPointFromPixels = (latLng == null || !this.s) ? this.d0.get().getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY()) : CoordUtil.ll2mc(latLng);
        } else {
            Projection projection = this.d0.get().getProjection();
            Point point = this.q;
            geoPointFromPixels = projection.fromPixels(point.x, point.y);
        }
        if (geoPointFromPixels != null) {
            longitudeE6 = (float) geoPointFromPixels.getLongitudeE6();
            latitudeE6 = (float) geoPointFromPixels.getLatitudeE6();
        } else {
            latitudeE6 = 0.0f;
        }
        this.P = true;
        Point point2 = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        if (geoPointFromPixels != null && this.mListeners != null) {
            for (int i = 0; i < this.mListeners.size(); i++) {
                v vVar = this.mListeners.get(i);
                if (vVar != null) {
                    vVar.a(geoPointFromPixels);
                    if (vVar.a(point2, getMapStatusInner())) {
                        return;
                    }
                }
            }
        }
        getGestureMonitor().a(this.d0.get().getZoomLevel() + 1.0f);
        mapStatusChangeStart();
        MapMsgProc(8195, ((int) motionEvent.getX()) | (((int) motionEvent.getY()) << 16), ((this.z / 2) << 16) | (this.y / 2), 0, 0, longitudeE6, latitudeE6, x, y);
        f = System.currentTimeMillis();
        procGestureForLog(false, null);
    }

    @SuppressLint({"FloatMath"})
    public boolean handleFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        if (!b || !this.U || !this.j) {
            return false;
        }
        float fSqrt = (float) (((double) (((float) Math.sqrt((f2 * f2) + (f3 * f3))) / (SysOSUtil.getInstance().getDensityDPI() / 310.0f))) * 1.3d);
        if (getMapControlMode() != MapControlMode.STREET && fSqrt < 300.0f) {
            this.B = false;
            return false;
        }
        this.B = true;
        if (this.mListeners != null) {
            com.baidu.mapsdkplatform.comapi.map.s mapStatusInner = getMapStatusInner();
            for (int i = 0; i < this.mListeners.size(); i++) {
                v vVar = this.mListeners.get(i);
                if (vVar != null && vVar.a(motionEvent2, f2, f3, mapStatusInner)) {
                    this.g0 = false;
                    return false;
                }
            }
        }
        getGestureMonitor().a();
        mapStatusChangeStart();
        MapMsgProc(34, (int) fSqrt, (((int) motionEvent2.getY()) << 16) | ((int) motionEvent2.getX()));
        if (getMapViewListener() != null) {
            com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.b0.c());
        }
        this.g0 = false;
        if (this.mListeners != null) {
            for (int i2 = 0; i2 < this.mListeners.size(); i2++) {
                v vVar2 = this.mListeners.get(i2);
                if (vVar2 != null) {
                    vVar2.a(motionEvent2);
                }
            }
        }
        return true;
    }

    public boolean handleKeyEvent(int i, KeyEvent keyEvent) {
        int iGetAdaptKeyCode = GetAdaptKeyCode(i);
        if (iGetAdaptKeyCode == 0) {
            return false;
        }
        MapMsgProc(1, iGetAdaptKeyCode, 0);
        return true;
    }

    public void handleLongClick(MotionEvent motionEvent) {
        MapMsgProc(UIMsg.KEvent.V_WM_LBUTTONLONGCLICK, 0, ((int) motionEvent.getX()) | (((int) motionEvent.getY()) << 16));
    }

    public int handleMapModeGet() {
        return MapMsgProc(4113, 0, 0);
    }

    public boolean handlePopupClick(int i, int i2) {
        return false;
    }

    public void handleRightClick() {
        MapMsgProc(UIMsg.KEvent.V_WM_RBUTTONCLICK, 0, 0);
    }

    public void handleStreetscapeDoubleTouch(MotionEvent motionEvent) {
        float longitudeE6;
        float latitudeE6;
        SoftReference<MapViewInterface> softReference = this.d0;
        if (softReference == null || softReference.get() == null || this.d0.get().getProjection() == null) {
            return;
        }
        MapStatus mapStatus = getMapStatus();
        Projection projection = this.d0.get().getProjection();
        MapStatus.WinRound winRound = mapStatus.winRound;
        GeoPoint geoPointFromPixels = projection.fromPixels(winRound.left + (this.y / 2), winRound.top + (this.z / 2));
        if (geoPointFromPixels != null) {
            longitudeE6 = (float) geoPointFromPixels.getLongitudeE6();
            latitudeE6 = (float) geoPointFromPixels.getLatitudeE6();
        } else {
            longitudeE6 = 0.0f;
            latitudeE6 = 0.0f;
        }
        MapMsgProc(8195, (((int) motionEvent.getY()) << 16) | ((int) motionEvent.getX()), ((this.z / 2) << 16) | (this.y / 2), 0, 0, longitudeE6, latitudeE6, 0.0d, 0.0d);
    }

    public boolean handleTouchEvent(MotionEvent motionEvent) {
        if (!a()) {
            return false;
        }
        if (!this.B) {
            this.i0.a(motionEvent);
        }
        if (motionEvent.getPointerCount() == 2) {
            this.i = true;
            b = false;
            c();
            procGestureForLog(false, null);
        }
        if (motionEvent.getAction() != 2 && this.G) {
            this.i = true;
            c();
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.i = true;
            a(motionEvent);
        } else if (action == 1) {
            b = true;
            this.i = true;
            handleTouchUp(motionEvent);
        } else {
            if (action != 2) {
                return false;
            }
            if (this.G) {
                handleDoubleClickZoom(motionEvent);
            } else if (this.U) {
                handleTouchMove(motionEvent);
            }
        }
        if (this.mListeners != null) {
            for (int i = 0; i < this.mListeners.size(); i++) {
                v vVar = this.mListeners.get(i);
                if (vVar != null) {
                    vVar.a(motionEvent);
                }
            }
        }
        return true;
    }

    public boolean handleTouchMove(MotionEvent motionEvent) {
        if (!b || System.currentTimeMillis() - f < 300) {
            return true;
        }
        int i = 0;
        if (this.mHasMapObjDraging) {
            if (getMapView() != null && getMapView().getProjection() != null) {
                GeoPoint geoPointFromPixels = getMapView().getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY());
                if (this.mListeners != null) {
                    while (i < this.mListeners.size()) {
                        v vVar = this.mListeners.get(i);
                        if (vVar != null && geoPointFromPixels != null) {
                            vVar.g(geoPointFromPixels);
                        }
                        i++;
                    }
                }
            }
            return true;
        }
        if (this.mHasBmDrawItemDraging) {
            if (getMapView() != null && getMapView().getProjection() != null) {
                GeoPoint geoPointFromPixels2 = getMapView().getProjection().fromPixels((int) motionEvent.getX(), (int) motionEvent.getY());
                if (this.mListeners != null) {
                    while (i < this.mListeners.size()) {
                        v vVar2 = this.mListeners.get(i);
                        if (vVar2 != null && geoPointFromPixels2 != null) {
                            vVar2.c(geoPointFromPixels2);
                        }
                        i++;
                    }
                }
            }
            return true;
        }
        float fAbs = Math.abs(motionEvent.getX() - c);
        float fAbs2 = Math.abs(motionEvent.getY() - d);
        double density = SysOSUtil.getInstance().getDensity();
        if (density > 1.5d) {
            density *= 1.5d;
        }
        float f2 = (float) density;
        if (e && fAbs / f2 <= 3.0f && fAbs2 / f2 <= 3.0f) {
            return true;
        }
        e = false;
        if (isCompass) {
            com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.b0.a());
        }
        procGestureForLog(true, new com.baidu.platform.comapi.basestruct.Point(fAbs, fAbs2));
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        float x2 = c - motionEvent.getX();
        float y2 = d - motionEvent.getY();
        Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        Point point2 = new Point((int) (motionEvent.getRawX() + x2), (int) (motionEvent.getRawY() + y2));
        if (x < 0) {
            x = 0;
        }
        if (y < 0) {
            y = 0;
        }
        if (this.mListeners != null) {
            com.baidu.mapsdkplatform.comapi.map.s mapStatusInner = getMapStatusInner();
            for (int i2 = 0; i2 < this.mListeners.size(); i2++) {
                v vVar3 = this.mListeners.get(i2);
                if (vVar3 != null && vVar3.c(point2, point, mapStatusInner)) {
                    this.B = false;
                    this.p = true;
                    this.g0 = true;
                    return false;
                }
            }
        }
        if (this.i) {
            getGestureMonitor().d();
            this.i = false;
        }
        mapStatusChangeStart();
        MapMsgProc(3, 0, (y << 16) | x);
        com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.b0.b(false, true));
        this.B = false;
        this.p = true;
        this.g0 = true;
        return false;
    }

    public boolean handleTouchSingleClick(MotionEvent motionEvent) {
        NaviMapViewListener naviMapViewListener;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (b(x, y) || handlePopupClick(x, y)) {
            return true;
        }
        if (OverlayUtil.isOverlayUpgrade() && a(x, y, this.u)) {
            return true;
        }
        this.u = c(x, y);
        if (a(1, x, y)) {
            return true;
        }
        if (this.A && a(x, y)) {
            return true;
        }
        if (isNaviMode() && (naviMapViewListener = this.e0) != null) {
            naviMapViewListener.onAction(514, motionEvent);
        }
        if (getMapViewListener() == null) {
            return false;
        }
        getMapViewListener().onClickedBackground((int) motionEvent.getX(), (int) motionEvent.getY());
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code duplicated, block: B:75:0x0115  */
    /* JADX WARN: Code duplicated, block: B:77:0x0119  */
    /* JADX WARN: Code duplicated, block: B:86:0x012e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0138  */
    public boolean handleTouchUp(MotionEvent motionEvent) {
        int i;
        v vVar;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (x < 0) {
            x = 0;
        }
        if (y < 0) {
            y = 0;
        }
        if (this.mHasMapObjDraging) {
            if (this.mListeners != null && getMapView() != null && getMapView().getProjection() != null) {
                GeoPoint geoPointFromPixels = getMapView().getProjection().fromPixels(x, y);
                for (int i2 = 0; i2 < this.mListeners.size(); i2++) {
                    v vVar2 = this.mListeners.get(i2);
                    if (vVar2 != null && geoPointFromPixels != null) {
                        vVar2.e(geoPointFromPixels);
                    }
                }
            }
            this.mHasMapObjDraging = false;
            return true;
        }
        if (this.mHasBmDrawItemDraging) {
            if (this.mListeners != null && getMapView() != null && getMapView().getProjection() != null) {
                GeoPoint geoPointFromPixels2 = getMapView().getProjection().fromPixels(x, y);
                for (int i3 = 0; i3 < this.mListeners.size(); i3++) {
                    v vVar3 = this.mListeners.get(i3);
                    if (vVar3 != null && geoPointFromPixels2 != null) {
                        vVar3.f(geoPointFromPixels2);
                    }
                }
            }
            this.mHasBmDrawItemDraging = false;
            return true;
        }
        if (b) {
            MapMsgProc(5, 0, x | (y << 16));
        }
        if (!this.B && getMapViewListener() != null) {
            getMapViewListener().onMapAnimationFinish();
        }
        if (!this.B && isNaviMode() && getNaviMapViewListener() != null) {
            getNaviMapViewListener().onMapAnimationFinish();
        }
        boolean z = motionEvent.getEventTime() - this.f0 < 300 && Math.abs(motionEvent.getX() - c) < 10.0f && Math.abs(motionEvent.getY() - d) < 10.0f;
        com.baidu.mapsdkplatform.comapi.map.s mapStatusInner = getMapStatusInner();
        if (!this.B) {
            if (!z) {
                float f2 = mapStatusInner.a;
                if (f2 >= this.mMaxZoomLevel || f2 < this.mMinZoomLevel) {
                    if (this.g0) {
                        if (!this.P && !this.Q && !this.mIsAnimating && this.mListeners != null) {
                            for (i = 0; i < this.mListeners.size(); i++) {
                                vVar = this.mListeners.get(i);
                                if (vVar != null) {
                                    vVar.a(mapStatusInner);
                                }
                            }
                            this.mIsMoving = false;
                        }
                    }
                } else if (!this.P) {
                    while (i < this.mListeners.size()) {
                        vVar = this.mListeners.get(i);
                        if (vVar != null) {
                            vVar.a(mapStatusInner);
                        }
                    }
                    this.mIsMoving = false;
                }
            } else if (this.g0) {
                if (!this.P) {
                    while (i < this.mListeners.size()) {
                        vVar = this.mListeners.get(i);
                        if (vVar != null) {
                            vVar.a(mapStatusInner);
                        }
                    }
                    this.mIsMoving = false;
                }
            }
        }
        this.g0 = false;
        this.B = false;
        com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.b0.b(true, false));
        com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.b0.c());
        return true;
    }

    public boolean handleTrackballEvent(MotionEvent motionEvent) {
        int i;
        if (!a()) {
            return false;
        }
        if (motionEvent.getAction() == 2) {
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            if (rawX > 0.0f) {
                i = 18;
            } else {
                i = rawX < 0.0f ? 16 : 0;
            }
            if (rawY > 0.0f) {
                i = 19;
            } else if (rawY < 0.0f) {
                i = 17;
            }
            if (i == 0) {
                return false;
            }
            MapMsgProc(1, i, 0);
        }
        return true;
    }

    public boolean handleZoomTo(int i) {
        if (i == 0) {
            MapMsgProc(4097, -1, 0);
        } else if (i == 1) {
            MapMsgProc(4096, -1, 0);
        }
        return false;
    }

    public boolean importMapTheme(int i) {
        if (a()) {
            return this.v.importMapTheme(i);
        }
        return false;
    }

    public void initAppBaseMap() {
        if (g.size() == 0) {
            initBaseMap();
        } else {
            createByDuplicateAppBaseMap(g.get(0).GetId());
        }
    }

    public void initBaseMap() {
        AppBaseMap appBaseMap = new AppBaseMap();
        this.v = appBaseMap;
        appBaseMap.Create();
        this.w = this.v.GetId();
        List<AppBaseMap> list = g;
        if (list != null) {
            list.add(this.v);
        }
    }

    public void initMapResources(Bundle bundle) {
        if (this.C || bundle == null || this.v == null) {
            return;
        }
        boolean z = SysOSUtil.getInstance().getDensityDPI() >= 180;
        this.nearlyRadius = (SysOSUtil.getInstance().getDensityDPI() * 25) / 240;
        String string = bundle.getString("modulePath");
        String string2 = bundle.getString("appSdcardPath");
        String string3 = bundle.getString("appCachePath");
        String string4 = bundle.getString("appSecondCachePath");
        String string5 = bundle.getString("engineErrorPath");
        int i = bundle.getInt("mapTmpMax");
        int i2 = bundle.getInt("domTmpMax");
        int i3 = bundle.getInt("itsTmpMax");
        int i4 = bundle.getInt("ssgTmpMax");
        String str = z ? "/h/" : "/l/";
        String str2 = string + "/cfg";
        String str3 = str2 + "/a/";
        String str4 = string2 + "/BaiduMapSDKNew/vmp" + str;
        String str5 = string2 + "/vmp" + str;
        String str6 = string3 + "/tmp/";
        Bundle bundle2 = new Bundle();
        bundle2.putString("cfgdataroot", str3);
        bundle2.putString("vmpdataroot", str4);
        bundle2.putString("tmpdataroot", str6);
        bundle2.putString("tmpdatapast", string4 + "/tmp/");
        bundle2.putString("importroot", str5);
        bundle2.putString("stylerespath", str2 + "/a/");
        if (string5 != null && string5.length() > 0) {
            bundle2.putString("engineerrorpath", string5);
        }
        if (this.y <= 0 || this.z <= 0) {
            this.y = SysOSUtil.getInstance().getScreenWidth();
            this.z = SysOSUtil.getInstance().getScreenWidth();
        }
        if (OpenLogUtil.isMapLogEnable()) {
            com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("MapControl init screenWidth: " + this.y + "; screenHeight: " + this.z);
        }
        bundle2.putInt("cx", this.y);
        bundle2.putInt("cy", this.z);
        bundle2.putInt("ndpi", SysOSUtil.getInstance().getDensityDPI());
        bundle2.putFloat("fdpi", SysOSUtil.getInstance().getDensityDPI());
        bundle2.putInt("maptmpmax", i);
        bundle2.putInt("domtmpmax", i2);
        bundle2.putInt("itstmpmax", i3);
        bundle2.putInt("ssgtmpmax", i4);
        bundle2.putInt("pathchange", 0);
        if (bundle.containsKey("maptheme")) {
            bundle2.putInt("maptheme", bundle.getInt("maptheme"));
        }
        if (bundle.containsKey("mapscene")) {
            bundle2.putInt("mapscene", bundle.getInt("mapscene"));
        }
        if (bundle.containsKey("fontsizelevel")) {
            bundle2.putInt("fontsizelevel", bundle.getInt("fontsizelevel"));
        }
        if (!JNIInitializer.isUserTest()) {
            JNIInitializer.isDebug();
        }
        if (this.v.initWithOptions(bundle2, false)) {
            this.v.SetMapStatus(bundle);
            this.C = true;
            return;
        }
        LogInstrumentation.e(a, "MapControl init fail!");
        if (OpenLogUtil.isMapLogEnable()) {
            com.baidu.mapsdkplatform.comapi.commonutils.b.a().a("MapControl init fail");
        }
        HashMap map = new HashMap();
        map.put("E", "0");
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "M", "0.2", map);
    }

    public boolean is3DGestureEnable() {
        return this.R;
    }

    public boolean isBaseIndoorMapMode() {
        if (a()) {
            return this.v.IsBaseIndoorMapMode();
        }
        return false;
    }

    public boolean isCanTouchMove() {
        return this.U;
    }

    public boolean isDoubleClickMoveZoom() {
        return this.H;
    }

    public boolean isDoubleClickZoom() {
        return this.F;
    }

    public boolean isDuplicate() {
        return this.h0;
    }

    public boolean isEnableDMoveZoom() {
        return this.G;
    }

    public boolean isEnableIndoor3D() {
        if (a()) {
            return this.v.isEnableIndoor3D();
        }
        return true;
    }

    public boolean isEnableZoom() {
        return this.T;
    }

    public boolean isEnlargeCenterWithDoubleClickEnabled() {
        return this.J;
    }

    public boolean isFlingEnabled() {
        return this.j;
    }

    public boolean isInFocusBarBorder(GeoPoint geoPoint, double d2) {
        return a() && geoPoint != null && this.v.IsPointInFocusBarBorder(geoPoint.getLongitude(), geoPoint.getLatitude(), d2);
    }

    public boolean isInFocusIndoorBuilding(GeoPoint geoPoint) {
        return a() && geoPoint != null && this.v.IsPointInFocusIDRBorder(geoPoint.getLongitude(), geoPoint.getLatitude());
    }

    public boolean isMapAnimationRunning() {
        if (a()) {
            return this.v.isAnimationRunning();
        }
        return false;
    }

    public boolean isMovedMap() {
        return this.p;
    }

    public boolean isNaviMode() {
        if (a()) {
            return this.v.isNaviMode();
        }
        return false;
    }

    public boolean isOverlookGestureEnable() {
        return this.S;
    }

    public boolean isPressedOnPopup(int i, int i2) {
        return false;
    }

    public boolean isSetBackgroundDraw() {
        AppBaseMap appBaseMap = this.v;
        if (appBaseMap == null) {
            return false;
        }
        return appBaseMap.isSupBackgroundDraw();
    }

    public boolean isStreetArrowShown() {
        if (a()) {
            return this.v.IsStreetArrowShown();
        }
        return false;
    }

    public boolean isStreetCustomMarkerShown() {
        if (a()) {
            return this.v.IsStreetCustomMarkerShown();
        }
        return false;
    }

    public boolean isStreetPOIMarkerShown() {
        if (a()) {
            return this.v.IsStreetPOIMarkerShown();
        }
        return false;
    }

    public boolean isStreetRoadClickable() {
        if (a()) {
            return this.v.IsStreetRoadClickable();
        }
        return false;
    }

    public boolean isTwoTouchClickZoomEnabled() {
        return this.I;
    }

    public void mapStatusChangeStart() {
        if (this.mIsMoving) {
            return;
        }
        this.mIsMoving = true;
        this.mIsAnimating = false;
        if (this.mListeners != null) {
            com.baidu.mapsdkplatform.comapi.map.s mapStatusInner = getMapStatusInner();
            for (int i = 0; i < this.mListeners.size(); i++) {
                v vVar = this.mListeners.get(i);
                if (vVar != null) {
                    vVar.c(mapStatusInner);
                }
            }
        }
    }

    public void onPause() {
        if (a()) {
            this.v.OnPause();
        }
    }

    public void onResume() {
        if (a()) {
            this.v.OnResume();
        }
    }

    public void procGestureForLog(boolean z, com.baidu.platform.comapi.basestruct.Point point) {
        if (!this.E.a) {
            MapStatus mapStatus = getMapStatus();
            a aVar = this.E;
            aVar.a = true;
            aVar.b = mapStatus.level;
            aVar.c = new GeoPoint(mapStatus.centerPtX, mapStatus.centerPtY);
            this.E.d = new com.baidu.platform.comapi.basestruct.Point(0, 0);
        }
        if (z) {
            int iAbs = Math.abs(point.getIntX());
            int iAbs2 = Math.abs(point.getIntY());
            com.baidu.platform.comapi.basestruct.Point point2 = this.E.d;
            point2.setIntX(point2.getIntX() + iAbs);
            com.baidu.platform.comapi.basestruct.Point point3 = this.E.d;
            point3.setIntY(point3.getIntY() + iAbs2);
        }
    }

    public void recycleMemory(RecycleMemoryLevel recycleMemoryLevel) {
        if (a()) {
            this.v.recycleMemory(recycleMemoryLevel.getLevel());
        }
    }

    public void registMapViewListener(v vVar) {
        List<v> list;
        if (vVar == null || (list = this.mListeners) == null) {
            return;
        }
        list.add(vVar);
    }

    public void removeOneOverlayItem(Bundle bundle) {
        this.v.removeOneOverlayItem(bundle);
    }

    public void removeStreetAllCustomMarker() {
        if (a()) {
            this.v.RemoveStreetAllCustomMarker();
        }
    }

    public void removeStreetCustomMarker(String str) {
        if (a()) {
            this.v.RemoveStreetCustomMaker(str);
        }
    }

    public void saveScreenToLocal(String str, int i, int i2, int i3, int i4) {
        if (!a() || TextUtils.isEmpty(str)) {
            return;
        }
        String string = null;
        if (i3 != 0 && i4 != 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("x", i);
                jSONObject.put("y", i2);
                jSONObject.put("width", i3);
                jSONObject.put("height", i4);
                string = JSONObjectInstrumentation.toString(jSONObject);
            } catch (Exception unused) {
            }
        }
        this.v.SaveScreenToLocal(str, string);
    }

    public void scrollBy(int i, int i2) {
        if (i == 0 && i2 == 0) {
            return;
        }
        MapStatus.WinRound winRound = getMapStatus().winRound;
        d(winRound.left + (this.y / 2) + i, winRound.top + (this.z / 2) + i2);
    }

    public void set3DGestureEnable(boolean z) {
        this.R = z;
    }

    public void setActingTwoClickZoom(boolean z) {
        this.Q = z;
    }

    public void setAllStreetCustomMarkerVisibility(boolean z) {
        if (a()) {
            this.v.SetAllStreetCustomMarkerVisibility(z);
        }
    }

    public void setCanTouchMove(boolean z) {
        this.U = z;
    }

    public void setCaptureMapListener(CaptureMapListener captureMapListener) {
        this.X = captureMapListener;
    }

    public void setDoubleClickGesturesCenter(boolean z) {
        this.s = z;
    }

    public void setDoubleClickMoveZoomEnable(boolean z) {
        this.H = z;
    }

    public void setDoubleClickZoom(boolean z) {
        this.F = z;
    }

    public void setEnableIndoor3D(boolean z) {
        if (a()) {
            this.v.setEnableIndoor3D(z);
        }
    }

    public void setEnableZoom(boolean z) {
        this.T = z;
    }

    public void setEngineMsgListener(EngineMsgListener engineMsgListener) {
        this.b0 = engineMsgListener;
    }

    public void setEnlargeCenterWithDoubleClickEnable(boolean z) {
        this.J = z;
    }

    public void setFlingEnable(boolean z) {
        this.j = z;
    }

    public void setHideIndoorPopupListener(g gVar) {
        this.Y = gVar;
    }

    public void setInertialAnimation(boolean z) {
        this.mIsInertialAnimation = z;
        this.P = z;
        this.Q = z;
    }

    public void setLatLngGesturesCenter(LatLng latLng) {
        this.r = latLng;
    }

    public boolean setLayerSceneMode(long j, MapSceneMode mapSceneMode) {
        if (a()) {
            return this.v.SetLayerSceneMode(j, mapSceneMode.getMode());
        }
        return false;
    }

    public void setMapClickEnable(boolean z) {
        this.A = z;
    }

    public int setMapControlMode(MapControlMode mapControlMode) {
        if (!a()) {
            return -1;
        }
        this.j0 = mapControlMode;
        return this.v.SetMapControlMode(mapControlMode.b);
    }

    public void setMapFirstFrameCallback(MapFirstFrameCallback mapFirstFrameCallback) {
        this.o = mapFirstFrameCallback;
    }

    public void setMapRenderModeChangeListener(MapRenderModeChangeListener mapRenderModeChangeListener) {
        this.a0 = mapRenderModeChangeListener;
    }

    public void setMapScene(int i) {
        if (i == getMapScene()) {
            return;
        }
        this.l = i;
        if (a()) {
            this.v.setMapScene(this.l);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setMapStatus(MapStatus mapStatus, boolean z) {
        if (!a() || mapStatus == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, mapStatus.level);
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, mapStatus.rotation);
        bundle.putDouble("overlooking", mapStatus.overlooking);
        bundle.putDouble("centerptx", mapStatus.centerPtX);
        bundle.putDouble("centerpty", mapStatus.centerPtY);
        bundle.putDouble("centerptz", mapStatus.centerPtZ);
        bundle.putInt("left", mapStatus.winRound.left);
        bundle.putInt("right", mapStatus.winRound.right);
        bundle.putInt("top", mapStatus.winRound.top);
        bundle.putInt("bottom", mapStatus.winRound.bottom);
        bundle.putLong("gleft", mapStatus.geoRound.left);
        bundle.putLong("gbottom", mapStatus.geoRound.bottom);
        bundle.putLong("gtop", mapStatus.geoRound.top);
        bundle.putLong("gright", mapStatus.geoRound.right);
        bundle.putFloat("yoffset", mapStatus.yOffset);
        bundle.putFloat("xoffset", mapStatus.xOffset);
        bundle.putInt("animation", 0);
        bundle.putInt("animatime", 0);
        bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
        bundle.putString("panoid", mapStatus.panoId);
        bundle.putInt("autolink", z ? 1 : 0);
        bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
        bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
        bundle.putInt("ssext", mapStatus.streetExt);
        bundle.putFloat("adapterZoomUnits", mapStatus.adapterZoomUnits);
        this.v.SetMapStatus(bundle);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setMapStatusWithAnimation(MapStatus mapStatus, int i, boolean z) {
        if (!a() || this.v == null || mapStatus == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, mapStatus.level);
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, mapStatus.rotation);
        bundle.putDouble("overlooking", mapStatus.overlooking);
        bundle.putDouble("centerptx", mapStatus.centerPtX);
        bundle.putDouble("centerpty", mapStatus.centerPtY);
        bundle.putDouble("centerptz", mapStatus.centerPtZ);
        bundle.putInt("left", mapStatus.winRound.left);
        bundle.putInt("right", mapStatus.winRound.right);
        bundle.putInt("top", mapStatus.winRound.top);
        bundle.putInt("bottom", mapStatus.winRound.bottom);
        bundle.putLong("gleft", mapStatus.geoRound.left);
        bundle.putLong("gright", mapStatus.geoRound.right);
        bundle.putLong("gbottom", mapStatus.geoRound.bottom);
        bundle.putLong("gtop", mapStatus.geoRound.top);
        bundle.putFloat("xoffset", mapStatus.xOffset);
        bundle.putFloat("yoffset", mapStatus.yOffset);
        bundle.putInt("animation", 1);
        bundle.putInt("animatime", i);
        bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
        bundle.putString("panoid", mapStatus.panoId);
        bundle.putInt("autolink", z ? 1 : 0);
        bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
        bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
        bundle.putInt("ssext", mapStatus.streetExt);
        bundle.putFloat("roadOffsetX", mapStatus.roadOffsetX);
        bundle.putFloat("roadOffsetY", mapStatus.roadOffsetY);
        bundle.putFloat("adapterZoomUnits", mapStatus.adapterZoomUnits);
        this.v.SetMapStatus(bundle);
    }

    public boolean setMapTheme(int i, Bundle bundle) {
        if (!a()) {
            return false;
        }
        if (this.v.getMapTheme() == i) {
            return true;
        }
        this.m = i;
        return this.v.setMapTheme(i, bundle);
    }

    public boolean setMapThemeScene(int i, int i2, Bundle bundle) {
        if (!a()) {
            return false;
        }
        if (this.v.getMapTheme() == i && this.v.getMapScene() == i2) {
            return true;
        }
        this.m = i;
        this.l = i2;
        return this.v.setMapThemeScene(i, i2, bundle);
    }

    public void setMapViewInterface(MapViewInterface mapViewInterface) {
        this.d0 = new SoftReference<>(mapViewInterface);
    }

    public void setMapViewListener(MapViewListener mapViewListener) {
        this.W = mapViewListener;
    }

    public void setMapViewSurfaceListener(MapViewSurfaceListener mapViewSurfaceListener) {
        this.c0 = mapViewSurfaceListener;
    }

    public void setMaxAndMinZoomLevel(float f2, float f3) {
        this.mMaxZoomLevel = f2;
        this.mMinZoomLevel = f3;
    }

    public void setNaviMapViewListener(NaviMapViewListener naviMapViewListener) {
        this.e0 = naviMapViewListener;
    }

    public void setNetStatus(int i) {
        EngineMsgListener engineMsgListener = this.b0;
        if (engineMsgListener == null) {
            return;
        }
        if (i == 1) {
            engineMsgListener.onLongLinkConnect();
        } else if (i == 2 && this.k != i) {
            engineMsgListener.onLongLinkDisConnect();
        }
        this.k = i;
    }

    public void setOverlayListener(w wVar) {
        this.mOverlayListener = wVar;
    }

    public void setOverlayMapCallBack(p pVar) {
        AppBaseMap appBaseMap;
        if (pVar == null || (appBaseMap = this.v) == null) {
            return;
        }
        appBaseMap.SetCallback(pVar);
    }

    public void setOverlookGestureEnable(boolean z) {
        this.S = z;
    }

    public void setPointGesturesCenter(Point point) {
        this.q = point;
    }

    public void setRecommendPOIScene(RecommendPoiScene recommendPoiScene) {
        if (a()) {
            this.v.setRecommendPOIScene(recommendPoiScene.value);
        }
    }

    public void setSDKLayerBelowBmLayer(boolean z) {
        this.V = z;
    }

    public void setScreenSize(int i, int i2) {
        this.y = i;
        this.z = i2;
    }

    public void setStreetArrowClickListener(y yVar) {
        this.Z = yVar;
    }

    public void setStreetArrowShow(boolean z) {
        if (a()) {
            this.v.SetStreetArrowShow(z);
        }
    }

    public void setStreetMarkerClickable(String str, boolean z) {
        if (a()) {
            this.v.SetStreetMarkerClickable(str, z);
        }
    }

    public void setStreetRoadClickable(boolean z) {
        if (a()) {
            this.v.SetStreetRoadClickable(z);
        }
    }

    public void setStyleMode(MapStyleMode mapStyleMode) {
        if (a()) {
            this.v.SetStyleMode(mapStyleMode.getMode());
        }
    }

    public void setSupBackgroundDraw(boolean z) {
        AppBaseMap appBaseMap = this.v;
        if (appBaseMap == null) {
            return;
        }
        appBaseMap.setSupBackgroundDraw(z);
    }

    public void setTargetStreetCustomMarkerVisibility(boolean z, String str) {
        if (a()) {
            this.v.SetTargetStreetCustomMarkerVisibility(z, str);
        }
    }

    public void setTravelMode(boolean z) {
        this.n = z;
    }

    public void setTwoTouchClickZoomEnabled(boolean z) {
        this.I = z;
    }

    public void setUniversalFilter(String str) {
        if (a()) {
            this.v.setUniversalFilter(str);
        }
    }

    public void showBaseIndoorMap(boolean z) {
        if (a()) {
            this.v.ShowBaseIndoorMap(z);
        }
    }

    public void showStreetPOIMarker(boolean z) {
        if (a()) {
            this.v.ShowStreetPOIMarker(z);
        }
    }

    public void showUniversalLayer(Bundle bundle) {
        if (a()) {
            this.v.showUniversalLayer(bundle);
        }
    }

    public void startIndoorAnimation() {
        if (a()) {
            this.v.StartIndoorAnimation();
        }
    }

    public boolean switchBaseIndoorMapFloor(String str, String str2) {
        if (a()) {
            return this.v.SwitchBaseIndoorMapFloor(str, str2);
        }
        return false;
    }

    public void unInit() {
        AppBaseMap appBaseMap;
        d();
        Handler handler = this.x;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.x = null;
        }
        List<AppBaseMap> list = g;
        if (list != null) {
            list.remove(this.v);
        }
        List<v> list2 = this.mListeners;
        if (list2 != null) {
            list2.clear();
        }
        if (this.C && (appBaseMap = this.v) != null) {
            appBaseMap.Release();
            this.v = null;
            this.C = false;
        }
        if (this.a0 != null) {
            this.a0 = null;
        }
    }

    public void unInitForMultiTextureView() {
        AppBaseMap appBaseMap;
        if (!this.C || (appBaseMap = this.v) == null) {
            return;
        }
        appBaseMap.Release();
        this.v = null;
        this.C = false;
    }

    public void updateDrawFPS() {
        if (a()) {
            this.v.updateDrawFPS();
        }
    }

    public void updateOneOverlayItem(Bundle bundle) {
        this.v.updateOneOverlayItem(bundle);
    }

    public int MapMsgProc(int i, int i2, int i3, int i4, int i5, double d2, double d3, double d4, double d5) {
        if (a()) {
            return MapProc(this.w, i, i2, i3, i4, i5, d2, d3, d4, d5);
        }
        return -1;
    }

    private boolean a() {
        return this.C && this.v != null;
    }

    private boolean b(int i, int i2) {
        JSONObject jSONObject;
        int i3;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        ArrayList arrayList;
        String str9 = MapBundleKey.MapObjKey.OBJ_GEO;
        String str10 = MapBundleKey.MapObjKey.OBJ_SL_INDEX;
        String str11 = "in";
        String str12 = MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION;
        String str13 = MapBundleKey.MapObjKey.OBJ_TYPE;
        String str14 = MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z;
        String str15 = "y";
        String str16 = "x";
        String str17 = "ud";
        boolean zA = a();
        String str18 = MapBundleKey.MapObjKey.OBJ_DIS;
        if (!zA || getMapViewListener() == null) {
            return false;
        }
        int i4 = this.nearlyRadius;
        String str19 = MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID;
        String strGetNearlyObjID = this.v.GetNearlyObjID(-1L, i, i2, (int) (((double) i4) * getZoomUnitsInMeter()));
        if (strGetNearlyObjID == null) {
            return false;
        }
        new ArrayList();
        try {
            JSONArray jSONArray = new JSONObject(strGetNearlyObjID).getJSONArray("dataset");
            if (((JSONObject) jSONArray.get(0)).getInt(MapBundleKey.MapObjKey.OBJ_TYPE) != 7000) {
                return false;
            }
            ArrayList arrayList2 = new ArrayList();
            int i5 = 0;
            while (i5 < jSONArray.length()) {
                try {
                    jSONObject = (JSONObject) jSONArray.get(i5);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    jSONObject = null;
                }
                if (jSONObject == null) {
                    i3 = i5;
                    str = str13;
                } else {
                    i3 = i5;
                    int i10 = jSONObject.getInt(str13);
                    str = str13;
                    if (i10 != 26) {
                        MapObj mapObj = new MapObj();
                        String str20 = "";
                        if (jSONObject.has(str17)) {
                            mapObj.strUid = jSONObject.getString(str17);
                        } else {
                            mapObj.strUid = "";
                        }
                        mapObj.strText = jSONObject.optString(MapBundleKey.MapObjKey.OBJ_TEXT);
                        if (jSONObject.has(str11)) {
                            mapObj.nIndex = jSONObject.getInt(str11);
                        } else if (jSONObject.has(str10)) {
                            mapObj.nIndex = jSONObject.getInt(str10);
                        } else {
                            mapObj.nIndex = 0;
                        }
                        if (jSONObject.has(str9)) {
                            com.baidu.platform.comapi.basestruct.Point pointComplexPtToPoint = CoordinateUtil.complexPtToPoint(jSONObject.getString(str9));
                            mapObj.geoPt.setTo(pointComplexPtToPoint == null ? 0.0d : pointComplexPtToPoint.getIntX(), pointComplexPtToPoint == null ? 0.0d : pointComplexPtToPoint.getIntY());
                        } else {
                            str17 = str17;
                            str20 = "";
                            str9 = str9;
                            str10 = str10;
                            str11 = str11;
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_PTX) && jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_PTY)) {
                                mapObj.geoPt.setTo((int) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTX), (int) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTY));
                            }
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_TIME)) {
                            mapObj.sltime = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_TIME);
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_OBJ)) {
                            mapObj.slobj = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_OBJ);
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_VISI)) {
                            mapObj.slvisi = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_VISI);
                        }
                        mapObj.nType = i10;
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_OFFSET)) {
                            mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_OFFSET);
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_POINAME)) {
                            mapObj.ssName = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_POINAME);
                        }
                        str2 = str19;
                        if (jSONObject.has(str2)) {
                            mapObj.ssIndoorId = jSONObject.getString(str2);
                        }
                        str3 = str17;
                        if (jSONObject.has(str3)) {
                            mapObj.ssPoiUid = jSONObject.getString(str3);
                        }
                        str18 = str18;
                        if (jSONObject.has(str18)) {
                            mapObj.offset = jSONObject.getInt(str18);
                        }
                        str4 = str16;
                        if (jSONObject.has(str4)) {
                            mapObj.geoPt.setIntX(jSONObject.getInt(str4));
                            mapObj.streetArrowCenterX = jSONObject.getDouble(str4);
                        }
                        str5 = str15;
                        if (jSONObject.has(str5)) {
                            mapObj.geoPt.setIntY(jSONObject.getInt(str5));
                            mapObj.streetArrowCenterY = jSONObject.getDouble(str5);
                        }
                        str6 = str14;
                        if (jSONObject.has(str6)) {
                            mapObj.ssZ = jSONObject.getInt(str6);
                        }
                        str7 = str12;
                        if (jSONObject.has(str7)) {
                            mapObj.ssRotation = jSONObject.getDouble(str7);
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID)) {
                            mapObj.ssPanoId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID);
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_DATA)) {
                            mapObj.ssData = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_DATA);
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SRC)) {
                            mapObj.dynamicSrc = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SRC);
                        } else {
                            mapObj.dynamicSrc = -1;
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_AD)) {
                            mapObj.ad = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_AD);
                        } else {
                            mapObj.ad = -1;
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_AD_STYLE)) {
                            mapObj.adstyle = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_AD_STYLE);
                        } else {
                            mapObj.adstyle = -1;
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_QID)) {
                            mapObj.qid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_QID);
                            str8 = str20;
                        } else {
                            str8 = str20;
                            mapObj.qid = str8;
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_PUID)) {
                            mapObj.puid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_PUID);
                        } else {
                            mapObj.puid = str8;
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.AD_LOG)) {
                            mapObj.adLog = jSONObject.getString(MapBundleKey.MapObjKey.AD_LOG);
                        } else {
                            mapObj.adLog = str8;
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_URL)) {
                            mapObj.url = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_URL);
                        } else {
                            mapObj.url = str8;
                        }
                        if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_LEVEL)) {
                            mapObj.level = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_LEVEL);
                        } else {
                            mapObj.level = -1;
                        }
                        arrayList = arrayList2;
                        arrayList.add(mapObj);
                    }
                    jSONArray = jSONArray;
                    str19 = str2;
                    str16 = str4;
                    str15 = str5;
                    str14 = str6;
                    str12 = str7;
                    str13 = str;
                    str11 = str11;
                    str9 = str9;
                    str10 = str10;
                    i5 = i3 + 1;
                    arrayList2 = arrayList;
                    str17 = str3;
                }
                str3 = str17;
                arrayList = arrayList2;
                str9 = str9;
                str10 = str10;
                str11 = str11;
                str7 = str12;
                str6 = str14;
                str5 = str15;
                str4 = str16;
                str2 = str19;
                jSONArray = jSONArray;
                str19 = str2;
                str16 = str4;
                str15 = str5;
                str14 = str6;
                str12 = str7;
                str13 = str;
                str11 = str11;
                str9 = str9;
                str10 = str10;
                i5 = i3 + 1;
                arrayList2 = arrayList;
                str17 = str3;
            }
            getMapViewListener().onClickedParticleEventMapObj(arrayList2);
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }

    private void c() {
        this.G = false;
        this.M = 0.0f;
        this.K = -1.0f;
        this.L = -1.0f;
    }

    void d(int i, int i2) {
        if (a()) {
            this.v.MoveToScrPoint(i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x019c A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:106:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:107:0x01be A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:109:0x01cb A[Catch: JSONException -> 0x0104, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:111:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:116:0x01e4 A[Catch: JSONException -> 0x0104, TRY_ENTER, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:117:0x01eb A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:120:0x01fb A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0202 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:123:0x020a A[Catch: JSONException -> 0x0104, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0213  */
    /* JADX WARN: Code duplicated, block: B:129:0x021e A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:131:0x022c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0235 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:134:0x023e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0247 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0253 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0285 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0296 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:151:0x02a6 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:154:0x02b6 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:157:0x02c6 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:160:0x02d6 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:163:0x02e6 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:166:0x02f8 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0308 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0318 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0326 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:178:0x0334 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:181:0x0344 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:184:0x0354 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:187:0x036f A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:190:0x038a A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:193:0x039a A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:196:0x03aa A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:199:0x03ba A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:202:0x03ca A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:203:0x03d5 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:206:0x03df A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:207:0x03e8 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:210:0x03f2 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:211:0x03fb A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:214:0x0405 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:215:0x040e A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:218:0x0418 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:219:0x0421 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:222:0x042b A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:223:0x0434 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:226:0x043e A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:227:0x0447 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:230:0x0451 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:233:0x0461 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:234:0x046a A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:237:0x0474 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:238:0x047d A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:241:0x0487 A[Catch: JSONException -> 0x0104, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:243:0x0490  */
    /* JADX WARN: Code duplicated, block: B:247:0x049b A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:248:0x04a4 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:251:0x04ae A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:252:0x04b7 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:255:0x04c1 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:256:0x04ca A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:259:0x04d4 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:262:0x04e0 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:264:0x0501 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:269:0x0512  */
    /* JADX WARN: Code duplicated, block: B:271:0x0515  */
    /* JADX WARN: Code duplicated, block: B:382:0x066f A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:384:0x067d A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:390:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:392:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:429:0x0705 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:431:0x070b A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:450:0x0765 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:452:0x076b A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:453:0x0773 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:455:0x0779 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:456:0x0782 A[Catch: JSONException -> 0x0104, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:458:0x0788 A[Catch: JSONException -> 0x0104, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0104, blocks: (B:52:0x00f1, B:102:0x0196, B:104:0x019c, B:385:0x0680, B:107:0x01be, B:109:0x01cb, B:113:0x01dc, B:116:0x01e4, B:118:0x01ed, B:120:0x01fb, B:127:0x0216, B:129:0x021e, B:136:0x024e, B:143:0x027d, B:145:0x0285, B:146:0x028e, B:148:0x0296, B:149:0x029e, B:151:0x02a6, B:152:0x02ae, B:154:0x02b6, B:155:0x02be, B:157:0x02c6, B:158:0x02ce, B:160:0x02d6, B:161:0x02de, B:163:0x02e6, B:164:0x02ee, B:166:0x02f8, B:167:0x0300, B:169:0x0308, B:170:0x0310, B:172:0x0318, B:173:0x0320, B:175:0x0326, B:176:0x032c, B:178:0x0334, B:179:0x033c, B:181:0x0344, B:182:0x034c, B:184:0x0354, B:185:0x0367, B:187:0x036f, B:188:0x0382, B:190:0x038a, B:191:0x0392, B:193:0x039a, B:194:0x03a2, B:196:0x03aa, B:197:0x03b2, B:199:0x03ba, B:200:0x03c2, B:202:0x03ca, B:204:0x03d7, B:206:0x03df, B:208:0x03ea, B:210:0x03f2, B:212:0x03fd, B:214:0x0405, B:216:0x0410, B:218:0x0418, B:220:0x0423, B:222:0x042b, B:224:0x0436, B:226:0x043e, B:228:0x0449, B:230:0x0451, B:231:0x0459, B:233:0x0461, B:235:0x046c, B:237:0x0474, B:239:0x047f, B:241:0x0487, B:245:0x0493, B:247:0x049b, B:249:0x04a6, B:251:0x04ae, B:253:0x04b9, B:255:0x04c1, B:257:0x04cc, B:259:0x04d4, B:262:0x04e0, B:264:0x0501, B:384:0x067d, B:307:0x056f, B:313:0x0581, B:326:0x05a7, B:328:0x05ad, B:424:0x06f0, B:426:0x06f7, B:428:0x06fd, B:429:0x0705, B:431:0x070b, B:432:0x0713, B:434:0x0719, B:435:0x0721, B:437:0x0727, B:438:0x072f, B:440:0x0735, B:441:0x073d, B:443:0x0743, B:444:0x074b, B:448:0x0755, B:449:0x075d, B:450:0x0765, B:452:0x076b, B:453:0x0773, B:455:0x0779, B:456:0x0782, B:458:0x0788, B:333:0x05c0, B:335:0x05c6, B:340:0x05d6, B:341:0x05d9, B:343:0x05df, B:346:0x05ed, B:348:0x05f3, B:353:0x0604, B:357:0x0611, B:359:0x0617, B:373:0x0646, B:375:0x064e, B:377:0x0654, B:378:0x065c, B:381:0x066b, B:256:0x04ca, B:252:0x04b7, B:248:0x04a4, B:238:0x047d, B:234:0x046a, B:227:0x0447, B:223:0x0434, B:219:0x0421, B:215:0x040e, B:211:0x03fb, B:207:0x03e8, B:203:0x03d5, B:135:0x0247, B:132:0x0235, B:138:0x0253, B:140:0x025f, B:142:0x0267, B:121:0x0202, B:123:0x020a, B:117:0x01eb, B:87:0x013b, B:90:0x014c, B:93:0x015f, B:97:0x016e, B:99:0x0182, B:100:0x0188), top: B:464:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:468:0x06a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:481:0x0680 A[SYNTHETIC] */
    private boolean a(int i, int i2) {
        int intY;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        int i3;
        int i4;
        ArrayList arrayList8;
        JSONObject jSONObject;
        int i5;
        MapObj mapObj;
        ItsMapObj itsMapObj;
        com.baidu.platform.comapi.basestruct.Point pointComplexPtToPoint;
        double intX;
        double intY2;
        JSONObject jSONObject2;
        NaviMapViewListener naviMapViewListener;
        NaviMapViewListener naviMapViewListener2;
        if (!a()) {
            return false;
        }
        if (getMapViewListener() == null && this.e0 == null) {
            return false;
        }
        int zoomUnitsInMeter = (int) (((double) this.nearlyRadius) * getZoomUnitsInMeter());
        int intX2 = i;
        com.baidu.platform.comapi.basestruct.Point pointOnTapInterception = (!isNaviMode() || (naviMapViewListener2 = this.e0) == null) ? null : naviMapViewListener2.onTapInterception(new com.baidu.platform.comapi.basestruct.Point(intX2, i2));
        if (pointOnTapInterception != null) {
            intX2 = pointOnTapInterception.getIntX();
            intY = pointOnTapInterception.getIntY();
        } else {
            intY = i2;
        }
        int i10 = intX2;
        String strGetNearlyObjID = this.v.GetNearlyObjID(-1L, i10, intY, zoomUnitsInMeter);
        if (strGetNearlyObjID == null) {
            return false;
        }
        if (isNaviMode() && (naviMapViewListener = this.e0) != null && naviMapViewListener.onItemClick(strGetNearlyObjID, i10, intY)) {
            return true;
        }
        try {
            JSONObject jSONObject3 = new JSONObject(strGetNearlyObjID);
            ArrayList arrayList9 = new ArrayList();
            if (jSONObject3.has(MapBundleKey.MapObjKey.OBJ_MCAR) && (jSONObject2 = jSONObject3.getJSONObject(MapBundleKey.MapObjKey.OBJ_MCAR)) != null) {
                ArrayList arrayList10 = new ArrayList();
                MapObj mapObj2 = new MapObj();
                mapObj2.routeType = MapBundleKey.MapObjKey.OBJ_MCAR;
                if (jSONObject2.has("id")) {
                    mapObj2.routeId = jSONObject2.getInt("id");
                }
                if (jSONObject2.has("status")) {
                    mapObj2.status = jSONObject2.getInt("status");
                }
                if (jSONObject2.has("in")) {
                    mapObj2.index = jSONObject2.getInt("in");
                }
                arrayList10.add(mapObj2);
                if (getMapViewListener() != null) {
                    getMapViewListener().onClickedRouteObj(arrayList10);
                }
                return true;
            }
            JSONArray jSONArray = jSONObject3.getJSONArray("dataset");
            int i11 = ((JSONObject) jSONArray.get(0)).getInt(MapBundleKey.MapObjKey.OBJ_TYPE);
            try {
                if (i11 != 22) {
                    if (i11 == 3 || i11 == 13 || i11 == 14 || i11 == 16 || i11 == 15 || i11 == 4 || i11 == 103 || i11 == 25 || i11 == 31 || i11 == 104 || i11 == 5000 || i11 == 6018 || i11 == 6019) {
                        arrayList = new ArrayList();
                        arrayList2 = null;
                        arrayList4 = null;
                        arrayList6 = null;
                        arrayList7 = null;
                        arrayList5 = null;
                    } else {
                        if (i11 == 8 || i11 == 1 || i11 == 2) {
                            arrayList3 = new ArrayList();
                        } else if (i11 == 6) {
                            arrayList6 = new ArrayList();
                            arrayList2 = null;
                            arrayList = null;
                            arrayList4 = null;
                            arrayList7 = null;
                            arrayList5 = null;
                        } else if (i11 == 24) {
                            arrayList7 = new ArrayList();
                            arrayList2 = null;
                            arrayList = null;
                            arrayList4 = null;
                            arrayList6 = null;
                            arrayList5 = null;
                        } else if (i11 == 1239) {
                            arrayList3 = new ArrayList();
                        } else if (i11 == 7000) {
                            arrayList5 = new ArrayList();
                            arrayList2 = null;
                            arrayList = null;
                            arrayList4 = null;
                            arrayList6 = null;
                            arrayList7 = null;
                        } else {
                            arrayList2 = null;
                        }
                        arrayList4 = arrayList3;
                        arrayList2 = null;
                        arrayList = null;
                        arrayList6 = null;
                        arrayList7 = null;
                        arrayList5 = null;
                    }
                    i3 = -1;
                    i4 = 0;
                    while (true) {
                        if (i4 < jSONArray.length()) {
                            jSONObject = (JSONObject) jSONArray.get(i4);
                            i5 = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_TYPE);
                            if (i5 == 26) {
                                jSONArray = jSONArray;
                                arrayList9 = arrayList9;
                                arrayList2 = arrayList2;
                                i4 = i4;
                                arrayList = arrayList;
                                arrayList4 = arrayList4;
                                arrayList6 = arrayList6;
                                arrayList7 = arrayList7;
                                arrayList5 = arrayList5;
                            } else {
                                mapObj = new MapObj();
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_LAYER_ID)) {
                                    mapObj.layer_id = (int) jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_LAYER_ID);
                                } else {
                                    mapObj.layer_id = 0;
                                }
                                if (jSONObject.has("ud")) {
                                    mapObj.strUid = jSONObject.getString("ud");
                                } else {
                                    mapObj.strUid = "";
                                }
                                mapObj.strText = jSONObject.optString(MapBundleKey.MapObjKey.OBJ_TEXT);
                                if (jSONObject.has("in")) {
                                    mapObj.nIndex = jSONObject.getInt("in");
                                } else if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_INDEX)) {
                                    mapObj.nIndex = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_INDEX);
                                } else {
                                    try {
                                        mapObj.nIndex = 0;
                                    } catch (JSONException unused) {
                                        return false;
                                    }
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_GEO)) {
                                    pointComplexPtToPoint = CoordinateUtil.complexPtToPoint(jSONObject.getString(MapBundleKey.MapObjKey.OBJ_GEO));
                                    com.baidu.platform.comapi.basestruct.Point point = mapObj.geoPt;
                                    if (pointComplexPtToPoint == null) {
                                        intX = 0.0d;
                                    } else {
                                        intX = pointComplexPtToPoint.getIntX();
                                    }
                                    if (pointComplexPtToPoint == null) {
                                        intY2 = 0.0d;
                                    } else {
                                        intY2 = pointComplexPtToPoint.getIntY();
                                    }
                                    point.setTo(intX, intY2);
                                } else {
                                    jSONArray = jSONArray;
                                    i4 = i4;
                                    if (!jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_PTX) && jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_PTY)) {
                                        mapObj.geoPt.setTo((int) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTX), (int) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTY));
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_GEO_Z)) {
                                        mapObj.geoZ = (float) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_GEO_Z);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_INDOOR_POI)) {
                                        mapObj.indoorpoi = jSONObject.getBoolean(MapBundleKey.MapObjKey.OBJ_INDOOR_POI);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_POI_ONLINETYPE)) {
                                        mapObj.poiOnlineType = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_POI_ONLINETYPE);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_BID)) {
                                        mapObj.bid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_BID);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_TIME)) {
                                        mapObj.sltime = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_TIME);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_OBJ)) {
                                        mapObj.slobj = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_OBJ);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_VISI)) {
                                        mapObj.slvisi = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_VISI);
                                    }
                                    mapObj.nType = i5;
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_OFFSET)) {
                                        mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_OFFSET);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_POINAME)) {
                                        mapObj.ssName = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_POINAME);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID)) {
                                        mapObj.ssIndoorId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID);
                                    }
                                    if (jSONObject.has("ud")) {
                                        mapObj.ssPoiUid = jSONObject.getString("ud");
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.STREET_TYPE)) {
                                        mapObj.ssType = jSONObject.getString(MapBundleKey.MapObjKey.STREET_TYPE);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DIS)) {
                                        mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DIS);
                                    }
                                    if (jSONObject.has("x")) {
                                        mapObj.geoPt.setIntX(jSONObject.getInt("x"));
                                        mapObj.streetArrowCenterX = jSONObject.getDouble("x");
                                    }
                                    if (jSONObject.has("y")) {
                                        mapObj.geoPt.setIntY(jSONObject.getInt("y"));
                                        mapObj.streetArrowCenterY = jSONObject.getDouble("y");
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z)) {
                                        mapObj.ssZ = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION)) {
                                        mapObj.ssRotation = jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID)) {
                                        mapObj.ssPanoId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_DATA)) {
                                        mapObj.ssData = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_DATA);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SRC)) {
                                        int i12 = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SRC);
                                        mapObj.dynamicSrc = i12;
                                        i3 = i12;
                                    } else {
                                        mapObj.dynamicSrc = -1;
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_AD)) {
                                        mapObj.ad = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_AD);
                                    } else {
                                        mapObj.ad = -1;
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_AD_STYLE)) {
                                        mapObj.adstyle = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_AD_STYLE);
                                    } else {
                                        mapObj.adstyle = -1;
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_QID)) {
                                        mapObj.qid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_QID);
                                    } else {
                                        mapObj.qid = "";
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_PUID)) {
                                        mapObj.puid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_PUID);
                                    } else {
                                        mapObj.puid = "";
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_SRC)) {
                                        mapObj.dysrc = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_SRC);
                                    } else {
                                        mapObj.dysrc = -1;
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_STGE)) {
                                        mapObj.dystge = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_STGE);
                                    } else {
                                        mapObj.dystge = -1;
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_ISAGG)) {
                                        mapObj.isAgg = jSONObject.getBoolean(MapBundleKey.MapObjKey.OBJ_DY_ISAGG);
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.AD_LOG)) {
                                        mapObj.adLog = jSONObject.getString(MapBundleKey.MapObjKey.AD_LOG);
                                    } else {
                                        mapObj.adLog = "";
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_URL)) {
                                        mapObj.url = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_URL);
                                    } else {
                                        mapObj.url = "";
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_STYLE_ID)) {
                                        mapObj.style_id = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_STYLE_ID);
                                    } else {
                                        try {
                                            mapObj.style_id = 0;
                                        } catch (JSONException unused2) {
                                            return false;
                                        }
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_LEVEL)) {
                                        mapObj.level = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_LEVEL);
                                    } else {
                                        mapObj.level = -1;
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.CLICK_ACTION)) {
                                        mapObj.clickAction = jSONObject.getString(MapBundleKey.MapObjKey.CLICK_ACTION);
                                    } else {
                                        mapObj.clickAction = "";
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.EX_JSON)) {
                                        mapObj.exJson = jSONObject.getString(MapBundleKey.MapObjKey.EX_JSON);
                                    } else {
                                        mapObj.exJson = "";
                                    }
                                    if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE)) {
                                        mapObj.statisticValue = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE);
                                    }
                                    if (i11 == 22) {
                                        itsMapObj = new ItsMapObj();
                                        itsMapObj.baseMapObj = mapObj;
                                        itsMapObj.tTrafficStart = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_START);
                                        itsMapObj.tTrafficEnd = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_END);
                                        itsMapObj.strTrafficDetail = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_DETAIL);
                                        if (arrayList2 != 0) {
                                            arrayList2.add(itsMapObj);
                                        }
                                        arrayList6 = arrayList6;
                                    } else if (i11 == 3 && i11 != 13 && i11 != 14 && i11 != 16 && i11 != 15 && i11 != 4 && i11 != 103 && i11 != 25 && i11 != 31 && i11 != 104 && i11 != 5000 && i11 != 6018 && i11 != 6019) {
                                        if (i11 == 8 || i11 == 1 || i11 == 2) {
                                            arrayList4 = arrayList4;
                                            arrayList6 = arrayList6;
                                            arrayList7 = arrayList7;
                                            arrayList5 = arrayList5;
                                            arrayList9 = arrayList9;
                                            if (arrayList4 != null) {
                                                arrayList4.add(mapObj);
                                            }
                                        } else {
                                            if (i11 == 6) {
                                                arrayList6 = arrayList6;
                                                if (arrayList6 != null) {
                                                    arrayList6.add(mapObj);
                                                }
                                            } else {
                                                arrayList6 = arrayList6;
                                                if (i11 == 24) {
                                                    arrayList7 = arrayList7;
                                                    if (arrayList7 != null) {
                                                        arrayList7.add(mapObj);
                                                    }
                                                    arrayList = arrayList;
                                                    arrayList4 = arrayList4;
                                                    arrayList5 = arrayList5;
                                                } else {
                                                    arrayList7 = arrayList7;
                                                    if (i11 == 1234 || i11 == 1236 || i11 == 2000 || i11 == 2001) {
                                                        arrayList4 = arrayList4;
                                                        getMapViewListener().onClickedStreetIndoorPoi(mapObj);
                                                    } else {
                                                        if (i11 == 1235) {
                                                            if (getMapViewListener() != null) {
                                                                getMapViewListener().onClickStreetArrow(mapObj);
                                                            }
                                                        } else if (i11 == 2002) {
                                                            if (getMapViewListener() != null) {
                                                                getMapViewListener().onClickStreetSurface(mapObj);
                                                            }
                                                        } else if (i11 == 1239) {
                                                            arrayList4 = arrayList4;
                                                            if (arrayList4 != null) {
                                                                arrayList4.add(mapObj);
                                                            }
                                                            if (getMapViewListener() != null) {
                                                                getMapViewListener().onClickedRouteLabelObj(arrayList4);
                                                            }
                                                        } else {
                                                            arrayList4 = arrayList4;
                                                            if (i11 != 6000) {
                                                                if (i11 == 7000) {
                                                                    arrayList5 = arrayList5;
                                                                    if (arrayList5 != null) {
                                                                        arrayList5.add(mapObj);
                                                                    }
                                                                } else {
                                                                    arrayList5 = arrayList5;
                                                                    if (i11 == 6002) {
                                                                        if (getMapViewListener() != null) {
                                                                            getMapViewListener().onClickedTrafficUgcEventMapObj(mapObj, jSONObject.optBoolean("bchecked"));
                                                                        }
                                                                    } else if (i11 != 90909 && i11 != 90910 && i11 != 90914 && i11 != 90912 && i11 != 90915 && i11 != 90916) {
                                                                        arrayList9 = arrayList9;
                                                                        arrayList9.add(mapObj);
                                                                    } else {
                                                                        arrayList9 = arrayList9;
                                                                        if (getMapViewListener() != null) {
                                                                            getMapViewListener().onClickSdkMapObj(i11, jSONObject);
                                                                        }
                                                                    }
                                                                }
                                                                arrayList = arrayList;
                                                            } else if (getMapViewListener() != null) {
                                                                getMapViewListener().onClickedTrafficUgcEventMapObj(mapObj, true);
                                                            }
                                                        }
                                                        arrayList4 = arrayList4;
                                                    }
                                                }
                                            }
                                            arrayList9 = arrayList9;
                                        }
                                        arrayList = arrayList;
                                    } else if (arrayList != 0) {
                                        arrayList.add(mapObj);
                                    }
                                    arrayList7 = arrayList7;
                                    arrayList5 = arrayList5;
                                    arrayList9 = arrayList9;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_GEO_Z)) {
                                    mapObj.geoZ = (float) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_GEO_Z);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_INDOOR_POI)) {
                                    mapObj.indoorpoi = jSONObject.getBoolean(MapBundleKey.MapObjKey.OBJ_INDOOR_POI);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_POI_ONLINETYPE)) {
                                    mapObj.poiOnlineType = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_POI_ONLINETYPE);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_BID)) {
                                    mapObj.bid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_BID);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_TIME)) {
                                    mapObj.sltime = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_TIME);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_OBJ)) {
                                    mapObj.slobj = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_OBJ);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_VISI)) {
                                    mapObj.slvisi = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_VISI);
                                }
                                mapObj.nType = i5;
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_OFFSET)) {
                                    mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_OFFSET);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_POINAME)) {
                                    mapObj.ssName = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_POINAME);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID)) {
                                    mapObj.ssIndoorId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID);
                                }
                                if (jSONObject.has("ud")) {
                                    mapObj.ssPoiUid = jSONObject.getString("ud");
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.STREET_TYPE)) {
                                    mapObj.ssType = jSONObject.getString(MapBundleKey.MapObjKey.STREET_TYPE);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DIS)) {
                                    mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DIS);
                                }
                                if (jSONObject.has("x")) {
                                    mapObj.geoPt.setIntX(jSONObject.getInt("x"));
                                    mapObj.streetArrowCenterX = jSONObject.getDouble("x");
                                }
                                if (jSONObject.has("y")) {
                                    mapObj.geoPt.setIntY(jSONObject.getInt("y"));
                                    mapObj.streetArrowCenterY = jSONObject.getDouble("y");
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z)) {
                                    mapObj.ssZ = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION)) {
                                    mapObj.ssRotation = jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID)) {
                                    mapObj.ssPanoId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_DATA)) {
                                    mapObj.ssData = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_DATA);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SRC)) {
                                    int i13 = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SRC);
                                    mapObj.dynamicSrc = i13;
                                    i3 = i13;
                                } else {
                                    mapObj.dynamicSrc = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_AD)) {
                                    mapObj.ad = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_AD);
                                } else {
                                    mapObj.ad = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_AD_STYLE)) {
                                    mapObj.adstyle = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_AD_STYLE);
                                } else {
                                    mapObj.adstyle = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_QID)) {
                                    mapObj.qid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_QID);
                                } else {
                                    mapObj.qid = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_PUID)) {
                                    mapObj.puid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_PUID);
                                } else {
                                    mapObj.puid = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_SRC)) {
                                    mapObj.dysrc = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_SRC);
                                } else {
                                    mapObj.dysrc = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_STGE)) {
                                    mapObj.dystge = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_STGE);
                                } else {
                                    mapObj.dystge = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_ISAGG)) {
                                    mapObj.isAgg = jSONObject.getBoolean(MapBundleKey.MapObjKey.OBJ_DY_ISAGG);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.AD_LOG)) {
                                    mapObj.adLog = jSONObject.getString(MapBundleKey.MapObjKey.AD_LOG);
                                } else {
                                    mapObj.adLog = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_URL)) {
                                    mapObj.url = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_URL);
                                } else {
                                    mapObj.url = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_STYLE_ID)) {
                                    mapObj.style_id = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_STYLE_ID);
                                } else {
                                    mapObj.style_id = 0;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_LEVEL)) {
                                    mapObj.level = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_LEVEL);
                                } else {
                                    mapObj.level = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.CLICK_ACTION)) {
                                    mapObj.clickAction = jSONObject.getString(MapBundleKey.MapObjKey.CLICK_ACTION);
                                } else {
                                    mapObj.clickAction = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.EX_JSON)) {
                                    mapObj.exJson = jSONObject.getString(MapBundleKey.MapObjKey.EX_JSON);
                                } else {
                                    mapObj.exJson = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE)) {
                                    mapObj.statisticValue = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE);
                                }
                                if (i11 == 22) {
                                    itsMapObj = new ItsMapObj();
                                    itsMapObj.baseMapObj = mapObj;
                                    itsMapObj.tTrafficStart = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_START);
                                    itsMapObj.tTrafficEnd = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_END);
                                    itsMapObj.strTrafficDetail = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_DETAIL);
                                    if (arrayList2 != 0) {
                                        arrayList2.add(itsMapObj);
                                    }
                                    arrayList6 = arrayList6;
                                } else if (i11 == 3) {
                                    if (arrayList != 0) {
                                        arrayList.add(mapObj);
                                    }
                                } else if (arrayList != 0) {
                                    arrayList.add(mapObj);
                                }
                                arrayList7 = arrayList7;
                                arrayList5 = arrayList5;
                                arrayList9 = arrayList9;
                            }
                            i4++;
                            arrayList7 = arrayList7;
                            arrayList4 = arrayList4;
                            arrayList = arrayList;
                            arrayList5 = arrayList5;
                            arrayList9 = arrayList9;
                            arrayList6 = arrayList6;
                            jSONArray = jSONArray;
                            arrayList2 = arrayList2;
                        } else {
                            arrayList2 = arrayList2;
                            arrayList4 = arrayList4;
                            arrayList6 = arrayList6;
                        }
                        arrayList8 = arrayList;
                        int i14 = i3;
                        if (i11 != 6) {
                            if (i11 == 8) {
                                if (getMapViewListener() != null) {
                                    getMapViewListener().onClickedRouteObj(arrayList4);
                                }
                            } else if (i11 != 25 || i11 == 31) {
                                if (getMapViewListener() != null) {
                                    getMapViewListener().onClickedPoiObj(arrayList8);
                                }
                            } else if (i11 != 5000) {
                                if (i11 != 7000) {
                                    if (i11 != 22) {
                                        if (i11 != 23) {
                                            if (i11 == 103 || i11 == 104) {
                                                if (getMapViewListener() != null) {
                                                    getMapViewListener().onClickedPoiObj(arrayList8);
                                                }
                                            } else if (i11 == 6018 || i11 == 6019) {
                                                if (getMapViewListener() != null) {
                                                    getMapViewListener().onClickedUniversalLayerPoiEventMapObj(arrayList8);
                                                }
                                            } else if (i11 == 6060 || i11 == 6061) {
                                                if (getMapViewListener() != null) {
                                                    getMapViewListener().onClickedMapObj(arrayList9);
                                                }
                                            } else if (i11 != 1 && i11 != 2) {
                                                if (i11 == 3 || i11 == 4) {
                                                    if (getMapViewListener() != null) {
                                                        getMapViewListener().onClickedPoiObj(arrayList8);
                                                    }
                                                } else {
                                                    switch (i11) {
                                                        case 13:
                                                        case 14:
                                                        case 15:
                                                        case 16:
                                                            if (getMapViewListener() != null) {
                                                                getMapViewListener().onClickedPoiObj(arrayList8);
                                                            }
                                                            break;
                                                        case 17:
                                                        case 18:
                                                        case 19:
                                                            if (getMapViewListener() != null) {
                                                                getMapViewListener().onClickedMapObj(arrayList9);
                                                            }
                                                            break;
                                                        case 20:
                                                            if (getMapViewListener() != null) {
                                                                getMapViewListener().onClickedStreetPopup(strGetNearlyObjID);
                                                            }
                                                            break;
                                                    }
                                                }
                                            } else if (getMapViewListener() != null) {
                                                getMapViewListener().onClickedRouteObj(arrayList4);
                                            }
                                        } else if (getMapViewListener() != null) {
                                            getMapViewListener().onClickedMapObj(arrayList9);
                                        }
                                    } else if (getMapViewListener() != null) {
                                        getMapViewListener().onClickedItsMapObj(arrayList2);
                                    }
                                } else if (getMapViewListener() != null) {
                                    getMapViewListener().onClickedParticleEventMapObj(arrayList5);
                                }
                            } else if (getMapViewListener() != null) {
                                if (i14 == 27) {
                                    getMapViewListener().onClickPolymericMapObj(arrayList8);
                                } else {
                                    getMapViewListener().onClickedPoiObj(arrayList8);
                                }
                            }
                        } else if (getMapViewListener() != null) {
                            getMapViewListener().onClickedMapObj(arrayList6);
                        }
                        return true;
                    }
                }
                arrayList2 = new ArrayList();
                arrayList = null;
                arrayList4 = null;
                arrayList6 = null;
                arrayList7 = null;
                arrayList5 = null;
                i3 = -1;
                i4 = 0;
                while (true) {
                    if (i4 < jSONArray.length()) {
                        jSONObject = (JSONObject) jSONArray.get(i4);
                        i5 = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_TYPE);
                        if (i5 == 26) {
                            jSONArray = jSONArray;
                            arrayList9 = arrayList9;
                            arrayList2 = arrayList2;
                            i4 = i4;
                            arrayList = arrayList;
                            arrayList4 = arrayList4;
                            arrayList6 = arrayList6;
                            arrayList7 = arrayList7;
                            arrayList5 = arrayList5;
                        } else {
                            mapObj = new MapObj();
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_LAYER_ID)) {
                                mapObj.layer_id = (int) jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_LAYER_ID);
                            } else {
                                mapObj.layer_id = 0;
                            }
                            if (jSONObject.has("ud")) {
                                mapObj.strUid = jSONObject.getString("ud");
                            } else {
                                mapObj.strUid = "";
                            }
                            mapObj.strText = jSONObject.optString(MapBundleKey.MapObjKey.OBJ_TEXT);
                            if (jSONObject.has("in")) {
                                mapObj.nIndex = jSONObject.getInt("in");
                            } else if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_INDEX)) {
                                mapObj.nIndex = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_INDEX);
                            } else {
                                mapObj.nIndex = 0;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_GEO)) {
                                pointComplexPtToPoint = CoordinateUtil.complexPtToPoint(jSONObject.getString(MapBundleKey.MapObjKey.OBJ_GEO));
                                com.baidu.platform.comapi.basestruct.Point point2 = mapObj.geoPt;
                                if (pointComplexPtToPoint == null) {
                                    intX = 0.0d;
                                } else {
                                    intX = pointComplexPtToPoint.getIntX();
                                }
                                if (pointComplexPtToPoint == null) {
                                    intY2 = 0.0d;
                                } else {
                                    intY2 = pointComplexPtToPoint.getIntY();
                                }
                                point2.setTo(intX, intY2);
                            } else {
                                jSONArray = jSONArray;
                                i4 = i4;
                                if (!jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_PTX)) {
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_GEO_Z)) {
                                    mapObj.geoZ = (float) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_GEO_Z);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_INDOOR_POI)) {
                                    mapObj.indoorpoi = jSONObject.getBoolean(MapBundleKey.MapObjKey.OBJ_INDOOR_POI);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_POI_ONLINETYPE)) {
                                    mapObj.poiOnlineType = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_POI_ONLINETYPE);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_BID)) {
                                    mapObj.bid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_BID);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_TIME)) {
                                    mapObj.sltime = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_TIME);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_OBJ)) {
                                    mapObj.slobj = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_OBJ);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_VISI)) {
                                    mapObj.slvisi = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_VISI);
                                }
                                mapObj.nType = i5;
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_OFFSET)) {
                                    mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_OFFSET);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_POINAME)) {
                                    mapObj.ssName = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_POINAME);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID)) {
                                    mapObj.ssIndoorId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID);
                                }
                                if (jSONObject.has("ud")) {
                                    mapObj.ssPoiUid = jSONObject.getString("ud");
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.STREET_TYPE)) {
                                    mapObj.ssType = jSONObject.getString(MapBundleKey.MapObjKey.STREET_TYPE);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DIS)) {
                                    mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DIS);
                                }
                                if (jSONObject.has("x")) {
                                    mapObj.geoPt.setIntX(jSONObject.getInt("x"));
                                    mapObj.streetArrowCenterX = jSONObject.getDouble("x");
                                }
                                if (jSONObject.has("y")) {
                                    mapObj.geoPt.setIntY(jSONObject.getInt("y"));
                                    mapObj.streetArrowCenterY = jSONObject.getDouble("y");
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z)) {
                                    mapObj.ssZ = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION)) {
                                    mapObj.ssRotation = jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID)) {
                                    mapObj.ssPanoId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_DATA)) {
                                    mapObj.ssData = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_DATA);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SRC)) {
                                    int i15 = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SRC);
                                    mapObj.dynamicSrc = i15;
                                    i3 = i15;
                                } else {
                                    mapObj.dynamicSrc = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_AD)) {
                                    mapObj.ad = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_AD);
                                } else {
                                    mapObj.ad = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_AD_STYLE)) {
                                    mapObj.adstyle = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_AD_STYLE);
                                } else {
                                    mapObj.adstyle = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_QID)) {
                                    mapObj.qid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_QID);
                                } else {
                                    mapObj.qid = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_PUID)) {
                                    mapObj.puid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_PUID);
                                } else {
                                    mapObj.puid = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_SRC)) {
                                    mapObj.dysrc = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_SRC);
                                } else {
                                    mapObj.dysrc = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_STGE)) {
                                    mapObj.dystge = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_STGE);
                                } else {
                                    mapObj.dystge = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_ISAGG)) {
                                    mapObj.isAgg = jSONObject.getBoolean(MapBundleKey.MapObjKey.OBJ_DY_ISAGG);
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.AD_LOG)) {
                                    mapObj.adLog = jSONObject.getString(MapBundleKey.MapObjKey.AD_LOG);
                                } else {
                                    mapObj.adLog = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_URL)) {
                                    mapObj.url = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_URL);
                                } else {
                                    mapObj.url = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_STYLE_ID)) {
                                    mapObj.style_id = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_STYLE_ID);
                                } else {
                                    mapObj.style_id = 0;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_LEVEL)) {
                                    mapObj.level = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_LEVEL);
                                } else {
                                    mapObj.level = -1;
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.CLICK_ACTION)) {
                                    mapObj.clickAction = jSONObject.getString(MapBundleKey.MapObjKey.CLICK_ACTION);
                                } else {
                                    mapObj.clickAction = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.EX_JSON)) {
                                    mapObj.exJson = jSONObject.getString(MapBundleKey.MapObjKey.EX_JSON);
                                } else {
                                    mapObj.exJson = "";
                                }
                                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE)) {
                                    mapObj.statisticValue = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE);
                                }
                                if (i11 == 22) {
                                    itsMapObj = new ItsMapObj();
                                    itsMapObj.baseMapObj = mapObj;
                                    itsMapObj.tTrafficStart = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_START);
                                    itsMapObj.tTrafficEnd = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_END);
                                    itsMapObj.strTrafficDetail = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_DETAIL);
                                    if (arrayList2 != 0) {
                                        arrayList2.add(itsMapObj);
                                    }
                                    arrayList6 = arrayList6;
                                } else if (i11 == 3) {
                                    if (arrayList != 0) {
                                        arrayList.add(mapObj);
                                    }
                                } else if (arrayList != 0) {
                                    arrayList.add(mapObj);
                                }
                                arrayList7 = arrayList7;
                                arrayList5 = arrayList5;
                                arrayList9 = arrayList9;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_GEO_Z)) {
                                mapObj.geoZ = (float) jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_GEO_Z);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_INDOOR_POI)) {
                                mapObj.indoorpoi = jSONObject.getBoolean(MapBundleKey.MapObjKey.OBJ_INDOOR_POI);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_POI_ONLINETYPE)) {
                                mapObj.poiOnlineType = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_POI_ONLINETYPE);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_BID)) {
                                mapObj.bid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_BID);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_TIME)) {
                                mapObj.sltime = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_TIME);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_OBJ)) {
                                mapObj.slobj = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_OBJ);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SL_VISI)) {
                                mapObj.slvisi = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SL_VISI);
                            }
                            mapObj.nType = i5;
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_OFFSET)) {
                                mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_OFFSET);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_POINAME)) {
                                mapObj.ssName = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_POINAME);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID)) {
                                mapObj.ssIndoorId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_INDOOR_ID);
                            }
                            if (jSONObject.has("ud")) {
                                mapObj.ssPoiUid = jSONObject.getString("ud");
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.STREET_TYPE)) {
                                mapObj.ssType = jSONObject.getString(MapBundleKey.MapObjKey.STREET_TYPE);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DIS)) {
                                mapObj.offset = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DIS);
                            }
                            if (jSONObject.has("x")) {
                                mapObj.geoPt.setIntX(jSONObject.getInt("x"));
                                mapObj.streetArrowCenterX = jSONObject.getDouble("x");
                            }
                            if (jSONObject.has("y")) {
                                mapObj.geoPt.setIntY(jSONObject.getInt("y"));
                                mapObj.streetArrowCenterY = jSONObject.getDouble("y");
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z)) {
                                mapObj.ssZ = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION)) {
                                mapObj.ssRotation = jSONObject.getDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID)) {
                                mapObj.ssPanoId = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SS_DATA)) {
                                mapObj.ssData = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_SS_DATA);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_SRC)) {
                                int i16 = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_SRC);
                                mapObj.dynamicSrc = i16;
                                i3 = i16;
                            } else {
                                mapObj.dynamicSrc = -1;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_AD)) {
                                mapObj.ad = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_AD);
                            } else {
                                mapObj.ad = -1;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_AD_STYLE)) {
                                mapObj.adstyle = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_AD_STYLE);
                            } else {
                                mapObj.adstyle = -1;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_QID)) {
                                mapObj.qid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_QID);
                            } else {
                                mapObj.qid = "";
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_PUID)) {
                                mapObj.puid = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_PUID);
                            } else {
                                mapObj.puid = "";
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_SRC)) {
                                mapObj.dysrc = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_SRC);
                            } else {
                                mapObj.dysrc = -1;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_STGE)) {
                                mapObj.dystge = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_DY_STGE);
                            } else {
                                mapObj.dystge = -1;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_DY_ISAGG)) {
                                mapObj.isAgg = jSONObject.getBoolean(MapBundleKey.MapObjKey.OBJ_DY_ISAGG);
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.AD_LOG)) {
                                mapObj.adLog = jSONObject.getString(MapBundleKey.MapObjKey.AD_LOG);
                            } else {
                                mapObj.adLog = "";
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_URL)) {
                                mapObj.url = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_URL);
                            } else {
                                mapObj.url = "";
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_STYLE_ID)) {
                                mapObj.style_id = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_STYLE_ID);
                            } else {
                                mapObj.style_id = 0;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_LEVEL)) {
                                mapObj.level = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_LEVEL);
                            } else {
                                mapObj.level = -1;
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.CLICK_ACTION)) {
                                mapObj.clickAction = jSONObject.getString(MapBundleKey.MapObjKey.CLICK_ACTION);
                            } else {
                                mapObj.clickAction = "";
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.EX_JSON)) {
                                mapObj.exJson = jSONObject.getString(MapBundleKey.MapObjKey.EX_JSON);
                            } else {
                                mapObj.exJson = "";
                            }
                            if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE)) {
                                mapObj.statisticValue = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE);
                            }
                            if (i11 == 22) {
                                itsMapObj = new ItsMapObj();
                                itsMapObj.baseMapObj = mapObj;
                                itsMapObj.tTrafficStart = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_START);
                                itsMapObj.tTrafficEnd = jSONObject.getLong(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_END);
                                itsMapObj.strTrafficDetail = jSONObject.getString(MapBundleKey.MapObjKey.OBJ_TRAFFIC_EVENT_DETAIL);
                                if (arrayList2 != 0) {
                                    arrayList2.add(itsMapObj);
                                }
                                arrayList6 = arrayList6;
                            } else if (i11 == 3) {
                                if (arrayList != 0) {
                                    arrayList.add(mapObj);
                                }
                            } else if (arrayList != 0) {
                                arrayList.add(mapObj);
                            }
                            arrayList7 = arrayList7;
                            arrayList5 = arrayList5;
                            arrayList9 = arrayList9;
                        }
                        i4++;
                        arrayList7 = arrayList7;
                        arrayList4 = arrayList4;
                        arrayList = arrayList;
                        arrayList5 = arrayList5;
                        arrayList9 = arrayList9;
                        arrayList6 = arrayList6;
                        jSONArray = jSONArray;
                        arrayList2 = arrayList2;
                    } else {
                        arrayList2 = arrayList2;
                        arrayList4 = arrayList4;
                        arrayList6 = arrayList6;
                    }
                    arrayList8 = arrayList;
                    int i17 = i3;
                    if (i11 != 6) {
                        if (i11 == 8) {
                            if (getMapViewListener() != null) {
                                getMapViewListener().onClickedRouteObj(arrayList4);
                            }
                        } else if (i11 != 25) {
                            if (getMapViewListener() != null) {
                                getMapViewListener().onClickedPoiObj(arrayList8);
                            }
                        } else if (getMapViewListener() != null) {
                            getMapViewListener().onClickedPoiObj(arrayList8);
                        }
                    } else if (getMapViewListener() != null) {
                        getMapViewListener().onClickedMapObj(arrayList6);
                    }
                    return true;
                }
            } catch (JSONException unused3) {
                return false;
            }
        } catch (JSONException unused4) {
            return false;
        }
    }

    private void d() {
        MessageProxy.unRegisterMessageHandler(4000, this.x);
        MessageProxy.unRegisterMessageHandler(519, this.x);
        MessageProxy.unRegisterMessageHandler(39, this.x);
        MessageProxy.unRegisterMessageHandler(512, this.x);
        MessageProxy.unRegisterMessageHandler(65297, this.x);
        MessageProxy.unRegisterMessageHandler(UIMsg.MsgDefine.V_WM_VSTREETCLICKBACKGROUND, this.x);
        MessageProxy.unRegisterMessageHandler(50, this.x);
        MessageProxy.unRegisterMessageHandler(51, this.x);
        MessageProxy.unRegisterMessageHandler(65301, this.x);
        MessageProxy.unRegisterMessageHandler(41, this.x);
        MessageProxy.unRegisterMessageHandler(UIMsg.MsgDefine.MSG_MAP_DATA_NET_RESPONSE, this.x);
        MessageProxy.unRegisterMessageHandler(UIMsg.MsgDefine.V_WM_PRISM_FLOOR_ANIMATE_STOP, this.x);
    }

    private boolean c(int i, int i2) {
        SoftReference<MapViewInterface> softReference;
        JSONException jSONException;
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        if (!a() || (softReference = this.d0) == null || softReference.get() == null) {
            return false;
        }
        String strGetNearlyObjID = this.v.GetNearlyObjID(-1L, i, i2, this.nearlyRadius);
        if (strGetNearlyObjID != null && !strGetNearlyObjID.equals("")) {
            try {
                jSONObject = new JSONObject(strGetNearlyObjID);
                try {
                    jSONObject.put("px", i);
                    jSONObject.put("py", i2);
                } catch (JSONException e2) {
                    jSONException = e2;
                    jSONException.printStackTrace();
                }
            } catch (JSONException e3) {
                jSONException = e3;
                jSONObject = null;
            }
            if (this.mListeners == null) {
                return false;
            }
            boolean z = false;
            for (int i3 = 0; i3 < this.mListeners.size(); i3++) {
                v vVar = this.mListeners.get(i3);
                if (jSONObject != null && vVar != null) {
                    vVar.b(JSONObjectInstrumentation.toString(jSONObject));
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dataset");
                    if (jSONArrayOptJSONArray != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null && jSONObjectOptJSONObject.optInt(MapBundleKey.MapObjKey.OBJ_TYPE) >= 90909) {
                        z = true;
                    }
                }
            }
            return z;
        }
        if (this.t || this.mListeners == null || getMapView() == null || getMapView().getProjection() == null) {
            return false;
        }
        GeoPoint geoPointFromPixels = getMapView().getProjection().fromPixels(i, i2);
        for (int i4 = 0; i4 < this.mListeners.size(); i4++) {
            v vVar2 = this.mListeners.get(i4);
            if (vVar2 != null) {
                vVar2.b(geoPointFromPixels);
            }
        }
        return false;
    }

    public void saveScreenToLocal(String str) {
        saveScreenToLocal(str, 0, 0, 0, 0);
    }

    public void setMapStatus(Bundle bundle) {
        if (a()) {
            this.v.SetMapStatus(bundle);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setMapStatus(MapStatus mapStatus) {
        if (!a() || mapStatus == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, mapStatus.level);
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, mapStatus.rotation);
        bundle.putDouble("overlooking", mapStatus.overlooking);
        bundle.putDouble("centerptx", mapStatus.centerPtX);
        bundle.putDouble("centerpty", mapStatus.centerPtY);
        bundle.putDouble("centerptz", mapStatus.centerPtZ);
        bundle.putInt("left", mapStatus.winRound.left);
        bundle.putInt("right", mapStatus.winRound.right);
        bundle.putInt("top", mapStatus.winRound.top);
        bundle.putInt("bottom", mapStatus.winRound.bottom);
        bundle.putLong("gleft", mapStatus.geoRound.left);
        bundle.putLong("gbottom", mapStatus.geoRound.bottom);
        bundle.putLong("gtop", mapStatus.geoRound.top);
        bundle.putLong("gright", mapStatus.geoRound.right);
        bundle.putFloat("yoffset", mapStatus.yOffset);
        bundle.putFloat("xoffset", mapStatus.xOffset);
        bundle.putInt("animatime", mapStatus.animationTime);
        bundle.putInt("animation", mapStatus.hasAnimation);
        bundle.putInt("animationType", mapStatus.animationType);
        bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
        bundle.putString("panoid", mapStatus.panoId);
        bundle.putInt("autolink", 0);
        bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
        bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
        bundle.putInt("ssext", mapStatus.streetExt);
        bundle.putFloat("roadOffsetX", mapStatus.roadOffsetX);
        bundle.putFloat("roadOffsetY", mapStatus.roadOffsetY);
        bundle.putFloat("adapterZoomUnits", mapStatus.adapterZoomUnits);
        mapStatusChangeStart();
        this.v.SetMapStatus(bundle);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setMapStatusWithAnimation(MapStatus mapStatus, int i) {
        if (!a() || this.v == null || mapStatus == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, mapStatus.level);
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, mapStatus.rotation);
        bundle.putDouble("overlooking", mapStatus.overlooking);
        if (!isCompass && !this.J) {
            if (this.q != null && this.s) {
                Projection projection = this.d0.get().getProjection();
                Point point = this.q;
                GeoPoint geoPointFromPixels = projection.fromPixels(point.x, point.y);
                bundle.putDouble("centerptx", geoPointFromPixels.getLongitudeE6());
                bundle.putDouble("centerpty", geoPointFromPixels.getLatitudeE6());
            } else {
                LatLng latLng = this.r;
                if (latLng != null && this.s) {
                    GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
                    bundle.putDouble("centerptx", geoPointLl2mc.getLongitudeE6());
                    bundle.putDouble("centerpty", geoPointLl2mc.getLatitudeE6());
                } else {
                    bundle.putDouble("centerptx", mapStatus.centerPtX);
                    bundle.putDouble("centerpty", mapStatus.centerPtY);
                }
            }
        } else {
            bundle.putDouble("centerptx", mapStatus.centerPtX);
            bundle.putDouble("centerpty", mapStatus.centerPtY);
        }
        bundle.putDouble("centerptz", mapStatus.centerPtZ);
        bundle.putInt("left", mapStatus.winRound.left);
        bundle.putInt("right", mapStatus.winRound.right);
        bundle.putInt("top", mapStatus.winRound.top);
        bundle.putInt("bottom", mapStatus.winRound.bottom);
        bundle.putLong("gleft", mapStatus.geoRound.left);
        bundle.putLong("gright", mapStatus.geoRound.right);
        bundle.putLong("gbottom", mapStatus.geoRound.bottom);
        bundle.putLong("gtop", mapStatus.geoRound.top);
        bundle.putFloat("xoffset", mapStatus.xOffset);
        bundle.putFloat("yoffset", mapStatus.yOffset);
        bundle.putInt("animation", 1);
        bundle.putInt("animatime", i);
        bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
        bundle.putString("panoid", mapStatus.panoId);
        bundle.putInt("autolink", 0);
        bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
        bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
        bundle.putInt("ssext", mapStatus.streetExt);
        bundle.putFloat("roadOffsetX", mapStatus.roadOffsetX);
        bundle.putFloat("roadOffsetY", mapStatus.roadOffsetY);
        bundle.putFloat("adapterZoomUnits", mapStatus.adapterZoomUnits);
        mapStatusChangeStart();
        this.mIsAnimating = true;
        this.v.SetMapStatus(bundle);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setMapStatusWithAnimation(MapStatus mapStatus, int i, int i2) {
        if (!a() || this.v == null || mapStatus == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("animationType", i);
        bundle.putInt("animatime", i2);
        bundle.putInt("left", mapStatus.winRound.left);
        bundle.putInt("right", mapStatus.winRound.right);
        bundle.putInt("top", mapStatus.winRound.top);
        bundle.putInt("bottom", mapStatus.winRound.bottom);
        if (i != 4) {
            bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, mapStatus.level);
            bundle.putDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, mapStatus.rotation);
            bundle.putDouble("overlooking", mapStatus.overlooking);
            bundle.putDouble("centerptx", mapStatus.centerPtX);
            bundle.putDouble("centerpty", mapStatus.centerPtY);
            bundle.putDouble("centerptz", mapStatus.centerPtZ);
            bundle.putLong("gleft", mapStatus.geoRound.left);
            bundle.putLong("gright", mapStatus.geoRound.right);
            bundle.putLong("gbottom", mapStatus.geoRound.bottom);
            bundle.putLong("gtop", mapStatus.geoRound.top);
            bundle.putFloat("xoffset", mapStatus.xOffset);
            bundle.putFloat("yoffset", mapStatus.yOffset);
            bundle.putInt("bfpp", mapStatus.bfpp ? 1 : 0);
            bundle.putString("panoid", mapStatus.panoId);
            bundle.putInt("autolink", 0);
            bundle.putFloat("siangle", mapStatus.streetIndicateAngle);
            bundle.putInt("isbirdeye", mapStatus.isBirdEye ? 1 : 0);
            bundle.putInt("ssext", mapStatus.streetExt);
            bundle.putFloat("roadOffsetX", mapStatus.roadOffsetX);
            bundle.putFloat("roadOffsetY", mapStatus.roadOffsetY);
            bundle.putFloat("adapterZoomUnits", mapStatus.adapterZoomUnits);
        }
        this.v.SetNewMapStatus(bundle);
    }

    private void b() {
        MessageProxy.registerMessageHandler(4000, this.x);
        MessageProxy.registerMessageHandler(519, this.x);
        MessageProxy.registerMessageHandler(39, this.x);
        MessageProxy.registerMessageHandler(512, this.x);
        MessageProxy.registerMessageHandler(65297, this.x);
        MessageProxy.registerMessageHandler(UIMsg.MsgDefine.V_WM_VSTREETCLICKBACKGROUND, this.x);
        MessageProxy.registerMessageHandler(50, this.x);
        MessageProxy.registerMessageHandler(51, this.x);
        MessageProxy.registerMessageHandler(65301, this.x);
        MessageProxy.registerMessageHandler(41, this.x);
        MessageProxy.registerMessageHandler(UIMsg.MsgDefine.MSG_MAP_DATA_NET_RESPONSE, this.x);
        MessageProxy.registerMessageHandler(UIMsg.MsgDefine.V_WM_PRISM_FLOOR_ANIMATE_STOP, this.x);
    }

    private void a(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        c = x;
        d = y;
        MapMsgProc(4, 0, x | (y << 16));
        e = true;
        this.f0 = motionEvent.getDownTime();
    }

    private boolean a(int i, int i2, boolean z) {
        SoftReference<MapViewInterface> softReference = this.d0;
        if (softReference != null && softReference.get() != null) {
            int zoomUnitsInMeter = (int) (((double) this.nearlyRadius) * getZoomUnitsInMeter());
            MapViewInterface mapViewInterface = this.d0.get();
            int size = mapViewInterface.getBmlayers().size() - 1;
            while (size >= 0) {
                int i3 = i;
                int i4 = i2;
                boolean z2 = z;
                if (mapViewInterface.getBmlayers().get(size).a(i3, i4, zoomUnitsInMeter, z2, this.V)) {
                    return true;
                }
                size--;
                i = i3;
                i2 = i4;
                z = z2;
            }
        }
        return false;
    }

    private boolean a(int i, int i2, int i3) {
        int i4;
        long j;
        int iOptInt;
        int i5;
        String strGetNearlyObjID;
        boolean z = false;
        if (!a()) {
            return false;
        }
        SoftReference<MapViewInterface> softReference = this.d0;
        if (softReference != null && softReference.get() != null) {
            MapViewInterface mapViewInterface = this.d0.get();
            long j2 = 0;
            try {
                int size = mapViewInterface.getOverlays().size() - 1;
                while (true) {
                    if (size < 0) {
                        i5 = -1;
                        iOptInt = -1;
                        j = j2;
                        break;
                        break;
                    }
                    Overlay overlay = mapViewInterface.getOverlays().get(size);
                    if (overlay.mType == 27) {
                        j = overlay.mLayerID;
                        try {
                            int zoomUnitsInMeter = (int) (((double) this.nearlyRadius) * getZoomUnitsInMeter());
                            AppBaseMap appBaseMap = this.v;
                            if (appBaseMap != null && (strGetNearlyObjID = appBaseMap.GetNearlyObjID(j, i2, i3, zoomUnitsInMeter)) != null && !strGetNearlyObjID.equals("")) {
                                JSONObject jSONObject = (JSONObject) new JSONObject(strGetNearlyObjID).getJSONArray("dataset").get(0);
                                int i10 = jSONObject.getInt("itemindex");
                                try {
                                    iOptInt = jSONObject.optInt("clickindex", -1);
                                    z = true;
                                    i5 = i10;
                                    break;
                                } catch (JSONException unused) {
                                    i4 = i10;
                                    j2 = j;
                                    iOptInt = -1;
                                    j = j2;
                                    i5 = i4;
                                    break;
                                }
                            }
                            j2 = j;
                        } catch (JSONException unused2) {
                            i4 = -1;
                        }
                        j2 = j;
                        iOptInt = -1;
                        j = j2;
                        i5 = i4;
                        break;
                        break;
                    }
                    size--;
                }
            } catch (JSONException unused3) {
                i4 = -1;
            }
            if (i == 1 && getMapViewListener() != null && getMapView() != null && getMapView().getProjection() != null) {
                GeoPoint geoPointFromPixels = mapViewInterface.getProjection().fromPixels(i2, i3);
                if (iOptInt != -1) {
                    getMapViewListener().onClickedItem(i5, iOptInt, geoPointFromPixels, j);
                } else {
                    getMapViewListener().onClickedItem(i5, geoPointFromPixels, j);
                }
            }
        }
        return z;
    }

    private MapStatus a(boolean z) {
        if (!a()) {
            return new MapStatus();
        }
        Bundle bundleGetMapStatus = this.v.GetMapStatus(z);
        if (bundleGetMapStatus == null) {
            return new MapStatus();
        }
        MapStatus mapStatus = new MapStatus();
        mapStatus.level = (float) bundleGetMapStatus.getDouble(MapBundleKey.MapObjKey.OBJ_LEVEL);
        mapStatus.rotation = (int) bundleGetMapStatus.getDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION);
        mapStatus.overlooking = (int) bundleGetMapStatus.getDouble("overlooking");
        mapStatus.centerPtX = bundleGetMapStatus.getDouble("centerptx");
        mapStatus.centerPtY = bundleGetMapStatus.getDouble("centerpty");
        mapStatus.centerPtZ = bundleGetMapStatus.getDouble("centerptz");
        mapStatus.winRound.left = bundleGetMapStatus.getInt("left");
        mapStatus.winRound.right = bundleGetMapStatus.getInt("right");
        mapStatus.winRound.top = bundleGetMapStatus.getInt("top");
        mapStatus.winRound.bottom = bundleGetMapStatus.getInt("bottom");
        mapStatus.geoRound.left = bundleGetMapStatus.getLong("gleft");
        mapStatus.geoRound.right = bundleGetMapStatus.getLong("gright");
        mapStatus.geoRound.top = bundleGetMapStatus.getLong("gtop");
        mapStatus.geoRound.bottom = bundleGetMapStatus.getLong("gbottom");
        mapStatus.xOffset = bundleGetMapStatus.getFloat("xoffset");
        mapStatus.yOffset = bundleGetMapStatus.getFloat("yoffset");
        mapStatus.bfpp = bundleGetMapStatus.getInt("bfpp") == 1;
        mapStatus.panoId = bundleGetMapStatus.getString("panoid");
        mapStatus.streetIndicateAngle = bundleGetMapStatus.getFloat("siangle");
        mapStatus.isBirdEye = bundleGetMapStatus.getInt("isbirdeye") == 1;
        mapStatus.streetExt = bundleGetMapStatus.getInt("ssext");
        mapStatus.roadOffsetX = bundleGetMapStatus.getFloat("roadOffsetX");
        mapStatus.roadOffsetY = bundleGetMapStatus.getFloat("roadOffsetY");
        mapStatus.bOverlookSpringback = bundleGetMapStatus.getInt("boverlookback") == 1;
        mapStatus.minOverlooking = (int) bundleGetMapStatus.getFloat("minoverlook");
        mapStatus.xScreenOffset = bundleGetMapStatus.getFloat("xScreenOffset");
        mapStatus.yScreenOffset = bundleGetMapStatus.getFloat("yScreenOffset");
        mapStatus.adapterZoomUnits = bundleGetMapStatus.getFloat("adapterZoomUnits");
        MapStatus.GeoBound geoBound = mapStatus.geoRound;
        if (geoBound.left <= -20037508) {
            geoBound.left = -20037508L;
        }
        if (geoBound.right >= 20037508) {
            geoBound.right = 20037508L;
        }
        if (geoBound.top >= 20037508) {
            geoBound.top = 20037508L;
        }
        if (geoBound.bottom <= -20037508) {
            geoBound.bottom = -20037508L;
        }
        return mapStatus;
    }
}
