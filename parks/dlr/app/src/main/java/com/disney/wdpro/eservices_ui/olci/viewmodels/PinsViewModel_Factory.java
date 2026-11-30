package com.disney.wdpro.eservices_ui.olci.viewmodels;

import com.disney.wdpro.eservices_ui.olci.domain.repository.PinsRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class PinsViewModel_Factory implements e<PinsViewModel> {
    private final j<PinsRepository> pinsRepositoryProvider;

    private PinsViewModel_Factory(j<PinsRepository> jVar) {
        this.pinsRepositoryProvider = jVar;
    }

    public static PinsViewModel_Factory create(j<PinsRepository> jVar) {
        return new PinsViewModel_Factory(jVar);
    }

    public static PinsViewModel newInstance(PinsRepository pinsRepository) {
        return new PinsViewModel(pinsRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PinsViewModel m372get() {
        return newInstance((PinsRepository) this.pinsRepositoryProvider.get());
    }
}
