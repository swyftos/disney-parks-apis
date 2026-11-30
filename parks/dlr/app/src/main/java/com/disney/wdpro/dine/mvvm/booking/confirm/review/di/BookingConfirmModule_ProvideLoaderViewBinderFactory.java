package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.LoaderViewBinder;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmModule_ProvideLoaderViewBinderFactory implements e<c<?, ?>> {
    private final j<WiredDelegateAdapter<LoaderViewBinder, LoaderViewBinder.LoaderRecyclerModel>> delegateAdapterProvider;
    private final BookingConfirmModule module;

    private BookingConfirmModule_ProvideLoaderViewBinderFactory(BookingConfirmModule bookingConfirmModule, j<WiredDelegateAdapter<LoaderViewBinder, LoaderViewBinder.LoaderRecyclerModel>> jVar) {
        this.module = bookingConfirmModule;
        this.delegateAdapterProvider = jVar;
    }

    public static BookingConfirmModule_ProvideLoaderViewBinderFactory create(BookingConfirmModule bookingConfirmModule, j<WiredDelegateAdapter<LoaderViewBinder, LoaderViewBinder.LoaderRecyclerModel>> jVar) {
        return new BookingConfirmModule_ProvideLoaderViewBinderFactory(bookingConfirmModule, jVar);
    }

    public static c<?, ?> provideLoaderViewBinder(BookingConfirmModule bookingConfirmModule, WiredDelegateAdapter<LoaderViewBinder, LoaderViewBinder.LoaderRecyclerModel> wiredDelegateAdapter) {
        return (c) i.e(bookingConfirmModule.provideLoaderViewBinder(wiredDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m169get() {
        return provideLoaderViewBinder(this.module, (WiredDelegateAdapter) this.delegateAdapterProvider.get());
    }
}
