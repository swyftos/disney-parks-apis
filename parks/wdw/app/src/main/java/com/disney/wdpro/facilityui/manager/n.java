package com.disney.wdpro.facilityui.manager;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements jm0.e<m> {
    private final jm0.j<com.google.common.base.p<o>> facilityTypeOverridingResolverProvider;
    private final jm0.j<List<gp.w>> facilityTypesProvider;

    private n(jm0.j<List<gp.w>> jVar, jm0.j<com.google.common.base.p<o>> jVar2) {
        this.facilityTypesProvider = jVar;
        this.facilityTypeOverridingResolverProvider = jVar2;
    }

    public static n a(jm0.j<List<gp.w>> jVar, jm0.j<com.google.common.base.p<o>> jVar2) {
        return new n(jVar, jVar2);
    }

    public static m c(List<gp.w> list, com.google.common.base.p<o> pVar) {
        return new m(list, pVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c((List) this.facilityTypesProvider.get(), (com.google.common.base.p) this.facilityTypeOverridingResolverProvider.get());
    }
}
