package com.rnmaps.fabric;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.viewmanagers.RNMapsMapViewManagerDelegate;
import com.facebook.react.viewmanagers.RNMapsMapViewManagerInterface;
import com.google.android.gms.common.images.ImageManager;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.OnMapsSdkInitializedCallback;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.rnmaps.maps.MapManager;
import com.rnmaps.maps.MapMarker;
import com.rnmaps.maps.MapView;
import com.rnmaps.maps.SizeReportingShadowNode;
import com.urbanairship.AirshipConfigOptions;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
@ReactModule(name = MapViewManager.REACT_CLASS)
public class MapViewManager extends ViewGroupManager<MapView> implements RNMapsMapViewManagerInterface<MapView> {
    public static final String REACT_CLASS = "RNMapsMapView";
    private static boolean rendererInitialized = false;
    private final RNMapsMapViewManagerDelegate<MapView, MapViewManager> delegate;

    public void setCameraZoomRange(MapView mapView, @Nullable ReadableMap readableMap) {
    }

    public void setCompassOffset(MapView mapView, @Nullable ReadableMap readableMap) {
    }

    public void setFollowsUserLocation(MapView mapView, boolean z) {
    }

    public void setGoogleMapId(MapView mapView, @Nullable String str) {
    }

    public void setLegalLabelInsets(MapView mapView, @Nullable ReadableMap readableMap) {
    }

    public void setLiteMode(MapView mapView, boolean z) {
    }

    public void setMaxDelta(MapView mapView, double d) {
    }

    public void setMinDelta(MapView mapView, double d) {
    }

    public void setPaddingAdjustmentBehavior(MapView mapView, @Nullable String str) {
    }

    public void setShowsScale(MapView mapView, boolean z) {
    }

    public void setTintColor(MapView mapView, @Nullable Integer num) {
    }

    public void setUserInterfaceStyle(MapView mapView, @Nullable String str) {
    }

    public void setUserLocationAnnotationTitle(MapView mapView, @Nullable String str) {
    }

    public void setUserLocationCalloutEnabled(MapView mapView, boolean z) {
    }

    public void setZoomTapEnabled(MapView mapView, boolean z) {
    }

    protected void setupViewRecycling() {
    }

    public MapViewManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.delegate = new RNMapsMapViewManagerDelegate<>(this);
    }

    public ViewManagerDelegate<MapView> getDelegate() {
        return this.delegate;
    }

    public String getName() {
        return REACT_CLASS;
    }

    public MapView createViewInstance(ThemedReactContext themedReactContext) {
        return new MapView(themedReactContext, new GoogleMapOptions());
    }

    public int getChildCount(MapView mapView) {
        return mapView.getFeatureCount();
    }

    public View getChildAt(MapView mapView, int i) {
        return mapView.getFeatureAt(i);
    }

    public void removeViewAt(MapView mapView, int i) {
        mapView.removeFeatureAt(i);
    }

    private GoogleMapOptions optionsForInitialProps(ReactStylesDiffMap reactStylesDiffMap) {
        CameraPosition cameraPositionCameraPositionFromMap;
        GoogleMapOptions googleMapOptions = new GoogleMapOptions();
        if (reactStylesDiffMap != null) {
            setGoogleRenderer((MapView) null, reactStylesDiffMap.getString("googleRenderer"));
            if (reactStylesDiffMap.hasKey("liteMode")) {
                googleMapOptions.liteMode(reactStylesDiffMap.getBoolean("liteMode", false));
            }
            if (reactStylesDiffMap.hasKey("googleMapId")) {
                googleMapOptions.mapId(reactStylesDiffMap.getString("googleMapId"));
            }
            if (reactStylesDiffMap.getMap("initialCamera") != null && (cameraPositionCameraPositionFromMap = MapView.cameraPositionFromMap(reactStylesDiffMap.getMap("initialCamera"))) != null) {
                googleMapOptions.camera(cameraPositionCameraPositionFromMap);
            }
            if (reactStylesDiffMap.hasKey("mapType") && reactStylesDiffMap.getString("mapType") != null) {
                googleMapOptions.mapType(mapTypeFromStrValue(reactStylesDiffMap.getString("mapType")));
            }
            if (reactStylesDiffMap.hasKey("minZoom") && reactStylesDiffMap.getInt("minZoom", 0) != 0) {
                googleMapOptions.minZoomPreference(reactStylesDiffMap.getInt("minZoom", 0));
            }
            if (reactStylesDiffMap.hasKey("maxZoom") && reactStylesDiffMap.getInt("maxZoom", 0) != 0) {
                googleMapOptions.maxZoomPreference(reactStylesDiffMap.getInt("maxZoom", 0));
            }
            if (reactStylesDiffMap.hasKey("userInterfaceStyle") && !reactStylesDiffMap.hasKey("liteMode")) {
                String string = reactStylesDiffMap.getString("userInterfaceStyle");
                if ("system".equals(string)) {
                    googleMapOptions.mapColorScheme(2);
                } else if ("light".equals(string)) {
                    googleMapOptions.mapColorScheme(0);
                } else if ("dark".equals(string)) {
                    googleMapOptions.mapColorScheme(1);
                }
            }
            if (reactStylesDiffMap.hasKey("pitchEnabled")) {
                googleMapOptions.tiltGesturesEnabled(reactStylesDiffMap.getBoolean("pitchEnabled", true));
            }
            if (reactStylesDiffMap.hasKey("rotateEnabled")) {
                googleMapOptions.rotateGesturesEnabled(reactStylesDiffMap.getBoolean("rotateEnabled", true));
            }
            if (reactStylesDiffMap.hasKey("scrollDuringRotateOrZoomEnabled")) {
                googleMapOptions.scrollGesturesEnabledDuringRotateOrZoom(reactStylesDiffMap.getBoolean("scrollDuringRotateOrZoomEnabled", true));
            }
            if (reactStylesDiffMap.hasKey("scrollEnabled")) {
                googleMapOptions.scrollGesturesEnabled(reactStylesDiffMap.getBoolean("scrollEnabled", true));
            }
            if (reactStylesDiffMap.hasKey("showsCompass")) {
                googleMapOptions.compassEnabled(reactStylesDiffMap.getBoolean("showsCompass", true));
            }
            if (reactStylesDiffMap.hasKey("toolbarEnabled")) {
                googleMapOptions.mapToolbarEnabled(reactStylesDiffMap.getBoolean("toolbarEnabled", true));
            }
            if (reactStylesDiffMap.hasKey("zoomControlEnabled")) {
                googleMapOptions.zoomControlsEnabled(reactStylesDiffMap.getBoolean("zoomControlEnabled", true));
            }
            if (reactStylesDiffMap.hasKey("zoomEnabled")) {
                googleMapOptions.zoomGesturesEnabled(reactStylesDiffMap.getBoolean("zoomEnabled", true));
            }
        }
        return googleMapOptions;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, android.view.ViewGroup, com.rnmaps.maps.MapView] */
    public MapView createViewInstance(int i, @NonNull ThemedReactContext themedReactContext, @Nullable ReactStylesDiffMap reactStylesDiffMap, @Nullable StateWrapper stateWrapper) {
        Object objUpdateState;
        ?? mapView = new MapView(themedReactContext, optionsForInitialProps(reactStylesDiffMap));
        mapView.setId(i);
        addEventEmitters(themedReactContext, (View) mapView);
        if (reactStylesDiffMap != null) {
            updateProperties((View) mapView, reactStylesDiffMap);
        }
        if (stateWrapper != null && (objUpdateState = updateState((View) mapView, reactStylesDiffMap, stateWrapper)) != null) {
            updateExtraData((ViewGroup) mapView, objUpdateState);
        }
        return mapView;
    }

    @Nullable
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        return MapView.getExportedCustomBubblingEventTypeConstants();
    }

    /* JADX INFO: renamed from: createShadowNodeInstance, reason: merged with bridge method [inline-methods] */
    public LayoutShadowNode m410createShadowNodeInstance() {
        return new SizeReportingShadowNode();
    }

    @Nullable
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return MapView.getExportedCustomDirectEventTypeConstants();
    }

    public void setCacheEnabled(MapView mapView, boolean z) {
        mapView.setCacheEnabled(z);
    }

    public void setCamera(MapView mapView, @Nullable ReadableMap readableMap) {
        mapView.setCamera(readableMap);
    }

    public void setPoiClickEnabled(MapView mapView, boolean z) {
        mapView.setPoiClickEnabled(z);
    }

    public void setInitialCamera(MapView mapView, @Nullable ReadableMap readableMap) {
        if (MapView.cameraPositionFromMap(readableMap) != null) {
            mapView.setInitialCameraSet(true);
        }
    }

    public void setInitialRegion(MapView mapView, @Nullable ReadableMap readableMap) {
        mapView.setInitialRegion(readableMap);
    }

    public void setKmlSrc(MapView mapView, @Nullable String str) {
        mapView.setKmlSrc(str);
    }

    public void setGoogleRenderer(MapView mapView, @Nullable String str) {
        if (rendererInitialized) {
            return;
        }
        MapsInitializer.Renderer renderer = MapsInitializer.Renderer.LATEST;
        if ("LEGACY".equals(str)) {
            renderer = MapsInitializer.Renderer.LEGACY;
        }
        MapsInitializer.initialize(getReactApplicationContext(), renderer, new OnMapsSdkInitializedCallback() { // from class: com.rnmaps.fabric.MapViewManager$$ExternalSyntheticLambda0
            public final void onMapsSdkInitialized(MapsInitializer.Renderer renderer2) {
                MapViewManager.lambda$setGoogleRenderer$0(renderer2);
            }
        });
        rendererInitialized = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setGoogleRenderer$0(MapsInitializer.Renderer renderer) {
        Log.d("AirMapRenderer", "Init with renderer: " + renderer);
    }

    public void setLoadingBackgroundColor(MapView mapView, @Nullable Integer num) {
        mapView.setLoadingBackgroundColor(num);
    }

    public void setLoadingEnabled(MapView mapView, boolean z) {
        mapView.setLoadingEnabled(z);
    }

    public void setLoadingIndicatorColor(MapView mapView, @Nullable Integer num) {
        mapView.setLoadingIndicatorColor(num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setMapPadding(MapView mapView, @Nullable ReadableMap readableMap) {
        int i;
        int i2;
        int i3;
        double d = mapView.getResources().getDisplayMetrics().density;
        int i4 = 0;
        if (readableMap != null) {
            int i5 = readableMap.hasKey("left") ? (int) (readableMap.getDouble("left") * d) : 0;
            i2 = readableMap.hasKey("top") ? (int) (readableMap.getDouble("top") * d) : 0;
            i3 = readableMap.hasKey("right") ? (int) (readableMap.getDouble("right") * d) : 0;
            i = readableMap.hasKey("bottom") ? (int) (readableMap.getDouble("bottom") * d) : 0;
            i4 = i5;
        } else {
            i = 0;
            i2 = 0;
            i3 = 0;
        }
        mapView.applyBaseMapPadding(i4, i2, i3, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addView(final MapView mapView, final View view, int i) {
        if (view instanceof MapMarker) {
            MapMarker mapMarker = (MapMarker) view;
            if (mapMarker.isLoadingImage()) {
                mapMarker.setImageLoadedListener(new ImageManager.OnImageLoadedListener() { // from class: com.rnmaps.fabric.MapViewManager$$ExternalSyntheticLambda1
                    public final void onImageLoaded(Uri uri, Drawable drawable, boolean z) {
                        MapViewManager.lambda$addView$1(mapView, view, uri, drawable, z);
                    }
                });
                return;
            }
        }
        mapView.addFeature(view, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addView$1(MapView mapView, View view, Uri uri, Drawable drawable, boolean z) {
        mapView.addFeature(view, mapView.getFeatureCount());
    }

    public void setMapType(MapView mapView, @Nullable String str) {
        mapView.setMapType(mapTypeFromStrValue(str));
    }

    private static int mapTypeFromStrValue(String str) {
        if ("hybrid".equals(str)) {
            return 4;
        }
        if (AirshipConfigOptions.FEATURE_NONE.equals(str)) {
            return 0;
        }
        if ("satellite".equals(str)) {
            return 2;
        }
        return (!"standard".equals(str) && "terrain".equals(str)) ? 3 : 1;
    }

    public void setMaxZoom(MapView mapView, float f) {
        mapView.setMaxZoomLevel(f);
    }

    public void setMinZoom(MapView mapView, float f) {
        mapView.setMinZoomLevel(f);
    }

    public void setMoveOnMarkerPress(MapView mapView, boolean z) {
        mapView.setMoveOnMarkerPress(z);
    }

    public void setHandlePanDrag(MapView mapView, boolean z) {
        mapView.setHandlePanDrag(z);
    }

    public void setPitchEnabled(MapView mapView, boolean z) {
        mapView.setPitchEnabled(z);
    }

    public void setRegion(MapView mapView, @Nullable ReadableMap readableMap) {
        mapView.setRegion(readableMap);
    }

    public void setRotateEnabled(MapView mapView, boolean z) {
        mapView.setRotateEnabled(z);
    }

    public void setScrollDuringRotateOrZoomEnabled(MapView mapView, boolean z) {
        mapView.setScrollDuringRotateOrZoomEnabled(z);
    }

    public void setScrollEnabled(MapView mapView, boolean z) {
        mapView.setScrollEnabled(z);
    }

    public void setShowsBuildings(MapView mapView, boolean z) {
        mapView.setShowBuildings(z);
    }

    public void setShowsCompass(MapView mapView, boolean z) {
        mapView.setShowsCompass(z);
    }

    public void setShowsIndoorLevelPicker(MapView mapView, boolean z) {
        mapView.setShowsIndoorLevelPicker(z);
    }

    public void setShowsIndoors(MapView mapView, boolean z) {
        mapView.setShowIndoors(z);
    }

    public void setShowsMyLocationButton(MapView mapView, boolean z) {
        mapView.setShowsMyLocationButton(z);
    }

    public void setShowsUserLocation(MapView mapView, boolean z) {
        mapView.setShowsUserLocation(z);
    }

    public void setToolbarEnabled(MapView mapView, boolean z) {
        mapView.setToolbarEnabled(z);
    }

    public void setCustomMapStyleString(MapView mapView, @Nullable String str) {
        mapView.setMapStyle(str);
    }

    public void setUserLocationFastestInterval(MapView mapView, int i) {
        mapView.setUserLocationFastestInterval(i);
    }

    public void setUserLocationPriority(MapView mapView, @Nullable String str) {
        mapView.setUserLocationPriority(MapManager.MY_LOCATION_PRIORITY.get(str).intValue());
    }

    public void setUserLocationUpdateInterval(MapView mapView, int i) {
        mapView.setUserLocationUpdateInterval(i);
    }

    public void setZoomControlEnabled(MapView mapView, boolean z) {
        mapView.setZoomControlEnabled(z);
    }

    public void setZoomEnabled(MapView mapView, boolean z) {
        mapView.setZoomEnabled(z);
    }

    public void setShowsTraffic(MapView mapView, boolean z) {
        mapView.setShowsTraffic(z);
    }

    public void animateToRegion(MapView mapView, String str, int i) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            double d = jSONObject.getDouble("longitude");
            double d2 = jSONObject.getDouble("latitude");
            double d3 = jSONObject.getDouble("longitudeDelta");
            double d4 = jSONObject.getDouble("latitudeDelta") / 2.0d;
            double d5 = d3 / 2.0d;
            mapView.animateToRegion(new LatLngBounds(new LatLng(d2 - d4, d - d5), new LatLng(d2 + d4, d + d5)), i);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public void setCamera(MapView mapView, String str) {
        try {
            mapView.moveToCamera(mapView.cameraPositionFromJSON(new JSONObject(str)));
        } catch (JSONException e) {
            Log.e("MapViewManager", "parse camera exception " + e);
        }
    }

    public void animateCamera(MapView mapView, String str, int i) {
        try {
            mapView.animateToCamera(mapView.cameraPositionFromJSON(new JSONObject(str)), i);
        } catch (JSONException e) {
            Log.e("MapViewManager", "parse camera exception " + e);
        }
    }

    public void fitToElements(MapView mapView, String str, boolean z) {
        ReadableMap readableMapConvertJsonToWritable;
        if (str != null) {
            try {
                readableMapConvertJsonToWritable = JSONUtil.convertJsonToWritable(new JSONObject(str));
            } catch (JSONException e) {
                Log.e("MapViewManager", "parse edgePaddingJSON exception " + e);
                return;
            }
        } else {
            readableMapConvertJsonToWritable = null;
        }
        mapView.fitToElements(readableMapConvertJsonToWritable, z);
    }

    public void fitToSuppliedMarkers(MapView mapView, String str, String str2, boolean z) {
        ReadableArray readableArrayConvertJsonArrayToWritable;
        if (str != null) {
            try {
                readableArrayConvertJsonArrayToWritable = JSONUtil.convertJsonArrayToWritable(new JSONArray(str));
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        } else {
            readableArrayConvertJsonArrayToWritable = null;
        }
        mapView.fitToSuppliedMarkers(readableArrayConvertJsonArrayToWritable, str2 != null ? JSONUtil.convertJsonToWritable(new JSONObject(str2)) : null, z);
    }

    public void fitToCoordinates(MapView mapView, String str, String str2, boolean z) {
        ReadableArray readableArrayConvertJsonArrayToWritable;
        if (str != null) {
            try {
                readableArrayConvertJsonArrayToWritable = JSONUtil.convertJsonArrayToWritable(new JSONArray(str));
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        } else {
            readableArrayConvertJsonArrayToWritable = null;
        }
        mapView.fitToCoordinates(readableArrayConvertJsonArrayToWritable, str2 != null ? JSONUtil.convertJsonToWritable(new JSONObject(str2)) : null, z);
    }

    public void setIndoorActiveLevelIndex(MapView mapView, int i) {
        mapView.setIndoorActiveLevelIndex(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDropViewInstance(MapView mapView) {
        super/*com.facebook.react.uimanager.ViewManager*/.onDropViewInstance(mapView);
        mapView.onDestroy();
    }
}
