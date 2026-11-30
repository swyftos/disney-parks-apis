package com.disney.wdpro.baidu.clusterutil.clustering.algo;

import com.baidu.mapapi.model.LatLng;
import com.disney.wdpro.baidu.clusterutil.clustering.Cluster;
import com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class StaticCluster<T extends ClusterItem> implements Cluster<T> {
    private final LatLng mCenter;
    private final List<T> mItems = new ArrayList();

    public StaticCluster(LatLng latLng) {
        this.mCenter = latLng;
    }

    public boolean add(T t) {
        return this.mItems.add(t);
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.Cluster
    public Collection<T> getItems() {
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

    public boolean remove(T t) {
        return this.mItems.remove(t);
    }

    public String toString() {
        return "StaticCluster{mCenter=" + this.mCenter + ", mItems.size=" + this.mItems.size() + '}';
    }
}
