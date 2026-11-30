package com.disney.wdpro.ticket_sales_managers;

import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.BookingApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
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
    public GeneralTicketSalesCheckoutManagerImpl.Creator m3get() {
        return newInstance((BookingApiClient) this.bookingApiClientProvider.get());
    }
}
