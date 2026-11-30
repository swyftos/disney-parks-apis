package com.disney.wdpro.paymentsui.viewmodel;

import com.disney.wdpro.paymentsui.manager.PaymentsManager;
import com.squareup.otto.StickyEventBus;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class GiftCardsEntryViewModel_Factory implements jm0.e<GiftCardsEntryViewModel> {
    private final j<StickyEventBus> busProvider;
    private final j<PaymentsManager> paymentsManagerProvider;

    private GiftCardsEntryViewModel_Factory(j<StickyEventBus> jVar, j<PaymentsManager> jVar2) {
        this.busProvider = jVar;
        this.paymentsManagerProvider = jVar2;
    }

    public static GiftCardsEntryViewModel_Factory create(j<StickyEventBus> jVar, j<PaymentsManager> jVar2) {
        return new GiftCardsEntryViewModel_Factory(jVar, jVar2);
    }

    public static GiftCardsEntryViewModel newInstance(StickyEventBus stickyEventBus, PaymentsManager paymentsManager) {
        return new GiftCardsEntryViewModel(stickyEventBus, paymentsManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GiftCardsEntryViewModel m26get() {
        return newInstance((StickyEventBus) this.busProvider.get(), (PaymentsManager) this.paymentsManagerProvider.get());
    }
}
