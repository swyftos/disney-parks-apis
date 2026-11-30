package com.disney.wdpro.baidu.clusterutil.clustering.algo;

import com.baidu.mapapi.model.LatLng;
import com.disney.wdpro.baidu.clusterutil.clustering.Cluster;
import com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class StaticCluster implements Cluster {
    private final LatLng mCenter;
    private final List<ClusterItem> mItems = new ArrayList();

    public StaticCluster(LatLng latLng) {
        this.mCenter = latLng;
    }

    public boolean add(ClusterItem clusterItem) {
        return this.mItems.add(clusterItem);
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.Cluster
    public Collection getItems() {
        return this.mItems;
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.Cluster
    public LatLng getPosition() {
        return this.mCenter;
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.Cluster
    public int getSize() {
        return this.mItems.size();
    }

    public boolean remove(ClusterItem clusterItem) {
        return this.mItems.remove(clusterItem);
    }

    public String toString() {
        return "StaticCluster{mCenter=" + this.mCenter + ", mItems.size=" + this.mItems.size() + '}';
    }
}
