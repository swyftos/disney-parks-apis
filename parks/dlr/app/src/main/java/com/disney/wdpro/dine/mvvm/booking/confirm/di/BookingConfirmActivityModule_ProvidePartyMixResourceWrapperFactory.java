package com.disney.wdpro.dine.mvvm.booking.confirm.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.partymix.PartyMixResourceWrapper;
import com.disney.wdpro.dine.mvvm.booking.confirm.partymix.PartyMixResourceWrapperImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmActivityModule_ProvidePartyMixResourceWrapperFactory implements e<PartyMixResourceWrapper> {
    private final j<PartyMixResourceWrapperImpl> implProvider;
    private final BookingConfirmActivityModule module;

    private BookingConfirmActivityModule_ProvidePartyMixResourceWrapperFactory(BookingConfirmActivityModule bookingConfirmActivityModule, j<PartyMixResourceWrapperImpl> jVar) {
        this.module = bookingConfirmActivityModule;
        this.implProvider = jVar;
    }

    public static BookingConfirmActivityModule_ProvidePartyMixResourceWrapperFactory create(BookingConfirmActivityModule bookingConfirmActivityModule, j<PartyMixResourceWrapperImpl> jVar) {
        return new BookingConfirmActivityModule_ProvidePartyMixResourceWrapperFactory(bookingConfirmActivityModule, jVar);
    }

    public static PartyMixResourceWrapper providePartyMixResourceWrapper(BookingConfirmActivityModule bookingConfirmActivityModule, PartyMixResourceWrapperImpl partyMixResourceWrapperImpl) {
        return (PartyMixResourceWrapper) i.e(bookingConfirmActivityModule.providePartyMixResourceWrapper(partyMixResourceWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartyMixResourceWrapper m137get() {
        return providePartyMixResourceWrapper(this.module, (PartyMixResourceWrapperImpl) this.implProvider.get());
    }
}
