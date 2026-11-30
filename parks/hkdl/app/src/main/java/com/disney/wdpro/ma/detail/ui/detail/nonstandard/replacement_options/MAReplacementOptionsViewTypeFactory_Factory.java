package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options;

import dl0.j;
import js.m;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MAReplacementOptionsViewTypeFactory_Factory implements dl0.e<MAReplacementOptionsViewTypeFactory> {
    private final j<m> facilityRepositoryProvider;

    private MAReplacementOptionsViewTypeFactory_Factory(j<m> jVar) {
        this.facilityRepositoryProvider = jVar;
    }

    public static MAReplacementOptionsViewTypeFactory_Factory create(j<m> jVar) {
        return new MAReplacementOptionsViewTypeFactory_Factory(jVar);
    }

    public static MAReplacementOptionsViewTypeFactory newInstance(m mVar) {
        return new MAReplacementOptionsViewTypeFactory(mVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAReplacementOptionsViewTypeFactory m123get() {
        return newInstance((m) this.facilityRepositoryProvider.get());
    }
}
