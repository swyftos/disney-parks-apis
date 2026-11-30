package vt;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import au.x;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.InfoWindow;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.disney.wdpro.baidu.clusterutil.clustering.Cluster;
import com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem;
import com.disney.wdpro.baidu.clusterutil.clustering.ClusterManager;
import com.disney.wdpro.facilityui.maps.pins.baidu.BaiduFinderClusterItem;
import com.disney.wdpro.facilityui.maps.r;
import com.google.common.collect.b2;
import com.google.common.collect.k0;
import com.google.common.collect.v0;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import ls.l2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class e extends ClusterManager<BaiduFinderClusterItem> {
    private final qm.j analytics;
    private final BaiduMap baiduMap;
    private final Context context;
    private k0<LatLng, x> facilities;
    private wt.a.InterfaceC0143a infoWindowAdapter;
    private wt.a.b infoWindowClickListener;
    private String infoWindowFacilityId;
    private boolean infoWindowShown;
    private final r mapConfiguration;
    private ut.e onFinderClusterItemSelectedListener;
    private LatLngBounds previousBounds;
    private ws.g schedulesEvent;
    private ws.i waitTimesEvent;

    private final class a implements ut.d {
        private final BaiduFinderClusterItem marker;

        /* JADX INFO: renamed from: vt.e$a$a, reason: collision with other inner class name */
        class C0141a extends b {
            C0141a(View view, long j) {
                super(view, j);
            }

            @Override // vt.e.b
            public void a() {
                if (e.this.infoWindowClickListener != null) {
                    e.this.infoWindowClickListener.R0(a.this);
                }
            }
        }

        @Override // ut.d
        public void a() {
            e.this.infoWindowShown = false;
            e.this.infoWindowFacilityId = "";
            e.this.baiduMap.hideInfoWindow();
        }

        @Override // ut.d
        public boolean b() {
            return e.this.infoWindowShown;
        }

        @Override // ut.d
        public void c() {
            a();
            e.this.infoWindowShown = true;
            View infoWindow = e.this.infoWindowAdapter.getInfoWindow(this);
            if (infoWindow != null) {
                e.this.baiduMap.showInfoWindow(new InfoWindow(infoWindow, this.marker.getPosition(), 0));
                e.this.infoWindowFacilityId = this.marker.X().getId();
                infoWindow.setOnClickListener(new C0141a(infoWindow, 1000L));
            }
            e.this.baiduMap.animateMapStatus(MapStatusUpdateFactory.newLatLngZoom(this.marker.getPosition(), e.this.baiduMap.getMapStatus().zoom));
        }

        private a(BaiduFinderClusterItem baiduFinderClusterItem) {
            this.marker = baiduFinderClusterItem;
        }
    }

    private abstract class b implements View.OnClickListener {
        private final com.disney.wdpro.support.views.m debounceClick;
        private final WeakReference<View> debounceView;

        public b(View view, long j) {
            this.debounceView = new WeakReference<>(view);
            this.debounceClick = new com.disney.wdpro.support.views.m(j);
        }

        public abstract void a();

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.debounceClick.a(this.debounceView.get())) {
                a();
            }
        }
    }

    public e(Context context, BaiduMap baiduMap, qm.j jVar, r rVar) {
        super(context, baiduMap);
        this.analytics = jVar;
        this.mapConfiguration = rVar;
        this.baiduMap = baiduMap;
        this.context = context;
        setOnClusterItemClickListener(new ClusterManager.OnClusterItemClickListener() { // from class: vt.b
            @Override // com.disney.wdpro.baidu.clusterutil.clustering.ClusterManager.OnClusterItemClickListener
            public final boolean onClusterItemClick(ClusterItem clusterItem) {
                return this.a.r((BaiduFinderClusterItem) clusterItem);
            }
        });
        setOnClusterClickListener(new ClusterManager.OnClusterClickListener() { // from class: vt.c
            @Override // com.disney.wdpro.baidu.clusterutil.clustering.ClusterManager.OnClusterClickListener
            public final boolean onClusterClick(Cluster cluster) {
                return this.a.q(cluster);
            }
        });
        setAlgorithm(new vt.a(rVar));
    }

    private Bitmap l(Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    private Bitmap m(View view) {
        if (view == null) {
            return null;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        view.buildDrawingCache();
        Bitmap drawingCache = view.getDrawingCache();
        Bitmap bitmapL = l(drawingCache);
        drawingCache.recycle();
        view.destroyDrawingCache();
        return bitmapL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean q(Cluster<BaiduFinderClusterItem> cluster) {
        float maxZoom = this.baiduMap.getMapStatus().zoom + 2.0f;
        if (maxZoom > this.mapConfiguration.getMaxZoom()) {
            maxZoom = this.mapConfiguration.getMaxZoom();
        }
        this.analytics.e("ExpandPinCluster", ps.e.a(), v0.k("zoom.level", String.valueOf(maxZoom)), v0.k("view.type", "Map"), v0.k("entity.type", ((BaiduFinderClusterItem) cluster.getItems().iterator().next()).X().F1().analyticsName()));
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        Iterator it = cluster.getItems().iterator();
        while (it.hasNext()) {
            builder.include(((BaiduFinderClusterItem) it.next()).getPosition());
        }
        if (this.mapConfiguration.getMaxZoom() - this.baiduMap.getMapStatus().zoom <= 1.0f) {
            this.baiduMap.animateMapStatus(MapStatusUpdateFactory.newLatLngZoom(builder.build().getCenter(), this.mapConfiguration.getMaxZoom()));
            t();
        } else {
            this.baiduMap.animateMapStatus(MapStatusUpdateFactory.newLatLngZoom(builder.build().getCenter(), maxZoom));
            cluster();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r(BaiduFinderClusterItem baiduFinderClusterItem) {
        if (this.onFinderClusterItemSelectedListener != null) {
            if (baiduFinderClusterItem.a()) {
                this.baiduMap.hideInfoWindow();
                this.analytics.e("ExpandPinStack", ps.e.a(), v0.k("entity.type", baiduFinderClusterItem.X().F1().analyticsName()), v0.k("view.type", "Map"));
            } else {
                this.analytics.e("ExpandPin", ps.e.a(), v0.k("entity.type", baiduFinderClusterItem.X().F1().analyticsName()), v0.k("page.detailname", baiduFinderClusterItem.X().getName()), v0.k("onesourceid", baiduFinderClusterItem.X().getId().split(";")[0]), v0.k("view.type", "Map"));
            }
            this.onFinderClusterItemSelectedListener.X0(baiduFinderClusterItem);
            new a(baiduFinderClusterItem).c();
        }
        return false;
    }

    private void t() {
        new Handler().postDelayed(new Runnable() { // from class: vt.d
            @Override // java.lang.Runnable
            public final void run() {
                this.a.cluster();
            }
        }, 700L);
    }

    public void A(BaiduFinderClusterItem baiduFinderClusterItem, String str) {
        if (this.infoWindowShown && !TextUtils.isEmpty(this.infoWindowFacilityId) && this.infoWindowFacilityId.equals(str)) {
            new a(baiduFinderClusterItem).c();
        }
    }

    public synchronized void B() {
        try {
            clearItems();
            if (this.facilities == null) {
                return;
            }
            Bitmap bitmapM = m(((LayoutInflater) this.context.getSystemService("layout_inflater")).inflate(l2.map_item_pin, (ViewGroup) null));
            b2 b2VarH = this.facilities.y().h();
            while (b2VarH.hasNext()) {
                BaiduFinderClusterItem baiduFinderClusterItem = new BaiduFinderClusterItem((List<x>) this.facilities.H((LatLng) b2VarH.next()), bitmapM);
                if (baiduFinderClusterItem.getPosition() != null) {
                    addItem(baiduFinderClusterItem);
                }
            }
            cluster();
        } catch (Throwable th) {
            throw th;
        }
    }

    public ws.i n() {
        return this.waitTimesEvent;
    }

    public void o() {
        if (this.infoWindowShown) {
            this.baiduMap.hideInfoWindow();
            this.infoWindowShown = false;
        }
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.ClusterManager
    public void onMapStatusChangeFinish(MapStatus mapStatus) {
        super.onMapStatusChangeFinish(mapStatus);
        LatLngBounds latLngBounds = mapStatus.bound;
        if (p(latLngBounds)) {
            this.previousBounds = latLngBounds;
            return;
        }
        LatLngBounds latLngBounds2 = this.previousBounds;
        if (latLngBounds2 != null) {
            this.baiduMap.animateMapStatus(MapStatusUpdateFactory.newLatLng(latLngBounds2.getCenter()));
        }
    }

    public boolean p(LatLngBounds latLngBounds) {
        LatLng center = latLngBounds.getCenter();
        return this.mapConfiguration.d().b(new bp.p(center.latitude, center.longitude));
    }

    public void s(LatLng latLng) {
        o();
    }

    public synchronized void u(k0<LatLng, x> k0Var) {
        try {
            this.facilities = k0Var;
            if (k0Var == null || k0Var.isEmpty()) {
                clearItems();
                cluster();
            } else {
                o();
                B();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void v(wt.a.InterfaceC0143a interfaceC0143a) {
        this.infoWindowAdapter = interfaceC0143a;
    }

    public void w(wt.a.b bVar) {
        this.infoWindowClickListener = bVar;
    }

    public void x(ut.e eVar) {
        this.onFinderClusterItemSelectedListener = eVar;
    }

    public void y(ws.g gVar) {
        this.schedulesEvent = gVar;
    }

    public void z(ws.i iVar) {
        this.waitTimesEvent = iVar;
    }
}
