package com.disney.wdpro.dine.mvvm.reservation.detail.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.ReceiptEntryDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public c<?, ?> m494get() {
        return provideReceiptEntryDA(this.module, (ReceiptEntryDA) this.receiptEntryDAProvider.get());
    }
}
