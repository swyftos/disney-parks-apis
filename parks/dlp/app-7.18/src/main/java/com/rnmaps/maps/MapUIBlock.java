package com.rnmaps.maps;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.fabric.interop.UIBlockViewResolver;
import com.facebook.react.uimanager.NativeViewHierarchyManager;
import com.facebook.react.uimanager.UIBlock;
import com.facebook.react.uimanager.UIManagerHelper;
import java.util.function.Function;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class MapUIBlock implements UIBlock, com.facebook.react.fabric.interop.UIBlock {
    private ReactApplicationContext context;
    private Function mapOperation;
    private Promise promise;
    private int tag;

    public MapUIBlock(int i, Promise promise, ReactApplicationContext reactApplicationContext, Function<MapView, Void> function) {
        this.tag = i;
        this.promise = promise;
        this.context = reactApplicationContext;
        this.mapOperation = function;
    }

    public void execute(NativeViewHierarchyManager nativeViewHierarchyManager) {
        executeImpl(nativeViewHierarchyManager, null);
    }

    public void execute(UIBlockViewResolver uIBlockViewResolver) {
        executeImpl(null, uIBlockViewResolver);
    }

    private void executeImpl(NativeViewHierarchyManager nativeViewHierarchyManager, UIBlockViewResolver uIBlockViewResolver) {
        MapView mapView = (MapView) (uIBlockViewResolver != null ? uIBlockViewResolver.resolveView(this.tag) : nativeViewHierarchyManager.resolveView(this.tag));
        if (mapView == null) {
            this.promise.reject("AirMapView not found");
        } else if (mapView.map == null) {
            this.promise.reject("AirMapView.map is not valid");
        } else {
            this.mapOperation.apply(mapView);
        }
    }

    public void addToUIManager() {
        UIManagerHelper.getUIManager(this.context, 2).addUIBlock(this);
    }
}
