package com.disney.wdpro.base_payment_lib.dynamic_payment_methods;

import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PaymentMethodsManagerImpl_Factory implements Factory {
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<PaymentMethodEnvironment> environmentProvider;
    private final Provider<OAuthApiClient> oAuthApiClientProvider;

    public PaymentMethodsManagerImpl_Factory(Provider<OAuthApiClient> provider, Provider<PaymentMethodEnvironment> provider2, Provider<AuthenticationManager> provider3) {
        this.oAuthApiClientProvider = provider;
        this.environmentProvider = provider2;
        this.authenticationManagerProvider = provider3;
    }

    public static PaymentMethodsManagerImpl_Factory create(Provider<OAuthApiClient> provider, Provider<PaymentMethodEnvironment> provider2, Provider<AuthenticationManager> provider3) {
        return new PaymentMethodsManagerImpl_Factory(provider, provider2, provider3);
    }

    public static PaymentMethodsManagerImpl newPaymentMethodsManagerImpl(OAuthApiClient oAuthApiClient, PaymentMethodEnvironment paymentMethodEnvironment, AuthenticationManager authenticationManager) {
        return new PaymentMethodsManagerImpl(oAuthApiClient, paymentMethodEnvironment, authenticationManager);
    }

    public static PaymentMethodsManagerImpl provideInstance(Provider<OAuthApiClient> provider, Provider<PaymentMethodEnvironment> provider2, Provider<AuthenticationManager> provider3) {
        return new PaymentMethodsManagerImpl(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public PaymentMethodsManagerImpl get() {
        return provideInstance(this.oAuthApiClientProvider, this.environmentProvider, this.authenticationManagerProvider);
    }
}
