package com.disney.wdpro.facilityui.maps.provider;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.mapapi.map.BaiduMap;
import com.disney.wdpro.commons.utils.LatitudeLongitude;
import com.disney.wdpro.commons.utils.LatitudeLongitudeBounds;
import com.disney.wdpro.facilityui.maps.pins.baidu.BaiduFinderClusterItem;
import com.disney.wdpro.facilityui.util.MapTypeEnum;
import com.disney.wdpro.support.acp.model.navigation.NavigationRouteItem;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface MapProvider {

    public interface OnMapClickListener {
        void onMapClicked(LatitudeLongitude latitudeLongitude);
    }

    void centerOnUserLocation();

    void cleanOverlays();

    void displayBounds(LatitudeLongitudeBounds latitudeLongitudeBounds);

    void displayRoutes(Bitmap bitmap, NavigationRouteItem navigationRouteItem);

    void followUser(boolean z);

    BaiduMap getBaiduMap();

    ViewGroup getMapView();

    int mapLayoutResourceId();

    void moveCamera(LatitudeLongitude latitudeLongitude, float f);

    void moveCamera(LatitudeLongitudeBounds latitudeLongitudeBounds, int i);

    void onCreate(Bundle bundle, View view);

    void onDestroy();

    void onHiddenChanged(boolean z);

    void onItemClick(BaiduFinderClusterItem baiduFinderClusterItem);

    void onLowMemory();

    void onPause();

    void onResume();

    void onSaveInstanceState(Bundle bundle);

    void refreshPinSelectedStatus();

    void setLocationChangeListener(LocationChangeListener locationChangeListener);

    void setMapTypeEnum(MapTypeEnum mapTypeEnum);

    void setMyLocationEnabled(boolean z);

    void setOnMapClickListener(OnMapClickListener onMapClickListener);

    void setPadding(int i, int i2, int i3, int i4);
}
