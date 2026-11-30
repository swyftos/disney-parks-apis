package com.disney.wdpro.eservices_ui.olci.component;

import androidx.lifecycle.r1;
import com.disney.wdpro.eservices_ui.olci.domain.repository.ResortMessagingRepository;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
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
    public r1 m29get() {
        return provideResortMessagingViewModel(this.module, (ResortMessagingRepository) this.resortMessagingRepositoryProvider.get());
    }
}
