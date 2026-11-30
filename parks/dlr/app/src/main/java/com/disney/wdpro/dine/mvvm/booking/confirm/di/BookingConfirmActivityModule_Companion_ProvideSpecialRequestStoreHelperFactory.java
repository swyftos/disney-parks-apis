package com.disney.wdpro.dine.mvvm.booking.confirm.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.BookingConfirmActivity;
import com.disney.wdpro.dine.mvvm.booking.confirm.BookingConfirmActivityViewModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.SpecialRequestStoreHelper;
import com.disney.wdpro.fnb.commons.k;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmActivityModule_Companion_ProvideSpecialRequestStoreHelperFactory implements e<SpecialRequestStoreHelper> {
    private final j<BookingConfirmActivity> activityProvider;
    private final j<k<BookingConfirmActivityViewModel>> factoryProvider;

    private BookingConfirmActivityModule_Companion_ProvideSpecialRequestStoreHelperFactory(j<BookingConfirmActivity> jVar, j<k<BookingConfirmActivityViewModel>> jVar2) {
        this.activityProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static BookingConfirmActivityModule_Companion_ProvideSpecialRequestStoreHelperFactory create(j<BookingConfirmActivity> jVar, j<k<BookingConfirmActivityViewModel>> jVar2) {
        return new BookingConfirmActivityModule_Companion_ProvideSpecialRequestStoreHelperFactory(jVar, jVar2);
    }

    public static SpecialRequestStoreHelper provideSpecialRequestStoreHelper(BookingConfirmActivity bookingConfirmActivity, k<BookingConfirmActivityViewModel> kVar) {
        return (SpecialRequestStoreHelper) i.e(BookingConfirmActivityModule.INSTANCE.provideSpecialRequestStoreHelper(bookingConfirmActivity, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialRequestStoreHelper m132get() {
        return provideSpecialRequestStoreHelper((BookingConfirmActivity) this.activityProvider.get(), (k) this.factoryProvider.get());
    }
}
