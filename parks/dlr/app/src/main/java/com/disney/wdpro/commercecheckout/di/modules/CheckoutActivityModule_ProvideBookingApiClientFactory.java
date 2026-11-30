package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.bookingservices.api.BookingApiClient;
import com.disney.wdpro.bookingservices.api.BookingApiClientImpl;
import com.disney.wdpro.midichlorian.ProxyFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CheckoutActivityModule_ProvideBookingApiClientFactory implements e<BookingApiClient> {
    private final j<BookingApiClientImpl> bookingApiClientProvider;
    private final CheckoutActivityModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private CheckoutActivityModule_ProvideBookingApiClientFactory(CheckoutActivityModule checkoutActivityModule, j<ProxyFactory> jVar, j<BookingApiClientImpl> jVar2) {
        this.module = checkoutActivityModule;
        this.proxyFactoryProvider = jVar;
        this.bookingApiClientProvider = jVar2;
    }

    public static CheckoutActivityModule_ProvideBookingApiClientFactory create(CheckoutActivityModule checkoutActivityModule, j<ProxyFactory> jVar, j<BookingApiClientImpl> jVar2) {
        return new CheckoutActivityModule_ProvideBookingApiClientFactory(checkoutActivityModule, jVar, jVar2);
    }

    public static BookingApiClient provideBookingApiClient(CheckoutActivityModule checkoutActivityModule, ProxyFactory proxyFactory, BookingApiClientImpl bookingApiClientImpl) {
        return (BookingApiClient) i.e(checkoutActivityModule.provideBookingApiClient(proxyFactory, bookingApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookingApiClient m7get() {
        return provideBookingApiClient(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (BookingApiClientImpl) this.bookingApiClientProvider.get());
    }
}
