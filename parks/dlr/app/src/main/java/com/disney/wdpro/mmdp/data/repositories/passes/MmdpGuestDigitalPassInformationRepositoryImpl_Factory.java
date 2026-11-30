package com.disney.wdpro.mmdp.data.repositories.passes;

import com.disney.wdpro.ma.support.connectivity.ConnectivityStatusNotifier;
import com.disney.wdpro.mmdp.data.endpoints.MmdpGuestDigitalPassInformationService;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpGuestDigitalPassInformationRepositoryImpl_Factory implements e<MmdpGuestDigitalPassInformationRepositoryImpl> {
    private final j<ConnectivityStatusNotifier> connectivityStatusNotifierProvider;
    private final j<MmdpGuestDigitalPassInformationService> digitalPassInformationServiceProvider;

    private MmdpGuestDigitalPassInformationRepositoryImpl_Factory(j<MmdpGuestDigitalPassInformationService> jVar, j<ConnectivityStatusNotifier> jVar2) {
        this.digitalPassInformationServiceProvider = jVar;
        this.connectivityStatusNotifierProvider = jVar2;
    }

    public static MmdpGuestDigitalPassInformationRepositoryImpl_Factory create(j<MmdpGuestDigitalPassInformationService> jVar, j<ConnectivityStatusNotifier> jVar2) {
        return new MmdpGuestDigitalPassInformationRepositoryImpl_Factory(jVar, jVar2);
    }

    public static MmdpGuestDigitalPassInformationRepositoryImpl newInstance(MmdpGuestDigitalPassInformationService mmdpGuestDigitalPassInformationService, ConnectivityStatusNotifier connectivityStatusNotifier) {
        return new MmdpGuestDigitalPassInformationRepositoryImpl(mmdpGuestDigitalPassInformationService, connectivityStatusNotifier);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpGuestDigitalPassInformationRepositoryImpl m113get() {
        return newInstance((MmdpGuestDigitalPassInformationService) this.digitalPassInformationServiceProvider.get(), (ConnectivityStatusNotifier) this.connectivityStatusNotifierProvider.get());
    }
}
