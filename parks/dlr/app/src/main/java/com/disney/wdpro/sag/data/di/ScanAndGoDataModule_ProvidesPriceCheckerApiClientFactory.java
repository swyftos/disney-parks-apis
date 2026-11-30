package com.disney.wdpro.sag.data.di;

import com.disney.wdpro.sag.price_checker.data.api.PriceCheckerApiClient;
import com.disney.wdpro.sag.price_checker.data.api.PriceCheckerApiClientImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoDataModule_ProvidesPriceCheckerApiClientFactory implements e<PriceCheckerApiClient> {
    private final j<PriceCheckerApiClientImpl> fakePriceCheckerApiClientImplProvider;
    private final ScanAndGoDataModule module;

    private ScanAndGoDataModule_ProvidesPriceCheckerApiClientFactory(ScanAndGoDataModule scanAndGoDataModule, j<PriceCheckerApiClientImpl> jVar) {
        this.module = scanAndGoDataModule;
        this.fakePriceCheckerApiClientImplProvider = jVar;
    }

    public static ScanAndGoDataModule_ProvidesPriceCheckerApiClientFactory create(ScanAndGoDataModule scanAndGoDataModule, j<PriceCheckerApiClientImpl> jVar) {
        return new ScanAndGoDataModule_ProvidesPriceCheckerApiClientFactory(scanAndGoDataModule, jVar);
    }

    public static PriceCheckerApiClient providesPriceCheckerApiClient(ScanAndGoDataModule scanAndGoDataModule, PriceCheckerApiClientImpl priceCheckerApiClientImpl) {
        return (PriceCheckerApiClient) i.e(scanAndGoDataModule.providesPriceCheckerApiClient(priceCheckerApiClientImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PriceCheckerApiClient m182get() {
        return providesPriceCheckerApiClient(this.module, (PriceCheckerApiClientImpl) this.fakePriceCheckerApiClientImplProvider.get());
    }
}
