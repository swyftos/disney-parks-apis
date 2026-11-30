package com.disney.wdpro.facilityui.maps.pins.baidu;

import com.disney.wdpro.baidu.clusterutil.clustering.Cluster;
import com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem;
import com.disney.wdpro.baidu.clusterutil.clustering.algo.NonHierarchicalDistanceBasedAlgorithm;
import com.disney.wdpro.baidu.clusterutil.clustering.algo.StaticCluster;
import com.disney.wdpro.facilityui.maps.MapConfiguration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class BaiduClusterAlgorithm extends NonHierarchicalDistanceBasedAlgorithm {
    private MapConfiguration mapConfiguration;

    public BaiduClusterAlgorithm(MapConfiguration mapConfiguration) {
        this.mapConfiguration = mapConfiguration;
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.algo.NonHierarchicalDistanceBasedAlgorithm, com.disney.wdpro.baidu.clusterutil.clustering.algo.Algorithm
    public Set<? extends Cluster> getClusters(double d) {
        HashSet hashSet = new HashSet();
        if (d <= this.mapConfiguration.getClusterZoom()) {
            return super.getClusters(d);
        }
        Iterator<ClusterItem> it = getItems().iterator();
        while (it.hasNext()) {
            BaiduFinderClusterItem baiduFinderClusterItem = (BaiduFinderClusterItem) it.next();
            StaticCluster staticCluster = new StaticCluster(baiduFinderClusterItem.getPosition());
            staticCluster.add(baiduFinderClusterItem);
            hashSet.add(staticCluster);
        }
        return hashSet;
    }
}
