package com.disney.wdpro.ma.orion.ui.confirm;

import jm0.j;
import oo.m;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionSelectionConfirmedViewTypeFactory_Factory implements jm0.e<OrionSelectionConfirmedViewTypeFactory> {
    private final j<m> facilityRepositoryProvider;

    private OrionSelectionConfirmedViewTypeFactory_Factory(j<m> jVar) {
        this.facilityRepositoryProvider = jVar;
    }

    public static OrionSelectionConfirmedViewTypeFactory_Factory create(j<m> jVar) {
        return new OrionSelectionConfirmedViewTypeFactory_Factory(jVar);
    }

    public static OrionSelectionConfirmedViewTypeFactory newInstance(m mVar) {
        return new OrionSelectionConfirmedViewTypeFactory(mVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionSelectionConfirmedViewTypeFactory m60get() {
        return newInstance((m) this.facilityRepositoryProvider.get());
    }
}
