package com.disney.wdpro.support.bottombar;

import cp.b;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class c0 implements e<b> {
    private final j<z80.b> mapFeatureToggleProvider;
    private final w module;

    private c0(w wVar, j<z80.b> jVar) {
        this.module = wVar;
        this.mapFeatureToggleProvider = jVar;
    }

    public static c0 a(w wVar, j<z80.b> jVar) {
        return new c0(wVar, jVar);
    }

    public static b c(w wVar, z80.b bVar) {
        return (b) i.e(wVar.f(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c(this.module, (z80.b) this.mapFeatureToggleProvider.get());
    }
}
