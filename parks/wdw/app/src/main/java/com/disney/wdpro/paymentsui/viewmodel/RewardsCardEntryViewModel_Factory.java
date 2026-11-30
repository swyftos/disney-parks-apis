package com.disney.wdpro.paymentsui.viewmodel;

import com.disney.wdpro.paymentsui.manager.PaymentsManager;
import com.squareup.otto.StickyEventBus;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class RewardsCardEntryViewModel_Factory implements jm0.e<RewardsCardEntryViewModel> {
    private final j<StickyEventBus> busProvider;
    private final j<PaymentsManager> paymentsManagerProvider;

    private RewardsCardEntryViewModel_Factory(j<StickyEventBus> jVar, j<PaymentsManager> jVar2) {
        this.busProvider = jVar;
        this.paymentsManagerProvider = jVar2;
    }

    public static RewardsCardEntryViewModel_Factory create(j<StickyEventBus> jVar, j<PaymentsManager> jVar2) {
        return new RewardsCardEntryViewModel_Factory(jVar, jVar2);
    }

    public static RewardsCardEntryViewModel newInstance(StickyEventBus stickyEventBus, PaymentsManager paymentsManager) {
        return new RewardsCardEntryViewModel(stickyEventBus, paymentsManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RewardsCardEntryViewModel m28get() {
        return newInstance((StickyEventBus) this.busProvider.get(), (PaymentsManager) this.paymentsManagerProvider.get());
    }
}
