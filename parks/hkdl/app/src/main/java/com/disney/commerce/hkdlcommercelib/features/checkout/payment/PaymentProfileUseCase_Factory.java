package com.disney.commerce.hkdlcommercelib.features.checkout.payment;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class PaymentProfileUseCase_Factory implements e<PaymentProfileUseCase> {
    private final j<PaymentProfileRepository> paymentProfileRepositoryProvider;

    private PaymentProfileUseCase_Factory(j<PaymentProfileRepository> jVar) {
        this.paymentProfileRepositoryProvider = jVar;
    }

    public static PaymentProfileUseCase_Factory create(j<PaymentProfileRepository> jVar) {
        return new PaymentProfileUseCase_Factory(jVar);
    }

    public static PaymentProfileUseCase newInstance(PaymentProfileRepository paymentProfileRepository) {
        return new PaymentProfileUseCase(paymentProfileRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentProfileUseCase m165get() {
        return newInstance((PaymentProfileRepository) this.paymentProfileRepositoryProvider.get());
    }
}
