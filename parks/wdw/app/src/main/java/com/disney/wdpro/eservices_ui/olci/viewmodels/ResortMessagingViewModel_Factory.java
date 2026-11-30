package com.disney.wdpro.eservices_ui.olci.viewmodels;

import com.disney.wdpro.eservices_ui.olci.domain.repository.ResortMessagingRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortMessagingViewModel_Factory implements e<ResortMessagingViewModel> {
    private final j<ResortMessagingRepository> resortMessagingRepositoryProvider;

    private ResortMessagingViewModel_Factory(j<ResortMessagingRepository> jVar) {
        this.resortMessagingRepositoryProvider = jVar;
    }

    public static ResortMessagingViewModel_Factory create(j<ResortMessagingRepository> jVar) {
        return new ResortMessagingViewModel_Factory(jVar);
    }

    public static ResortMessagingViewModel newInstance(ResortMessagingRepository resortMessagingRepository) {
        return new ResortMessagingViewModel(resortMessagingRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortMessagingViewModel m276get() {
        return newInstance((ResortMessagingRepository) this.resortMessagingRepositoryProvider.get());
    }
}
