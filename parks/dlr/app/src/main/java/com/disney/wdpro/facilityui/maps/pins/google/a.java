package com.disney.wdpro.facilityui.maps.pins.google;

import com.disney.wdpro.facilityui.maps.r;
import dc0.b;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class a<T extends dc0.b> extends com.google.maps.android.clustering.algo.c<T> {
    private r mapConfiguration;

    public a(r rVar) {
        this.mapConfiguration = rVar;
    }

    public Set<? extends dc0.a<T>> h(float f) {
        HashSet hashSet = new HashSet();
        if (f <= this.mapConfiguration.getClusterZoom()) {
            return super.h(f);
        }
        for (dc0.b bVar : getItems()) {
            com.google.maps.android.clustering.algo.h hVar = new com.google.maps.android.clustering.algo.h(bVar.getPosition());
            hVar.a(bVar);
            hashSet.add(hVar);
        }
        return hashSet;
    }
}
