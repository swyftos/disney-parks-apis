package com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels;

import com.go.disney.disneycruise.onboard.feature.paymentmethod.repository.PaymentMethodRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PaymentMethodModifyViewModel_Factory implements Factory<PaymentMethodModifyViewModel> {
    private final Provider<PaymentMethodRepository> repositoryProvider;

    private PaymentMethodModifyViewModel_Factory(Provider<PaymentMethodRepository> repositoryProvider) {
        this.repositoryProvider = repositoryProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentMethodModifyViewModel m1470get() {
        return newInstance((PaymentMethodRepository) this.repositoryProvider.get());
    }

    public static PaymentMethodModifyViewModel_Factory create(Provider<PaymentMethodRepository> repositoryProvider) {
        return new PaymentMethodModifyViewModel_Factory(repositoryProvider);
    }

    public static PaymentMethodModifyViewModel newInstance(PaymentMethodRepository repository) {
        return new PaymentMethodModifyViewModel(repository);
    }
}
