package com.disney.wdpro.my_plans_ui.ui.view;

import com.disney.wdpro.analytics.k;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class BookEECCTA_Factory implements tk0.e<BookEECCTA> {
    private final j<k> analyticsHelperProvider;
    private final j<BookEECCTA.BookEECCTAANavigationEntry> bookEECCTAANavigationEntryProvider;

    private BookEECCTA_Factory(j<BookEECCTA.BookEECCTAANavigationEntry> jVar, j<k> jVar2) {
        this.bookEECCTAANavigationEntryProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static BookEECCTA_Factory create(j<BookEECCTA.BookEECCTAANavigationEntry> jVar, j<k> jVar2) {
        return new BookEECCTA_Factory(jVar, jVar2);
    }

    public static BookEECCTA newInstance(BookEECCTA.BookEECCTAANavigationEntry bookEECCTAANavigationEntry, k kVar) {
        return new BookEECCTA(bookEECCTAANavigationEntry, kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookEECCTA m276get() {
        return newInstance((BookEECCTA.BookEECCTAANavigationEntry) this.bookEECCTAANavigationEntryProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
