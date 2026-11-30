package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options;

import jm0.j;
import oo.m;

/* JADX INFO: loaded from: classes8.dex */
public final class MAReplacementOptionsViewTypeFactory_Factory implements jm0.e<MAReplacementOptionsViewTypeFactory> {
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
