package com.disney.wdpro.dine.mvvm.booking.confirm.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.BookingConfirmActivity;
import com.disney.wdpro.dine.mvvm.common.navigation.NavigatorProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmActivityModule_Companion_ProvideNavigatorProviderFactory implements e<NavigatorProvider> {
    private final j<BookingConfirmActivity> activityProvider;

    private BookingConfirmActivityModule_Companion_ProvideNavigatorProviderFactory(j<BookingConfirmActivity> jVar) {
        this.activityProvider = jVar;
    }

    public static BookingConfirmActivityModule_Companion_ProvideNavigatorProviderFactory create(j<BookingConfirmActivity> jVar) {
        return new BookingConfirmActivityModule_Companion_ProvideNavigatorProviderFactory(jVar);
    }

    public static NavigatorProvider provideNavigatorProvider(BookingConfirmActivity bookingConfirmActivity) {
        return (NavigatorProvider) i.e(BookingConfirmActivityModule.INSTANCE.provideNavigatorProvider(bookingConfirmActivity));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigatorProvider m131get() {
        return provideNavigatorProvider((BookingConfirmActivity) this.activityProvider.get());
    }
}
