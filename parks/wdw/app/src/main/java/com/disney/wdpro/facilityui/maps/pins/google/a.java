package com.disney.wdpro.facilityui.maps.pins.google;

import com.disney.wdpro.facilityui.maps.r;
import java.util.HashSet;
import java.util.Set;
import ld0.b;

/* JADX INFO: loaded from: classes3.dex */
public class a<T extends ld0.b> extends com.google.maps.android.clustering.algo.c<T> {
    private r mapConfiguration;

    public a(r rVar) {
        this.mapConfiguration = rVar;
    }

    public Set<? extends ld0.a<T>> h(float f) {
        HashSet hashSet = new HashSet();
        if (f <= this.mapConfiguration.getClusterZoom()) {
            return super.h(f);
        }
        for (ld0.b bVar : getItems()) {
            com.google.maps.android.clustering.algo.h hVar = new com.google.maps.android.clustering.algo.h(bVar.getPosition());
            hVar.a(bVar);
            hashSet.add(hVar);
        }
        return hashSet;
    }
}
