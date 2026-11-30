package com.disney.wdpro.dine.mvvm.booking.confirm.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.BookingConfirmActivity;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.dine.header.HeaderViewModel;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmActivityModule_Companion_ProvideHeaderActionsFactory implements e<HeaderActions> {
    private final j<BookingConfirmActivity> activityProvider;
    private final j<k<HeaderViewModel>> factoryProvider;

    private BookingConfirmActivityModule_Companion_ProvideHeaderActionsFactory(j<BookingConfirmActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        this.activityProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static BookingConfirmActivityModule_Companion_ProvideHeaderActionsFactory create(j<BookingConfirmActivity> jVar, j<k<HeaderViewModel>> jVar2) {
        return new BookingConfirmActivityModule_Companion_ProvideHeaderActionsFactory(jVar, jVar2);
    }

    public static HeaderActions provideHeaderActions(BookingConfirmActivity bookingConfirmActivity, k<HeaderViewModel> kVar) {
        return (HeaderActions) i.e(BookingConfirmActivityModule.INSTANCE.provideHeaderActions(bookingConfirmActivity, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HeaderActions m130get() {
        return provideHeaderActions((BookingConfirmActivity) this.activityProvider.get(), (k) this.factoryProvider.get());
    }
}
