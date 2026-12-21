package com.rnmaps.maps;

import androidx.annotation.Nullable;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.annotations.ReactProp;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class MapCalloutManager extends ViewGroupManager<MapCallout> {
    public String getName() {
        return "AIRMapCallout";
    }

    public MapCallout createViewInstance(ThemedReactContext themedReactContext) {
        return new MapCallout(themedReactContext);
    }

    @ReactProp(defaultBoolean = false, name = "tooltip")
    public void setTooltip(MapCallout mapCallout, boolean z) {
        mapCallout.setTooltip(z);
    }

    @Nullable
    public Map getExportedCustomDirectEventTypeConstants() {
        return MapBuilder.of("onPress", MapBuilder.of("registrationName", "onPress"));
    }

    /* JADX INFO: renamed from: createShadowNodeInstance, reason: merged with bridge method [inline-methods] */
    public LayoutShadowNode m419createShadowNodeInstance() {
        return new SizeReportingShadowNode();
    }

    public void updateExtraData(MapCallout mapCallout, Object obj) {
        Map map = (Map) obj;
        float fFloatValue = ((Float) map.get("width")).floatValue();
        float fFloatValue2 = ((Float) map.get("height")).floatValue();
        mapCallout.width = (int) fFloatValue;
        mapCallout.height = (int) fFloatValue2;
    }
}
