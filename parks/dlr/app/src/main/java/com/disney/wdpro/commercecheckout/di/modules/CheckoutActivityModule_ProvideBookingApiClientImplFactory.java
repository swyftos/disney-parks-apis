package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.bookingservices.api.BookingApiClientImpl;
import com.disney.wdpro.bookingservices.dto.factory.ExpressCheckoutRequestDtoFactory;
import com.disney.wdpro.bookingservices.model.CommerceCheckoutEnvironment;
import com.disney.wdpro.bookingservices.model.factory.CreateOrderModelFactory;
import com.disney.wdpro.bookingservices.model.factory.ExpressCheckoutModelFactory;
import com.disney.wdpro.bookingservices.utils.ServiceDateFormatter;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.y;
import com.google.gson.Gson;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CheckoutActivityModule_ProvideBookingApiClientImplFactory implements e<BookingApiClientImpl> {
    private final j<CommerceCheckoutEnvironment> commerceCheckoutEnvironmentProvider;
    private final j<o> crashHelperProvider;
    private final j<CreateOrderModelFactory> createOrderModelFactoryProvider;
    private final j<ExpressCheckoutModelFactory> expressCheckoutModelFactoryProvider;
    private final j<ExpressCheckoutRequestDtoFactory> expressCheckoutRequestDtoFactoryProvider;
    private final j<Gson> gsonProvider;
    private final j<y> httpApiClientProvider;
    private final CheckoutActivityModule module;
    private final j<n> parkAppConfigurationProvider;
    private final j<ServiceDateFormatter> serviceDateFormatterProvider;

    private CheckoutActivityModule_ProvideBookingApiClientImplFactory(CheckoutActivityModule checkoutActivityModule, j<y> jVar, j<CommerceCheckoutEnvironment> jVar2, j<n> jVar3, j<ExpressCheckoutRequestDtoFactory> jVar4, j<ServiceDateFormatter> jVar5, j<CreateOrderModelFactory> jVar6, j<ExpressCheckoutModelFactory> jVar7, j<Gson> jVar8, j<o> jVar9) {
        this.module = checkoutActivityModule;
        this.httpApiClientProvider = jVar;
        this.commerceCheckoutEnvironmentProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
        this.expressCheckoutRequestDtoFactoryProvider = jVar4;
        this.serviceDateFormatterProvider = jVar5;
        this.createOrderModelFactoryProvider = jVar6;
        this.expressCheckoutModelFactoryProvider = jVar7;
        this.gsonProvider = jVar8;
        this.crashHelperProvider = jVar9;
    }

    public static CheckoutActivityModule_ProvideBookingApiClientImplFactory create(CheckoutActivityModule checkoutActivityModule, j<y> jVar, j<CommerceCheckoutEnvironment> jVar2, j<n> jVar3, j<ExpressCheckoutRequestDtoFactory> jVar4, j<ServiceDateFormatter> jVar5, j<CreateOrderModelFactory> jVar6, j<ExpressCheckoutModelFactory> jVar7, j<Gson> jVar8, j<o> jVar9) {
        return new CheckoutActivityModule_ProvideBookingApiClientImplFactory(checkoutActivityModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static BookingApiClientImpl provideBookingApiClientImpl(CheckoutActivityModule checkoutActivityModule, y yVar, CommerceCheckoutEnvironment commerceCheckoutEnvironment, n nVar, ExpressCheckoutRequestDtoFactory expressCheckoutRequestDtoFactory, ServiceDateFormatter serviceDateFormatter, CreateOrderModelFactory createOrderModelFactory, ExpressCheckoutModelFactory expressCheckoutModelFactory, Gson gson, o oVar) {
        return (BookingApiClientImpl) i.e(checkoutActivityModule.provideBookingApiClientImpl(yVar, commerceCheckoutEnvironment, nVar, expressCheckoutRequestDtoFactory, serviceDateFormatter, createOrderModelFactory, expressCheckoutModelFactory, gson, oVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public BookingApiClientImpl m8get() {
        return provideBookingApiClientImpl(this.module, (y) this.httpApiClientProvider.get(), (CommerceCheckoutEnvironment) this.commerceCheckoutEnvironmentProvider.get(), (n) this.parkAppConfigurationProvider.get(), (ExpressCheckoutRequestDtoFactory) this.expressCheckoutRequestDtoFactoryProvider.get(), (ServiceDateFormatter) this.serviceDateFormatterProvider.get(), (CreateOrderModelFactory) this.createOrderModelFactoryProvider.get(), (ExpressCheckoutModelFactory) this.expressCheckoutModelFactoryProvider.get(), (Gson) this.gsonProvider.get(), (o) this.crashHelperProvider.get());
    }
}
