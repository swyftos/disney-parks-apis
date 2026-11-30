package com.disney.commerce.hkdlcommercelib.domain;

import com.disney.commerce.hkdlcommercelib.data.repository.BasketRepository;
import com.disney.hkdlcore.data.repository.PoiLocationConfigRepository;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class RecommendedListUseCase_Factory implements dl0.e<RecommendedListUseCase> {
    private final j<BasketRepository> basketRepositoryProvider;
    private final j<CheckOutUseCase> checkOutUseCaseProvider;
    private final j<PoiLocationConfigRepository> poiLocationConfigRepositoryProvider;
    private final j<ProductBasketUseCase> productBasketUseCaseProvider;
    private final j<TranslationUseCase> translationUseCaseProvider;

    private RecommendedListUseCase_Factory(j<PoiLocationConfigRepository> jVar, j<CheckOutUseCase> jVar2, j<BasketRepository> jVar3, j<ProductBasketUseCase> jVar4, j<TranslationUseCase> jVar5) {
        this.poiLocationConfigRepositoryProvider = jVar;
        this.checkOutUseCaseProvider = jVar2;
        this.basketRepositoryProvider = jVar3;
        this.productBasketUseCaseProvider = jVar4;
        this.translationUseCaseProvider = jVar5;
    }

    public static RecommendedListUseCase_Factory create(j<PoiLocationConfigRepository> jVar, j<CheckOutUseCase> jVar2, j<BasketRepository> jVar3, j<ProductBasketUseCase> jVar4, j<TranslationUseCase> jVar5) {
        return new RecommendedListUseCase_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static RecommendedListUseCase newInstance(PoiLocationConfigRepository poiLocationConfigRepository, CheckOutUseCase checkOutUseCase, BasketRepository basketRepository, ProductBasketUseCase productBasketUseCase, TranslationUseCase translationUseCase) {
        return new RecommendedListUseCase(poiLocationConfigRepository, checkOutUseCase, basketRepository, productBasketUseCase, translationUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommendedListUseCase m120get() {
        return newInstance((PoiLocationConfigRepository) this.poiLocationConfigRepositoryProvider.get(), (CheckOutUseCase) this.checkOutUseCaseProvider.get(), (BasketRepository) this.basketRepositoryProvider.get(), (ProductBasketUseCase) this.productBasketUseCaseProvider.get(), (TranslationUseCase) this.translationUseCaseProvider.get());
    }
}
