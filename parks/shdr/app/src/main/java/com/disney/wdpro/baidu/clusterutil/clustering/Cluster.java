package com.disney.wdpro.baidu.clusterutil.clustering;

import com.baidu.mapapi.model.LatLng;
import java.util.Collection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface Cluster {
    Collection getItems();

    LatLng getPosition();

    int getSize();
}
