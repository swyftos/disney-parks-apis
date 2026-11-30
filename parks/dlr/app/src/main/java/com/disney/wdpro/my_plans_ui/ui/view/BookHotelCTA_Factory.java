package com.disney.wdpro.my_plans_ui.ui.view;

import com.disney.wdpro.analytics.k;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class BookHotelCTA_Factory implements tk0.e<BookHotelCTA> {
    private final j<k> analyticsHelperProvider;
    private final j<BookHotelCTA.BookHotelCTANavigationEntry> bookHotelCTANavigationEntryProvider;

    private BookHotelCTA_Factory(j<BookHotelCTA.BookHotelCTANavigationEntry> jVar, j<k> jVar2) {
        this.bookHotelCTANavigationEntryProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static BookHotelCTA_Factory create(j<BookHotelCTA.BookHotelCTANavigationEntry> jVar, j<k> jVar2) {
        return new BookHotelCTA_Factory(jVar, jVar2);
    }

    public static BookHotelCTA newInstance(BookHotelCTA.BookHotelCTANavigationEntry bookHotelCTANavigationEntry, k kVar) {
        return new BookHotelCTA(bookHotelCTANavigationEntry, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookHotelCTA m277get() {
        return newInstance((BookHotelCTA.BookHotelCTANavigationEntry) this.bookHotelCTANavigationEntryProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
