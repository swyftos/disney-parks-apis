package com.disney.wdpro.eservices_ui.olci.component;

import androidx.lifecycle.r1;
import com.disney.wdpro.eservices_ui.olci.domain.repository.ArrivalTimeRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideArrivalTimeViewModelFactory implements e<r1> {
    private final j<ArrivalTimeRepository> arrivalTimeRepositoryProvider;
    private final ResortCheckInModule module;

    private ResortCheckInModule_ProvideArrivalTimeViewModelFactory(ResortCheckInModule resortCheckInModule, j<ArrivalTimeRepository> jVar) {
        this.module = resortCheckInModule;
        this.arrivalTimeRepositoryProvider = jVar;
    }

    public static ResortCheckInModule_ProvideArrivalTimeViewModelFactory create(ResortCheckInModule resortCheckInModule, j<ArrivalTimeRepository> jVar) {
        return new ResortCheckInModule_ProvideArrivalTimeViewModelFactory(resortCheckInModule, jVar);
    }

    public static r1 provideArrivalTimeViewModel(ResortCheckInModule resortCheckInModule, ArrivalTimeRepository arrivalTimeRepository) {
        return (r1) i.e(resortCheckInModule.provideArrivalTimeViewModel(arrivalTimeRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m99get() {
        return provideArrivalTimeViewModel(this.module, (ArrivalTimeRepository) this.arrivalTimeRepositoryProvider.get());
    }
}
