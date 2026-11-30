package com.disney.wdpro.dine.mvvm.booking.di;

import com.disney.wdpro.dine.mvvm.booking.BookingFlowNavigator;
import com.disney.wdpro.dine.mvvm.booking.search.SearchNavigateActions;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class DineSearchActivityModule_ProvideSearchNavigateActionsFactory implements e<SearchNavigateActions> {
    private final j<BookingFlowNavigator> bookingFlowNavigatorProvider;
    private final DineSearchActivityModule module;

    private DineSearchActivityModule_ProvideSearchNavigateActionsFactory(DineSearchActivityModule dineSearchActivityModule, j<BookingFlowNavigator> jVar) {
        this.module = dineSearchActivityModule;
        this.bookingFlowNavigatorProvider = jVar;
    }

    public static DineSearchActivityModule_ProvideSearchNavigateActionsFactory create(DineSearchActivityModule dineSearchActivityModule, j<BookingFlowNavigator> jVar) {
        return new DineSearchActivityModule_ProvideSearchNavigateActionsFactory(dineSearchActivityModule, jVar);
    }

    public static SearchNavigateActions provideSearchNavigateActions(DineSearchActivityModule dineSearchActivityModule, BookingFlowNavigator bookingFlowNavigator) {
        return (SearchNavigateActions) i.e(dineSearchActivityModule.provideSearchNavigateActions(bookingFlowNavigator));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SearchNavigateActions m243get() {
        return provideSearchNavigateActions(this.module, (BookingFlowNavigator) this.bookingFlowNavigatorProvider.get());
    }
}
