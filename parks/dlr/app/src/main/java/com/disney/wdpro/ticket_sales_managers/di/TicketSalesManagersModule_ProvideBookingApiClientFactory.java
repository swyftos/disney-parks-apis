package com.disney.wdpro.ticket_sales_managers.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.BookingApiClient;
import com.disney.wdpro.ticket_sales_managers.TicketSalesBookingApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketSalesManagersModule_ProvideBookingApiClientFactory implements e<BookingApiClient> {
    private final j<TicketSalesBookingApiClientImpl> bookingApiClientProvider;
    private final TicketSalesManagersModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private TicketSalesManagersModule_ProvideBookingApiClientFactory(TicketSalesManagersModule ticketSalesManagersModule, j<ProxyFactory> jVar, j<TicketSalesBookingApiClientImpl> jVar2) {
        this.module = ticketSalesManagersModule;
        this.proxyFactoryProvider = jVar;
        this.bookingApiClientProvider = jVar2;
    }

    public static TicketSalesManagersModule_ProvideBookingApiClientFactory create(TicketSalesManagersModule ticketSalesManagersModule, j<ProxyFactory> jVar, j<TicketSalesBookingApiClientImpl> jVar2) {
        return new TicketSalesManagersModule_ProvideBookingApiClientFactory(ticketSalesManagersModule, jVar, jVar2);
    }

    public static BookingApiClient provideBookingApiClient(TicketSalesManagersModule ticketSalesManagersModule, ProxyFactory proxyFactory, TicketSalesBookingApiClientImpl ticketSalesBookingApiClientImpl) {
        return (BookingApiClient) i.e(ticketSalesManagersModule.provideBookingApiClient(proxyFactory, ticketSalesBookingApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookingApiClient m13get() {
        return provideBookingApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (TicketSalesBookingApiClientImpl) this.bookingApiClientProvider.get());
    }
}
