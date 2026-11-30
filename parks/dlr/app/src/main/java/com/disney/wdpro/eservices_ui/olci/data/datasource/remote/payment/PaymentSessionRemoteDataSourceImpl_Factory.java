package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.payment;

import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.olci.data.service.PaymentSessionApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class PaymentSessionRemoteDataSourceImpl_Factory implements e<PaymentSessionRemoteDataSourceImpl> {
    private final j<Executor> executorProvider;
    private final j<PaymentSessionApiClient> paymentSessionApiClientProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;

    private PaymentSessionRemoteDataSourceImpl_Factory(j<PaymentSessionApiClient> jVar, j<ProfileUserInfoManager> jVar2, j<Executor> jVar3) {
        this.paymentSessionApiClientProvider = jVar;
        this.profileUserInfoManagerProvider = jVar2;
        this.executorProvider = jVar3;
    }

    public static PaymentSessionRemoteDataSourceImpl_Factory create(j<PaymentSessionApiClient> jVar, j<ProfileUserInfoManager> jVar2, j<Executor> jVar3) {
        return new PaymentSessionRemoteDataSourceImpl_Factory(jVar, jVar2, jVar3);
    }

    public static PaymentSessionRemoteDataSourceImpl newInstance(PaymentSessionApiClient paymentSessionApiClient, ProfileUserInfoManager profileUserInfoManager, Executor executor) {
        return new PaymentSessionRemoteDataSourceImpl(paymentSessionApiClient, profileUserInfoManager, executor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentSessionRemoteDataSourceImpl m159get() {
        return newInstance((PaymentSessionApiClient) this.paymentSessionApiClientProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (Executor) this.executorProvider.get());
    }
}
