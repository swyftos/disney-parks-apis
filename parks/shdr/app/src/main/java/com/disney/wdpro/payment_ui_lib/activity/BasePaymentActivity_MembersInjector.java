package com.disney.wdpro.payment_ui_lib.activity;

import com.disney.wdpro.payment_ui_lib.PaymentConfiguration;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class BasePaymentActivity_MembersInjector implements MembersInjector {
    private final Provider<PaymentConfiguration> configurationProvider;

    public BasePaymentActivity_MembersInjector(Provider<PaymentConfiguration> provider) {
        this.configurationProvider = provider;
    }

    public static MembersInjector create(Provider<PaymentConfiguration> provider) {
        return new BasePaymentActivity_MembersInjector(provider);
    }

    public static void injectConfiguration(BasePaymentActivity basePaymentActivity, PaymentConfiguration paymentConfiguration) {
        basePaymentActivity.configuration = paymentConfiguration;
    }

    public void injectMembers(BasePaymentActivity basePaymentActivity) {
        injectConfiguration(basePaymentActivity, this.configurationProvider.get());
    }
}
