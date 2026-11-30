package com.disney.wdpro.facilityui.maps.overlayutil;

import android.graphics.Color;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.disney.wdpro.facilityui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DisneyWalkingRouteOverlay extends WalkingRouteOverlay {
    public DisneyWalkingRouteOverlay(BaiduMap baiduMap) {
        super(baiduMap);
    }

    @Override // com.disney.wdpro.facilityui.maps.overlayutil.WalkingRouteOverlay
    public int getLineColor() {
        return Color.argb(178, 0, 78, 255);
    }

    @Override // com.disney.wdpro.facilityui.maps.overlayutil.WalkingRouteOverlay
    public BitmapDescriptor getLineCustomTexture() {
        return BitmapDescriptorFactory.fromAsset("ic_map_navigation_line_blue.webp");
    }

    @Override // com.disney.wdpro.facilityui.maps.overlayutil.WalkingRouteOverlay
    public BitmapDescriptor getStartMarker() {
        return BitmapDescriptorFactory.fromResource(R.drawable.ic_map_navigation_start);
    }

    @Override // com.disney.wdpro.facilityui.maps.overlayutil.WalkingRouteOverlay
    public BitmapDescriptor getTerminalMarker() {
        return BitmapDescriptorFactory.fromResource(R.drawable.ic_map_navigation_end);
    }
}
