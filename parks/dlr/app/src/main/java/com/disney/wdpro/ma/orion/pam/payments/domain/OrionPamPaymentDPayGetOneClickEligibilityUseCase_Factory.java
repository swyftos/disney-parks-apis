package com.disney.wdpro.ma.orion.pam.payments.domain;

import androidx.fragment.app.r;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamPaymentDPayGetOneClickEligibilityUseCase_Factory implements e<OrionPamPaymentDPayGetOneClickEligibilityUseCase> {
    private final j<r> activityProvider;
    private final j<PaymentFragment.Checkout> checkoutProvider;

    private OrionPamPaymentDPayGetOneClickEligibilityUseCase_Factory(j<PaymentFragment.Checkout> jVar, j<r> jVar2) {
        this.checkoutProvider = jVar;
        this.activityProvider = jVar2;
    }

    public static OrionPamPaymentDPayGetOneClickEligibilityUseCase_Factory create(j<PaymentFragment.Checkout> jVar, j<r> jVar2) {
        return new OrionPamPaymentDPayGetOneClickEligibilityUseCase_Factory(jVar, jVar2);
    }

    public static OrionPamPaymentDPayGetOneClickEligibilityUseCase newInstance(PaymentFragment.Checkout checkout, r rVar) {
        return new OrionPamPaymentDPayGetOneClickEligibilityUseCase(checkout, rVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamPaymentDPayGetOneClickEligibilityUseCase m134get() {
        return newInstance((PaymentFragment.Checkout) this.checkoutProvider.get(), (r) this.activityProvider.get());
    }
}
