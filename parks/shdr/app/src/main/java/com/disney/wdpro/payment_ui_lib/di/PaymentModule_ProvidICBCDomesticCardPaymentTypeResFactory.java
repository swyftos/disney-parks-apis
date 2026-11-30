package com.disney.wdpro.payment_ui_lib.di;

import com.disney.wdpro.base_payment_lib.PaymentTypeRes;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PaymentModule_ProvidICBCDomesticCardPaymentTypeResFactory implements Factory {
    private final PaymentModule module;

    public PaymentModule_ProvidICBCDomesticCardPaymentTypeResFactory(PaymentModule paymentModule) {
        this.module = paymentModule;
    }

    public static PaymentModule_ProvidICBCDomesticCardPaymentTypeResFactory create(PaymentModule paymentModule) {
        return new PaymentModule_ProvidICBCDomesticCardPaymentTypeResFactory(paymentModule);
    }

    public static PaymentTypeRes provideInstance(PaymentModule paymentModule) {
        return proxyProvidICBCDomesticCardPaymentTypeRes(paymentModule);
    }

    public static PaymentTypeRes proxyProvidICBCDomesticCardPaymentTypeRes(PaymentModule paymentModule) {
        return (PaymentTypeRes) Preconditions.checkNotNull(paymentModule.providICBCDomesticCardPaymentTypeRes(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public PaymentTypeRes get() {
        return provideInstance(this.module);
    }
}
