package com.disney.commerce.hkdlcommercelib.features.scanner;

import com.disney.commerce.hkdlcommercelib.domain.TranslationUseCase;
import com.disney.hkdlcore.domain.StoreTypeUseCase;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ScannerTicketViewModel_Factory implements dl0.e<ScannerTicketViewModel> {
    private final dl0.j<String> poiLocationConfigUrlProvider;
    private final dl0.j<StoreTypeUseCase> storeTypeUseCaseProvider;
    private final dl0.j<TranslationUseCase> translationUseCaseProvider;

    private ScannerTicketViewModel_Factory(dl0.j<String> jVar, dl0.j<TranslationUseCase> jVar2, dl0.j<StoreTypeUseCase> jVar3) {
        this.poiLocationConfigUrlProvider = jVar;
        this.translationUseCaseProvider = jVar2;
        this.storeTypeUseCaseProvider = jVar3;
    }

    public static ScannerTicketViewModel_Factory create(dl0.j<String> jVar, dl0.j<TranslationUseCase> jVar2, dl0.j<StoreTypeUseCase> jVar3) {
        return new ScannerTicketViewModel_Factory(jVar, jVar2, jVar3);
    }

    public static ScannerTicketViewModel newInstance(String str, TranslationUseCase translationUseCase, StoreTypeUseCase storeTypeUseCase) {
        return new ScannerTicketViewModel(str, translationUseCase, storeTypeUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScannerTicketViewModel m224get() {
        return newInstance((String) this.poiLocationConfigUrlProvider.get(), (TranslationUseCase) this.translationUseCaseProvider.get(), (StoreTypeUseCase) this.storeTypeUseCaseProvider.get());
    }
}
