package com.disney.wdpro.facilityui.adapters.nextbus;

import com.disney.wdpro.commons.utils.l;
import gp.z;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements jm0.e<g> {
    private final j<d> busStopDelegateAdapterProvider;
    private final j<l> glueTextUtilProvider;
    private final j<z> nextBusConfigProvider;

    private h(j<d> jVar, j<z> jVar2, j<l> jVar3) {
        this.busStopDelegateAdapterProvider = jVar;
        this.nextBusConfigProvider = jVar2;
        this.glueTextUtilProvider = jVar3;
    }

    public static h a(j<d> jVar, j<z> jVar2, j<l> jVar3) {
        return new h(jVar, jVar2, jVar3);
    }

    public static g c(d dVar, z zVar, l lVar) {
        return new g(dVar, zVar, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((d) this.busStopDelegateAdapterProvider.get(), (z) this.nextBusConfigProvider.get(), (l) this.glueTextUtilProvider.get());
    }
}
