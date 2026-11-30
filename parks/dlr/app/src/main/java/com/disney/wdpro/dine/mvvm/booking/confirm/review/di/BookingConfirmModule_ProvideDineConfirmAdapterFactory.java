package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.DineConfirmAdapter;
import java.util.Map;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmModule_ProvideDineConfirmAdapterFactory implements e<DineConfirmAdapter> {
    private final j<Map<Integer, c<?, ?>>> mapProvider;
    private final BookingConfirmModule module;

    private BookingConfirmModule_ProvideDineConfirmAdapterFactory(BookingConfirmModule bookingConfirmModule, j<Map<Integer, c<?, ?>>> jVar) {
        this.module = bookingConfirmModule;
        this.mapProvider = jVar;
    }

    public static BookingConfirmModule_ProvideDineConfirmAdapterFactory create(BookingConfirmModule bookingConfirmModule, j<Map<Integer, c<?, ?>>> jVar) {
        return new BookingConfirmModule_ProvideDineConfirmAdapterFactory(bookingConfirmModule, jVar);
    }

    public static DineConfirmAdapter provideDineConfirmAdapter(BookingConfirmModule bookingConfirmModule, Map<Integer, c<?, ?>> map) {
        return (DineConfirmAdapter) i.e(bookingConfirmModule.provideDineConfirmAdapter(map));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineConfirmAdapter m161get() {
        return provideDineConfirmAdapter(this.module, (Map) this.mapProvider.get());
    }
}
