package com.rnmaps.maps;

import android.util.DisplayMetrics;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.material.color.MaterialColors;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class MapOverlayManager extends ViewGroupManager<MapOverlay> {
    public MapOverlayManager(ReactApplicationContext reactApplicationContext) {
        ((WindowManager) reactApplicationContext.getSystemService("window")).getDefaultDisplay().getRealMetrics(new DisplayMetrics());
    }

    public String getName() {
        return "AIRMapOverlay";
    }

    public MapOverlay createViewInstance(ThemedReactContext themedReactContext) {
        return new MapOverlay(themedReactContext);
    }

    @ReactProp(name = "bounds")
    public void setBounds(MapOverlay mapOverlay, ReadableArray readableArray) {
        mapOverlay.setBounds(fixBoundsIfNecessary(readableArray));
    }

    private static LatLngBounds fixBoundsIfNecessary(ReadableArray readableArray) {
        double d = readableArray.getArray(0).getDouble(0);
        double d2 = readableArray.getArray(0).getDouble(1);
        double d3 = readableArray.getArray(1).getDouble(0);
        double d4 = readableArray.getArray(1).getDouble(1);
        double dMin = Math.min(d, d3);
        double dMax = Math.max(d, d3);
        return new LatLngBounds(new LatLng(dMin, Math.min(d2, d4)), new LatLng(dMax, Math.max(d2, d4)));
    }

    @ReactProp(name = "bearing")
    public void setBearing(MapOverlay mapOverlay, float f) {
        mapOverlay.setBearing(f);
    }

    @ReactProp(defaultFloat = MaterialColors.ALPHA_FULL, name = "zIndex")
    public void setZIndex(MapOverlay mapOverlay, float f) {
        mapOverlay.setZIndex(f);
    }

    @ReactProp(defaultFloat = MaterialColors.ALPHA_FULL, name = "opacity")
    public void setOpacity(MapOverlay mapOverlay, float f) {
        mapOverlay.setTransparency(1.0f - f);
    }

    @ReactProp(name = "image")
    public void setImage(MapOverlay mapOverlay, @Nullable String str) {
        mapOverlay.setImage(str);
    }

    @ReactProp(defaultBoolean = false, name = "tappable")
    public void setTappable(MapOverlay mapOverlay, boolean z) {
        mapOverlay.setTappable(z);
    }

    @Nullable
    public Map getExportedCustomDirectEventTypeConstants() {
        return MapBuilder.of("onPress", MapBuilder.of("registrationName", "onPress"));
    }
}
