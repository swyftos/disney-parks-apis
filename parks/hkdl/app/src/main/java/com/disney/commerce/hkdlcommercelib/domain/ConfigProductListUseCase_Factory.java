package com.disney.commerce.hkdlcommercelib.domain;

import com.disney.hkdlcore.domain.UiConfigUseCase;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ConfigProductListUseCase_Factory implements dl0.e<ConfigProductListUseCase> {
    private final j<ProductListUseCase> productListUseCaseProvider;
    private final j<UiConfigUseCase> uiConfigUseCaseProvider;

    private ConfigProductListUseCase_Factory(j<UiConfigUseCase> jVar, j<ProductListUseCase> jVar2) {
        this.uiConfigUseCaseProvider = jVar;
        this.productListUseCaseProvider = jVar2;
    }

    public static ConfigProductListUseCase_Factory create(j<UiConfigUseCase> jVar, j<ProductListUseCase> jVar2) {
        return new ConfigProductListUseCase_Factory(jVar, jVar2);
    }

    public static ConfigProductListUseCase newInstance(UiConfigUseCase uiConfigUseCase, ProductListUseCase productListUseCase) {
        return new ConfigProductListUseCase(uiConfigUseCase, productListUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConfigProductListUseCase m108get() {
        return newInstance((UiConfigUseCase) this.uiConfigUseCaseProvider.get(), (ProductListUseCase) this.productListUseCaseProvider.get());
    }
}
