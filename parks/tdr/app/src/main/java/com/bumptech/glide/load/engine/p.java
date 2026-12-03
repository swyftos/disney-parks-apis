package com.bumptech.glide.load.engine;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Jobs.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<p116x3.e, k<?>> f15853a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<p116x3.e, k<?>> f15854b = new HashMap();

    p() {
    }

    private Map<p116x3.e, k<?>> b(boolean z4) {
        return z4 ? this.f15854b : this.f15853a;
    }

    k<?> a(p116x3.e eVar, boolean z4) {
        return b(z4).get(eVar);
    }

    void c(p116x3.e eVar, k<?> kVar) {
        b(kVar.p()).put(eVar, kVar);
    }

    void d(p116x3.e eVar, k<?> kVar) {
        Map<p116x3.e, k<?>> mapB = b(kVar.p());
        if (kVar.equals(mapB.get(eVar))) {
            mapB.remove(eVar);
        }
    }
}
