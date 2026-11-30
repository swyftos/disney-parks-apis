package com.disney.wdpro.eservices_ui.olci.viewmodels;

import com.disney.wdpro.eservices_ui.olci.domain.repository.ResortMessagingRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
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
    public ResortMessagingViewModel m374get() {
        return newInstance((ResortMessagingRepository) this.resortMessagingRepositoryProvider.get());
    }
}
