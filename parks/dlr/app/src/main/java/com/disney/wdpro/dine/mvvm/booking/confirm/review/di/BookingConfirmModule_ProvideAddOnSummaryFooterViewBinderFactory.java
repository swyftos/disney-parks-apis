package com.disney.wdpro.dine.mvvm.booking.confirm.review.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryFooterAccessibilityViewBinder;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryFooterViewBinder;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class BookingConfirmModule_ProvideAddOnSummaryFooterViewBinderFactory implements e<c<?, ?>> {
    private final j<AddOnSummaryFooterAccessibilityViewBinder> accessibilityDAProvider;
    private final j<WiredDelegateAdapter<AddOnSummaryFooterViewBinder, AddOnSummaryFooterViewBinder.Model>> addOnSummaryFooterViewBinderProvider;
    private final BookingConfirmModule module;

    private BookingConfirmModule_ProvideAddOnSummaryFooterViewBinderFactory(BookingConfirmModule bookingConfirmModule, j<WiredDelegateAdapter<AddOnSummaryFooterViewBinder, AddOnSummaryFooterViewBinder.Model>> jVar, j<AddOnSummaryFooterAccessibilityViewBinder> jVar2) {
        this.module = bookingConfirmModule;
        this.addOnSummaryFooterViewBinderProvider = jVar;
        this.accessibilityDAProvider = jVar2;
    }

    public static BookingConfirmModule_ProvideAddOnSummaryFooterViewBinderFactory create(BookingConfirmModule bookingConfirmModule, j<WiredDelegateAdapter<AddOnSummaryFooterViewBinder, AddOnSummaryFooterViewBinder.Model>> jVar, j<AddOnSummaryFooterAccessibilityViewBinder> jVar2) {
        return new BookingConfirmModule_ProvideAddOnSummaryFooterViewBinderFactory(bookingConfirmModule, jVar, jVar2);
    }

    public static c<?, ?> provideAddOnSummaryFooterViewBinder(BookingConfirmModule bookingConfirmModule, WiredDelegateAdapter<AddOnSummaryFooterViewBinder, AddOnSummaryFooterViewBinder.Model> wiredDelegateAdapter, AddOnSummaryFooterAccessibilityViewBinder addOnSummaryFooterAccessibilityViewBinder) {
        return (c) i.e(bookingConfirmModule.provideAddOnSummaryFooterViewBinder(wiredDelegateAdapter, addOnSummaryFooterAccessibilityViewBinder));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m155get() {
        return provideAddOnSummaryFooterViewBinder(this.module, (WiredDelegateAdapter) this.addOnSummaryFooterViewBinderProvider.get(), (AddOnSummaryFooterAccessibilityViewBinder) this.accessibilityDAProvider.get());
    }
}
