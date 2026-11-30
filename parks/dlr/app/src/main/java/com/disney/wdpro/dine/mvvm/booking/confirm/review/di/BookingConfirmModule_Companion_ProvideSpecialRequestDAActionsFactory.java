package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmFragment;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmViewModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.SpecialRequestDA;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmModule_Companion_ProvideSpecialRequestDAActionsFactory implements e<SpecialRequestDA.ActionsListener> {
    private final j<k<BookingConfirmViewModel>> factoryProvider;
    private final j<BookingConfirmFragment> fragmentProvider;

    private BookingConfirmModule_Companion_ProvideSpecialRequestDAActionsFactory(j<BookingConfirmFragment> jVar, j<k<BookingConfirmViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static BookingConfirmModule_Companion_ProvideSpecialRequestDAActionsFactory create(j<BookingConfirmFragment> jVar, j<k<BookingConfirmViewModel>> jVar2) {
        return new BookingConfirmModule_Companion_ProvideSpecialRequestDAActionsFactory(jVar, jVar2);
    }

    public static SpecialRequestDA.ActionsListener provideSpecialRequestDAActions(BookingConfirmFragment bookingConfirmFragment, k<BookingConfirmViewModel> kVar) {
        return (SpecialRequestDA.ActionsListener) i.e(BookingConfirmModule.INSTANCE.provideSpecialRequestDAActions(bookingConfirmFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialRequestDA.ActionsListener m154get() {
        return provideSpecialRequestDAActions((BookingConfirmFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
