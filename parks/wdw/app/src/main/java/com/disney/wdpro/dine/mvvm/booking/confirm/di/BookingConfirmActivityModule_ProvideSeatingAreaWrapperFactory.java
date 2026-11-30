package com.disney.wdpro.dine.mvvm.booking.confirm.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaWrapper;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaWrapperImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class BookingConfirmActivityModule_ProvideSeatingAreaWrapperFactory implements e<SeatingAreaWrapper> {
    private final j<SeatingAreaWrapperImpl> implProvider;
    private final BookingConfirmActivityModule module;

    private BookingConfirmActivityModule_ProvideSeatingAreaWrapperFactory(BookingConfirmActivityModule bookingConfirmActivityModule, j<SeatingAreaWrapperImpl> jVar) {
        this.module = bookingConfirmActivityModule;
        this.implProvider = jVar;
    }

    public static BookingConfirmActivityModule_ProvideSeatingAreaWrapperFactory create(BookingConfirmActivityModule bookingConfirmActivityModule, j<SeatingAreaWrapperImpl> jVar) {
        return new BookingConfirmActivityModule_ProvideSeatingAreaWrapperFactory(bookingConfirmActivityModule, jVar);
    }

    public static SeatingAreaWrapper provideSeatingAreaWrapper(BookingConfirmActivityModule bookingConfirmActivityModule, SeatingAreaWrapperImpl seatingAreaWrapperImpl) {
        return (SeatingAreaWrapper) i.e(bookingConfirmActivityModule.provideSeatingAreaWrapper(seatingAreaWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SeatingAreaWrapper m178get() {
        return provideSeatingAreaWrapper(this.module, (SeatingAreaWrapperImpl) this.implProvider.get());
    }
}
