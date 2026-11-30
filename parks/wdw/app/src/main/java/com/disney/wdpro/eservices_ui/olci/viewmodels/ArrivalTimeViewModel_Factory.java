package com.disney.wdpro.eservices_ui.olci.viewmodels;

import com.disney.wdpro.eservices_ui.olci.domain.repository.ArrivalTimeRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ArrivalTimeViewModel_Factory implements e<ArrivalTimeViewModel> {
    private final j<ArrivalTimeRepository> arrivalTimeRepositoryProvider;

    private ArrivalTimeViewModel_Factory(j<ArrivalTimeRepository> jVar) {
        this.arrivalTimeRepositoryProvider = jVar;
    }

    public static ArrivalTimeViewModel_Factory create(j<ArrivalTimeRepository> jVar) {
        return new ArrivalTimeViewModel_Factory(jVar);
    }

    public static ArrivalTimeViewModel newInstance(ArrivalTimeRepository arrivalTimeRepository) {
        return new ArrivalTimeViewModel(arrivalTimeRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ArrivalTimeViewModel m267get() {
        return newInstance((ArrivalTimeRepository) this.arrivalTimeRepositoryProvider.get());
    }
}
