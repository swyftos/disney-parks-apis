package com.disney.wdpro.support.bottombar;

import no.b;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class c0 implements e<b> {
    private final j<z70.b> mapFeatureToggleProvider;
    private final w module;

    private c0(w wVar, j<z70.b> jVar) {
        this.module = wVar;
        this.mapFeatureToggleProvider = jVar;
    }

    public static c0 a(w wVar, j<z70.b> jVar) {
        return new c0(wVar, jVar);
    }

    public static b c(w wVar, z70.b bVar) {
        return (b) i.e(wVar.f(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c(this.module, (z70.b) this.mapFeatureToggleProvider.get());
    }
}
