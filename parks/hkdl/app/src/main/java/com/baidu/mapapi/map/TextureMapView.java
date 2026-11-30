package com.baidu.mapapi.map;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapsdkplatform.comapi.map.q;
import com.baidu.mapsdkplatform.comapi.map.s;
import com.baidu.mapsdkplatform.comapi.map.y;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.license.LicenseCode;
import com.baidu.platform.comapi.logstatistics.SDKLogFactory;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comapi.map.v;
import com.baidu.platform.comapi.util.h;
import com.baidu.platform.comapi.util.j;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.util.HashMap;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public final class TextureMapView extends ViewGroup {
    private static final String a = "TextureMapView";
    private static String b;
    private static int c;
    private static int d;
    private static final SparseArray<Integer> e;
    private int A;
    private int B;
    private int C;
    private int D;
    private boolean E;
    private MapTextureView f;
    private BaiduMap g;
    private ImageView h;
    private Bitmap i;
    private y j;
    private Point k;
    private Point l;
    private RelativeLayout m;
    private TextView n;
    private TextView o;
    private ImageView p;
    private Context q;
    private final Object r;
    private boolean s;
    private com.baidu.mapsdkplatform.comapi.c t;
    private float u;
    private int v;
    private boolean w;
    private boolean x;
    private int y;
    private int z;

    class a implements com.baidu.mapsdkplatform.comapi.c {
        a() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.c
        public void a(String str) {
            synchronized (TextureMapView.this.r) {
                try {
                    if (TextureMapView.this.s) {
                        return;
                    }
                    if (str != null) {
                        h.b().a(str, com.baidu.platform.comjni.base.sdkauth.a.ParkingSpace.a() | com.baidu.platform.comjni.base.sdkauth.a.WaterMark.a());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    class b implements com.baidu.mapsdkplatform.comapi.map.c.InterfaceC0102c {
        final /* synthetic */ CustomMapStyleCallBack a;
        final /* synthetic */ MapCustomStyleOptions b;

        b(CustomMapStyleCallBack customMapStyleCallBack, MapCustomStyleOptions mapCustomStyleOptions) {
            this.a = customMapStyleCallBack;
            this.b = mapCustomStyleOptions;
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.c.InterfaceC0102c
        public void onCustomMapStyleLoadFailed(int i, String str, String str2) {
            CustomMapStyleCallBack customMapStyleCallBack = this.a;
            if ((customMapStyleCallBack == null || !customMapStyleCallBack.onCustomMapStyleLoadFailed(i, str, str2)) && !TextureMapView.this.E) {
                TextureMapView.this.a(str2, this.b);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.c.InterfaceC0102c
        public void onCustomMapStyleLoadSuccess(boolean z, String str) {
            CustomMapStyleCallBack customMapStyleCallBack = this.a;
            if ((customMapStyleCallBack == null || !customMapStyleCallBack.onCustomMapStyleLoadSuccess(z, str)) && !TextUtils.isEmpty(str)) {
                TextureMapView.this.a(str, "");
                TextureMapView.this.setMapCustomStyleEnable(true);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.c.InterfaceC0102c
        public void onPreLoadLastCustomMapStyle(String str) {
            CustomMapStyleCallBack customMapStyleCallBack = this.a;
            if (customMapStyleCallBack == null || !customMapStyleCallBack.onPreLoadLastCustomMapStyle(str)) {
                TextureMapView.this.a(str, this.b);
                TextureMapView.this.E = true;
            }
        }
    }

    class c implements v {
        c() {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a() {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void b() {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void c() {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void d() {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void e(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void f(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void g(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void onFirstMapTileLoaded() {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(MotionEvent motionEvent) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void b(s sVar) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void c(s sVar) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void d(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void b(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void c(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean d(Point point, Point point2, s sVar) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(GL10 gl10, s sVar) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public void b(String str) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean c(Point point, Point point2, s sVar) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(boolean z) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean b(Point point, Point point2, s sVar) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(boolean z, int i) {
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean a(Point point, Point point2, s sVar) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean a(Point point, s sVar) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean a(MotionEvent motionEvent, float f, float f2, s sVar) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean a(BmDrawItem bmDrawItem) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.v
        public boolean a(String str) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.v
        public void a(s sVar) {
            if (TextureMapView.this.f == null || TextureMapView.this.f.getController() == null) {
                return;
            }
            float zoomLevel = TextureMapView.this.f.getZoomLevel();
            if (zoomLevel < TextureMapView.this.f.getController().mMinZoomLevel) {
                zoomLevel = TextureMapView.this.f.getController().mMinZoomLevel;
            } else if (zoomLevel > TextureMapView.this.f.getController().mMaxZoomLevel) {
                zoomLevel = TextureMapView.this.f.getController().mMaxZoomLevel;
            }
            if (Math.abs(TextureMapView.this.u - zoomLevel) > 0.0f) {
                TextureMapView.this.updateScaleUI(zoomLevel);
            }
            TextureMapView.this.a();
            TextureMapView.this.requestLayout();
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            float zoomLevel = TextureMapView.this.f.getZoomLevel();
            float fFloor = zoomLevel - 1.0f;
            double d = zoomLevel;
            if (Math.floor(d) != d) {
                fFloor = (float) Math.floor(d);
            }
            float fMax = Math.max(fFloor, TextureMapView.this.f.getController().mMinZoomLevel);
            BaiduMap.mapStatusReason |= 16;
            TextureMapView.this.f.setZoomLevel(fMax);
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            float zoomLevel = TextureMapView.this.f.getZoomLevel();
            float fCeil = 1.0f + zoomLevel;
            double d = zoomLevel;
            if (((int) Math.ceil(d)) != ((int) zoomLevel)) {
                fCeil = (float) Math.ceil(d);
            }
            float fMin = Math.min(fCeil, TextureMapView.this.f.getController().mMaxZoomLevel);
            BaiduMap.mapStatusReason |= 16;
            TextureMapView.this.f.setZoomLevel(fMin);
        }
    }

    class f implements Runnable {
        final /* synthetic */ View a;

        f(View view) {
            this.a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextureMapView.this.removeView(this.a);
        }
    }

    static {
        SparseArray<Integer> sparseArray = new SparseArray<>();
        e = sparseArray;
        sparseArray.append(3, 2000000);
        sparseArray.append(4, 1000000);
        sparseArray.append(5, 500000);
        sparseArray.append(6, 200000);
        sparseArray.append(7, 100000);
        sparseArray.append(8, 50000);
        sparseArray.append(9, 25000);
        sparseArray.append(10, 20000);
        sparseArray.append(11, Integer.valueOf(androidx.media3.exoplayer.trackselection.a.DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS));
        sparseArray.append(12, 5000);
        sparseArray.append(13, 2000);
        sparseArray.append(14, 1000);
        sparseArray.append(15, 500);
        sparseArray.append(16, Integer.valueOf(LicenseCode.CODE_LICENSE_SERVICE_NO_PERMISSION));
        sparseArray.append(17, 100);
        sparseArray.append(18, 50);
        sparseArray.append(19, 20);
        sparseArray.append(20, 10);
        sparseArray.append(21, 5);
        sparseArray.append(22, 2);
    }

    public TextureMapView(Context context) {
        super(context);
        this.r = new Object();
        this.s = false;
        this.t = new a();
        this.v = LogoPosition.logoPostionleftBottom.ordinal();
        this.w = true;
        this.x = true;
        this.E = false;
        a(context, (BaiduMapOptions) null);
    }

    @Deprecated
    public static void setCustomMapStylePath(String str) {
        if (str == null || str.length() == 0) {
            throw new RuntimeException("BDMapSDKException: customMapStylePath String is illegal");
        }
        if (!new File(str).exists()) {
            throw new RuntimeException("BDMapSDKException: please check whether the customMapStylePath file exits");
        }
        b = str;
    }

    @Deprecated
    public static void setIconCustom(int i) {
        d = i;
    }

    @Deprecated
    public static void setLoadCustomMapStyleFileMode(int i) {
        c = i;
    }

    @Deprecated
    public static void setMapCustomEnable(boolean z) {
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof MapViewLayoutParams) {
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            super.addView(view, layoutParams);
        }
    }

    public final LogoPosition getLogoPosition() {
        int i = this.v;
        if (i == 1) {
            return LogoPosition.logoPostionleftTop;
        }
        if (i == 2) {
            return LogoPosition.logoPostionCenterBottom;
        }
        if (i == 3) {
            return LogoPosition.logoPostionCenterTop;
        }
        if (i != 4) {
            return i != 5 ? LogoPosition.logoPostionleftBottom : LogoPosition.logoPostionRightTop;
        }
        return LogoPosition.logoPostionRightBottom;
    }

    public final BaiduMap getMap() {
        BaiduMap baiduMap = this.g;
        baiduMap.h0 = this;
        return baiduMap;
    }

    public final int getMapLevel() {
        return e.get((int) this.f.getBaseMap().y().a).intValue();
    }

    public Point getScaleControlPosition() {
        return this.k;
    }

    public int getScaleControlViewHeight() {
        return this.C;
    }

    public int getScaleControlViewWidth() {
        return this.D;
    }

    public void onCreate(Context context, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (this.k != null) {
            this.k = (Point) bundle.getParcelable("scalePosition");
        }
        if (this.l != null) {
            this.l = (Point) bundle.getParcelable("zoomPosition");
        }
        this.w = bundle.getBoolean("mZoomControlEnabled");
        this.x = bundle.getBoolean("mScaleControlEnabled");
        this.v = bundle.getInt("logoPosition");
        setPadding(bundle.getInt("paddingLeft"), bundle.getInt("paddingTop"), bundle.getInt("paddingRight"), bundle.getInt("paddingBottom"));
    }

    public final void onDestroy() {
        synchronized (this.r) {
            try {
                if (this.q != null) {
                    this.f.onDestroy();
                }
                BaiduMap baiduMap = this.g;
                if (baiduMap != null) {
                    baiduMap.d();
                }
                h.a();
                this.s = true;
                Bitmap bitmap = this.i;
                if (bitmap != null && !bitmap.isRecycled()) {
                    this.i.recycle();
                }
                com.baidu.mapsdkplatform.comapi.a.e().a(this.t);
                this.j.d();
                BMapManager.destroy();
                com.baidu.mapsdkplatform.comapi.map.e.a();
                this.q = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @SuppressLint({"NewApi"})
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float width;
        float height;
        int measuredHeight;
        int measuredWidth;
        int measuredWidth2;
        int childCount = getChildCount();
        a(this.h);
        if (((getWidth() - this.y) - this.z) - this.h.getMeasuredWidth() <= 0 || ((getHeight() - this.A) - this.B) - this.h.getMeasuredHeight() <= 0) {
            this.y = 0;
            this.z = 0;
            this.B = 0;
            this.A = 0;
            width = 1.0f;
            height = 1.0f;
        } else {
            width = ((getWidth() - this.y) - this.z) / getWidth();
            height = ((getHeight() - this.A) - this.B) / getHeight();
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null) {
                MapTextureView mapTextureView = this.f;
                if (childAt == mapTextureView) {
                    mapTextureView.layout(0, 0, getWidth(), getHeight());
                } else {
                    ImageView imageView = this.h;
                    if (childAt == imageView) {
                        float f2 = width * 5.0f;
                        int width2 = (int) (this.y + f2);
                        int i10 = (int) (this.z + f2);
                        float f3 = 5.0f * height;
                        int measuredHeight2 = (int) (this.A + f3);
                        int i11 = (int) (this.B + f3);
                        int i12 = this.v;
                        if (i12 == 1) {
                            measuredHeight = imageView.getMeasuredHeight() + measuredHeight2;
                            measuredWidth = this.h.getMeasuredWidth() + width2;
                        } else if (i12 == 2) {
                            measuredHeight = getHeight() - i11;
                            measuredHeight2 = measuredHeight - this.h.getMeasuredHeight();
                            width2 = (((getWidth() - this.h.getMeasuredWidth()) + this.y) - this.z) / 2;
                            measuredWidth = (((getWidth() + this.h.getMeasuredWidth()) + this.y) - this.z) / 2;
                        } else if (i12 != 3) {
                            if (i12 == 4) {
                                measuredHeight = getHeight() - i11;
                                measuredHeight2 = measuredHeight - this.h.getMeasuredHeight();
                                measuredWidth = getWidth() - i10;
                                measuredWidth2 = this.h.getMeasuredWidth();
                            } else if (i12 != 5) {
                                measuredHeight = getHeight() - i11;
                                measuredWidth = this.h.getMeasuredWidth() + width2;
                                measuredHeight2 = measuredHeight - this.h.getMeasuredHeight();
                            } else {
                                measuredHeight = measuredHeight2 + imageView.getMeasuredHeight();
                                measuredWidth = getWidth() - i10;
                                measuredWidth2 = this.h.getMeasuredWidth();
                            }
                            width2 = measuredWidth - measuredWidth2;
                        } else {
                            measuredHeight = measuredHeight2 + imageView.getMeasuredHeight();
                            width2 = (((getWidth() - this.h.getMeasuredWidth()) + this.y) - this.z) / 2;
                            measuredWidth = (((getWidth() + this.h.getMeasuredWidth()) + this.y) - this.z) / 2;
                        }
                        this.h.layout(width2, measuredHeight2, measuredWidth, measuredHeight);
                    } else {
                        y yVar = this.j;
                        if (childAt != yVar) {
                            RelativeLayout relativeLayout = this.m;
                            if (childAt == relativeLayout) {
                                a(relativeLayout);
                                Point point = this.k;
                                if (point == null) {
                                    int i13 = (int) (this.B + (height * 5.0f) + 56.0f);
                                    this.D = this.m.getMeasuredWidth();
                                    this.C = this.m.getMeasuredHeight();
                                    int i14 = (int) (this.y + (5.0f * width));
                                    int height2 = (getHeight() - i13) - this.h.getMeasuredHeight();
                                    this.m.layout(i14, height2, this.D + i14, this.C + height2);
                                } else {
                                    RelativeLayout relativeLayout2 = this.m;
                                    int i15 = point.x;
                                    relativeLayout2.layout(i15, point.y, relativeLayout2.getMeasuredWidth() + i15, this.k.y + this.m.getMeasuredHeight());
                                }
                            } else {
                                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                                if (layoutParams instanceof MapViewLayoutParams) {
                                    MapViewLayoutParams mapViewLayoutParams = (MapViewLayoutParams) layoutParams;
                                    Point pointA = mapViewLayoutParams.c == MapViewLayoutParams.ELayoutMode.absoluteMode ? mapViewLayoutParams.b : this.f.getBaseMap() != null ? this.f.getBaseMap().a(CoordUtil.ll2mc(mapViewLayoutParams.a)) : new Point();
                                    a(childAt);
                                    int measuredWidth3 = childAt.getMeasuredWidth();
                                    int measuredHeight3 = childAt.getMeasuredHeight();
                                    float f4 = mapViewLayoutParams.d;
                                    float f5 = mapViewLayoutParams.e;
                                    int i16 = ((int) (pointA.x - (f4 * measuredWidth3))) + mapViewLayoutParams.g;
                                    int i17 = ((int) (pointA.y - (f5 * measuredHeight3))) + mapViewLayoutParams.f;
                                    childAt.layout(i16, i17, measuredWidth3 + i16, measuredHeight3 + i17);
                                }
                            }
                        } else if (yVar.c()) {
                            a(this.j);
                            Point point2 = this.l;
                            if (point2 == null) {
                                int height3 = (int) (((getHeight() - 15) * height) + this.A);
                                int width3 = (int) (((getWidth() - 15) * width) + this.y);
                                int measuredWidth4 = width3 - this.j.getMeasuredWidth();
                                int measuredHeight4 = height3 - this.j.getMeasuredHeight();
                                if (this.v == 4) {
                                    height3 -= this.h.getMeasuredHeight();
                                    measuredHeight4 -= this.h.getMeasuredHeight();
                                }
                                this.j.layout(measuredWidth4, measuredHeight4, width3, height3);
                            } else {
                                y yVar2 = this.j;
                                int i18 = point2.x;
                                yVar2.layout(i18, point2.y, yVar2.getMeasuredWidth() + i18, this.l.y + this.j.getMeasuredHeight());
                            }
                        }
                    }
                }
            }
        }
    }

    public final void onPause() {
        this.f.onPause();
    }

    public final void onResume() {
        this.f.onResume();
    }

    public void onSaveInstanceState(Bundle bundle) {
        BaiduMap baiduMap;
        if (bundle == null || (baiduMap = this.g) == null) {
            return;
        }
        bundle.putParcelable("mapstatus", baiduMap.getMapStatus());
        Point point = this.k;
        if (point != null) {
            bundle.putParcelable("scalePosition", point);
        }
        Point point2 = this.l;
        if (point2 != null) {
            bundle.putParcelable("zoomPosition", point2);
        }
        bundle.putBoolean("mZoomControlEnabled", this.w);
        bundle.putBoolean("mScaleControlEnabled", this.x);
        bundle.putInt("logoPosition", this.v);
        bundle.putInt("paddingLeft", this.y);
        bundle.putInt("paddingTop", this.A);
        bundle.putInt("paddingRight", this.z);
        bundle.putInt("paddingBottom", this.B);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (view == this.h) {
            return;
        }
        if (c()) {
            super.removeView(view);
        } else {
            j.a(new f(view), 0L);
        }
    }

    public void setCustomStyleFilePathAndMode(String str, int i) {
    }

    public final void setLogoPosition(LogoPosition logoPosition) {
        if (logoPosition == null) {
            this.v = LogoPosition.logoPostionleftBottom.ordinal();
        } else {
            this.v = logoPosition.ordinal();
        }
        requestLayout();
    }

    public void setMapCustomStyle(MapCustomStyleOptions mapCustomStyleOptions, CustomMapStyleCallBack customMapStyleCallBack) {
        if (mapCustomStyleOptions == null) {
            return;
        }
        String customMapStyleId = mapCustomStyleOptions.getCustomMapStyleId();
        if (customMapStyleId != null && !customMapStyleId.isEmpty()) {
            com.baidu.mapsdkplatform.comapi.map.c.a().a(this.q, customMapStyleId, new b(customMapStyleCallBack, mapCustomStyleOptions));
            return;
        }
        String localCustomStyleFilePath = mapCustomStyleOptions.getLocalCustomStyleFilePath();
        if (localCustomStyleFilePath == null || localCustomStyleFilePath.isEmpty()) {
            return;
        }
        a(localCustomStyleFilePath, "");
    }

    public void setMapCustomStyleEnable(boolean z) {
        MapTextureView mapTextureView = this.f;
        if (mapTextureView == null || mapTextureView.getBaseMap() == null) {
            return;
        }
        this.f.getBaseMap().r(z);
    }

    public void setMapCustomStylePath(String str) {
        a(str, "");
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        this.y = i;
        this.A = i2;
        this.z = i3;
        this.B = i4;
    }

    public void setScaleControlPosition(Point point) {
        int i;
        if (point != null && (i = point.x) >= 0 && point.y >= 0 && i <= getWidth() && point.y <= getHeight()) {
            this.k = point;
            requestLayout();
        }
    }

    public void setZoomControlsPosition(Point point) {
        int i;
        if (point != null && (i = point.x) >= 0 && point.y >= 0 && i <= getWidth() && point.y <= getHeight()) {
            this.l = point;
            requestLayout();
        }
    }

    public void showScaleControl(boolean z) {
        this.m.setVisibility(z ? 0 : 8);
        this.x = z;
    }

    public void showZoomControls(boolean z) {
        if (this.j.c()) {
            this.j.setVisibility(z ? 0 : 8);
            this.w = z;
        }
    }

    public void updateScaleUI(float f2) {
        String str;
        MapTextureView mapTextureView = this.f;
        if (mapTextureView == null || mapTextureView.getController() == null) {
            return;
        }
        Integer num = e.get(Math.round(f2));
        int iIntValue = num.intValue();
        int zoomUnitsInMeter = (int) (((double) iIntValue) / this.f.getController().getZoomUnitsInMeter());
        ImageView imageView = this.p;
        if (imageView != null) {
            int i = zoomUnitsInMeter / 2;
            imageView.setPadding(i, 0, i, 0);
        }
        if (iIntValue >= 1000) {
            str = this.g.getMapLanguage() == MapLanguage.ENGLISH ? String.format(" %dkm ", Integer.valueOf(iIntValue / 1000)) : String.format(" %d公里 ", Integer.valueOf(iIntValue / 1000));
        } else {
            str = this.g.getMapLanguage() == MapLanguage.ENGLISH ? String.format(" %dm ", num) : String.format(" %d米 ", num);
        }
        TextView textView = this.n;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.o;
        if (textView2 != null) {
            textView2.setText(str);
        }
        this.u = f2;
    }

    private boolean b() {
        try {
            Class.forName("com.baidu.bmfmap.map.FlutterTextureMapView");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private void c(Context context) {
        y yVar = new y(context);
        this.j = yVar;
        if (yVar.c()) {
            this.j.setOnZoomOutClickListener(new d());
            this.j.setOnZoomInClickListener(new e());
            addView(this.j);
        }
    }

    private void d() {
        HashMap map = new HashMap();
        if (b()) {
            map.put("T", "1");
        } else {
            map.put("T", "0");
        }
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "M", "0.1", map);
    }

    private void b(Context context) {
        this.m = new RelativeLayout(context);
        this.m.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.n = new TextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        this.n.setTextColor(Color.parseColor("#FFFFFF"));
        this.n.setTextSize(2, 11.0f);
        TextView textView = this.n;
        textView.setTypeface(textView.getTypeface(), 1);
        this.n.setLayoutParams(layoutParams);
        this.n.setId(Integer.MAX_VALUE);
        this.m.addView(this.n);
        this.o = new TextView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.width = -2;
        layoutParams2.height = -2;
        layoutParams2.addRule(14);
        this.o.setTextColor(Color.parseColor("#000000"));
        this.o.setTextSize(2, 11.0f);
        this.o.setLayoutParams(layoutParams2);
        this.m.addView(this.o);
        this.p = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.width = -2;
        layoutParams3.height = -2;
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, this.n.getId());
        this.p.setLayoutParams(layoutParams3);
        Bitmap bitmapA = com.baidu.mapsdkplatform.comapi.commonutils.a.a("icon_scale.9.png", context);
        byte[] ninePatchChunk = bitmapA.getNinePatchChunk();
        NinePatch.isNinePatchChunk(ninePatchChunk);
        this.p.setBackgroundDrawable(new NinePatchDrawable(bitmapA, ninePatchChunk, new Rect(), null));
        this.m.addView(this.p);
        addView(this.m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, MapCustomStyleOptions mapCustomStyleOptions) {
        if (!TextUtils.isEmpty(str)) {
            a(str, "");
            setMapCustomStyleEnable(true);
            return;
        }
        String localCustomStyleFilePath = mapCustomStyleOptions.getLocalCustomStyleFilePath();
        if (TextUtils.isEmpty(localCustomStyleFilePath)) {
            return;
        }
        a(localCustomStyleFilePath, "");
        setMapCustomStyleEnable(true);
    }

    private boolean c() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public TextureMapView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.r = new Object();
        this.s = false;
        this.t = new a();
        this.v = LogoPosition.logoPostionleftBottom.ordinal();
        this.w = true;
        this.x = true;
        this.E = false;
        a(context, (BaiduMapOptions) null);
    }

    private void a(Context context, BaiduMapOptions baiduMapOptions) {
        Point point;
        Point point2;
        LogoPosition logoPosition;
        setBackgroundColor(-1);
        this.q = context;
        com.baidu.mapsdkplatform.comapi.map.e.c();
        BMapManager.init();
        if (SysOSUtil.getAuthToken() != null) {
            synchronized (this.r) {
                h.b().a(SysOSUtil.getAuthToken(), com.baidu.platform.comjni.base.sdkauth.a.ParkingSpace.a());
                this.s = false;
            }
        } else {
            com.baidu.mapsdkplatform.comapi.a.e().b(this.t);
            PermissionCheck.permissionCheck();
        }
        a(context, baiduMapOptions, b, d);
        a(context);
        c(context);
        if (baiduMapOptions != null && !baiduMapOptions.h) {
            this.j.setVisibility(4);
        }
        b(context);
        if (baiduMapOptions != null && !baiduMapOptions.i) {
            this.m.setVisibility(4);
        }
        if (baiduMapOptions != null && (logoPosition = baiduMapOptions.j) != null) {
            this.v = logoPosition.ordinal();
        }
        if (baiduMapOptions != null && (point2 = baiduMapOptions.l) != null) {
            this.l = point2;
        }
        if (baiduMapOptions != null && (point = baiduMapOptions.k) != null) {
            this.k = point;
        }
        d();
    }

    public TextureMapView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.r = new Object();
        this.s = false;
        this.t = new a();
        this.v = LogoPosition.logoPostionleftBottom.ordinal();
        this.w = true;
        this.x = true;
        this.E = false;
        a(context, (BaiduMapOptions) null);
    }

    public TextureMapView(Context context, BaiduMapOptions baiduMapOptions) {
        super(context);
        this.r = new Object();
        this.s = false;
        this.t = new a();
        this.v = LogoPosition.logoPostionleftBottom.ordinal();
        this.w = true;
        this.x = true;
        this.E = false;
        a(context, baiduMapOptions);
    }

    private void a(Context context, BaiduMapOptions baiduMapOptions, String str, int i) {
        MapTextureView mapTextureView = new MapTextureView(context);
        this.f = mapTextureView;
        addView(mapTextureView);
        if (baiduMapOptions != null) {
            this.g = new BaiduMap(context, this.f, baiduMapOptions.a());
        } else {
            this.g = new BaiduMap(context, this.f, (q) null);
        }
        this.f.getBaseMap().a(new c());
    }

    private void a(Context context) {
        int densityDpi = SysOSUtil.getDensityDpi();
        Bitmap bitmapA = com.baidu.mapsdkplatform.comapi.commonutils.a.a(densityDpi < 180 ? "logo_l.png" : "logo_h.png", context);
        if (densityDpi > 480) {
            Matrix matrix = new Matrix();
            matrix.postScale(2.0f, 2.0f);
            this.i = Bitmap.createBitmap(bitmapA, 0, 0, bitmapA.getWidth(), bitmapA.getHeight(), matrix, true);
        } else if (densityDpi > 320 && densityDpi <= 480) {
            Matrix matrix2 = new Matrix();
            matrix2.postScale(1.5f, 1.5f);
            this.i = Bitmap.createBitmap(bitmapA, 0, 0, bitmapA.getWidth(), bitmapA.getHeight(), matrix2, true);
        } else {
            this.i = bitmapA;
        }
        if (this.i != null) {
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setImageBitmap(this.i);
            addView(this.h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        y yVar = this.j;
        if (yVar == null || !yVar.c()) {
            return;
        }
        float f2 = this.f.getBaseMap().y().a;
        this.j.setIsZoomOutEnabled(f2 > this.f.getBaseMap().e);
        this.j.setIsZoomInEnabled(f2 < this.f.getBaseMap().d);
    }

    private void a(View view) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        }
        int i = layoutParams.width;
        if (i > 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        int i2 = layoutParams.height;
        if (i2 > 0) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
        } else {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        MapTextureView mapTextureView = this.f;
        if (mapTextureView == null || mapTextureView.getBaseMap() == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            LogInstrumentation.e(a, "customStyleFilePath is empty or null, please check!");
            return;
        }
        if (!str.endsWith(".sty")) {
            LogInstrumentation.e(a, "customStyleFile format is incorrect , please check!");
        } else if (!new File(str).exists()) {
            LogInstrumentation.e(a, "customStyleFile does not exist , please check!");
        } else {
            this.f.getBaseMap().a(str, str2);
        }
    }
}
