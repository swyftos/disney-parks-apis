package com.rnmaps.fabric;

import android.graphics.Color;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.viewmanagers.RNMapsMarkerManagerDelegate;
import com.facebook.react.viewmanagers.RNMapsMarkerManagerInterface;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.rnmaps.maps.MapCallout;
import com.rnmaps.maps.MapMarker;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@ReactModule(name = MarkerManager.REACT_CLASS)
public class MarkerManager extends ViewGroupManager<MapMarker> implements RNMapsMarkerManagerInterface<MapMarker> {
    public static final String REACT_CLASS = "RNMapsMarker";
    private final RNMapsMarkerManagerDelegate<MapMarker, MarkerManager> delegate;

    public void redraw(MapMarker mapMarker) {
    }

    public void redrawCallout(MapMarker mapMarker) {
    }

    public void setCalloutAnchor(MapMarker mapMarker, @Nullable ReadableMap readableMap) {
    }

    public void setCalloutOffset(MapMarker mapMarker, @Nullable ReadableMap readableMap) {
    }

    public void setDisplayPriority(MapMarker mapMarker, @Nullable String str) {
    }

    public void setIsPreselected(MapMarker mapMarker, boolean z) {
    }

    public void setSubtitleVisibility(MapMarker mapMarker, @Nullable String str) {
    }

    public void setTitleVisibility(MapMarker mapMarker, @Nullable String str) {
    }

    public void setUseLegacyPinView(MapMarker mapMarker, boolean z) {
    }

    public MarkerManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.delegate = new RNMapsMarkerManagerDelegate<>(this);
    }

    public ViewManagerDelegate<MapMarker> getDelegate() {
        return this.delegate;
    }

    public String getName() {
        return REACT_CLASS;
    }

    public MapMarker createViewInstance(ThemedReactContext themedReactContext) {
        return new MapMarker(themedReactContext, null);
    }

    private MarkerOptions optionsForInitialProps(ReactStylesDiffMap reactStylesDiffMap) {
        MarkerOptions markerOptions = new MarkerOptions();
        if (reactStylesDiffMap != null) {
            if (reactStylesDiffMap.hasKey("opacity")) {
                markerOptions.alpha(reactStylesDiffMap.getFloat("opacity", 1.0f));
            }
            double d = 1.0d;
            double d2 = 0.5d;
            if (reactStylesDiffMap.hasKey("anchor")) {
                ReadableMap map = reactStylesDiffMap.getMap("anchor");
                markerOptions.anchor((float) ((map == null || !map.hasKey("x")) ? 0.5d : map.getDouble("x")), (float) ((map == null || !map.hasKey("y")) ? 1.0d : map.getDouble("y")));
            }
            if (reactStylesDiffMap.hasKey("coordinate")) {
                ReadableMap map2 = reactStylesDiffMap.getMap("coordinate");
                markerOptions.position(new LatLng(map2.getDouble("latitude"), map2.getDouble("longitude")));
            }
            if (reactStylesDiffMap.hasKey("title")) {
                markerOptions.title(reactStylesDiffMap.getString("title"));
            }
            if (reactStylesDiffMap.hasKey("description")) {
                markerOptions.snippet(reactStylesDiffMap.getString("description"));
            }
            if (reactStylesDiffMap.hasKey("draggable")) {
                markerOptions.draggable(reactStylesDiffMap.getBoolean("draggable", false));
            }
            if (reactStylesDiffMap.hasKey("rotation")) {
                markerOptions.rotation(reactStylesDiffMap.getFloat("rotation", BitmapDescriptorFactory.HUE_RED));
            }
            if (reactStylesDiffMap.hasKey("flat")) {
                markerOptions.flat(reactStylesDiffMap.getBoolean("flat", false));
            }
            if (reactStylesDiffMap.hasKey("calloutAnchor")) {
                ReadableMap map3 = reactStylesDiffMap.getMap("calloutAnchor");
                if (map3 != null && map3.hasKey("x")) {
                    d2 = map3.getDouble("x");
                }
                float f = (float) d2;
                if (map3 != null && map3.hasKey("y")) {
                    d = map3.getDouble("y");
                }
                markerOptions.infoWindowAnchor(f, (float) d);
            }
            if (reactStylesDiffMap.hasKey("zIndex")) {
                markerOptions.zIndex(reactStylesDiffMap.getFloat("zIndex", BitmapDescriptorFactory.HUE_RED));
            }
        }
        return markerOptions;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, android.view.ViewGroup, com.rnmaps.maps.MapMarker] */
    public MapMarker createViewInstance(int i, @NonNull ThemedReactContext themedReactContext, @Nullable ReactStylesDiffMap reactStylesDiffMap, @Nullable StateWrapper stateWrapper) {
        Object objUpdateState;
        ?? mapMarker = new MapMarker(themedReactContext, optionsForInitialProps(reactStylesDiffMap), null);
        mapMarker.setId(i);
        addEventEmitters(themedReactContext, (View) mapMarker);
        if (reactStylesDiffMap != null) {
            updateProperties((View) mapMarker, reactStylesDiffMap);
        }
        if (stateWrapper != null && (objUpdateState = updateState((View) mapMarker, reactStylesDiffMap, stateWrapper)) != null) {
            updateExtraData((ViewGroup) mapMarker, objUpdateState);
        }
        return mapMarker;
    }

    @Nullable
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        return MapMarker.getExportedCustomBubblingEventTypeConstants();
    }

    @Nullable
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return MapMarker.getExportedCustomDirectEventTypeConstants();
    }

    public void setAnchor(MapMarker mapMarker, @Nullable ReadableMap readableMap) {
        mapMarker.setAnchor((readableMap == null || !readableMap.hasKey("x")) ? 0.5d : readableMap.getDouble("x"), (readableMap == null || !readableMap.hasKey("y")) ? 1.0d : readableMap.getDouble("y"));
    }

    public void setImage(MapMarker mapMarker, @Nullable ReadableMap readableMap) {
        mapMarker.setImage(readableMap.getString("uri"));
    }

    public void setCoordinate(MapMarker mapMarker, @Nullable ReadableMap readableMap) {
        mapMarker.setCoordinate(readableMap);
    }

    public void setDescription(MapMarker mapMarker, @Nullable String str) {
        mapMarker.setSnippet(str);
    }

    public void setDraggable(MapMarker mapMarker, boolean z) {
        mapMarker.setDraggable(z);
    }

    public void setTitle(MapMarker mapMarker, @Nullable String str) {
        mapMarker.setTitle(str);
    }

    public void setIdentifier(MapMarker mapMarker, @Nullable String str) {
        mapMarker.setIdentifier(str);
    }

    public void setOpacity(MapMarker mapMarker, double d) {
        mapMarker.setOpacity((float) d);
    }

    public void setPinColor(MapMarker mapMarker, @Nullable Integer num) {
        float[] fArr = new float[3];
        Color.colorToHSV(num.intValue(), fArr);
        mapMarker.setMarkerHue(fArr[0]);
    }

    public void setTracksViewChanges(MapMarker mapMarker, boolean z) {
        Log.d("REACT NATIVE MAPS", "tracksViewChanges - MarkerManager" + z);
        mapMarker.setTracksViewChanges(z);
    }

    public void animateToCoordinates(MapMarker mapMarker, double d, double d2, int i) {
        mapMarker.animateToCoodinate(new LatLng(d, d2), Integer.valueOf(i));
    }

    public void setCoordinates(MapMarker mapMarker, double d, double d2) {
        mapMarker.setCoordinate(new LatLng(d, d2));
    }

    public void showCallout(MapMarker mapMarker) {
        ((Marker) mapMarker.getFeature()).showInfoWindow();
    }

    public void hideCallout(MapMarker mapMarker) {
        ((Marker) mapMarker.getFeature()).hideInfoWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addView(MapMarker mapMarker, View view, int i) {
        if (view instanceof MapCallout) {
            mapMarker.setCalloutView((MapCallout) view);
        } else {
            super.addView(mapMarker, view, i);
            mapMarker.update(true);
        }
    }
}
