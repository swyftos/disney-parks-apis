package com.disney.commerce.hkdlcommercelib.domain.viewmodel;

import com.disney.commerce.hkdlcommercelib.features.checkout.payment.PaymentProfileUseCase;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class PaymentProfileViewModel_Factory implements e<PaymentProfileViewModel> {
    private final j<PaymentProfileUseCase> paymentProfileUseCaseProvider;

    private PaymentProfileViewModel_Factory(j<PaymentProfileUseCase> jVar) {
        this.paymentProfileUseCaseProvider = jVar;
    }

    public static PaymentProfileViewModel_Factory create(j<PaymentProfileUseCase> jVar) {
        return new PaymentProfileViewModel_Factory(jVar);
    }

    public static PaymentProfileViewModel newInstance(PaymentProfileUseCase paymentProfileUseCase) {
        return new PaymentProfileViewModel(paymentProfileUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentProfileViewModel m126get() {
        return newInstance((PaymentProfileUseCase) this.paymentProfileUseCaseProvider.get());
    }
}
