package com.rnmaps.fabric;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.viewmanagers.RNMapsUrlTileManagerDelegate;
import com.facebook.react.viewmanagers.RNMapsUrlTileManagerInterface;
import com.rnmaps.maps.MapUrlTile;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@ReactModule(name = UrlTileManager.REACT_CLASS)
public class UrlTileManager extends ViewGroupManager<MapUrlTile> implements RNMapsUrlTileManagerInterface<MapUrlTile> {
    public static final String REACT_CLASS = "RNMapsUrlTile";
    private final RNMapsUrlTileManagerDelegate<MapUrlTile, UrlTileManager> delegate;

    public void setShouldReplaceMapContent(MapUrlTile mapUrlTile, boolean z) {
    }

    public UrlTileManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.delegate = new RNMapsUrlTileManagerDelegate<>(this);
    }

    public ViewManagerDelegate<MapUrlTile> getDelegate() {
        return this.delegate;
    }

    public String getName() {
        return REACT_CLASS;
    }

    public MapUrlTile createViewInstance(ThemedReactContext themedReactContext) {
        return new MapUrlTile(themedReactContext);
    }

    @Nullable
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        return new HashMap();
    }

    @Nullable
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return new HashMap();
    }

    public void setDoubleTileSize(MapUrlTile mapUrlTile, boolean z) {
        mapUrlTile.setDoubleTileSize(z);
    }

    public void setFlipY(MapUrlTile mapUrlTile, boolean z) {
        mapUrlTile.setFlipY(z);
    }

    public void setMaximumNativeZ(MapUrlTile mapUrlTile, int i) {
        mapUrlTile.setMaximumNativeZ(i);
    }

    public void setMaximumZ(MapUrlTile mapUrlTile, int i) {
        mapUrlTile.setMaximumZ(i);
    }

    public void setMinimumZ(MapUrlTile mapUrlTile, int i) {
        mapUrlTile.setMinimumZ(i);
    }

    public void setOfflineMode(MapUrlTile mapUrlTile, boolean z) {
        mapUrlTile.setOfflineMode(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setZIndex(@NonNull MapUrlTile mapUrlTile, float f) {
        super/*com.facebook.react.uimanager.BaseViewManager*/.setZIndex(mapUrlTile, f);
        mapUrlTile.setZIndex(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setOpacity(@NonNull MapUrlTile mapUrlTile, float f) {
        super/*com.facebook.react.uimanager.BaseViewManager*/.setOpacity(mapUrlTile, f);
        mapUrlTile.setOpacity(f);
    }

    public void setTileCacheMaxAge(MapUrlTile mapUrlTile, int i) {
        mapUrlTile.setTileCacheMaxAge(i);
    }

    public void setTileCachePath(MapUrlTile mapUrlTile, @Nullable String str) {
        mapUrlTile.setTileCachePath(str);
    }

    public void setTileSize(MapUrlTile mapUrlTile, int i) {
        mapUrlTile.setTileSize(i);
    }

    public void setUrlTemplate(MapUrlTile mapUrlTile, @Nullable String str) {
        mapUrlTile.setUrlTemplate(str);
    }
}
