package com.disney.wdpro.sag.scanner.view;

import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.analytics.ScanAndGoAnalyticsHelper;
import com.disney.wdpro.sag.common.domain.usecase.GetItemBySkuUseCases;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder;
import com.disney.wdpro.sag.price_checker.PriceCheckerSession;
import com.disney.wdpro.sag.price_checker.analytics.PriceCheckerAnalyticsHelper;
import com.disney.wdpro.sag.price_checker.data.api.PriceCheckerApiClient;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScannerViewModel_Factory implements tk0.e<ScannerViewModel> {
    private final tk0.j<MobileCheckoutShoppingBagEventRecorder> bagEventRecorderProvider;
    private final tk0.j<ScanAndGoCopyProvider> copyProvider;
    private final tk0.j<yp.b> dispatcherProvider;
    private final tk0.j<MobileCheckoutEventRecorderResourceWrapper> eventRecorderResourceWrapperProvider;
    private final tk0.j<MobileCheckoutPriceCheckScannerEventRecorder> priceCheckScannerEventRecorderProvider;
    private final tk0.j<PriceCheckerAnalyticsHelper> priceCheckerAnalyticsHelperProvider;
    private final tk0.j<PriceCheckerApiClient> priceCheckerApiClientProvider;
    private final tk0.j<PriceCheckerSession> priceCheckerSessionProvider;
    private final tk0.j<ScanAndGoAnalyticsHelper> scanAndGoAnalyticsHelperProvider;
    private final tk0.j<MobileCheckoutScannerEventRecorder> scannerEventRecorderProvider;
    private final tk0.j<ScanAndGoSession> sessionProvider;
    private final tk0.j<ShoppingBagRepository> shoppingBagRepositoryProvider;
    private final tk0.j<GetItemBySkuUseCases> useCasesProvider;

    private ScannerViewModel_Factory(tk0.j<ScanAndGoSession> jVar, tk0.j<ShoppingBagRepository> jVar2, tk0.j<PriceCheckerApiClient> jVar3, tk0.j<ScanAndGoCopyProvider> jVar4, tk0.j<PriceCheckerSession> jVar5, tk0.j<ScanAndGoAnalyticsHelper> jVar6, tk0.j<PriceCheckerAnalyticsHelper> jVar7, tk0.j<yp.b> jVar8, tk0.j<MobileCheckoutShoppingBagEventRecorder> jVar9, tk0.j<MobileCheckoutScannerEventRecorder> jVar10, tk0.j<MobileCheckoutPriceCheckScannerEventRecorder> jVar11, tk0.j<MobileCheckoutEventRecorderResourceWrapper> jVar12, tk0.j<GetItemBySkuUseCases> jVar13) {
        this.sessionProvider = jVar;
        this.shoppingBagRepositoryProvider = jVar2;
        this.priceCheckerApiClientProvider = jVar3;
        this.copyProvider = jVar4;
        this.priceCheckerSessionProvider = jVar5;
        this.scanAndGoAnalyticsHelperProvider = jVar6;
        this.priceCheckerAnalyticsHelperProvider = jVar7;
        this.dispatcherProvider = jVar8;
        this.bagEventRecorderProvider = jVar9;
        this.scannerEventRecorderProvider = jVar10;
        this.priceCheckScannerEventRecorderProvider = jVar11;
        this.eventRecorderResourceWrapperProvider = jVar12;
        this.useCasesProvider = jVar13;
    }

    public static ScannerViewModel_Factory create(tk0.j<ScanAndGoSession> jVar, tk0.j<ShoppingBagRepository> jVar2, tk0.j<PriceCheckerApiClient> jVar3, tk0.j<ScanAndGoCopyProvider> jVar4, tk0.j<PriceCheckerSession> jVar5, tk0.j<ScanAndGoAnalyticsHelper> jVar6, tk0.j<PriceCheckerAnalyticsHelper> jVar7, tk0.j<yp.b> jVar8, tk0.j<MobileCheckoutShoppingBagEventRecorder> jVar9, tk0.j<MobileCheckoutScannerEventRecorder> jVar10, tk0.j<MobileCheckoutPriceCheckScannerEventRecorder> jVar11, tk0.j<MobileCheckoutEventRecorderResourceWrapper> jVar12, tk0.j<GetItemBySkuUseCases> jVar13) {
        return new ScannerViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static ScannerViewModel newInstance(ScanAndGoSession scanAndGoSession, ShoppingBagRepository shoppingBagRepository, PriceCheckerApiClient priceCheckerApiClient, ScanAndGoCopyProvider scanAndGoCopyProvider, PriceCheckerSession priceCheckerSession, ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, PriceCheckerAnalyticsHelper priceCheckerAnalyticsHelper, yp.b bVar, MobileCheckoutShoppingBagEventRecorder mobileCheckoutShoppingBagEventRecorder, MobileCheckoutScannerEventRecorder mobileCheckoutScannerEventRecorder, MobileCheckoutPriceCheckScannerEventRecorder mobileCheckoutPriceCheckScannerEventRecorder, MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper, GetItemBySkuUseCases getItemBySkuUseCases) {
        return new ScannerViewModel(scanAndGoSession, shoppingBagRepository, priceCheckerApiClient, scanAndGoCopyProvider, priceCheckerSession, scanAndGoAnalyticsHelper, priceCheckerAnalyticsHelper, bVar, mobileCheckoutShoppingBagEventRecorder, mobileCheckoutScannerEventRecorder, mobileCheckoutPriceCheckScannerEventRecorder, mobileCheckoutEventRecorderResourceWrapper, getItemBySkuUseCases);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScannerViewModel m290get() {
        return newInstance((ScanAndGoSession) this.sessionProvider.get(), (ShoppingBagRepository) this.shoppingBagRepositoryProvider.get(), (PriceCheckerApiClient) this.priceCheckerApiClientProvider.get(), (ScanAndGoCopyProvider) this.copyProvider.get(), (PriceCheckerSession) this.priceCheckerSessionProvider.get(), (ScanAndGoAnalyticsHelper) this.scanAndGoAnalyticsHelperProvider.get(), (PriceCheckerAnalyticsHelper) this.priceCheckerAnalyticsHelperProvider.get(), (yp.b) this.dispatcherProvider.get(), (MobileCheckoutShoppingBagEventRecorder) this.bagEventRecorderProvider.get(), (MobileCheckoutScannerEventRecorder) this.scannerEventRecorderProvider.get(), (MobileCheckoutPriceCheckScannerEventRecorder) this.priceCheckScannerEventRecorderProvider.get(), (MobileCheckoutEventRecorderResourceWrapper) this.eventRecorderResourceWrapperProvider.get(), (GetItemBySkuUseCases) this.useCasesProvider.get());
    }
}
