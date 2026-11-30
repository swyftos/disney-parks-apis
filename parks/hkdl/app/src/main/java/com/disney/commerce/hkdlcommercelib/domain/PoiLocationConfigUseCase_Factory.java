package com.disney.commerce.hkdlcommercelib.domain;

import com.disney.hkdlcore.data.repository.PoiLocationConfigRepository;
import com.disney.hkdlcore.domain.UiConfigUseCase;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class PoiLocationConfigUseCase_Factory implements dl0.e<PoiLocationConfigUseCase> {
    private final j<PoiLocationConfigRepository> poiLocationConfigRepositoryProvider;
    private final j<TranslationUseCase> translationUseCaseProvider;
    private final j<UiConfigUseCase> uiConfigUseCaseProvider;

    private PoiLocationConfigUseCase_Factory(j<PoiLocationConfigRepository> jVar, j<UiConfigUseCase> jVar2, j<TranslationUseCase> jVar3) {
        this.poiLocationConfigRepositoryProvider = jVar;
        this.uiConfigUseCaseProvider = jVar2;
        this.translationUseCaseProvider = jVar3;
    }

    public static PoiLocationConfigUseCase_Factory create(j<PoiLocationConfigRepository> jVar, j<UiConfigUseCase> jVar2, j<TranslationUseCase> jVar3) {
        return new PoiLocationConfigUseCase_Factory(jVar, jVar2, jVar3);
    }

    public static PoiLocationConfigUseCase newInstance(PoiLocationConfigRepository poiLocationConfigRepository, UiConfigUseCase uiConfigUseCase, TranslationUseCase translationUseCase) {
        return new PoiLocationConfigUseCase(poiLocationConfigRepository, uiConfigUseCase, translationUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PoiLocationConfigUseCase m112get() {
        return newInstance((PoiLocationConfigRepository) this.poiLocationConfigRepositoryProvider.get(), (UiConfigUseCase) this.uiConfigUseCaseProvider.get(), (TranslationUseCase) this.translationUseCaseProvider.get());
    }
}
