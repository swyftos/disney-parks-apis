package com.baidu.mapapi.map;

import com.baidu.mapapi.model.LatLng;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class ParticleOptions {
    private List<BitmapDescriptor> a;
    private LatLng b;

    public List<BitmapDescriptor> getParticleImgs() {
        return this.a;
    }

    public LatLng getParticlePos() {
        return this.b;
    }

    public void setParticleImgs(List<BitmapDescriptor> list) {
        this.a = list;
    }

    public void setParticlePos(LatLng latLng) {
        this.b = latLng;
    }
}
