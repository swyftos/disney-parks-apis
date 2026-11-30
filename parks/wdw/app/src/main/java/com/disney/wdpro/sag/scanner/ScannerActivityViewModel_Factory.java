package com.disney.wdpro.sag.scanner;

import com.disney.wdpro.sag.price_checker.PriceCheckerSession;
import jm0.e;
import jm0.j;
import oo.m;

/* JADX INFO: loaded from: classes27.dex */
public final class ScannerActivityViewModel_Factory implements e<ScannerActivityViewModel> {
    private final j<m> facilityRepositoryProvider;
    private final j<PriceCheckerSession> priceCheckerSessionProvider;

    private ScannerActivityViewModel_Factory(j<PriceCheckerSession> jVar, j<m> jVar2) {
        this.priceCheckerSessionProvider = jVar;
        this.facilityRepositoryProvider = jVar2;
    }

    public static ScannerActivityViewModel_Factory create(j<PriceCheckerSession> jVar, j<m> jVar2) {
        return new ScannerActivityViewModel_Factory(jVar, jVar2);
    }

    public static ScannerActivityViewModel newInstance(PriceCheckerSession priceCheckerSession, m mVar) {
        return new ScannerActivityViewModel(priceCheckerSession, mVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScannerActivityViewModel m183get() {
        return newInstance((PriceCheckerSession) this.priceCheckerSessionProvider.get(), (m) this.facilityRepositoryProvider.get());
    }
}
