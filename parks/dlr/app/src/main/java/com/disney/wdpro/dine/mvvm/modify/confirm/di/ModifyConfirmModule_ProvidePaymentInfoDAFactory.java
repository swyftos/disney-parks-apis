package com.disney.wdpro.dine.mvvm.modify.confirm.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.PaymentInfoAccessibilityDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.PaymentInfoDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyConfirmModule_ProvidePaymentInfoDAFactory implements e<c<?, ?>> {
    private final j<PaymentInfoAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final ModifyConfirmModule module;
    private final j<PaymentInfoDA> paymentInfoDAProvider;

    private ModifyConfirmModule_ProvidePaymentInfoDAFactory(ModifyConfirmModule modifyConfirmModule, j<PaymentInfoDA> jVar, j<PaymentInfoAccessibilityDA> jVar2) {
        this.module = modifyConfirmModule;
        this.paymentInfoDAProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static ModifyConfirmModule_ProvidePaymentInfoDAFactory create(ModifyConfirmModule modifyConfirmModule, j<PaymentInfoDA> jVar, j<PaymentInfoAccessibilityDA> jVar2) {
        return new ModifyConfirmModule_ProvidePaymentInfoDAFactory(modifyConfirmModule, jVar, jVar2);
    }

    public static c<?, ?> providePaymentInfoDA(ModifyConfirmModule modifyConfirmModule, PaymentInfoDA paymentInfoDA, PaymentInfoAccessibilityDA paymentInfoAccessibilityDA) {
        return (c) i.e(modifyConfirmModule.providePaymentInfoDA(paymentInfoDA, paymentInfoAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m315get() {
        return providePaymentInfoDA(this.module, (PaymentInfoDA) this.paymentInfoDAProvider.get(), (PaymentInfoAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
