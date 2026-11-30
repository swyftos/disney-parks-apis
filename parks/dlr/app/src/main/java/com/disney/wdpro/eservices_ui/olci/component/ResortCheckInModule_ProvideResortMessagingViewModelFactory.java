package com.disney.wdpro.eservices_ui.olci.component;

import androidx.lifecycle.r1;
import com.disney.wdpro.eservices_ui.olci.domain.repository.ResortMessagingRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideResortMessagingViewModelFactory implements e<r1> {
    private final ResortCheckInModule module;
    private final j<ResortMessagingRepository> resortMessagingRepositoryProvider;

    private ResortCheckInModule_ProvideResortMessagingViewModelFactory(ResortCheckInModule resortCheckInModule, j<ResortMessagingRepository> jVar) {
        this.module = resortCheckInModule;
        this.resortMessagingRepositoryProvider = jVar;
    }

    public static ResortCheckInModule_ProvideResortMessagingViewModelFactory create(ResortCheckInModule resortCheckInModule, j<ResortMessagingRepository> jVar) {
        return new ResortCheckInModule_ProvideResortMessagingViewModelFactory(resortCheckInModule, jVar);
    }

    public static r1 provideResortMessagingViewModel(ResortCheckInModule resortCheckInModule, ResortMessagingRepository resortMessagingRepository) {
        return (r1) i.e(resortCheckInModule.provideResortMessagingViewModel(resortMessagingRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m127get() {
        return provideResortMessagingViewModel(this.module, (ResortMessagingRepository) this.resortMessagingRepositoryProvider.get());
    }
}
