package com.disney.wdpro.facilityui.manager;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class l implements tk0.e<k> {
    private final tk0.j<com.google.common.base.p<m>> facilityTypeOverridingResolverProvider;
    private final tk0.j<List<ro.w>> facilityTypesProvider;

    private l(tk0.j<List<ro.w>> jVar, tk0.j<com.google.common.base.p<m>> jVar2) {
        this.facilityTypesProvider = jVar;
        this.facilityTypeOverridingResolverProvider = jVar2;
    }

    public static l a(tk0.j<List<ro.w>> jVar, tk0.j<com.google.common.base.p<m>> jVar2) {
        return new l(jVar, jVar2);
    }

    public static k c(List<ro.w> list, com.google.common.base.p<m> pVar) {
        return new k(list, pVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c((List) this.facilityTypesProvider.get(), (com.google.common.base.p) this.facilityTypeOverridingResolverProvider.get());
    }
}
