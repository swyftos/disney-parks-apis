package com.facebook.react.viewmanagers;

import android.util.Log;
import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNMapsMarkerManagerInterface;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public class RNMapsMarkerManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNMapsMarkerManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNMapsMarkerManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t, String str, @Nullable Object obj) {
        str.hashCode();
        switch (str) {
            case "useLegacyPinView":
                ((RNMapsMarkerManagerInterface) this.mViewManager).setUseLegacyPinView(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "description":
                ((RNMapsMarkerManagerInterface) this.mViewManager).setDescription(t, obj != null ? (String) obj : null);
                break;
            case "identifier":
                ((RNMapsMarkerManagerInterface) this.mViewManager).setIdentifier(t, obj != null ? (String) obj : null);
                break;
            case "anchor":
                ((RNMapsMarkerManagerInterface) this.mViewManager).setAnchor(t, (ReadableMap) obj);
                break;
            case "opacity":
                ((RNMapsMarkerManagerInterface) this.mViewManager).setOpacity(t, obj == null ? 1.0d : ((Double) obj).doubleValue());
                break;
            case "subtitleVisibility":
                ((RNMapsMarkerManagerInterface) this.mViewManager).setSubtitleVisibility(t, (String) obj);
                break;
            case "pinColor":
                ((RNMapsMarkerManagerInterface) this.mViewManager).setPinColor(t, ColorPropConverter.getColor(obj, t.getContext()));
                break;
            case "draggable":
                ((RNMapsMarkerManagerInterface) this.mViewManager).setDraggable(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "image":
                ((RNMapsMarkerManagerInterface) this.mViewManager).setImage(t, (ReadableMap) obj);
                break;
            case "title":
                ((RNMapsMarkerManagerInterface) this.mViewManager).setTitle(t, obj != null ? (String) obj : null);
                break;
            case "coordinate":
                ((RNMapsMarkerManagerInterface) this.mViewManager).setCoordinate(t, (ReadableMap) obj);
                break;
            case "tracksViewChanges":
                Log.d("REACT NATIVE MAPS", "tracksViewChanges - RNMapsMarkerManagerDelegate");
                ((RNMapsMarkerManagerInterface) this.mViewManager).setTracksViewChanges(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "calloutAnchor":
                ((RNMapsMarkerManagerInterface) this.mViewManager).setCalloutAnchor(t, (ReadableMap) obj);
                break;
            case "calloutOffset":
                ((RNMapsMarkerManagerInterface) this.mViewManager).setCalloutOffset(t, (ReadableMap) obj);
                break;
            case "titleVisibility":
                ((RNMapsMarkerManagerInterface) this.mViewManager).setTitleVisibility(t, (String) obj);
                break;
            case "isPreselected":
                ((RNMapsMarkerManagerInterface) this.mViewManager).setIsPreselected(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "displayPriority":
                ((RNMapsMarkerManagerInterface) this.mViewManager).setDisplayPriority(t, (String) obj);
                break;
            default:
                super.kotlinCompat$setProperty(t, str, obj);
                break;
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: receiveCommand */
    public void kotlinCompat$receiveCommand(T t, String str, @Nullable ReadableArray readableArray) {
        str.hashCode();
        switch (str) {
            case "redraw":
                ((RNMapsMarkerManagerInterface) this.mViewManager).redraw(t);
                break;
            case "animateToCoordinates":
                ((RNMapsMarkerManagerInterface) this.mViewManager).animateToCoordinates(t, readableArray.getDouble(0), readableArray.getDouble(1), readableArray.getInt(2));
                break;
            case "setCoordinates":
                ((RNMapsMarkerManagerInterface) this.mViewManager).setCoordinates(t, readableArray.getDouble(0), readableArray.getDouble(1));
                break;
            case "hideCallout":
                ((RNMapsMarkerManagerInterface) this.mViewManager).hideCallout(t);
                break;
            case "redrawCallout":
                ((RNMapsMarkerManagerInterface) this.mViewManager).redrawCallout(t);
                break;
            case "showCallout":
                ((RNMapsMarkerManagerInterface) this.mViewManager).showCallout(t);
                break;
        }
    }
}
