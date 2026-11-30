package com.disney.wdpro.eservices_ui.olci.component;

import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.olci.data.datasource.remote.payment.PaymentSessionRemoteDataSource;
import com.disney.wdpro.eservices_ui.olci.data.service.PaymentSessionApiClient;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvidePaymentSessionRemoteDataSourceFactory implements e<PaymentSessionRemoteDataSource> {
    private final j<Executor> executorsProvider;
    private final ResortCheckInModule module;
    private final j<PaymentSessionApiClient> paymentSessionApiClientProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;

    private ResortCheckInModule_ProvidePaymentSessionRemoteDataSourceFactory(ResortCheckInModule resortCheckInModule, j<PaymentSessionApiClient> jVar, j<ProfileUserInfoManager> jVar2, j<Executor> jVar3) {
        this.module = resortCheckInModule;
        this.paymentSessionApiClientProvider = jVar;
        this.profileUserInfoManagerProvider = jVar2;
        this.executorsProvider = jVar3;
    }

    public static ResortCheckInModule_ProvidePaymentSessionRemoteDataSourceFactory create(ResortCheckInModule resortCheckInModule, j<PaymentSessionApiClient> jVar, j<ProfileUserInfoManager> jVar2, j<Executor> jVar3) {
        return new ResortCheckInModule_ProvidePaymentSessionRemoteDataSourceFactory(resortCheckInModule, jVar, jVar2, jVar3);
    }

    public static PaymentSessionRemoteDataSource providePaymentSessionRemoteDataSource(ResortCheckInModule resortCheckInModule, PaymentSessionApiClient paymentSessionApiClient, ProfileUserInfoManager profileUserInfoManager, Executor executor) {
        return (PaymentSessionRemoteDataSource) i.e(resortCheckInModule.providePaymentSessionRemoteDataSource(paymentSessionApiClient, profileUserInfoManager, executor));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentSessionRemoteDataSource m119get() {
        return providePaymentSessionRemoteDataSource(this.module, (PaymentSessionApiClient) this.paymentSessionApiClientProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (Executor) this.executorsProvider.get());
    }
}
