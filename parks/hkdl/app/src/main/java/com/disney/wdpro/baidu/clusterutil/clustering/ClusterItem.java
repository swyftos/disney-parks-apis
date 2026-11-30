package com.disney.wdpro.baidu.clusterutil.clustering;

import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface ClusterItem {
    BitmapDescriptor getBitmapDescriptor();

    LatLng getPosition();

    String getTitle();
}
