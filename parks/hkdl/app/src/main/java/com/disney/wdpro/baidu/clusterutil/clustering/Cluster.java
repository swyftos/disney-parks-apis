package com.disney.wdpro.baidu.clusterutil.clustering;

import com.baidu.mapapi.model.LatLng;
import com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem;
import java.util.Collection;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface Cluster<T extends ClusterItem> {
    Collection<T> getItems();

    LatLng getPosition();

    int getSize();
}
