package com.go.disney.disneycruise.onboard.feature.paymentmethod.repository;

import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class PaymentMethodRepository_Factory implements Factory<PaymentMethodRepository> {
    private final Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider;
    private final Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider;

    private PaymentMethodRepository_Factory(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider, Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider) {
        this.assemblyServiceApiClientProvider = assemblyServiceApiClientProvider;
        this.dclApplicationGlobalActionListenerProvider = dclApplicationGlobalActionListenerProvider;
    }

    @Override // javax.inject.Provider
    public PaymentMethodRepository get() {
        return newInstance(this.assemblyServiceApiClientProvider.get(), this.dclApplicationGlobalActionListenerProvider.get());
    }

    public static PaymentMethodRepository_Factory create(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider, Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider) {
        return new PaymentMethodRepository_Factory(assemblyServiceApiClientProvider, dclApplicationGlobalActionListenerProvider);
    }

    public static PaymentMethodRepository newInstance(AssemblyServiceApiClient assemblyServiceApiClient, DclApplicationGlobalActionListener dclApplicationGlobalActionListener) {
        return new PaymentMethodRepository(assemblyServiceApiClient, dclApplicationGlobalActionListener);
    }
}
