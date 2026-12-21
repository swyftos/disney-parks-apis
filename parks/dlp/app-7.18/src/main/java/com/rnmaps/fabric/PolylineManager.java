package com.rnmaps.fabric;

import android.util.DisplayMetrics;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.viewmanagers.RNMapsPolylineManagerDelegate;
import com.facebook.react.viewmanagers.RNMapsPolylineManagerInterface;
import com.rnmaps.maps.MapPolyline;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@ReactModule(name = PolylineManager.REACT_CLASS)
public class PolylineManager extends ViewGroupManager<MapPolyline> implements RNMapsPolylineManagerInterface<MapPolyline> {
    public static final String REACT_CLASS = "RNMapsPolyline";
    private final RNMapsPolylineManagerDelegate<MapPolyline, PolylineManager> delegate;
    private DisplayMetrics metrics;

    public PolylineManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.delegate = new RNMapsPolylineManagerDelegate<>(this);
        this.metrics = new DisplayMetrics();
        ((WindowManager) reactApplicationContext.getSystemService("window")).getDefaultDisplay().getRealMetrics(this.metrics);
    }

    public ViewManagerDelegate<MapPolyline> getDelegate() {
        return this.delegate;
    }

    public String getName() {
        return REACT_CLASS;
    }

    public MapPolyline createViewInstance(ThemedReactContext themedReactContext) {
        return new MapPolyline(themedReactContext);
    }

    @Nullable
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        return MapPolyline.getExportedCustomBubblingEventTypeConstants();
    }

    @Nullable
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return new HashMap();
    }

    public void setCoordinates(MapPolyline mapPolyline, @Nullable ReadableArray readableArray) {
        mapPolyline.setCoordinates(readableArray);
    }

    public void setStrokeColor(MapPolyline mapPolyline, @Nullable Integer num) {
        mapPolyline.setColor(num.intValue());
    }

    public void setStrokeColors(MapPolyline mapPolyline, @Nullable ReadableArray readableArray) {
        mapPolyline.setStrokeColors(readableArray);
    }

    public void setStrokeWidth(MapPolyline mapPolyline, float f) {
        mapPolyline.setWidth(this.metrics.density * f);
    }

    public void setGeodesic(MapPolyline mapPolyline, boolean z) {
        mapPolyline.setGeodesic(z);
    }

    public void setLineCap(MapPolyline mapPolyline, @Nullable String str) {
        mapPolyline.setLineCap(str);
    }

    public void setLineDashPattern(MapPolyline mapPolyline, @Nullable ReadableArray readableArray) {
        mapPolyline.setLineDashPattern(readableArray);
    }

    public void setLineJoin(MapPolyline mapPolyline, @Nullable String str) {
        mapPolyline.setLineJoin(str);
    }

    public void setTappable(MapPolyline mapPolyline, boolean z) {
        mapPolyline.setTappable(z);
    }

    public void setZIndex(MapPolyline mapPolyline, float f) {
        mapPolyline.setZIndex(f);
    }
}
