package com.bumptech.glide.load.engine;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Jobs.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<p291w3.e, k<?>> f25331a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<p291w3.e, k<?>> f25332b = new HashMap();

    p() {
    }

    private Map<p291w3.e, k<?>> b(boolean z10) {
        return z10 ? this.f25332b : this.f25331a;
    }

    k<?> a(p291w3.e eVar, boolean z10) {
        return b(z10).get(eVar);
    }

    void c(p291w3.e eVar, k<?> kVar) {
        b(kVar.p()).put(eVar, kVar);
    }

    void d(p291w3.e eVar, k<?> kVar) {
        Map<p291w3.e, k<?>> mapB = b(kVar.p());
        if (kVar.equals(mapB.get(eVar))) {
            mapB.remove(eVar);
        }
    }
}
