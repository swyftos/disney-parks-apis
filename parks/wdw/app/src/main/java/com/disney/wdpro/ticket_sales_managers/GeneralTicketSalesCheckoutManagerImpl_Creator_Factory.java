package com.disney.wdpro.ticket_sales_managers;

import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.BookingApiClient;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes13.dex */
public final class GeneralTicketSalesCheckoutManagerImpl_Creator_Factory implements e<GeneralTicketSalesCheckoutManagerImpl.Creator> {
    private final j<BookingApiClient> bookingApiClientProvider;

    private GeneralTicketSalesCheckoutManagerImpl_Creator_Factory(j<BookingApiClient> jVar) {
        this.bookingApiClientProvider = jVar;
    }

    public static GeneralTicketSalesCheckoutManagerImpl_Creator_Factory create(j<BookingApiClient> jVar) {
        return new GeneralTicketSalesCheckoutManagerImpl_Creator_Factory(jVar);
    }

    public static GeneralTicketSalesCheckoutManagerImpl.Creator newInstance(BookingApiClient bookingApiClient) {
        return new GeneralTicketSalesCheckoutManagerImpl.Creator(bookingApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeneralTicketSalesCheckoutManagerImpl.Creator m26get() {
        return newInstance((BookingApiClient) this.bookingApiClientProvider.get());
    }
}
