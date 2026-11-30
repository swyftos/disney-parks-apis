package com.disney.wdpro.paymentsui.viewmodel;

import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.disney.wdpro.paymentsui.manager.PaymentsManager;
import com.squareup.otto.StickyEventBus;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class PaymentViewModel_Factory implements tk0.e<PaymentViewModel> {
    private final j<StickyEventBus> busProvider;
    private final j<PaymentsEnvironment> envProvider;
    private final j<PaymentsManager> paymentsManagerProvider;

    private PaymentViewModel_Factory(j<StickyEventBus> jVar, j<PaymentsManager> jVar2, j<PaymentsEnvironment> jVar3) {
        this.busProvider = jVar;
        this.paymentsManagerProvider = jVar2;
        this.envProvider = jVar3;
    }

    public static PaymentViewModel_Factory create(j<StickyEventBus> jVar, j<PaymentsManager> jVar2, j<PaymentsEnvironment> jVar3) {
        return new PaymentViewModel_Factory(jVar, jVar2, jVar3);
    }

    public static PaymentViewModel newInstance(StickyEventBus stickyEventBus, PaymentsManager paymentsManager, PaymentsEnvironment paymentsEnvironment) {
        return new PaymentViewModel(stickyEventBus, paymentsManager, paymentsEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentViewModel m27get() {
        return newInstance((StickyEventBus) this.busProvider.get(), (PaymentsManager) this.paymentsManagerProvider.get(), (PaymentsEnvironment) this.envProvider.get());
    }
}
