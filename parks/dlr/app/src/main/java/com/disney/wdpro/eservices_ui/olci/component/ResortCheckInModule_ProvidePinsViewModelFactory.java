package com.disney.wdpro.eservices_ui.olci.component;

import androidx.lifecycle.r1;
import com.disney.wdpro.eservices_ui.olci.domain.repository.PinsRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvidePinsViewModelFactory implements e<r1> {
    private final ResortCheckInModule module;
    private final j<PinsRepository> pinsRepositoryProvider;

    private ResortCheckInModule_ProvidePinsViewModelFactory(ResortCheckInModule resortCheckInModule, j<PinsRepository> jVar) {
        this.module = resortCheckInModule;
        this.pinsRepositoryProvider = jVar;
    }

    public static ResortCheckInModule_ProvidePinsViewModelFactory create(ResortCheckInModule resortCheckInModule, j<PinsRepository> jVar) {
        return new ResortCheckInModule_ProvidePinsViewModelFactory(resortCheckInModule, jVar);
    }

    public static r1 providePinsViewModel(ResortCheckInModule resortCheckInModule, PinsRepository pinsRepository) {
        return (r1) i.e(resortCheckInModule.providePinsViewModel(pinsRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m121get() {
        return providePinsViewModel(this.module, (PinsRepository) this.pinsRepositoryProvider.get());
    }
}
