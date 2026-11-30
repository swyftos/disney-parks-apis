package com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels;

import com.go.disney.disneycruise.onboard.feature.paymentmethod.repository.PaymentMethodRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class PaymentMethodModifyViewModel_Factory implements Factory<PaymentMethodModifyViewModel> {
    private final Provider<PaymentMethodRepository> repositoryProvider;

    private PaymentMethodModifyViewModel_Factory(Provider<PaymentMethodRepository> repositoryProvider) {
        this.repositoryProvider = repositoryProvider;
    }

    @Override // javax.inject.Provider
    public PaymentMethodModifyViewModel get() {
        return newInstance(this.repositoryProvider.get());
    }

    public static PaymentMethodModifyViewModel_Factory create(Provider<PaymentMethodRepository> repositoryProvider) {
        return new PaymentMethodModifyViewModel_Factory(repositoryProvider);
    }

    public static PaymentMethodModifyViewModel newInstance(PaymentMethodRepository repository) {
        return new PaymentMethodModifyViewModel(repository);
    }
}
