package com.disney.wdpro.baidu.clusterutil.clustering.algo;

import com.disney.wdpro.baidu.clusterutil.clustering.Cluster;
import com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface Algorithm<T extends ClusterItem> {
    void addItem(T t);

    void addItems(Collection<T> collection);

    void clearItems();

    Set<? extends Cluster<T>> getClusters(double d);

    Collection<T> getItems();

    void removeItem(T t);
}
