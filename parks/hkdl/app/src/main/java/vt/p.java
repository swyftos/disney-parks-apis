package vt;

import android.content.Context;
import android.view.View;
import androidx.collection.d0;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.MarkerOptions;
import com.disney.wdpro.baidu.clusterutil.clustering.Cluster;
import com.disney.wdpro.baidu.clusterutil.clustering.view.DefaultClusterRenderer;
import com.disney.wdpro.baidu.clusterutil.ui.IconGenerator;
import com.disney.wdpro.facilityui.maps.pins.baidu.GenericBaiduMapClusterItem;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B-\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0019\u001a\u00020\u00182\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u001b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0018¢\u0006\u0004\b!\u0010\"R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010#R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010$R\u0014\u0010%\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00110'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lvt/p;", "Lcom/disney/wdpro/baidu/clusterutil/clustering/view/DefaultClusterRenderer;", "Lcom/disney/wdpro/facilityui/maps/pins/baidu/GenericBaiduMapClusterItem;", "Landroid/content/Context;", "mContext", "Lcom/baidu/mapapi/map/BaiduMap;", "baiduMap", "Lvt/n;", "mClusterManager", "Lut/a;", "clusterRendererHelper", "<init>", "(Landroid/content/Context;Lcom/baidu/mapapi/map/BaiduMap;Lvt/n;Lut/a;)V", "Lcom/disney/wdpro/baidu/clusterutil/ui/IconGenerator;", "iconGenerator", "", "key", "Lcom/baidu/mapapi/map/BitmapDescriptor;", "q", "(Lcom/disney/wdpro/baidu/clusterutil/ui/IconGenerator;Ljava/lang/String;)Lcom/baidu/mapapi/map/BitmapDescriptor;", "Lcom/disney/wdpro/baidu/clusterutil/clustering/Cluster;", "cluster", "Lcom/baidu/mapapi/map/MarkerOptions;", "markerOptions", "", "onBeforeClusterRendered", "(Lcom/disney/wdpro/baidu/clusterutil/clustering/Cluster;Lcom/baidu/mapapi/map/MarkerOptions;)V", "", "shouldRenderAsCluster", "(Lcom/disney/wdpro/baidu/clusterutil/clustering/Cluster;)Z", "item", "r", "(Lcom/disney/wdpro/facilityui/maps/pins/baidu/GenericBaiduMapClusterItem;Lcom/baidu/mapapi/map/MarkerOptions;)V", "p", "()V", "Lcom/baidu/mapapi/map/BaiduMap;", "Lut/a;", "mIconGenerator", "Lcom/disney/wdpro/baidu/clusterutil/ui/IconGenerator;", "Landroidx/collection/d0;", "cache", "Landroidx/collection/d0;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class p extends DefaultClusterRenderer<GenericBaiduMapClusterItem> {
    private final BaiduMap baiduMap;
    private final d0<String, BitmapDescriptor> cache;
    private final ut.a clusterRendererHelper;
    private final IconGenerator mIconGenerator;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, BaiduMap baiduMap, n nVar, ut.a aVar) {
        super(context, baiduMap, nVar);
        Intrinsics.checkNotNullParameter(aVar, "clusterRendererHelper");
        this.baiduMap = baiduMap;
        this.clusterRendererHelper = aVar;
        IconGenerator iconGenerator = new IconGenerator(context);
        this.mIconGenerator = iconGenerator;
        iconGenerator.setBackground(null);
        this.cache = new d0<>(50);
    }

    private final BitmapDescriptor q(IconGenerator iconGenerator, String key) {
        BitmapDescriptor bitmapDescriptor = (BitmapDescriptor) this.cache.get(key);
        if (bitmapDescriptor != null) {
            return bitmapDescriptor;
        }
        BitmapDescriptor bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromBitmap(iconGenerator.makeIcon());
        d0<String, BitmapDescriptor> d0Var = this.cache;
        Intrinsics.checkNotNull(bitmapDescriptorFromBitmap);
        d0Var.put(key, bitmapDescriptorFromBitmap);
        return bitmapDescriptorFromBitmap;
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.view.DefaultClusterRenderer
    protected void onBeforeClusterRendered(Cluster<GenericBaiduMapClusterItem> cluster, MarkerOptions markerOptions) {
        GenericBaiduMapClusterItem genericBaiduMapClusterItem;
        GenericBaiduMapClusterItem genericBaiduMapClusterItem2;
        GenericBaiduMapClusterItem genericBaiduMapClusterItem3;
        Intrinsics.checkNotNullParameter(cluster, "cluster");
        Intrinsics.checkNotNullParameter(markerOptions, "markerOptions");
        ut.a aVar = this.clusterRendererHelper;
        int size = cluster.getSize();
        Iterable items = cluster.getItems();
        String pinIconColor = null;
        String pinGradientColorStart = (items == null || (genericBaiduMapClusterItem3 = (GenericBaiduMapClusterItem) CollectionsKt.firstOrNull(items)) == null) ? null : genericBaiduMapClusterItem3.getPinGradientColorStart();
        Iterable items2 = cluster.getItems();
        String pinGradientColorEnd = (items2 == null || (genericBaiduMapClusterItem2 = (GenericBaiduMapClusterItem) CollectionsKt.firstOrNull(items2)) == null) ? null : genericBaiduMapClusterItem2.getPinGradientColorEnd();
        Iterable items3 = cluster.getItems();
        if (items3 != null && (genericBaiduMapClusterItem = (GenericBaiduMapClusterItem) CollectionsKt.firstOrNull(items3)) != null) {
            pinIconColor = genericBaiduMapClusterItem.getPinIconColor();
        }
        Pair<View, String> pairF = aVar.f(size, pinGradientColorStart, pinGradientColorEnd, pinIconColor);
        if (pairF.getFirst() != null) {
            this.mIconGenerator.setContentView((View) pairF.getFirst());
            markerOptions.icon(q(this.mIconGenerator, (String) pairF.getSecond())).anchor(0.5f, 1.0f);
        }
    }

    public final void p() {
        this.cache.evictAll();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.baidu.clusterutil.clustering.view.DefaultClusterRenderer
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onBeforeClusterItemRendered(GenericBaiduMapClusterItem item, MarkerOptions markerOptions) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(markerOptions, "markerOptions");
        Pair<View, String> pairE = this.clusterRendererHelper.e(item);
        if (pairE.getFirst() != null) {
            this.mIconGenerator.setContentView((View) pairE.getFirst());
            markerOptions.icon(q(this.mIconGenerator, (String) pairE.getSecond())).anchor(0.5f, 1.0f);
        }
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.view.DefaultClusterRenderer
    protected boolean shouldRenderAsCluster(Cluster<GenericBaiduMapClusterItem> cluster) {
        Intrinsics.checkNotNullParameter(cluster, "cluster");
        if (this.baiduMap != null && cluster.getSize() > 2) {
            BaiduMap baiduMap = this.baiduMap;
            Intrinsics.checkNotNull(baiduMap);
            MapStatus mapStatus = baiduMap.getMapStatus();
            Intrinsics.checkNotNull(mapStatus);
            float f = mapStatus.zoom;
            BaiduMap baiduMap2 = this.baiduMap;
            Intrinsics.checkNotNull(baiduMap2);
            baiduMap2.getMaxZoomLevel();
        }
        return cluster.getSize() > 2;
    }
}
