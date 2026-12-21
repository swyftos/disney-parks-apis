package com.rnmaps.fabric;

import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.viewmanagers.RNMapsCircleManagerDelegate;
import com.facebook.react.viewmanagers.RNMapsCircleManagerInterface;
import com.rnmaps.maps.MapCircle;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@ReactModule(name = CircleManager.REACT_CLASS)
public class CircleManager extends ViewGroupManager<MapCircle> implements RNMapsCircleManagerInterface<MapCircle> {
    public static final String REACT_CLASS = "RNMapsCircle";
    private final RNMapsCircleManagerDelegate<MapCircle, CircleManager> delegate;

    public CircleManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.delegate = new RNMapsCircleManagerDelegate<>(this);
    }

    public ViewManagerDelegate<MapCircle> getDelegate() {
        return this.delegate;
    }

    public String getName() {
        return REACT_CLASS;
    }

    public MapCircle createViewInstance(ThemedReactContext themedReactContext) {
        return new MapCircle(themedReactContext);
    }

    @Nullable
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        return MapCircle.getExportedCustomBubblingEventTypeConstants();
    }

    @Nullable
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return new HashMap();
    }

    public void setZIndex(MapCircle mapCircle, float f) {
        mapCircle.setZIndex(f);
    }

    public void setCenter(MapCircle mapCircle, @Nullable ReadableMap readableMap) {
        mapCircle.setCenter(readableMap);
    }

    public void setFillColor(MapCircle mapCircle, @Nullable Integer num) {
        mapCircle.setFillColor(num.intValue());
    }

    public void setRadius(MapCircle mapCircle, double d) {
        mapCircle.setRadius(d);
    }

    public void setStrokeColor(MapCircle mapCircle, @Nullable Integer num) {
        mapCircle.setStrokeColor(num.intValue());
    }

    public void setStrokeWidth(MapCircle mapCircle, float f) {
        mapCircle.setStrokeWidth(f);
    }

    public void setTappable(MapCircle mapCircle, boolean z) {
        mapCircle.setTappable(z);
    }
}
