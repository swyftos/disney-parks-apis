package com.disney.wdpro.dine.mvvm.booking.confirm.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnResourceWrapper;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.AddOnResourceWrapperImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmActivityModule_ProvideAddOnResourceWrapperFactory implements e<AddOnResourceWrapper> {
    private final j<AddOnResourceWrapperImpl> implProvider;
    private final BookingConfirmActivityModule module;

    private BookingConfirmActivityModule_ProvideAddOnResourceWrapperFactory(BookingConfirmActivityModule bookingConfirmActivityModule, j<AddOnResourceWrapperImpl> jVar) {
        this.module = bookingConfirmActivityModule;
        this.implProvider = jVar;
    }

    public static BookingConfirmActivityModule_ProvideAddOnResourceWrapperFactory create(BookingConfirmActivityModule bookingConfirmActivityModule, j<AddOnResourceWrapperImpl> jVar) {
        return new BookingConfirmActivityModule_ProvideAddOnResourceWrapperFactory(bookingConfirmActivityModule, jVar);
    }

    public static AddOnResourceWrapper provideAddOnResourceWrapper(BookingConfirmActivityModule bookingConfirmActivityModule, AddOnResourceWrapperImpl addOnResourceWrapperImpl) {
        return (AddOnResourceWrapper) i.e(bookingConfirmActivityModule.provideAddOnResourceWrapper(addOnResourceWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnResourceWrapper m133get() {
        return provideAddOnResourceWrapper(this.module, (AddOnResourceWrapperImpl) this.implProvider.get());
    }
}
