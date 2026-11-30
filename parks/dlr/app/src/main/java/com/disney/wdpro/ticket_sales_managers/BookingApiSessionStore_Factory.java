package com.disney.wdpro.ticket_sales_managers;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class BookingApiSessionStore_Factory implements e<BookingApiSessionStore> {
    private final j<Context> appContextProvider;

    private BookingApiSessionStore_Factory(j<Context> jVar) {
        this.appContextProvider = jVar;
    }

    public static BookingApiSessionStore_Factory create(j<Context> jVar) {
        return new BookingApiSessionStore_Factory(jVar);
    }

    public static BookingApiSessionStore newInstance(Context context) {
        return new BookingApiSessionStore(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookingApiSessionStore m0get() {
        return newInstance((Context) this.appContextProvider.get());
    }
}
