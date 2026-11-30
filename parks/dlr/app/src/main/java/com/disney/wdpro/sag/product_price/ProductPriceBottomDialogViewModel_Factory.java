package com.disney.wdpro.sag.product_price;

import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ProductPriceBottomDialogViewModel_Factory implements tk0.e<ProductPriceBottomDialogViewModel> {
    private final j<ScanAndGoCopyProvider> copyProvider;
    private final j<ScanAndGoSession> scanAndGoSessionProvider;

    private ProductPriceBottomDialogViewModel_Factory(j<ScanAndGoCopyProvider> jVar, j<ScanAndGoSession> jVar2) {
        this.copyProvider = jVar;
        this.scanAndGoSessionProvider = jVar2;
    }

    public static ProductPriceBottomDialogViewModel_Factory create(j<ScanAndGoCopyProvider> jVar, j<ScanAndGoSession> jVar2) {
        return new ProductPriceBottomDialogViewModel_Factory(jVar, jVar2);
    }

    public static ProductPriceBottomDialogViewModel newInstance(ScanAndGoCopyProvider scanAndGoCopyProvider, ScanAndGoSession scanAndGoSession) {
        return new ProductPriceBottomDialogViewModel(scanAndGoCopyProvider, scanAndGoSession);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProductPriceBottomDialogViewModel m271get() {
        return newInstance((ScanAndGoCopyProvider) this.copyProvider.get(), (ScanAndGoSession) this.scanAndGoSessionProvider.get());
    }
}
