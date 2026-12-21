package com.go.disney.disneycruise.onboard.feature.paymentmethod.repository;

import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class PaymentMethodRepository_Factory implements Factory<PaymentMethodRepository> {
    private final Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider;
    private final Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider;

    private PaymentMethodRepository_Factory(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider, Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider) {
        this.assemblyServiceApiClientProvider = assemblyServiceApiClientProvider;
        this.dclApplicationGlobalActionListenerProvider = dclApplicationGlobalActionListenerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentMethodRepository m1464get() {
        return newInstance((AssemblyServiceApiClient) this.assemblyServiceApiClientProvider.get(), (DclApplicationGlobalActionListener) this.dclApplicationGlobalActionListenerProvider.get());
    }

    public static PaymentMethodRepository_Factory create(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider, Provider<DclApplicationGlobalActionListener> dclApplicationGlobalActionListenerProvider) {
        return new PaymentMethodRepository_Factory(assemblyServiceApiClientProvider, dclApplicationGlobalActionListenerProvider);
    }

    public static PaymentMethodRepository newInstance(AssemblyServiceApiClient assemblyServiceApiClient, DclApplicationGlobalActionListener dclApplicationGlobalActionListener) {
        return new PaymentMethodRepository(assemblyServiceApiClient, dclApplicationGlobalActionListener);
    }
}
