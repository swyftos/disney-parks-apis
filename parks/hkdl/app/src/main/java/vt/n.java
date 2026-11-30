package vt;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.InfoWindow;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.disney.wdpro.baidu.clusterutil.clustering.Cluster;
import com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem;
import com.disney.wdpro.baidu.clusterutil.clustering.ClusterManager;
import com.disney.wdpro.facilityui.maps.pins.baidu.GenericBaiduMapClusterItem;
import com.disney.wdpro.facilityui.maps.r;
import com.google.common.base.q;
import com.google.common.collect.b2;
import com.google.common.collect.j0;
import com.google.common.collect.k0;
import com.google.common.collect.v0;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import ls.l2;
import ts.MapPinModel;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class n extends ClusterManager<GenericBaiduMapClusterItem> {
    private final qm.j analytics;
    private final BaiduMap baiduMap;
    private final Context context;
    private k0<LatLng, MapPinModel> facilities;
    private wt.a.InterfaceC0143a infoWindowAdapter;
    private wt.a.b infoWindowClickListener;
    private String infoWindowFacilityId;
    private boolean infoWindowShown;
    private final r mapConfiguration;
    private ms.l<ut.c<MapPinModel>> onFinderClusterItemSelectedListener;
    private LatLngBounds previousBounds;

    private final class a implements ut.d {
        private final GenericBaiduMapClusterItem marker;

        /* JADX INFO: renamed from: vt.n$a$a, reason: collision with other inner class name */
        class C0142a extends b {
            C0142a(View view, long j) {
                super(view, j);
            }

            @Override // vt.n.b
            public void a() {
                if (n.this.infoWindowClickListener != null) {
                    n.this.infoWindowClickListener.R0(a.this);
                }
            }
        }

        @Override // ut.d
        public void a() {
            n.this.infoWindowShown = false;
            n.this.infoWindowFacilityId = "";
            n.this.baiduMap.hideInfoWindow();
        }

        @Override // ut.d
        public boolean b() {
            return n.this.infoWindowShown;
        }

        @Override // ut.d
        public void c() {
            a();
            n.this.infoWindowShown = true;
            View infoWindow = n.this.infoWindowAdapter.getInfoWindow(this);
            if (infoWindow != null) {
                n.this.baiduMap.showInfoWindow(new InfoWindow(infoWindow, this.marker.getPosition(), 0));
                n.this.infoWindowFacilityId = this.marker.getItem().getUniqueId();
                infoWindow.setOnClickListener(new C0142a(infoWindow, 1000L));
            }
            n.this.baiduMap.animateMapStatus(MapStatusUpdateFactory.newLatLngZoom(this.marker.getPosition(), n.this.baiduMap.getMapStatus().zoom));
        }

        private a(GenericBaiduMapClusterItem genericBaiduMapClusterItem) {
            this.marker = genericBaiduMapClusterItem;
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

    public n(Context context, BaiduMap baiduMap, qm.j jVar, r rVar) {
        super(context, baiduMap);
        this.analytics = jVar;
        this.mapConfiguration = rVar;
        this.baiduMap = baiduMap;
        this.context = context;
        setOnClusterItemClickListener(new ClusterManager.OnClusterItemClickListener() { // from class: vt.i
            @Override // com.disney.wdpro.baidu.clusterutil.clustering.ClusterManager.OnClusterItemClickListener
            public final boolean onClusterItemClick(ClusterItem clusterItem) {
                return this.a.s((GenericBaiduMapClusterItem) clusterItem);
            }
        });
        setOnClusterClickListener(new ClusterManager.OnClusterClickListener() { // from class: vt.j
            @Override // com.disney.wdpro.baidu.clusterutil.clustering.ClusterManager.OnClusterClickListener
            public final boolean onClusterClick(Cluster cluster) {
                return this.a.r(cluster);
            }
        });
        setAlgorithm(new vt.a(rVar));
    }

    public static /* synthetic */ boolean e(Map.Entry entry) {
        String str;
        return (entry == null || (str = (String) entry.getKey()) == null || str.equals("entity.type") || str.equals("page.detailname") || str.equals("onesourceid")) ? false : true;
    }

    public static /* synthetic */ boolean f(Map.Entry entry) {
        String str;
        return (entry == null || (str = (String) entry.getKey()) == null || str.equals("entity.type") || str.equals("page.detailname") || str.equals("onesourceid")) ? false : true;
    }

    private Bitmap n(Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    private Bitmap o(View view) {
        if (view == null) {
            return null;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        view.buildDrawingCache();
        Bitmap drawingCache = view.getDrawingCache();
        Bitmap bitmapN = n(drawingCache);
        drawingCache.recycle();
        view.destroyDrawingCache();
        return bitmapN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r(Cluster<GenericBaiduMapClusterItem> cluster) {
        float maxZoom = this.baiduMap.getMapStatus().zoom + 2.0f;
        if (maxZoom > this.mapConfiguration.getMaxZoom()) {
            maxZoom = this.mapConfiguration.getMaxZoom();
        }
        if (cluster == null || cluster.getItems() == null || cluster.getItems().iterator().next() == null || ((GenericBaiduMapClusterItem) cluster.getItems().iterator().next()).getItem() == null) {
            return false;
        }
        Map<String, String> mapA = ((GenericBaiduMapClusterItem) cluster.getItems().iterator().next()).getItem().a();
        if (mapA != null) {
            Map<String, String> mapI = v0.i(mapA, new q() { // from class: vt.k
                public final boolean apply(Object obj) {
                    return n.f((Map.Entry) obj);
                }
            });
            mapI.put("zoom.level", String.valueOf(maxZoom));
            this.analytics.b("ExpandPinCluster", mapI);
        }
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        Iterator it = cluster.getItems().iterator();
        while (it.hasNext()) {
            builder.include(((GenericBaiduMapClusterItem) it.next()).getPosition());
        }
        if (this.mapConfiguration.getMaxZoom() - this.baiduMap.getMapStatus().zoom <= 1.0f) {
            this.baiduMap.animateMapStatus(MapStatusUpdateFactory.newLatLngZoom(builder.build().getCenter(), this.mapConfiguration.getMaxZoom()));
            u();
            return true;
        }
        this.baiduMap.animateMapStatus(MapStatusUpdateFactory.newLatLngZoom(builder.build().getCenter(), maxZoom));
        cluster();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean s(GenericBaiduMapClusterItem genericBaiduMapClusterItem) {
        if (this.onFinderClusterItemSelectedListener != null && genericBaiduMapClusterItem != null && genericBaiduMapClusterItem.getItem() != null) {
            Map<String, String> mapA = genericBaiduMapClusterItem.getItem().a();
            if (mapA != null) {
                if (genericBaiduMapClusterItem.a()) {
                    this.baiduMap.hideInfoWindow();
                    this.analytics.b("ExpandPinStack", v0.i(mapA, new q() { // from class: vt.l
                        public final boolean apply(Object obj) {
                            return n.e((Map.Entry) obj);
                        }
                    }));
                } else {
                    this.analytics.b("ExpandPin", mapA);
                }
            }
            this.onFinderClusterItemSelectedListener.a(genericBaiduMapClusterItem);
            new a(genericBaiduMapClusterItem).c();
        }
        return false;
    }

    private void u() {
        new Handler().postDelayed(new Runnable() { // from class: vt.m
            @Override // java.lang.Runnable
            public final void run() {
                this.a.cluster();
            }
        }, 700L);
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.ClusterManager
    public void onMapStatusChangeFinish(MapStatus mapStatus) {
        super.onMapStatusChangeFinish(mapStatus);
        LatLngBounds latLngBounds = mapStatus.bound;
        if (q(latLngBounds)) {
            this.previousBounds = latLngBounds;
            return;
        }
        LatLngBounds latLngBounds2 = this.previousBounds;
        if (latLngBounds2 != null) {
            this.baiduMap.animateMapStatus(MapStatusUpdateFactory.newLatLng(latLngBounds2.getCenter()));
        }
    }

    public void p() {
        if (this.infoWindowShown) {
            this.baiduMap.hideInfoWindow();
            this.infoWindowShown = false;
        }
    }

    public boolean q(LatLngBounds latLngBounds) {
        LatLng center = latLngBounds.getCenter();
        return this.mapConfiguration.d().b(new bp.p(center.latitude, center.longitude));
    }

    public void t(LatLng latLng) {
        p();
    }

    public synchronized void v(k0<LatLng, MapPinModel> k0Var) {
        try {
            this.facilities = k0Var;
            if (k0Var == null || k0Var.isEmpty()) {
                clearItems();
                cluster();
            } else {
                p();
                z();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void w(wt.a.InterfaceC0143a interfaceC0143a) {
        this.infoWindowAdapter = interfaceC0143a;
    }

    public void x(wt.a.b bVar) {
        this.infoWindowClickListener = bVar;
    }

    public void y(ms.l<ut.c<MapPinModel>> lVar) {
        this.onFinderClusterItemSelectedListener = lVar;
    }

    public synchronized void z() {
        try {
            clearItems();
            if (this.facilities == null) {
                return;
            }
            Bitmap bitmapO = o(((LayoutInflater) this.context.getSystemService("layout_inflater")).inflate(l2.map_item_pin, (ViewGroup) null));
            b2 b2VarH = this.facilities.y().h();
            while (b2VarH.hasNext()) {
                GenericBaiduMapClusterItem genericBaiduMapClusterItem = new GenericBaiduMapClusterItem((j0<MapPinModel>) this.facilities.H((LatLng) b2VarH.next()), bitmapO);
                if (genericBaiduMapClusterItem.getPosition() != null) {
                    addItem(genericBaiduMapClusterItem);
                }
            }
            cluster();
        } catch (Throwable th) {
            throw th;
        }
    }
}
