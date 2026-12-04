package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNMapsMapViewManagerInterface;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes3.dex */
public class RNMapsMapViewManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNMapsMapViewManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNMapsMapViewManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t, String str, @Nullable Object obj) {
        str.hashCode();
        float fFloatValue = BitmapDescriptorFactory.HUE_RED;
        switch (str) {
            case "userInterfaceStyle":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setUserInterfaceStyle(t, (String) obj);
                break;
            case "zoomTapEnabled":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setZoomTapEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "showsTraffic":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setShowsTraffic(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "cameraZoomRange":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setCameraZoomRange(t, (ReadableMap) obj);
                break;
            case "minDelta":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setMinDelta(t, obj != null ? ((Double) obj).doubleValue() : 0.0d);
                break;
            case "pitchEnabled":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setPitchEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "camera":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setCamera(t, (ReadableMap) obj);
                break;
            case "userLocationFastestInterval":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setUserLocationFastestInterval(t, obj != null ? ((Double) obj).intValue() : 5000);
                break;
            case "scrollEnabled":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setScrollEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "kmlSrc":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setKmlSrc(t, obj != null ? (String) obj : null);
                break;
            case "rotateEnabled":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setRotateEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "followsUserLocation":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setFollowsUserLocation(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "region":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setRegion(t, (ReadableMap) obj);
                break;
            case "showsBuildings":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setShowsBuildings(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "mapPadding":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setMapPadding(t, (ReadableMap) obj);
                break;
            case "initialCamera":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setInitialCamera(t, (ReadableMap) obj);
                break;
            case "poiClickEnabled":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setPoiClickEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "toolbarEnabled":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setToolbarEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "googleMapId":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setGoogleMapId(t, obj != null ? (String) obj : null);
                break;
            case "zoomControlEnabled":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setZoomControlEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "handlePanDrag":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setHandlePanDrag(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "initialRegion":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setInitialRegion(t, (ReadableMap) obj);
                break;
            case "googleRenderer":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setGoogleRenderer(t, (String) obj);
                break;
            case "compassOffset":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setCompassOffset(t, (ReadableMap) obj);
                break;
            case "loadingIndicatorColor":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setLoadingIndicatorColor(t, ColorPropConverter.getColor(obj, t.getContext()));
                break;
            case "moveOnMarkerPress":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setMoveOnMarkerPress(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "showsCompass":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setShowsCompass(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "maxDelta":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setMaxDelta(t, obj != null ? ((Double) obj).doubleValue() : 0.0d);
                break;
            case "cacheEnabled":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setCacheEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "mapType":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setMapType(t, (String) obj);
                break;
            case "maxZoom":
                RNMapsMapViewManagerInterface rNMapsMapViewManagerInterface = (RNMapsMapViewManagerInterface) this.mViewManager;
                if (obj != null) {
                    fFloatValue = ((Double) obj).floatValue();
                }
                rNMapsMapViewManagerInterface.setMaxZoom(t, fFloatValue);
                break;
            case "minZoom":
                RNMapsMapViewManagerInterface rNMapsMapViewManagerInterface2 = (RNMapsMapViewManagerInterface) this.mViewManager;
                if (obj != null) {
                    fFloatValue = ((Double) obj).floatValue();
                }
                rNMapsMapViewManagerInterface2.setMinZoom(t, fFloatValue);
                break;
            case "paddingAdjustmentBehavior":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setPaddingAdjustmentBehavior(t, (String) obj);
                break;
            case "userLocationUpdateInterval":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setUserLocationUpdateInterval(t, obj != null ? ((Double) obj).intValue() : 5000);
                break;
            case "showsUserLocation":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setShowsUserLocation(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "showsIndoors":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setShowsIndoors(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "userLocationPriority":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setUserLocationPriority(t, (String) obj);
                break;
            case "userLocationAnnotationTitle":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setUserLocationAnnotationTitle(t, obj != null ? (String) obj : null);
                break;
            case "tintColor":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setTintColor(t, ColorPropConverter.getColor(obj, t.getContext()));
                break;
            case "liteMode":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setLiteMode(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "scrollDuringRotateOrZoomEnabled":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setScrollDuringRotateOrZoomEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "showsScale":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setShowsScale(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "zoomEnabled":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setZoomEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "loadingBackgroundColor":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setLoadingBackgroundColor(t, ColorPropConverter.getColor(obj, t.getContext()));
                break;
            case "legalLabelInsets":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setLegalLabelInsets(t, (ReadableMap) obj);
                break;
            case "showsMyLocationButton":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setShowsMyLocationButton(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "showsIndoorLevelPicker":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setShowsIndoorLevelPicker(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "userLocationCalloutEnabled":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setUserLocationCalloutEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "customMapStyleString":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setCustomMapStyleString(t, obj != null ? (String) obj : null);
                break;
            case "loadingEnabled":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setLoadingEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : false);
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
            case "fitToSuppliedMarkers":
                ((RNMapsMapViewManagerInterface) this.mViewManager).fitToSuppliedMarkers(t, readableArray.getString(0), readableArray.getString(1), readableArray.getBoolean(2));
                break;
            case "setIndoorActiveLevelIndex":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setIndoorActiveLevelIndex(t, readableArray.getInt(0));
                break;
            case "setCamera":
                ((RNMapsMapViewManagerInterface) this.mViewManager).setCamera(t, readableArray.getString(0));
                break;
            case "fitToElements":
                ((RNMapsMapViewManagerInterface) this.mViewManager).fitToElements(t, readableArray.getString(0), readableArray.getBoolean(1));
                break;
            case "animateCamera":
                ((RNMapsMapViewManagerInterface) this.mViewManager).animateCamera(t, readableArray.getString(0), readableArray.getInt(1));
                break;
            case "animateToRegion":
                ((RNMapsMapViewManagerInterface) this.mViewManager).animateToRegion(t, readableArray.getString(0), readableArray.getInt(1));
                break;
            case "fitToCoordinates":
                ((RNMapsMapViewManagerInterface) this.mViewManager).fitToCoordinates(t, readableArray.getString(0), readableArray.getString(1), readableArray.getBoolean(2));
                break;
        }
    }
}
