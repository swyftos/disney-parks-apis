package com.rnmaps.fabric;

import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.viewmanagers.RNMapsOverlayManagerDelegate;
import com.facebook.react.viewmanagers.RNMapsOverlayManagerInterface;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.rnmaps.maps.MapOverlay;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@ReactModule(name = OverlayManager.REACT_CLASS)
public class OverlayManager extends ViewGroupManager<MapOverlay> implements RNMapsOverlayManagerInterface<MapOverlay> {
    public static final String REACT_CLASS = "RNMapsOverlay";
    private final RNMapsOverlayManagerDelegate<MapOverlay, OverlayManager> delegate;

    public void setOpacity(MapOverlay mapOverlay, float f) {
    }

    public OverlayManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.delegate = new RNMapsOverlayManagerDelegate<>(this);
    }

    public ViewManagerDelegate<MapOverlay> getDelegate() {
        return this.delegate;
    }

    public String getName() {
        return REACT_CLASS;
    }

    public MapOverlay createViewInstance(ThemedReactContext themedReactContext) {
        return new MapOverlay(themedReactContext);
    }

    @Nullable
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        return MapOverlay.getExportedCustomBubblingEventTypeConstants();
    }

    @Nullable
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return new HashMap();
    }

    public void setZIndex(MapOverlay mapOverlay, float f) {
        mapOverlay.setZIndex(f);
    }

    public void setBearing(MapOverlay mapOverlay, float f) {
        mapOverlay.setBearing(f);
    }

    public void setBounds(MapOverlay mapOverlay, @Nullable ReadableMap readableMap) {
        mapOverlay.setBounds(new LatLngBounds(new LatLng(readableMap.getMap("southWest").getDouble("latitude"), readableMap.getMap("southWest").getDouble("longitude")), new LatLng(readableMap.getMap("northEast").getDouble("latitude"), readableMap.getMap("northEast").getDouble("longitude"))));
    }

    public void setImage(MapOverlay mapOverlay, @Nullable ReadableMap readableMap) {
        if (readableMap != null) {
            mapOverlay.setImage(readableMap.getString("uri"));
        }
    }

    public void setTappable(MapOverlay mapOverlay, boolean z) {
        mapOverlay.setTappable(z);
    }
}
