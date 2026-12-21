package com.rnmaps.fabric;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.viewmanagers.RNMapsWMSTileManagerDelegate;
import com.facebook.react.viewmanagers.RNMapsWMSTileManagerInterface;
import com.rnmaps.maps.MapWMSTile;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@ReactModule(name = WMSTileManager.REACT_CLASS)
public class WMSTileManager extends ViewGroupManager<MapWMSTile> implements RNMapsWMSTileManagerInterface<MapWMSTile> {
    public static final String REACT_CLASS = "RNMapsWMSTile";
    private final RNMapsWMSTileManagerDelegate<MapWMSTile, WMSTileManager> delegate;

    public void setShouldReplaceMapContent(MapWMSTile mapWMSTile, boolean z) {
    }

    public WMSTileManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.delegate = new RNMapsWMSTileManagerDelegate<>(this);
    }

    public ViewManagerDelegate<MapWMSTile> getDelegate() {
        return this.delegate;
    }

    public String getName() {
        return REACT_CLASS;
    }

    public MapWMSTile createViewInstance(ThemedReactContext themedReactContext) {
        return new MapWMSTile(themedReactContext);
    }

    @Nullable
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        return new HashMap();
    }

    @Nullable
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return new HashMap();
    }

    public void setMaximumNativeZ(MapWMSTile mapWMSTile, int i) {
        mapWMSTile.setMaximumNativeZ(i);
    }

    public void setMaximumZ(MapWMSTile mapWMSTile, int i) {
        mapWMSTile.setMaximumZ(i);
    }

    public void setMinimumZ(MapWMSTile mapWMSTile, int i) {
        mapWMSTile.setMinimumZ(i);
    }

    public void setOfflineMode(MapWMSTile mapWMSTile, boolean z) {
        mapWMSTile.setOfflineMode(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setZIndex(@NonNull MapWMSTile mapWMSTile, float f) {
        super/*com.facebook.react.uimanager.BaseViewManager*/.setZIndex(mapWMSTile, f);
        mapWMSTile.setZIndex(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setOpacity(@NonNull MapWMSTile mapWMSTile, float f) {
        super/*com.facebook.react.uimanager.BaseViewManager*/.setOpacity(mapWMSTile, f);
        mapWMSTile.setOpacity(f);
    }

    public void setTileCacheMaxAge(MapWMSTile mapWMSTile, int i) {
        mapWMSTile.setTileCacheMaxAge(i);
    }

    public void setTileCachePath(MapWMSTile mapWMSTile, @Nullable String str) {
        mapWMSTile.setTileCachePath(str);
    }

    public void setTileSize(MapWMSTile mapWMSTile, int i) {
        mapWMSTile.setTileSize(i);
    }

    public void setUrlTemplate(MapWMSTile mapWMSTile, @Nullable String str) {
        mapWMSTile.setUrlTemplate(str);
    }
}
