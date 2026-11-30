package com.disney.wdpro.sag.scanner;

import com.disney.wdpro.sag.price_checker.PriceCheckerSession;
import tk0.e;
import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScannerActivityViewModel_Factory implements e<ScannerActivityViewModel> {
    private final j<l> facilityRepositoryProvider;
    private final j<PriceCheckerSession> priceCheckerSessionProvider;

    private ScannerActivityViewModel_Factory(j<PriceCheckerSession> jVar, j<l> jVar2) {
        this.priceCheckerSessionProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
    }

    public static ScannerActivityViewModel_Factory create(j<PriceCheckerSession> jVar, j<l> jVar2) {
        return new ScannerActivityViewModel_Factory(jVar, jVar2);
    }

    public static ScannerActivityViewModel newInstance(PriceCheckerSession priceCheckerSession, l lVar) {
        return new ScannerActivityViewModel(priceCheckerSession, lVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScannerActivityViewModel m282get() {
        return newInstance((PriceCheckerSession) this.priceCheckerSessionProvider.get(), (l) this.facilityRepositoryProvider.get());
    }
}
