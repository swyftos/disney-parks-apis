package com.disney.wdpro.hybrid_framework.ui.fragment;

import com.disney.wdpro.support.acp.ACPUtils;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PaymentPopupFragment_MembersInjector implements MembersInjector {
    private final Provider<ACPUtils> acpUtilsProvider;

    public PaymentPopupFragment_MembersInjector(Provider<ACPUtils> provider) {
        this.acpUtilsProvider = provider;
    }

    public static MembersInjector create(Provider<ACPUtils> provider) {
        return new PaymentPopupFragment_MembersInjector(provider);
    }

    public static void injectAcpUtils(PaymentPopupFragment paymentPopupFragment, ACPUtils aCPUtils) {
        paymentPopupFragment.acpUtils = aCPUtils;
    }

    public void injectMembers(PaymentPopupFragment paymentPopupFragment) {
        injectAcpUtils(paymentPopupFragment, this.acpUtilsProvider.get());
    }
}
