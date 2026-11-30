package com.disney.wdpro.ticket_sales_managers.di;

import com.disney.wdpro.commons.j;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.BookingApiClient;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.ListServiceApiClient;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.ListServiceApiClientImpl;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.ServiceBaseUrlApiClient;
import com.disney.wdpro.ticket_sales_managers.GeneralTicketSalesCheckoutManager;
import com.disney.wdpro.ticket_sales_managers.GeneralTicketSalesCheckoutManagerImpl;
import com.disney.wdpro.ticket_sales_managers.MaxPassManager;
import com.disney.wdpro.ticket_sales_managers.MaxPassManagerImpl;
import com.disney.wdpro.ticket_sales_managers.TicketSalesBookingApiClientImpl;
import com.disney.wdpro.ticket_sales_managers.TicketSalesFragmentDataManager;
import com.disney.wdpro.ticket_sales_managers.TicketSalesFragmentDataManagerImpl;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class TicketSalesManagersModule {
    @Singleton
    BookingApiClient provideBookingApiClient(ProxyFactory proxyFactory, TicketSalesBookingApiClientImpl ticketSalesBookingApiClientImpl) {
        return (BookingApiClient) proxyFactory.createProxy(ticketSalesBookingApiClientImpl);
    }

    @Singleton
    GeneralTicketSalesCheckoutManager provideGeneralTicketSalesCheckoutManager(ProxyFactory proxyFactory, GeneralTicketSalesCheckoutManagerImpl generalTicketSalesCheckoutManagerImpl) {
        return (GeneralTicketSalesCheckoutManager) proxyFactory.createProxy(generalTicketSalesCheckoutManagerImpl);
    }

    @Singleton
    ListServiceApiClient provideListServiceApiClient(ProxyFactory proxyFactory, ListServiceApiClientImpl listServiceApiClientImpl) {
        return (ListServiceApiClient) proxyFactory.createProxy(listServiceApiClientImpl);
    }

    @Singleton
    MaxPassManager provideMaxPassManager(ProxyFactory proxyFactory, MaxPassManagerImpl maxPassManagerImpl) {
        return (MaxPassManager) proxyFactory.createProxy(maxPassManagerImpl);
    }

    @Singleton
    ServiceBaseUrlApiClient provideServiceBaseUrlApiClient(j jVar) {
        return new ServiceBaseUrlApiClient(jVar.getServiceBaseUrl());
    }

    @Singleton
    TicketSalesFragmentDataManager provideTicketSalesFragmentManager(ProxyFactory proxyFactory, TicketSalesFragmentDataManagerImpl ticketSalesFragmentDataManagerImpl) {
        return (TicketSalesFragmentDataManager) proxyFactory.createProxy(ticketSalesFragmentDataManagerImpl);
    }
}
