package com.disney.wdpro.facilityui.maps.pins.baidu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.collection.LruCache;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.Marker;
import com.baidu.mapapi.map.MarkerOptions;
import com.disney.wdpro.baidu.clusterutil.clustering.Cluster;
import com.disney.wdpro.baidu.clusterutil.clustering.view.DefaultClusterRenderer;
import com.disney.wdpro.baidu.clusterutil.ui.IconGenerator;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.util.ZIndexEnum;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class BaiduClusterRenderer extends DefaultClusterRenderer {
    private final BaiduMap baiduMap;
    private LruCache cache;
    private TextView mClusterNumberTextView;
    private View mClusterPinView;
    protected final IconGenerator mIconGenerator;
    private StringBuffer tempCacheKey;

    public BaiduClusterRenderer(Context context, BaiduMap baiduMap, BaiduClusterManager baiduClusterManager) {
        super(context, baiduMap, baiduClusterManager);
        IconGenerator iconGenerator = new IconGenerator(context);
        this.mIconGenerator = iconGenerator;
        iconGenerator.setBackground(null);
        this.baiduMap = baiduMap;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.map_cluster_pin, (ViewGroup) null);
        this.mClusterPinView = viewInflate;
        this.mClusterNumberTextView = (TextView) viewInflate.findViewById(R.id.txt_number);
        this.cache = new LruCache(1024);
        this.tempCacheKey = new StringBuffer();
    }

    private BitmapDescriptor getIcon(IconGenerator iconGenerator, String str) {
        BitmapDescriptor bitmapDescriptor = (BitmapDescriptor) this.cache.get(str);
        if (bitmapDescriptor != null) {
            return bitmapDescriptor;
        }
        BitmapDescriptor bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromBitmap(iconGenerator.makeIcon());
        this.cache.put(str, bitmapDescriptorFromBitmap);
        return bitmapDescriptorFromBitmap;
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.view.DefaultClusterRenderer
    public Marker getMarker(Cluster cluster) {
        return super.getMarker(cluster);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.baidu.clusterutil.clustering.view.DefaultClusterRenderer
    public void onBeforeClusterItemRendered(BaiduFinderClusterItem baiduFinderClusterItem, MarkerOptions markerOptions) {
        this.tempCacheKey.setLength(0);
        if (markerOptions != null) {
            markerOptions.zIndex(baiduFinderClusterItem.isSelect() ? 1 : 0);
        }
        this.tempCacheKey.append("marker poi");
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.view.DefaultClusterRenderer
    protected void onBeforeClusterRendered(Cluster cluster, MarkerOptions markerOptions) {
        this.tempCacheKey.setLength(0);
        String string = Integer.toString(cluster.getSize());
        this.mClusterNumberTextView.setText(string);
        this.mIconGenerator.setContentView(this.mClusterPinView);
        StringBuffer stringBuffer = this.tempCacheKey;
        stringBuffer.append("clusterSize");
        stringBuffer.append(string);
        markerOptions.icon(getIcon(this.mIconGenerator, this.tempCacheKey.toString())).anchor(0.5f, 1.0f).zIndex(ZIndexEnum.Z_POSITIVE_10.getIndex());
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.view.DefaultClusterRenderer
    protected boolean shouldRenderAsCluster(Cluster cluster) {
        return cluster.getSize() >= 2 && this.baiduMap.getMapStatus().zoom < this.baiduMap.getMaxZoomLevel();
    }
}
