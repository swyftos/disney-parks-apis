package com.disney.wdpro.baidu.clusterutil.clustering.algo;

import com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface Algorithm {
    void addItem(ClusterItem clusterItem);

    void addItems(Collection collection);

    void clearItems();

    Set getClusters(double d);

    Collection getItems();

    void removeItem(ClusterItem clusterItem);
}
