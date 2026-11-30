package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmFragment;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmViewModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.PaymentInfoDA;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmModule_Companion_ProvidePaymentInfoDAActionsFactory implements e<PaymentInfoDA.ActionsListener> {
    private final j<k<BookingConfirmViewModel>> factoryProvider;
    private final j<BookingConfirmFragment> fragmentProvider;

    private BookingConfirmModule_Companion_ProvidePaymentInfoDAActionsFactory(j<BookingConfirmFragment> jVar, j<k<BookingConfirmViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static BookingConfirmModule_Companion_ProvidePaymentInfoDAActionsFactory create(j<BookingConfirmFragment> jVar, j<k<BookingConfirmViewModel>> jVar2) {
        return new BookingConfirmModule_Companion_ProvidePaymentInfoDAActionsFactory(jVar, jVar2);
    }

    public static PaymentInfoDA.ActionsListener providePaymentInfoDAActions(BookingConfirmFragment bookingConfirmFragment, k<BookingConfirmViewModel> kVar) {
        return (PaymentInfoDA.ActionsListener) i.e(BookingConfirmModule.INSTANCE.providePaymentInfoDAActions(bookingConfirmFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentInfoDA.ActionsListener m153get() {
        return providePaymentInfoDAActions((BookingConfirmFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
