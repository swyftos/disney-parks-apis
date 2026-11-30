package com.disney.wdpro.sag.manual_enter_barcode;

import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.analytics.ScanAndGoAnalyticsHelper;
import com.disney.wdpro.sag.common.domain.usecase.GetItemBySkuUseCases;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import com.disney.wdpro.sag.monitoring.manual_enter_code.MobileCheckoutManualEnterCodeEventRecorder;
import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckManualEnterCodeEventRecorder;
import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder;
import com.disney.wdpro.sag.price_checker.PriceCheckerSession;
import com.disney.wdpro.sag.price_checker.analytics.PriceCheckerAnalyticsHelper;
import com.disney.wdpro.sag.price_checker.data.api.PriceCheckerApiClient;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ManualEnterCodeViewModel_Factory implements tk0.e<ManualEnterCodeViewModel> {
    private final j<MobileCheckoutShoppingBagEventRecorder> bagEventRecorderProvider;
    private final j<ScanAndGoCopyProvider> copyProvider;
    private final j<MobileCheckoutEventRecorderResourceWrapper> eventRecorderResourceWrapperProvider;
    private final j<MobileCheckoutManualEnterCodeEventRecorder> manualEnterCodeEventRecorderProvider;
    private final j<MobileCheckoutPriceCheckManualEnterCodeEventRecorder> priceCheckManualEnterCodeEventRecorderProvider;
    private final j<MobileCheckoutPriceCheckScannerEventRecorder> priceCheckScannerEventRecorderProvider;
    private final j<PriceCheckerAnalyticsHelper> priceCheckerAnalyticsHelperProvider;
    private final j<PriceCheckerApiClient> priceCheckerApiClientProvider;
    private final j<PriceCheckerSession> priceCheckerSessionProvider;
    private final j<ScanAndGoAnalyticsHelper> scanAndGoAnalyticsHelperProvider;
    private final j<MobileCheckoutScannerEventRecorder> scannerEventRecorderProvider;
    private final j<ScanAndGoSession> sessionProvider;
    private final j<ShoppingBagRepository> shoppingBagRepositoryProvider;
    private final j<GetItemBySkuUseCases> useCasesProvider;

    private ManualEnterCodeViewModel_Factory(j<ScanAndGoSession> jVar, j<ShoppingBagRepository> jVar2, j<PriceCheckerApiClient> jVar3, j<ScanAndGoCopyProvider> jVar4, j<PriceCheckerSession> jVar5, j<ScanAndGoAnalyticsHelper> jVar6, j<PriceCheckerAnalyticsHelper> jVar7, j<MobileCheckoutShoppingBagEventRecorder> jVar8, j<MobileCheckoutScannerEventRecorder> jVar9, j<MobileCheckoutPriceCheckScannerEventRecorder> jVar10, j<MobileCheckoutEventRecorderResourceWrapper> jVar11, j<MobileCheckoutManualEnterCodeEventRecorder> jVar12, j<MobileCheckoutPriceCheckManualEnterCodeEventRecorder> jVar13, j<GetItemBySkuUseCases> jVar14) {
        this.sessionProvider = jVar;
        this.shoppingBagRepositoryProvider = jVar2;
        this.priceCheckerApiClientProvider = jVar3;
        this.copyProvider = jVar4;
        this.priceCheckerSessionProvider = jVar5;
        this.scanAndGoAnalyticsHelperProvider = jVar6;
        this.priceCheckerAnalyticsHelperProvider = jVar7;
        this.bagEventRecorderProvider = jVar8;
        this.scannerEventRecorderProvider = jVar9;
        this.priceCheckScannerEventRecorderProvider = jVar10;
        this.eventRecorderResourceWrapperProvider = jVar11;
        this.manualEnterCodeEventRecorderProvider = jVar12;
        this.priceCheckManualEnterCodeEventRecorderProvider = jVar13;
        this.useCasesProvider = jVar14;
    }

    public static ManualEnterCodeViewModel_Factory create(j<ScanAndGoSession> jVar, j<ShoppingBagRepository> jVar2, j<PriceCheckerApiClient> jVar3, j<ScanAndGoCopyProvider> jVar4, j<PriceCheckerSession> jVar5, j<ScanAndGoAnalyticsHelper> jVar6, j<PriceCheckerAnalyticsHelper> jVar7, j<MobileCheckoutShoppingBagEventRecorder> jVar8, j<MobileCheckoutScannerEventRecorder> jVar9, j<MobileCheckoutPriceCheckScannerEventRecorder> jVar10, j<MobileCheckoutEventRecorderResourceWrapper> jVar11, j<MobileCheckoutManualEnterCodeEventRecorder> jVar12, j<MobileCheckoutPriceCheckManualEnterCodeEventRecorder> jVar13, j<GetItemBySkuUseCases> jVar14) {
        return new ManualEnterCodeViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static ManualEnterCodeViewModel newInstance(ScanAndGoSession scanAndGoSession, ShoppingBagRepository shoppingBagRepository, PriceCheckerApiClient priceCheckerApiClient, ScanAndGoCopyProvider scanAndGoCopyProvider, PriceCheckerSession priceCheckerSession, ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, PriceCheckerAnalyticsHelper priceCheckerAnalyticsHelper, MobileCheckoutShoppingBagEventRecorder mobileCheckoutShoppingBagEventRecorder, MobileCheckoutScannerEventRecorder mobileCheckoutScannerEventRecorder, MobileCheckoutPriceCheckScannerEventRecorder mobileCheckoutPriceCheckScannerEventRecorder, MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper, MobileCheckoutManualEnterCodeEventRecorder mobileCheckoutManualEnterCodeEventRecorder, MobileCheckoutPriceCheckManualEnterCodeEventRecorder mobileCheckoutPriceCheckManualEnterCodeEventRecorder, GetItemBySkuUseCases getItemBySkuUseCases) {
        return new ManualEnterCodeViewModel(scanAndGoSession, shoppingBagRepository, priceCheckerApiClient, scanAndGoCopyProvider, priceCheckerSession, scanAndGoAnalyticsHelper, priceCheckerAnalyticsHelper, mobileCheckoutShoppingBagEventRecorder, mobileCheckoutScannerEventRecorder, mobileCheckoutPriceCheckScannerEventRecorder, mobileCheckoutEventRecorderResourceWrapper, mobileCheckoutManualEnterCodeEventRecorder, mobileCheckoutPriceCheckManualEnterCodeEventRecorder, getItemBySkuUseCases);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ManualEnterCodeViewModel m245get() {
        return newInstance((ScanAndGoSession) this.sessionProvider.get(), (ShoppingBagRepository) this.shoppingBagRepositoryProvider.get(), (PriceCheckerApiClient) this.priceCheckerApiClientProvider.get(), (ScanAndGoCopyProvider) this.copyProvider.get(), (PriceCheckerSession) this.priceCheckerSessionProvider.get(), (ScanAndGoAnalyticsHelper) this.scanAndGoAnalyticsHelperProvider.get(), (PriceCheckerAnalyticsHelper) this.priceCheckerAnalyticsHelperProvider.get(), (MobileCheckoutShoppingBagEventRecorder) this.bagEventRecorderProvider.get(), (MobileCheckoutScannerEventRecorder) this.scannerEventRecorderProvider.get(), (MobileCheckoutPriceCheckScannerEventRecorder) this.priceCheckScannerEventRecorderProvider.get(), (MobileCheckoutEventRecorderResourceWrapper) this.eventRecorderResourceWrapperProvider.get(), (MobileCheckoutManualEnterCodeEventRecorder) this.manualEnterCodeEventRecorderProvider.get(), (MobileCheckoutPriceCheckManualEnterCodeEventRecorder) this.priceCheckManualEnterCodeEventRecorderProvider.get(), (GetItemBySkuUseCases) this.useCasesProvider.get());
    }
}
