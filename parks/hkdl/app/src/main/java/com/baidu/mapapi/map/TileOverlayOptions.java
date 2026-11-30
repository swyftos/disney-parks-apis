package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public final class TileOverlayOptions {
    private static Bundle a = null;
    private static final String b = "TileOverlayOptions";
    private TileProvider d;
    public int datasource;
    public String urlString;
    private int c = 209715200;
    private int e = 20;
    private int f = 3;
    private int g = 15786414;
    private int h = -20037726;
    private int i = -15786414;
    private int j = 20037726;

    public TileOverlayOptions() {
        Bundle bundle = new Bundle();
        a = bundle;
        bundle.putInt("rectr", this.g);
        a.putInt("rectb", this.h);
        a.putInt("rectl", this.i);
        a.putInt("rectt", this.j);
    }

    private TileOverlayOptions a(int i, int i2) {
        this.e = i;
        this.f = i2;
        return this;
    }

    public TileOverlayOptions setMaxTileTmp(int i) {
        this.c = i;
        return this;
    }

    public TileOverlayOptions setPositionFromBounds(LatLngBounds latLngBounds) {
        if (latLngBounds == null) {
            throw new IllegalArgumentException("BDMapSDKException: bound can not be null");
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLngBounds.northeast);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(latLngBounds.southwest);
        double latitudeE6 = geoPointLl2mc.getLatitudeE6();
        double longitudeE6 = geoPointLl2mc2.getLongitudeE6();
        double latitudeE7 = geoPointLl2mc2.getLatitudeE6();
        double longitudeE7 = geoPointLl2mc.getLongitudeE6();
        if (latitudeE6 <= latitudeE7 || longitudeE7 <= longitudeE6) {
            LogInstrumentation.e(b, "BDMapSDKException: bounds is illegal, use default bounds");
            return this;
        }
        a.putInt("rectr", (int) longitudeE7);
        a.putInt("rectb", (int) latitudeE7);
        a.putInt("rectl", (int) longitudeE6);
        a.putInt("rectt", (int) latitudeE6);
        return this;
    }

    public TileOverlayOptions tileProvider(TileProvider tileProvider) {
        if (tileProvider == null) {
            return null;
        }
        if (tileProvider instanceof UrlTileProvider) {
            this.datasource = 1;
            String tileUrl = ((UrlTileProvider) tileProvider).getTileUrl();
            if (tileUrl == null || "".equals(tileUrl) || !tileUrl.contains("{x}") || !tileUrl.contains("{y}") || !tileUrl.contains("{z}")) {
                LogInstrumentation.e(b, "tile url template is illegal, must contains {x}、{y}、{z}");
                return null;
            }
            this.urlString = tileUrl;
        } else {
            if (!(tileProvider instanceof FileTileProvider)) {
                LogInstrumentation.e(b, "tileProvider must be UrlTileProvider or FileTileProvider");
                return null;
            }
            this.datasource = 0;
        }
        this.d = tileProvider;
        int maxDisLevel = tileProvider.getMaxDisLevel();
        int minDisLevel = tileProvider.getMinDisLevel();
        if (maxDisLevel > 21 || minDisLevel < 3) {
            LogInstrumentation.e(b, "display level is illegal");
            return this;
        }
        a(maxDisLevel, minDisLevel);
        return this;
    }

    TileOverlay a(BaiduMap baiduMap) {
        return new TileOverlay(baiduMap, this.d);
    }

    Bundle a() {
        a.putString(MapBundleKey.MapObjKey.OBJ_URL, this.urlString);
        a.putInt("datasource", this.datasource);
        a.putInt("maxDisplay", this.e);
        a.putInt("minDisplay", this.f);
        a.putInt("sdktiletmpmax", this.c);
        return a;
    }
}
