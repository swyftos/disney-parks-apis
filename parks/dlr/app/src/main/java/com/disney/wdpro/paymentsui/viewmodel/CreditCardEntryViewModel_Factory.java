package com.disney.wdpro.paymentsui.viewmodel;

import com.disney.wdpro.paymentsui.manager.PaymentsManager;
import com.squareup.otto.StickyEventBus;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class CreditCardEntryViewModel_Factory implements tk0.e<CreditCardEntryViewModel> {
    private final j<StickyEventBus> busProvider;
    private final j<PaymentsManager> paymentsManagerProvider;

    private CreditCardEntryViewModel_Factory(j<StickyEventBus> jVar, j<PaymentsManager> jVar2) {
        this.busProvider = jVar;
        this.paymentsManagerProvider = jVar2;
    }

    public static CreditCardEntryViewModel_Factory create(j<StickyEventBus> jVar, j<PaymentsManager> jVar2) {
        return new CreditCardEntryViewModel_Factory(jVar, jVar2);
    }

    public static CreditCardEntryViewModel newInstance(StickyEventBus stickyEventBus, PaymentsManager paymentsManager) {
        return new CreditCardEntryViewModel(stickyEventBus, paymentsManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CreditCardEntryViewModel m25get() {
        return newInstance((StickyEventBus) this.busProvider.get(), (PaymentsManager) this.paymentsManagerProvider.get());
    }
}
