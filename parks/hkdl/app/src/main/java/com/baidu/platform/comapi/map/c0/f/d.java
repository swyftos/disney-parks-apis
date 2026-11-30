package com.baidu.platform.comapi.map.c0.f;

import android.graphics.Point;
import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapsdkplatform.comapi.map.s;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapStatus;
import com.baidu.platform.comapi.map.MapViewInterface;
import com.baidu.platform.comapi.map.v;
import com.baidu.platform.comapi.util.SysOSUtil;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class d extends a {
    private GeoPoint b;
    private int c;
    private float d;
    private Queue<com.baidu.platform.comapi.map.c0.a.c> e;
    private com.baidu.platform.comapi.map.c0.a.c f;
    private com.baidu.platform.comapi.map.c0.a.c g;
    private boolean h;
    private com.baidu.platform.comapi.map.c0.e.b i;
    private boolean j;
    private double k;
    private boolean l;
    private long m;

    public d(MapController mapController) {
        super(mapController);
        this.e = new LinkedList();
        this.h = false;
        this.j = false;
        this.k = 0.0d;
        this.l = false;
        this.m = 0L;
    }

    private void b(MapStatus mapStatus) {
        com.baidu.platform.comapi.map.c0.e.b bVar = this.i;
        double dAbs = Math.abs(new com.baidu.platform.comapi.map.c0.a.c(new com.baidu.platform.comapi.map.c0.a.C0122a(bVar.b.a, bVar.c.a), this.i.b).a);
        com.baidu.platform.comapi.map.c0.e.b bVar2 = this.i;
        double dAbs2 = Math.abs(new com.baidu.platform.comapi.map.c0.a.c(new com.baidu.platform.comapi.map.c0.a.C0122a(bVar2.b.b, bVar2.c.b), this.i.b).a);
        double d = this.k;
        if (d == 0.0d || d * this.g.b >= 0.0d) {
            if (this.j) {
                mapStatus.rotation = (int) ((((double) this.c) + this.f.a) % 360.0d);
            } else {
                double d2 = this.g.b;
                boolean z = false;
                boolean z2 = (d2 < 1.0d && dAbs > 60.0d) || (d2 > 1.0d && Math.abs(dAbs - 180.0d) > 60.0d);
                double d3 = this.g.b;
                if ((d3 > 1.0d && dAbs2 > 60.0d) || (d3 < 1.0d && Math.abs(dAbs2 - 180.0d) > 60.0d)) {
                    z = true;
                }
                if (z2 || z) {
                    if (Math.abs(this.f.a) > (MapController.isCompass ? 30 : 10)) {
                        this.j = true;
                        this.a.getGestureMonitor().c();
                        this.c = (int) (((double) this.c) - this.f.a);
                        if (MapController.isCompass) {
                            this.l = true;
                            com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.b0.a());
                        }
                    }
                }
            }
            this.k = this.g.b;
        }
    }

    private void c(MapStatus mapStatus) {
        float fLog = this.d + ((float) (Math.log(this.f.b) / Math.log(2.0d)));
        mapStatus.level = fLog;
        if (fLog < 4.0f) {
            fLog = 4.0f;
        }
        mapStatus.level = fLog;
        if (fLog > 22.0f) {
            fLog = 22.0f;
        }
        mapStatus.level = fLog;
    }

    @Override // com.baidu.platform.comapi.map.c0.f.a
    public void a(com.baidu.platform.comapi.map.c0.e.b bVar) {
        MapViewInterface mapView = this.a.getMapView();
        if (mapView == null) {
            return;
        }
        MapStatus mapStatus = this.a.getMapStatus();
        com.baidu.platform.comapi.map.c0.a.b bVarA = bVar.a.a();
        this.b = mapView.getProjection().fromPixels((int) bVarA.a, (int) bVarA.b);
        this.d = this.a.getZoomLevel();
        this.c = mapStatus.rotation;
        this.k = 0.0d;
    }

    @Override // com.baidu.platform.comapi.map.c0.f.a
    public void a(com.baidu.platform.comapi.map.c0.e.b bVar, MotionEvent motionEvent) {
        this.i = bVar;
        this.f = new com.baidu.platform.comapi.map.c0.a.c(bVar.a, bVar.c);
        this.g = new com.baidu.platform.comapi.map.c0.a.c(bVar.b, bVar.c);
        List<v> listeners = this.a.getListeners();
        if (listeners != null) {
            s mapStatusInner = this.a.getMapStatusInner();
            float x = motionEvent.getX(1) - motionEvent.getX(0);
            float y = motionEvent.getY(1) - motionEvent.getY(0);
            Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
            Point point2 = new Point((int) (motionEvent.getRawX() + x), (int) (motionEvent.getRawY() + y));
            for (int i = 0; i < listeners.size(); i++) {
                v vVar = listeners.get(i);
                if (vVar != null && vVar.d(point, point2, mapStatusInner)) {
                    return;
                }
            }
        }
        MapStatus mapStatus = this.a.getMapStatus();
        if (this.a.isEnableZoom()) {
            c(mapStatus);
        }
        if (this.a.is3DGestureEnable() && this.a.getMapControlMode() != MapController.MapControlMode.STREET) {
            b(mapStatus);
        }
        if (mapStatus.overlooking == 0.0d && this.a.isCanTouchMove()) {
            a(mapStatus);
        }
        this.a.setMapStatus(mapStatus);
        if (this.a.isNaviMode() && this.a.getNaviMapViewListener() != null) {
            this.a.getNaviMapViewListener().onAction(520, null);
        }
        this.a.mapStatusChangeStart();
        if (this.e.size() >= 10) {
            this.e.poll();
        }
        this.e.offer(this.g);
        com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.b0.d());
        this.m = System.currentTimeMillis();
    }

    private void a(MapStatus mapStatus) {
        MapViewInterface mapView;
        com.baidu.platform.comapi.map.c0.a.b bVarA;
        com.baidu.platform.comapi.basestruct.Point pixels;
        com.baidu.platform.comapi.map.c0.a.b bVarA2;
        com.baidu.platform.comapi.basestruct.Point pixels2;
        if (this.b != null) {
            if (Math.abs(this.g.c.a) > 0.0d || Math.abs(this.g.c.b) > 0.0d) {
                com.baidu.platform.comapi.map.c0.a.b bVarA3 = this.i.a.a();
                com.baidu.platform.comapi.map.c0.a.b bVarA4 = this.i.c.a();
                double d = bVarA4.a - bVarA3.a;
                double d2 = bVarA4.b - bVarA3.b;
                double dSqrt = Math.sqrt((d * d) + (d2 * d2));
                if ((!MapController.isCompass || dSqrt >= 100.0d) && (mapView = this.a.getMapView()) != null) {
                    if (!MapController.isCompass && !this.l) {
                        MapController mapController = this.a;
                        if (mapController != null && mapController.getPointGesturesCenter() != null) {
                            Point pointGesturesCenter = this.a.getPointGesturesCenter();
                            if (pointGesturesCenter == null) {
                                return;
                            }
                            this.b = mapView.getProjection().fromPixels(pointGesturesCenter.x, pointGesturesCenter.y);
                            bVarA2 = new com.baidu.platform.comapi.map.c0.a.b(pointGesturesCenter.x, pointGesturesCenter.y);
                        } else {
                            MapController mapController2 = this.a;
                            if (mapController2 != null && mapController2.getLatLngGesturesCenter() != null) {
                                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.a.getLatLngGesturesCenter());
                                if (geoPointLl2mc == null || (pixels2 = this.a.getMapView().getProjection().toPixels(geoPointLl2mc, null)) == null) {
                                    return;
                                }
                                Point point = new Point(pixels2.getIntX(), pixels2.getIntY());
                                this.b = geoPointLl2mc;
                                bVarA2 = new com.baidu.platform.comapi.map.c0.a.b(point.x, point.y);
                            } else {
                                MapController mapController3 = this.a;
                                if (mapController3 == null) {
                                    return;
                                }
                                if (!mapController3.isEnableZoom() && !this.a.is3DGestureEnable()) {
                                    return;
                                } else {
                                    bVarA2 = this.i.c.a();
                                }
                            }
                        }
                        if (bVarA2 == null) {
                            return;
                        }
                        mapStatus.centerPtX = this.b.getLongitude();
                        mapStatus.centerPtY = this.b.getLatitude();
                        mapStatus.xOffset = (float) (bVarA2.a - ((double) ((mapStatus.winRound.left + (this.a.getScreenWidth() / 2)) + mapStatus.xScreenOffset)));
                        mapStatus.yOffset = ((float) (bVarA2.b - ((double) ((mapStatus.winRound.top + (this.a.getScreenHeight() / 2)) + mapStatus.yScreenOffset)))) * (-1.0f);
                        return;
                    }
                    this.l = false;
                    com.baidu.platform.comapi.util.a.a().a(new com.baidu.platform.comapi.map.b0.a());
                    MapController mapController4 = this.a;
                    if (mapController4 != null && mapController4.getPointGesturesCenter() != null) {
                        Point pointGesturesCenter2 = this.a.getPointGesturesCenter();
                        if (pointGesturesCenter2 == null) {
                            return;
                        } else {
                            bVarA = new com.baidu.platform.comapi.map.c0.a.b(pointGesturesCenter2.x, pointGesturesCenter2.y);
                        }
                    } else {
                        MapController mapController5 = this.a;
                        if (mapController5 != null && mapController5.getLatLngGesturesCenter() != null) {
                            GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.a.getLatLngGesturesCenter());
                            if (geoPointLl2mc2 == null || (pixels = this.a.getMapView().getProjection().toPixels(geoPointLl2mc2, null)) == null) {
                                return;
                            }
                            Point point2 = new Point(pixels.getIntX(), pixels.getIntY());
                            this.b = geoPointLl2mc2;
                            bVarA = new com.baidu.platform.comapi.map.c0.a.b(point2.x, point2.y);
                        } else {
                            bVarA = this.i.c.a();
                        }
                    }
                    if (bVarA == null) {
                        return;
                    }
                    this.b = mapView.getProjection().fromPixels((int) bVarA.a, (int) bVarA.b);
                }
            }
        }
    }

    @Override // com.baidu.platform.comapi.map.c0.f.a
    public void a(com.baidu.platform.comapi.map.c0.e.b bVar, Pair<com.baidu.platform.comapi.map.c0.a.d, com.baidu.platform.comapi.map.c0.a.d> pair) {
        double d;
        double latitude;
        MapViewInterface mapView = this.a.getMapView();
        if (mapView == null) {
            return;
        }
        MapStatus mapStatus = this.a.getMapStatus();
        int x = (int) bVar.d.getX();
        int y = (int) bVar.d.getY();
        if (x < 0) {
            x = 0;
        }
        if (y < 0) {
            y = 0;
        }
        GeoPoint geoPointFromPixels = mapView.getProjection().fromPixels((int) ((this.a.getScreenWidth() / 2) + mapStatus.winRound.left + mapStatus.xScreenOffset), (int) ((this.a.getScreenHeight() / 2) + mapStatus.winRound.top + mapStatus.yScreenOffset));
        if (geoPointFromPixels != null) {
            double longitude = geoPointFromPixels.getLongitude();
            latitude = geoPointFromPixels.getLatitude();
            d = longitude;
        } else {
            d = 0.0d;
            latitude = 0.0d;
        }
        this.a.MapMsgProc(5, 1, (y << 16) | x, 0, 0, d, latitude, 0.0d, 0.0d);
        this.a.getGestureMonitor().c(this.a.getZoomLevel());
        if (System.currentTimeMillis() - this.m <= 100) {
            MapController mapController = this.a;
            if (mapController.mIsInertialAnimation && mapController.isEnableZoom()) {
                a(this.a.getMapStatus(), bVar, pair);
            }
        }
    }

    private int a() {
        if (!this.j) {
            return 0;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(this.e);
        if (linkedList.size() < 2) {
            return 0;
        }
        int i = (int) (((com.baidu.platform.comapi.map.c0.a.c) linkedList.get(linkedList.size() - 2)).a * 8.0d);
        if (i >= 180) {
            return 179;
        }
        if (i <= -180) {
            return -179;
        }
        return i;
    }

    private void a(MapStatus mapStatus, int i) {
        if (i != 0) {
            mapStatus.rotation = (mapStatus.rotation + i) % 360;
            this.a.setMapStatusWithAnimation(mapStatus, UIMsg.MSG_MAP_PANO_DATA);
        }
    }

    public void a(MapStatus mapStatus, com.baidu.platform.comapi.map.c0.e.b bVar, Pair<com.baidu.platform.comapi.map.c0.a.d, com.baidu.platform.comapi.map.c0.a.d> pair) {
        double d;
        if (pair != null) {
            int iA = a();
            com.baidu.platform.comapi.map.c0.a.d dVar = (com.baidu.platform.comapi.map.c0.a.d) pair.first;
            double d2 = dVar.a;
            com.baidu.platform.comapi.map.c0.a.d dVar2 = (com.baidu.platform.comapi.map.c0.a.d) pair.second;
            double d3 = dVar2.a;
            if (d2 * d3 > 0.0d) {
                d = 0.0d;
                if (dVar.b * dVar2.b > 0.0d) {
                    a(mapStatus, iA);
                    return;
                }
            } else {
                d = 0.0d;
            }
            if (Math.abs(d2 - d3) >= 1.0d && Math.abs(((com.baidu.platform.comapi.map.c0.a.d) pair.first).b - ((com.baidu.platform.comapi.map.c0.a.d) pair.second).b) >= 1.0d) {
                double dAbs = Math.abs(new com.baidu.platform.comapi.map.c0.a.c(new com.baidu.platform.comapi.map.c0.a.C0122a(bVar.b.a, bVar.c.a), bVar.b).a);
                double dAbs2 = Math.abs(new com.baidu.platform.comapi.map.c0.a.c(new com.baidu.platform.comapi.map.c0.a.C0122a(bVar.b.b, bVar.c.b), bVar.b).a);
                double d4 = this.k;
                if (d4 != d && d4 * this.g.b < d) {
                    a(mapStatus, iA);
                    return;
                }
                com.baidu.platform.comapi.map.c0.a.d dVar3 = (com.baidu.platform.comapi.map.c0.a.d) pair.first;
                double d5 = dVar3.a;
                com.baidu.platform.comapi.map.c0.a.d dVar4 = (com.baidu.platform.comapi.map.c0.a.d) pair.second;
                double d6 = dVar4.a;
                double d10 = (d5 * d5) + (d6 * d6);
                double d11 = dVar3.b;
                double d12 = dVar4.b;
                float fSqrt = ((float) Math.sqrt(d10 + (d11 * d11) + (d12 * d12))) * 2.0f;
                if (fSqrt > (SysOSUtil.getInstance().getDensityDPI() * 100) / 320) {
                    mapStatus.hasAnimation = 1;
                    mapStatus.animationTime = UIMsg.MSG_MAP_PANO_DATA;
                    com.baidu.platform.comapi.map.c0.a.c cVar = null;
                    com.baidu.platform.comapi.map.c0.a.c cVar2 = null;
                    int i = 0;
                    int i2 = 0;
                    for (int i3 = 0; i3 < this.e.size(); i3++) {
                        com.baidu.platform.comapi.map.c0.a.c cVarPoll = this.e.poll();
                        if (cVarPoll != null) {
                            com.baidu.platform.comapi.map.c0.a.c cVar3 = cVar;
                            if (this.e.isEmpty() && Math.abs(cVarPoll.b - 1.0d) < 0.01d) {
                                a(mapStatus, iA);
                                return;
                            } else if (cVarPoll.b > 1.0d) {
                                i++;
                                cVar = cVarPoll;
                            } else {
                                i2++;
                                cVar2 = cVarPoll;
                                cVar = cVar3;
                            }
                        }
                    }
                    com.baidu.platform.comapi.map.c0.a.c cVar4 = i >= i2 ? cVar : cVar2;
                    if (cVar4 != null && Math.abs(cVar4.b - 1.0d) < 0.01d) {
                        a(mapStatus, iA);
                        return;
                    }
                    double d13 = cVar4.b;
                    boolean z = (d13 < 1.0d && dAbs > 60.0d) || (d13 > 1.0d && Math.abs(dAbs - 180.0d) > 60.0d);
                    double d14 = cVar4.b;
                    boolean z2 = (d14 > 1.0d && dAbs2 > 60.0d) || (d14 < 1.0d && Math.abs(dAbs2 - 180.0d) > 60.0d);
                    if (z || z2) {
                        if (Math.abs(this.f.a) > (MapController.isCompass ? 30 : 15)) {
                            a(mapStatus, iA);
                            return;
                        }
                    }
                    this.h = cVar4.b > 1.0d;
                    float densityDPI = fSqrt / (800000 / SysOSUtil.getInstance().getDensityDPI());
                    float f = densityDPI > 2.0f ? 2.0f : densityDPI;
                    if (!this.h) {
                        mapStatus.level -= f;
                    } else {
                        mapStatus.level += f;
                    }
                    float f2 = mapStatus.level;
                    if (f2 < 4.0f) {
                        f2 = 4.0f;
                    }
                    mapStatus.level = f2;
                    if (f2 > 22.0f) {
                        f2 = 22.0f;
                    }
                    mapStatus.level = f2;
                    if (iA != 0) {
                        mapStatus.rotation = (mapStatus.rotation + iA) % 360;
                    }
                    this.a.setMapStatus(mapStatus);
                    this.a.mIsAnimating = true;
                    return;
                }
                return;
            }
            a(mapStatus, iA);
        }
    }
}
