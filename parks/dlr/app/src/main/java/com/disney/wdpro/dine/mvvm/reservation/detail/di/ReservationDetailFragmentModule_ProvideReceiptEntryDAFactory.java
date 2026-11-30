package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.ReceiptEntryDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReservationDetailFragmentModule_ProvideReceiptEntryDAFactory implements e<c<?, ?>> {
    private final ReservationDetailFragmentModule module;
    private final j<ReceiptEntryDA> receiptEntryDAProvider;

    private ReservationDetailFragmentModule_ProvideReceiptEntryDAFactory(ReservationDetailFragmentModule reservationDetailFragmentModule, j<ReceiptEntryDA> jVar) {
        this.module = reservationDetailFragmentModule;
        this.receiptEntryDAProvider = jVar;
    }

    public static ReservationDetailFragmentModule_ProvideReceiptEntryDAFactory create(ReservationDetailFragmentModule reservationDetailFragmentModule, j<ReceiptEntryDA> jVar) {
        return new ReservationDetailFragmentModule_ProvideReceiptEntryDAFactory(reservationDetailFragmentModule, jVar);
    }

    public static c<?, ?> provideReceiptEntryDA(ReservationDetailFragmentModule reservationDetailFragmentModule, ReceiptEntryDA receiptEntryDA) {
        return (c) i.e(reservationDetailFragmentModule.provideReceiptEntryDA(receiptEntryDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m419get() {
        return provideReceiptEntryDA(this.module, (ReceiptEntryDA) this.receiptEntryDAProvider.get());
    }
}
