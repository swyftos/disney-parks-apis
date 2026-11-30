package com.disney.wdpro.facilityui.maps.overlayutil;

import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.Marker;
import com.baidu.mapapi.map.MarkerOptions;
import com.baidu.mapapi.map.OverlayOptions;
import com.baidu.mapapi.map.Polyline;
import com.baidu.mapapi.map.PolylineOptions;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.route.WalkingRouteLine;
import com.disney.wdpro.facilityui.util.ZIndexEnum;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class WalkingRouteOverlay extends OverlayManager {
    private WalkingRouteLine mRouteLine;

    public WalkingRouteOverlay(BaiduMap baiduMap) {
        super(baiduMap);
        this.mRouteLine = null;
    }

    public int getLineColor() {
        return 0;
    }

    public BitmapDescriptor getLineCustomTexture() {
        return null;
    }

    @Override // com.disney.wdpro.facilityui.maps.overlayutil.OverlayManager
    public final List<OverlayOptions> getOverlayOptions() {
        if (this.mRouteLine == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.mRouteLine.getAllStep() != null && this.mRouteLine.getAllStep().size() > 0) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<WalkingRouteLine.WalkingStep> it = this.mRouteLine.getAllStep().iterator();
            while (it.hasNext()) {
                List<LatLng> wayPoints = it.next().getWayPoints();
                if (wayPoints != null) {
                    arrayList2.addAll(wayPoints);
                }
            }
            PolylineOptions polylineOptionsCustomTexture = new PolylineOptions().width(32.0f).points(arrayList2).customTexture(getLineCustomTexture());
            ZIndexEnum zIndexEnum = ZIndexEnum.Z_NEGATIVE_10;
            arrayList.add(polylineOptionsCustomTexture.zIndex(zIndexEnum.getIndex()));
            WalkingRouteLine.WalkingStep walkingStep = this.mRouteLine.getAllStep().get(0);
            if (walkingStep != null) {
                arrayList.add(new MarkerOptions().position(walkingStep.getWayPoints().get(0)).icon(getStartMarker()).anchor(0.5f, 0.5f).zIndex(zIndexEnum.getIndex()));
            }
            WalkingRouteLine.WalkingStep walkingStep2 = this.mRouteLine.getAllStep().get(this.mRouteLine.getAllStep().size() - 1);
            if (walkingStep2 != null) {
                arrayList.add(new MarkerOptions().position(walkingStep2.getWayPoints().get(walkingStep2.getWayPoints().size() - 1)).icon(getTerminalMarker()).anchor(0.5f, 0.5f).zIndex(zIndexEnum.getIndex()));
            }
        }
        return arrayList;
    }

    public BitmapDescriptor getStartMarker() {
        return null;
    }

    public BitmapDescriptor getTerminalMarker() {
        return null;
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnMarkerClickListener
    public final boolean onMarkerClick(Marker marker) {
        return true;
    }

    @Override // com.baidu.mapapi.map.BaiduMap.OnPolylineClickListener
    public boolean onPolylineClick(Polyline polyline) {
        return false;
    }

    public void setData(WalkingRouteLine walkingRouteLine) {
        this.mRouteLine = walkingRouteLine;
    }
}
