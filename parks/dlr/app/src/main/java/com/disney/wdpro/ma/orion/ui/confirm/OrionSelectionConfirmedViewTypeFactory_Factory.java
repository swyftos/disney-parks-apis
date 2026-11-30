package com.disney.wdpro.ma.orion.ui.confirm;

import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectionConfirmedViewTypeFactory_Factory implements tk0.e<OrionSelectionConfirmedViewTypeFactory> {
    private final j<l> facilityRepositoryProvider;

    private OrionSelectionConfirmedViewTypeFactory_Factory(j<l> jVar) {
        this.facilityRepositoryProvider = jVar;
    }

    public static OrionSelectionConfirmedViewTypeFactory_Factory create(j<l> jVar) {
        return new OrionSelectionConfirmedViewTypeFactory_Factory(jVar);
    }

    public static OrionSelectionConfirmedViewTypeFactory newInstance(l lVar) {
        return new OrionSelectionConfirmedViewTypeFactory(lVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionSelectionConfirmedViewTypeFactory m60get() {
        return newInstance((l) this.facilityRepositoryProvider.get());
    }
}
