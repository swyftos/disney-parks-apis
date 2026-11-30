package com.baidu.mapapi.map;

import com.baidu.mapsdkplatform.comapi.map.r;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.baidu.platform.comapi.map.MapTextureView;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class NaviMapExpand {
    private final com.baidu.mapsdkplatform.comapi.map.b a;
    private final r b;
    private final MapView c;
    private final MapSurfaceView d;
    private final TextureMapView e;
    private final MapTextureView f;

    public NaviMapExpand(com.baidu.mapsdkplatform.comapi.map.b bVar, r rVar, MapView mapView, MapSurfaceView mapSurfaceView, TextureMapView textureMapView, MapTextureView mapTextureView) {
        this.a = bVar;
        this.b = rVar;
        this.c = mapView;
        this.d = mapSurfaceView;
        this.e = textureMapView;
        this.f = mapTextureView;
    }

    public void setMapLanguage(MapLanguage mapLanguage, boolean z) {
        TextureMapView textureMapView;
        MapTextureView mapTextureView;
        MapView mapView;
        MapSurfaceView mapSurfaceView;
        com.baidu.mapsdkplatform.comapi.map.b bVar = this.a;
        if (bVar != null) {
            bVar.a(mapLanguage.ordinal(), z);
            com.baidu.mapsdkplatform.comapi.map.b bVar2 = this.a;
            MapLanguage mapLanguage2 = MapLanguage.ENGLISH;
            bVar2.G(mapLanguage != mapLanguage2);
            r rVar = this.b;
            if (rVar == r.GLSurfaceView && (mapView = this.c) != null && (mapSurfaceView = this.d) != null) {
                mapView.updateScaleUI(mapSurfaceView.getZoomLevel());
            } else if (rVar == r.TextureView && (textureMapView = this.e) != null && (mapTextureView = this.f) != null) {
                textureMapView.updateScaleUI(mapTextureView.getZoomLevel());
            }
            if (mapLanguage == mapLanguage2 || this.a.v()) {
                return;
            }
            this.a.r(false);
        }
    }
}
