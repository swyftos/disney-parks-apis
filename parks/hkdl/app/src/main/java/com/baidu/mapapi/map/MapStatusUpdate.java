package com.baidu.mapapi.map;

import android.graphics.Point;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public final class MapStatusUpdate {
    private static final String a = "MapStatusUpdate";
    private int b;
    MapStatus c;
    LatLng d;
    LatLngBounds e;
    int f;
    int g;
    float h;
    int i;
    int j;
    float k;
    Point l;
    int m = 0;
    int n = 0;
    int o = 0;
    int p = 0;

    private MapStatusUpdate() {
    }

    MapStatus a(com.baidu.mapsdkplatform.comapi.map.b bVar, MapStatus mapStatus) {
        Point point;
        if (bVar == null || mapStatus == null) {
            return null;
        }
        Point point2 = mapStatus.targetScreen;
        Point point3 = bVar.X;
        if (point3 != null) {
            if (point2 != null && (point = bVar.W) != null && (point.x != point3.x || point.y != point3.y)) {
                point2 = point;
            }
            bVar.X = null;
        } else {
            bVar.W = point2;
        }
        Point point4 = point2;
        switch (this.b) {
            case 1:
                MapStatus mapStatus2 = this.c;
                if (mapStatus2.targetScreen != null) {
                    return mapStatus2;
                }
                MapStatus mapStatus3 = this.c;
                return new MapStatus(mapStatus3.rotate, mapStatus3.target, mapStatus3.overlook, mapStatus3.zoom, point4, mapStatus3.bound);
            case 2:
                return new MapStatus(mapStatus.rotate, this.d, mapStatus.overlook, mapStatus.zoom, point4, null);
            case 3:
                LatLngBounds latLngBounds = this.e;
                if (latLngBounds == null) {
                    return null;
                }
                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLngBounds.southwest);
                GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.e.northeast);
                double longitudeE6 = geoPointLl2mc.getLongitudeE6();
                double latitudeE6 = geoPointLl2mc2.getLatitudeE6();
                double longitudeE7 = geoPointLl2mc2.getLongitudeE6();
                int latitudeE7 = (int) geoPointLl2mc.getLatitudeE6();
                WinRound winRound = mapStatus.c.j;
                return new MapStatus(mapStatus.rotate, this.e.getCenter(), mapStatus.overlook, bVar.a((int) longitudeE6, (int) latitudeE6, (int) longitudeE7, latitudeE7, winRound.right - winRound.left, winRound.bottom - winRound.top), point4, null);
            case 4:
                return new MapStatus(mapStatus.rotate, this.d, mapStatus.overlook, this.h, point4, null);
            case 5:
                GeoPoint geoPointA = bVar.a((bVar.D() / 2) + this.i, (bVar.q() / 2) + this.j);
                return new MapStatus(mapStatus.rotate, CoordUtil.mc2ll(geoPointA), mapStatus.overlook, mapStatus.zoom, point4, geoPointA.getLongitudeE6(), geoPointA.getLatitudeE6(), null);
            case 6:
                return new MapStatus(mapStatus.rotate, mapStatus.target, mapStatus.overlook, mapStatus.zoom + this.k, point4, mapStatus.b(), mapStatus.c(), null);
            case 7:
                Point point5 = this.l;
                return new MapStatus(mapStatus.rotate, CoordUtil.mc2ll(bVar.a(point5.x, point5.y)), mapStatus.overlook, this.k + mapStatus.zoom, this.l, null);
            case 8:
                return new MapStatus(mapStatus.rotate, mapStatus.target, mapStatus.overlook, this.h, point4, mapStatus.b(), mapStatus.c(), null);
            case 9:
                LatLngBounds latLngBounds2 = this.e;
                if (latLngBounds2 == null) {
                    return null;
                }
                GeoPoint geoPointLl2mc3 = CoordUtil.ll2mc(latLngBounds2.southwest);
                GeoPoint geoPointLl2mc4 = CoordUtil.ll2mc(this.e.northeast);
                return new MapStatus(mapStatus.rotate, this.e.getCenter(), mapStatus.overlook, bVar.a((int) geoPointLl2mc3.getLongitudeE6(), (int) geoPointLl2mc4.getLatitudeE6(), (int) geoPointLl2mc4.getLongitudeE6(), (int) geoPointLl2mc3.getLatitudeE6(), this.f, this.g), point4, null);
            case 10:
                if (this.e == null) {
                    return null;
                }
                int iD = (bVar.D() - this.m) - this.o;
                if (iD < 0) {
                    iD = bVar.D();
                    LogInstrumentation.e(a, "Bound paddingLeft or paddingRight too larger, please check");
                }
                int iQ = (bVar.q() - this.n) - this.p;
                if (iQ < 0) {
                    iQ = bVar.q();
                    LogInstrumentation.e(a, "Bound paddingTop or paddingBottom too larger, please check");
                }
                float fA = a(this.e, bVar, iD, iQ);
                LatLng latLngA = a(this.e, bVar, a(fA));
                if (latLngA == null) {
                    LogInstrumentation.e(a, "Bound center error");
                    return null;
                }
                bVar.X = new Point(this.m + (iD / 2), this.n + (iQ / 2));
                boolean zA = a(this.e, bVar);
                boolean zA2 = a(this.m, this.n, this.o, this.p, bVar);
                if (zA || zA2) {
                    MapStatus mapStatus4 = new MapStatus(0.0f, latLngA, mapStatus.overlook, fA, bVar.X, null);
                    bVar.a(a(mapStatus4));
                    return mapStatus4;
                }
                if (bVar.r() != null) {
                    return bVar.r().c;
                }
                return null;
            case 11:
                if (this.e == null) {
                    return null;
                }
                int iD2 = (bVar.D() - this.m) - this.o;
                if (iD2 < 0) {
                    iD2 = bVar.D();
                    LogInstrumentation.e(a, "Bound paddingLeft or paddingRight too larger, please check");
                }
                int i = iD2;
                int iQ2 = (bVar.q() - this.n) - this.p;
                if (iQ2 < 0) {
                    iQ2 = bVar.q();
                    LogInstrumentation.e(a, "Bound paddingTop or paddingBottom too larger, please check");
                }
                int i2 = iQ2;
                GeoPoint geoPointLl2mc5 = CoordUtil.ll2mc(this.e.southwest);
                GeoPoint geoPointLl2mc6 = CoordUtil.ll2mc(this.e.northeast);
                float fA2 = bVar.a((int) geoPointLl2mc5.getLongitudeE6(), (int) geoPointLl2mc6.getLatitudeE6(), (int) geoPointLl2mc6.getLongitudeE6(), (int) geoPointLl2mc5.getLatitudeE6(), i, i2);
                bVar.X = new Point(this.m + (i / 2), this.n + (i2 / 2));
                return new MapStatus(0.0f, this.e.getCenter(), mapStatus.overlook, fA2, bVar.X, null);
            default:
                return null;
        }
    }

    MapStatusUpdate(int i) {
        this.b = i;
    }

    private float a(LatLngBounds latLngBounds, com.baidu.mapsdkplatform.comapi.map.b bVar, int i, int i2) {
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLngBounds.southwest);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(latLngBounds.northeast);
        int longitudeE6 = (int) geoPointLl2mc.getLongitudeE6();
        int latitudeE6 = (int) geoPointLl2mc.getLatitudeE6();
        return bVar.a(longitudeE6, (int) geoPointLl2mc2.getLatitudeE6(), (int) geoPointLl2mc2.getLongitudeE6(), latitudeE6, i, i2);
    }

    private boolean a(LatLngBounds latLngBounds, com.baidu.mapsdkplatform.comapi.map.b bVar) {
        MapStatusUpdate mapStatusUpdateR = bVar.r();
        if (mapStatusUpdateR == null) {
            return true;
        }
        LatLng latLng = latLngBounds.southwest;
        double d = latLng.latitude;
        double d2 = latLng.longitude;
        LatLng latLng2 = latLngBounds.northeast;
        double d3 = latLng2.latitude;
        double d4 = latLng2.longitude;
        LatLngBounds latLngBounds2 = mapStatusUpdateR.e;
        LatLng latLng3 = latLngBounds2.southwest;
        double d5 = latLng3.latitude;
        double d6 = latLng3.longitude;
        LatLng latLng4 = latLngBounds2.northeast;
        return (d == d5 && d2 == d6 && d3 == latLng4.latitude && d4 == latLng4.longitude) ? false : true;
    }

    private boolean a(int i, int i2, int i3, int i4, com.baidu.mapsdkplatform.comapi.map.b bVar) {
        MapStatusUpdate mapStatusUpdateR = bVar.r();
        return (mapStatusUpdateR != null && i == mapStatusUpdateR.m && i2 == mapStatusUpdateR.n && i3 == mapStatusUpdateR.o && i4 == mapStatusUpdateR.p) ? false : true;
    }

    private LatLng a(LatLngBounds latLngBounds, com.baidu.mapsdkplatform.comapi.map.b bVar, float f) {
        double longitudeE6;
        double latitudeE6;
        double latitudeE7;
        if (latLngBounds == null || bVar == null) {
            return null;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLngBounds.getCenter());
        int i = this.m;
        double d = i * f;
        int i2 = this.o;
        double d2 = i2 * f;
        double d3 = this.n * f;
        double d4 = this.p * f;
        if (i > i2) {
            longitudeE6 = geoPointLl2mc.getLongitudeE6() - ((d - d2) / 2.0d);
        } else if (i < i2) {
            longitudeE6 = geoPointLl2mc.getLongitudeE6() + ((d2 - d) / 2.0d);
        } else {
            longitudeE6 = geoPointLl2mc.getLongitudeE6();
        }
        int i3 = this.n;
        int i4 = this.p;
        if (i3 < i4) {
            latitudeE7 = geoPointLl2mc.getLatitudeE6() - ((d4 - d3) / 2.0d);
        } else {
            if (i3 > i4) {
                latitudeE7 = geoPointLl2mc.getLatitudeE6();
                d3 -= d4;
            } else {
                latitudeE6 = geoPointLl2mc.getLatitudeE6();
            }
            return CoordUtil.mc2ll(new GeoPoint(latitudeE6, longitudeE6));
        }
        latitudeE6 = latitudeE7 + (d3 / 2.0d);
        return CoordUtil.mc2ll(new GeoPoint(latitudeE6, longitudeE6));
    }

    private MapStatusUpdate a(MapStatus mapStatus) {
        MapStatusUpdate mapStatusUpdate = new MapStatusUpdate();
        synchronized (this) {
            mapStatusUpdate.c = mapStatus;
            mapStatusUpdate.e = this.e;
            mapStatusUpdate.m = this.m;
            mapStatusUpdate.n = this.n;
            mapStatusUpdate.o = this.o;
            mapStatusUpdate.p = this.p;
        }
        return mapStatusUpdate;
    }

    private float a(float f) {
        return (float) (Math.pow(2.0d, 18.0f - f) / ((double) SysOSUtil.getDensityDpi()));
    }
}
