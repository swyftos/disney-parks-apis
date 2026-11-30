package com.disney.wdpro.commercecheckout.ui.factory;

import com.disney.wdpro.bookingservices.helper.PriceHelper;
import com.disney.wdpro.commercecheckout.ui.CheckoutPaymentMethodsManager;
import com.disney.wdpro.commercecheckout.ui.CheckoutTotalDueManager;
import com.disney.wdpro.commercecheckout.ui.FriendsAndFamilyManager;
import com.disney.wdpro.commercecheckout.ui.handlers.AnnualPassDemographicsHandler;
import com.disney.wdpro.commercecheckout.ui.handlers.AnnualPassSummaryHandler;
import com.disney.wdpro.commercecheckout.ui.handlers.ApsContractHandler;
import com.disney.wdpro.commercecheckout.ui.handlers.ImportantDetailsHandler;
import com.disney.wdpro.commercecheckout.ui.handlers.PaymentWidgetHandler;
import com.disney.wdpro.commercecheckout.ui.handlers.TicketSalesSummaryHandler;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.managers.FastPassCheckoutManager;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.factory.AnnualPassesGuestListFactory;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.commons.x;
import com.squareup.otto.Bus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ReviewAndPurchasePresenterFactory_Factory implements e<ReviewAndPurchasePresenterFactory> {
    private final j<AnnualPassDemographicsHandler> annualPassDemographicsHandlerProvider;
    private final j<AnnualPassSummaryHandler> annualPassSummaryHandlerProvider;
    private final j<AnnualPassesGuestListFactory> annualPassesGuestListFactoryProvider;
    private final j<a> appVersionUtilsProvider;
    private final j<ApsContractHandler> apsContractHandlerProvider;
    private final j<Bus> busProvider;
    private final j<CheckoutPaymentMethodsManager> checkoutPaymentMethodsManagerProvider;
    private final j<CheckoutResourceManager> checkoutResourceManagerProvider;
    private final j<CheckoutTotalDueManager> checkoutTotalDueManagerProvider;
    private final j<CommerceCheckoutDataManager> commerceCheckoutDataManagerProvider;
    private final j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final j<FastPassCheckoutManager> fastPassCheckoutManagerProvider;
    private final j<FriendsAndFamilyManager> friendsAndFamilyManagerProvider;
    private final j<ImportantDetailsHandler> importantDetailsHandlerProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<PaymentWidgetHandler> paymentWidgetHandlerProvider;
    private final j<PriceHelper> priceHelperProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<TicketSalesSummaryHandler> ticketSalesSummaryHandlerProvider;
    private final j<x> timeProvider;

    private ReviewAndPurchasePresenterFactory_Factory(j<Bus> jVar, j<x> jVar2, j<CheckoutPaymentMethodsManager> jVar3, j<FriendsAndFamilyManager> jVar4, j<CheckoutTotalDueManager> jVar5, j<n> jVar6, j<PriceHelper> jVar7, j<FastPassCheckoutManager> jVar8, j<PaymentWidgetHandler> jVar9, j<AnnualPassDemographicsHandler> jVar10, j<ApsContractHandler> jVar11, j<AnnualPassesGuestListFactory> jVar12, j<AnnualPassSummaryHandler> jVar13, j<TicketSalesSummaryHandler> jVar14, j<ImportantDetailsHandler> jVar15, j<CommerceCheckoutDataManager> jVar16, j<com.disney.wdpro.commons.j> jVar17, j<RemoteConfiguration> jVar18, j<a> jVar19, j<CheckoutResourceManager> jVar20) {
        this.busProvider = jVar;
        this.timeProvider = jVar2;
        this.checkoutPaymentMethodsManagerProvider = jVar3;
        this.friendsAndFamilyManagerProvider = jVar4;
        this.checkoutTotalDueManagerProvider = jVar5;
        this.parkAppConfigurationProvider = jVar6;
        this.priceHelperProvider = jVar7;
        this.fastPassCheckoutManagerProvider = jVar8;
        this.paymentWidgetHandlerProvider = jVar9;
        this.annualPassDemographicsHandlerProvider = jVar10;
        this.apsContractHandlerProvider = jVar11;
        this.annualPassesGuestListFactoryProvider = jVar12;
        this.annualPassSummaryHandlerProvider = jVar13;
        this.ticketSalesSummaryHandlerProvider = jVar14;
        this.importantDetailsHandlerProvider = jVar15;
        this.commerceCheckoutDataManagerProvider = jVar16;
        this.commonsEnvironmentProvider = jVar17;
        this.remoteConfigurationProvider = jVar18;
        this.appVersionUtilsProvider = jVar19;
        this.checkoutResourceManagerProvider = jVar20;
    }

    public static ReviewAndPurchasePresenterFactory_Factory create(j<Bus> jVar, j<x> jVar2, j<CheckoutPaymentMethodsManager> jVar3, j<FriendsAndFamilyManager> jVar4, j<CheckoutTotalDueManager> jVar5, j<n> jVar6, j<PriceHelper> jVar7, j<FastPassCheckoutManager> jVar8, j<PaymentWidgetHandler> jVar9, j<AnnualPassDemographicsHandler> jVar10, j<ApsContractHandler> jVar11, j<AnnualPassesGuestListFactory> jVar12, j<AnnualPassSummaryHandler> jVar13, j<TicketSalesSummaryHandler> jVar14, j<ImportantDetailsHandler> jVar15, j<CommerceCheckoutDataManager> jVar16, j<com.disney.wdpro.commons.j> jVar17, j<RemoteConfiguration> jVar18, j<a> jVar19, j<CheckoutResourceManager> jVar20) {
        return new ReviewAndPurchasePresenterFactory_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20);
    }

    public static ReviewAndPurchasePresenterFactory newInstance(Bus bus, x xVar, CheckoutPaymentMethodsManager checkoutPaymentMethodsManager, FriendsAndFamilyManager friendsAndFamilyManager, CheckoutTotalDueManager checkoutTotalDueManager, n nVar, PriceHelper priceHelper, FastPassCheckoutManager fastPassCheckoutManager, PaymentWidgetHandler paymentWidgetHandler, AnnualPassDemographicsHandler annualPassDemographicsHandler, ApsContractHandler apsContractHandler, AnnualPassesGuestListFactory annualPassesGuestListFactory, AnnualPassSummaryHandler annualPassSummaryHandler, TicketSalesSummaryHandler ticketSalesSummaryHandler, ImportantDetailsHandler importantDetailsHandler, CommerceCheckoutDataManager commerceCheckoutDataManager, com.disney.wdpro.commons.j jVar, RemoteConfiguration remoteConfiguration, a aVar, CheckoutResourceManager checkoutResourceManager) {
        return new ReviewAndPurchasePresenterFactory(bus, xVar, checkoutPaymentMethodsManager, friendsAndFamilyManager, checkoutTotalDueManager, nVar, priceHelper, fastPassCheckoutManager, paymentWidgetHandler, annualPassDemographicsHandler, apsContractHandler, annualPassesGuestListFactory, annualPassSummaryHandler, ticketSalesSummaryHandler, importantDetailsHandler, commerceCheckoutDataManager, jVar, remoteConfiguration, aVar, checkoutResourceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReviewAndPurchasePresenterFactory m29get() {
        return newInstance((Bus) this.busProvider.get(), (x) this.timeProvider.get(), (CheckoutPaymentMethodsManager) this.checkoutPaymentMethodsManagerProvider.get(), (FriendsAndFamilyManager) this.friendsAndFamilyManagerProvider.get(), (CheckoutTotalDueManager) this.checkoutTotalDueManagerProvider.get(), (n) this.parkAppConfigurationProvider.get(), (PriceHelper) this.priceHelperProvider.get(), (FastPassCheckoutManager) this.fastPassCheckoutManagerProvider.get(), (PaymentWidgetHandler) this.paymentWidgetHandlerProvider.get(), (AnnualPassDemographicsHandler) this.annualPassDemographicsHandlerProvider.get(), (ApsContractHandler) this.apsContractHandlerProvider.get(), (AnnualPassesGuestListFactory) this.annualPassesGuestListFactoryProvider.get(), (AnnualPassSummaryHandler) this.annualPassSummaryHandlerProvider.get(), (TicketSalesSummaryHandler) this.ticketSalesSummaryHandlerProvider.get(), (ImportantDetailsHandler) this.importantDetailsHandlerProvider.get(), (CommerceCheckoutDataManager) this.commerceCheckoutDataManagerProvider.get(), (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (a) this.appVersionUtilsProvider.get(), (CheckoutResourceManager) this.checkoutResourceManagerProvider.get());
    }
}
