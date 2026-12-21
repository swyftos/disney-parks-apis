package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNMapsCircleManagerInterface;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public class RNMapsCircleManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNMapsCircleManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNMapsCircleManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t, String str, @Nullable Object obj) {
        str.hashCode();
        switch (str) {
            case "center":
                ((RNMapsCircleManagerInterface) this.mViewManager).setCenter(t, (ReadableMap) obj);
                break;
            case "fillColor":
                ((RNMapsCircleManagerInterface) this.mViewManager).setFillColor(t, ColorPropConverter.getColor(obj, t.getContext()));
                break;
            case "radius":
                ((RNMapsCircleManagerInterface) this.mViewManager).setRadius(t, obj == null ? Double.NaN : ((Double) obj).doubleValue());
                break;
            case "tappable":
                ((RNMapsCircleManagerInterface) this.mViewManager).setTappable(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "strokeColor":
                ((RNMapsCircleManagerInterface) this.mViewManager).setStrokeColor(t, ColorPropConverter.getColor(obj, t.getContext()));
                break;
            case "strokeWidth":
                ((RNMapsCircleManagerInterface) this.mViewManager).setStrokeWidth(t, obj == null ? 0.0f : ((Double) obj).floatValue());
                break;
            default:
                super.kotlinCompat$setProperty(t, str, obj);
                break;
        }
    }
}
