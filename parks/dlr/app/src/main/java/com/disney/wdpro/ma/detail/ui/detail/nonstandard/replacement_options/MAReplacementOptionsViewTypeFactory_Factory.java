package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options;

import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MAReplacementOptionsViewTypeFactory_Factory implements tk0.e<MAReplacementOptionsViewTypeFactory> {
    private final j<l> facilityRepositoryProvider;

    private MAReplacementOptionsViewTypeFactory_Factory(j<l> jVar) {
        this.facilityRepositoryProvider = jVar;
    }

    public static MAReplacementOptionsViewTypeFactory_Factory create(j<l> jVar) {
        return new MAReplacementOptionsViewTypeFactory_Factory(jVar);
    }

    public static MAReplacementOptionsViewTypeFactory newInstance(l lVar) {
        return new MAReplacementOptionsViewTypeFactory(lVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAReplacementOptionsViewTypeFactory m123get() {
        return newInstance((l) this.facilityRepositoryProvider.get());
    }
}
