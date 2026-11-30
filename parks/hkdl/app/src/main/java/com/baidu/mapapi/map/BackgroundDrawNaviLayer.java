package com.baidu.mapapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import com.baidu.mapapi.map.entity.BackgroundNaviEntity;
import com.baidu.mapapi.map.entity.BackgroundNaviLocEntity;
import com.baidu.mapapi.map.entity.BackgroundNaviRealTimeInfoEntity;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.map.MapController;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class BackgroundDrawNaviLayer extends AbsBackgroundDrawNaviLayer {
    private Paint a;
    private Paint b;
    private Point c;
    private Path d;
    private Bitmap e;
    private final Object f;
    private Bitmap g;
    private final Object h;
    private Bitmap i;
    private final Object j;
    private volatile a k;
    private volatile a l;
    private volatile a m;
    private volatile double n;
    private volatile boolean o;
    private volatile int p;
    private volatile int q;
    private volatile boolean r;
    private volatile int s;
    private AbsBackgroundDrawNaviLayer.EraseEffect t;

    private class a {
        private final BackgroundNaviRealTimeInfoEntity a;
        private final BackgroundNaviLocEntity b;
        private final double c;
        private final double d;
        private int e = -1;
        private int f = -1;
        private final long g;

        public a(BackgroundNaviRealTimeInfoEntity backgroundNaviRealTimeInfoEntity, BackgroundNaviLocEntity backgroundNaviLocEntity, BackgroundNaviEntity backgroundNaviEntity) {
            ArrayList<LatLng> routeShapePoints;
            this.a = backgroundNaviRealTimeInfoEntity;
            this.b = backgroundNaviLocEntity;
            LatLng latLng = (backgroundNaviEntity == null || (routeShapePoints = backgroundNaviEntity.getRouteShapePoints()) == null || routeShapePoints.isEmpty()) ? null : routeShapePoints.get(0);
            if (latLng != null) {
                this.c = latLng.longitude;
                this.d = latLng.latitude;
            } else {
                this.c = 0.0d;
                this.d = 0.0d;
            }
            this.g = System.currentTimeMillis();
        }

        public void a() {
            if (this.a.isbIsNearOrFarawayStatus()) {
                BackgroundDrawNaviLayer.this.toScreenLocation((int) this.a.getStPosX(), (int) this.a.getStPosY(), BackgroundDrawNaviLayer.this.c);
            } else {
                BackgroundDrawNaviLayer.this.toScreenLocation((int) this.a.getStCurStartPosX(), (int) this.a.getStCurStartPosY(), BackgroundDrawNaviLayer.this.c);
            }
            this.e = BackgroundDrawNaviLayer.this.c.x;
            this.f = BackgroundDrawNaviLayer.this.c.y;
        }

        public boolean a(BackgroundNaviEntity backgroundNaviEntity) {
            ArrayList<LatLng> routeShapePoints;
            if (backgroundNaviEntity != null && (routeShapePoints = backgroundNaviEntity.getRouteShapePoints()) != null && !routeShapePoints.isEmpty()) {
                LatLng latLng = routeShapePoints.get(0);
                if (latLng.latitude == this.d && latLng.longitude == this.c) {
                    return true;
                }
            }
            return false;
        }
    }

    private static class b {
        private final int a;
        private final float b;
        private final float c;

        public b(int i, float f, float f2) {
            this.a = i;
            this.b = f;
            this.c = f2;
        }
    }

    private static class c {
        private final List<Float> a;
        private final a b;

        public c(List<Float> list, a aVar) {
            this.a = list;
            this.b = aVar;
        }
    }

    public BackgroundDrawNaviLayer(Context context) {
        super(context, 1);
        this.f = new Object();
        this.h = new Object();
        this.j = new Object();
        this.o = true;
        this.r = false;
        this.p = Color.parseColor("#50D27D");
        this.s = Color.parseColor("#E7F1F6");
        this.q = 10;
        this.t = AbsBackgroundDrawNaviLayer.EraseEffect.NONE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b(BackgroundDrawMapView.CanvasProxy canvasProxy, c cVar) {
        ArrayList<LatLng> routeShapePoints;
        int size;
        int i;
        BackgroundNaviEntity backgroundNaviEntity = (BackgroundNaviEntity) this.mEntity;
        if (backgroundNaviEntity == null || (routeShapePoints = backgroundNaviEntity.getRouteShapePoints()) == null || routeShapePoints.isEmpty() || (size = routeShapePoints.size()) < 2) {
            return;
        }
        this.a.setStrokeWidth(this.q);
        b bVarA = a(cVar);
        Point point = null;
        if (this.t == AbsBackgroundDrawNaviLayer.EraseEffect.NONE) {
            bVarA = null;
        }
        if (bVarA != null) {
            i = bVarA.a;
            point = new Point(bVarA.b, bVarA.c);
        } else {
            i = 0;
        }
        int iMin = Math.min(i, size);
        if (iMin > 0 && this.t == AbsBackgroundDrawNaviLayer.EraseEffect.ALREADY_PASSED_CHANGE_COLOR) {
            this.d.reset();
            toScreenLocation(routeShapePoints.get(0), this.c);
            Path path = this.d;
            Point point2 = this.c;
            path.moveTo(point2.x, point2.y);
            for (int i2 = 1; i2 < iMin; i2++) {
                toScreenLocation(routeShapePoints.get(i2), this.c);
                Path path2 = this.d;
                Point point3 = this.c;
                path2.lineTo(point3.x, point3.y);
            }
            if (point != null) {
                this.d.lineTo(point.x, point.y);
            }
            this.a.setColor(this.s);
            canvasProxy.drawPath(this.d, this.a);
        }
        int iMax = Math.max(0, iMin - 1);
        this.d.reset();
        if (point != null) {
            this.d.moveTo(point.x, point.y);
            iMax = Math.max(0, this.l.a.getnCurRouteShapeIdx() - 1);
        } else {
            toScreenLocation(routeShapePoints.get(iMax), this.c);
            Path path3 = this.d;
            Point point4 = this.c;
            path3.moveTo(point4.x, point4.y);
        }
        for (int i3 = iMax + 1; i3 < size; i3++) {
            toScreenLocation(routeShapePoints.get(i3), this.c);
            Path path4 = this.d;
            Point point5 = this.c;
            path4.lineTo(point5.x, point5.y);
        }
        this.a.setColor(this.p);
        canvasProxy.drawPath(this.d, this.a);
        if (this.o) {
            synchronized (this.f) {
                try {
                    Bitmap bitmap = this.e;
                    if (bitmap != null && !bitmap.isRecycled()) {
                        toScreenLocation(routeShapePoints.get(0), this.c);
                        canvasProxy.drawBitmap(bitmap, this.c.x - (bitmap.getWidth() / 2.0f), this.c.y - bitmap.getHeight(), this.b);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            synchronized (this.h) {
                try {
                    Bitmap bitmap2 = this.g;
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        toScreenLocation(routeShapePoints.get(size - 1), this.c);
                        canvasProxy.drawBitmap(bitmap2, this.c.x - (bitmap2.getWidth() / 2.0f), this.c.y - bitmap2.getHeight(), this.b);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0083 A[EXC_TOP_SPLITTER, PHI: r1
  0x0083: PHI (r1v7 java.io.InputStream) = (r1v6 java.io.InputStream), (r1v17 java.io.InputStream) binds: [B:19:0x0081, B:15:0x0079] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v9 */
    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer, com.baidu.mapapi.map.BaseBackgroundDrawLayer, com.baidu.mapapi.map.IBackgroundDrawLayer
    public void onCreate() throws Throwable {
        InputStream inputStreamOpen;
        super.onCreate();
        Paint paint = new Paint();
        this.a = paint;
        paint.setColor(this.p);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setStrokeWidth(this.q);
        Paint paint2 = this.a;
        CornerPathEffect cornerPathEffect = new CornerPathEffect(2.5f);
        paint2.setPathEffect(cornerPathEffect);
        this.b = new Paint();
        this.d = new Path();
        this.c = new Point();
        ?? r0 = 0;
        try {
            try {
                if (this.e == null) {
                    inputStreamOpen = this.mContext.getAssets().open("SDK_Default_Icon_Start.png");
                    try {
                        this.e = BitmapFactoryInstrumentation.decodeStream(inputStreamOpen);
                        inputStreamOpen.close();
                    } catch (IOException unused) {
                        this.e = null;
                        this.g = null;
                        if (inputStreamOpen != null) {
                            try {
                                inputStreamOpen.close();
                            } catch (IOException unused2) {
                            }
                        }
                    }
                } else {
                    inputStreamOpen = null;
                }
                if (this.g == null) {
                    inputStreamOpen = this.mContext.getAssets().open("SDK_Default_Icon_End.png");
                    this.g = BitmapFactoryInstrumentation.decodeStream(inputStreamOpen);
                    inputStreamOpen.close();
                }
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
            } catch (Throwable th2) {
                th = th2;
                r0 = cornerPathEffect;
                if (r0 != 0) {
                    try {
                        r0.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (IOException unused4) {
            inputStreamOpen = null;
        } catch (Throwable th3) {
            th = th3;
            if (r0 != 0) {
                r0.close();
            }
            throw th;
        }
        synchronized (this.j) {
            if (this.i == null) {
                try {
                    InputStream inputStreamOpen2 = this.mContext.getAssets().open("SDK_Default_Icon_Passenger.png");
                    try {
                        this.i = BitmapFactoryInstrumentation.decodeStream(inputStreamOpen2);
                        if (inputStreamOpen2 != null) {
                            inputStreamOpen2.close();
                        }
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            if (inputStreamOpen2 != null) {
                                try {
                                    inputStreamOpen2.close();
                                } catch (Throwable th6) {
                                    th4.addSuppressed(th6);
                                }
                            }
                            throw th5;
                        }
                    }
                } catch (IOException unused5) {
                }
            }
        }
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer, com.baidu.mapapi.map.BaseBackgroundDrawLayer, com.baidu.mapapi.map.IBackgroundDrawLayer
    public void onDestroy() {
        super.onDestroy();
        Bitmap bitmap = this.e;
        Bitmap bitmap2 = this.g;
        Bitmap bitmap3 = this.i;
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            bitmap2.recycle();
        }
        if (bitmap3 != null && !bitmap3.isRecycled()) {
            bitmap3.recycle();
        }
        this.e = null;
        this.g = null;
        this.i = null;
    }

    @Override // com.baidu.mapapi.map.IBackgroundDrawLayer
    public void onDraw(BackgroundDrawMapView.CanvasProxy canvasProxy) {
        com.baidu.platform.comapi.map.MapStatus mapStatus;
        com.baidu.platform.comapi.map.MapStatus.WinRound winRound;
        int i;
        float f;
        int iMin;
        MapController mapController = this.mController;
        if (mapController == null || (mapStatus = mapController.getMapStatus()) == null || (winRound = mapStatus.winRound) == null) {
            return;
        }
        int iAbs = Math.abs(winRound.right - winRound.left);
        int iAbs2 = Math.abs(winRound.bottom - winRound.top);
        if (iAbs2 <= 0 || iAbs <= 0 || this.mWidth <= 0 || this.mHeight <= 0) {
            return;
        }
        canvasProxy.save();
        canvasProxy.translate((this.mWidth - iAbs) / 2.0f, (this.mHeight - iAbs2) / 2.0f);
        int i2 = this.mWidth;
        if (i2 != iAbs && (i = this.mHeight) != iAbs2) {
            if (i2 < iAbs || i < iAbs2) {
                if (i2 > iAbs || i > iAbs2) {
                    f = i2 <= iAbs ? i / iAbs2 : i2 / iAbs;
                } else {
                    iMin = Math.min(iAbs / i2, iAbs2 / i);
                }
                canvasProxy.scale(f, f, this.mWidth / 2.0f, this.mHeight / 2.0f);
            } else {
                iMin = Math.min(i2 / iAbs, i / iAbs2);
            }
            f = iMin;
            canvasProxy.scale(f, f, this.mWidth / 2.0f, this.mHeight / 2.0f);
        }
        c cVarA = a();
        b(canvasProxy, cVarA);
        a(canvasProxy, cVarA);
        canvasProxy.restore();
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setEraseColor(int i) {
        this.s = this.mContext.getResources().getColor(i);
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setEraseEffect(AbsBackgroundDrawNaviLayer.EraseEffect eraseEffect) {
        this.t = eraseEffect;
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setIsLocationDirectionFollowPhone(boolean z) {
        this.r = z;
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setIsNeedShowStartAndEndMark(boolean z) {
        this.o = z;
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setNaviEndMark(Bitmap bitmap) {
        synchronized (this.h) {
            try {
                Bitmap bitmap2 = this.g;
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
                this.g = bitmap;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setNaviLocationMark(Bitmap bitmap) {
        synchronized (this.j) {
            try {
                Bitmap bitmap2 = this.i;
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
                this.i = bitmap;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setNaviRouteColor(int i) {
        this.p = this.mContext.getResources().getColor(i);
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setNaviRouteWidth(int i) {
        this.q = Math.min(30, Math.max(1, i));
    }

    @Override // com.baidu.mapapi.map.AbsBackgroundDrawNaviLayer
    public void setNaviStartMark(Bitmap bitmap) {
        synchronized (this.f) {
            try {
                Bitmap bitmap2 = this.e;
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
                this.e = bitmap;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void updateHeading(double d) {
        this.n = d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateNaviRealTimeInfo(BackgroundNaviRealTimeInfoEntity backgroundNaviRealTimeInfoEntity, BackgroundNaviLocEntity backgroundNaviLocEntity) {
        if (backgroundNaviRealTimeInfoEntity == null || backgroundNaviLocEntity == null) {
            return;
        }
        a aVar = this.l;
        if (aVar != null) {
            BackgroundNaviRealTimeInfoEntity backgroundNaviRealTimeInfoEntity2 = aVar.a;
            BackgroundNaviLocEntity backgroundNaviLocEntity2 = aVar.b;
            if (backgroundNaviLocEntity2.getGpsLatitude() == backgroundNaviLocEntity.getGpsLatitude() && backgroundNaviLocEntity2.getGpsLongitude() == backgroundNaviLocEntity.getPostLongitude()) {
                return;
            }
            if (backgroundNaviRealTimeInfoEntity2.getStPosY() == backgroundNaviRealTimeInfoEntity.getStPosY() && backgroundNaviRealTimeInfoEntity2.getStPosX() == backgroundNaviRealTimeInfoEntity.getStPosX()) {
                return;
            }
        }
        this.k = aVar;
        this.l = new a(backgroundNaviRealTimeInfoEntity, backgroundNaviLocEntity, (BackgroundNaviEntity) this.mEntity);
    }

    private void a(BackgroundDrawMapView.CanvasProxy canvasProxy, c cVar) {
        Bitmap bitmap;
        MapController mapController;
        com.baidu.platform.comapi.map.MapStatus mapStatus;
        List list;
        a aVar = this.l;
        if (aVar == null || (bitmap = this.i) == null || bitmap.isRecycled() || (mapController = this.mController) == null || (mapStatus = mapController.getMapStatus()) == null || cVar == null || (list = cVar.a) == null || list.size() != 2) {
            return;
        }
        float fFloatValue = ((Float) list.get(0)).floatValue();
        float fFloatValue2 = ((Float) list.get(1)).floatValue();
        float gpsDirection = !this.r ? aVar.b.getGpsDirection() - mapStatus.rotation : (float) (this.n - ((double) mapStatus.rotation));
        canvasProxy.save();
        canvasProxy.rotate(gpsDirection, fFloatValue, fFloatValue2);
        canvasProxy.drawBitmap(bitmap, fFloatValue - (bitmap.getWidth() / 2.0f), fFloatValue2 - (bitmap.getHeight() / 2.0f), this.b);
        canvasProxy.restore();
    }

    private c a() {
        a aVar = this.l;
        if (aVar == null) {
            return null;
        }
        aVar.a();
        ArrayList arrayList = new ArrayList(2);
        a aVar2 = this.k;
        if (aVar2 == null) {
            arrayList.add(Float.valueOf(aVar.e));
            arrayList.add(Float.valueOf(aVar.f));
            return new c(arrayList, aVar);
        }
        long j = aVar.g - aVar2.g;
        if (j <= 0) {
            arrayList.add(Float.valueOf(aVar.e));
            arrayList.add(Float.valueOf(aVar.f));
            return new c(arrayList, aVar);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - aVar.g;
        if (jCurrentTimeMillis >= j) {
            arrayList.add(Float.valueOf(aVar.e));
            arrayList.add(Float.valueOf(aVar.f));
            return new c(arrayList, aVar);
        }
        aVar2.a();
        float f = j;
        arrayList.add(Float.valueOf(aVar2.e + ((((long) (aVar.e - aVar2.e)) * jCurrentTimeMillis) / f)));
        arrayList.add(Float.valueOf(aVar2.f + ((((long) (aVar.f - aVar2.f)) * jCurrentTimeMillis) / f)));
        return new c(arrayList, aVar2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private b a(c cVar) {
        if (cVar == null) {
            return null;
        }
        List arrayList = cVar.a;
        a aVar = cVar.b;
        if (arrayList == null || aVar == null) {
            return null;
        }
        if ((aVar.a.isbIsNearOrFarawayStatus() || (this.l != null && this.l.a.isbIsNearOrFarawayStatus())) && (aVar = this.m) != null) {
            aVar.a();
            arrayList = new ArrayList(2);
            arrayList.add(Float.valueOf(aVar.e));
            arrayList.add(Float.valueOf(aVar.f));
        }
        if (aVar == null || !aVar.a((BackgroundNaviEntity) this.mEntity)) {
            return null;
        }
        this.m = aVar;
        return new b(aVar.a.getnCurRouteShapeIdx(), ((Float) arrayList.get(0)).floatValue(), ((Float) arrayList.get(1)).floatValue());
    }
}
