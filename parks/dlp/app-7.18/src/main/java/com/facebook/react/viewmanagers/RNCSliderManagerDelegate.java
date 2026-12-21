package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNCSliderManagerInterface;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public class RNCSliderManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNCSliderManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNCSliderManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t, String str, @Nullable Object obj) {
        str.hashCode();
        switch (str) {
            case "vertical":
                ((RNCSliderManagerInterface) this.mViewManager).setVertical(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "maximumTrackTintColor":
                ((RNCSliderManagerInterface) this.mViewManager).setMaximumTrackTintColor(t, ColorPropConverter.getColor(obj, t.getContext()));
                break;
            case "thumbImage":
                ((RNCSliderManagerInterface) this.mViewManager).setThumbImage(t, (ReadableMap) obj);
                break;
            case "upperLimit":
                ((RNCSliderManagerInterface) this.mViewManager).setUpperLimit(t, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "minimumTrackTintColor":
                ((RNCSliderManagerInterface) this.mViewManager).setMinimumTrackTintColor(t, ColorPropConverter.getColor(obj, t.getContext()));
                break;
            case "maximumTrackImage":
                ((RNCSliderManagerInterface) this.mViewManager).setMaximumTrackImage(t, (ReadableMap) obj);
                break;
            case "testID":
                ((RNCSliderManagerInterface) this.mViewManager).setTestID(t, obj != null ? (String) obj : null);
                break;
            case "step":
                ((RNCSliderManagerInterface) this.mViewManager).setStep(t, obj != null ? ((Double) obj).doubleValue() : 0.0d);
                break;
            case "value":
                ((RNCSliderManagerInterface) this.mViewManager).setValue(t, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "disabled":
                ((RNCSliderManagerInterface) this.mViewManager).setDisabled(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "inverted":
                ((RNCSliderManagerInterface) this.mViewManager).setInverted(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "accessibilityIncrements":
                ((RNCSliderManagerInterface) this.mViewManager).setAccessibilityIncrements(t, (ReadableArray) obj);
                break;
            case "maximumValue":
                ((RNCSliderManagerInterface) this.mViewManager).setMaximumValue(t, obj != null ? ((Double) obj).doubleValue() : 0.0d);
                break;
            case "trackImage":
                ((RNCSliderManagerInterface) this.mViewManager).setTrackImage(t, (ReadableMap) obj);
                break;
            case "accessibilityUnits":
                ((RNCSliderManagerInterface) this.mViewManager).setAccessibilityUnits(t, obj != null ? (String) obj : null);
                break;
            case "tapToSeek":
                ((RNCSliderManagerInterface) this.mViewManager).setTapToSeek(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "minimumValue":
                ((RNCSliderManagerInterface) this.mViewManager).setMinimumValue(t, obj != null ? ((Double) obj).doubleValue() : 0.0d);
                break;
            case "lowerLimit":
                ((RNCSliderManagerInterface) this.mViewManager).setLowerLimit(t, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case "minimumTrackImage":
                ((RNCSliderManagerInterface) this.mViewManager).setMinimumTrackImage(t, (ReadableMap) obj);
                break;
            case "thumbTintColor":
                ((RNCSliderManagerInterface) this.mViewManager).setThumbTintColor(t, ColorPropConverter.getColor(obj, t.getContext()));
                break;
            default:
                super.kotlinCompat$setProperty(t, str, obj);
                break;
        }
    }
}
