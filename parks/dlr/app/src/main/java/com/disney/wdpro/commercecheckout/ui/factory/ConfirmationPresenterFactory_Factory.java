package com.disney.wdpro.commercecheckout.ui.factory;

import com.disney.wdpro.bookingservices.helper.PriceHelper;
import com.disney.wdpro.commercecheckout.ui.CheckoutPaymentMethodsManager;
import com.disney.wdpro.commercecheckout.ui.handlers.AnnualPassSummaryHandler;
import com.disney.wdpro.commercecheckout.ui.handlers.ImportantDetailsHandler;
import com.disney.wdpro.commercecheckout.ui.handlers.TicketSalesSummaryHandler;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.managers.FastPassCheckoutManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.commons.x;
import com.squareup.otto.Bus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ConfirmationPresenterFactory_Factory implements e<ConfirmationPresenterFactory> {
    private final j<AnnualPassSummaryHandler> annualPassSummaryHandlerProvider;
    private final j<a> appVersionUtilsProvider;
    private final j<Bus> busProvider;
    private final j<CheckoutPaymentMethodsManager> checkoutPaymentMethodsManagerProvider;
    private final j<CheckoutResourceManager> checkoutResourceManagerProvider;
    private final j<CommerceCheckoutDataManager> commerceCheckoutDataManagerProvider;
    private final j<FastPassCheckoutManager> fastPassCheckoutManagerProvider;
    private final j<ImportantDetailsHandler> importantDetailsHandlerProvider;
    private final j<PriceHelper> priceHelperProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<TicketSalesSummaryHandler> ticketSalesSummaryHandlerProvider;
    private final j<x> timeProvider;

    private ConfirmationPresenterFactory_Factory(j<Bus> jVar, j<x> jVar2, j<CommerceCheckoutDataManager> jVar3, j<CheckoutResourceManager> jVar4, j<PriceHelper> jVar5, j<FastPassCheckoutManager> jVar6, j<CheckoutPaymentMethodsManager> jVar7, j<RemoteConfiguration> jVar8, j<a> jVar9, j<AnnualPassSummaryHandler> jVar10, j<TicketSalesSummaryHandler> jVar11, j<ImportantDetailsHandler> jVar12) {
        this.busProvider = jVar;
        this.timeProvider = jVar2;
        this.commerceCheckoutDataManagerProvider = jVar3;
        this.checkoutResourceManagerProvider = jVar4;
        this.priceHelperProvider = jVar5;
        this.fastPassCheckoutManagerProvider = jVar6;
        this.checkoutPaymentMethodsManagerProvider = jVar7;
        this.remoteConfigurationProvider = jVar8;
        this.appVersionUtilsProvider = jVar9;
        this.annualPassSummaryHandlerProvider = jVar10;
        this.ticketSalesSummaryHandlerProvider = jVar11;
        this.importantDetailsHandlerProvider = jVar12;
    }

    public static ConfirmationPresenterFactory_Factory create(j<Bus> jVar, j<x> jVar2, j<CommerceCheckoutDataManager> jVar3, j<CheckoutResourceManager> jVar4, j<PriceHelper> jVar5, j<FastPassCheckoutManager> jVar6, j<CheckoutPaymentMethodsManager> jVar7, j<RemoteConfiguration> jVar8, j<a> jVar9, j<AnnualPassSummaryHandler> jVar10, j<TicketSalesSummaryHandler> jVar11, j<ImportantDetailsHandler> jVar12) {
        return new ConfirmationPresenterFactory_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static ConfirmationPresenterFactory newInstance(Bus bus, x xVar, CommerceCheckoutDataManager commerceCheckoutDataManager, CheckoutResourceManager checkoutResourceManager, PriceHelper priceHelper, FastPassCheckoutManager fastPassCheckoutManager, CheckoutPaymentMethodsManager checkoutPaymentMethodsManager, RemoteConfiguration remoteConfiguration, a aVar, AnnualPassSummaryHandler annualPassSummaryHandler, TicketSalesSummaryHandler ticketSalesSummaryHandler, ImportantDetailsHandler importantDetailsHandler) {
        return new ConfirmationPresenterFactory(bus, xVar, commerceCheckoutDataManager, checkoutResourceManager, priceHelper, fastPassCheckoutManager, checkoutPaymentMethodsManager, remoteConfiguration, aVar, annualPassSummaryHandler, ticketSalesSummaryHandler, importantDetailsHandler);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConfirmationPresenterFactory m28get() {
        return newInstance((Bus) this.busProvider.get(), (x) this.timeProvider.get(), (CommerceCheckoutDataManager) this.commerceCheckoutDataManagerProvider.get(), (CheckoutResourceManager) this.checkoutResourceManagerProvider.get(), (PriceHelper) this.priceHelperProvider.get(), (FastPassCheckoutManager) this.fastPassCheckoutManagerProvider.get(), (CheckoutPaymentMethodsManager) this.checkoutPaymentMethodsManagerProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (a) this.appVersionUtilsProvider.get(), (AnnualPassSummaryHandler) this.annualPassSummaryHandlerProvider.get(), (TicketSalesSummaryHandler) this.ticketSalesSummaryHandlerProvider.get(), (ImportantDetailsHandler) this.importantDetailsHandlerProvider.get());
    }
}
