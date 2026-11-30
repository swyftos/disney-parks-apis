package com.disney.commerce.hkdlcommercelib.domain;

import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class OnePlatformProductListUseCase_Factory implements dl0.e<OnePlatformProductListUseCase> {
    private final j<ProductAvailabilityUseCase> availabilityUseCaseProvider;
    private final j<ProductDiscountPriceUseCase> productDiscountPriceUseCaseProvider;

    private OnePlatformProductListUseCase_Factory(j<ProductAvailabilityUseCase> jVar, j<ProductDiscountPriceUseCase> jVar2) {
        this.availabilityUseCaseProvider = jVar;
        this.productDiscountPriceUseCaseProvider = jVar2;
    }

    public static OnePlatformProductListUseCase_Factory create(j<ProductAvailabilityUseCase> jVar, j<ProductDiscountPriceUseCase> jVar2) {
        return new OnePlatformProductListUseCase_Factory(jVar, jVar2);
    }

    public static OnePlatformProductListUseCase newInstance(ProductAvailabilityUseCase productAvailabilityUseCase, ProductDiscountPriceUseCase productDiscountPriceUseCase) {
        return new OnePlatformProductListUseCase(productAvailabilityUseCase, productDiscountPriceUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnePlatformProductListUseCase m110get() {
        return newInstance((ProductAvailabilityUseCase) this.availabilityUseCaseProvider.get(), (ProductDiscountPriceUseCase) this.productDiscountPriceUseCaseProvider.get());
    }
}
