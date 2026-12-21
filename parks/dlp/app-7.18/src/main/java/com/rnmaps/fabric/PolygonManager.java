package com.rnmaps.fabric;

import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.viewmanagers.RNMapsGooglePolygonManagerDelegate;
import com.facebook.react.viewmanagers.RNMapsGooglePolygonManagerInterface;
import com.rnmaps.maps.MapPolygon;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@ReactModule(name = PolygonManager.REACT_CLASS)
public class PolygonManager extends ViewGroupManager<MapPolygon> implements RNMapsGooglePolygonManagerInterface<MapPolygon> {
    public static final String REACT_CLASS = "RNMapsGooglePolygon";
    private final RNMapsGooglePolygonManagerDelegate<MapPolygon, PolygonManager> delegate;

    public PolygonManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.delegate = new RNMapsGooglePolygonManagerDelegate<>(this);
    }

    public ViewManagerDelegate<MapPolygon> getDelegate() {
        return this.delegate;
    }

    public String getName() {
        return REACT_CLASS;
    }

    public MapPolygon createViewInstance(ThemedReactContext themedReactContext) {
        return new MapPolygon(themedReactContext);
    }

    @Nullable
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        return MapPolygon.getExportedCustomBubblingEventTypeConstants();
    }

    @Nullable
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return new HashMap();
    }

    public void setCoordinates(MapPolygon mapPolygon, @Nullable ReadableArray readableArray) {
        mapPolygon.setCoordinates(readableArray);
    }

    public void setFillColor(MapPolygon mapPolygon, @Nullable Integer num) {
        mapPolygon.setFillColor(num.intValue());
    }

    public void setStrokeColor(MapPolygon mapPolygon, @Nullable Integer num) {
        mapPolygon.setStrokeColor(num.intValue());
    }

    public void setGeodesic(MapPolygon mapPolygon, boolean z) {
        mapPolygon.setGeodesic(z);
    }

    public void setHoles(MapPolygon mapPolygon, @Nullable ReadableArray readableArray) {
        mapPolygon.setHoles(readableArray);
    }

    public void setTappable(MapPolygon mapPolygon, boolean z) {
        mapPolygon.setTappable(z);
    }
}
