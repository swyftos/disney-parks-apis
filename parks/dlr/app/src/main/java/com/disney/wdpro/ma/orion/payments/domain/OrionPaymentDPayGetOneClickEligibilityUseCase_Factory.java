package com.disney.wdpro.ma.orion.payments.domain;

import androidx.fragment.app.r;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionPaymentDPayGetOneClickEligibilityUseCase_Factory implements e<OrionPaymentDPayGetOneClickEligibilityUseCase> {
    private final j<r> activityProvider;
    private final j<PaymentFragment.Checkout> checkoutProvider;

    private OrionPaymentDPayGetOneClickEligibilityUseCase_Factory(j<PaymentFragment.Checkout> jVar, j<r> jVar2) {
        this.checkoutProvider = jVar;
        this.activityProvider = jVar2;
    }

    public static OrionPaymentDPayGetOneClickEligibilityUseCase_Factory create(j<PaymentFragment.Checkout> jVar, j<r> jVar2) {
        return new OrionPaymentDPayGetOneClickEligibilityUseCase_Factory(jVar, jVar2);
    }

    public static OrionPaymentDPayGetOneClickEligibilityUseCase newInstance(PaymentFragment.Checkout checkout, r rVar) {
        return new OrionPaymentDPayGetOneClickEligibilityUseCase(checkout, rVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentDPayGetOneClickEligibilityUseCase m12get() {
        return newInstance((PaymentFragment.Checkout) this.checkoutProvider.get(), (r) this.activityProvider.get());
    }
}
