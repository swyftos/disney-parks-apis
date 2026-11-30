package com.disney.wdpro.commercecheckout.di.modules;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.bookingservices.api.BookingApiClient;
import com.disney.wdpro.bookingservices.api.BookingApiClientImpl;
import com.disney.wdpro.bookingservices.dto.factory.ExpressCheckoutRequestDtoFactory;
import com.disney.wdpro.bookingservices.model.CommerceCheckoutEnvironment;
import com.disney.wdpro.bookingservices.model.factory.CreateOrderModelFactory;
import com.disney.wdpro.bookingservices.model.factory.ExpressCheckoutModelFactory;
import com.disney.wdpro.bookingservices.utils.ServiceDateFormatter;
import com.disney.wdpro.commercecheckout.ui.couchbase.CBCommercePassesDAO;
import com.disney.wdpro.commercecheckout.ui.couchbase.CBPricingModalDAO;
import com.disney.wdpro.commercecheckout.ui.couchbase.CommercePassesRepository;
import com.disney.wdpro.commercecheckout.ui.couchbase.PricingModalRepository;
import com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment;
import com.disney.wdpro.commercecheckout.ui.handlers.AnnualPassDemographicsHandler;
import com.disney.wdpro.commercecheckout.ui.handlers.AnnualPassSummaryHandler;
import com.disney.wdpro.commercecheckout.ui.handlers.ApsContractHandler;
import com.disney.wdpro.commercecheckout.ui.handlers.ImportantDetailsHandler;
import com.disney.wdpro.commercecheckout.ui.handlers.PaymentWidgetHandler;
import com.disney.wdpro.commercecheckout.ui.handlers.TicketSalesSummaryHandler;
import com.disney.wdpro.commercecheckout.ui.managers.CBCommercePassesManager;
import com.disney.wdpro.commercecheckout.ui.managers.CBCommercePassesManagerImpl;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManagerImpl;
import com.disney.wdpro.commercecheckout.ui.managers.DemographicDataFragmentConfiguratorImpl;
import com.disney.wdpro.commercecheckout.ui.managers.DirtyWordCheckManager;
import com.disney.wdpro.commercecheckout.ui.managers.DirtyWordCheckManagerImpl;
import com.disney.wdpro.commercecheckout.ui.managers.LambdaApiClient;
import com.disney.wdpro.commercecheckout.ui.managers.LambdaApiClientImpl;
import com.disney.wdpro.commercecheckout.ui.managers.ListServiceApiClient;
import com.disney.wdpro.commercecheckout.ui.managers.ListServiceApiClientImpl;
import com.disney.wdpro.commercecheckout.ui.managers.PricingModalResourceManager;
import com.disney.wdpro.commercecheckout.ui.managers.PricingModalResourceManagerImpl;
import com.disney.wdpro.commercecheckout.ui.managers.ProfileManager;
import com.disney.wdpro.commercecheckout.ui.managers.ProfileManagerImpl;
import com.disney.wdpro.commercecheckout.ui.managers.errors.BookingApiErrorMessage;
import com.disney.wdpro.commercecheckout.ui.managers.errors.BookingApiErrorMessageImpl;
import com.disney.wdpro.commercecheckout.util.CommerceCheckoutAvatarLoader;
import com.disney.wdpro.commercecheckout.util.CommerceCheckoutAvatarLoaderImpl;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.google.gson.Gson;
import java.util.Locale;
import java.util.TimeZone;
import javax.inject.Named;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class CheckoutActivityModule {
    CommerceAPDemographicInfoFragment.DemographicDataFragmentConfigurator getDemographicDataFragmentConfigurator(x xVar, Context context, AnnualPassDemographicsHandler annualPassDemographicsHandler, CheckoutResourceManager checkoutResourceManager) {
        return new DemographicDataFragmentConfiguratorImpl(context, xVar, annualPassDemographicsHandler, checkoutResourceManager);
    }

    protected AnnualPassDemographicsHandler provideAnnualPassDemographicsHandler() {
        return new AnnualPassDemographicsHandler();
    }

    protected AnnualPassSummaryHandler provideAnnualPassSummaryHandler(ImportantDetailsHandler importantDetailsHandler) {
        return new AnnualPassSummaryHandler(importantDetailsHandler);
    }

    protected ApsContractHandler provideApsContractHandler() {
        return new ApsContractHandler();
    }

    protected BookingApiClient provideBookingApiClient(ProxyFactory proxyFactory, BookingApiClientImpl bookingApiClientImpl) {
        return (BookingApiClient) proxyFactory.createProxy(bookingApiClientImpl);
    }

    protected BookingApiClientImpl provideBookingApiClientImpl(y yVar, CommerceCheckoutEnvironment commerceCheckoutEnvironment, n nVar, ExpressCheckoutRequestDtoFactory expressCheckoutRequestDtoFactory, ServiceDateFormatter serviceDateFormatter, CreateOrderModelFactory createOrderModelFactory, ExpressCheckoutModelFactory expressCheckoutModelFactory, Gson gson, o oVar) {
        return new BookingApiClientImpl(yVar, nVar, commerceCheckoutEnvironment, expressCheckoutRequestDtoFactory, expressCheckoutModelFactory, new h.a(), serviceDateFormatter, createOrderModelFactory, gson, oVar);
    }

    protected BookingApiErrorMessage provideBookingApiErrorMessage(BookingApiErrorMessageImpl bookingApiErrorMessageImpl) {
        return bookingApiErrorMessageImpl;
    }

    protected CommerceCheckoutAvatarLoader provideCommerceCheckoutAvatarLoader(ProxyFactory proxyFactory, CommerceCheckoutAvatarLoaderImpl commerceCheckoutAvatarLoaderImpl) {
        return (CommerceCheckoutAvatarLoader) proxyFactory.createProxy(commerceCheckoutAvatarLoaderImpl);
    }

    protected CommerceCheckoutDataManager provideCommerceCheckoutDataManager(ProxyFactory proxyFactory, CommerceCheckoutDataManagerImpl commerceCheckoutDataManagerImpl) {
        return (CommerceCheckoutDataManager) proxyFactory.createProxy(commerceCheckoutDataManagerImpl);
    }

    protected CBCommercePassesManager provideCommercePassesManager(CommercePassesRepository commercePassesRepository) {
        return new CBCommercePassesManagerImpl(commercePassesRepository);
    }

    protected CommercePassesRepository provideCommercePassesRepository(@Named("finderDB") w wVar) {
        return new CBCommercePassesDAO(wVar, wVar.F(i.a.COMMERCE));
    }

    protected DirtyWordCheckManager provideDirtyWordCheckManager(ProxyFactory proxyFactory, DirtyWordCheckManagerImpl dirtyWordCheckManagerImpl) {
        return (DirtyWordCheckManager) proxyFactory.createProxy(dirtyWordCheckManagerImpl);
    }

    protected ImportantDetailsHandler provideImportantDetailsHandler() {
        return new ImportantDetailsHandler();
    }

    protected LambdaApiClient provideLambdaApiClient(ProxyFactory proxyFactory, LambdaApiClientImpl lambdaApiClientImpl) {
        return (LambdaApiClient) proxyFactory.createProxy(lambdaApiClientImpl);
    }

    ListServiceApiClient provideListServiceApiClient(ListServiceApiClientImpl listServiceApiClientImpl) {
        return listServiceApiClientImpl;
    }

    protected PaymentWidgetHandler providePaymentWidgetHandler() {
        return new PaymentWidgetHandler();
    }

    protected PricingModalRepository providePricingModalRepository(@Named("finderDB") w wVar) {
        return new CBPricingModalDAO(wVar, wVar.F(i.a.COMMERCE));
    }

    protected PricingModalResourceManager providePricingModalResourceManager(PricingModalRepository pricingModalRepository) {
        return new PricingModalResourceManagerImpl(pricingModalRepository);
    }

    protected ProfileManager provideProfileManager(ProxyFactory proxyFactory, ProfileManagerImpl profileManagerImpl) {
        return (ProfileManager) proxyFactory.createProxy(profileManagerImpl);
    }

    protected ServiceDateFormatter provideServiceDateFormatter() {
        return new ServiceDateFormatter(new x(TimeZone.getTimeZone("Zulu"), Locale.US));
    }

    protected TicketSalesSummaryHandler provideTicketSummaryHandler(ImportantDetailsHandler importantDetailsHandler) {
        return new TicketSalesSummaryHandler(importantDetailsHandler);
    }
}
