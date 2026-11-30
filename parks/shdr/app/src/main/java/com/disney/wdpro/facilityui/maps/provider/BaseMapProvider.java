package com.disney.wdpro.facilityui.maps.provider;

import android.view.View;
import com.disney.wdpro.commons.utils.LatitudeLongitude;
import com.disney.wdpro.facilityui.maps.pins.DisneyMarker;
import com.disney.wdpro.facilityui.maps.pins.OnFinderClusterItemSelectedListener;
import com.disney.wdpro.facilityui.maps.pins.baidu.BaiduFinderClusterItem;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.google.common.collect.ImmutableListMultimap;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface BaseMapProvider extends MapProvider {

    public interface InfoWindowAdapter {
        View getInfoContents();

        View getInfoWindow(DisneyMarker disneyMarker);

        void onItemMarkerClick(BaiduFinderClusterItem baiduFinderClusterItem);
    }

    public interface MapLoadedListener {
        void onMapLoaded();
    }

    public interface OnInfoWindowClickListener {
        void onInfoWindowClick(DisneyMarker disneyMarker);
    }

    void centerOnUserLocation(float f);

    int detailMapResourceId();

    void drawCircles();

    void reloadWaitTimes();

    void setFacilities(ImmutableListMultimap<LatitudeLongitude, FinderItem> immutableListMultimap);

    void setFacilities(ImmutableListMultimap<LatitudeLongitude, FinderItem> immutableListMultimap, FinderItem finderItem);

    void setInfoWindowAdapter(InfoWindowAdapter infoWindowAdapter);

    void setMapChangeListener(MapChangeListener mapChangeListener);

    void setMapLoadedListener(MapLoadedListener mapLoadedListener);

    void setMarkerWithInfoWindow(DisneyMarker disneyMarker, View view);

    void setOnFacilitySelectedListener(OnFinderClusterItemSelectedListener onFinderClusterItemSelectedListener);

    void setOnInfoWindowClickListener(OnInfoWindowClickListener onInfoWindowClickListener);

    void setPlanListMapFacilities(List<MyPlanMapMarkerBean> list);
}
