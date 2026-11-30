package com.disney.commerce.hkdlcommercelib.features.checkout.payment;

import com.disney.hkdlcore.data.datasource.RemotePaymentProfileDataSource;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class PaymentProfileRepository_Factory implements e<PaymentProfileRepository> {
    private final j<RemotePaymentProfileDataSource> remotePaymentProfileDataSourceProvider;

    private PaymentProfileRepository_Factory(j<RemotePaymentProfileDataSource> jVar) {
        this.remotePaymentProfileDataSourceProvider = jVar;
    }

    public static PaymentProfileRepository_Factory create(j<RemotePaymentProfileDataSource> jVar) {
        return new PaymentProfileRepository_Factory(jVar);
    }

    public static PaymentProfileRepository newInstance(RemotePaymentProfileDataSource remotePaymentProfileDataSource) {
        return new PaymentProfileRepository(remotePaymentProfileDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentProfileRepository m164get() {
        return newInstance((RemotePaymentProfileDataSource) this.remotePaymentProfileDataSourceProvider.get());
    }
}
